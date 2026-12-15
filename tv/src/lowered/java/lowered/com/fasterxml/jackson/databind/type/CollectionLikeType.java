package lowered.com.fasterxml.jackson.databind.type;

/** CollectionLikeType.java (com.fasterxml.jackson.databind.type.CollectionLikeType) */
public final class CollectionLikeType {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _elementType;

    /** <init>(Lcom/fasterxml/jackson/databind/type/TypeBase;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType = arg2;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0, i8 = 0;
        i5 = ((api.com.fasterxml.jackson.databind.JavaType) arg5).$hashCode();
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o6 = arg6;
        o7 = arg7;
        i8 = arg8;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) o0).$init(o1, o2, o3, o4, i5, o6, o7, i8);
        o1 = arg5;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0)._elementType = o1;
        return;
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object construct(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getTypeParameters();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.create$2(arg1, arg2);
                case 4:
                    o3 = o0;
                    block = 6; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
                    block = 4; continue;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
                    o4 = api.com.fasterxml.jackson.databind.type.TypeBase._bogusSuperClass(arg1);
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = o0;
                    o2 = arg1;
                    o6 = arg2;
                    ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9);
                    return o0;
            }
        }
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        o9 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o0 = o9;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8);
        return o9;
    }

    /** upgradeFrom(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object upgradeFrom(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.type.TypeBase ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.TypeBase.class);
                    ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(arg1, arg2);
                    return o0;
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot upgrade from an instance of ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o9 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o9;
        o1 = arg1;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8);
        return o9;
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
                    o1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = 60;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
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
        int i0 = 0, i1 = 0, iA1 = 0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.CollectionLikeType.class);
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1)._class;
                    if (o2 != o3) { block = 9; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) arg1)._elementType;
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) o2).$equals(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
            }
        }
    }

    /** getContentType()Lcom/fasterxml/jackson/core/type/ResolvedType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self).getContentType();
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        return o0;
    }

    /** getContentTypeHandler()Ljava/lang/Object; */
    public static Object getContentTypeHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
        return o0;
    }

    /** getContentValueHandler()Ljava/lang/Object; */
    public static Object getContentValueHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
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
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        ((api.com.fasterxml.jackson.databind.JavaType) o0).getGenericSignature(arg1);
        o0 = ">;";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return arg1;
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
                    o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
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

    /** isCollectionLikeType()Z */
    public static int isCollectionLikeType(Object self) throws Throwable {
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

    /** isTrueCollectionType()Z */
    public static int isTrueCollectionType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.util.Collection.class;
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
        return i0;
    }

    /** refine(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refine(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o9 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
        o5 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o9;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8);
        return o9;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[collection-like type; class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", contains ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withContentType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o6 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9);
                    return o0;
            }
        }
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self).withContentTypeHandler(arg1);
        return arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object withContentTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o9 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        o5 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withTypeHandler(arg1);
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o9;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8);
        return o9;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object withContentValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o9 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        o5 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withValueHandler(arg1);
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o9;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8);
        return o9;
    }

    /** withHandlersFrom(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withHandlersFrom(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self).$parent$withHandlersFrom(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withHandlersFrom(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
                    if (arg1 == o1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withContentType(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self).withStaticTyping();
        return o0;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object withStaticTyping$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withStaticTyping();
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i9 = 1;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9);
                    return o0;
            }
        }
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object withTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o9 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o9;
        o7 = arg1;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8);
        return o9;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self).withValueHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/CollectionLikeType; */
    public static Object withValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o9 = api.com.fasterxml.jackson.databind.type.CollectionLikeType.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) self)._elementType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o9;
        o6 = arg1;
        ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8);
        return o9;
    }
}
