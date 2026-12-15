package lowered.com.fasterxml.jackson.annotation;

/** JsonTypeInfo.java (com.fasterxml.jackson.annotation.JsonTypeInfo$Id) */
public final class JsonTypeInfo$Id {
    /** [Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object CLASS;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object CUSTOM;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object DEDUCTION;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object MINIMAL_CLASS;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object NAME;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object NONE;
    public String _defaultPropertyName;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o0).$init(o1, i2, o3);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NONE = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$allocate();
        i2 = 1;
        o4 = "@class";
        o5 = "CLASS";
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o1).$init(o5, i2, o4);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CLASS = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$allocate();
        i4 = 2;
        o5 = "@c";
        o6 = "MINIMAL_CLASS";
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o2).$init(o6, i4, o5);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.MINIMAL_CLASS = o2;
        o4 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$allocate();
        i5 = 3;
        o6 = "@type";
        o7 = "NAME";
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o4).$init(o7, i5, o6);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NAME = o4;
        o5 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$allocate();
        o6 = "DEDUCTION";
        i7 = 4;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o5).$init(o6, i7, o3);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.DEDUCTION = o5;
        o6 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$allocate();
        o7 = "CUSTOM";
        i8 = 5;
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o6).$init(o7, i8, o3);
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CUSTOM = o6;
        o3 = o4;
        o4 = o5;
        o5 = o6;
        o0 = new api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id[] {(api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o0, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o1, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o2, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o3, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o4, (api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) o5};
        api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) self)._defaultPropertyName = arg3;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonTypeInfo$Id$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id[].class);
        return o0;
    }

    /** getDefaultPropertyName()Ljava/lang/String; */
    public static Object getDefaultPropertyName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) self)._defaultPropertyName;
        return o0;
    }
}
