package lowered.W7;

/** LazyJavaPackageFragment.kt (W7.h$b) */
public final class LazyJavaPackageFragment$b {
    /** LW7/h; */
    public Object e;

    /** <init>(LW7/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W7.LazyJavaPackageFragment$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/util/HashMap; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.W7.LazyJavaPackageFragment$b) self).e;
                    o1 = ((api.W7.LazyJavaPackageFragment) o1).K0();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.b8.KotlinJvmBinaryClass.class);
                    o3 = api.r8.JvmClassName.d(o3);
                    o4 = "byInternalName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o2 = ((api.b8.KotlinJvmBinaryClass) o2).b();
                    o5 = ((api.c8.KotlinClassHeader) o2).c();
                    o6 = api.W7.LazyJavaPackageFragment$b$a.a;
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i5 = ((int[]) o6)[i5];
                    i6 = 1;
                    if (i5 == i6) { block = 6; continue; }
                case 3:
                    i2 = 2;
                    if (i5 == i2) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    ((api.java.util.Map) o0).put(o3, o3);
                    block = 1; continue;
                case 6:
                    o2 = ((api.c8.KotlinClassHeader) o2).e();
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o2 = api.r8.JvmClassName.d(o2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaPackageFragment$b) self).a();
        return o0;
    }
}
