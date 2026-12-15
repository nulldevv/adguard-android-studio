package lowered.com.fasterxml.jackson.databind.annotation;

/** JsonSerialize.java (com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) */
public final class JsonSerialize$Inclusion {
    /** [Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object ALWAYS;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object DEFAULT_INCLUSION;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object NON_DEFAULT;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object NON_EMPTY;
    /** Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object NON_NULL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.$allocate();
        o1 = "ALWAYS";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.ALWAYS = o0;
        o1 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.$allocate();
        o2 = "NON_NULL";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.NON_NULL = o1;
        o2 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.$allocate();
        o3 = "NON_DEFAULT";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.NON_DEFAULT = o2;
        o3 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.$allocate();
        o4 = "NON_EMPTY";
        i5 = 3;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o3).$init(o4, i5);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.NON_EMPTY = o3;
        o4 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.$allocate();
        o5 = "DEFAULT_INCLUSION";
        i6 = 4;
        ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o4).$init(o5, i6);
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.DEFAULT_INCLUSION = o4;
        o0 = new api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion[] {(api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o0, (api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o1, (api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o2, (api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o3, (api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion) o4};
        api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_annotation_JsonSerialize$Inclusion$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion[].class);
        return o0;
    }
}
