package lowered.com.fasterxml.jackson.annotation;

/** JsonProperty.java (com.fasterxml.jackson.annotation.JsonProperty$Access) */
public final class JsonProperty$Access {
    /** [Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object AUTO;
    /** Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object READ_ONLY;
    /** Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object READ_WRITE;
    /** Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object WRITE_ONLY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.$allocate();
        o1 = "AUTO";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonProperty$Access) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.JsonProperty$Access.AUTO = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.$allocate();
        o2 = "READ_ONLY";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.JsonProperty$Access) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.JsonProperty$Access.READ_ONLY = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.$allocate();
        o3 = "WRITE_ONLY";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.JsonProperty$Access) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.JsonProperty$Access.WRITE_ONLY = o2;
        o3 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.$allocate();
        o4 = "READ_WRITE";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.JsonProperty$Access) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.JsonProperty$Access.READ_WRITE = o3;
        o0 = new api.com.fasterxml.jackson.annotation.JsonProperty$Access[] {(api.com.fasterxml.jackson.annotation.JsonProperty$Access) o0, (api.com.fasterxml.jackson.annotation.JsonProperty$Access) o1, (api.com.fasterxml.jackson.annotation.JsonProperty$Access) o2, (api.com.fasterxml.jackson.annotation.JsonProperty$Access) o3};
        api.com.fasterxml.jackson.annotation.JsonProperty$Access.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonProperty$Access.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonProperty$Access.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonProperty$Access$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonProperty$Access[].class);
        return o0;
    }
}
