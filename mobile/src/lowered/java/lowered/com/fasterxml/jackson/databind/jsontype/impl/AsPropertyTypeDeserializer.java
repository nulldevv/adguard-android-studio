package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** AsPropertyTypeDeserializer.java (com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) */
public final class AsPropertyTypeDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public Object _inclusion;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Ljava/lang/String;ZLcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0;
        o6 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.PROPERTY;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        i4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) o0).$init(o1, o2, o3, i4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Ljava/lang/String;ZLcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer) self).$init(arg1, arg2, arg3, arg4, arg5);
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._inclusion = arg6;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/impl/AsPropertyTypeDeserializer;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer) self).$init(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) arg1)._inclusion;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._inclusion = arg1;
        return;
    }

    /** _deserializeTypedForId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/util/TokenBuffer;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _deserializeTypedForId(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._findDeserializer(arg2, arg4);
                    i1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typeIdVisible;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    arg3 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).$init(arg1, arg2);
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).writeFieldName(o1);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).writeString(arg4);
                case 4:
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).clearCurrentToken();
                    iA4 = 0;
                    arg4 = null;
                    arg3 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).asParser(arg1);
                    arg1 = api.com.fasterxml.jackson.core.util.JsonParserSequence.createFlattened(iA4, arg3, arg1);
                case 6:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** _deserializeTypedUsingDefaultImpl(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/util/TokenBuffer;)Ljava/lang/Object; */
    public static Object _deserializeTypedUsingDefaultImpl(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self).hasDefaultImpl();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._baseType;
                    o0 = api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.deserializeIfNatural(arg1, arg2, o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer) self).$parent$deserializeTypedFromAny(arg1, arg2);
                    return arg1;
                case 5:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o0 = ((api.java.lang.String) o0).trim();
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._findDefaultImplDeserializer(arg2);
                    if (o0 != null) { block = 15; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typePropertyName;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "missing type id property \'%s\'";
                    o0 = api.java.lang.String.format(o2, o0);
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanProperty) o2).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o2};
                    o2 = "%s (for POJO property \'%s\')";
                    o0 = api.java.lang.String.format(o2, o0);
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._handleMissingTypeId(arg2, o0);
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return o1;
                case 14:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findContextualValueDeserializer(o0, o1);
                case 15:
                    if (arg3 == null) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).writeEndObject();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).asParser(arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeTypedFromAny(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeTypedFromAny(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer) self).$parent$deserializeTypedFromArray(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self).deserializeTypedFromObject(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeTypedFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeTypedFromObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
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
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 7; continue;
                case 5:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 == o1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._deserializeTypedUsingDefaultImpl(arg1, arg2, o2);
                    return arg1;
                case 7:
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled(o1);
                case 8:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o3) { block = 17; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typePropertyName;
                    i3 = ((api.java.lang.String) o0).$equals(o3);
                    if (i3 != 0) { block = 16; continue; }
                case 10:
                    if (i1 == 0) { block = 13; continue; }
                case 11:
                    o3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeDeserializerBase) self)._typePropertyName;
                    i3 = ((api.java.lang.String) o0).equalsIgnoreCase(o3);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    if (o2 != null) { block = 15; continue; }
                case 14:
                    o2 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).$init(arg1, arg2);
                case 15:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).writeFieldName(o0);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o2).copyCurrentStructure(arg1);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    block = 8; continue;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._deserializeTypedForId(arg1, arg2, o2, o0);
                    return arg1;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._deserializeTypedUsingDefaultImpl(arg1, arg2, o2);
                    return arg1;
            }
        }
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
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) o0).$init(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** getTypeInclusion()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object getTypeInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) self)._inclusion;
        return o0;
    }
}
