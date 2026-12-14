package org.jsoup.parser;

/** Token.java */
public final class i$g extends org.jsoup.parser.i$i {
    public i$g() {
        super();
        org.jsoup.parser.i$j item = org.jsoup.parser.i$j.EndTag;
        this.a = item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("</");
        String text = this.b;
        if (text == null) {
            stringBuilder.append("(unset)");
            stringBuilder.append(">");
            return stringBuilder.toString();
        }
        stringBuilder.append(text);
        stringBuilder.append(">");
        return stringBuilder.toString();
    }
}
