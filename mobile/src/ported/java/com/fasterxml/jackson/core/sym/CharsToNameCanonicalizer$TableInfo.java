package com.fasterxml.jackson.core.sym;

/** CharsToNameCanonicalizer.java */
final class CharsToNameCanonicalizer$TableInfo {
    final com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[] buckets;
    final int longestCollisionList;
    final int size;
    final String[] symbols;

    public CharsToNameCanonicalizer$TableInfo(int value, int value2, String[] array, com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[] array2) {
        this.size = value;
        this.longestCollisionList = value2;
        this.symbols = array;
        this.buckets = array2;
    }

    public CharsToNameCanonicalizer$TableInfo(com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer charsToNameCanonicalizer) {
        int value = charsToNameCanonicalizer._size;
        this.size = value;
        int value2 = charsToNameCanonicalizer._longestCollisionList;
        this.longestCollisionList = value2;
        String[] array = charsToNameCanonicalizer._symbols;
        this.symbols = array;
        com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[] array2 = charsToNameCanonicalizer._buckets;
        this.buckets = array2;
    }

    public static com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo createInitial(int value) {
        String[] array = new String[value];
        int value2 = (value >> 1);
        com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[] array2 = new com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket[value2];
        return new com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo(0, 0, array, array2);
    }
}
