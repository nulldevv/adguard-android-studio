package lowered.L6;

/** KPackageImpl.kt (L6.t$a$d) */
public final class KPackageImpl$a$d {
    /** LL6/t$a; */
    public Object e;
    /** LL6/t; */
    public Object i;

    /** <init>(LL6/t$a;LL6/t;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.L6.KPackageImpl$a$d) self).e = arg1;
        ((api.L6.KPackageImpl$a$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/lang/Class; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KPackageImpl$a$d) self).e;
                    o0 = api.L6.KPackageImpl$a.b(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.W6.ReflectKotlinClass$f) o0).b();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.k7.KotlinClassHeader) o0).e();
                    o2 = o0;
                    block = 4; continue;
                case 3:
                    o2 = o1;
                case 4:
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.java.lang.CharSequence) o2).length();
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.L6.KPackageImpl$a$d) self).i;
                    o0 = ((api.L6.KPackageImpl) o0).i();
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 47;
                    i4 = 46;
                    i5 = 0;
                    o5 = null;
                    o1 = api.V7.o.D(o2, i3, i4, i5, i6, o7);
                    o1 = ((api.java.lang.ClassLoader) o0).loadClass(o1);
                case 7:
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPackageImpl$a$d) self).a();
        return o0;
    }
}
