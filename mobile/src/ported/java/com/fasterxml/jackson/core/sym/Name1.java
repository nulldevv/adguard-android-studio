package com.fasterxml.jackson.core.sym;

/** Name1.java */
public final class Name1 extends com.fasterxml.jackson.core.sym.Name {
    private static final com.fasterxml.jackson.core.sym.Name1 EMPTY;
    private final int q;

    static {
        com.fasterxml.jackson.core.sym.Name1 name1 = new com.fasterxml.jackson.core.sym.Name1("", 0, 0);
        EMPTY = name1;
    }

    public Name1(String text, int value, int value2) {
        super(text, value);
        this.q = value2;
    }

    public static com.fasterxml.jackson.core.sym.Name1 getEmptyName() {
        return com.fasterxml.jackson.core.sym.Name1.EMPTY;
    }

    public boolean equals(int value) {
        int value2 = this.q;
        if (value != value2) {
            return false;
        }
        return true;
    }

    public boolean equals(int value, int value2) {
        int value3 = this.q;
        if (value != value3) {
            return false;
        }
        if (value2 != 0) {
            return false;
        }
        return true;
    }

    public boolean equals(int value, int value2, int value3) {
        return false;
    }

    public boolean equals(int[] array, int value) {
        if (value != 1) {
            return false;
        }
        int value2 = array[0];
        int value3 = this.q;
        if (value2 != value3) {
            return false;
        }
        return true;
    }
}
