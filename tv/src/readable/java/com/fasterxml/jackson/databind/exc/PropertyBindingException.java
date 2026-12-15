package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public abstract class PropertyBindingException extends MismatchedInputException {
    private static final int MAX_DESC_LENGTH = 1000;
    protected transient String _propertiesAsString;
    protected final Collection _propertyIds;
    protected final String _propertyName;
    protected final Class _referringClass;

    public PropertyBindingException(JsonParser jsonParser, String text, JsonLocation jsonLocation, Class type, String text2, Collection collection) {
        super(jsonParser, text, jsonLocation);
        this._referringClass = type;
        this._propertyName = text2;
        this._propertyIds = collection;
    }

    public PropertyBindingException(String text, JsonLocation jsonLocation, Class type, String text2, Collection collection) {
        this(null, text, jsonLocation, type, text2, collection);
    }

    public Collection getKnownPropertyIds() {
        Collection collection = this._propertyIds;
        return collection == null ? null : Collections.unmodifiableCollection(collection);
    }

    public String getMessageSuffix() {
        String text = this._propertiesAsString;
        String text2 = text;
        if (text == null) {
            text2 = text;
            if (this._propertyIds != null) {
                StringBuilder builder = new StringBuilder(100);
                int number = this._propertyIds.size();
                if (number == 1) {
                    builder.append(" (one known property: \"");
                    builder.append(String.valueOf(this._propertyIds.iterator().next()));
                    builder.append('"');
                } else {
                    builder.append(" (");
                    builder.append(number);
                    builder.append(" known properties: ");
                    Iterator iterator = this._propertyIds.iterator();

                    while (iterator.hasNext()) {
                        builder.append('"');
                        builder.append(String.valueOf(iterator.next()));
                        builder.append('"');
                        if (builder.length() > 1000) {
                            builder.append(" [truncated]");
                            break;
                        }

                        if (iterator.hasNext()) {
                            builder.append(", ");
                        }
                    }
                }

                builder.append("])");
                text2 = builder.toString();
                this._propertiesAsString = text2;
            }
        }

        return text2;
    }

    public String getPropertyName() {
        return this._propertyName;
    }

    public Class getReferringClass() {
        return this._referringClass;
    }
}
