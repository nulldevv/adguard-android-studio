package lowered.o2;

/** LowLevelSettingActions.kt (o2.O$r) */
public final class LowLevelSettingActions$r {
    /** LY0/c; */
    public Object e;

    /** <init>(LY0/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingActions$r) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/util/List;)Lo2/O$e; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o2.LowLevelSettingActions$r) self).e;
                    arg1 = ((api.Y0.ProtectionSettingsManager) o0).Y8(arg1);
                    o0 = api.o2.LowLevelSettingActions$r$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 9; continue; }
                case 1:
                    if (iA1 == i1) { block = 8; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.o2.LowLevelSettingActions$e.$allocate();
                    i0 = api.e.l.Lp;
                    ((api.o2.LowLevelSettingActions$e) arg1).$init(i0, o2, i1, o2);
                case 7:
                    o2 = arg1;
                    block = 10; continue;
                case 8:
                    o2 = api.o2.LowLevelSettingActions$e.$allocate();
                    iA1 = api.e.l.Np;
                    i0 = 0;
                    o0 = null;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = 65535;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    o0 = api.f7.q.p(o0);
                    ((api.o2.LowLevelSettingActions$e) o2).$init(iA1, o0);
                    block = 10; continue;
                case 9:
                    arg1 = api.o2.LowLevelSettingActions$e.$allocate();
                    i0 = api.e.l.Mp;
                    ((api.o2.LowLevelSettingActions$e) arg1).$init(i0, o2, i1, o2);
                    block = 7; continue;
                case 10:
                    return o2;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        arg1 = ((api.o2.LowLevelSettingActions$r) self).a(arg1);
        return arg1;
    }
}
