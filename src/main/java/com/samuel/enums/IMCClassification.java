package com.samuel.enums;

/**
 * Defines Body Mass Index (BMI / IMC) classification categories along with
 * human-readable Portuguese descriptions.
 */
public enum IMCClassification {

    /**
     * Represents a BMI below the normal reference range.
     */
    UNDERWEIGHT("Abaixo do peso"),

    /**
     * Represents a BMI within the normal reference range.
     */
    NORMAL_WEIGHT("Peso normal"),

    /**
     * Represents a BMI above the normal range, below obesity thresholds.
     */
    OVERWEIGHT("Sobrepeso"),

    /**
     * Represents first-degree obesity according to the BMI scale.
     */
    OBESITY_GRADE_I("Obesidade Grau I"),

    /**
     * Represents second-degree (severe) obesity according to the BMI scale.
     */
    OBESITY_GRADE_II("Obesidade Grau II (Severa)"),

    /**
     * Represents third-degree (morbid) obesity according to the BMI scale.
     */
    OBESITY_GRADE_III("Obesidade III (Mórbida)");

    /**
     * Human-readable description of the classification in Portuguese.
     */
    private final String description;

    /**
     * Constructs an {@code IMCClassification} constant with the specified description.
     *
     * @param description the human-readable label associated with the classification
     */
    IMCClassification(String description) {
        this.description = description;
    }

    /**
     * Retrieves the human-readable description of the classification.
     *
     * @return the classification description
     */
    public String getDescription() {
        return description;
    }
}
