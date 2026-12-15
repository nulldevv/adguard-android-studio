package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinNamesAnnotationIntrospector.kt (com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1) */
public final class KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1 {
    /** Ljava/util/Set; */
    public Object $propertyNames;

    /** <init>(Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1) self).$propertyNames = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.I6.KFunction.class);
        iA1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1) self).invoke(arg1);
        arg1 = api.java.lang.Boolean.valueOf(iA1);
        return arg1;
    }

    /** invoke(LI6/f;)Z */
    public static int invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$isPossibleSingleString";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.I6.KCallable) arg1).getParameters();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 11; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1) self).$propertyNames;
                    o3 = ((api.I6.KCallable) arg1).getParameters();
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.I6.KParameter.class);
                    o3 = ((api.I6.KParameter) o3).getName();
                    i0 = api.n6.q.b0(o0, o3);
                    if (i0 != 0) { block = 11; continue; }
                case 2:
                    o0 = ((api.I6.KCallable) arg1).getParameters();
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.I6.KParameter.class);
                    o0 = ((api.I6.KParameter) o0).getType();
                    o0 = api.K6.ReflectJvmMapping.getJavaType(o0);
                    o3 = api.java.lang.String.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o3);
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    arg1 = ((api.I6.KCallable) arg1).getParameters();
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.I6.KParameter.class);
                    arg1 = ((api.I6.KAnnotatedElement) arg1).getAnnotations();
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.annotation.Annotation.class);
                    o0 = api.A6.JvmClassMapping.a(o0);
                    o0 = api.A6.JvmClassMapping.b(o0);
                    o3 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o3);
                    if (i0 == 0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
            }
        }
    }
}
