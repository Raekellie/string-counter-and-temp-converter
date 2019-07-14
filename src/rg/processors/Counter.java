package rg.processors;

import rg.common.Field;
import rg.common.HelperMethods;
import rg.input.ProcessedInput;

public class Counter implements InputProcessor {

    HelperMethods help;

    @Override
    public ProcessedInput process(String str) {
        int cVowels = 0;
        int cConsonants = 0;
        int cDigits = 0;
        int cWords = 0;

        help = HelperMethods.getInstance();

        String s = help.stripAccents(str);


        for(char c: s.toCharArray()) {
            for(char v: help.vowels) {
                if(Character.toLowerCase(c) == v) {
                    cVowels += 1;
                    break;
                }
            }

            for(char d: help.digits) {
                if(c == d) {
                    cDigits += 1;
                    break;
                }
            }

            for(char con: help.consonants) {
                if(Character.toLowerCase(c) == con) {
                    cConsonants += 1;
                    break;
                }
            }
        }

        cWords = s.trim().split("\\s+").length;


        ProcessedInput out = new ProcessedInput(this);

        out.addField(new Field("Original String", str, "Got"));
        out.addField(new Field("Words", cWords));
        out.addField(new Field("Consonants", cConsonants));
        out.addField(new Field("Vowels", cVowels));
        out.addField(new Field("Digits", cDigits));

        return out;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }

}
