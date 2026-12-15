package lowered.com.fasterxml.jackson.datatype.jsr310;

/** JSR310Module.java (com.fasterxml.jackson.datatype.jsr310.JSR310Module) */
public final class JSR310Module {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.PackageVersion.VERSION;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$init(o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.INSTANT;
        o1 = api.java.time.Instant.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o1, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.OFFSET_DATE_TIME;
        o2 = api.java.time.OffsetDateTime.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o2, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.ZONED_DATE_TIME;
        o3 = api.java.time.ZonedDateTime.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o3, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer.INSTANCE;
        o4 = api.java.time.Duration.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o4, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.INSTANCE;
        o5 = api.java.time.LocalDateTime.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o5, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.INSTANCE;
        o6 = api.java.time.LocalDate.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o6, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer.INSTANCE;
        o7 = api.java.time.LocalTime.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o7, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer.INSTANCE;
        o8 = api.java.time.MonthDay.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o8, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer.INSTANCE;
        o9 = api.java.time.OffsetTime.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o9, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.PERIOD;
        o10 = api.java.time.Period.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o10, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer.INSTANCE;
        o11 = api.java.time.Year.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o11, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.YearMonthDeserializer.INSTANCE;
        o12 = api.java.time.YearMonth.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o12, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.ZONE_ID;
        o13 = api.java.time.ZoneId.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o13, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310StringParsableDeserializer.ZONE_OFFSET;
        o14 = api.java.time.ZoneOffset.class;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addDeserializer(o14, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o4, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o1, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o5, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o6, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o7, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.MonthDaySerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o8, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o2, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.OffsetTimeSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o9, o0);
        o0 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer) o0).$init(o10);
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o10, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.YearSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o11, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.YearMonthSerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o12, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.JSR310Module._zonedWithZoneId();
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o3, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.ZoneIdSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.ZoneIdSerializer) o0).$init();
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o13, o0);
        o0 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer) o0).$init(o14);
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addSerializer(o14, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeySerializer(o3, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.DurationKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o4, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.InstantKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o1, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.LocalDateTimeKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o5, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.LocalDateKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o6, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.LocalTimeKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o7, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o8, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetDateTimeKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o2, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetTimeKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o9, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.PeriodKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o10, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o11, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o12, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.ZonedDateTimeKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o3, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.ZoneIdKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o13, o0);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.ZoneOffsetKeyDeserializer.INSTANCE;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).addKeyDeserializer(o14, o0);
        return;
    }

    /** _zonedWithZoneId()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _zonedWithZoneId() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeWithZoneIdSerializer.INSTANCE;
        return o0;
    }

    /** _findFactory(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Ljava/lang/String;[Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object _findFactory(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg1).getFactoryMethods();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getName();
                    i2 = ((api.java.lang.String) arg2).$equals(o2);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterCount();
                    if (i2 == i0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (iA1 >= i0) { block = 8; continue; }
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o1).getParameter(iA1);
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg2).getRawType();
                    o2 = ((Object[]) arg3)[iA1];
                    ((api.java.lang.Class) arg2).isAssignableFrom(o2);
                    iA1 = iA1 + 1;
                    block = 6; continue;
                case 8:
                    return o1;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** setupModule(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V */
    public static void setupModule(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$parent$setupModule(arg1);
        o0 = api.com.fasterxml.jackson.datatype.jsr310.JSR310Module$1.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.JSR310Module$1) o0).$init(self);
        ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addValueInstantiators(o0);
        return;
    }
}
