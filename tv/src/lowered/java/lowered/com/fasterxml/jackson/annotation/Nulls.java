package lowered.com.fasterxml.jackson.annotation;

/** Nulls.java (com.fasterxml.jackson.annotation.Nulls) */
public final class Nulls {
    /** [Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object AS_EMPTY;
    /** Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object DEFAULT;
    /** Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object FAIL;
    /** Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object SET;
    /** Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object SKIP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.com.fasterxml.jackson.annotation.Nulls.$allocate();
        o1 = "SET";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.Nulls) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.Nulls.SET = o0;
        o1 = api.com.fasterxml.jackson.annotation.Nulls.$allocate();
        o2 = "SKIP";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.Nulls) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.Nulls.SKIP = o1;
        o2 = api.com.fasterxml.jackson.annotation.Nulls.$allocate();
        o3 = "FAIL";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.Nulls) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.Nulls.FAIL = o2;
        o3 = api.com.fasterxml.jackson.annotation.Nulls.$allocate();
        o4 = "AS_EMPTY";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.Nulls) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.Nulls.AS_EMPTY = o3;
        o4 = api.com.fasterxml.jackson.annotation.Nulls.$allocate();
        o5 = "DEFAULT";
        i6 = 4;
        ((api.com.fasterxml.jackson.annotation.Nulls) o4).$init(o5, i6);
        api.com.fasterxml.jackson.annotation.Nulls.DEFAULT = o4;
        o0 = new api.com.fasterxml.jackson.annotation.Nulls[] {(api.com.fasterxml.jackson.annotation.Nulls) o0, (api.com.fasterxml.jackson.annotation.Nulls) o1, (api.com.fasterxml.jackson.annotation.Nulls) o2, (api.com.fasterxml.jackson.annotation.Nulls) o3, (api.com.fasterxml.jackson.annotation.Nulls) o4};
        api.com.fasterxml.jackson.annotation.Nulls.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.Nulls.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.Nulls.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.Nulls.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_Nulls$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.Nulls[].class);
        return o0;
    }
}
