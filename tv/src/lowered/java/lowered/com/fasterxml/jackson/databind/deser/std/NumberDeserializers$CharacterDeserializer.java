package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer) */
public final class NumberDeserializers$CharacterDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$CharacterDeserializer; */
    public static Object primitiveInstance;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$CharacterDeserializer; */
    public static Object wrapperInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer.$allocate();
        o1 = api.java.lang.Character.TYPE;
        i2 = 0;
        o2 = null;
        o2 = api.java.lang.Character.valueOf(i2);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer.primitiveInstance = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer.$allocate();
        o1 = api.java.lang.Character.class;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer.wrapperInstance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Character;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
        i1 = 0;
        o1 = null;
        o1 = api.java.lang.Character.valueOf(i1);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, o1);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Character; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 21; continue; }
                case 1:
                    i3 = 3;
                    if (i0 == i3) { block = 20; continue; }
                case 2:
                    i4 = 11;
                    if (i0 == i4) { block = 17; continue; }
                case 3:
                    i4 = 6;
                    if (i0 == i4) { block = 16; continue; }
                case 4:
                    i4 = 7;
                    if (i0 == i4) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).logicalType();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o5 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.Integer;
                    o8 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findCoercionAction(o0, o4, o5);
                    o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    i4 = ((api.java.lang.Enum) o8).ordinal();
                    i0 = ((int[]) o0)[i4];
                    if (i0 == i2) { block = 14; continue; }
                case 7:
                    i2 = 2;
                    if (i0 == i2) { block = 15; continue; }
                case 8:
                    if (i0 == i3) { block = 13; continue; }
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    if (iA1 < 0) { block = 12; continue; }
                case 10:
                    i0 = 65535;
                    if (iA1 > i0) { block = 12; continue; }
                case 11:
                    iA1 = (char) iA1;
                    arg1 = api.java.lang.Character.valueOf(iA1);
                    return arg1;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    o2 = "value outside valid Character range (0x0000 - 0xFFFF)";
                    o1 = new api.java.lang.Object[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdNumberValue(o0, arg1, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 14:
                    o9 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o10 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Integer value (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o11 = ((api.java.lang.StringBuilder) o0).$toString();
                    o6 = self;
                    o7 = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) o6)._checkCoercionFail(o7, o8, o9, o10, o11);
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 22; continue;
                case 17:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 22:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != i2) { block = 24; continue; }
                case 23:
                    iA1 = ((api.java.lang.String) arg1).charAt(i1);
                    arg1 = api.java.lang.Character.valueOf(iA1);
                    return arg1;
                case 24:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o2) { block = 26; continue; }
                case 25:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 26:
                    o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o2) { block = 28; continue; }
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 28:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkTextualNull(arg2, arg1);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
                case 30:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o2 = "Expected either Integer value code or 1-character String";
                    o1 = new api.java.lang.Object[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Character.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$CharacterDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$parent$getEmptyValue(arg1);
        return arg1;
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$parent$getNullAccessPattern();
        return o0;
    }
}
