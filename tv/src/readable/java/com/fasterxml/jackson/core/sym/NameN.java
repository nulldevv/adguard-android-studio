package com.fasterxml.jackson.core.sym;

import java.util.Arrays;

public final class NameN extends Name {
    private final int[] q;
    private final int q1;
    private final int q2;
    private final int q3;
    private final int q4;
    private final int qlen;

    public NameN(String text, int number, int number2, int number3, int number4, int number5, int[] indices, int qlen) {
        super(text, number);
        this.q1 = number2;
        this.q2 = number3;
        this.q3 = number4;
        this.q4 = number5;
        this.q = indices;
        this.qlen = qlen;
    }

    private final boolean _equals2(int[] indices) {
        int qlen = this.qlen;

        for (int index = 0; index < qlen - 4; index++) {
            if (indices[index + 4] != this.q[index]) {
                return false;
            }
        }

        return true;
    }

    public static NameN construct(String text, int number, int[] indices, int number2) {
        if (number2 >= 4) {
            int number3 = indices[0];
            int number4 = indices[1];
            int number5 = indices[2];
            int number6 = indices[3];
            if (number2 - 4 > 0) {
                indices = Arrays.copyOfRange(indices, 4, number2);
            } else {
                indices = null;
            }

            return new NameN(text, number, number3, number4, number5, number6, indices, number2);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public boolean equals(int number) {
        return false;
    }

    public boolean equals(int number, int number2) {
        return false;
    }

    public boolean equals(int number, int number2, int number3) {
        return false;
    }

    public boolean equals(int[] indices, int number) {
        if (number != this.qlen) {
            return false;
        } else if (indices[0] != this.q1) {
            return false;
        } else if (indices[1] != this.q2) {
            return false;
        } else if (indices[2] != this.q3) {
            return false;
        } else if (indices[3] != this.q4) {
            return false;
        } else {
            switch (number) {
                case 8:
                    if (indices[7] != this.q[3]) {
                        return false;
                    }
                case 7:
                    if (indices[6] != this.q[2]) {
                        return false;
                    }
                case 6:
                    if (indices[5] != this.q[1]) {
                        return false;
                    }
                case 5:
                    if (indices[4] != this.q[0]) {
                        return false;
                    }
                case 4:
                    return true;
                default:
                    return this._equals2(indices);
            }
        }
    }
}
