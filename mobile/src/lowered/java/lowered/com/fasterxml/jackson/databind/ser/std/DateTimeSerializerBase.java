package lowered.com.fasterxml.jackson.databind.ser.std;

/** DateTimeSerializerBase.java (com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) */
public abstract class DateTimeSerializerBase {
    /** Ljava/text/DateFormat; */
    public Object _customFormat;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object _reusedCustomFormat;
    /** Ljava/lang/Boolean; */
    public Object _useTimestamp;

    /** _timestamp(Ljava/lang/Object;)J */
    public abstract long _timestamp(Object arg1);

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serialize(Object arg1, Object arg2, Object arg3);

    /** withFormat(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/ser/std/DateTimeSerializerBase; */
    public abstract Object withFormat(Object arg1, Object arg2);

    /** <init>(Ljava/lang/Class;Ljava/lang/Boolean;Ljava/text/DateFormat;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._useTimestamp = arg2;
                    ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._customFormat = arg3;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicReference) arg1).$init();
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._reusedCustomFormat = arg1;
                    return;
            }
        }
    }

    /** _acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Z)V */
    public static void _acceptJsonFormatVisitor(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.UTC_MILLISEC;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitIntFormat(arg1, arg2, oA3, o0);
                    block = 3; continue;
                case 2:
                    oA3 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.DATE_TIME;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitStringFormat(arg1, arg2, oA3);
                case 3:
                    return;
            }
        }
    }

    /** _asTimestamp(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int _asTimestamp(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._useTimestamp;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._customFormat;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                    return iA1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Null SerializerProvider passed for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _serializeAsString(Ljava/util/Date;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void _serializeAsString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._customFormat;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeDateValue(arg1, arg2);
                    return;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._reusedCustomFormat;
                    i0 = 0;
                    o0 = null;
                    arg3 = ((api.java.util.concurrent.atomic.AtomicReference) arg3).getAndSet(o0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.text.DateFormat.class);
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._customFormat;
                    arg3 = ((api.java.text.DateFormat) arg3).$clone();
                    arg3 = bridge.Runtime.cast(arg3, api.java.text.DateFormat.class);
                case 4:
                    arg1 = ((api.java.text.DateFormat) arg3).format(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._reusedCustomFormat;
                    api.androidx.lifecycle.e.a(arg1, o0, arg3);
                    return;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
        i0 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._asTimestamp(o0);
        ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._acceptJsonFormatVisitor(arg1, arg2, i0);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getShape();
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o0).isNumeric();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.TRUE;
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self).withFormat(arg1, arg2);
                    return arg1;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasPattern();
                    if (i1 == 0) { block = 12; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLocale();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLocale();
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getLocale();
                case 8:
                    o1 = api.java.text.SimpleDateFormat.$allocate();
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getPattern();
                    ((api.java.text.SimpleDateFormat) o1).$init(o2, o0);
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasTimeZone();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getTimeZone();
                    block = 11; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTimeZone();
                case 11:
                    ((api.java.text.DateFormat) o1).setTimeZone(arg1);
                    arg1 = api.java.lang.Boolean.FALSE;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self).withFormat(arg1, o1);
                    return arg1;
                case 12:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLocale();
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasTimeZone();
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING;
                    if (o0 != o3) { block = 14; continue; }
                case 13:
                    i0 = 1;
                    block = 15; continue;
                case 14:
                    i0 = 0;
                    o0 = null;
                case 15:
                    if (i1 != 0) { block = 19; continue; }
                case 16:
                    if (i2 != 0) { block = 19; continue; }
                case 17:
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    return self;
                case 19:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getDateFormat();
                    i2 = (o0 instanceof api.com.fasterxml.jackson.databind.util.StdDateFormat ? 1 : 0);
                    if (i2 == 0) { block = 25; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.util.StdDateFormat.class);
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLocale();
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLocale();
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0).withLocale(arg1);
                case 22:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasTimeZone();
                    if (iA1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getTimeZone();
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0).withTimeZone(arg1);
                case 24:
                    arg1 = api.java.lang.Boolean.FALSE;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self).withFormat(arg1, o0);
                    return arg1;
                case 25:
                    i2 = (o0 instanceof api.java.text.SimpleDateFormat ? 1 : 0);
                    if (i2 != 0) { block = 27; continue; }
                case 26:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o3 = ((api.java.lang.Object) o0).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "Configured `DateFormat` (%s) not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`";
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).reportBadDefinition$2(o2, o3);
                case 27:
                    o0 = bridge.Runtime.cast(o0, api.java.text.SimpleDateFormat.class);
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    arg1 = api.java.text.SimpleDateFormat.$allocate();
                    o0 = ((api.java.text.SimpleDateFormat) o0).toPattern();
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLocale();
                    ((api.java.text.SimpleDateFormat) arg1).$init(o0, o1);
                    block = 30; continue;
                case 29:
                    arg1 = ((api.java.text.SimpleDateFormat) o0).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.java.text.SimpleDateFormat.class);
                case 30:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getTimeZone();
                    if (arg2 == null) { block = 33; continue; }
                case 31:
                    o0 = ((api.java.text.DateFormat) arg1).getTimeZone();
                    i0 = ((api.java.lang.Object) arg2).$equals(o0);
                    if (i0 != 0) { block = 33; continue; }
                case 32:
                    ((api.java.text.DateFormat) arg1).setTimeZone(arg2);
                case 33:
                    arg2 = api.java.lang.Boolean.FALSE;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self).withFormat(arg2, arg1);
                    return arg1;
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
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase) self)._asTimestamp(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "number";
                    block = 3; continue;
                case 2:
                    arg1 = "string";
                case 3:
                    iA2 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
                    return arg1;
            }
        }
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }
}
