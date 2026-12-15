package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** TypeIdResolverBase.java (com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) */
public final class TypeIdResolverBase {
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _baseType;
    /** Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public Object _typeFactory;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self).$init(o0, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/type/TypeFactory;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._baseType = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._typeFactory = arg2;
        return;
    }

    /** getDescForKnownTypeIds()Ljava/lang/String; */
    public static Object getDescForKnownTypeIds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** idFromBaseType()Ljava/lang/String; */
    public static Object idFromBaseType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._baseType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        i1 = 0;
        o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeIdResolver) self).idFromValueAndType(o1, o0);
        return o0;
    }

    /** init(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        return;
    }

    /** typeFromId(Lcom/fasterxml/jackson/databind/DatabindContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object typeFromId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalStateException.$allocate();
        arg2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg2).$init();
        o0 = "Sub-class ";
        ((api.java.lang.StringBuilder) arg2).append(o0);
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).getName();
        ((api.java.lang.StringBuilder) arg2).append(o0);
        o0 = " MUST implement `typeFromId(DatabindContext,String)";
        ((api.java.lang.StringBuilder) arg2).append(o0);
        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
        ((api.java.lang.IllegalStateException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }
}
