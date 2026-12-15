package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotatedMethod.java (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) */
public final class AnnotatedMethod {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/reflect/Method; */
    public transient Object _method;
    /** [Ljava/lang/Class; */
    public Object[] _paramClasses;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod$Serialization; */
    public Object _serialization;

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod$Serialization;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) self).$init(o0, o0, o0);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method = o0;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._serialization = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Ljava/lang/reflect/Method;Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;[Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) self).$init(arg1, arg3, arg4);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method = arg2;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Cannot construct AnnotatedMethod with null Method";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        i1 = 0;
        o1 = null;
        o0 = ((api.java.lang.reflect.Method) o0).invoke(o1, o1);
        return o0;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        i1 = 0;
        o1 = null;
        arg1 = ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
        return arg1;
    }

    /** call1(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        i1 = 0;
        o1 = null;
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
        return arg1;
    }

    /** callOn(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object callOn(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        i1 = 0;
        o1 = null;
        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
        return arg1;
    }

    /** callOnWith(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object callOnWith(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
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
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class;
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.hasClass(arg1, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1)._method;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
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
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getAnnotated();
        return o0;
    }

    /** getAnnotated()Ljava/lang/reflect/Method; */
    public static Object getAnnotated$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        return o0;
    }

    /** getDeclaringClass()Ljava/lang/Class; */
    public static Object getDeclaringClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o0 = ((api.java.lang.reflect.Method) o0).getDeclaringClass();
        return o0;
    }

    /** getFullName()Ljava/lang/String; */
    public static Object getFullName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self).$parent$getFullName();
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getParameterCount();
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i2 = 1;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self).$parent$getFullName();
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getParameterCount();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "%s(%d params)";
                    o0 = api.java.lang.String.format(o1, o0);
                    return o0;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "(";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getRawParameterType(i0);
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "()";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }

    /** getGenericParameterType(I)Ljava/lang/reflect/Type; */
    public static Object getGenericParameterType(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getGenericParameterTypes();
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

    /** getGenericParameterTypes()[Ljava/lang/reflect/Type; */
    public static Object getGenericParameterTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o0 = ((api.java.lang.reflect.Method) o0).getGenericParameterTypes();
        return o0;
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getMember();
        return o0;
    }

    /** getMember()Ljava/lang/reflect/Method; */
    public static Object getMember$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        return o0;
    }

    /** getModifiers()I */
    public static int getModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        i0 = ((api.java.lang.reflect.Method) o0).getModifiers();
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o0 = ((api.java.lang.reflect.Method) o0).getName();
        return o0;
    }

    /** getParameterCount()I */
    public static int getParameterCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getRawParameterTypes();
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
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
                    o0 = ((api.java.lang.reflect.Method) o0).getGenericParameterTypes();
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
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getRawParameterTypes();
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

    /** getRawParameterTypes()[Ljava/lang/Class; */
    public static Object getRawParameterTypes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._paramClasses;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
                    o0 = ((api.java.lang.reflect.Method) o0).getParameterTypes();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._paramClasses = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._paramClasses;
                    return o0;
            }
        }
    }

    /** getRawReturnType()Ljava/lang/Class; */
    public static Object getRawReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
        return o0;
    }

    /** getRawType()Ljava/lang/Class; */
    public static Object getRawType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
        return o0;
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._typeContext;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o1 = ((api.java.lang.reflect.Method) o1).getGenericReturnType();
        o0 = ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext) o0).resolveType(o1);
        return o0;
    }

    /** getValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to getValue() with method ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getFullName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ": ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hasReturnType()Z */
    public static int hasReturnType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getRawReturnType();
                    o1 = api.java.lang.Void.TYPE;
                    if (o0 == o1) { block = 2; continue; }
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

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o0 = ((api.java.lang.reflect.Method) o0).getName();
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
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._serialization;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod$Serialization) o0).clazz;
                case 1:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod$Serialization) o0).name;
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod$Serialization) o0).args;
                        o0 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o0);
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
                        o2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.$allocate();
                        i3 = 0;
                        o3 = null;
                        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o2).$init(o3, o0, o3, o3);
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
                    o3 = "Could not find method \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._serialization;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod$Serialization) o3).name;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "\' from Class \'";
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
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                case 4:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to setValue() with method ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getFullName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[method ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).getFullName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/Annotated; */
    public static Object withAnnotations(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self).withAnnotations(arg1);
        return arg1;
    }

    /** withAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object withAnnotations$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._typeContext;
        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) self)._paramAnnotations;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).$init(o1, o2, arg1, o3);
        return o0;
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.$allocate();
        o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod$Serialization.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) self)._method;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod$Serialization) o1).$init(o2);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).$init(o1);
        return o0;
    }
}
