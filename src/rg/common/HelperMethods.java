package rg.common;

import java.text.Normalizer;

public class HelperMethods {
    private static HelperMethods ourInstance = new HelperMethods();

    public static HelperMethods getInstance() {
        return ourInstance;
    }


    public char[] vowels = {'a', 'e', 'i', 'o', 'u'};
    public char[] consonants = {'ç', 'b', 'c', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'p', 'q', 'r', 's', 't', 'v', 'w', 'x', 'y', 'z'};
    public char[] digits = {'0', '1','2','3','4','5','6','7','8','9'};



    public String stripAccents(String toBeStripped) {
        String s = Normalizer.normalize(toBeStripped, Normalizer.Form.NFD);
        return s.replaceAll("[^\\p{ASCII}]", "").replaceAll("ç", "c");
    }

}
