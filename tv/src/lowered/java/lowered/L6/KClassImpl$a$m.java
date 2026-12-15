package lowered.L6;

/** KClassImpl.kt (L6.k$a$m) */
public final class KClassImpl$a$m {
    /** LL6/k$a; */
    public Object e;
    /** LL6/k; */
    public Object i;

    /** <init>(LL6/k$a;LL6/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.L6.KClassImpl$a$m) self).e = arg1;
        ((api.L6.KClassImpl$a$m) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KClassImpl$a$m) self).e;
                    o0 = ((api.L6.KClassImpl$a) o0).n();
                    o1 = ((api.R6.ClassDescriptor) o0).j();
                    o2 = api.R6.ClassKind.OBJECT;
                    i3 = 0;
                    o3 = null;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    i1 = ((api.R6.ClassDescriptor) o0).v();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = api.O6.CompanionObjectMapping.a;
                    i1 = api.O6.CompanionObjectMappingUtils.a(o1, o0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.L6.KClassImpl$a$m) self).i;
                    o1 = ((api.L6.KClassImpl) o1).getJClass();
                    o1 = ((api.java.lang.Class) o1).getEnclosingClass();
                    o0 = ((api.R6.Named) o0).getName();
                    o0 = ((api.q7.Name) o0).e();
                    o0 = ((api.java.lang.Class) o1).getDeclaredField(o0);
                    block = 6; continue;
                case 5:
                    o0 = ((api.L6.KClassImpl$a$m) self).i;
                    o0 = ((api.L6.KClassImpl) o0).getJClass();
                    o1 = "INSTANCE";
                    o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                case 6:
                    o0 = ((api.java.lang.reflect.Field) o0).get(o3);
                    o1 = "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    return o0;
            }
        }
    }
}
