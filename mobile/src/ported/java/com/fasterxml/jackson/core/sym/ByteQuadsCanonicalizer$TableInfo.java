package com.fasterxml.jackson.core.sym;

/** ByteQuadsCanonicalizer.java */
final class ByteQuadsCanonicalizer$TableInfo {
    public final int count;
    public final int longNameOffset;
    public final int[] mainHash;
    public final String[] names;
    public final int size;
    public final int spilloverEnd;
    public final int tertiaryShift;

    public ByteQuadsCanonicalizer$TableInfo(int value, int value2, int value3, int[] array, String[] array2, int value4, int value5) {
        this.size = value;
        this.count = value2;
        this.tertiaryShift = value3;
        this.mainHash = array;
        this.names = array2;
        this.spilloverEnd = value4;
        this.longNameOffset = value5;
    }

    public ByteQuadsCanonicalizer$TableInfo(com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
        int value = byteQuadsCanonicalizer._hashSize;
        this.size = value;
        int value2 = byteQuadsCanonicalizer._count;
        this.count = value2;
        int value3 = byteQuadsCanonicalizer._tertiaryShift;
        this.tertiaryShift = value3;
        int[] array = byteQuadsCanonicalizer._hashArea;
        this.mainHash = array;
        String[] array2 = byteQuadsCanonicalizer._names;
        this.names = array2;
        int value4 = byteQuadsCanonicalizer._spilloverEnd;
        this.spilloverEnd = value4;
        int value5 = byteQuadsCanonicalizer._longNameOffset;
        this.longNameOffset = value5;
    }

    public static com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo createInitial(int value) {
        int value2 = (value << 3);
        int value3 = com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer._calcTertiaryShift(value);
        int[] array = new int[value2];
        int value4 = (value << 1);
        String[] array2 = new String[value4];
        int value5 = (value2 - value);
        com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo tableInfo = new com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo(value, 0, value3, array, array2, value5, value2);
        return tableInfo;
    }
}
