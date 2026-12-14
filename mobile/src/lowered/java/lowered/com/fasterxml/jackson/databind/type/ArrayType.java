package lowered.com.fasterxml.jackson.databind.type;

/** com.fasterxml.jackson.databind.type.ArrayType */
public final class ArrayType {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _componentType;
    /** Ljava/lang/Object; */
    public Object _emptyArray;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/type/TypeBindings;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i8 = 0;
        o1 = ((api.java.lang.Object) arg3).$getClass();
        i5 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).$hashCode();
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        o2 = arg2;
        o6 = arg4;
        o7 = arg5;
        i8 = arg6;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) o0).$init(o1, o2, o3, o4, i5, o6, o7, i8);
        ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType = arg1;
        ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._emptyArray = arg3;
        return;
    }

    /** _reportUnsupported()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _reportUnsupported(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Cannot narrow or widen array types";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** construct(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object construct(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.type.ArrayType.construct(arg1, arg2, o0, o0);
        return arg1;
    }

    /** construct(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/type/TypeBindings;Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i8 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
        i1 = 0;
        o1 = null;
        o5 = api.java.lang.reflect.Array.newInstance(o0, i1);
        o0 = api.com.fasterxml.jackson.databind.type.ArrayType.$allocate();
        i8 = 0;
        o8 = null;
        o2 = o0;
        o3 = arg1;
        o4 = arg2;
        o6 = arg3;
        o7 = arg4;
        ((api.com.fasterxml.jackson.databind.type.ArrayType) o2).$init(o3, o4, o5, o6, o7, i8);
        return o0;
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._reportUnsupported();
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = api.com.fasterxml.jackson.databind.type.ArrayType.class;
                    if (o1 == o2) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.ArrayType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) arg1)._componentType;
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getContentType()Lcom/fasterxml/jackson/core/type/ResolvedType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self).getContentType();
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
        return o0;
    }

    /** getContentTypeHandler()Ljava/lang/Object; */
    public static Object getContentTypeHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
        return o0;
    }

    /** getContentValueHandler()Ljava/lang/Object; */
    public static Object getContentValueHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
        return o0;
    }

    /** getEmptyArray()[Ljava/lang/Object; */
    public static Object getEmptyArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._emptyArray;
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        return o0;
    }

    /** getErasedSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getErasedSignature(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 91;
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getErasedSignature(arg1);
        return arg1;
    }

    /** getGenericSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getGenericSignature(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 91;
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getGenericSignature(arg1);
        return arg1;
    }

    /** hasGenericTypes()Z */
    public static int hasGenericTypes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
        i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasGenericTypes();
        return i0;
    }

    /** hasHandlers()Z */
    public static int hasHandlers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) self).$parent$hasHandlers();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasHandlers();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isAbstract()Z */
    public static int isAbstract(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isArrayType()Z */
    public static int isArrayType(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isConcrete()Z */
    public static int isConcrete(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isContainerType()Z */
    public static int isContainerType(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** refine(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refine(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[array type, component type: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withContentType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i8 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
        i1 = 0;
        o1 = null;
        o5 = api.java.lang.reflect.Array.newInstance(o0, i1);
        o0 = api.com.fasterxml.jackson.databind.type.ArrayType.$allocate();
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o2 = o0;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.type.ArrayType) o2).$init(o3, o4, o5, o6, o7, i8);
        return o0;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self).withContentTypeHandler(arg1);
        return arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object withContentTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ArrayType.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withTypeHandler(arg1);
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._emptyArray;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.ArrayType) o1).$init(o2, o3, o4, o5, o6, i7);
                    return o0;
            }
        }
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object withContentValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ArrayType.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withValueHandler(arg1);
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._emptyArray;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.ArrayType) o1).$init(o2, o3, o4, o5, o6, i7);
                    return o0;
            }
        }
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self).withStaticTyping();
        return o0;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object withStaticTyping$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ArrayType.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withStaticTyping();
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._emptyArray;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = 1;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.ArrayType) o1).$init(o2, o3, o4, o5, o6, i7);
                    return o0;
            }
        }
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object withTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ArrayType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._emptyArray;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o6 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.ArrayType) o1).$init(o2, o3, o4, o5, o6, i7);
                    return o0;
            }
        }
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self).withValueHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ArrayType; */
    public static Object withValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ArrayType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._componentType;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.ArrayType) self)._emptyArray;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o5 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.ArrayType) o1).$init(o2, o3, o4, o5, o6, i7);
                    return o0;
            }
        }
    }
}
