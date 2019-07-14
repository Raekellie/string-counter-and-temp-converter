package rg.input;

import rg.common.Field;
import rg.processors.InputProcessor;

import java.util.ArrayList;

public class ProcessedInput {

    private InputProcessor processor;
    private ArrayList<Field> fields;

    public ProcessedInput(InputProcessor processor) {
        this.processor = processor;
        fields = new ArrayList<>();
    }



    public InputProcessor getProcessor() {
        return processor;
    }

    public void addField(Field f) {
        fields.add(f);
    }

    public void removeField(Field f) {
        fields.remove(f);
    }

    public void removeField(int i) {
        fields.remove(i);
    }

    public ArrayList<Field> getFields() {
        return fields;
    }

}
