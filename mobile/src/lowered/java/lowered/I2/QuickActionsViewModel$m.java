package lowered.I2;

/** QuickActionsViewModel.kt (I2.W$m) */
public final class QuickActionsViewModel$m {
    /** LI2/W; */
    public Object e;

    /** <init>(LI2/W;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.QuickActionsViewModel$m) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.QuickActionsViewModel$m) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o1 = api.I2.QuickActionsViewModel.f(o1);
                    o1 = ((api.C5.OptionalHolder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.QuickActionsViewModel$e.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o2 = api.I2.QuickActionsViewModel.k(o2);
                    o2 = ((api.C5.OptionalHolder) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.QuickActionsViewModel$e.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o4 = api.I2.QuickActionsViewModel.g(o3);
                    o4 = ((api.H.FirewallManager) o4).F8();
                    o7 = api.I2.QuickActionsViewModel.c(o3, o4);
                    o3 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o4 = api.I2.QuickActionsViewModel.e(o3);
                    o3 = api.I2.QuickActionsViewModel.d(o3, o7, o4);
                    o4 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o4 = api.I2.QuickActionsViewModel.j(o4);
                    i14 = ((api.Q0.ProcessManager) o4).b();
                    o4 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o4 = api.I2.QuickActionsViewModel.g(o4);
                    i4 = ((api.H.FirewallManager) o4).G2();
                    o5 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o5 = api.I2.QuickActionsViewModel.g(o5);
                    i13 = ((api.H.FirewallManager) o5).Y2();
                    if (i14 == 0) { block = 8; continue; }
                case 5:
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    if (i13 == 0) { block = 8; continue; }
                case 7:
                    i5 = 1;
                    block = 9; continue;
                case 8:
                    i5 = 0;
                    o5 = null;
                case 9:
                    o15 = api.X4.ViewColorStrategyExtensions.j(i5);
                    o5 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o5 = api.I2.QuickActionsViewModel.h(o5);
                    o6 = "quick_actions_view_model";
                    o16 = ((api.D1.Links) o5).m(o6);
                    i3 = ((api.java.util.List) o3).size();
                    o5 = ((api.I2.QuickActionsViewModel$e) o1).a();
                    i5 = ((api.java.util.List) o5).size();
                    i3 = i3 - i5;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i5 = ((api.java.lang.Number) o3).intValue();
                    if (i5 <= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i3 = 0;
                    o3 = null;
                case 12:
                    o5 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o12 = api.I2.QuickActionsViewModel.k(o5);
                    o11 = api.I2.QuickActionsViewModel$e.$allocate();
                    if (o3 == null) { block = 15; continue; }
                case 13:
                    i2 = ((api.java.lang.Integer) o3).intValue();
                case 14:
                    i8 = i2;
                    block = 16; continue;
                case 15:
                    i2 = ((api.I2.QuickActionsViewModel$e) o2).e();
                    block = 14; continue;
                case 16:
                    o5 = o11;
                    o6 = o15;
                    i9 = i4;
                    i10 = i13;
                    o2 = o11;
                    i11 = i14;
                    i17 = i13;
                    o13 = o12;
                    o12 = o16;
                    ((api.I2.QuickActionsViewModel$e) o5).$init(o6, o7, i8, i9, i10, i11, o12);
                    ((api.C5.OptionalHolder) o13).e(o2);
                    o2 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    api.I2.QuickActionsViewModel.n(o2, i14);
                    if (o3 != null) { block = 18; continue; }
                case 17:
                    o2 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o2 = api.I2.QuickActionsViewModel.f(o2);
                    o3 = api.I2.QuickActionsViewModel$e.$allocate();
                    o10 = ((api.I2.QuickActionsViewModel$e) o1).a();
                    i11 = ((api.I2.QuickActionsViewModel$e) o1).e();
                    o8 = o3;
                    o9 = o15;
                    i12 = i4;
                    i13 = i17;
                    o15 = o16;
                    ((api.I2.QuickActionsViewModel$e) o8).$init(o9, o10, i11, i12, i13, i14, o15);
                    ((api.C5.OptionalHolder) o2).e(o3);
                    return;
                case 18:
                    o2 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o2 = api.I2.QuickActionsViewModel.f(o2);
                    o5 = api.I2.QuickActionsViewModel$e.$allocate();
                    o10 = ((api.I2.QuickActionsViewModel$e) o1).a();
                    i11 = ((api.java.lang.Integer) o3).intValue();
                    o8 = o5;
                    o9 = o15;
                    i12 = i4;
                    i13 = i17;
                    o15 = o16;
                    ((api.I2.QuickActionsViewModel$e) o8).$init(o9, o10, i11, i12, i13, i14, o15);
                    ((api.C5.OptionalHolder) o2).e(o5);
                    o1 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o1 = ((api.I2.QuickActionsViewModel) o1).getLiveData();
                    o2 = ((api.I2.QuickActionsViewModel$m) o0).e;
                    o2 = api.I2.QuickActionsViewModel.f(o2);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }
}
