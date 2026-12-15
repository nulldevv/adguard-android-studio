package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotatedConstructor.java (com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) */
public final class AnnotatedConstructor {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/reflect/Constructor; */
    public Object _constructor;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor$Serialization; */
    public Object _serialization;

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor$Serialization;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) self).$init(o0, o0, o0);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor = o0;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._serialization = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Ljava/lang/reflect/Constructor;Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;[Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) self).$init(arg1, arg3, arg4);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor = arg2;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Null constructor not allowed";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        i1 = 0;
        o1 = null;
        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o1);
        return o0;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        arg1 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg1);
        return arg1;
    }

    /** call1(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg1);
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class;
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.hasClass(arg1, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) arg1)._constructor;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
                    if (arg1 != o1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** getAnnotated()Ljava/lang/reflect/AnnotatedElement; */
    public static Object getAnnotated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self).getAnnotated();
        return o0;
    }

    /** getAnnotated()Ljava/lang/reflect/Constructor; */
    public static Object getAnnotated$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        return o0;
    }

    /** getDeclaringClass()Ljava/lang/Class; */
    public static Object getDeclaringClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        o0 = ((api.java.lang.reflect.Constructor) o0).getDeclaringClass();
        return o0;
    }

    /** getGenericParameterType(I)Ljava/lang/reflect/Type; */
    public static Object getGenericParameterType(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
                    o0 = ((api.java.lang.reflect.Constructor) o0).getGenericParameterTypes();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
            }
        }
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        return o0;
    }

    /** getModifiers()I */
    public static int getModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        i0 = ((api.java.lang.reflect.Constructor) o0).getModifiers();
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        o0 = ((api.java.lang.reflect.Constructor) o0).getName();
        return o0;
    }

    /** getParameterCount()I */
    public static int getParameterCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        o0 = ((api.java.lang.reflect.Constructor) o0).getParameterTypes();
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** getParameterType(I)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getParameterType(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
                    o0 = ((api.java.lang.reflect.Constructor) o0).getGenericParameterTypes();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._typeContext;
                    oA1 = ((Object[]) o0)[arg1];
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext) o1).resolveType(oA1);
                    return oA1;
            }
        }
    }

    /** getRawParameterType(I)Ljava/lang/Class; */
    public static Object getRawParameterType(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
                    o0 = ((api.java.lang.reflect.Constructor) o0).getParameterTypes();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    oA1 = ((Object[]) o0)[arg1];
                case 3:
                    return oA1;
            }
        }
    }

    /** getRawType()Ljava/lang/Class; */
    public static Object getRawType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        o0 = ((api.java.lang.reflect.Constructor) o0).getDeclaringClass();
        return o0;
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._typeContext;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self).getRawType();
        o0 = ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext) o0).resolveType(o1);
        return o0;
    }

    /** getValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Cannot call getValue() on constructor of ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self).getDeclaringClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        o0 = ((api.java.lang.reflect.Constructor) o0).getName();
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._serialization;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor$Serialization) o0).clazz;
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor$Serialization) o0).args;
                        o0 = ((api.java.lang.Class) o1).getDeclaredConstructor(o0);
                        i2 = ((api.java.lang.reflect.AccessibleObject) o0).isAccessible();
                        if (i2 != 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = 0;
                        o2 = null;
                        api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o0, i2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
                        i3 = 0;
                        o3 = null;
                        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o2).$init(o3, o0, o3, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return o2;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not find constructor with ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._serialization;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor$Serialization) o3).args;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o3 = " args from Class \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setValue(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg2).$init();
        o0 = "Cannot call setValue() on constructor of ";
        ((api.java.lang.StringBuilder) arg2).append(o0);
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self).getDeclaringClass();
        o0 = ((api.java.lang.Class) o0).getName();
        ((api.java.lang.StringBuilder) arg2).append(o0);
        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
                    o0 = ((api.java.lang.reflect.Constructor) o0).getParameterTypes();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
                    o1 = ((api.java.lang.reflect.Constructor) o1).getDeclaringClass();
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o1);
                    o2 = api.java.lang.Integer.valueOf(i0);
                    i3 = 1;
                    if (i0 != i3) { block = 2; continue; }
                case 1:
                    o0 = "";
                    block = 3; continue;
                case 2:
                    o0 = "s";
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._annotations;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o0, (api.java.lang.Object) o3};
                    o1 = "[constructor for %s (%d arg%s), annotations: %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    return o0;
            }
        }
    }

    /** withAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/Annotated; */
    public static Object withAnnotations(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self).withAnnotations(arg1);
        return arg1;
    }

    /** withAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public static Object withAnnotations$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._typeContext;
        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) self)._paramAnnotations;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).$init(o1, o2, arg1, o3);
        return o0;
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
        o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor$Serialization.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) self)._constructor;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor$Serialization) o1).$init(o2);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).$init(o1);
        return o0;
    }
}
