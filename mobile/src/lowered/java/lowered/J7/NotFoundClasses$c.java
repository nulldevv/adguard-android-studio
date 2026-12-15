package lowered.J7;

/** NotFoundClasses.kt (J7.K$c) */
public final class NotFoundClasses$c {
    /** LJ7/K; */
    public Object e;

    /** <init>(LJ7/K;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.J7.NotFoundClasses$c) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LJ7/K$a;)LJ7/e; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<name for destructuring parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.NotFoundClasses$a) arg1).a();
                    arg1 = ((api.J7.NotFoundClasses$a) arg1).b();
                    i1 = ((api.i8.ClassId) o0).k();
                    if (i1 != 0) { block = 10; continue; }
                case 1:
                    o1 = ((api.i8.ClassId) o0).g();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.J7.NotFoundClasses$c) self).e;
                    i3 = 1;
                    o3 = api.f7.q.d0(arg1, i3);
                    o1 = ((api.J7.NotFoundClasses) o2).d(o1, o3);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o4 = o1;
                    block = 5; continue;
                case 4:
                    o1 = ((api.J7.NotFoundClasses$c) self).e;
                    o1 = api.J7.NotFoundClasses.b(o1);
                    o2 = ((api.i8.ClassId) o0).h();
                    o3 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassOrPackageFragmentDescriptor.class);
                    block = 3; continue;
                case 5:
                    i6 = ((api.i8.ClassId) o0).l();
                    o1 = api.J7.NotFoundClasses$b.$allocate();
                    o2 = ((api.J7.NotFoundClasses$c) self).e;
                    o3 = api.J7.NotFoundClasses.c(o2);
                    o5 = ((api.i8.ClassId) o0).j();
                    o0 = "getShortClassName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    arg1 = api.f7.q.n0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 7:
                    i7 = iA1;
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 9:
                    o2 = o1;
                    ((api.J7.NotFoundClasses$b) o2).$init(o3, o4, o5, i6, i7);
                    return o1;
                case 10:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unresolved local class: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J7.NotFoundClasses$a.class);
        arg1 = ((api.J7.NotFoundClasses$c) self).a(arg1);
        return arg1;
    }
}
