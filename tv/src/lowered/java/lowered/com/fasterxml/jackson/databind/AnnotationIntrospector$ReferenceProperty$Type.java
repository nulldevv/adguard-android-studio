package lowered.com.fasterxml.jackson.databind;

/** AnnotationIntrospector.java (com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type) */
public final class AnnotationIntrospector$ReferenceProperty$Type {
    /** [Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty$Type; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty$Type; */
    public static Object BACK_REFERENCE;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty$Type; */
    public static Object MANAGED_REFERENCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.$allocate();
        o1 = "MANAGED_REFERENCE";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.MANAGED_REFERENCE = o0;
        o1 = api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.$allocate();
        o2 = "BACK_REFERENCE";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.BACK_REFERENCE = o1;
        o0 = new api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type[] {(api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type) o0, (api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type) o1};
        api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty$Type; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty$Type; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_AnnotationIntrospector$ReferenceProperty$Type$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type[].class);
        return o0;
    }
}
