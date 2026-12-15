package lowered.com.fasterxml.jackson.annotation;

/** JsonInclude.java (com.fasterxml.jackson.annotation.JsonInclude$Include) */
public final class JsonInclude$Include {
    /** [Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object ALWAYS;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object CUSTOM;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object NON_ABSENT;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object NON_DEFAULT;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object NON_EMPTY;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object NON_NULL;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object USE_DEFAULTS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$allocate();
        o1 = "ALWAYS";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Include) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$allocate();
        o2 = "NON_NULL";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Include) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_NULL = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$allocate();
        o3 = "NON_ABSENT";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Include) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_ABSENT = o2;
        o3 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$allocate();
        o4 = "NON_EMPTY";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Include) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY = o3;
        o4 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$allocate();
        o5 = "NON_DEFAULT";
        i6 = 4;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Include) o4).$init(o5, i6);
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_DEFAULT = o4;
        o5 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$allocate();
        o6 = "CUSTOM";
        i7 = 5;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Include) o5).$init(o6, i7);
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.CUSTOM = o5;
        o6 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$allocate();
        o7 = "USE_DEFAULTS";
        i8 = 6;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Include) o6).$init(o7, i8);
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS = o6;
        o0 = new api.com.fasterxml.jackson.annotation.JsonInclude$Include[] {(api.com.fasterxml.jackson.annotation.JsonInclude$Include) o0, (api.com.fasterxml.jackson.annotation.JsonInclude$Include) o1, (api.com.fasterxml.jackson.annotation.JsonInclude$Include) o2, (api.com.fasterxml.jackson.annotation.JsonInclude$Include) o3, (api.com.fasterxml.jackson.annotation.JsonInclude$Include) o4, (api.com.fasterxml.jackson.annotation.JsonInclude$Include) o5, (api.com.fasterxml.jackson.annotation.JsonInclude$Include) o6};
        api.com.fasterxml.jackson.annotation.JsonInclude$Include.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonInclude$Include.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonInclude$Include$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonInclude$Include[].class);
        return o0;
    }
}
