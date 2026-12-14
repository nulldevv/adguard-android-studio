package com.fasterxml.jackson.core.io;

/** JsonEOFException.java */
public class JsonEOFException extends com.fasterxml.jackson.core.JsonParseException {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.core.JsonToken _token;

    public JsonEOFException(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.core.JsonToken jsonToken, String text) {
        super(jsonParser, text);
        this._token = jsonToken;
    }

    public com.fasterxml.jackson.core.JsonToken getTokenBeingDecoded() {
        return this._token;
    }
}
