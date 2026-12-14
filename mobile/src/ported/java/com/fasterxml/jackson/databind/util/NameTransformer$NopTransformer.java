package com.fasterxml.jackson.databind.util;

/** NameTransformer.java */
public final class NameTransformer$NopTransformer extends com.fasterxml.jackson.databind.util.NameTransformer implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public NameTransformer$NopTransformer() {
        super();
    }

    public String reverse(String text) {
        return text;
    }

    public String transform(String text) {
        return text;
    }
}
