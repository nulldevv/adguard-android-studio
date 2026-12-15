package org.jsoup.parser;

/** XmlTreeBuilder.java */
public class n$a {
    private n$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[i$j.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[i$j.StartTag.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[i$j.EndTag.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[i$j.Comment.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[i$j.Character.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[i$j.Doctype.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[i$j.EOF.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
