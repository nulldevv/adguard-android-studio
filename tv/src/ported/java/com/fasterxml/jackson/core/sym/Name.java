package com.fasterxml.jackson.core.sym;

/** Name.java */
public abstract class Name {
    protected final int _hashCode;
    protected final String _name;

    public Name(String text, int value) {
        this._name = text;
        this._hashCode = value;
    }

    public abstract boolean equals(int value);

    public abstract boolean equals(int value, int value2);

    public abstract boolean equals(int value, int value2, int value3);

    public boolean equals(Object object) {
        if (object != this) {
            return false;
        }
        return true;
    }

    public abstract boolean equals(int[] array, int value);

    public String getName() {
        return this._name;
    }

    public final int hashCode() {
        return this._hashCode;
    }

    public String toString() {
        return this._name;
    }
}
