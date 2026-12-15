package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonPointer;

public class JsonPointerBasedFilter extends TokenFilter {
    protected final JsonPointer _pathToMatch;

    public JsonPointerBasedFilter(JsonPointer jsonPointer) {
        this._pathToMatch = jsonPointer;
    }

    public JsonPointerBasedFilter(String text) {
        this(JsonPointer.compile(text));
    }

    public boolean _includeScalar() {
        return this._pathToMatch.matches();
    }

    public TokenFilter filterStartArray() {
        return this;
    }

    public TokenFilter filterStartObject() {
        return this;
    }

    public TokenFilter includeElement(int number) {
        JsonPointer jsonPointer = this._pathToMatch.matchElement(number);
        if (jsonPointer == null) {
            return null;
        } else {
            return (TokenFilter)(jsonPointer.matches() ? TokenFilter.INCLUDE_ALL : new JsonPointerBasedFilter(jsonPointer));
        }
    }

    public TokenFilter includeProperty(String text) {
        JsonPointer jsonPointer = this._pathToMatch.matchProperty(text);
        if (jsonPointer == null) {
            return null;
        } else {
            return (TokenFilter)(jsonPointer.matches() ? TokenFilter.INCLUDE_ALL : new JsonPointerBasedFilter(jsonPointer));
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("[JsonPointerFilter at: ");
        builder.append(this._pathToMatch);
        builder.append("]");
        return builder.toString();
    }
}
