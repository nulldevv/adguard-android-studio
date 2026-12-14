package lowered.com.fasterxml.jackson.datatype.jdk8;

/** com.fasterxml.jackson.datatype.jdk8.OptionalLongDeserializer */
public final class OptionalLongDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jdk8/OptionalLongDeserializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jdk8.OptionalLongDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jdk8.OptionalLongDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jdk8.OptionalLongDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.OptionalLong.class;
        o1 = api.java.util.OptionalLong.empty();
        ((api.com.fasterxml.jackson.datatype.jdk8.BaseScalarOptionalDeserializer) self).$init(o0, o1);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jdk8.OptionalLongDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/OptionalLong; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = api.java.util.OptionalLong.of(lA1);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 3;
                    if (i0 == i1) { block = 18; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 8;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i1 = 11;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.OptionalLong.class);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jdk8.BaseScalarOptionalDeserializer) self)._empty;
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.OptionalLong.class);
                    return arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, o0);
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (arg2 == o0) { block = 12; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (arg2 != o0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsLong();
                    arg1 = api.java.util.OptionalLong.of(lA1);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jdk8.BaseScalarOptionalDeserializer) self)._empty;
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.OptionalLong.class);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 == o1) { block = 17; continue; }
                case 14:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    lA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseLongPrimitive$2(arg2, arg1);
                    arg1 = api.java.util.OptionalLong.of(lA1);
                    return arg1;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jdk8.BaseScalarOptionalDeserializer) self)._empty;
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.OptionalLong.class);
                    return arg1;
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.OptionalLong.class);
                    return arg1;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
        return o0;
    }
}
