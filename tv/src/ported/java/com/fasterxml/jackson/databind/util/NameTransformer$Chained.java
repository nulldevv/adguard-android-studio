package com.fasterxml.jackson.databind.util;

/** NameTransformer.java */
public class NameTransformer$Chained extends com.fasterxml.jackson.databind.util.NameTransformer implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.util.NameTransformer _t1;
    protected final com.fasterxml.jackson.databind.util.NameTransformer _t2;

    public NameTransformer$Chained(com.fasterxml.jackson.databind.util.NameTransformer nameTransformer, com.fasterxml.jackson.databind.util.NameTransformer nameTransformer2) {
        super();
        this._t1 = nameTransformer;
        this._t2 = nameTransformer2;
    }

    public String reverse(String text) {
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer = this._t1;
        String text2 = nameTransformer.reverse(text);
        if (text2 == null) {
            return text2;
        }
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer2 = this._t2;
        return nameTransformer2.reverse(text2);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[ChainedTransformer(");
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer = this._t1;
        stringBuilder.append((Object) nameTransformer);
        stringBuilder.append(", ");
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer2 = this._t2;
        stringBuilder.append((Object) nameTransformer2);
        stringBuilder.append(")]");
        return stringBuilder.toString();
    }

    public String transform(String text) {
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer = this._t1;
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer2 = this._t2;
        String text2 = nameTransformer2.transform(text);
        return nameTransformer.transform(text2);
    }
}
