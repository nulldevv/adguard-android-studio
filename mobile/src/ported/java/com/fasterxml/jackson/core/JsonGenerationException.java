package com.fasterxml.jackson.core;

/** JsonGenerationException.java */
public class JsonGenerationException extends com.fasterxml.jackson.core.JsonProcessingException {
    private static final long serialVersionUID = 123L;
    protected transient com.fasterxml.jackson.core.JsonGenerator _processor;

    public JsonGenerationException(String text) {
        super(text, (com.fasterxml.jackson.core.JsonLocation) null);
    }

    public JsonGenerationException(String text, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        super(text, (com.fasterxml.jackson.core.JsonLocation) null);
        this._processor = jsonGenerator;
    }

    public JsonGenerationException(String text, Throwable throwable) {
        super(text, (com.fasterxml.jackson.core.JsonLocation) null, throwable);
    }

    public JsonGenerationException(String text, Throwable throwable, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        super(text, (com.fasterxml.jackson.core.JsonLocation) null, throwable);
        this._processor = jsonGenerator;
    }

    public JsonGenerationException(Throwable throwable) {
        super(throwable);
    }

    public JsonGenerationException(Throwable throwable, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        super(throwable);
        this._processor = jsonGenerator;
    }

    public com.fasterxml.jackson.core.JsonGenerator getProcessorTyped() {
        return this._processor;
    }

    public Object getProcessor() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.getProcessorTyped();
        return jsonGenerator;
    }

    public com.fasterxml.jackson.core.JsonGenerationException withGenerator(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this._processor = jsonGenerator;
        return this;
    }
}
