package com.fasterxml.jackson.databind.jsontype.impl;

/** AsArrayTypeDeserializer.java */
public class AsArrayTypeDeserializer extends com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public AsArrayTypeDeserializer(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver, String text, boolean flag, com.fasterxml.jackson.databind.JavaType javaType2) {
        super(javaType, typeIdResolver, text, flag, javaType2);
    }

    public AsArrayTypeDeserializer(com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer asArrayTypeDeserializer, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        super((com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) asArrayTypeDeserializer, beanProperty);
    }

    public Object _deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        boolean flag = jsonParser.canReadTypeId();
        if (!flag) {
            boolean flag2 = jsonParser.isExpectedStartArrayToken();
            String text = this._locateTypeId(jsonParser, deserializationContext);
            com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._findDeserializer(deserializationContext, text);
            boolean flag3 = this._typeIdVisible;
            if (!flag3) {
                if (!flag2) {
                    Object object = jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    if (!flag2) {
                        return object;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken2 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken == jsonToken2) {
                        return object;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType = this.baseType();
                    Object[] array = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType, jsonToken2, "expected closing END_ARRAY after type information and deserialized value", array);
                    return object;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken3 = jsonParser.currentToken();
                com.fasterxml.jackson.core.JsonToken jsonToken4 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken3 != jsonToken4) {
                    Object object2 = jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    if (!flag2) {
                        return object2;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken5 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken6 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken5 == jsonToken6) {
                        return object2;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType2 = this.baseType();
                    Object[] array2 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType2, jsonToken6, "expected closing END_ARRAY after type information and deserialized value", array2);
                    return object2;
                }
                return jsonDeserializer.getNullValue(deserializationContext);
            }
            boolean flag4 = this._usesExternalId();
            if (flag4) {
                if (!flag2) {
                    Object object3 = jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    if (!flag2) {
                        return object3;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken7 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken8 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken7 == jsonToken8) {
                        return object3;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType3 = this.baseType();
                    Object[] array3 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType3, jsonToken8, "expected closing END_ARRAY after type information and deserialized value", array3);
                    return object3;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken9 = jsonParser.currentToken();
                com.fasterxml.jackson.core.JsonToken jsonToken10 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken9 != jsonToken10) {
                    Object object4 = jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    if (!flag2) {
                        return object4;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken11 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken12 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken11 == jsonToken12) {
                        return object4;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType4 = this.baseType();
                    Object[] array4 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType4, jsonToken12, "expected closing END_ARRAY after type information and deserialized value", array4);
                    return object4;
                }
                return jsonDeserializer.getNullValue(deserializationContext);
            }
            com.fasterxml.jackson.core.JsonToken jsonToken13 = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
            boolean flag5 = jsonParser.hasToken(jsonToken13);
            if (!flag5) {
                if (!flag2) {
                    Object object5 = jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    if (!flag2) {
                        return object5;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken14 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken15 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken14 == jsonToken15) {
                        return object5;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType5 = this.baseType();
                    Object[] array5 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType5, jsonToken15, "expected closing END_ARRAY after type information and deserialized value", array5);
                    return object5;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken16 = jsonParser.currentToken();
                com.fasterxml.jackson.core.JsonToken jsonToken17 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken16 != jsonToken17) {
                    Object object6 = jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    if (!flag2) {
                        return object6;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken18 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken19 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken18 == jsonToken19) {
                        return object6;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType6 = this.baseType();
                    Object[] array6 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType6, jsonToken19, "expected closing END_ARRAY after type information and deserialized value", array6);
                    return object6;
                }
                return jsonDeserializer.getNullValue(deserializationContext);
            }
            com.fasterxml.jackson.databind.util.TokenBuffer tokenBuffer = new com.fasterxml.jackson.databind.util.TokenBuffer((com.fasterxml.jackson.core.ObjectCodec) null, false);
            tokenBuffer.writeStartObject();
            String text2 = this._typePropertyName;
            tokenBuffer.writeFieldName(text2);
            tokenBuffer.writeString(text);
            jsonParser.clearCurrentToken();
            com.fasterxml.jackson.core.JsonParser jsonParser2 = tokenBuffer.asParser(jsonParser);
            com.fasterxml.jackson.core.util.JsonParserSequence jsonParserSequence = com.fasterxml.jackson.core.util.JsonParserSequence.createFlattened(false, jsonParser2, jsonParser);
            ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence).nextToken();
            if (!flag2) {
                Object object7 = jsonDeserializer.deserialize((com.fasterxml.jackson.core.JsonParser) jsonParserSequence, deserializationContext);
                if (!flag2) {
                    return object7;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken20 = ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence).nextToken();
                com.fasterxml.jackson.core.JsonToken jsonToken21 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken20 == jsonToken21) {
                    return object7;
                }
                com.fasterxml.jackson.databind.JavaType javaType7 = this.baseType();
                Object[] array7 = new Object[0];
                deserializationContext.reportWrongTokenException(javaType7, jsonToken21, "expected closing END_ARRAY after type information and deserialized value", array7);
                return object7;
            }
            com.fasterxml.jackson.core.JsonToken jsonToken22 = ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence).currentToken();
            com.fasterxml.jackson.core.JsonToken jsonToken23 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
            if (jsonToken22 != jsonToken23) {
                Object object8 = jsonDeserializer.deserialize((com.fasterxml.jackson.core.JsonParser) jsonParserSequence, deserializationContext);
                if (!flag2) {
                    return object8;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken24 = ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence).nextToken();
                com.fasterxml.jackson.core.JsonToken jsonToken25 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken24 == jsonToken25) {
                    return object8;
                }
                com.fasterxml.jackson.databind.JavaType javaType8 = this.baseType();
                Object[] array8 = new Object[0];
                deserializationContext.reportWrongTokenException(javaType8, jsonToken25, "expected closing END_ARRAY after type information and deserialized value", array8);
                return object8;
            }
            return jsonDeserializer.getNullValue(deserializationContext);
        }
        Object object9 = jsonParser.getTypeId();
        if (object9 == null) {
            boolean flag6 = jsonParser.isExpectedStartArrayToken();
            String text3 = this._locateTypeId(jsonParser, deserializationContext);
            com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer2 = this._findDeserializer(deserializationContext, text3);
            boolean flag7 = this._typeIdVisible;
            if (!flag7) {
                if (!flag6) {
                    Object object10 = jsonDeserializer2.deserialize(jsonParser, deserializationContext);
                    if (!flag6) {
                        return object10;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken26 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken27 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken26 == jsonToken27) {
                        return object10;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType9 = this.baseType();
                    Object[] array9 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType9, jsonToken27, "expected closing END_ARRAY after type information and deserialized value", array9);
                    return object10;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken28 = jsonParser.currentToken();
                com.fasterxml.jackson.core.JsonToken jsonToken29 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken28 != jsonToken29) {
                    Object object11 = jsonDeserializer2.deserialize(jsonParser, deserializationContext);
                    if (!flag6) {
                        return object11;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken30 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken31 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken30 == jsonToken31) {
                        return object11;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType10 = this.baseType();
                    Object[] array10 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType10, jsonToken31, "expected closing END_ARRAY after type information and deserialized value", array10);
                    return object11;
                }
                return jsonDeserializer2.getNullValue(deserializationContext);
            }
            boolean flag8 = this._usesExternalId();
            if (flag8) {
                if (!flag6) {
                    Object object12 = jsonDeserializer2.deserialize(jsonParser, deserializationContext);
                    if (!flag6) {
                        return object12;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken32 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken33 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken32 == jsonToken33) {
                        return object12;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType11 = this.baseType();
                    Object[] array11 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType11, jsonToken33, "expected closing END_ARRAY after type information and deserialized value", array11);
                    return object12;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken34 = jsonParser.currentToken();
                com.fasterxml.jackson.core.JsonToken jsonToken35 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken34 != jsonToken35) {
                    Object object13 = jsonDeserializer2.deserialize(jsonParser, deserializationContext);
                    if (!flag6) {
                        return object13;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken36 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken37 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken36 == jsonToken37) {
                        return object13;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType12 = this.baseType();
                    Object[] array12 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType12, jsonToken37, "expected closing END_ARRAY after type information and deserialized value", array12);
                    return object13;
                }
                return jsonDeserializer2.getNullValue(deserializationContext);
            }
            com.fasterxml.jackson.core.JsonToken jsonToken38 = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
            boolean flag9 = jsonParser.hasToken(jsonToken38);
            if (!flag9) {
                if (!flag6) {
                    Object object14 = jsonDeserializer2.deserialize(jsonParser, deserializationContext);
                    if (!flag6) {
                        return object14;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken39 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken40 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken39 == jsonToken40) {
                        return object14;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType13 = this.baseType();
                    Object[] array13 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType13, jsonToken40, "expected closing END_ARRAY after type information and deserialized value", array13);
                    return object14;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken41 = jsonParser.currentToken();
                com.fasterxml.jackson.core.JsonToken jsonToken42 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken41 != jsonToken42) {
                    Object object15 = jsonDeserializer2.deserialize(jsonParser, deserializationContext);
                    if (!flag6) {
                        return object15;
                    }
                    com.fasterxml.jackson.core.JsonToken jsonToken43 = jsonParser.nextToken();
                    com.fasterxml.jackson.core.JsonToken jsonToken44 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (jsonToken43 == jsonToken44) {
                        return object15;
                    }
                    com.fasterxml.jackson.databind.JavaType javaType14 = this.baseType();
                    Object[] array14 = new Object[0];
                    deserializationContext.reportWrongTokenException(javaType14, jsonToken44, "expected closing END_ARRAY after type information and deserialized value", array14);
                    return object15;
                }
                return jsonDeserializer2.getNullValue(deserializationContext);
            }
            com.fasterxml.jackson.databind.util.TokenBuffer tokenBuffer2 = new com.fasterxml.jackson.databind.util.TokenBuffer((com.fasterxml.jackson.core.ObjectCodec) null, false);
            tokenBuffer2.writeStartObject();
            String text4 = this._typePropertyName;
            tokenBuffer2.writeFieldName(text4);
            tokenBuffer2.writeString(text3);
            jsonParser.clearCurrentToken();
            com.fasterxml.jackson.core.JsonParser jsonParser3 = tokenBuffer2.asParser(jsonParser);
            com.fasterxml.jackson.core.util.JsonParserSequence jsonParserSequence2 = com.fasterxml.jackson.core.util.JsonParserSequence.createFlattened(false, jsonParser3, jsonParser);
            ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence2).nextToken();
            if (!flag6) {
                Object object16 = jsonDeserializer2.deserialize((com.fasterxml.jackson.core.JsonParser) jsonParserSequence2, deserializationContext);
                if (!flag6) {
                    return object16;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken45 = ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence2).nextToken();
                com.fasterxml.jackson.core.JsonToken jsonToken46 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken45 == jsonToken46) {
                    return object16;
                }
                com.fasterxml.jackson.databind.JavaType javaType15 = this.baseType();
                Object[] array15 = new Object[0];
                deserializationContext.reportWrongTokenException(javaType15, jsonToken46, "expected closing END_ARRAY after type information and deserialized value", array15);
                return object16;
            }
            com.fasterxml.jackson.core.JsonToken jsonToken47 = ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence2).currentToken();
            com.fasterxml.jackson.core.JsonToken jsonToken48 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
            if (jsonToken47 != jsonToken48) {
                Object object17 = jsonDeserializer2.deserialize((com.fasterxml.jackson.core.JsonParser) jsonParserSequence2, deserializationContext);
                if (!flag6) {
                    return object17;
                }
                com.fasterxml.jackson.core.JsonToken jsonToken49 = ((com.fasterxml.jackson.core.JsonParser) jsonParserSequence2).nextToken();
                com.fasterxml.jackson.core.JsonToken jsonToken50 = com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                if (jsonToken49 == jsonToken50) {
                    return object17;
                }
                com.fasterxml.jackson.databind.JavaType javaType16 = this.baseType();
                Object[] array16 = new Object[0];
                deserializationContext.reportWrongTokenException(javaType16, jsonToken50, "expected closing END_ARRAY after type information and deserialized value", array16);
                return object17;
            }
            return jsonDeserializer2.getNullValue(deserializationContext);
        }
        return this._deserializeWithNativeTypeId(jsonParser, deserializationContext, object9);
    }

    public String _locateTypeId(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        boolean flag = jsonParser.isExpectedStartArrayToken();
        if (flag) {
            com.fasterxml.jackson.core.JsonToken jsonToken = jsonParser.nextToken();
            com.fasterxml.jackson.core.JsonToken jsonToken2 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
            if (jsonToken != jsonToken2) {
                com.fasterxml.jackson.databind.JavaType javaType = this.baseType();
                String text = this.baseTypeName();
                Object[] array = new Object[] {text};
                deserializationContext.reportWrongTokenException(javaType, jsonToken2, "need JSON String that contains type id (for subtype of %s)", array);
                return null;
            }
            String text2 = jsonParser.getText();
            jsonParser.nextToken();
            return text2;
        }
        com.fasterxml.jackson.databind.JavaType javaType2 = this._defaultImpl;
        if (javaType2 == null) {
            com.fasterxml.jackson.databind.JavaType javaType3 = this.baseType();
            com.fasterxml.jackson.core.JsonToken jsonToken3 = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("need JSON Array to contain As.WRAPPER_ARRAY type information for class ");
            String text3 = this.baseTypeName();
            stringBuilder.append(text3);
            String text4 = stringBuilder.toString();
            Object[] array2 = new Object[0];
            deserializationContext.reportWrongTokenException(javaType3, jsonToken3, text4, array2);
            return null;
        }
        com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver = this._idResolver;
        return typeIdResolver.idFromBaseType();
    }

    public boolean _usesExternalId() {
        return false;
    }

    public Object deserializeTypedFromAny(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this._deserialize(jsonParser, deserializationContext);
    }

    public Object deserializeTypedFromArray(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this._deserialize(jsonParser, deserializationContext);
    }

    public Object deserializeTypedFromObject(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this._deserialize(jsonParser, deserializationContext);
    }

    public Object deserializeTypedFromScalar(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this._deserialize(jsonParser, deserializationContext);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeDeserializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.BeanProperty beanProperty2 = this._property;
        if (beanProperty != beanProperty2) {
            com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer asArrayTypeDeserializer = new com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer(this, beanProperty);
            return asArrayTypeDeserializer;
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion() {
        return com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_ARRAY;
    }
}
