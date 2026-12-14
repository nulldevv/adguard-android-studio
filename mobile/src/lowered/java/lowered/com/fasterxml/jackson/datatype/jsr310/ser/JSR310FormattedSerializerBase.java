package lowered.com.fasterxml.jackson.datatype.jsr310.ser;

/** com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase */
public abstract class JSR310FormattedSerializerBase {
    public static final long serialVersionUID = 1L;
    /** Ljava/time/format/DateTimeFormatter; */
    public Object _formatter;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public volatile transient Object _integerListType;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public Object _shape;
    /** Ljava/lang/Boolean; */
    public Object _useNanoseconds;
    /** Ljava/lang/Boolean; */
    public Object _useTimestamp;

    /** withFormat(Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public abstract Object withFormat(Object arg1, Object arg2, Object arg3);

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1).handledType();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310SerializerBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp = arg2;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useNanoseconds = arg3;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter = arg4;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._shape = arg5;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310SerializerBase) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp = arg1;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useNanoseconds = arg1;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._shape = arg1;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter = arg2;
        return;
    }

    /** _acceptTimestampVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void _acceptTimestampVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._integerListType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectArrayFormat(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.INTEGER;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor) arg1).itemsFormat(arg2);
                case 2:
                    return;
            }
        }
    }

    /** _integerListType(Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _integerListType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._integerListType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o0 = api.java.util.List.class;
                    o1 = api.java.lang.Integer.class;
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructCollectionType(o0, o1);
                    ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._integerListType = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** _useDateTimeFormatter(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Ljava/time/format/DateTimeFormatter; */
    public static Object _useDateTimeFormatter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getPattern();
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLocale();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLocale();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getLocale();
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.java.time.format.DateTimeFormatter.ofPattern(o0);
                    block = 6; continue;
                case 5:
                    arg1 = api.java.time.format.DateTimeFormatter.ofPattern(o0, arg1);
                case 6:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasTimeZone();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getTimeZone();
                    arg2 = ((api.java.util.TimeZone) arg2).toZoneId();
                    arg1 = ((api.java.time.format.DateTimeFormatter) arg1).withZone(arg2);
                case 8:
                    return arg1;
            }
        }
    }

    /** _useTimestampExplicitOnly(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int _useTimestampExplicitOnly(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useTimestamp(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._acceptTimestampVisitor(arg1, arg2);
                    block = 4; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectStringFormat(arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.DATE_TIME;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) arg1).format(arg2);
                case 4:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg2 == null) { block = 20; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getShape();
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY;
                    if (o0 == o1) { block = 7; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o0).isNumeric();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.Boolean.FALSE;
                    block = 8; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                    block = 8; continue;
                case 7:
                    o1 = api.java.lang.Boolean.TRUE;
                case 8:
                    o2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasPattern();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useDateTimeFormatter(arg1, arg2);
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._shape;
                    if (o0 != arg1) { block = 15; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
                    if (o1 != arg1) { block = 15; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
                    if (o2 == arg1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    arg1 = self;
                    block = 16; continue;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).withFormat(o1, o2, o0);
                case 16:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_DATES_WITH_ZONE_ID;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getFeature(o0);
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS;
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getFeature(o1);
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    if (arg2 == null) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) arg1).withFeatures(o0, arg2);
                case 19:
                    return arg1;
                case 20:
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
                    arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(arg2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "array";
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

    /** getTimestampsFeature()Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object getTimestampsFeature(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
        return o0;
    }

    /** useNanoseconds(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int useNanoseconds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useNanoseconds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._shape;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_INT;
                    if (o0 != o3) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_FLOAT;
                    if (o0 != o3) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
            }
        }
    }

    /** useTimestamp(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int useTimestamp(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._shape;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING;
                    if (o0 != o3) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_INT;
                    if (o0 != o3) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
                    if (o0 != null) { block = 11; continue; }
                case 8:
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).getTimestampsFeature();
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = i2;
                case 12:
                    return i1;
            }
        }
    }

    /** withFeatures(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFeatures(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** withFeatures(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFeatures$2(Object self, Object arg1, Object arg2) throws Throwable {
        return self;
    }
}
