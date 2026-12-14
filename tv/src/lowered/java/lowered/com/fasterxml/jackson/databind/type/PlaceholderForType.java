package lowered.com.fasterxml.jackson.databind.type;

/** com.fasterxml.jackson.databind.type.PlaceholderForType */
public final class PlaceholderForType {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _actualType;
    public int _ordinal;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o2 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
        o3 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o1 = api.java.lang.Object.class;
        i4 = 0;
        o4 = null;
        i5 = 1;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) o0).$init(o1, o2, o3, o4, i5, o6, o7, i8);
        ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._ordinal = arg1;
        return;
    }

    /** _unsupported()Ljava/lang/Object; */
    public static Object _unsupported(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Operation should not be attempted on ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.Object) self).$getClass();
        o2 = ((api.java.lang.Class) o2).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
        return arg1;
    }

    /** actualType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object actualType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._actualType;
        return o0;
    }

    /** actualType(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void actualType$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._actualType = arg1;
        return;
    }

    /** buildCanonicalName()Ljava/lang/String; */
    public static Object buildCanonicalName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self).$toString();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** getErasedSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getErasedSignature(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 36;
        ((api.java.lang.StringBuilder) arg1).append$2(i0);
        i0 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._ordinal;
        i0 = i0 + 1;
        ((api.java.lang.StringBuilder) arg1).append(i0);
        return arg1;
    }

    /** getGenericSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getGenericSignature(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self).getErasedSignature(arg1);
        return arg1;
    }

    /** isContainerType()Z */
    public static int isContainerType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** refine(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refine(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o0 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self).getErasedSignature(o0);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withContentType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentType(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
        return arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
        return arg1;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JavaType.class);
        return o0;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.PlaceholderForType) self)._unsupported();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
        return arg1;
    }
}
