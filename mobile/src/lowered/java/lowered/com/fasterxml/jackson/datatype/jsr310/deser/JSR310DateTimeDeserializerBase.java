package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** JSR310DateTimeDeserializerBase.java (com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) */
public abstract class JSR310DateTimeDeserializerBase {
    /** Ljava/time/format/DateTimeFormatter; */
    public Object _formatter;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public Object _shape;

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public abstract Object withDateFormat(Object arg1);

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public abstract Object withLeniency$(Object arg1);

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public abstract Object withShape(Object arg1);

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) arg1)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter = arg1;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._shape = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) arg1)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter = arg2;
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) arg1)._shape;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._shape = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init$2(arg1);
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter = arg2;
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) arg1)._shape;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._shape = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._shape = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/time/format/DateTimeFormatter;Ljava/lang/Boolean;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init$2(arg1, arg3);
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._shape = arg1;
        return;
    }

    /** acceptCaseInsensitiveValues(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Z */
    public static int acceptCaseInsensitiveValues(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_CASE_INSENSITIVE_VALUES;
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getFeature(o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(arg2);
                    arg2 = api.java.lang.Boolean.valueOf(iA1);
                case 2:
                    iA1 = ((api.java.lang.Boolean) arg2).booleanValue();
                    return iA1;
            }
        }
    }

    /** _throwNoNumericTimestampNeedTimeZone(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void _throwNoNumericTimestampNeedTimeZone(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o1 = ((api.java.lang.Class) o1).getName();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o1};
        o1 = "raw timestamp (%d) not allowed for `%s`: need additional information such as an offset or time-zone (see class Javadocs)";
        ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o0, o1, arg1);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg2 == null) { block = 22; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLenient();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLenient();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).withLeniency(o0);
                    block = 5; continue;
                case 4:
                    o0 = self;
                case 5:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasPattern();
                    if (i1 == 0) { block = 19; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getPattern();
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLocale();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLocale();
                    block = 9; continue;
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getLocale();
                case 9:
                    o3 = api.java.time.format.DateTimeFormatterBuilder.$allocate();
                    ((api.java.time.format.DateTimeFormatterBuilder) o3).$init();
                    iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).acceptCaseInsensitiveValues(arg1, arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    ((api.java.time.format.DateTimeFormatterBuilder) o3).parseCaseInsensitive();
                case 11:
                    ((api.java.time.format.DateTimeFormatterBuilder) o3).appendPattern(o1);
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.java.time.format.DateTimeFormatterBuilder) o3).toFormatter();
                    block = 14; continue;
                case 13:
                    arg1 = ((api.java.time.format.DateTimeFormatterBuilder) o3).toFormatter(o2);
                case 14:
                    i1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) o0).isLenient();
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    o1 = api.java.time.format.ResolverStyle.STRICT;
                    arg1 = ((api.java.time.format.DateTimeFormatter) arg1).withResolverStyle(o1);
                case 16:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasTimeZone();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getTimeZone();
                    o1 = ((api.java.util.TimeZone) o1).toZoneId();
                    arg1 = ((api.java.time.format.DateTimeFormatter) arg1).withZone(o1);
                case 18:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) o0).withDateFormat(arg1);
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getShape();
                    if (arg1 == null) { block = 23; continue; }
                case 20:
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._shape;
                    if (arg1 == arg2) { block = 23; continue; }
                case 21:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) o0).withShape(arg1);
                    block = 23; continue;
                case 22:
                    o0 = self;
                case 23:
                    return o0;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$parent$deserializeWithType(arg1, arg2, arg3);
        return arg1;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$parent$logicalType();
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).withLeniency(arg1);
        return arg1;
    }
}
