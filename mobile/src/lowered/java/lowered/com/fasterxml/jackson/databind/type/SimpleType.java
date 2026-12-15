package lowered.com.fasterxml.jackson.databind.type;

/** SimpleType.java (com.fasterxml.jackson.databind.type.SimpleType) */
public final class SimpleType {
    public static final long serialVersionUID = 1L;

    /** <init>(Lcom/fasterxml/jackson/databind/type/TypeBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.type.SimpleType) self).$init(arg1, o0, o1, o1);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, o5, o6, i7);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;ILjava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i8 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o6 = arg5;
        o7 = arg6;
        i8 = arg7;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) o0).$init(o1, o2, o3, o4, i5, o6, o7, i8);
        return;
    }

    /** _buildSuperClass(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _buildSuperClass(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.lang.Object.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    return arg1;
                case 4:
                    o0 = ((api.java.lang.Class) arg1).getSuperclass();
                    o4 = api.com.fasterxml.jackson.databind.type.SimpleType._buildSuperClass(o0, arg2);
                    o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o1).$init(o2, o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }

    /** construct(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object construct(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Map.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    o1 = ")";
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = api.java.util.Collection.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o4 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
                    o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o1 = ((api.java.lang.Class) arg1).getSuperclass();
                    o5 = api.com.fasterxml.jackson.databind.type.SimpleType._buildSuperClass(o1, o4);
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    o3 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o2).$init(o3, o4, o5, o6, o7, o8, i9);
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot construct SimpleType for an array (class: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot construct SimpleType for a Collection (class: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot construct SimpleType for a Map (class: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** constructUnsafe(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object constructUnsafe(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = o8;
        o1 = arg1;
        ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, o5, o6, i7);
        return o8;
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    if (o3 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i3 = ((api.java.lang.Class) o3).isAssignableFrom(arg1);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o8 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o0 = o8;
                    o1 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    return o8;
                case 4:
                    o3 = ((api.java.lang.Class) arg1).getSuperclass();
                    o4 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    if (o3 != o4) { block = 6; continue; }
                case 5:
                    o8 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o0 = o8;
                    o1 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    return o8;
                case 6:
                    if (o3 == null) { block = 9; continue; }
                case 7:
                    i4 = ((api.java.lang.Class) o4).isAssignableFrom(o3);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.type.SimpleType) self)._narrow(o3);
                    o8 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    i4 = 0;
                    o4 = null;
                    o0 = o8;
                    o1 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    return o8;
                case 9:
                    o3 = ((api.java.lang.Class) arg1).getInterfaces();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = i2;
                case 10:
                    if (i5 >= i4) { block = 16; continue; }
                case 11:
                    o6 = ((Object[]) o3)[i5];
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    if (o6 != o7) { block = 13; continue; }
                case 12:
                    o8 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = new api.com.fasterxml.jackson.databind.JavaType[i0];
                    ((Object[]) o4)[i2] = self;
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    i9 = 0;
                    o9 = null;
                    o0 = o8;
                    o1 = arg1;
                    o2 = o3;
                    o3 = o9;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    return o8;
                case 13:
                    i7 = ((api.java.lang.Class) o7).isAssignableFrom(o6);
                    if (i7 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.type.SimpleType) self)._narrow(o6);
                    o8 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = new api.com.fasterxml.jackson.databind.JavaType[] {(api.com.fasterxml.jackson.databind.JavaType) o0};
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    i3 = 0;
                    o3 = null;
                    o0 = o8;
                    o1 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    return o8;
                case 15:
                    i5 = i5 + i0;
                    block = 10; continue;
                case 16:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Internal error: Cannot resolve sub-type for Class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " to ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** buildCanonicalName()Ljava/lang/String; */
    public static Object buildCanonicalName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    i1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o1).size();
                    if (i1 <= 0) { block = 7; continue; }
                case 1:
                    i2 = 60;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).containedType(i2);
                    if (i2 <= 0) { block = 5; continue; }
                case 4:
                    i4 = 44;
                    ((api.java.lang.StringBuilder) o0).append$3(i4);
                case 5:
                    o3 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o3).toCanonical();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    i1 = 62;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                case 7:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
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
                    o2 = ((api.java.lang.Object) self).$getClass();
                    if (o1 == o2) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.SimpleType.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1)._class;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    if (o1 == o2) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBase) arg1)._bindings;
                    iA1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).$equals(arg1);
                    return iA1;
            }
        }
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
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    i1 = 0;
                    o1 = null;
                    api.com.fasterxml.jackson.databind.type.TypeBase._classSignature(o0, arg1, i1);
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).size();
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    i2 = 60;
                    ((api.java.lang.StringBuilder) arg1).append$3(i2);
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).containedType(i1);
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getGenericSignature(arg1);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    i0 = 62;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                case 5:
                    i0 = 59;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    return arg1;
            }
        }
    }

    /** hasContentType()Z */
    public static int hasContentType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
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

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 40;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        o1 = "[simple type, class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.type.SimpleType) self).buildCanonicalName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withContentType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalArgumentException.$allocate();
        o0 = "Simple types have no content types; cannot call withContentType()";
        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalArgumentException.$allocate();
        o0 = "Simple types have no content types; cannot call withContenTypeHandler()";
        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.SimpleType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withContentValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalArgumentException.$allocate();
        o0 = "Simple types have no content types; cannot call withContenValueHandler()";
        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.SimpleType) self).withStaticTyping();
        return o0;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withStaticTyping$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i8 = 1;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o1).$init(o2, o3, o4, o5, o6, o7, i8);
                case 3:
                    return o0;
            }
        }
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.SimpleType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o7 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o1).$init(o2, o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.SimpleType) self).withValueHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.SimpleType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o6 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o1).$init(o2, o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }
}
