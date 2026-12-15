package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinAnnotationIntrospector.kt (com.fasterxml.jackson.module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) */
public final class KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1 {
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public Object $m;
    /** Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector; */
    public Object this$0;

    /** <init>(Lcom/fasterxml/jackson/module/kotlin/KotlinAnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).this$0 = arg1;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).$m = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).this$0;
                        i0 = api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector.access$getNullToEmptyCollection$p(o0);
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 2:
                    o1 = "m.type";
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    try {
                        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).$m;
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getType();
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isCollectionLikeType();
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.Boolean.FALSE;
                        block = 15; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).this$0;
                        i0 = api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector.access$getNullToEmptyMap$p(o0);
                        if (i0 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).$m;
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getType();
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isMapLikeType();
                        if (i0 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 7:
                    try {
                        arg1 = api.java.lang.Boolean.FALSE;
                        block = 15; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).$m;
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getMember();
                        o1 = "m.member";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        o0 = ((api.java.lang.reflect.Member) o0).getDeclaringClass();
                        o1 = "m.member.declaringClass";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        i0 = api.com.fasterxml.jackson.$module.kotlin.KotlinModuleKt.isKotlinClass(o0);
                        if (i0 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).$m;
                        i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedField ? 1 : 0);
                        if (i1 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).this$0;
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                        arg1 = api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector.access$hasRequiredMarker(o1, o0);
                        block = 15; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 11:
                    try {
                        i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                        if (i1 == 0) { block = 13; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).this$0;
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                        arg1 = api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector.access$hasRequiredMarker$2(o1, o0);
                        block = 15; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter ? 1 : 0);
                        if (i1 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        o1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).this$0;
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                        arg1 = api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector.access$hasRequiredMarker$3(o1, o0);
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
        arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinAnnotationIntrospector$hasRequiredMarker$hasRequired$1) self).invoke(arg1);
        return arg1;
    }
}
