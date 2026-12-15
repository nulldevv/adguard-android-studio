package lowered.com.fasterxml.jackson.databind.type;

/** MapLikeType.java (com.fasterxml.jackson.databind.type.MapLikeType) */
public final class MapLikeType {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _keyType;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _valueType;

    /** <init>(Lcom/fasterxml/jackson/databind/type/TypeBase;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType = arg2;
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType = arg3;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i5 = 0, i8 = 0;
        o9 = self;
        i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg5).$hashCode();
        i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg6).$hashCode();
        i5 = i0 ^ i1;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o6 = arg7;
        o7 = arg8;
        i8 = arg9;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) o0).$init(o1, o2, o3, o4, i5, o6, o7, i8);
        o0 = arg5;
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o9)._keyType = o0;
        o0 = arg6;
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o9)._valueType = o0;
        return;
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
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
                    o0 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
                    ((api.com.fasterxml.jackson.databind.type.MapLikeType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** upgradeFrom(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object upgradeFrom(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.type.TypeBase ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.TypeBase.class);
                    ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(arg1, arg2, arg3);
                    return o0;
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Cannot upgrade from an instance of ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** buildCanonicalName()Ljava/lang/String; */
    public static Object buildCanonicalName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = 60;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    o1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o1).toCanonical();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 44;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    o1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o1).toCanonical();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 62;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                case 2:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Object) self).$getClass();
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1)._class;
                    if (o2 != o3) { block = 10; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    o3 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg1)._keyType;
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).$equals(o3);
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg1)._valueType;
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) o2).$equals(arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    return i0;
            }
        }
    }

    /** getContentType()Lcom/fasterxml/jackson/core/type/ResolvedType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).getContentType();
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        return o0;
    }

    /** getContentTypeHandler()Ljava/lang/Object; */
    public static Object getContentTypeHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
        return o0;
    }

    /** getContentValueHandler()Ljava/lang/Object; */
    public static Object getContentValueHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
        return o0;
    }

    /** getErasedSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getErasedSignature(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        i1 = 1;
        arg1 = api.com.fasterxml.jackson.databind.type.TypeBase._classSignature(o0, arg1, i1);
        return arg1;
    }

    /** getGenericSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getGenericSignature(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        i1 = 0;
        o1 = null;
        api.com.fasterxml.jackson.databind.type.TypeBase._classSignature(o0, arg1, i1);
        i0 = 60;
        ((api.java.lang.StringBuilder) arg1).append$2(i0);
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        ((api.com.fasterxml.jackson.databind.JavaType) o0).getGenericSignature(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        ((api.com.fasterxml.jackson.databind.JavaType) o0).getGenericSignature(arg1);
        o0 = ">;";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return arg1;
    }

    /** getKeyType()Lcom/fasterxml/jackson/core/type/ResolvedType; */
    public static Object getKeyType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).getKeyType();
        return o0;
    }

    /** getKeyType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getKeyType$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        return o0;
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
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasHandlers();
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasHandlers();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isContainerType()Z */
    public static int isContainerType(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isMapLikeType()Z */
    public static int isMapLikeType(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isTrueMapType()Z */
    public static int isTrueMapType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.util.Map.class;
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
        return i0;
    }

    /** refine(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refine(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o0 = ((api.java.lang.Class) o0).getName();
        o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
        o2 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
        o1 = "[map-like type; class %s, %s -> %s]";
        o0 = api.java.lang.String.format(o1, o0);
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
                    o0 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
                    ((api.com.fasterxml.jackson.databind.type.MapLikeType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).withContentTypeHandler(arg1);
        return arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withContentTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withContentValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withHandlersFrom(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withHandlersFrom(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self).$parent$withHandlersFrom(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getKeyType();
                    i2 = (o0 instanceof api.com.fasterxml.jackson.databind.type.MapLikeType ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o2).withHandlersFrom(o1);
                    o2 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    if (o1 == o2) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).withKeyType(o1);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withHandlersFrom(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    if (arg1 == o1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withContentType(arg1);
                case 7:
                    return o0;
            }
        }
    }

    /** withKeyType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withKeyType(Object self, Object arg1) throws Throwable {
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
                    o0 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
                    ((api.com.fasterxml.jackson.databind.type.MapLikeType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withKeyTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withKeyTypeHandler(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withKeyValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withKeyValueHandler(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).withStaticTyping();
        return o0;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withStaticTyping$2(Object self) throws Throwable {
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
                    o0 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o6 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._keyType;
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self)._valueType;
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withStaticTyping();
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = 1;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.MapLikeType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) self).withValueHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/MapLikeType; */
    public static Object withValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.MapLikeType.$allocate();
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
        ((api.com.fasterxml.jackson.databind.type.MapLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }
}
