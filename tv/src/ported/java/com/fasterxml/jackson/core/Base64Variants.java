package com.fasterxml.jackson.core;

/** Base64Variants.java */
public final class Base64Variants {
    public static final com.fasterxml.jackson.core.Base64Variant MIME;
    public static final com.fasterxml.jackson.core.Base64Variant MIME_NO_LINEFEEDS;
    public static final com.fasterxml.jackson.core.Base64Variant MODIFIED_FOR_URL;
    public static final com.fasterxml.jackson.core.Base64Variant PEM;
    static final String STD_BASE64_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

    static {
        com.fasterxml.jackson.core.Base64Variant base64Variant = new com.fasterxml.jackson.core.Base64Variant("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, (char) 61, 76);
        MIME = base64Variant;
        com.fasterxml.jackson.core.Base64Variant base64Variant2 = new com.fasterxml.jackson.core.Base64Variant(base64Variant, "MIME-NO-LINEFEEDS", 0x7fffffff);
        MIME_NO_LINEFEEDS = base64Variant2;
        com.fasterxml.jackson.core.Base64Variant base64Variant3 = new com.fasterxml.jackson.core.Base64Variant(base64Variant, "PEM", true, (char) 61, 64);
        PEM = base64Variant3;
        StringBuilder stringBuilder = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        int value = stringBuilder.indexOf("+");
        stringBuilder.setCharAt(value, (char) 45);
        int value2 = stringBuilder.indexOf("/");
        stringBuilder.setCharAt(value2, (char) 95);
        String text = stringBuilder.toString();
        com.fasterxml.jackson.core.Base64Variant base64Variant4 = new com.fasterxml.jackson.core.Base64Variant("MODIFIED-FOR-URL", text, false, (char) 0, 0x7fffffff);
        MODIFIED_FOR_URL = base64Variant4;
    }

    public Base64Variants() {}

    public static com.fasterxml.jackson.core.Base64Variant getDefaultVariant() {
        return com.fasterxml.jackson.core.Base64Variants.MIME_NO_LINEFEEDS;
    }

    public static com.fasterxml.jackson.core.Base64Variant valueOf(String text) {
        com.fasterxml.jackson.core.Base64Variant base64Variant = com.fasterxml.jackson.core.Base64Variants.MIME;
        String text2 = base64Variant._name;
        boolean flag = text2.equals((Object) text);
        if (!flag) {
            com.fasterxml.jackson.core.Base64Variant base64Variant2 = com.fasterxml.jackson.core.Base64Variants.MIME_NO_LINEFEEDS;
            String text3 = base64Variant2._name;
            boolean flag2 = text3.equals((Object) text);
            if (!flag2) {
                com.fasterxml.jackson.core.Base64Variant base64Variant3 = com.fasterxml.jackson.core.Base64Variants.PEM;
                String text4 = base64Variant3._name;
                boolean flag3 = text4.equals((Object) text);
                if (!flag3) {
                    com.fasterxml.jackson.core.Base64Variant base64Variant4 = com.fasterxml.jackson.core.Base64Variants.MODIFIED_FOR_URL;
                    String text5 = base64Variant4._name;
                    boolean flag4 = text5.equals((Object) text);
                    if (!flag4) {
                        if (text != null) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("\'");
                            stringBuilder.append(text);
                            stringBuilder.append("\'");
                            String text6 = stringBuilder.toString();
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("No Base64Variant with name ");
                            stringBuilder2.append(text6);
                            String text7 = stringBuilder2.toString();
                            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text7);
                            throw illegalArgumentException;
                        }
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("No Base64Variant with name ");
                        stringBuilder3.append("<null>");
                        String text8 = stringBuilder3.toString();
                        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text8);
                        throw illegalArgumentException2;
                    }
                    return base64Variant4;
                }
                return base64Variant3;
            }
            return base64Variant2;
        }
        return base64Variant;
    }
}
