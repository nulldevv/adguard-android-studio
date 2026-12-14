package lowered.com.fasterxml.jackson.databind.type;

/** com.fasterxml.jackson.databind.type.ResolvedRecursiveType */
public final class ResolvedRecursiveType {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _referencedType;

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) o0).$init(o1, o2, o3, o4, i5, o6, o7, i8);
        return;
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        return self;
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
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getBindings()Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object getBindings(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getBindings();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).$parent$getBindings();
                    return o0;
            }
        }
    }

    /** getErasedSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getErasedSignature(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getErasedSignature(arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** getGenericSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getGenericSignature(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getErasedSignature(arg1);
                    return arg1;
                case 2:
                    o0 = "?";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
            }
        }
    }

    /** getSelfReferencedType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getSelfReferencedType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
        return o0;
    }

    /** getSuperClass()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getSuperClass(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getSuperClass();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).$parent$getSuperClass();
                    return o0;
            }
        }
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
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** setReference(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void setReference(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Trying to re-set self reference; old value = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ", new = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 40;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "[recursive type; ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) self)._referencedType;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "UNRESOLVED";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** withContentType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentType(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        return self;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        return self;
    }
}
