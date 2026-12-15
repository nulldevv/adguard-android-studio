package com.fasterxml.jackson.databind.util;

/** NameTransformer.java */
final class NameTransformer$2 extends NameTransformer {
    final String val$prefix;

    public NameTransformer$2(String val$prefix) {
        this.val$prefix = val$prefix;
    }

    public String reverse(String text) {
        return text.startsWith(this.val$prefix) ? text.substring(this.val$prefix.length()) : null;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("[PrefixTransformer('");
        builder.append(this.val$prefix);
        builder.append("')]");
        return builder.toString();
    }

    public String transform(String text) {
        StringBuilder builder = new StringBuilder();
        builder.append(this.val$prefix);
        builder.append(text);
        return builder.toString();
    }
}
