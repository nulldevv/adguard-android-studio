package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinNamesAnnotationIntrospector.kt (com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2) */
public final class KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2 {
    /** Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1; */
    public Object $isPossibleSingleString$1;

    /** <init>(Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2) self).$isPossibleSingleString$1 = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        arg1 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2) self).invoke(arg1);
        return arg1;
    }

    /** invoke(Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$filterOutSingleStringCallables";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.A7.KFunction.class);
                    o3 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$2) self).$isPossibleSingleString$1;
                    i2 = ((api.com.fasterxml.jackson.$module.kotlin.KotlinNamesAnnotationIntrospector$hasCreatorAnnotation$1$1) o3).invoke(o2);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }
}
