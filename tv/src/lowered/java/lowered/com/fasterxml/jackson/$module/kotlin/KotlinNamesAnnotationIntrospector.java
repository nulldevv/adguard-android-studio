package lowered.com.fasterxml.jackson.$module.kotlin;

/** com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector */
public final class KotlinNamesAnnotationIntrospector {
    /** Lcom/fasterxml/jackson/module/kotlin/ReflectionCache; */
    public Object cache;
    /** Ljava/util/Set; */
    public Object ignoredClassesForImplyingJsonCreator;
    /** Lcom/fasterxml/jackson/module/kotlin/KotlinModule; */
    public Object $module;

    /** <init>(Lcom/fasterxml/jackson/module/kotlin/KotlinModule;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "cache";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "ignoredClassesForImplyingJsonCreator";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector) self).$init();
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).$module = arg1;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).cache = arg2;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).ignoredClassesForImplyingJsonCreator = arg3;
        return;
    }

    /** findKotlinParameterName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/String; */
    public static Object findKotlinParameterName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getDeclaringClass();
                    o1 = "param.declaringClass";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i0 = api.com.fasterxml.jackson.$module.kotlin.KotlinModuleKt.isKotlinClass(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 29; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getOwner();
                    o2 = "param.owner";
                    api.kotlin.jvm.internal.p.e(o0, o2);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getMember();
                    i2 = (o0 instanceof api.java.lang.reflect.Constructor ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                    o2 = ((api.java.lang.reflect.Constructor) o0).getParameterTypes();
                    i2 = java.lang.reflect.Array.getLength(o2);
                case 3:
                    try {
                        o4 = api.K6.c.j(o0);
                        if (o4 == null) { block = 6; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.I6.c) o4).getParameters();
                        if (o4 == null) { block = 6; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.java.util.List) o4).size();
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    if (i3 <= 0) { block = 29; continue; }
                case 7:
                    if (i3 != i2) { block = 29; continue; }
                case 8:
                    o0 = api.K6.c.j(o0);
                    if (o0 == null) { block = 29; continue; }
                case 9:
                    o0 = ((api.I6.c) o0).getParameters();
                    if (o0 == null) { block = 29; continue; }
                case 10:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getIndex();
                    arg1 = ((api.java.util.List) o0).get(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.I6.j.class);
                    if (arg1 == null) { block = 29; continue; }
                case 11:
                    o1 = ((api.I6.j) arg1).getName();
                    block = 29; continue;
                case 12:
                    i2 = (o0 instanceof api.java.lang.reflect.Method ? 1 : 0);
                    if (i2 == 0) { block = 29; continue; }
                case 13:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                        o0 = api.K6.c.k(o0);
                        if (o0 == null) { block = 17; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 14:
                    try {
                        o2 = ((api.I6.c) o0).getParameters();
                        if (o2 == null) { block = 17; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 15:
                    try {
                        o2 = api.n6.q.o0(o2);
                        o2 = bridge.Runtime.cast(o2, api.I6.j.class);
                        if (o2 == null) { block = 17; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 16:
                    try {
                        o2 = ((api.I6.j) o2).j();
                        block = 18; continue;
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 17:
                    try {
                        o2 = o1;
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 18:
                    try {
                        o4 = api.I6.j$a.VALUE;
                        if (o2 == o4) { block = 20; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 19:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getIndex();
                        iA1 = iA1 + 1;
                        block = 21; continue;
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 20:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getIndex();
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 21:
                    try {
                        if (o0 == null) { block = 24; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 22:
                    try {
                        o2 = ((api.I6.c) o0).getParameters();
                        if (o2 == null) { block = 24; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 23:
                    try {
                        i3 = ((api.java.util.List) o2).size();
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 24:
                    try {
                        if (i3 <= iA1) { block = 29; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 25:
                    try {
                        if (o0 == null) { block = 29; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 26:
                    try {
                        o0 = ((api.I6.c) o0).getParameters();
                        if (o0 == null) { block = 29; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 27:
                    try {
                        arg1 = ((api.java.util.List) o0).get(iA1);
                        arg1 = bridge.Runtime.cast(arg1, api.I6.j.class);
                        if (arg1 == null) { block = 29; continue; }
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    try {
                        o1 = ((api.I6.j) arg1).getName();
                    } catch (caught.api.L6.F error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    return o1;
            }
        }
    }

    /** findImplicitPropertyName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/String; */
    public static Object findImplicitPropertyName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "member";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).findKotlinParameterName(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findRenameByField(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findRenameByField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "config";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = "field";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                    arg1 = "implName";
                    api.kotlin.jvm.internal.p.f(arg3, arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg3).getSimpleName();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) arg2).getDeclaringClass();
                    arg3 = "field.declaringClass";
                    api.kotlin.jvm.internal.p.e(arg2, arg3);
                    iA2 = api.com.fasterxml.jackson.$module.kotlin.KotlinModuleKt.isKotlinClass(arg2);
                    iA3 = 0;
                    arg3 = null;
                    if (iA2 == 0) { block = 5; continue; }
                case 1:
                    arg2 = "origSimple";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    arg2 = "is";
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    iA2 = api.V7.o.K(arg1, arg2, i0, i1, arg3);
                    if (iA2 == 0) { block = 5; continue; }
                case 2:
                    arg2 = api.com.fasterxml.jackson.databind.util.BeanUtil.stdManglePropertyName(arg1, i1);
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.String) arg2).$equals(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg2);
                    return arg1;
                case 5:
                    return arg3;
            }
        }
    }

    /** getCache()Lcom/fasterxml/jackson/module/kotlin/ReflectionCache; */
    public static Object getCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).cache;
        return o0;
    }

    /** getIgnoredClassesForImplyingJsonCreator()Ljava/util/Set; */
    public static Object getIgnoredClassesForImplyingJsonCreator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).ignoredClassesForImplyingJsonCreator;
        return o0;
    }

    /** getModule()Lcom/fasterxml/jackson/module/kotlin/KotlinModule; */
    public static Object getModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).$module;
        return o0;
    }

    /** hasCreatorAnnotation(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Z */
    public static int hasCreatorAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "member";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).getDeclaringClass();
                    o2 = "member.declaringClass";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    i1 = ((api.java.lang.Class) o1).isEnum();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).getParameterCount();
                    if (i1 <= 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).getDeclaringClass();
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    i1 = api.com.fasterxml.jackson.$module.kotlin.KotlinModuleKt.isKotlinClass(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) self).cache;
                    o2 = api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1.$allocate();
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) o2).$init(self, arg1);
                    iA1 = ((api.com.fasterxml.jackson.$module.kotlin.ReflectionCache) o1).checkConstructorIsCreatorAnnotated(o0, o2);
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
