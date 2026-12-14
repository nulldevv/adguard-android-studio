package lowered.com.fasterxml.jackson.databind.type;

/** com.fasterxml.jackson.databind.type.MapType */
public final class MapType {
    public static final long serialVersionUID = 1L;

    /** <init>(Lcom/fasterxml/jackson/databind/type/TypeBase;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object construct(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getTypeParameters();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.create(arg1, arg2, arg3);
                case 4:
                    o3 = o0;
                    block = 6; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
                    block = 4; continue;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
                    o4 = api.com.fasterxml.jackson.databind.type.TypeBase._bogusSuperClass(arg1);
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o1 = o0;
                    o2 = arg1;
                    o6 = arg2;
                    o7 = arg3;
                    ((api.com.fasterxml.jackson.databind.type.MapType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o0 = o10;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        o1 = arg1;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** refine(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refine(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o5 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[map type; class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " -> ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withContentType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o7 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.MapType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withContentTypeHandler(arg1);
        return arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withContentTypeHandler$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withContentTypeHandler(arg1);
        return arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withContentTypeHandler$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withTypeHandler(arg1);
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withContentValueHandler$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withContentValueHandler$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withValueHandler(arg1);
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withKeyType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withKeyType(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withKeyType(arg1);
        return arg1;
    }

    /** withKeyType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withKeyType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o7 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o6 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.MapType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withKeyTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withKeyTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withKeyTypeHandler(arg1);
        return arg1;
    }

    /** withKeyTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withKeyTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o5 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withTypeHandler(arg1);
        o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withKeyValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withKeyValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withKeyValueHandler(arg1);
        return arg1;
    }

    /** withKeyValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withKeyValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o5 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withValueHandler(arg1);
        o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withStaticTyping();
        return o0;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withStaticTyping$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withStaticTyping();
        return o0;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withStaticTyping$3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withStaticTyping();
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withStaticTyping();
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = 1;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.MapType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withTypeHandler$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withTypeHandler$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        o8 = arg1;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withValueHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withValueHandler$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapType) self).withValueHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object withValueHandler$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        o7 = arg1;
        ((api.com.fasterxml.jackson.databind.type.MapType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }
}
