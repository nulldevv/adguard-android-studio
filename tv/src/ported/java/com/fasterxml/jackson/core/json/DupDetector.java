package com.fasterxml.jackson.core.json;

/** DupDetector.java */
public class DupDetector {
    protected String _firstName;
    protected String _secondName;
    protected java.util.HashSet _seen;
    protected final Object _source;

    private DupDetector(Object object) {
        this._source = object;
    }

    public static com.fasterxml.jackson.core.json.DupDetector rootDetector(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        return new com.fasterxml.jackson.core.json.DupDetector((Object) jsonGenerator);
    }

    public static com.fasterxml.jackson.core.json.DupDetector rootDetector(com.fasterxml.jackson.core.JsonParser jsonParser) {
        return new com.fasterxml.jackson.core.json.DupDetector((Object) jsonParser);
    }

    public com.fasterxml.jackson.core.json.DupDetector child() {
        Object object = this._source;
        return new com.fasterxml.jackson.core.json.DupDetector(object);
    }

    public com.fasterxml.jackson.core.JsonLocation findLocation() {
        Object object = this._source;
        boolean flag = object instanceof com.fasterxml.jackson.core.JsonParser;
        if (!flag) {
            return null;
        }
        com.fasterxml.jackson.core.JsonParser jsonParser = (com.fasterxml.jackson.core.JsonParser) object;
        return jsonParser.getCurrentLocation();
    }

    public Object getSource() {
        return this._source;
    }

    public boolean isDup(String text) {
        String text2 = this._firstName;
        if (text2 != null) {
            boolean flag = text.equals((Object) text2);
            if (!flag) {
                String text3 = this._secondName;
                if (text3 != null) {
                    boolean flag2 = text.equals((Object) text3);
                    if (!flag2) {
                        java.util.HashSet hashSet = this._seen;
                        if (hashSet != null) {
                            java.util.HashSet hashSet2 = this._seen;
                            boolean flag3 = hashSet2.add((Object) text);
                            return (flag3 ^ true);
                        }
                        java.util.HashSet hashSet3 = new java.util.HashSet(16);
                        this._seen = hashSet3;
                        String text4 = this._firstName;
                        hashSet3.add((Object) text4);
                        java.util.HashSet hashSet4 = this._seen;
                        String text5 = this._secondName;
                        hashSet4.add((Object) text5);
                        java.util.HashSet hashSet5 = this._seen;
                        boolean flag4 = hashSet5.add((Object) text);
                        return (flag4 ^ true);
                    }
                    return true;
                }
                this._secondName = text;
                return false;
            }
            return true;
        }
        this._firstName = text;
        return false;
    }

    public void reset() {
        this._firstName = null;
        this._secondName = null;
        this._seen = null;
    }
}
