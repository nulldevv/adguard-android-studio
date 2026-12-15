package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinAnnotationIntrospector.kt (com.fasterxml.jackson.module.kotlin.KotlinAnnotationIntrospector) */
public final class KotlinAnnotationIntrospector {
    /** Lcom/fasterxml/jackson/module/kotlin/ReflectionCache; */
    public Object cache;
    /** Lcom/fasterxml/jackson/databind/Module$SetupContext; */
    public Object context;
    public boolean nullIsSameAsDefault;
    public boolean nullToEmptyCollection;
    public boolean nullToEmptyMap;

    /** <init>(Lcom/fasterxml/jackson/databind/Module$SetupContext;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZ)V */
    public static void initialize(Object self, Object context, Object cache, int nullToEmptyCollection, int nullToEmptyMap, int nullIsSameAsDefault) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "cache";
        api.kotlin.jvm.internal.Intrinsics.g(cache, o0);
        ((api.com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector) self).$init();
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).context = context;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).cache = cache;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).nullToEmptyCollection = nullToEmptyCollection;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).nullToEmptyMap = nullToEmptyMap;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).nullIsSameAsDefault = nullIsSameAsDefault;
        return;
    }

    /** access$getNullToEmptyCollection$p(Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;)Z */
    public static int access$getNullToEmptyCollection$p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) arg1).nullToEmptyCollection;
        return iA0;
    }

    /** access$getNullToEmptyMap$p(Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;)Z */
    public static int access$getNullToEmptyMap$p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) arg1).nullToEmptyMap;
        return iA0;
    }

    /** access$hasRequiredMarker(Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;)Ljava/lang/Boolean; */
    public static Object access$hasRequiredMarker(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) arg1).hasRequiredMarker(arg2);
        return arg1;
    }

    /** access$hasRequiredMarker(Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Ljava/lang/Boolean; */
    public static Object access$hasRequiredMarker$2(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) arg1).hasRequiredMarker2(arg2);
        return arg1;
    }

    /** access$hasRequiredMarker(Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/Boolean; */
    public static Object access$hasRequiredMarker$3(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) arg1).hasRequiredMarker3(arg2);
        return arg1;
    }

    /** getCorrespondingGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)LA7/m; */
    public static Object getCorrespondingGetter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getMember();
                    o1 = "member";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.java.lang.reflect.Method) o0).getDeclaringClass();
                    o1 = "member.declaringClass";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.s7.JvmClassMapping.e(o0);
                    o0 = api.B7.KClasses.getDeclaredMemberProperties(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.A7.KProperty$m.class);
                    o2 = ((api.A7.KProperty$m) o2).getGetter();
                    o2 = api.C7.ReflectJvmMapping.getJavaMethod(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getMember();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.A7.KProperty$m.class);
                    return o1;
            }
        }
    }

    /** getCorrespondingSetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)LA7/i$a; */
    public static Object getCorrespondingSetter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getMember();
                    o1 = "member";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.java.lang.reflect.Method) o0).getDeclaringClass();
                    o1 = "member.declaringClass";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.s7.JvmClassMapping.e(o0);
                    o0 = api.B7.KClasses.getDeclaredMemberProperties(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.A7.KProperty$m.class);
                    i4 = (o3 instanceof api.A7.KProperty$i ? 1 : 0);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.A7.KProperty$g.class);
                    o3 = api.C7.ReflectJvmMapping.getJavaSetter(o3);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getMember();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.A7.KProperty$m.class);
                    iA1 = (o1 instanceof api.A7.KProperty$i ? 1 : 0);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    o1 = o2;
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.A7.KProperty$i.class);
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.A7.KProperty$i) o1).getSetter();
                case 10:
                    return o2;
            }
        }
    }

    /** hasRequiredMarker(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;)Ljava/lang/Boolean; */
    public static Object hasRequiredMarker(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) arg1).getMember();
                    o1 = "null cannot be cast to non-null type java.lang.reflect.Field";
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isRequiredByAnnotation(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) arg1).getMember();
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.Field.class);
                    arg1 = api.C7.ReflectJvmMapping.getKotlinProperty(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.A7.KCallable) arg1).getReturnType();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isRequired(arg1);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).requiredAnnotationOrNullability(o0, arg1);
                    return arg1;
                case 7:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    ((api.java.lang.NullPointerException) arg1).$init(o1);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    ((api.java.lang.NullPointerException) arg1).$init(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** hasRequiredMarker(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Ljava/lang/Boolean; */
    public static Object hasRequiredMarker2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).getCorrespondingGetter(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    arg1 = api.C7.ReflectJvmMapping.getJavaGetter(o0);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isRequiredByAnnotation2(arg1);
                case 3:
                    arg1 = ((api.A7.KCallable) o0).getReturnType();
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isRequired(arg1);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).requiredAnnotationOrNullability(o1, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).getCorrespondingSetter(arg1);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    arg1 = api.C7.ReflectJvmMapping.getJavaMethod(o0);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isRequiredByAnnotation2(arg1);
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isMethodParameterRequired(o0, i2);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).requiredAnnotationOrNullability(o1, arg1);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getMember();
                    o0 = "this.member";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.C7.ReflectJvmMapping.getKotlinFunction(arg1);
                    if (arg1 == null) { block = 16; continue; }
                case 9:
                    o0 = api.C7.ReflectJvmMapping.getJavaMethod(arg1);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isRequiredByAnnotation2(o0);
                    block = 12; continue;
                case 11:
                    o0 = o1;
                case 12:
                    i3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isGetterLike(arg1);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.A7.KCallable) arg1).getReturnType();
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isRequired(arg1);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).requiredAnnotationOrNullability(o0, arg1);
                    return arg1;
                case 14:
                    i3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isSetterLike(arg1);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isMethodParameterRequired(arg1, i2);
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).requiredAnnotationOrNullability(o0, arg1);
                    return arg1;
                case 16:
                    return o1;
            }
        }
    }

    /** hasRequiredMarker(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/Boolean; */
    public static Object hasRequiredMarker3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getMember();
                    o1 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg1).getAnnotation(o1);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o1).required();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    i3 = (o0 instanceof api.java.lang.reflect.Constructor ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                    o0 = api.C7.ReflectJvmMapping.getKotlinFunction2(o0);
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getIndex();
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isConstructorParameterRequired(o0, iA1);
                    o2 = api.java.lang.Boolean.valueOf(iA1);
                    block = 9; continue;
                case 6:
                    i3 = (o0 instanceof api.java.lang.reflect.Method ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    o0 = api.C7.ReflectJvmMapping.getKotlinFunction(o0);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getIndex();
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isMethodParameterRequired(o0, iA1);
                    o2 = api.java.lang.Boolean.valueOf(iA1);
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).requiredAnnotationOrNullability(o1, o2);
                    return arg1;
            }
        }
    }

    /** isConstructorParameterRequired(LA7/f;I)Z */
    public static int isConstructorParameterRequired(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isParameterRequired(arg1, arg2);
        return iA1;
    }

    /** isGetterLike(LA7/f;)Z */
    public static int isGetterLike(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A7.KCallable) arg1).getParameters();
                    iA1 = ((api.java.util.List) arg1).size();
                    i0 = 1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isMethodParameterRequired(LA7/f;I)Z */
    public static int isMethodParameterRequired(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        arg2 = arg2 + 1;
        iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).isParameterRequired(arg1, arg2);
        return iA1;
    }

    /** isParameterRequired(LA7/f;I)Z */
    public static int isParameterRequired(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A7.KCallable) arg1).getParameters();
                    arg1 = ((api.java.util.List) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.A7.KParameter.class);
                    oA2 = ((api.A7.KParameter) arg1).getType();
                    o0 = api.C7.ReflectJvmMapping.getJavaType(oA2);
                    i1 = (o0 instanceof api.java.lang.Class ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    i0 = ((api.java.lang.Class) o0).isPrimitive();
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    arg2 = ((api.A7.KType) oA2).l();
                    if (arg2 != 0) { block = 8; continue; }
                case 4:
                    iA1 = ((api.A7.KParameter) arg1).t();
                    if (iA1 != 0) { block = 8; continue; }
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).context;
                    oA2 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
                    iA1 = ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).isEnabled(oA2);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    i2 = 1;
                case 8:
                    return i2;
            }
        }
    }

    /** isRequired(LA7/n;)Z */
    public static int isRequired(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.A7.KType) arg1).l();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** isRequiredByAnnotation(Ljava/lang/reflect/AccessibleObject;)Ljava/lang/Boolean; */
    public static Object isRequiredByAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.reflect.AccessibleObject) arg1).getAnnotations();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = api.s7.JvmClassMapping.a(o3);
                    o5 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    o3 = o0;
                case 7:
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o3).required();
                    o0 = api.java.lang.Boolean.valueOf(iA1);
                case 9:
                    return o0;
            }
        }
    }

    /** isRequiredByAnnotation(Ljava/lang/reflect/Method;)Ljava/lang/Boolean; */
    public static Object isRequiredByAnnotation2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.reflect.AccessibleObject) arg1).getAnnotations();
                    o0 = "this.annotations";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 0;
                    o2 = null;
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i1];
                    o4 = api.s7.JvmClassMapping.a(o3);
                    o4 = api.s7.JvmClassMapping.b(o4);
                    o5 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o3 = o2;
                case 6:
                    iA1 = (o3 instanceof api.com.fasterxml.jackson.annotation.JsonProperty ? 1 : 0);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    o3 = o2;
                case 8:
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o3).required();
                    o2 = api.java.lang.Boolean.valueOf(iA1);
                case 10:
                    return o2;
            }
        }
    }

    /** isSetterLike(LA7/f;)Z */
    public static int isSetterLike(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A7.KCallable) arg1).getParameters();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    arg1 = ((api.A7.KCallable) arg1).getReturnType();
                    o0 = api.e7.Unit.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o0);
                    i5 = 7;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = api.B7.KClassifiers.c(o1, o2, i3, o4, i5, o6);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** requiredAnnotationOrNullability(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object requiredAnnotationOrNullability(Object self, Object byAnnotation, Object byNullability) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (byAnnotation == null) { block = 8; continue; }
                case 1:
                    if (byNullability == null) { block = 8; continue; }
                case 2:
                    iA1 = ((api.java.lang.Boolean) byAnnotation).booleanValue();
                    if (iA1 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) byNullability).booleanValue();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    byAnnotation = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    byAnnotation = api.java.lang.Boolean.valueOf(iA1);
                    return byAnnotation;
                case 8:
                    if (byNullability == null) { block = 10; continue; }
                case 9:
                    return byNullability;
                case 10:
                    return byAnnotation;
            }
        }
    }

    /** findCreatorAnnotation(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object findCreatorAnnotation(Object self, Object config, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "config";
        api.kotlin.jvm.internal.Intrinsics.g(config, o0);
        o0 = "a";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        config = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self).$parent$findCreatorAnnotation(config, arg2);
        return config;
    }

    /** findSubtypes(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/util/List; */
    public static Object findSubtypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "a";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getRawType();
                    o0 = "rawType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = api.com.fasterxml.jackson.$module.kotlin.KotlinModuleKt.isKotlinClass(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = api.s7.JvmClassMapping.e(arg1);
                    i0 = ((api.kotlin.reflect.KClass) arg1).isSealed();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    arg1 = ((api.kotlin.reflect.KClass) arg1).getSealedSubclasses();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.reflect.KClass.class);
                    o2 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    o1 = api.s7.JvmClassMapping.b(o1);
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).$init(o1);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 3; continue;
                case 5:
                    arg1 = api.f7.q.b1(o0);
                    return arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** hasRequiredMarker(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean; */
    public static Object hasRequiredMarker4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "m";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector) self).cache;
        o1 = api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1.$allocate();
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) o1).$init(self, arg1);
        arg1 = ((api.com.fasterxml.jackson.$module.kotlin.ReflectionCache) o0).javaMemberIsRequired(arg1, o1);
        return arg1;
    }
}
