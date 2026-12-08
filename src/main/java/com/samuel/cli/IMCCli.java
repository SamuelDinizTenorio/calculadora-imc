package com.samuel.cli;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import com.samuel.exception.InvalidDataException;
import com.samuel.model.Person;
import com.samuel.service.CalculateIMC;

/**
 * Provides a command-line interface (CLI) for calculating and displaying Body
 * Mass Index (BMI / IMC) results interactively.
 * <p>
 * Reads user input from a configurable {@link InputStream}, writes prompts and
 * results to a {@link PrintStream}, and delegates BMI calculation to
 * {@link CalculateIMC}.
 */
public class IMCCli {

    /**
     * Scanner used to read lines of input from the configured input stream.
     */
    private Scanner scanner;

    /**
     * Output stream used to display menus, prompts, error messages, and results.
     */
    private PrintStream out;

    /**
     * Service used to compute and classify BMI values.
     */
    private CalculateIMC calculateImc;
    
    /**
     * Constructs an {@code IMCCli} bound to standard input ({@link System#in}),
     * standard output ({@link System#out}), and a new {@link CalculateIMC} instance.
     */
    public IMCCli() {
        this(System.in, System.out, new CalculateIMC());
    }

    /**
     * Constructs an {@code IMCCli} with custom input, output, and calculation
     * dependencies.
     *
     * @param in           the input stream from which user input is read; must
     *                     not be {@code null}
     * @param out          the print stream to which CLI output is written; must
     *                     not be {@code null}
     * @param calculateIMC the BMI calculation service to use
     * @throws NullPointerException if {@code in} is {@code null}
     */
    public IMCCli(InputStream in, PrintStream out, CalculateIMC calculateIMC) {
        this.scanner = new Scanner(in);
        this.out = out;
        this.calculateImc = calculateIMC;
    }
    
    /**
     * Starts the interactive menu loop and runs until the user selects exit
     * ({@code 0}).
     * <p>
     * Catches non-numeric menu inputs and unexpected runtime errors so the loop
     * can recover gracefully, and pauses between iterations when not exiting.
     */
    public void init() {
        int option = -1;
        do {
            showMenu();
            
            try {
                out.print("Digite a operação: ");
                option = Integer.parseInt(scanner.nextLine());
                readOption(option);
            } catch (NumberFormatException e) {
                out.println("Opção inválida! Digite um número correspondente ao menu.");
            }catch (RuntimeException e) {
                out.println("Ocerreu um erro inesperado. Por favor, tente novamente mais tarde.");
            }
    
            if (option != 0) {
                pause();
            } 
        } while (option != 0);
    }

    /**
     * Prints the main CLI menu options to the configured output stream.
     */
    private void showMenu() {
        out.printf("""
            \n
            %s
            ===   Calculadora de IMC   ===
            %s
            0 - sair
            1 - calcular IMC
            %s\n
            """, printLine(), printLine(), printLine());
    }

    /**
     * Dispatches the selected menu option.
     *
     * @param option the numeric menu choice entered by the user
     */
    private void readOption(int option) {
        switch (option) {
            case 0 -> {
                out.println("Encerrando calculadora de IMC...");
            }
            case 1 -> {
                try {
                    Person person = readPerson();
                    String result = calculateImc.getResult(person);
                    out.println("\n" + result);
                } catch (InvalidDataException e) {
                    out.println("Não foi possível realizar o cálculo: dados inválidos.");
                }
            }
            default -> {
                out.println("Opção não reconhecida! Escolha uma opção disponível no menu.");
            }
        }
    }

    /**
     * Prompts the user repeatedly until a non-blank name is provided.
     *
     * @return a non-blank name string entered by the user
     */
    private String readName() {
        String name = ""; 
        do {
            out.print("Digite seu nome: ");
            name = scanner.nextLine();
    
            if (name.isBlank()) {
                out.println("O nome não pode ficar em branco. Digite novamente.");
            }
        } while (name.isBlank());
        return name;
    }

    /**
     * Prompts the user repeatedly until a finite positive weight is provided.
     *
     * @return the validated weight value in kilograms (finite and greater than
     *         {@code 0})
     */
    private double readWeight() {
        double weight = 0.0;
        String errorMessage = "Peso inválido! Informe um número finito maior que zero (em kg).";
        do {
            try {
                out.print("Digite seu peso: ");
                weight = Double.parseDouble(scanner.nextLine());
    
                if (weight <= 0 || !Double.isFinite(weight)) {
                    out.println(errorMessage);
                }
            } catch (NumberFormatException e) {
                out.println(errorMessage);
            }
        } while (weight <= 0 || !Double.isFinite(weight));
        return weight;
    }

    /**
     * Prompts the user repeatedly until a finite positive height is provided.
     *
     * @return the validated height value in meters (finite and greater than
     *         {@code 0})
     */
    private double readHeight() {
        double height = 0.0;
        String errorMessage = "Altura inválida! Informe um número finito maior que zero (em metros).";
        do {
            try {
                out.print("Digite sua altura: ");
                height = Double.parseDouble(scanner.nextLine());
    
                if (height <= 0 || !Double.isFinite(height)) {
                    out.println(errorMessage);
                }
            } catch (NumberFormatException e) {
                out.println(errorMessage);
            }
        } while (height <= 0 || !Double.isFinite(height));
        return height;
    }

    /**
     * Collects user attributes from the CLI and instantiates a {@link Person}.
     *
     * @return a newly created {@link Person} with validated input data
     * @throws InvalidDataException if {@link Person} rejects the collected values
     */
    private Person readPerson() {
        return new Person(readName(), readWeight(), readHeight());
    }

    /**
     * Builds a horizontal divider line made of {@code '='} characters.
     *
     * @return a string of 30 {@code '='} characters
     */
    private String printLine() {
        return "=".repeat(30);
    }

    /**
     * Pauses execution and waits for the user to press Enter before continuing.
     */
    private void pause() {
        out.println("\nPressione Enter para continuar...");
        scanner.nextLine();
    }
}
