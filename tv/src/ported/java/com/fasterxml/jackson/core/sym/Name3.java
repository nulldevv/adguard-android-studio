package com.fasterxml.jackson.core.sym;

/** Name3.java */
public final class Name3 extends com.fasterxml.jackson.core.sym.Name {
    private final int q1;
    private final int q2;
    private final int q3;

    public Name3(String text, int value, int value2, int value3, int value4) {
        super(text, value);
        this.q1 = value2;
        this.q2 = value3;
        this.q3 = value4;
    }

    public boolean equals(int value) {
        return false;
    }

    public boolean equals(int value, int value2) {
        return false;
    }

    public boolean equals(int value, int value2, int value3) {
        int value4 = this.q1;
        if (value4 != value) {
            return false;
        }
        int value5 = this.q2;
        if (value5 != value2) {
            return false;
        }
        int value6 = this.q3;
        if (value6 != value3) {
            return false;
        }
        return true;
    }

    public boolean equals(int[] array, int value) {
        if (value != 3) {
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
        int value6 = array[2];
        int value7 = this.q3;
        if (value6 != value7) {
            return false;
        }
        return true;
    }
}
