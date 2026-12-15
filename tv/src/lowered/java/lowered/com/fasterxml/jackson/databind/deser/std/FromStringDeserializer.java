package lowered.com.fasterxml.jackson.databind.deser.std;

/** FromStringDeserializer.java (com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) */
public abstract class FromStringDeserializer {

    /** _deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public abstract Object _deserialize(String arg1, Object arg2);

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(arg1);
        return;
    }

    /** findDeserializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/deser/std/FromStringDeserializer; */
    public static Object findDeserializer(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.class;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 24; continue;
                case 2:
                    o0 = api.java.net.URL.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    i0 = 2;
                    block = 24; continue;
                case 4:
                    o0 = api.java.net.URI.class;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    i0 = 3;
                    block = 24; continue;
                case 6:
                    o0 = api.java.lang.Class.class;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    i0 = 4;
                    block = 24; continue;
                case 8:
                    o0 = api.com.fasterxml.jackson.databind.JavaType.class;
                    if (arg1 != o0) { block = 10; continue; }
                case 9:
                    i0 = 5;
                    block = 24; continue;
                case 10:
                    o0 = api.java.util.Currency.class;
                    if (arg1 != o0) { block = 12; continue; }
                case 11:
                    i0 = 6;
                    block = 24; continue;
                case 12:
                    o0 = api.java.util.regex.Pattern.class;
                    if (arg1 != o0) { block = 14; continue; }
                case 13:
                    i0 = 7;
                    block = 24; continue;
                case 14:
                    o0 = api.java.util.Locale.class;
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    i0 = 8;
                    block = 24; continue;
                case 16:
                    o0 = api.java.nio.charset.Charset.class;
                    if (arg1 != o0) { block = 18; continue; }
                case 17:
                    i0 = 9;
                    block = 24; continue;
                case 18:
                    o0 = api.java.util.TimeZone.class;
                    if (arg1 != o0) { block = 20; continue; }
                case 19:
                    i0 = 10;
                    block = 24; continue;
                case 20:
                    o0 = api.java.net.InetAddress.class;
                    if (arg1 != o0) { block = 22; continue; }
                case 21:
                    i0 = 11;
                    block = 24; continue;
                case 22:
                    o0 = api.java.net.InetSocketAddress.class;
                    if (arg1 != o0) { block = 25; continue; }
                case 23:
                    i0 = 12;
                case 24:
                    o1 = api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) o1).$init(arg1, i0);
                    return o1;
                case 25:
                    o0 = api.java.lang.StringBuilder.class;
                    if (arg1 != o0) { block = 27; continue; }
                case 26:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$StringBuilderDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$StringBuilderDeserializer) arg1).$init();
                    return arg1;
                case 27:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** types()[Ljava/lang/Class; */
    public static Object types() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o11 = api.java.net.InetSocketAddress.class;
        o12 = api.java.lang.StringBuilder.class;
        o0 = api.java.io.File.class;
        o1 = api.java.net.URL.class;
        o2 = api.java.net.URI.class;
        o3 = api.java.lang.Class.class;
        o4 = api.com.fasterxml.jackson.databind.JavaType.class;
        o5 = api.java.util.Currency.class;
        o6 = api.java.util.regex.Pattern.class;
        o7 = api.java.util.Locale.class;
        o8 = api.java.nio.charset.Charset.class;
        o9 = api.java.util.TimeZone.class;
        o10 = api.java.net.InetAddress.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7, (api.java.lang.Class) o8, (api.java.lang.Class) o9, (api.java.lang.Class) o10, (api.java.lang.Class) o11, (api.java.lang.Class) o12};
        return o0;
    }

    /** _deserializeEmbedded(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeEmbedded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getName();
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
        o0 = ((api.java.lang.Class) o0).getName();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0};
        o0 = "Don\'t know how to convert embedded Object of type %s into %s";
        ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$4(self, o0, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** _deserializeFromEmptyString()Ljava/lang/Object; */
    public static Object _deserializeFromEmptyString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** _deserializeFromEmptyString(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromEmptyString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self).logicalType();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o2 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findCoercionAction(o0, o1, o2);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coercedTypeDesc();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, o2, o1);
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg1);
                    return arg1;
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg1);
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self)._deserializeFromEmptyStringDefault(arg1);
                    return arg1;
            }
        }
    }

    /** _deserializeFromEmptyStringDefault(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromEmptyStringDefault(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg1);
        return arg1;
    }

    /** _deserializeFromOther(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object _deserializeFromOther(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (arg3 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (arg3 != o0) { block = 8; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    iA3 = ((api.java.lang.Class) arg3).isAssignableFrom(o0);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self)._deserializeEmbedded(arg1, arg2);
                    return arg1;
                case 8:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(arg3, arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getValueAsString();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self)._deserializeFromOther(arg1, arg2, o0);
                    return arg1;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 4:
                    iA1 = ((api.java.lang.String) o0).isEmpty();
                    if (iA1 != 0) { block = 14; continue; }
                case 5:
                    arg1 = ((api.java.lang.String) o0).trim();
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self)._deserialize(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    o0 = caughtError;
                    block = 11; continue;
                case 10:
                    o0 = caughtError;
                case 11:
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = "not a valid textual representation";
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ", problem: ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 13:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).weirdStringException(arg1, o1, o2);
                    ((api.java.lang.Throwable) arg1).initCause(o0);
                    throw (Throwable) arg1;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self)._deserializeFromEmptyString(arg2);
                    return arg1;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.OtherScalar;
        return o0;
    }
}
