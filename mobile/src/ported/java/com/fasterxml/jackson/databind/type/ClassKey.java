package com.fasterxml.jackson.databind.type;

/** ClassKey.java */
public final class ClassKey implements Comparable, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private Class _class;
    private String _className;
    private int _hashCode;

    public ClassKey() {
        this._class = null;
        this._className = null;
        this._hashCode = 0;
    }

    public ClassKey(Class type) {
        this._class = type;
        String text = type.getName();
        this._className = text;
        int value = text.hashCode();
        this._hashCode = value;
    }

    public int compareTo(com.fasterxml.jackson.databind.type.ClassKey classKey) {
        String text = this._className;
        String text2 = classKey._className;
        return text.compareTo(text2);
    }

    public int compareTo(Object object) {
        com.fasterxml.jackson.databind.type.ClassKey classKey = (com.fasterxml.jackson.databind.type.ClassKey) object;
        return this.compareTo(classKey);
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = com.fasterxml.jackson.databind.type.ClassKey.class;
                if (type == type2) {
                    com.fasterxml.jackson.databind.type.ClassKey classKey = (com.fasterxml.jackson.databind.type.ClassKey) object;
                    Class type3 = classKey._class;
                    Class type4 = this._class;
                    if (type3 != type4) {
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

    public int hashCode() {
        return this._hashCode;
    }

    public void reset(Class type) {
        this._class = type;
        String text = type.getName();
        this._className = text;
        int value = text.hashCode();
        this._hashCode = value;
    }

    public String toString() {
        return this._className;
    }
}
