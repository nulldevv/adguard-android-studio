package lowered.com.fasterxml.jackson.databind.deser.std;

/** DateDeserializers.java (com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) */
public final class DateDeserializers$CalendarDeserializer {
    /** Ljava/lang/reflect/Constructor; */
    public Object _defaultCtor;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.java.util.Calendar.class;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) self)._defaultCtor = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$CalendarDeserializer;Ljava/text/DateFormat;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$init(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) arg1)._defaultCtor;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) self)._defaultCtor = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$init(arg1);
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findConstructor(arg1, i0);
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) self)._defaultCtor = arg1;
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$parent$createContextual(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Calendar; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._parseDate(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) self)._defaultCtor;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).constructCalendar(arg1);
                    return arg1;
                case 4:
                    try {
                        o0 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o0 = bridge.Runtime.cast(o0, api.java.util.Calendar.class);
                        l1 = ((api.java.util.Date) arg1).getTime();
                        ((api.java.util.Calendar) o0).setTimeInMillis(l1);
                        o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getTimeZone();
                        if (o1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Calendar) o0).setTimeZone(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    block = 9; continue;
                case 8:
                    return o0;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o1, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Calendar.class);
                    return arg1;
            }
        }
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = api.java.util.GregorianCalendar.$allocate();
        ((api.java.util.GregorianCalendar) arg1).$init();
        l0 = 0L;
        ((api.java.util.Calendar) arg1).setTimeInMillis(l0);
        return arg1;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).$parent$logicalType();
        return o0;
    }

    /** withDateFormat(Ljava/text/DateFormat;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$CalendarDeserializer; */
    public static Object withDateFormat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** withDateFormat(Ljava/text/DateFormat;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$DateBasedDeserializer; */
    public static Object withDateFormat$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer) self).withDateFormat(arg1, arg2);
        return arg1;
    }
}
