package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** JSR310StringParsableDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) */
public final class JSR310StringParsableDeserializer {
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object PERIOD;
    public static final int TYPE_PERIOD = 1;
    public static final int TYPE_ZONE_ID = 2;
    public static final int TYPE_ZONE_OFFSET = 3;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object ZONE_ID;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object ZONE_OFFSET;
    public static final long serialVersionUID = 1L;
    public int _typeSelector;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.time.Period.class;
        i1 = 1;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.createDeserializer(o0, i1);
        api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.PERIOD = o0;
        o0 = api.java.time.ZoneId.class;
        i1 = 2;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.createDeserializer(o0, i1);
        api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.ZONE_ID = o0;
        o0 = api.java.time.ZoneOffset.class;
        i1 = 3;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.createDeserializer(o0, i1);
        api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.ZONE_OFFSET = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310StringParsableDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init(arg1, arg2);
        iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) arg1)._typeSelector;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self)._typeSelector = iA1;
        return;
    }

    /** <init>(Ljava/lang/Class;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self)._typeSelector = arg2;
        return;
    }

    /** createDeserializer(Ljava/lang/Class;I)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createDeserializer(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) o0).$init(arg1, arg2);
        return o0;
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.lang.String) arg3).trim();
                    i0 = ((api.java.lang.String) arg3).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self).logicalType();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o2 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(arg3, o0, o2);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (arg3 != o0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$4(self, o2, o0);
                case 3:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).isLenient();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._failForNotLenient(arg1, arg2, arg3);
                    return arg1;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg3 != arg1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    return arg1;
                case 7:
                    return o1;
                case 8:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self)._typeSelector;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    i0 = 1;
                    if (iA1 == i0) { block = 16; continue; }
                case 10:
                    i0 = 2;
                    if (iA1 == i0) { block = 15; continue; }
                case 11:
                    i0 = 3;
                    if (iA1 == i0) { block = 13; continue; }
                case 12:
                    api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
                    return o1;
                case 13:
                    try {
                        arg1 = api.java.time.ZoneOffset.of(arg3);
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        arg1 = api.java.time.ZoneId.of(arg3);
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        arg1 = api.java.time.Period.parse(arg3);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    return arg1;
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    return arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).hasLenient();
                    if (iA2 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getLenient();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self).withLeniency(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = self;
                case 5:
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    return arg1;
                case 6:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    return arg1;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).wrongTokenException$2(arg1, o1, o0, o2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentToken();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isScalarValue();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self).deserialize(arg1, arg2);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$parent$logicalType();
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310StringParsableDeserializer; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isLenient;
                    o1 = api.java.lang.Boolean.FALSE;
                    i1 = ((api.java.lang.Boolean) o1).$equals(arg1);
                    i1 = i1 ^ 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer) o0).$init(self, arg1);
                    return o0;
            }
        }
    }
}
