package com.samuel;

import com.samuel.cli.IMCCli;

/**
 * Entry point for the Body Mass Index (BMI / IMC) command-line application.
 * <p>
 * Initializes and starts {@link IMCCli} to handle user interaction from the console.
 */
public class App {

    /**
     * Launches the BMI command-line interface.
     *
     * @param args command-line arguments passed to the application (currently unused)
     */
    public static void main(String[] args) {
        var cli = new IMCCli();
        cli.init();
    }
}
