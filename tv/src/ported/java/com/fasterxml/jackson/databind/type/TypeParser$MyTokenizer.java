package com.fasterxml.jackson.databind.type;

/** TypeParser.java */
final class TypeParser$MyTokenizer extends java.util.StringTokenizer {
    protected int _index;
    protected final String _input;
    protected String _pushbackToken;

    public TypeParser$MyTokenizer(String text) {
        super(text, "<,>", true);
        this._input = text;
    }

    public String getAllInput() {
        return this._input;
    }

    public String getRemainingInput() {
        String text = this._input;
        int value = this._index;
        return text.substring(value);
    }

    public boolean hasMoreTokens() {
        String text = this._pushbackToken;
        if (text != null) {
            return true;
        }
        boolean flag = super.hasMoreTokens();
        if (!flag) {
            return false;
        }
        return true;
    }

    public String nextToken() {
        String text = this._pushbackToken;
        if (text == null) {
            String text2 = super.nextToken();
            int value = this._index;
            int value2 = text2.length();
            int value3 = (value + value2);
            this._index = value3;
            return text2.trim();
        }
        this._pushbackToken = null;
        return text;
    }

    public void pushBack(String text) {
        this._pushbackToken = text;
    }
}
