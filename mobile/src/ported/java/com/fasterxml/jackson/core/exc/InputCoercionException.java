package com.fasterxml.jackson.core.exc;

/** InputCoercionException.java */
public class InputCoercionException extends com.fasterxml.jackson.core.exc.StreamReadException {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.core.JsonToken _inputType;
    protected final Class _targetType;

    public InputCoercionException(com.fasterxml.jackson.core.JsonParser jsonParser, String text, com.fasterxml.jackson.core.JsonToken jsonToken, Class type) {
        super(jsonParser, text);
        this._inputType = jsonToken;
        this._targetType = type;
    }

    public com.fasterxml.jackson.core.JsonToken getInputType() {
        return this._inputType;
    }

    public Class getTargetType() {
        return this._targetType;
    }

    public com.fasterxml.jackson.core.exc.InputCoercionException withParserTyped(com.fasterxml.jackson.core.JsonParser jsonParser) {
        this._processor = jsonParser;
        return this;
    }

    public com.fasterxml.jackson.core.exc.StreamReadException withParser(com.fasterxml.jackson.core.JsonParser jsonParser) {
        com.fasterxml.jackson.core.exc.InputCoercionException inputCoercionException = this.withParserTyped(jsonParser);
        return inputCoercionException;
    }

    public com.fasterxml.jackson.core.exc.InputCoercionException withRequestPayloadTyped(com.fasterxml.jackson.core.util.RequestPayload requestPayload) {
        this._requestPayload = requestPayload;
        return this;
    }

    public com.fasterxml.jackson.core.exc.StreamReadException withRequestPayload(com.fasterxml.jackson.core.util.RequestPayload requestPayload) {
        com.fasterxml.jackson.core.exc.InputCoercionException inputCoercionException = this.withRequestPayloadTyped(requestPayload);
        return inputCoercionException;
    }
}
