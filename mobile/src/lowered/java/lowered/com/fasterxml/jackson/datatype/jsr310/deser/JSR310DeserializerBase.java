package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** JSR310DeserializerBase.java (com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) */
public abstract class JSR310DeserializerBase {
    public static final long serialVersionUID = 1L;
    public boolean _isLenient;

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public abstract Object withLeniency(Object arg1);

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init$2(arg1);
        iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) arg1)._isLenient;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isLenient = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init$2(arg1);
        arg1 = api.java.lang.Boolean.FALSE;
        iA1 = ((api.java.lang.Boolean) arg1).$equals(arg2);
        iA1 = iA1 ^ 1;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isLenient = iA1;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(arg1);
        iA1 = 1;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isLenient = iA1;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Boolean;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(arg1);
        arg1 = api.java.lang.Boolean.FALSE;
        iA1 = ((api.java.lang.Boolean) arg1).$equals(arg2);
        iA1 = iA1 ^ 1;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isLenient = iA1;
        return;
    }

    /** _failForNotLenient(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object _failForNotLenient(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o0);
        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o2};
        o4 = "Cannot deserialize instance of %s out of %s token: not allowed because \'strict\' mode set for property or type (enable \'lenient\' handling to allow)";
        o0 = arg2;
        o2 = arg3;
        o3 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleUnexpectedToken$2(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** _fromEmptyString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _fromEmptyString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg3);
                    o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 1;
                    if (iA3 == i0) { block = 4; continue; }
                case 1:
                    iA3 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isLenient;
                    if (iA3 != 0) { block = 3; continue; }
                case 2:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._failForNotLenient(arg1, arg2, arg3);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    return arg1;
            }
        }
    }

    /** _handleDateTimeException(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/time/DateTimeException;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _handleDateTimeException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                        o1 = "Failed to deserialize %s: (%s) %s";
                        o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                        o2 = ((api.java.lang.Class) o2).getName();
                        o3 = ((api.java.lang.Object) arg2).$getClass();
                        o3 = ((api.java.lang.Class) o3).getName();
                        o4 = ((api.java.lang.Throwable) arg2).getMessage();
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdStringValue(o0, arg3, o1, o2);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg3 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    ((api.java.lang.Throwable) arg1).initCause(arg2);
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 7:
                    ((api.java.lang.Throwable) arg1).initCause(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _handleUnexpectedToken(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _handleUnexpectedToken(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).getCurrentToken();
                        o0 = arg1;
                        o3 = arg2;
                        o4 = arg3;
                        o5 = arg4;
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleUnexpectedToken$2(o1, o2, o3, o4, o5);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** _handleUnexpectedToken(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonParser;[Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object _handleUnexpectedToken$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).currentToken();
        arg3 = api.java.util.Arrays.asList(arg3);
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o1 = ((api.java.lang.Class) o1).getName();
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg3, (api.java.lang.Object) o1};
        o0 = "Unexpected token (%s), expected one of %s for %s value";
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleUnexpectedToken(arg1, arg2, o0, arg3);
        return arg1;
    }

    /** _isValidTimestampString(Ljava/lang/String;)Z */
    public static int _isValidTimestampString(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isIntNumber(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).charAt(i1);
                    i2 = 45;
                    i3 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i0 = i3;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    iA1 = api.com.fasterxml.jackson.core.io.NumberInput.inLongRange(arg1, i0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i1 = i3;
                case 6:
                    return i1;
            }
        }
    }

    /** _peelDTE(Ljava/time/DateTimeException;)Ljava/time/DateTimeException; */
    public static Object _peelDTE(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = (o0 instanceof api.java.time.DateTimeException ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.DateTimeException.class);
                    block = 0; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** _reportWrongToken(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;[Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object _reportWrongToken(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentToken();
        arg3 = api.java.util.Arrays.asList(arg3);
        arg3 = ((api.java.lang.Object) arg3).$toString();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o1 = ((api.java.lang.Class) o1).getName();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg3, (api.java.lang.Object) o1};
        arg3 = "Unexpected token (%s), expected one of %s for %s value";
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o0, arg3, arg1);
        return arg1;
    }

    /** _reportWrongToken(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _reportWrongToken$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.java.lang.Enum) arg2).name();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o1 = ((api.java.lang.Class) o1).getName();
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg3, (api.java.lang.Object) o1};
        o0 = "Expected %s for \'%s\' of %s value";
        ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportWrongTokenException(self, arg2, o0, arg3);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
        return arg1;
    }

    /** isLenient()Z */
    public static int isLenient(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isLenient;
        return i0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.DateTime;
        return o0;
    }
}
