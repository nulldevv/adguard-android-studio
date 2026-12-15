package lowered.com.fasterxml.jackson.$module.kotlin;

/** KotlinModule.kt (com.fasterxml.jackson.module.kotlin.KotlinModuleKt) */
public final class KotlinModuleKt {
    public static final String metadataFqName = "kotlin.Metadata";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** isKotlinClass(Ljava/lang/Class;)Z */
    public static int isKotlinClass(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$isKotlinClass";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredAnnotations();
                    o0 = "declaredAnnotations";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = api.A6.JvmClassMapping.a(o3);
                    o3 = api.A6.JvmClassMapping.b(o3);
                    o3 = ((api.java.lang.Class) o3).getName();
                    o4 = api.com.fasterxml.jackson.$module.kotlin.KotlinModuleKt.metadataFqName;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }
}
