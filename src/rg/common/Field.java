package rg.common;

public class Field {

    private String fieldName;
    private String simpleName;
    private Object fieldContent;

    public Field(String name, Object content, String simpleName) {
        fieldName = name;
        fieldContent = content;
        this.simpleName = simpleName;
    }

    public Field(String name, Object content) {
        fieldName = name;
        fieldContent = content;

        simpleName = name;
    }

    public String getName() {
        return fieldName;
    }

    public Object getContent() {
        return fieldContent;
    }

    @Override
    public String toString() {
        return simpleName;
    }

}
