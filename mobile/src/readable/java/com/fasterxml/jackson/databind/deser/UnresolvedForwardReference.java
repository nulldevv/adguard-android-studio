package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class UnresolvedForwardReference extends JsonMappingException {
    private static final long serialVersionUID = 1L;
    private ReadableObjectId _roid;
    private List _unresolvedIds;

    public UnresolvedForwardReference(JsonParser jsonParser, String text) {
        super(jsonParser, text);
        this._unresolvedIds = new ArrayList();
    }

    public UnresolvedForwardReference(JsonParser jsonParser, String text, JsonLocation jsonLocation, ReadableObjectId readableObjectId) {
        super(jsonParser, text, jsonLocation);
        this._roid = readableObjectId;
    }

    public UnresolvedForwardReference(String text) {
        super(text);
        this._unresolvedIds = new ArrayList();
    }

    public UnresolvedForwardReference(String text, JsonLocation jsonLocation, ReadableObjectId readableObjectId) {
        super(text, jsonLocation);
        this._roid = readableObjectId;
    }

    public void addUnresolvedId(Object value, Class type, JsonLocation jsonLocation) {
        this._unresolvedIds.add(new UnresolvedId(value, type, jsonLocation));
    }

    public String getMessage() {
        String message = super.getMessage();
        if (this._unresolvedIds == null) {
            return message;
        } else {
            StringBuilder builder = new StringBuilder(message);
            Iterator iterator = this._unresolvedIds.iterator();

            while (iterator.hasNext()) {
                builder.append(((UnresolvedId)iterator.next()).toString());
                if (iterator.hasNext()) {
                    builder.append(", ");
                }
            }

            builder.append('.');
            return builder.toString();
        }
    }

    public ReadableObjectId getRoid() {
        return this._roid;
    }

    public Object getUnresolvedId() {
        return this._roid.getKey().key;
    }

    public List getUnresolvedIds() {
        return this._unresolvedIds;
    }
}
