package com.fasterxml.jackson.core;

public class JsonProcessingException extends JacksonException {
    private static final long serialVersionUID = 123L;
    protected JsonLocation _location;

    public JsonProcessingException(String text) {
        super(text);
    }

    public JsonProcessingException(String text, JsonLocation jsonLocation) {
        this(text, jsonLocation, null);
    }

    public JsonProcessingException(String text, JsonLocation jsonLocation, Throwable error) {
        super(text, error);
        this._location = jsonLocation;
    }

    public JsonProcessingException(String text, Throwable error) {
        this(text, null, error);
    }

    public JsonProcessingException(Throwable error) {
        this(null, null, error);
    }

    public void clearLocation() {
        this._location = null;
    }

    public JsonLocation getLocation() {
        return this._location;
    }

    public String getMessage() {
        String message = super.getMessage();
        String text = message;
        if (message == null) {
            text = "N/A";
        }

        JsonLocation location = this.getLocation();
        String messageSuffix = this.getMessageSuffix();
        if (location == null && messageSuffix == null) {
            return text;
        } else {
            StringBuilder builder = new StringBuilder(100);
            builder.append(text);
            if (messageSuffix != null) {
                builder.append(messageSuffix);
            }

            if (location != null) {
                builder.append('\n');
                builder.append(" at ");
                builder.append(location.toString());
            }

            return builder.toString();
        }
    }

    public String getMessageSuffix() {
        return null;
    }

    public String getOriginalMessage() {
        return super.getMessage();
    }

    public Object getProcessor() {
        return null;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.getClass().getName());
        builder.append(": ");
        builder.append(this.getMessage());
        return builder.toString();
    }
}
