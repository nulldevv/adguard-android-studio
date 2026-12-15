package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** AsWrapperTypeDeserializer.java (com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer) */
public final class AsWrapperTypeDeserializer {
    public static final long serialVersionUID = 1L;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Ljava/lang/String;ZLcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/impl/AsWrapperTypeDeserializer;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).$init(arg1, arg2);
        return;
    }

    /** _deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).canReadTypeId();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTypeId();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._deserializeWithNativeTypeId(arg1, arg2, o0);
                    return arg1;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 == o3) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).baseType();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "need JSON String that contains type id (for subtype of ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).baseTypeName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ")";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = new api.java.lang.Object[i2];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException$2(o0, o3, o4, o5);
                    block = 8; continue;
                case 6:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 == o3) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).baseType();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "need JSON Object to contain As.WRAPPER_OBJECT type information for class ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).baseTypeName();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o4 = new api.java.lang.Object[i2];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException$2(o0, o1, o3, o4);
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._findDeserializer(arg2, o0);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i4 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typeIdVisible;
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o1);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).$init(o4, i2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeStartObject();
                    o4 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typePropertyName;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeFieldName(o4);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).writeString(o0);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).clearCurrentToken();
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o1).asParser(arg1);
                    arg1 = api.com.fasterxml.jackson.core.util.JsonParserSequence.createFlattened(i2, o0, arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o3).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (arg1 == o1) { block = 13; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).baseType();
                    o3 = "expected closing END_OBJECT after type information and deserialized value";
                    o2 = new api.java.lang.Object[i2];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportWrongTokenException$2(arg1, o1, o3, o2);
                case 13:
                    return o0;
            }
        }
    }

    /** deserializeTypedFromAny(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeTypedFromAny(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer) self)._deserialize(arg1, arg2);
        return arg1;
    }

    /** deserializeTypedFromArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeTypedFromArray(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer) self)._deserialize(arg1, arg2);
        return arg1;
    }

    /** deserializeTypedFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeTypedFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer) self)._deserialize(arg1, arg2);
        return arg1;
    }

    /** deserializeTypedFromScalar(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeTypedFromScalar(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer) self)._deserialize(arg1, arg2);
        return arg1;
    }

    /** forProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object forProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer) o0).$init(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** getTypeInclusion()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object getTypeInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_OBJECT;
        return o0;
    }
}
