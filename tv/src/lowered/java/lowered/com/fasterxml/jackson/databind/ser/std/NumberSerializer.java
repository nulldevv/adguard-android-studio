package lowered.com.fasterxml.jackson.databind.ser.std;

/** NumberSerializer.java (com.fasterxml.jackson.databind.ser.std.NumberSerializer) */
public final class NumberSerializer {
    public static final int MAX_BIG_DECIMAL_SCALE = 9999;
    /** Lcom/fasterxml/jackson/databind/ser/std/NumberSerializer; */
    public static Object instance;
    public boolean _isInt;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializer.$allocate();
        o1 = api.java.lang.Number.class;
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializer) o0).$init(o1);
        api.com.fasterxml.jackson.databind.ser.std.NumberSerializer.instance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(arg1, i0);
                    o1 = api.java.math.BigInteger.class;
                    if (arg1 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializer) self)._isInt = i0;
                    return;
            }
        }
    }

    /** bigDecimalAsStringSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object bigDecimalAsStringSerializer() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializer$BigDecimalAsStringSerializer.BD_INSTANCE;
        return o0;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializer) self)._isInt;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitIntFormat(arg1, arg2, o0);
                    block = 5; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o1 = api.java.math.BigDecimal.class;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitFloatFormat(arg1, arg2, o0);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectNumberFormat(arg2);
                case 5:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getShape();
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg2 = api.java.math.BigDecimal.class;
                    if (arg1 != arg2) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializer.bigDecimalAsStringSerializer();
                    return arg1;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
                    return arg1;
                case 6:
                    return self;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializer) self)._isInt;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "integer";
                    block = 3; continue;
                case 2:
                    arg1 = "number";
                case 3:
                    iA2 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
                    return arg1;
            }
        }
    }

    /** serialize(Ljava/lang/Number;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = (arg1 instanceof api.java.math.BigDecimal ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigDecimal.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(arg1);
                    block = 16; continue;
                case 2:
                    iA3 = (arg1 instanceof api.java.math.BigInteger ? 1 : 0);
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber$2(arg1);
                    block = 16; continue;
                case 4:
                    iA3 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(l0);
                    block = 16; continue;
                case 6:
                    iA3 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(Double.longBitsToDouble(l0));
                    block = 16; continue;
                case 8:
                    iA3 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (iA3 == 0) { block = 10; continue; }
                case 9:
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(Float.intBitsToFloat(iA1));
                    block = 16; continue;
                case 10:
                    iA3 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (iA3 != 0) { block = 15; continue; }
                case 11:
                    iA3 = (arg1 instanceof api.java.lang.Byte ? 1 : 0);
                    if (iA3 != 0) { block = 15; continue; }
                case 12:
                    iA3 = (arg1 instanceof api.java.lang.Short ? 1 : 0);
                    if (iA3 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber$3(arg1);
                    block = 16; continue;
                case 15:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(iA1);
                case 16:
                    return;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }
}
