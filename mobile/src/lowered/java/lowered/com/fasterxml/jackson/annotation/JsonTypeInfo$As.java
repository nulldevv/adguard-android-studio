package lowered.com.fasterxml.jackson.annotation;

/** JsonTypeInfo.java (com.fasterxml.jackson.annotation.JsonTypeInfo$As) */
public final class JsonTypeInfo$As {
    /** [Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object EXISTING_PROPERTY;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object EXTERNAL_PROPERTY;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object PROPERTY;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object WRAPPER_ARRAY;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object WRAPPER_OBJECT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.$allocate();
        o1 = "PROPERTY";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.PROPERTY = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.$allocate();
        o2 = "WRAPPER_OBJECT";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_OBJECT = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.$allocate();
        o3 = "WRAPPER_ARRAY";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_ARRAY = o2;
        o3 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.$allocate();
        o4 = "EXTERNAL_PROPERTY";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY = o3;
        o4 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.$allocate();
        o5 = "EXISTING_PROPERTY";
        i6 = 4;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o4).$init(o5, i6);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXISTING_PROPERTY = o4;
        o0 = new api.com.fasterxml.jackson.annotation.JsonTypeInfo$As[] {(api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o0, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o1, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o2, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o3, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$As) o4};
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonTypeInfo$As$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonTypeInfo$As[].class);
        return o0;
    }
}
