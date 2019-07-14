package rg.common;

import rg.input.ProcessedInput;

public class Logger {

    enum LOG_TYPE {
        INFO, WARNING, ERROR
    }

    public void log(String message) {
        System.out.println(String.format("%s", message));
    }

    public void log(String message, String tag) {
        System.out.println(String.format("%c%s%c %s", '[',tag, ']', message));
    }

    public void log(ProcessedInput out) {

        if(out != null) {
            Field[] fields = out.getFields().toArray(new Field[0]);

            log(String.format("%s %s", "Logging the output of", out.getProcessor().toString()), LOG_TYPE.INFO.toString());

            for (Field f : fields) {
                log(String.format("%s: %s", f.toString(), f.getContent()), out.getProcessor().toString());
            }

            logSeparator();
        }

    }

    public void logSeparator() {
        this.log("----------------------------------------");
    }

    public void logSeparator(int length) {
        for(int i = 0; i < length; i++) {
            System.out.print("-");
        }
        System.out.flush();
    }


}
