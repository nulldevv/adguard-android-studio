package lowered.com.fasterxml.jackson.databind.util;

/** com.fasterxml.jackson.databind.util.BeanUtil */
public final class BeanUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkUnsupportedType(Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/String; */
    public static Object checkUnsupportedType(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    i1 = api.com.fasterxml.jackson.databind.util.BeanUtil.isJava8TimeClass(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = "Java 8 date/time";
                    o1 = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310";
                    block = 4; continue;
                case 2:
                    i0 = api.com.fasterxml.jackson.databind.util.BeanUtil.isJodaTimeClass(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = "Joda date/time";
                    o1 = "com.fasterxml.jackson.datatype:jackson-datatype-joda";
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg1, (api.java.lang.Object) o1};
                    o0 = "%s type %s not supported by default: add Module \"%s\" to enable handling";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    return arg1;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getDefaultValue(Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object getDefaultValue(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.primitiveType(o0);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.defaultValue(o1);
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isContainerType();
                    if (i1 != 0) { block = 12; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).isReferenceType();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    o1 = api.java.lang.String.class;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    arg1 = "";
                    return arg1;
                case 7:
                    o0 = api.java.util.Date.class;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isTypeOrSubTypeOf(o0);
                    l1 = 0L;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) arg1).$init(l1);
                    return arg1;
                case 9:
                    o0 = api.java.util.Calendar.class;
                    iA0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isTypeOrSubTypeOf(o0);
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = api.java.util.GregorianCalendar.$allocate();
                    ((api.java.util.GregorianCalendar) arg1).$init();
                    ((api.java.util.Calendar) arg1).setTimeInMillis(l1);
                    return arg1;
                case 11:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 12:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
                    return arg1;
            }
        }
    }

    /** isCglibGetCallbacks(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int isCglibGetCallbacks(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawType();
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = ".cglib";
                    i0 = ((api.java.lang.String) arg1).contains(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = "net.sf.cglib";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = "org.hibernate.repackage.cglib";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "org.springframework.cglib";
                    iA0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** isGroovyMetaClassGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int isGroovyMetaClassGetter(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawType();
        arg1 = ((api.java.lang.Class) arg1).getName();
        o0 = "groovy.lang";
        iA0 = ((api.java.lang.String) arg1).startsWith(o0);
        return iA0;
    }

    /** isJava8TimeClass(Ljava/lang/Class;)Z */
    public static int isJava8TimeClass(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = ((api.java.lang.Class) arg1).getName();
        o0 = "java.time.";
        iA0 = ((api.java.lang.String) arg1).startsWith(o0);
        return iA0;
    }

    /** isJodaTimeClass(Ljava/lang/Class;)Z */
    public static int isJodaTimeClass(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = ((api.java.lang.Class) arg1).getName();
        o0 = "org.joda.time.";
        iA0 = ((api.java.lang.String) arg1).startsWith(o0);
        return iA0;
    }

    /** legacyManglePropertyName(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object legacyManglePropertyName(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i1 = ((api.java.lang.String) arg1).charAt(arg2);
                    i2 = api.java.lang.Character.toLowerCase(i1);
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.String) arg1).substring(arg2);
                    return arg1;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i3 = i0 - arg2;
                    ((api.java.lang.StringBuilder) o1).$init(i3);
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                case 5:
                    arg2 = arg2 + 1;
                    if (arg2 >= i0) { block = 9; continue; }
                case 6:
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    i3 = api.java.lang.Character.toLowerCase(i2);
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o1).append$2(arg1, arg2, i0);
                    block = 9; continue;
                case 8:
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 5; continue;
                case 9:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** okNameForGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Z)Ljava/lang/String; */
    public static Object okNameForGetter(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getName();
                    o1 = api.com.fasterxml.jackson.databind.util.BeanUtil.okNameForIsGetter(arg1, o0, arg2);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.util.BeanUtil.okNameForRegularGetter(arg1, o0, arg2);
                case 2:
                    return o1;
            }
        }
    }

    /** okNameForIsGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object okNameForIsGetter(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "is";
                    i0 = ((api.java.lang.String) arg2).startsWith(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawType();
                    o0 = api.java.lang.Boolean.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.Boolean.TYPE;
                    if (arg1 != o0) { block = 7; continue; }
                case 3:
                    iA0 = 2;
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.stdManglePropertyName(arg2, iA0);
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.legacyManglePropertyName(arg2, iA0);
                case 6:
                    return arg1;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** okNameForMutator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object okNameForMutator(Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getName();
                    i0 = ((api.java.lang.String) arg1).startsWith(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.String) arg2).length();
                    arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.stdManglePropertyName(arg1, iA1);
                    block = 4; continue;
                case 3:
                    iA1 = ((api.java.lang.String) arg2).length();
                    arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.legacyManglePropertyName(arg1, iA1);
                case 4:
                    return arg1;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** okNameForRegularGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object okNameForRegularGetter(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "get";
                    i0 = ((api.java.lang.String) arg2).startsWith(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = "getCallbacks";
                    i0 = ((api.java.lang.String) o0).$equals(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    iA0 = api.com.fasterxml.jackson.databind.util.BeanUtil.isCglibGetCallbacks(arg1);
                    if (iA0 == 0) { block = 7; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = "getMetaClass";
                    i0 = ((api.java.lang.String) o0).$equals(arg2);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    iA0 = api.com.fasterxml.jackson.databind.util.BeanUtil.isGroovyMetaClassGetter(arg1);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    iA0 = 3;
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.stdManglePropertyName(arg2, iA0);
                    block = 10; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.legacyManglePropertyName(arg2, iA0);
                case 10:
                    return arg1;
                case 11:
                    return o1;
            }
        }
    }

    /** okNameForSetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Z)Ljava/lang/String; */
    public static Object okNameForSetter(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "set";
        arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.okNameForMutator(arg1, o0, arg2);
        return arg1;
    }

    /** stdManglePropertyName(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object stdManglePropertyName(Object arg1, int arg2) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i1 = ((api.java.lang.String) arg1).charAt(arg2);
                    i2 = api.java.lang.Character.toLowerCase(i1);
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.String) arg1).substring(arg2);
                    return arg1;
                case 4:
                    i1 = arg2 + 1;
                    if (i1 >= i0) { block = 7; continue; }
                case 5:
                    i3 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = api.java.lang.Character.isUpperCase(i3);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.String) arg1).substring(arg2);
                    return arg1;
                case 7:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    arg2 = i0 - arg2;
                    ((api.java.lang.StringBuilder) o3).$init(arg2);
                    ((api.java.lang.StringBuilder) o3).append$2(i2);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1, i1, i0);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    return arg1;
            }
        }
    }
}
