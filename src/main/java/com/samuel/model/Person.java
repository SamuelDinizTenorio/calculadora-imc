package com.samuel.model;

import com.samuel.exception.InvalidDataException;

/**
 * Represents a person with basic physical attributes used for BMI calculations.
 * <p>
 * Ensures that all constructed instances hold a non-blank name and finite,
 * positive weight and height values.
 */
public class Person {

    /**
     * The person's full or display name.
     */
    private String name;

    /**
     * The person's body weight in kilograms.
     */
    private double weight;

    /**
     * The person's height in meters.
     */
    private double height;

    /**
     * Constructs a new {@code Person} instance after validating its attributes.
     *
     * @param name   the person's name; must not be {@code null} or blank
     * @param weight the person's weight; must be finite and greater than {@code 0}
     * @param height the person's height; must be finite and greater than {@code 0}
     * @throws InvalidDataException if {@code name} is {@code null} or blank, or if
     *                              {@code weight} or {@code height} is non-finite or
     *                              less than or equal to {@code 0}
     */
    public Person(String name, double weight, double height) {
        if (name == null || name.isBlank()) {
            throw new InvalidDataException("O nome não pode ser nulo ou vazio");
        }
        
        if (!Double.isFinite(weight) || weight <= 0) {
            throw new InvalidDataException("Peso inválido!");
        }

        if (!Double.isFinite(height) || height <= 0) {
            throw new InvalidDataException("Altura inválida!");
        }

        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    /**
     * Retrieves the person's name.
     *
     * @return the person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the person's weight.
     *
     * @return the person's weight
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Retrieves the person's height.
     *
     * @return the person's height
     */
    public double getHeight() {
        return height;
    }
}
