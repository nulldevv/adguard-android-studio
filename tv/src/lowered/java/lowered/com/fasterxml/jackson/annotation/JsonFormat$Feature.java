package lowered.com.fasterxml.jackson.annotation;

/** JsonFormat.java (com.fasterxml.jackson.annotation.JsonFormat$Feature) */
public final class JsonFormat$Feature {
    /** [Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object ACCEPT_CASE_INSENSITIVE_PROPERTIES;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object ACCEPT_CASE_INSENSITIVE_VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object ACCEPT_SINGLE_VALUE_AS_ARRAY;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object ADJUST_DATES_TO_CONTEXT_TIME_ZONE;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object WRITE_DATES_WITH_ZONE_ID;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object WRITE_SORTED_MAP_ENTRIES;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o1 = "ACCEPT_SINGLE_VALUE_AS_ARRAY";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o2 = "ACCEPT_CASE_INSENSITIVE_PROPERTIES";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o3 = "ACCEPT_CASE_INSENSITIVE_VALUES";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_CASE_INSENSITIVE_VALUES = o2;
        o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o4 = "WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS = o3;
        o4 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o5 = "WRITE_DATES_WITH_ZONE_ID";
        i6 = 4;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o4).$init(o5, i6);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_DATES_WITH_ZONE_ID = o4;
        o5 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o6 = "WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED";
        i7 = 5;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o5).$init(o6, i7);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED = o5;
        o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o7 = "WRITE_SORTED_MAP_ENTRIES";
        i8 = 6;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o6).$init(o7, i8);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_SORTED_MAP_ENTRIES = o6;
        o7 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$allocate();
        o8 = "ADJUST_DATES_TO_CONTEXT_TIME_ZONE";
        i9 = 7;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o7).$init(o8, i9);
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE = o7;
        o0 = new api.com.fasterxml.jackson.annotation.JsonFormat$Feature[] {(api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o0, (api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o1, (api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o2, (api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o3, (api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o4, (api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o5, (api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o6, (api.com.fasterxml.jackson.annotation.JsonFormat$Feature) o7};
        api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonFormat$Feature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonFormat$Feature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonFormat$Feature[].class);
        return o0;
    }
}
