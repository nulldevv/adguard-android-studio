package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** InstantDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) */
public final class InstantDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer; */
    public static Object INSTANT;
    /** Ljava/util/regex/Pattern; */
    public static Object ISO8601_UTC_ZERO_OFFSET_SUFFIX_REGEX;
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer; */
    public static Object OFFSET_DATE_TIME;
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer; */
    public static Object ZONED_DATE_TIME;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Boolean; */
    public Object _adjustToContextTZOverride;
    /** Ljava/util/function/BiFunction; */
    public Object adjust;
    /** Ljava/util/function/Function; */
    public Object fromMilliseconds;
    /** Ljava/util/function/Function; */
    public Object fromNanoseconds;
    /** Ljava/util/function/Function; */
    public Object parsedToValue;
    public boolean replaceZeroOffsetAsZ;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i7 = 0, i8 = 0, i16 = 0;
        o0 = "\\+00:?(00)?$";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.ISO8601_UTC_ZERO_OFFSET_SUFFIX_REGEX = o0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.$allocate();
        o3 = api.java.time.format.DateTimeFormatter.ISO_INSTANT;
        o4 = api.com.fasterxml.jackson.datatype.jsr310.deser.g.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.g) o4).$init();
        o5 = api.com.fasterxml.jackson.datatype.jsr310.deser.i.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.i) o5).$init();
        o6 = api.com.fasterxml.jackson.datatype.jsr310.deser.j.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.j) o6).$init();
        i7 = 0;
        o7 = null;
        i8 = 1;
        o2 = api.java.time.Instant.class;
        o1 = o0;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) o1).$init(o2, o3, o4, o5, o6, o7, i8);
        api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.INSTANT = o0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.$allocate();
        o11 = api.java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        o12 = api.com.fasterxml.jackson.datatype.jsr310.deser.k.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.k) o12).$init();
        o13 = api.com.fasterxml.jackson.datatype.jsr310.deser.l.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.l) o13).$init();
        o14 = api.com.fasterxml.jackson.datatype.jsr310.deser.m.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.m) o14).$init();
        o15 = api.com.fasterxml.jackson.datatype.jsr310.deser.n.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.n) o15).$init();
        i16 = 1;
        o10 = api.java.time.OffsetDateTime.class;
        o9 = o0;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) o9).$init(o10, o11, o12, o13, o14, o15, i16);
        api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.OFFSET_DATE_TIME = o0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.$allocate();
        o3 = api.java.time.format.DateTimeFormatter.ISO_ZONED_DATE_TIME;
        o4 = api.com.fasterxml.jackson.datatype.jsr310.deser.c.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.c) o4).$init();
        o5 = api.com.fasterxml.jackson.datatype.jsr310.deser.d.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.d) o5).$init();
        o6 = api.com.fasterxml.jackson.datatype.jsr310.deser.e.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.e) o6).$init();
        o7 = api.com.fasterxml.jackson.datatype.jsr310.deser.h.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.h) o7).$init();
        i8 = 0;
        o8 = null;
        o2 = api.java.time.ZonedDateTime.class;
        o1 = o0;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) o1).$init(o2, o3, o4, o5, o6, o7, i8);
        api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.ZONED_DATE_TIME = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1).handledType();
        o1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) arg1)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, o1);
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).parsedToValue;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).parsedToValue = o0;
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).fromMilliseconds;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromMilliseconds = o0;
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).fromNanoseconds;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromNanoseconds = o0;
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).adjust;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).adjust = o0;
        iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).replaceZeroOffsetAsZ;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).replaceZeroOffsetAsZ = iA1;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._adjustToContextTZOverride = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1).handledType();
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, arg2);
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).parsedToValue;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).parsedToValue = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).fromMilliseconds;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromMilliseconds = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).fromNanoseconds;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromNanoseconds = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).adjust;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).adjust = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                    o0 = api.java.time.format.DateTimeFormatter.ISO_INSTANT;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    iA2 = 1;
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).replaceZeroOffsetAsZ = iA2;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1)._adjustToContextTZOverride;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._adjustToContextTZOverride = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer;Ljava/time/format/DateTimeFormatter;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1).handledType();
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, arg2, arg3);
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).parsedToValue;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).parsedToValue = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).fromMilliseconds;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromMilliseconds = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).fromNanoseconds;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromNanoseconds = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).adjust;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).adjust = arg2;
                    arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                    arg3 = api.java.time.format.DateTimeFormatter.ISO_INSTANT;
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    iA2 = 1;
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).replaceZeroOffsetAsZ = iA2;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1)._adjustToContextTZOverride;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._adjustToContextTZOverride = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Class;Ljava/time/format/DateTimeFormatter;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BiFunction;Z)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(arg1, arg2);
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).parsedToValue = arg3;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromMilliseconds = arg4;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromNanoseconds = arg5;
                    if (arg6 != null) { block = 2; continue; }
                case 1:
                    arg6 = api.com.fasterxml.jackson.datatype.jsr310.deser.b.$allocate();
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.b) arg6).$init();
                case 2:
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).adjust = arg6;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).replaceZeroOffsetAsZ = arg7;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._adjustToContextTZOverride = arg1;
                    return;
            }
        }
    }

    /** a(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments;)Ljava/time/ZonedDateTime; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$static$6(arg1);
        return arg1;
    }

    /** b(Ljava/time/OffsetDateTime;Ljava/time/ZoneId;)Ljava/time/OffsetDateTime; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$static$4(arg1, arg2);
        return arg1;
    }

    /** c(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromIntegerArguments;)Ljava/time/ZonedDateTime; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$static$5(arg1);
        return arg1;
    }

    /** d(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg1).lambda$_fromDecimal$8(arg2, arg3, arg4);
        return arg1;
    }

    /** e(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromIntegerArguments;)Ljava/time/OffsetDateTime; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$static$2(arg1);
        return arg1;
    }

    /** f(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromIntegerArguments;)Ljava/time/Instant; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$static$0(arg1);
        return arg1;
    }

    /** g(Ljava/time/temporal/Temporal;Ljava/time/ZoneId;)Ljava/time/temporal/Temporal; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$new$7(arg1, arg2);
        return arg1;
    }

    /** getZone(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/ZoneId; */
    public static Object getZone(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o1 = api.java.time.Instant.class;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTimeZone();
                    arg1 = ((api.java.util.TimeZone) arg1).toZoneId();
                case 3:
                    return arg1;
            }
        }
    }

    /** h(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments;)Ljava/time/OffsetDateTime; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$static$3(arg1);
        return arg1;
    }

    /** i(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments;)Ljava/time/Instant; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.lambda$static$1(arg1);
        return arg1;
    }

    /** lambda$_fromDecimal$8(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments; */
    public static Object lambda$_fromDecimal$8(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        long l1 = 0L;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments.$allocate();
        l1 = ((api.java.lang.Long) arg2).longValue();
        iA2 = ((api.java.lang.Integer) arg3).intValue();
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).getZone(arg1);
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) o0).$init(l1, iA2, arg1);
        return o0;
    }

    /** lambda$new$7(Ljava/time/temporal/Temporal;Ljava/time/ZoneId;)Ljava/time/temporal/Temporal; */
    public static Object lambda$new$7(Object arg1, Object arg2) throws Throwable {
        return arg1;
    }

    /** lambda$static$0(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromIntegerArguments;)Ljava/time/Instant; */
    public static Object lambda$static$0(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) arg1).value;
        arg1 = api.java.time.Instant.ofEpochMilli(l0);
        return arg1;
    }

    /** lambda$static$1(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments;)Ljava/time/Instant; */
    public static Object lambda$static$1(Object arg1) throws Throwable {
        int iA0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).integer;
        iA0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).fraction;
        l2 = (long) iA0;
        arg1 = api.java.time.Instant.ofEpochSecond(l0, l2);
        return arg1;
    }

    /** lambda$static$2(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromIntegerArguments;)Ljava/time/OffsetDateTime; */
    public static Object lambda$static$2(Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) arg1).value;
        o0 = api.java.time.Instant.ofEpochMilli(l0);
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) arg1).zoneId;
        arg1 = api.java.time.OffsetDateTime.ofInstant(o0, arg1);
        return arg1;
    }

    /** lambda$static$3(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments;)Ljava/time/OffsetDateTime; */
    public static Object lambda$static$3(Object arg1) throws Throwable {
        Object o0 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).integer;
        i2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).fraction;
        l2 = (long) i2;
        o0 = api.java.time.Instant.ofEpochSecond(l0, l2);
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).zoneId;
        arg1 = api.java.time.OffsetDateTime.ofInstant(o0, arg1);
        return arg1;
    }

    /** lambda$static$4(Ljava/time/OffsetDateTime;Ljava/time/ZoneId;)Ljava/time/OffsetDateTime; */
    public static Object lambda$static$4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.time.OffsetDateTime.MIN;
                    i0 = ((api.java.time.OffsetDateTime) arg1).isEqual(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.java.time.OffsetDateTime.MAX;
                    i0 = ((api.java.time.OffsetDateTime) arg1).isEqual(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = ((api.java.time.ZoneId) arg2).getRules();
                    o0 = ((api.java.time.OffsetDateTime) arg1).toLocalDateTime();
                    arg2 = ((api.java.time.zone.ZoneRules) arg2).getOffset(o0);
                    arg1 = ((api.java.time.OffsetDateTime) arg1).withOffsetSameInstant(arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** lambda$static$5(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromIntegerArguments;)Ljava/time/ZonedDateTime; */
    public static Object lambda$static$5(Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) arg1).value;
        o0 = api.java.time.Instant.ofEpochMilli(l0);
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) arg1).zoneId;
        arg1 = api.java.time.ZonedDateTime.ofInstant(o0, arg1);
        return arg1;
    }

    /** lambda$static$6(Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer$FromDecimalArguments;)Ljava/time/ZonedDateTime; */
    public static Object lambda$static$6(Object arg1) throws Throwable {
        Object o0 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).integer;
        i2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).fraction;
        l2 = (long) i2;
        o0 = api.java.time.Instant.ofEpochSecond(l0, l2);
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) arg1).zoneId;
        arg1 = api.java.time.ZonedDateTime.ofInstant(o0, arg1);
        return arg1;
    }

    /** replaceZeroOffsetAsZIfNecessary(Ljava/lang/String;)Ljava/lang/String; */
    public static Object replaceZeroOffsetAsZIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).replaceZeroOffsetAsZ;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.ISO8601_UTC_ZERO_OFFSET_SUFFIX_REGEX;
                    arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    o0 = "Z";
                    arg1 = ((api.java.util.regex.Matcher) arg1).replaceFirst(o0);
                case 2:
                    return arg1;
            }
        }
    }

    /** _countPeriods(Ljava/lang/String;)I */
    public static int _countPeriods(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i1);
                    i4 = 48;
                    if (i3 < i4) { block = 4; continue; }
                case 3:
                    i4 = 57;
                    if (i3 <= i4) { block = 6; continue; }
                case 4:
                    i4 = 46;
                    if (i3 != i4) { block = 7; continue; }
                case 5:
                    i2 = i2 + 1;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    iA1 = -1;
                    return iA1;
                case 8:
                    return i2;
            }
        }
    }

    /** _fromDecimal(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/math/BigDecimal;)Ljava/time/temporal/Temporal; */
    public static Object _fromDecimal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.f.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.f) o0).$init(self, arg1);
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.extractSecondsAndNanos(arg2, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments.class);
        arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromNanoseconds;
        arg1 = ((api.java.util.function.Function) arg2).apply(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
        return arg1;
    }

    /** _fromLong(Lcom/fasterxml/jackson/databind/DeserializationContext;J)Ljava/time/temporal/Temporal; */
    public static Object _fromLong(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromNanoseconds;
                    o1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments.$allocate();
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).getZone(arg1);
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromDecimalArguments) o1).$init(arg2, i2, arg1);
                    arg1 = ((api.java.util.function.Function) o0).apply(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).fromMilliseconds;
                    o1 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).getZone(arg1);
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer$FromIntegerArguments) o1).$init(arg2, arg1);
                    arg1 = ((api.java.util.function.Function) o0).apply(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                    return arg1;
            }
        }
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/time/temporal/Temporal; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.lang.String) arg3).trim();
                    i0 = ((api.java.lang.String) arg3).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._fromEmptyString(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                    o0 = api.java.time.format.DateTimeFormatter.ISO_INSTANT;
                    if (arg1 == o0) { block = 5; continue; }
                case 3:
                    o0 = api.java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    o0 = api.java.time.format.DateTimeFormatter.ISO_ZONED_DATE_TIME;
                    if (arg1 != o0) { block = 12; continue; }
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._countPeriods(arg3);
                    if (iA1 < 0) { block = 11; continue; }
                case 6:
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    try {
                        l0 = api.java.lang.Long.parseLong(arg3);
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._fromLong(arg2, l0);
                        return arg1;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        i0 = 1;
                        if (iA1 != i0) { block = 11; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        arg1 = api.java.math.BigDecimal.$allocate();
                        ((api.java.math.BigDecimal) arg1).$init$2(arg3);
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._fromDecimal(arg2, arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    return arg1;
                case 11:
                    arg3 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).replaceZeroOffsetAsZIfNecessary(arg3);
                case 12:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        arg1 = ((api.java.time.format.DateTimeFormatter) arg1).parse(arg3);
                        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).parsedToValue;
                        arg1 = ((api.java.util.function.Function) o0).apply(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                        i0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).shouldAdjustToContextTimezone(arg2);
                        if (i0 == 0) { block = 16; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).adjust;
                        o1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).getZone(arg2);
                        arg1 = ((api.java.util.function.BiFunction) o0).apply(arg1, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    return arg1;
                case 15:
                    arg1 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                case 16:
                    return arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$parent$createContextual(arg1, arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.class);
                    if (o0 == self) { block = 6; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatOverrides(arg1, arg2, o1);
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    arg2 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.$allocate();
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getFeature(o1);
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg2).$init(o0, o1);
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).hasLenient();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getLenient();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) arg2).withLeniency(arg1);
                    block = 6; continue;
                case 5:
                    o0 = arg2;
                case 6:
                    return o0;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/temporal/Temporal; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i1 = 12;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    o0 = new api.com.fasterxml.jackson.core.JsonToken[] {(api.com.fasterxml.jackson.core.JsonToken) o0, (api.com.fasterxml.jackson.core.JsonToken) o1, (api.com.fasterxml.jackson.core.JsonToken) o2};
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleUnexpectedToken(arg2, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._fromDecimal(arg2, arg1);
                    return arg1;
                case 8:
                    l0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._fromLong(arg2, l0);
                    return arg1;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
                    return arg1;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** shouldAdjustToContextTimezone(Lcom/fasterxml/jackson/databind/DeserializationContext;)Z */
    public static int shouldAdjustToContextTimezone(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self)._adjustToContextTZOverride;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                case 3:
                    return iA1;
            }
        }
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer; */
    public static Object withDateFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) o0).$init$2(self, arg1);
                    return o0;
            }
        }
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withDateFormat$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).withDateFormat(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) o0).$init(self, o1, arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/InstantDeserializer; */
    public static Object withShape(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withShape$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer) self).withShape(arg1);
        return arg1;
    }
}
