package lowered.com.fasterxml.jackson.databind.type;

/** ReferenceType.java (com.fasterxml.jackson.databind.type.ReferenceType) */
public final class ReferenceType {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _anchorType;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _referencedType;

    /** <init>(Lcom/fasterxml/jackson/databind/type/TypeBase;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.type.SimpleType) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType = arg2;
        ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType = self;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null;
        int i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    i5 = ((api.com.fasterxml.jackson.databind.JavaType) arg5).$hashCode();
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o6 = arg7;
                    o7 = arg8;
                    i8 = arg9;
                    ((api.com.fasterxml.jackson.databind.type.SimpleType) o0).$init(o1, o2, o3, o4, i5, o6, o7, i8);
                    o0 = arg5;
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o9)._referencedType = o0;
                    if (arg6 != null) { block = 2; continue; }
                case 1:
                    o0 = o9;
                    block = 3; continue;
                case 2:
                    o0 = arg6;
                case 3:
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o9)._anchorType = o0;
                    return;
            }
        }
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/ReferenceType; */
    public static Object construct(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
        o2 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i7 = 0;
        o7 = null;
        o0 = o10;
        o1 = arg1;
        o6 = arg2;
        ((api.com.fasterxml.jackson.databind.type.ReferenceType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/ReferenceType; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = o10;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.type.ReferenceType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** upgradeFrom(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/type/ReferenceType; */
    public static Object upgradeFrom(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.type.TypeBase ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.TypeBase.class);
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o0).$init(arg1, arg2);
                    return o0;
                case 3:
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
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Missing referencedType";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _narrow(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _narrow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0;
        o10 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
        o5 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
        o6 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = o10;
        o1 = arg1;
        ((api.com.fasterxml.jackson.databind.type.ReferenceType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return o10;
    }

    /** buildCanonicalName()Ljava/lang/String; */
    public static Object buildCanonicalName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 60;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
        o1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o1).toCanonical();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 62;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.ReferenceType.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1)._class;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    if (o1 == o2) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) arg1)._referencedType;
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getAnchorType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getAnchorType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/core/type/ResolvedType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).getContentType();
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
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
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getGenericSignature(arg1);
        o0 = ">;";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return arg1;
    }

    /** getReferencedType()Lcom/fasterxml/jackson/core/type/ResolvedType; */
    public static Object getReferencedType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).getReferencedType();
        return o0;
    }

    /** getReferencedType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getReferencedType$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
        return o0;
    }

    /** hasContentType()Z */
    public static int hasContentType(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isAnchorType()Z */
    public static int isAnchorType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isReferenceType()Z */
    public static int isReferenceType(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** refine(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refine(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i9 = 0;
        arg2 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        o5 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
        o6 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
        o7 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
        o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
        i9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
        o0 = arg2;
        o1 = arg1;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.databind.type.ReferenceType) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9);
        return arg2;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 40;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        o1 = "[reference type, class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).buildCanonicalName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 60;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 62;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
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
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o7 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o6 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withContentTypeHandler(arg1);
        return arg1;
    }

    /** withContentTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ReferenceType; */
    public static Object withContentTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withTypeHandler(arg1);
                    o7 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withContentValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ReferenceType; */
    public static Object withContentValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o0).withValueHandler(arg1);
                    arg1 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o7 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return arg1;
            }
        }
    }

    /** withContentValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withContentValueHandler$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withContentValueHandler(arg1);
        return arg1;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withStaticTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withStaticTyping();
        return o0;
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/ReferenceType; */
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
                    o0 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withStaticTyping();
                    o7 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = 1;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withStaticTyping()Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withStaticTyping$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withStaticTyping();
        return o0;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withTypeHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ReferenceType; */
    public static Object withTypeHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o6 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    o7 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
                    o8 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    i10 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o9 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withTypeHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withTypeHandler$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withTypeHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object withValueHandler(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withValueHandler(arg1);
        return arg1;
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/ReferenceType; */
    public static Object withValueHandler$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._valueHandler;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.type.ReferenceType.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    o3 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    o5 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o6 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._referencedType;
                    o7 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self)._anchorType;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) self)._typeHandler;
                    i10 = ((api.com.fasterxml.jackson.databind.JavaType) self)._asStatic;
                    o1 = o0;
                    o8 = arg1;
                    ((api.com.fasterxml.jackson.databind.type.ReferenceType) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** withValueHandler(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/type/SimpleType; */
    public static Object withValueHandler$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) self).withValueHandler(arg1);
        return arg1;
    }
}
