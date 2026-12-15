package com.fasterxml.jackson.databind.util;

/** NameTransformer.java */
final class NameTransformer$1 extends NameTransformer {
    final String val$prefix;
    final String val$suffix;

    public NameTransformer$1(String val$prefix, String val$suffix) {
        this.val$prefix = val$prefix;
        this.val$suffix = val$suffix;
    }

    public String reverse(String text) {
        if (text.startsWith(this.val$prefix)) {
            text = text.substring(this.val$prefix.length());
            if (text.endsWith(this.val$suffix)) {
                return text.substring(0, text.length() - this.val$suffix.length());
            }
        }

        return null;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("[PreAndSuffixTransformer('");
        builder.append(this.val$prefix);
        builder.append("','");
        builder.append(this.val$suffix);
        builder.append("')]");
        return builder.toString();
    }

    public String transform(String text) {
        StringBuilder builder = new StringBuilder();
        builder.append(this.val$prefix);
        builder.append(text);
        builder.append(this.val$suffix);
        return builder.toString();
    }
}
