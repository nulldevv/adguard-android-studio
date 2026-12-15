package lowered.I7;

/** JvmBuiltInsCustomizer.kt (I7.i$i) */
public final class JvmBuiltInsCustomizer$i {
    public String a;
    /** Lkotlin/jvm/internal/G; */
    public Object b;

    /** <init>(Ljava/lang/String;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.I7.JvmBuiltInsCustomizer$i) self).a = arg1;
        ((api.I7.JvmBuiltInsCustomizer$i) self).b = arg2;
        ((api.K8.DFS$b) self).$init();
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.JvmBuiltInsCustomizer$i) self).e();
        return o0;
    }

    /** c(Ljava/lang/Object;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
        iA1 = ((api.I7.JvmBuiltInsCustomizer$i) self).d(arg1);
        return iA1;
    }

    /** d(LJ7/e;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "javaClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.b8.SignatureBuildingComponents.a;
                    o1 = ((api.I7.JvmBuiltInsCustomizer$i) self).a;
                    arg1 = api.b8.x.a(o0, arg1, o1);
                    o0 = api.I7.JvmBuiltInsSignatures.a;
                    o1 = ((api.I7.JvmBuiltInsSignatures) o0).f();
                    i1 = ((api.java.util.Set) o1).contains(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I7.JvmBuiltInsCustomizer$i) self).b;
                    o0 = api.I7.JvmBuiltInsCustomizer$a$i$a.HIDDEN;
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
                    block = 8; continue;
                case 2:
                    o1 = ((api.I7.JvmBuiltInsSignatures) o0).i();
                    i1 = ((api.java.util.Set) o1).contains(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.I7.JvmBuiltInsCustomizer$i) self).b;
                    o0 = api.I7.JvmBuiltInsCustomizer$a$i$a.VISIBLE;
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
                    block = 8; continue;
                case 4:
                    o1 = ((api.I7.JvmBuiltInsSignatures) o0).c();
                    i1 = ((api.java.util.Set) o1).contains(arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.I7.JvmBuiltInsCustomizer$i) self).b;
                    o0 = api.I7.JvmBuiltInsCustomizer$a$i$a.DEPRECATED_LIST_METHODS;
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
                    block = 8; continue;
                case 6:
                    o0 = ((api.I7.JvmBuiltInsSignatures) o0).d();
                    iA1 = ((api.java.util.Set) o0).contains(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.I7.JvmBuiltInsCustomizer$i) self).b;
                    o0 = api.I7.JvmBuiltInsCustomizer$a$i$a.DROP;
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = o0;
                case 8:
                    arg1 = ((api.I7.JvmBuiltInsCustomizer$i) self).b;
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                case 11:
                    return iA1;
            }
        }
    }

    /** e()LI7/i$a; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.JvmBuiltInsCustomizer$i) self).b;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.I7.JvmBuiltInsCustomizer$a$i$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.I7.JvmBuiltInsCustomizer$a$i$a.NOT_CONSIDERED;
                case 2:
                    return o0;
            }
        }
    }
}
