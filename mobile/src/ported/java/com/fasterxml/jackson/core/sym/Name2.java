package com.fasterxml.jackson.core.sym;

/** Name2.java */
public final class Name2 extends com.fasterxml.jackson.core.sym.Name {
    private final int q1;
    private final int q2;

    public Name2(String text, int value, int value2, int value3) {
        super(text, value);
        this.q1 = value2;
        this.q2 = value3;
    }

    public boolean equals(int value) {
        return false;
    }

    public boolean equals(int value, int value2) {
        int value3 = this.q1;
        if (value != value3) {
            return false;
        }
        int value4 = this.q2;
        if (value2 != value4) {
            return false;
        }
        return true;
    }

    public boolean equals(int value, int value2, int value3) {
        return false;
    }

    public boolean equals(int[] array, int value) {
        if (value != 2) {
            return false;
        }
        int value2 = array[0];
        int value3 = this.q1;
        if (value2 != value3) {
            return false;
        }
        int value4 = array[1];
        int value5 = this.q2;
        if (value4 != value5) {
            return false;
        }
        return true;
    }
}
