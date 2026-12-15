package lowered.com.fasterxml.jackson.databind.annotation;

/** JsonSerialize.java (com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing) */
public final class JsonSerialize$Typing {
    /** [Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public static Object DEFAULT_TYPING;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public static Object DYNAMIC;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public static Object STATIC;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.$allocate();
        o1 = "DYNAMIC";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.DYNAMIC = o0;
        o1 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.$allocate();
        o2 = "STATIC";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.STATIC = o1;
        o2 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.$allocate();
        o3 = "DEFAULT_TYPING";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.DEFAULT_TYPING = o2;
        o0 = new api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing[] {(api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing) o0, (api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing) o1, (api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing) o2};
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_annotation_JsonSerialize$Typing$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing[].class);
        return o0;
    }
}
