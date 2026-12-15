package lowered.I2;

/** QuickActionsViewModel.kt (I2.W$i) */
public final class QuickActionsViewModel$i {
    /** LI2/W$c; */
    public Object e;
    /** LI2/W; */
    public Object i;
    public int j;

    /** <init>(LI2/W$c;LI2/W;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.QuickActionsViewModel$i) self).e = arg1;
        ((api.I2.QuickActionsViewModel$i) self).i = arg2;
        ((api.I2.QuickActionsViewModel$i) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.QuickActionsViewModel$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).e;
                    o1 = api.I2.QuickActionsViewModel$i$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    switch (i0) {
                        case 1: block = 6; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 4; continue;
                        case 7: block = 3; continue;
                        case 8: block = 3; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                    }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).i;
                    o0 = api.I2.QuickActionsViewModel.g(o0);
                    i1 = ((api.I2.QuickActionsViewModel$i) self).j;
                    ((api.H.FirewallManager) o0).y8(i1);
                    block = 7; continue;
                case 3:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).i;
                    o0 = api.I2.QuickActionsViewModel.g(o0);
                    i1 = ((api.I2.QuickActionsViewModel$i) self).j;
                    o2 = api.java.lang.Boolean.FALSE;
                    o0 = ((api.H.FirewallManager) o0).e5(i1, o2);
                    ((api.m3.Future) o0).c();
                    block = 7; continue;
                case 4:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).i;
                    o0 = api.I2.QuickActionsViewModel.g(o0);
                    i1 = ((api.I2.QuickActionsViewModel$i) self).j;
                    o2 = api.java.lang.Boolean.TRUE;
                    o0 = ((api.H.FirewallManager) o0).e5(i1, o2);
                    ((api.m3.Future) o0).c();
                    block = 7; continue;
                case 5:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).i;
                    o0 = api.I2.QuickActionsViewModel.g(o0);
                    i1 = ((api.I2.QuickActionsViewModel$i) self).j;
                    o2 = api.java.lang.Boolean.FALSE;
                    o0 = ((api.H.FirewallManager) o0).U6(i1, o2);
                    ((api.m3.Future) o0).c();
                    block = 7; continue;
                case 6:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).i;
                    o0 = api.I2.QuickActionsViewModel.g(o0);
                    i1 = ((api.I2.QuickActionsViewModel$i) self).j;
                    o2 = api.java.lang.Boolean.TRUE;
                    o0 = ((api.H.FirewallManager) o0).U6(i1, o2);
                    ((api.m3.Future) o0).c();
                case 7:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).i;
                    o0 = api.I2.QuickActionsViewModel.i(o0);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = ((api.I2.QuickActionsViewModel$i) self).i;
                    o0 = api.I2.QuickActionsViewModel.g(o0);
                    o0 = ((api.H.FirewallManager) o0).F8();
                case 10:
                    o1 = ((api.I2.QuickActionsViewModel$i) self).i;
                    i2 = 0;
                    o2 = null;
                    api.I2.QuickActionsViewModel.m(o1, o0, i2);
                    return;
            }
        }
    }
}
