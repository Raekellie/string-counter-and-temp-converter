package rg;

import rg.common.Logger;
import rg.processors.Counter;
import rg.processors.InputProcessor;
import rg.input.InputRequester;
import rg.processors.TemperatureConverter;

public class Main {

    Counter counter;
    Logger logger;
    InputRequester inputRequester;
    InputProcessor[] processors;


    public static void main(String[] args) {
        Logger logger = new Logger();
        InputRequester inputRequester = new InputRequester();

        InputProcessor[] processors = new InputProcessor[] {
                new Counter(),
                new TemperatureConverter()
        };


        if(args.length > 0) {
            for(String arg: args) {
                for(InputProcessor p: processors) {
                    logger.log(p.process(arg));
                }
            }
        } else {
            String input = inputRequester.requestInput("Your input: ");
            for(InputProcessor p: processors) {
                logger.log(p.process(input));
            }
        }
    }


}

