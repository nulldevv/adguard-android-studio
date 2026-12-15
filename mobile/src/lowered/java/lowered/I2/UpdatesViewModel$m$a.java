package lowered.I2;

/** UpdatesViewModel.kt (I2.d0$m$a) */
public final class UpdatesViewModel$m$a {
    /** LI2/d0; */
    public Object e;
    public long i;

    /** <init>(LI2/d0;J)V */
    public static void initialize(Object self, Object arg1, long arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.UpdatesViewModel$m$a) self).e = arg1;
        ((api.I2.UpdatesViewModel$m$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM3/d;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "updateState";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.C.ExtensionsManager$f ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.C.ExtensionsManager$e ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.I2.UpdatesViewModel$e$a.$allocate();
                    o0 = api.f7.L.h();
                    ((api.I2.UpdatesViewModel$e$a) arg1).$init(o0);
                    block = 9; continue;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.C.ExtensionsManager$e.class);
                    o0 = ((api.C.ExtensionsManager$e) arg1).a();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = ((api.java.util.Map) o0).containsValue(o1);
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.C.ExtensionsManager$e) arg1).a();
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = api.I2.UpdatesViewModel$e$a.$allocate();
                    arg1 = ((api.C.ExtensionsManager$e) arg1).a();
                    ((api.I2.UpdatesViewModel$e$a) o0).$init(arg1);
                case 7:
                    arg1 = o0;
                    block = 9; continue;
                case 8:
                    o0 = api.I2.UpdatesViewModel$e$d.$allocate();
                    arg1 = ((api.C.ExtensionsManager$e) arg1).a();
                    ((api.I2.UpdatesViewModel$e$d) o0).$init(arg1);
                    block = 7; continue;
                case 9:
                    o0 = ((api.I2.UpdatesViewModel$m$a) self).e;
                    l1 = ((api.I2.UpdatesViewModel$m$a) self).i;
                    o3 = api.I2.UpdatesViewModel.e(o0);
                    o4 = api.I2.UpdatesViewModel$m$a$a.$allocate();
                    o5 = ((api.I2.UpdatesViewModel$m$a) self).e;
                    ((api.I2.UpdatesViewModel$m$a$a) o4).$init(o5, arg1);
                    api.I2.UpdatesViewModel.l(o0, l1, o3, o4);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.M3.UpdateState.class);
        ((api.I2.UpdatesViewModel$m$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
