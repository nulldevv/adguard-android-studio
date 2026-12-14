package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer */
public final class StackTraceElementDeserializer {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StackTraceElement.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(o0);
        return;
    }

    /** constructValue(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StackTraceElement; */
    public static Object constructValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0, i8 = 0;
        i8 = 0;
        o8 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        i5 = arg5;
        o6 = arg6;
        o7 = arg7;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer) o0).constructValue(o1, o2, o3, o4, i5, o6, o7, o8);
        return o0;
    }

    /** constructValue(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StackTraceElement; */
    public static Object constructValue$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        arg1 = api.java.lang.StackTraceElement.$allocate();
        ((api.java.lang.StackTraceElement) arg1).$init(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/StackTraceElement; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 28; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o1 = "";
                    i2 = -1;
                    o9 = o0;
                    o10 = o9;
                    o11 = o10;
                    o5 = o1;
                    o6 = o5;
                    o7 = o6;
                    i8 = i2;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextValue();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 == o1) { block = 27; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    o2 = "className";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o5 = o0;
                    block = 26; continue;
                case 5:
                    o2 = "classLoaderName";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o11 = o0;
                    block = 26; continue;
                case 7:
                    o2 = "fileName";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o7 = o0;
                    block = 26; continue;
                case 9:
                    o2 = "lineNumber";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    if (i2 == 0) { block = 14; continue; }
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isNumeric();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                case 12:
                    i8 = i0;
                    block = 26; continue;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseIntPrimitive(arg1, arg2);
                    block = 12; continue;
                case 14:
                    o0 = "methodName";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o6 = o0;
                    block = 26; continue;
                case 16:
                    o0 = "nativeMethod";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 26; continue;
                case 18:
                    o0 = "moduleName";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o9 = o0;
                    block = 26; continue;
                case 20:
                    o0 = "moduleVersion";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o10 = o0;
                    block = 26; continue;
                case 22:
                    o0 = "declaringClass";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 26; continue; }
                case 23:
                    o0 = "format";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleUnknownProperty(arg1, arg2, o0, o1);
                case 26:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 2; continue;
                case 27:
                    o3 = self;
                    o4 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer) o3).constructValue(o4, o5, o6, o7, i8, o9, o10, o11);
                    return arg1;
                case 28:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 33; continue; }
                case 29:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 33; continue; }
                case 30:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer) self).deserialize(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 == o2) { block = 32; continue; }
                case 31:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 32:
                    return o0;
                case 33:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.StackTraceElement.class);
                    return arg1;
            }
        }
    }
}
