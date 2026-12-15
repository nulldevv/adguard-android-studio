package com.fasterxml.jackson.databind.util;

/** NameTransformer.java */
final class NameTransformer$3 extends NameTransformer {
    final String val$suffix;

    public NameTransformer$3(String val$suffix) {
        this.val$suffix = val$suffix;
    }

    public String reverse(String text) {
        return text.endsWith(this.val$suffix) ? text.substring(0, text.length() - this.val$suffix.length()) : null;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("[SuffixTransformer('");
        builder.append(this.val$suffix);
        builder.append("')]");
        return builder.toString();
    }

    public String transform(String text) {
        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.append(this.val$suffix);
        return builder.toString();
    }
}
