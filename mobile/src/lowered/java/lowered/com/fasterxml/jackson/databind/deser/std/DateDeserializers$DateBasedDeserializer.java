package lowered.com.fasterxml.jackson.databind.deser.std;

/** DateDeserializers.java (com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) */
public abstract class DateDeserializers$DateBasedDeserializer {
    /** Ljava/text/DateFormat; */
    public Object _customFormat;
    public String _formatString;

    /** withDateFormat(Ljava/text/DateFormat;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$DateBasedDeserializer; */
    public abstract Object withDateFormat(Object arg1, String arg2);

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/DateDeserializers$DateBasedDeserializer;Ljava/text/DateFormat;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) arg1)._valueClass;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._customFormat = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._formatString = arg3;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._customFormat = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._formatString = arg1;
        return;
    }

    /** _parseDate(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/Date; */
    public static Object _parseDate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._customFormat;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    arg2 = api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    arg1 = api.java.util.Date.$allocate();
                    l0 = 0L;
                    ((api.java.util.Date) arg1).$init(l0);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._customFormat;
                    bridge.Runtime.lock(o0);
                case 7:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._customFormat;
                        arg1 = ((api.java.text.DateFormat) o1).parse(arg1);
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                        o2 = "expected format \"%s\"";
                        o3 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._formatString;
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o1, arg1, o2, o3);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$parent$_parseDate(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg2 == null) { block = 28; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getTimeZone();
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLenient();
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasPattern();
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getPattern();
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLocale();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLocale();
                    block = 5; continue;
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getLocale();
                case 5:
                    o3 = api.java.text.SimpleDateFormat.$allocate();
                    ((api.java.text.SimpleDateFormat) o3).$init(o2, arg2);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTimeZone();
                case 7:
                    ((api.java.text.DateFormat) o3).setTimeZone(o0);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.java.lang.Boolean) o1).booleanValue();
                    ((api.java.text.DateFormat) o3).setLenient(iA1);
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).withDateFormat(o3, o2);
                    return arg1;
                case 10:
                    o2 = api.com.fasterxml.jackson.databind.util.StdDateFormat.class;
                    if (o0 == null) { block = 20; continue; }
                case 11:
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o3).getDateFormat();
                    o4 = ((api.java.lang.Object) o3).$getClass();
                    if (o4 != o2) { block = 17; continue; }
                case 12:
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLocale();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLocale();
                    block = 15; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getLocale();
                case 15:
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.util.StdDateFormat.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o3).withTimeZone(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) arg2).withLocale(arg1);
                    if (o1 == null) { block = 19; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) arg1).withLenient(o1);
                    block = 19; continue;
                case 17:
                    arg1 = ((api.java.text.DateFormat) o3).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.java.text.DateFormat.class);
                    ((api.java.text.DateFormat) arg1).setTimeZone(o0);
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    iA2 = ((api.java.lang.Boolean) o1).booleanValue();
                    ((api.java.text.DateFormat) arg1).setLenient(iA2);
                case 19:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._formatString;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).withDateFormat(arg1, arg2);
                    return arg1;
                case 20:
                    if (o1 == null) { block = 28; continue; }
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDateFormat();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self)._formatString;
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    if (o0 != o2) { block = 23; continue; }
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.util.StdDateFormat.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) arg1).withLenient(o1);
                    arg2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) arg1).toPattern();
                    block = 25; continue;
                case 23:
                    arg1 = ((api.java.text.DateFormat) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.java.text.DateFormat.class);
                    i0 = ((api.java.lang.Boolean) o1).booleanValue();
                    ((api.java.text.DateFormat) arg1).setLenient(i0);
                    i0 = (arg1 instanceof api.java.text.SimpleDateFormat ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.text.SimpleDateFormat.class);
                    ((api.java.text.SimpleDateFormat) o0).toPattern();
                case 25:
                    if (arg2 != null) { block = 27; continue; }
                case 26:
                    arg2 = "[unknown]";
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer) self).withDateFormat(arg1, arg2);
                    return arg1;
                case 28:
                    return self;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.DateTime;
        return o0;
    }
}
