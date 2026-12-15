package lowered.com.fasterxml.jackson.databind.ser.std;

/** StdKeySerializers.java (com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default) */
public final class StdKeySerializers$Default {
    public static final int TYPE_BYTE_ARRAY = 7;
    public static final int TYPE_CALENDAR = 2;
    public static final int TYPE_CLASS = 3;
    public static final int TYPE_DATE = 1;
    public static final int TYPE_ENUM = 4;
    public static final int TYPE_INTEGER = 5;
    public static final int TYPE_LONG = 6;
    public static final int TYPE_TO_STRING = 8;
    public int _typeId;

    /** <init>(ILjava/lang/Class;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(arg2, i0);
        ((api.com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default) self)._typeId = arg1;
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default) self)._typeId;
                    switch (i0) {
                        case 1: block = 12; continue;
                        case 2: block = 11; continue;
                        case 3: block = 10; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(arg1);
                    block = 13; continue;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getConfig();
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).getBase64Variant();
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg3).encode(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(arg1);
                    block = 13; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldId(l0);
                    block = 13; continue;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_TO_STRING;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    block = 9; continue;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum.class);
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUM_KEYS_USING_INDEX;
                    iA3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    arg1 = api.java.lang.String.valueOf$2(iA1);
                    block = 9; continue;
                case 8:
                    arg1 = ((api.java.lang.Enum) arg1).name();
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(arg1);
                    block = 13; continue;
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(arg1);
                    block = 13; continue;
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Calendar.class);
                    l0 = ((api.java.util.Calendar) arg1).getTimeInMillis();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeDateKey(l0, arg2);
                    block = 13; continue;
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeDateKey(arg1, arg2);
                case 13:
                    return;
            }
        }
    }
}
