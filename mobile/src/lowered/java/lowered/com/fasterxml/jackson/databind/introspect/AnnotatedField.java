package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotatedField.java (com.fasterxml.jackson.databind.introspect.AnnotatedField) */
public final class AnnotatedField {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/reflect/Field; */
    public transient Object _field;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedField$Serialization; */
    public Object _serialization;

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField$Serialization;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self).$init(o0, o0);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field = o0;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._serialization = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Ljava/lang/reflect/Field;Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self).$init(arg1, arg3);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field = arg2;
        return;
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
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class;
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.hasClass(arg1, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) arg1)._field;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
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
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self).getAnnotated();
        return o0;
    }

    /** getAnnotated()Ljava/lang/reflect/Field; */
    public static Object getAnnotated$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        return o0;
    }

    /** getAnnotationCount()I */
    public static int getAnnotationCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._annotations;
        i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) o0).size();
        return i0;
    }

    /** getDeclaringClass()Ljava/lang/Class; */
    public static Object getDeclaringClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        o0 = ((api.java.lang.reflect.Field) o0).getDeclaringClass();
        return o0;
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        return o0;
    }

    /** getModifiers()I */
    public static int getModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        i0 = ((api.java.lang.reflect.Field) o0).getModifiers();
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        o0 = ((api.java.lang.reflect.Field) o0).getName();
        return o0;
    }

    /** getRawType()Ljava/lang/Class; */
    public static Object getRawType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        o0 = ((api.java.lang.reflect.Field) o0).getType();
        return o0;
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._typeContext;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        o1 = ((api.java.lang.reflect.Field) o1).getGenericType();
        o0 = ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext) o0).resolveType(o1);
        return o0;
    }

    /** getValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to getValue() for field ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self).getFullName();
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

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        o0 = ((api.java.lang.reflect.Field) o0).getName();
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** isTransient()Z */
    public static int isTransient(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self).getModifiers();
        i0 = api.java.lang.reflect.Modifier.isTransient(i0);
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
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._serialization;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField$Serialization) o0).clazz;
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField$Serialization) o0).name;
                        o0 = ((api.java.lang.Class) o1).getDeclaredField(o0);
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
                        o2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedField.$allocate();
                        i3 = 0;
                        o3 = null;
                        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o2).$init(o3, o0, o3);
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
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._serialization;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField$Serialization) o3).name;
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
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
                        ((api.java.lang.reflect.Field) o0).set(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to setValue() for field ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self).getFullName();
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
        o1 = "[field ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self).getFullName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/Annotated; */
    public static Object withAnnotations(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self).withAnnotations(arg1);
        return arg1;
    }

    /** withAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedField; */
    public static Object withAnnotations$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedField.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) self)._typeContext;
        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o0).$init(o1, o2, arg1);
        return o0;
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedField.$allocate();
        o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedField$Serialization.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) self)._field;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField$Serialization) o1).$init(o2);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o0).$init(o1);
        return o0;
    }
}
