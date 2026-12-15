package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;

public class StackTraceElementDeserializer extends StdScalarDeserializer {
    private static final long serialVersionUID = 1L;

    public StackTraceElementDeserializer() {
        super(StackTraceElement.class);
    }

    public StackTraceElement constructValue(DeserializationContext deserializationContext, String text, String text2, String text3, int number, String text4, String text5) {
        return this.constructValue(deserializationContext, text, text2, text3, number, text4, text5, null);
    }

    public StackTraceElement constructValue(DeserializationContext deserializationContext, String text, String text2, String text3, int number, String text4, String text5, String text6) {
        return new StackTraceElement(text, text2, text3, number);
    }

    public StackTraceElement deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonToken jsonToken = jsonParser.currentToken();
        if (jsonToken == JsonToken.START_OBJECT) {
            String text = null;
            String text2 = null;
            String text3 = text2;
            String text4 = "";
            String text5 = "";
            String text6 = text5;
            int intValue = -1;

            while (true) {
                JsonToken jsonToken2 = jsonParser.nextValue();
                if (jsonToken2 == JsonToken.END_OBJECT) {
                    return this.constructValue(deserializationContext, text4, text5, text6, intValue, text, text2, text3);
                }

                String text7 = jsonParser.currentName();
                int number;
                String text8;
                String text9;
                String text10;
                String text11;
                String text12;
                String text13;
                if ("className".equals(text7)) {
                    text13 = jsonParser.getText();
                    text8 = text5;
                    text9 = text6;
                    number = intValue;
                    text10 = text;
                    text11 = text2;
                    text12 = text3;
                } else if ("classLoaderName".equals(text7)) {
                    text12 = jsonParser.getText();
                    text13 = text4;
                    text8 = text5;
                    text9 = text6;
                    number = intValue;
                    text10 = text;
                    text11 = text2;
                } else if ("fileName".equals(text7)) {
                    text9 = jsonParser.getText();
                    text13 = text4;
                    text8 = text5;
                    number = intValue;
                    text10 = text;
                    text11 = text2;
                    text12 = text3;
                } else if ("lineNumber".equals(text7)) {
                    if (jsonToken2.isNumeric()) {
                        intValue = jsonParser.getIntValue();
                    } else {
                        intValue = this._parseIntPrimitive(jsonParser, deserializationContext);
                    }

                    text13 = text4;
                    text8 = text5;
                    text9 = text6;
                    number = intValue;
                    text10 = text;
                    text11 = text2;
                    text12 = text3;
                } else if ("methodName".equals(text7)) {
                    text8 = jsonParser.getText();
                    text13 = text4;
                    text9 = text6;
                    number = intValue;
                    text10 = text;
                    text11 = text2;
                    text12 = text3;
                } else if ("nativeMethod".equals(text7)) {
                    text13 = text4;
                    text8 = text5;
                    text9 = text6;
                    number = intValue;
                    text10 = text;
                    text11 = text2;
                    text12 = text3;
                } else if ("moduleName".equals(text7)) {
                    text10 = jsonParser.getText();
                    text13 = text4;
                    text8 = text5;
                    text9 = text6;
                    number = intValue;
                    text11 = text2;
                    text12 = text3;
                } else if ("moduleVersion".equals(text7)) {
                    text11 = jsonParser.getText();
                    text13 = text4;
                    text8 = text5;
                    text9 = text6;
                    number = intValue;
                    text10 = text;
                    text12 = text3;
                } else {
                    text13 = text4;
                    text8 = text5;
                    text9 = text6;
                    number = intValue;
                    text10 = text;
                    text11 = text2;
                    text12 = text3;
                    if (!"declaringClass".equals(text7)) {
                        if ("format".equals(text7)) {
                            text13 = text4;
                            text8 = text5;
                            text9 = text6;
                            number = intValue;
                            text10 = text;
                            text11 = text2;
                            text12 = text3;
                        } else {
                            this.handleUnknownProperty(jsonParser, deserializationContext, super._valueClass, text7);
                            text12 = text3;
                            text11 = text2;
                            text10 = text;
                            number = intValue;
                            text9 = text6;
                            text8 = text5;
                            text13 = text4;
                        }
                    }
                }

                jsonParser.skipChildren();
                text4 = text13;
                text5 = text8;
                text6 = text9;
                intValue = number;
                text = text10;
                text2 = text11;
                text3 = text12;
            }
        } else if (jsonToken == JsonToken.START_ARRAY && deserializationContext.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            jsonParser.nextToken();
            StackTraceElement stackTraceElement = this.deserialize(jsonParser, deserializationContext);
            if (jsonParser.nextToken() != JsonToken.END_ARRAY) {
                this.handleMissingEndArrayForSingle(jsonParser, deserializationContext);
            }

            return stackTraceElement;
        } else {
            return (StackTraceElement)deserializationContext.handleUnexpectedToken(super._valueClass, jsonParser);
        }
    }
}
