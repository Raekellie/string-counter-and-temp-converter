package rg.processors;

import rg.common.Field;
import rg.common.HelperMethods;
import rg.input.ProcessedInput;

public class TemperatureConverter implements InputProcessor {

    private enum SCALE {
            CELSIUS, FAHRENHEIT, KELVIN, RANKINE
    }

    private boolean inputIsAppropriate = true;

    private class Temperature {
        private SCALE scale;
        private double degrees;


        private Temperature(SCALE scale, double degrees) {
            this.scale = scale;
            this.degrees = degrees;
        }


        public double getDegrees() {
            return degrees;
        }

        public double getDegrees(SCALE scaleToConvertTo) {

            return convertFromCelsius(convertToCelsius(degrees, scale), scaleToConvertTo);
        }



        public String getName() {
            return scale.name();
        }

        public char getSymbol() {
            // Works because the first letter of each scale happens to be it's symbol
            return Character.toUpperCase(getName().charAt(0));
        }

        @Override
        public String toString() {
            return getName();
        }
    }

    @Override
    public ProcessedInput process(String input) {

        Temperature temp = new Temperature(getScaleFromString(input), getNumbersFromString(input));

        ProcessedInput out = new ProcessedInput(this);
        if(inputIsAppropriate) {
            out.addField(new Field("Celsius", temp.getDegrees(SCALE.CELSIUS)));
            out.addField(new Field("Fahrenheit", temp.getDegrees(SCALE.FAHRENHEIT)));
            out.addField(new Field("Kelvin", temp.getDegrees(SCALE.KELVIN)));
            out.addField(new Field("Rankine", temp.getDegrees(SCALE.RANKINE)));

            return out;
        } else {
            return null;
        }

    }


    double getNumbersFromString(String s) {
        String digits = "";
        boolean decimalsSeparated = false;

        HelperMethods help = HelperMethods.getInstance();

        for(char c: s.toCharArray()) {
            for(char d: help.digits) {
                if(c == d) {
                    digits += d;
                } else if (c == ',' || c == '.') {
                    // I'm pretty sure numbers only have a single period / comma
                    if(!decimalsSeparated) {
                        digits += '.';
                        decimalsSeparated = true;
                    }
                }
            }
        }

        if(digits.isEmpty()) {
            inputIsAppropriate = false;
            return 0;
        }

        return Double.parseDouble(digits);
    }

    SCALE getScaleFromString(String s) {

        if(s.toLowerCase().contains("c")) {
            return SCALE.CELSIUS;
        } else if(s.toLowerCase().contains("f")) {
            return SCALE.FAHRENHEIT;
        } else if(s.toLowerCase().contains("k")) {
            return SCALE.KELVIN;
        } else if(s.toLowerCase().contains("r")) {
            return SCALE.RANKINE;
        }

        inputIsAppropriate = false;
        // To avoid NullPointerExceptions
        // Won't make any difference because nothing else here will run after the boolean above is set to false
        return SCALE.CELSIUS;
    }


    private double convertFromCelsius(double degrees, SCALE scale) {
        switch(scale) {
            case FAHRENHEIT:
                return degrees * ((double) 9/5) + 32;
            case KELVIN:
                return degrees + 273.15;
            case RANKINE:
                return (degrees + 273.15) * ((double) 9/5);

            // Seems like writing this instead of "case CELSIUS" shuts up the compiler and it's errors.
            default:
                return degrees;
        }
    }

    private double convertToCelsius(double degrees, SCALE scale) {
        switch(scale) {
            case FAHRENHEIT:
                return degrees - 32 * ((double) 5/9);
            case KELVIN:
                return degrees - 273.15;
            case RANKINE:
                return (degrees - 491.67) * ((double) 5/9);

            // Seems like writing this instead of "case CELSIUS" shuts up the compiler and it's errors.
            default:
                return degrees;
        }
    }




    @Override
    public String toString() {
        return "TempConverter";
    }
}
