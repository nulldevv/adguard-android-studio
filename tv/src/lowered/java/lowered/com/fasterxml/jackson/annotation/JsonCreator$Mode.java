package lowered.com.fasterxml.jackson.annotation;

/** JsonCreator.java (com.fasterxml.jackson.annotation.JsonCreator$Mode) */
public final class JsonCreator$Mode {
    /** [Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object DEFAULT;
    /** Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object DELEGATING;
    /** Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object DISABLED;
    /** Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object PROPERTIES;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.$allocate();
        o1 = "DEFAULT";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DEFAULT = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.$allocate();
        o2 = "DELEGATING";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DELEGATING = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.$allocate();
        o3 = "PROPERTIES";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.JsonCreator$Mode.PROPERTIES = o2;
        o3 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.$allocate();
        o4 = "DISABLED";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED = o3;
        o0 = new api.com.fasterxml.jackson.annotation.JsonCreator$Mode[] {(api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o0, (api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o1, (api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o2, (api.com.fasterxml.jackson.annotation.JsonCreator$Mode) o3};
        api.com.fasterxml.jackson.annotation.JsonCreator$Mode.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonCreator$Mode.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonCreator$Mode$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonCreator$Mode[].class);
        return o0;
    }
}
