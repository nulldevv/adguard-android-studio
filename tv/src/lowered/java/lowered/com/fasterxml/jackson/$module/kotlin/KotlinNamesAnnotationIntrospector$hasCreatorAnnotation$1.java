package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinNamesAnnotationIntrospector.kt (com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) */
public final class KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1 {
    /** Lcom/fasterxml/jackson/databind/introspect/Annotated; */
    public Object $member;
    /** Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector; */
    public Object this$0;

    /** <init>(Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/Annotated;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).$member = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
        iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).invoke(arg1);
        arg1 = api.java.lang.Boolean.valueOf(iA1);
        return arg1;
    }

    /** invoke(Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;)Z */
    public static int invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).this$0;
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) arg1).getCache();
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).$member;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).getDeclaringClass();
                    if (o0 == null) { block = 64; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.$module.kotlin.ReflectionCache) arg1).kotlinFromJava(o0);
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).this$0;
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) o0).getCache();
                    o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).$member;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o1).getAnnotated();
                    if (o1 == null) { block = 63; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.ReflectionCache) o0).kotlinFromJava$2(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 62; continue; }
                case 3:
                    o2 = api.J6.KClasses.getPrimaryConstructor(arg1);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o0);
                    i3 = 1;
                    if (i2 != 0) { block = 8; continue; }
                case 4:
                    o2 = api.J6.KClasses.getPrimaryConstructor(arg1);
                    if (o2 != null) { block = 7; continue; }
                case 5:
                    o2 = ((api.kotlin.reflect.KClass) arg1).getConstructors();
                    i2 = ((api.java.util.Collection) o2).size();
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = i3;
                case 9:
                    o4 = api.J6.KClasses.getMemberProperties(arg1);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.n6.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 10:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.I6.KProperty$m.class);
                    o6 = ((api.I6.KCallable) o6).getName();
                    ((api.java.util.Collection) o5).add(o6);
                    block = 10; continue;
                case 12:
                    o4 = api.n6.q.d1(o5);
                    o5 = api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1.$allocate();
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1) o5).$init(o4);
                    o4 = api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2.$allocate();
                    ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2) o4).$init(o5);
                    o6 = ((api.kotlin.reflect.KClass) arg1).getConstructors();
                    o6 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2) o4).invoke(o6);
                    i7 = (o6 instanceof api.java.util.Collection ? 1 : 0);
                    o8 = api.com.fasterxml.jackson.annotation.JsonCreator.class;
                    if (i7 == 0) { block = 15; continue; }
                case 13:
                    i7 = ((api.java.util.Collection) o6).isEmpty();
                    if (i7 == 0) { block = 15; continue; }
                case 14:
                    i6 = i1;
                    block = 24; continue;
                case 15:
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 16:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 17:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.I6.KFunction.class);
                    o7 = ((api.I6.KAnnotatedElement) o7).getAnnotations();
                    i9 = (o7 instanceof api.java.util.Collection ? 1 : 0);
                    if (i9 == 0) { block = 20; continue; }
                case 18:
                    i9 = ((api.java.util.Collection) o7).isEmpty();
                    if (i9 == 0) { block = 20; continue; }
                case 19:
                    block = 16; continue;
                case 20:
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 21:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 16; continue; }
                case 22:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.annotation.Annotation.class);
                    o9 = api.A6.JvmClassMapping.a(o9);
                    o9 = api.A6.JvmClassMapping.b(o9);
                    i9 = api.kotlin.jvm.internal.Intrinsics.a(o9, o8);
                    if (i9 == 0) { block = 21; continue; }
                case 23:
                    i6 = i3;
                case 24:
                    o7 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).$member;
                    o7 = bridge.Runtime.cast(o7, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o7).getType();
                    o9 = "member.type";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o9);
                    o7 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getRawClass();
                    o9 = "member.type.rawClass";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o9);
                    o7 = api.A6.JvmClassMapping.e(o7);
                    o7 = api.J6.KClasses.getCompanionObject(o7);
                    if (o7 == null) { block = 28; continue; }
                case 25:
                    o7 = api.J6.KClasses.getDeclaredFunctions(o7);
                    if (o7 == null) { block = 28; continue; }
                case 26:
                    o4 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2) o4).invoke(o7);
                    if (o4 == null) { block = 28; continue; }
                case 27:
                    i7 = ((api.java.util.Collection) o4).isEmpty();
                    if (i7 == 0) { block = 29; continue; }
                case 28:
                    i4 = i1;
                    block = 44; continue;
                case 29:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 30:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 28; continue; }
                case 31:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.I6.KFunction.class);
                    o9 = ((api.I6.KAnnotatedElement) o7).getAnnotations();
                    i10 = (o9 instanceof api.java.util.Collection ? 1 : 0);
                    if (i10 == 0) { block = 34; continue; }
                case 32:
                    i10 = ((api.java.util.Collection) o9).isEmpty();
                    if (i10 == 0) { block = 34; continue; }
                case 33:
                    block = 30; continue;
                case 34:
                    o9 = ((api.java.lang.Iterable) o9).iterator();
                case 35:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 30; continue; }
                case 36:
                    o10 = ((api.java.util.Iterator) o9).next();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.annotation.Annotation.class);
                    o10 = api.A6.JvmClassMapping.a(o10);
                    o10 = api.A6.JvmClassMapping.b(o10);
                    o11 = api.A6.JvmPlatformAnnotations.class;
                    i10 = api.kotlin.jvm.internal.Intrinsics.a(o10, o11);
                    if (i10 == 0) { block = 35; continue; }
                case 37:
                    o7 = ((api.I6.KAnnotatedElement) o7).getAnnotations();
                    i9 = (o7 instanceof api.java.util.Collection ? 1 : 0);
                    if (i9 == 0) { block = 40; continue; }
                case 38:
                    i9 = ((api.java.util.Collection) o7).isEmpty();
                    if (i9 == 0) { block = 40; continue; }
                case 39:
                    block = 30; continue;
                case 40:
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 41:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 30; continue; }
                case 42:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.annotation.Annotation.class);
                    o9 = api.A6.JvmClassMapping.a(o9);
                    o9 = api.A6.JvmClassMapping.b(o9);
                    i9 = api.kotlin.jvm.internal.Intrinsics.a(o9, o8);
                    if (i9 == 0) { block = 41; continue; }
                case 43:
                    i4 = i3;
                case 44:
                    o7 = ((api.I6.KCallable) o0).getParameters();
                    i7 = ((api.java.util.List) o7).size();
                    o8 = ((api.I6.KCallable) o0).getParameters();
                    i9 = (o8 instanceof api.java.util.Collection ? 1 : 0);
                    if (i9 == 0) { block = 47; continue; }
                case 45:
                    i9 = ((api.java.util.Collection) o8).isEmpty();
                    if (i9 == 0) { block = 47; continue; }
                case 46:
                    i9 = i1;
                    block = 52; continue;
                case 47:
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                    i9 = i1;
                case 48:
                    i10 = ((api.java.util.Iterator) o8).hasNext();
                    if (i10 == 0) { block = 52; continue; }
                case 49:
                    o10 = ((api.java.util.Iterator) o8).next();
                    o10 = bridge.Runtime.cast(o10, api.I6.KParameter.class);
                    o10 = ((api.I6.KParameter) o10).getName();
                    if (o10 == null) { block = 48; continue; }
                case 50:
                    i9 = i9 + 1;
                    if (i9 >= 0) { block = 48; continue; }
                case 51:
                    api.n6.q.v();
                    block = 48; continue;
                case 52:
                    if (i7 != i9) { block = 54; continue; }
                case 53:
                    i7 = i3;
                    block = 55; continue;
                case 54:
                    i7 = i1;
                case 55:
                    i0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1) o5).invoke(o0);
                    if (i2 == 0) { block = 62; continue; }
                case 56:
                    if (i6 != 0) { block = 62; continue; }
                case 57:
                    if (i4 != 0) { block = 62; continue; }
                case 58:
                    if (i7 == 0) { block = 62; continue; }
                case 59:
                    if (i0 != 0) { block = 62; continue; }
                case 60:
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1) self).this$0;
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector) o0).getIgnoredClassesForImplyingJsonCreator();
                    iA1 = ((api.java.util.Set) o0).contains(arg1);
                    if (iA1 != 0) { block = 62; continue; }
                case 61:
                    i1 = i3;
                case 62:
                    return i1;
                case 63:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 64:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "null cannot be cast to non-null type java.lang.Class<kotlin.Any>";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
