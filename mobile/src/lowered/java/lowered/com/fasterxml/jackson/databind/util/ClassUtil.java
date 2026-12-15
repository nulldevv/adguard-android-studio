package lowered.com.fasterxml.jackson.databind.util;

/** ClassUtil.java (com.fasterxml.jackson.databind.util.ClassUtil) */
public final class ClassUtil {
    /** Ljava/lang/Class; */
    public static Object CLS_OBJECT;
    /** Ljava/util/Iterator; */
    public static Object EMPTY_ITERATOR;
    /** [Ljava/lang/annotation/Annotation; */
    public static Object[] NO_ANNOTATIONS;
    /** [Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor; */
    public static Object[] NO_CTORS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.lang.Object.class;
        api.com.fasterxml.jackson.databind.util.ClassUtil.CLS_OBJECT = o0;
        i0 = 0;
        o0 = null;
        o1 = new api.java.lang.annotation.Annotation[i0];
        api.com.fasterxml.jackson.databind.util.ClassUtil.NO_ANNOTATIONS = o1;
        o0 = new api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor[i0];
        api.com.fasterxml.jackson.databind.util.ClassUtil.NO_CTORS = o0;
        o0 = api.java.util.Collections.emptyIterator();
        api.com.fasterxml.jackson.databind.util.ClassUtil.EMPTY_ITERATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _addRawSuperTypes(Ljava/lang/Class;Ljava/lang/Class;Ljava/util/Collection;Z)V */
    public static void _addRawSuperTypes(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == arg2) { block = 12; continue; }
                case 1:
                    if (arg1 == null) { block = 12; continue; }
                case 2:
                    o0 = api.java.lang.Object.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    if (arg4 == 0) { block = 8; continue; }
                case 5:
                    arg4 = ((api.java.util.Collection) arg3).contains(arg1);
                    if (arg4 == 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.java.util.Collection) arg3).add(arg1);
                case 8:
                    oA3 = api.com.fasterxml.jackson.databind.util.ClassUtil._interfaces(arg1);
                    i0 = java.lang.reflect.Array.getLength(oA3);
                    i1 = 0;
                    o1 = null;
                case 9:
                    i2 = 1;
                    if (i1 >= i0) { block = 11; continue; }
                case 10:
                    o3 = ((Object[]) oA3)[i1];
                    api.com.fasterxml.jackson.databind.util.ClassUtil._addRawSuperTypes(o3, arg2, arg3, i2);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 11:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    api.com.fasterxml.jackson.databind.util.ClassUtil._addRawSuperTypes(arg1, arg2, arg3, i2);
                case 12:
                    return;
            }
        }
    }

    /** _addSuperTypes(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;Ljava/util/Collection;Z)V */
    public static void _addSuperTypes(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    if (o0 == arg2) { block = 13; continue; }
                case 3:
                    o1 = api.java.lang.Object.class;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    if (arg4 == 0) { block = 9; continue; }
                case 6:
                    arg4 = ((api.java.util.Collection) arg3).contains(arg1);
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.java.util.Collection) arg3).add(arg1);
                case 9:
                    oA3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getInterfaces();
                    oA3 = ((api.java.util.List) oA3).iterator();
                case 10:
                    i0 = ((api.java.util.Iterator) oA3).hasNext();
                    i1 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.java.util.Iterator) oA3).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JavaType.class);
                    api.com.fasterxml.jackson.databind.util.ClassUtil._addSuperTypes(o0, arg2, arg3, i1);
                    block = 10; continue;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getSuperClass();
                    api.com.fasterxml.jackson.databind.util.ClassUtil._addSuperTypes(arg1, arg2, arg3, i1);
                case 13:
                    return;
            }
        }
    }

    /** _interfaces(Ljava/lang/Class;)[Ljava/lang/Class; */
    public static Object _interfaces(Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Class) arg1).getInterfaces();
        return arg1;
    }

    /** apostrophed(Ljava/lang/String;)Ljava/lang/String; */
    public static Object apostrophed(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 + 2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 39;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** backticked(Ljava/lang/String;)Ljava/lang/String; */
    public static Object backticked(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 + 2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 96;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** canBeABeanType(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object canBeABeanType(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isAnnotation();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "annotation";
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "array";
                    return arg1;
                case 4:
                    o0 = api.java.lang.Enum.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "enum";
                    return arg1;
                case 6:
                    iA0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = "primitive";
                    return arg1;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** checkAndFixAccess(Ljava/lang/reflect/Member;)V */
    public static void checkAndFixAccess(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(arg1, i0);
        return;
    }

    /** checkAndFixAccess(Ljava/lang/reflect/Member;Z)V */
    public static void checkAndFixAccess$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.AccessibleObject.class);
                    if (arg2 != 0) { block = 5; continue; }
                case 1:
                    try {
                        arg2 = ((api.java.lang.reflect.Member) arg1).getModifiers();
                        arg2 = api.java.lang.reflect.Modifier.isPublic(arg2);
                        if (arg2 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        oA1 = ((api.java.lang.reflect.Member) arg1).getDeclaringClass();
                        arg2 = ((api.java.lang.Class) oA1).getModifiers();
                        arg2 = api.java.lang.reflect.Modifier.isPublic(arg2);
                        if (arg2 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        oA1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(arg2);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = ((api.java.lang.reflect.AccessibleObject) o0).isAccessible();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o0 = ((api.java.lang.reflect.Member) arg1).getDeclaringClass();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot access ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = " (from class ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "; failed to set access: ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Throwable) oA1).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** classNameOf(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object classNameOf(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    return arg1;
            }
        }
    }

    /** classOf(Ljava/lang/Object;)Ljava/lang/Class; */
    public static Object classOf(Object arg1) throws Throwable {
        int iA0 = 0;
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
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    return arg1;
            }
        }
    }

    /** closeOnFailAndThrowAsIOE(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/io/Closeable;Ljava/lang/Exception;)V */
    public static void closeOnFailAndThrowAsIOE(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.AUTO_CLOSE_JSON_CONTENT;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).disable(o0);
                case 2:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg3).addSuppressed(arg1);
                case 5:
                    if (arg2 == null) { block = 9; continue; }
                case 6:
                    try {
                        ((api.java.io.Closeable) arg2).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg3).addSuppressed(arg1);
                case 9:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfIOE(arg3);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg3);
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg1).$init$2(arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** closeOnFailAndThrowAsIOE(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Exception;)V */
    public static void closeOnFailAndThrowAsIOE$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.AUTO_CLOSE_JSON_CONTENT;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).disable(o0);
                case 1:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                case 4:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfIOE(arg2);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg2);
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg1).$init$2(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createInstance(Ljava/lang/Class;Z)Ljava/lang/Object; */
    public static Object createInstance(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findConstructor(arg1, arg2);
                    if (oA1 == null) { block = 5; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    try {
                        arg1 = ((api.java.lang.reflect.Constructor) oA1).newInstance(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    oA1 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to instantiate class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ", problem: ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Throwable) oA1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.com.fasterxml.jackson.databind.util.ClassUtil.unwrapAndThrowAsIAE(oA1, arg1);
                    return o0;
                case 5:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " has no default (no arg) constructor";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** defaultValue(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object defaultValue(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Integer.TYPE;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Integer.valueOf(i1);
                    return arg1;
                case 2:
                    o0 = api.java.lang.Long.TYPE;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    l0 = 0L;
                    arg1 = api.java.lang.Long.valueOf(l0);
                    return arg1;
                case 4:
                    o0 = api.java.lang.Boolean.TYPE;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 6:
                    o0 = api.java.lang.Double.TYPE;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    l0 = 0L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return arg1;
                case 8:
                    o0 = api.java.lang.Float.TYPE;
                    if (arg1 != o0) { block = 10; continue; }
                case 9:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA0));
                    return arg1;
                case 10:
                    o0 = api.java.lang.Byte.TYPE;
                    if (arg1 != o0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.Byte.valueOf(i1);
                    return arg1;
                case 12:
                    o0 = api.java.lang.Short.TYPE;
                    if (arg1 != o0) { block = 14; continue; }
                case 13:
                    arg1 = api.java.lang.Short.valueOf(i1);
                    return arg1;
                case 14:
                    o0 = api.java.lang.Character.TYPE;
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.Character.valueOf(i1);
                    return arg1;
                case 16:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is not a primitive type";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** emptyIterator()Ljava/util/Iterator; */
    public static Object emptyIterator() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.EMPTY_ITERATOR;
        return o0;
    }

    /** exceptionMessage(Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object exceptionMessage(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonProcessingException ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonProcessingException.class);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonProcessingException) arg1).getOriginalMessage();
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    return arg1;
            }
        }
    }

    /** findClassAnnotations(Ljava/lang/Class;)[Ljava/lang/annotation/Annotation; */
    public static Object findClassAnnotations(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isObjectOrPrimitive(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.NO_ANNOTATIONS;
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredAnnotations();
                    return arg1;
            }
        }
    }

    /** findConstructor(Ljava/lang/Class;Z)Ljava/lang/reflect/Constructor; */
    public static Object findConstructor(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(o0);
                        if (arg2 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o1, arg2);
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg2 = ((api.java.lang.reflect.Constructor) o1).getModifiers();
                        arg2 = api.java.lang.reflect.Modifier.isPublic(arg2);
                        if (arg2 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        return o1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        oA1 = api.java.lang.IllegalArgumentException.$allocate();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Default constructor for ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ((api.java.lang.Class) arg1).getName();
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.java.lang.IllegalArgumentException) oA1).$init(o1);
                        throw (Throwable) oA1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to find default constructor of class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ", problem: ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Throwable) oA1).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.com.fasterxml.jackson.databind.util.ClassUtil.unwrapAndThrowAsIAE(oA1, arg1);
                case 8:
                    return o0;
            }
        }
    }

    /** findEnumType(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object findEnumType(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getSuperclass();
                    o1 = api.java.lang.Enum.class;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                case 2:
                    return arg1;
            }
        }
    }

    /** findEnumType(Ljava/lang/Enum;)Ljava/lang/Class; */
    public static Object findEnumType$2(Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Enum) arg1).getDeclaringClass();
        return arg1;
    }

    /** findEnumType(Ljava/util/EnumMap;)Ljava/lang/Class; */
    public static Object findEnumType$3(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractMap) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.util.EnumMap) arg1).keySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum.class);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findEnumType$3(arg1);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator.instance;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) o0).enumTypeFor(arg1);
                    return arg1;
            }
        }
    }

    /** findEnumType(Ljava/util/EnumSet;)Ljava/lang/Class; */
    public static Object findEnumType$4(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractCollection) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum.class);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findEnumType$3(arg1);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator.instance;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$EnumTypeLocator) o0).enumTypeFor$2(arg1);
                    return arg1;
            }
        }
    }

    /** findFirstAnnotatedEnumValue(Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Enum; */
    public static Object findFirstAnnotatedEnumValue(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 10; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i5 = ((api.java.lang.reflect.Field) o4).isEnumConstant();
                    if (i5 == 0) { block = 9; continue; }
                case 3:
                    o5 = ((api.java.lang.reflect.Field) o4).getAnnotation(arg2);
                    if (o5 == null) { block = 9; continue; }
                case 4:
                    o4 = ((api.java.lang.reflect.Field) o4).getName();
                    o5 = ((api.java.lang.Class) arg1).getEnumConstants();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Enum[].class);
                    i6 = java.lang.reflect.Array.getLength(o5);
                    i7 = i2;
                case 5:
                    if (i7 >= i6) { block = 9; continue; }
                case 6:
                    o8 = ((Object[]) o5)[i7];
                    o9 = ((api.java.lang.Enum) o8).name();
                    i9 = ((api.java.lang.String) o4).$equals(o9);
                    if (i9 == 0) { block = 8; continue; }
                case 7:
                    return o8;
                case 8:
                    i7 = i7 + 1;
                    block = 5; continue;
                case 9:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findRawSuperTypes(Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/util/List; */
    public static Object findRawSuperTypes(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    if (arg1 == arg2) { block = 5; continue; }
                case 2:
                    o0 = api.java.lang.Object.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 8;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil._addRawSuperTypes(arg1, arg2, o0, arg3);
                    return o0;
                case 5:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
            }
        }
    }

    /** findSuperClasses(Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/util/List; */
    public static Object findSuperClasses(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 8;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    if (arg1 == arg2) { block = 8; continue; }
                case 2:
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(arg1);
                case 4:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    if (arg1 != arg2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.java.util.List) o0).add(arg1);
                    block = 4; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** findSuperTypes(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;Z)Ljava/util/List; */
    public static Object findSuperTypes(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).hasRawClass(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = api.java.lang.Object.class;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).hasRawClass(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 8;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil._addSuperTypes(arg1, arg2, o0, arg3);
                    return o0;
                case 5:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
            }
        }
    }

    /** findSuperTypes(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List; */
    public static Object findSuperTypes$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 8;
        ((api.java.util.ArrayList) o0).$init(i1);
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findSuperTypes(arg1, arg2, o0);
        return arg1;
    }

    /** findSuperTypes(Ljava/lang/Class;Ljava/lang/Class;Ljava/util/List;)Ljava/util/List; */
    public static Object findSuperTypes$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.fasterxml.jackson.databind.util.ClassUtil._addRawSuperTypes(arg1, arg2, arg3, i0);
        return arg3;
    }

    /** getClassDescription(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getClassDescription(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "unknown";
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    return arg1;
            }
        }
    }

    /** getClassMethods(Ljava/lang/Class;)[Ljava/lang/reflect/Method; */
    public static Object getClassMethods(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethods();
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.Thread.currentThread();
                    o1 = ((api.java.lang.Thread) o1).getContextClassLoader();
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getName();
                        arg1 = ((api.java.lang.ClassLoader) o1).loadClass(arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredMethods();
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) o0).addSuppressed(arg1);
                    throw (Throwable) o0;
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** getConstructors(Ljava/lang/Class;)[Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor; */
    public static Object getConstructors(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isInterface();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isObjectOrPrimitive(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructors();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = new api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor[i0];
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i0) { block = 6; continue; }
                case 5:
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor.$allocate();
                    o4 = ((Object[]) arg1)[i2];
                    ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) o3).$init(o4);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    return o1;
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.NO_CTORS;
                    return arg1;
            }
        }
    }

    /** getDeclaredFields(Ljava/lang/Class;)[Ljava/lang/reflect/Field; */
    public static Object getDeclaredFields(Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
        return arg1;
    }

    /** getDeclaredMethods(Ljava/lang/Class;)[Ljava/lang/reflect/Method; */
    public static Object getDeclaredMethods(Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethods();
        return arg1;
    }

    /** getDeclaringClass(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object getDeclaringClass(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isObjectOrPrimitive(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaringClass();
                case 3:
                    return arg1;
            }
        }
    }

    /** getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object getEnclosingClass(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isObjectOrPrimitive(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Class) arg1).getEnclosingClass();
                case 3:
                    return arg1;
            }
        }
    }

    /** getGenericInterfaces(Ljava/lang/Class;)[Ljava/lang/reflect/Type; */
    public static Object getGenericInterfaces(Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Class) arg1).getGenericInterfaces();
        return arg1;
    }

    /** getGenericSuperclass(Ljava/lang/Class;)Ljava/lang/reflect/Type; */
    public static Object getGenericSuperclass(Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Class) arg1).getGenericSuperclass();
        return arg1;
    }

    /** getOuterClass(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object getOuterClass(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    try {
                        i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.hasEnclosingMethod(arg1);
                        if (i0 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        return o1;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getEnclosingClass(arg1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    return o1;
            }
        }
    }

    /** getPackageName(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object getPackageName(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getPackage();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Package) arg1).getName();
                case 3:
                    return arg1;
            }
        }
    }

    /** getRootCause(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object getRootCause(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 0; continue;
                case 2:
                    return arg1;
            }
        }
    }

    /** getTypeDescription(Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/String; */
    public static Object getTypeDescription(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 80;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 96;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    arg1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).toCanonical();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** hasClass(Ljava/lang/Object;Ljava/lang/Class;)Z */
    public static int hasClass(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    if (arg1 != arg2) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** hasEnclosingMethod(Ljava/lang/Class;)Z */
    public static int hasEnclosingMethod(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isObjectOrPrimitive(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getEnclosingMethod();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** hasGetterSignature(Ljava/lang/reflect/Method;)Z */
    public static int hasGetterSignature(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.reflect.Method) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    o0 = api.java.lang.Void.TYPE;
                    arg1 = ((api.java.lang.reflect.Method) arg1).getReturnType();
                    if (o0 != arg1) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** isBogusClass(Ljava/lang/Class;)Z */
    public static int isBogusClass(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Void.class;
                    if (arg1 == o0) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.Void.TYPE;
                    if (arg1 == o0) { block = 5; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.annotation.NoClass.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** isCollectionMapOrArray(Ljava/lang/Class;)Z */
    public static int isCollectionMapOrArray(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.java.util.Collection.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = api.java.util.Map.class;
                    iA0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** isConcrete(Ljava/lang/Class;)Z */
    public static int isConcrete(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.java.lang.Class) arg1).getModifiers();
                    iA0 = iA0 & 1536;
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isConcrete(Ljava/lang/reflect/Member;)Z */
    public static int isConcrete$2(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.java.lang.reflect.Member) arg1).getModifiers();
                    iA0 = iA0 & 1536;
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isEnumType(Ljava/lang/Class;)Z */
    public static int isEnumType(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.lang.Enum.class;
        iA0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
        return iA0;
    }

    /** isJDKClass(Ljava/lang/Class;)Z */
    public static int isJDKClass(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = "java.";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "javax.";
                    iA0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** isJacksonStdImpl(Ljava/lang/Class;)Z */
    public static int isJacksonStdImpl(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JacksonStdImpl.class;
                    arg1 = ((api.java.lang.Class) arg1).getAnnotation(o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isJacksonStdImpl(Ljava/lang/Object;)Z */
    public static int isJacksonStdImpl$2(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    iA0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl$2(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** isLocalType(Ljava/lang/Class;Z)Ljava/lang/String; */
    public static Object isLocalType(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.lang.Class) arg1).getModifiers();
                        i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                        if (i0 != 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 1:
                    try {
                        i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.hasEnclosingMethod(arg1);
                        if (i1 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        arg1 = "local/anonymous";
                        return arg1;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        if (arg2 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        if (i0 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getEnclosingClass(arg1);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg1 = "non-static member class";
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isNonStaticInnerClass(Ljava/lang/Class;)Z */
    public static int isNonStaticInnerClass(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getEnclosingClass(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** isObjectOrPrimitive(Ljava/lang/Class;)Z */
    public static int isObjectOrPrimitive(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.CLS_OBJECT;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    iA0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** isProxyType(Ljava/lang/Class;)Z */
    public static int isProxyType(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = "net.sf.cglib.proxy.";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = "org.hibernate.proxy.";
                    iA0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** isRecordType(Ljava/lang/Class;)Z */
    public static int isRecordType(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = "com.android.tools.r8.RecordTag";
                    iA0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** name(Lcom/fasterxml/jackson/databind/PropertyName;)Ljava/lang/String; */
    public static Object name(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).getSimpleName();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.apostrophed(arg1);
                    return arg1;
            }
        }
    }

    /** name(Ljava/lang/String;)Ljava/lang/String; */
    public static Object name$2(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.apostrophed(arg1);
                    return arg1;
            }
        }
    }

    /** nameOf(Lcom/fasterxml/jackson/databind/util/Named;)Ljava/lang/String; */
    public static Object nameOf(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.Named) arg1).getName();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.apostrophed(arg1);
                    return arg1;
            }
        }
    }

    /** nameOf(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object nameOf$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[null]";
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.java.lang.Class) arg1).isArray();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    block = 3; continue;
                case 5:
                    i1 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    block = 8; continue;
                case 7:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                case 8:
                    if (i0 <= 0) { block = 12; continue; }
                case 9:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init$2(arg1);
                case 10:
                    arg1 = "[]";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    i0 = i0 + -1;
                    if (i0 > 0) { block = 10; continue; }
                case 11:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.backticked(arg1);
                    return arg1;
            }
        }
    }

    /** nonNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object nonNull(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    return arg1;
            }
        }
    }

    /** nonNullString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object nonNullString(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    return arg1;
            }
        }
    }

    /** nullOrToString(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object nullOrToString(Object arg1) throws Throwable {
        int iA0 = 0;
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
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** primitiveType(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object primitiveType(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.Integer.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Integer.TYPE;
                    return arg1;
                case 4:
                    o0 = api.java.lang.Long.class;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Long.TYPE;
                    return arg1;
                case 6:
                    o0 = api.java.lang.Boolean.class;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.Boolean.TYPE;
                    return arg1;
                case 8:
                    o0 = api.java.lang.Double.class;
                    if (arg1 != o0) { block = 10; continue; }
                case 9:
                    arg1 = api.java.lang.Double.TYPE;
                    return arg1;
                case 10:
                    o0 = api.java.lang.Float.class;
                    if (arg1 != o0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.Float.TYPE;
                    return arg1;
                case 12:
                    o0 = api.java.lang.Byte.class;
                    if (arg1 != o0) { block = 14; continue; }
                case 13:
                    arg1 = api.java.lang.Byte.TYPE;
                    return arg1;
                case 14:
                    o0 = api.java.lang.Short.class;
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.Short.TYPE;
                    return arg1;
                case 16:
                    o0 = api.java.lang.Character.class;
                    if (arg1 != o0) { block = 18; continue; }
                case 17:
                    arg1 = api.java.lang.Character.TYPE;
                    return arg1;
                case 18:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** quotedOr(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String; */
    public static Object quotedOr(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg2 = "\"%s\"";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** rawClass(Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Class; */
    public static Object rawClass(Object arg1) throws Throwable {
        int iA0 = 0;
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
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    return arg1;
            }
        }
    }

    /** throwAsIAE(Ljava/lang/Throwable;)V */
    public static void throwAsIAE(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Throwable) arg1).getMessage();
        api.com.fasterxml.jackson.databind.util.ClassUtil.throwAsIAE(arg1, o0);
        return;
    }

    /** throwAsIAE(Ljava/lang/Throwable;Ljava/lang/String;)V */
    public static void throwAsIAE$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
        api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        ((api.java.lang.IllegalArgumentException) o0).$init(arg2, arg1);
        throw (Throwable) o0;
    }

    /** throwAsMappingException(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/io/IOException;)Ljava/lang/Object; */
    public static Object throwAsMappingException(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonMappingException.class);
                    throw (Throwable) arg2;
                case 2:
                    o0 = ((api.java.lang.Throwable) arg2).getMessage();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$3(arg1, o0);
                    ((api.java.lang.Throwable) arg1).initCause(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** throwIfError(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object throwIfError(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Error ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Error.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** throwIfIOE(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object throwIfIOE(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.IOException.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** throwIfRTE(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object throwIfRTE(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** throwRootCauseIfIOE(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object throwRootCauseIfIOE(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(arg1);
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfIOE(arg1);
        return arg1;
    }

    /** unwrapAndThrowAsIAE(Ljava/lang/Throwable;)V */
    public static void unwrapAndThrowAsIAE(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(arg1);
        api.com.fasterxml.jackson.databind.util.ClassUtil.throwAsIAE(arg1);
        return;
    }

    /** unwrapAndThrowAsIAE(Ljava/lang/Throwable;Ljava/lang/String;)V */
    public static void unwrapAndThrowAsIAE$2(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(arg1);
        api.com.fasterxml.jackson.databind.util.ClassUtil.throwAsIAE(arg1, arg2);
        return;
    }

    /** verifyMustOverride(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void verifyMustOverride(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg1, (api.java.lang.Object) arg3};
                    arg2 = "Sub-class %s (of class %s) must override method \'%s\'";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** wrapperType(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object wrapperType(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Integer.TYPE;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Integer.class;
                    return arg1;
                case 2:
                    o0 = api.java.lang.Long.TYPE;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Long.class;
                    return arg1;
                case 4:
                    o0 = api.java.lang.Boolean.TYPE;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Boolean.class;
                    return arg1;
                case 6:
                    o0 = api.java.lang.Double.TYPE;
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.Double.class;
                    return arg1;
                case 8:
                    o0 = api.java.lang.Float.TYPE;
                    if (arg1 != o0) { block = 10; continue; }
                case 9:
                    arg1 = api.java.lang.Float.class;
                    return arg1;
                case 10:
                    o0 = api.java.lang.Byte.TYPE;
                    if (arg1 != o0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.Byte.class;
                    return arg1;
                case 12:
                    o0 = api.java.lang.Short.TYPE;
                    if (arg1 != o0) { block = 14; continue; }
                case 13:
                    arg1 = api.java.lang.Short.class;
                    return arg1;
                case 14:
                    o0 = api.java.lang.Character.TYPE;
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.Character.class;
                    return arg1;
                case 16:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is not a primitive type";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
