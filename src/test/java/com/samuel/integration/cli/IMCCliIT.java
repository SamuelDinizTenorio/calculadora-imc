package com.samuel.integration.cli;

import com.samuel.cli.IMCCli;
import com.samuel.enums.IMCClassification;
import com.samuel.service.CalculateIMC;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests verifying {@link IMCCli} behavior end-to-end with a real
 * {@link CalculateIMC} instance and simulated console input/output streams.
 */
@DisplayName("IMC CLI Integration Tests")
class IMCCliIT {

    /**
     * Captures UTF-8 output written by the CLI during test execution.
     */
    private ByteArrayOutputStream output;

    /**
     * Creates an {@link IMCCli} instance wired to the supplied simulated input
     * and a fresh UTF-8 output capture stream.
     *
     * @param input simulated user keystrokes and lines to feed into standard input
     * @return a configured {@link IMCCli} instance ready to run
     */
    private IMCCli createCli(String input) {
        var in = new ByteArrayInputStream(
            input.getBytes(StandardCharsets.UTF_8)
        );

        output = new ByteArrayOutputStream();
        var out = new PrintStream(output, true, StandardCharsets.UTF_8);

        return new IMCCli(in, out, new CalculateIMC());
    }

    /**
     * Returns all output captured so far decoded as UTF-8.
     *
     * @return the captured CLI console output string
     */
    private String getOutput() {
        return output.toString(StandardCharsets.UTF_8);
    }

    @Nested
    @DisplayName("Menu Navigation Integration Tests")
    class MenuTests {

        @Test
        @DisplayName("Should exit the application when option 0 is selected")
        void shouldExitApplication() {
            var cli = createCli("0\n");
            cli.init();

            assertThat(getOutput())
                .contains("Encerrando calculadora de IMC...");
        }

        @Test
        @DisplayName("Should handle invalid menu option and exit cleanly afterwards")
        void shouldHandleInvalidOptionAndExit() {
            var cli = createCli("99\n\n0\n");
            cli.init();

            assertThat(getOutput())
                .contains(
                    "Opção não reconhecida! Escolha uma opção disponível no menu.",
                    "Encerrando calculadora de IMC..."
                );
        }

        @Test
        @DisplayName("Should handle non-numeric menu input and exit cleanly afterwards")
        void shouldHandleNonNumericMenuInputAndExit() {
            var cli = createCli("abc\n\n0\n");
            cli.init();

            assertThat(getOutput())
                .contains(
                    "Opção inválida! Digite um número correspondente ao menu.",
                    "Encerrando calculadora de IMC..."
                );
        }
    }

    @Nested
    @DisplayName("IMC Calculation Flow Integration Tests")
    class CalculationTests {

        private static Stream<Arguments> calculationScenarios() {
            return Stream.of(
                Arguments.of("Lucas", 50.0, 1.80, 15.43, IMCClassification.UNDERWEIGHT.getDescription()),
                Arguments.of("Maria", 65.0, 1.70, 22.49, IMCClassification.NORMAL_WEIGHT.getDescription()),
                Arguments.of("João", 80.0, 1.70, 27.68, IMCClassification.OVERWEIGHT.getDescription()),
                Arguments.of("Carlos", 95.0, 1.70, 32.87, IMCClassification.OBESITY_GRADE_I.getDescription()),
                Arguments.of("Ana", 110.0, 1.70, 38.06, IMCClassification.OBESITY_GRADE_II.getDescription()),
                Arguments.of("Pedro", 130.0, 1.70, 44.98, IMCClassification.OBESITY_GRADE_III.getDescription())
            );
        }

        @ParameterizedTest(name = "Should calculate IMC for {0} and classify as {4}")
        @MethodSource("calculationScenarios")
        @DisplayName("Should integrate CLI with CalculateIMC across all IMC classifications")
        void shouldCalculateAndClassifyIMCForAllCategories(String name, double weight, double height, double expectedImc, String expectedClassification) {
            String input = String.format("1\n%s\n%s\n%s\n\n0\n", name, weight, height);
            var cli = createCli(input);
            cli.init();

            assertThat(getOutput())
                .contains("Resultado do IMC de " + name + ":")
                .contains(String.format("IMC: %.2f", expectedImc))
                .contains("Classificação: " + expectedClassification)
                .contains("Encerrando calculadora de IMC...");
        }

        @Test
        @DisplayName("Should execute multiple calculations in sequence within the same session")
        void shouldExecuteMultipleCalculationsInSingleSession() {
            String input = """
                1
                João
                80
                1.70
                
                1
                Maria
                65
                1.70
                
                0
                """;

            var cli = createCli(input);
            cli.init();

            assertThat(getOutput())
                .contains("Resultado do IMC de João:")
                .contains(String.format("IMC: %.2f", 27.68))
                .contains("Classificação: Sobrepeso")
                .contains("Resultado do IMC de Maria:")
                .contains(String.format("IMC: %.2f", 22.49))
                .contains("Classificação: Peso normal")
                .contains("Encerrando calculadora de IMC...");
        }
    }

    @Nested
    @DisplayName("Input Validation and Recovery Integration Tests")
    class InputValidationAndRecoveryTests {

        @Test
        @DisplayName("Should retry when user enters invalid inputs during calculation and proceed successfully")
        void shouldRecoverFromInvalidInputsDuringCalculation() {
            String input = """
                1
                
                Maria
                0
                80
                -1
                1.70
                
                0
                """;

            var cli = createCli(input);
            cli.init();

            assertThat(getOutput())
                .contains(
                    "O nome não pode ficar em branco. Digite novamente.",
                    "Peso inválido! Informe um número finito maior que zero (em kg).",
                    "Altura inválida! Informe um número finito maior que zero (em metros).",
                    "Resultado do IMC de Maria:",
                    String.format("IMC: %.2f", 27.68),
                    "Classificação: Sobrepeso",
                    "Encerrando calculadora de IMC..."
                );
        }

        @Test
        @DisplayName("Should recover from invalid menu options, calculate IMC and exit successfully")
        void shouldRecoverFromInvalidMenuOptionAndCompleteCalculation() {
            String input = """
                invalido
                
                99
                
                1
                Carlos
                70
                1.75
                
                0
                """;

            var cli = createCli(input);
            cli.init();

            assertThat(getOutput())
                .contains(
                    "Opção inválida! Digite um número correspondente ao menu.",
                    "Opção não reconhecida! Escolha uma opção disponível no menu.",
                    "Resultado do IMC de Carlos:",
                    String.format("IMC: %.2f", 22.86),
                    "Classificação: Peso normal",
                    "Encerrando calculadora de IMC..."
                );
        }
    }
}
