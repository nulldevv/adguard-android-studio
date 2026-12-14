package com.fasterxml.jackson.core.io;

/** CharTypes.java */
class CharTypes$AltEscapes {
    public static final com.fasterxml.jackson.core.io.CharTypes$AltEscapes instance;
    private int[][] _altEscapes;

    static {
        com.fasterxml.jackson.core.io.CharTypes$AltEscapes altEscapes = new com.fasterxml.jackson.core.io.CharTypes$AltEscapes();
        instance = altEscapes;
    }

    private CharTypes$AltEscapes() {
        int[][] array = new int[128][];
        this._altEscapes = array;
    }

    public int[] escapesFor(int value) {
        int[][] array = this._altEscapes;
        int[] array2 = array[value];
        if (array2 != null) {
            return array2;
        }
        int[] array3 = com.fasterxml.jackson.core.io.CharTypes.sOutputEscapes128;
        int[] array4 = java.util.Arrays.copyOf(array3, 128);
        int value2 = array4[value];
        if (value2 != 0) {
            int[][] array5 = this._altEscapes;
            array5[value] = array4;
            return array4;
        }
        array4[value] = -1;
        int[][] array6 = this._altEscapes;
        array6[value] = array4;
        return array4;
    }
}
