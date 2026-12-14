package org.jsoup.parser;

/** Token.java */
public final class i$b extends org.jsoup.parser.i$c {
    public i$b(String text) {
        super();
        this.p(text);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<![CDATA[");
        String text = this.q();
        stringBuilder.append(text);
        stringBuilder.append("]]>");
        return stringBuilder.toString();
    }
}
