package lowered.com.fasterxml.jackson.databind.util;

/** JSONPObject.java (com.fasterxml.jackson.databind.util.JSONPObject) */
public final class JSONPObject {
    public String _function;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _serializationType;
    /** Ljava/lang/Object; */
    public Object _value;

    /** <init>(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.util.JSONPObject) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._function = arg1;
        ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._value = arg2;
        ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._serializationType = arg3;
        return;
    }

    /** getFunction()Ljava/lang/String; */
    public static Object getFunction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._function;
        return o0;
    }

    /** getSerializationType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getSerializationType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._serializationType;
        return o0;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._value;
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._function;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(o0);
                    i0 = 40;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
                    o0 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._value;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).defaultSerializeNull(arg1);
                    block = 14; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).getCharacterEscapes();
                    i1 = 1;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = i1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.com.fasterxml.jackson.core.JsonpCharacterEscapes.instance();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setCharacterEscapes(o2);
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._serializationType;
                        if (o3 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).findTypedValueSerializer(o3, i1, o2);
                        o3 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._value;
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o3, arg1, arg2);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg2 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._value;
                        o3 = ((api.java.lang.Object) o3).$getClass();
                        o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).findTypedValueSerializer$2(o3, i1, o2);
                        o3 = ((api.com.fasterxml.jackson.databind.util.JSONPObject) self)._value;
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o3, arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setCharacterEscapes(o2);
                case 14:
                    iA2 = 41;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(iA2);
                    return;
                case 15:
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setCharacterEscapes(o2);
                case 17:
                    throw (Throwable) arg2;
            }
        }
    }

    /** serializeWithType(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.JSONPObject) self).serialize(arg1, arg2);
        return;
    }
}
