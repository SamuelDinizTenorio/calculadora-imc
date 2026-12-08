package com.samuel.service;

import com.samuel.enums.IMCClassification;
import com.samuel.model.Person;

/**
 * Provides Body Mass Index (BMI / IMC) calculation and classification services
 * for {@link Person} instances.
 */
public class CalculateIMC {

    /**
     * Computes the BMI for the given person, determines its classification, and
     * formats a localized summary report.
     *
     * @param person the person whose BMI is calculated; must not be {@code null}
     * @return a formatted string containing the person's name, BMI value rounded
     *         to two decimal places, and Portuguese classification description
     * @throws NullPointerException if {@code person} is {@code null}
     */
    public String getResult(Person person) {
        double imc = calculate(person.getWeight(), person.getHeight());
        IMCClassification classification = classify(imc);
        return String.format("""
            Resultado do IMC de %s:
            IMC: %.2f
            Classificação: %s
            """, person.getName(), imc, classification.getDescription());
    }

    /**
     * Calculates the BMI value from weight and height.
     *
     * @param weight the body weight in kilograms
     * @param height the height in meters
     * @return the calculated BMI value
     */
    private double calculate(double weight, double height) {
        return weight / (height * height);
    }

    /**
     * Maps a numerical BMI value to its corresponding {@link IMCClassification}
     * threshold category.
     *
     * @param imc the calculated BMI value
     * @return the matching {@link IMCClassification} enum constant
     */
    private IMCClassification classify(double imc) {
        if (imc < 18.5) {
            return IMCClassification.UNDERWEIGHT;
        } else if (imc < 25) {
            return IMCClassification.NORMAL_WEIGHT;
        } else if (imc < 30) {
            return IMCClassification.OVERWEIGHT;
        } else if (imc < 35) {
            return IMCClassification.OBESITY_GRADE_I;
        } else if (imc < 40) {
            return IMCClassification.OBESITY_GRADE_II;
        }
        return IMCClassification.OBESITY_GRADE_III;
    }
}
