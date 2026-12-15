package lowered.com.fasterxml.jackson.databind.deser.std;

/** PrimitiveArrayDeserializers.java (com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser) */
public final class PrimitiveArrayDeserializers$CharDeser {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = char[].class;
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers$CharDeser;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self).$init(arg1, arg2, arg3);
        return;
    }

    /** _concat(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _concat(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, char[].class);
        arg2 = bridge.Runtime.cast(arg2, char[].class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser) self)._concat(arg1, arg2);
        return arg1;
    }

    /** _concat([C[C)[C */
    public static Object _concat$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = java.lang.reflect.Array.getLength(arg2);
        i2 = i0 + i1;
        arg1 = api.java.util.Arrays.copyOf$7(arg1, i2);
        i2 = 0;
        o2 = null;
        api.java.lang.System.arraycopy(arg2, i2, arg1, i0, i1);
        return arg1;
    }

    /** _constructEmpty()Ljava/lang/Object; */
    public static Object _constructEmpty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser) self)._constructEmpty();
        return o0;
    }

    /** _constructEmpty()[C */
    public static Object _constructEmpty$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new char[i0];
        return o0;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[C */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextCharacters();
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextOffset();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextLength();
                    o2 = new char[iA1];
                    api.java.lang.System.arraycopy(arg2, i0, o2, i1, iA1);
                    return o2;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 == 0) { block = 16; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i2 = 64;
                    ((api.java.lang.StringBuilder) o0).$init(i2);
                case 4:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o3 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o2 == o3) { block = 15; continue; }
                case 5:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o2 != o3) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 12; continue;
                case 7:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o2 != o3) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers) self)._nuller;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o2).getNullValue(arg2);
                    block = 4; continue;
                case 10:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._verifyNullForPrimitive(arg2);
                    o2 = "\u0000";
                    block = 12; continue;
                case 11:
                    o2 = api.java.lang.Character.TYPE;
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o2, arg1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.CharSequence.class);
                    o2 = ((api.java.lang.CharSequence) o2).$toString();
                case 12:
                    i3 = ((api.java.lang.String) o2).length();
                    i4 = 1;
                    if (i3 == i4) { block = 14; continue; }
                case 13:
                    i3 = ((api.java.lang.String) o2).length();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "Cannot convert a JSON String of length %d into a char element of char array";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch$4(self, o4, o3);
                case 14:
                    i2 = ((api.java.lang.String) o2).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    block = 4; continue;
                case 15:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.java.lang.String) arg1).toCharArray();
                    return arg1;
                case 16:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 19:
                    i2 = (o0 instanceof char[] ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, char[].class);
                    return o0;
                case 21:
                    i2 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    arg1 = ((api.java.lang.String) o0).toCharArray();
                    return arg1;
                case 23:
                    i2 = (o0 instanceof byte[] ? 1 : 0);
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    arg1 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encode(o0, i1);
                    arg1 = ((api.java.lang.String) arg1).toCharArray();
                    return arg1;
                case 25:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, char[].class);
                    return arg1;
            }
        }
    }

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object handleSingleElementUnwrapped(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers$CharDeser) self).handleSingleElementUnwrapped(arg1, arg2);
        return arg1;
    }

    /** handleSingleElementUnwrapped(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)[C */
    public static Object handleSingleElementUnwrapped$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, char[].class);
        return arg1;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/deser/std/PrimitiveArrayDeserializers; */
    public static Object withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        return self;
    }
}
