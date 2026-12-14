package com.fasterxml.jackson.databind.jsontype;

/** NamedType.java */
public final class NamedType implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final Class _class;
    protected final int _hashCode;
    protected String _name;

    public NamedType(Class type) {
        this(type, (String) null);
    }

    public NamedType(Class type, String text) {
        this._class = type;
        String text2 = type.getName();
        int value = text2.hashCode();
        if (text != null) {
            int value2 = text.hashCode();
            int value3 = (value + value2);
            this._hashCode = value3;
            this.setName(text);
            return;
        }
        int value4 = (value + 0);
        this._hashCode = value4;
        this.setName(text);
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = com.fasterxml.jackson.databind.jsontype.NamedType.class;
                if (type == type2) {
                    com.fasterxml.jackson.databind.jsontype.NamedType namedType = (com.fasterxml.jackson.databind.jsontype.NamedType) object;
                    Class type3 = this._class;
                    Class type4 = namedType._class;
                    if (type3 != type4) {
                        return false;
                    }
                    String text = this._name;
                    String text2 = namedType._name;
                    boolean flag = java.util.Objects.equals((Object) text, (Object) text2);
                    if (!flag) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public String getName() {
        return this._name;
    }

    public Class getType() {
        return this._class;
    }

    public boolean hasName() {
        String text = this._name;
        if (text == null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this._hashCode;
    }

    public void setName(String text) {
        if (text == null) {
            this._name = null;
            return;
        }
        boolean flag = text.isEmpty();
        if (!flag) {
            this._name = text;
            return;
        }
        this._name = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[NamedType, class ");
        Class type = this._class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(", name: ");
        String text2 = this._name;
        if (text2 != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("\'");
            String text3 = this._name;
            stringBuilder2.append(text3);
            stringBuilder2.append("\'");
            String text4 = stringBuilder2.toString();
            stringBuilder.append(text4);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
        stringBuilder.append("null");
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
