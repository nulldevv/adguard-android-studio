package lowered.I2;

/** FirewallAppRulesViewModel.kt (I2.B$j) */
public final class FirewallAppRulesViewModel$j {
    /** LI2/B; */
    public Object e;

    /** <init>(LI2/B;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.FirewallAppRulesViewModel$j) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.FirewallAppRulesViewModel$j) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.FirewallAppRulesViewModel$j) self).e;
                    o0 = api.I2.FirewallAppRulesViewModel.c(o0);
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.FirewallAppRulesViewModel$f.class);
                    o0 = ((api.I2.FirewallAppRulesViewModel$f) o0).getAppGroups();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I2.FirewallAppRulesViewModel$c.class);
                    i3 = ((api.I2.FirewallAppRulesViewModel$c) o3).c();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.I2.FirewallAppRulesViewModel$c.class);
                    i2 = ((api.I2.FirewallAppRulesViewModel$c) o2).d();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 7:
                    o0 = api.f7.q.d1(o0);
                    o1 = ((api.I2.FirewallAppRulesViewModel$j) self).e;
                    o1 = api.I2.FirewallAppRulesViewModel.c(o1);
                    o2 = ((api.I2.FirewallAppRulesViewModel$j) self).e;
                    o2 = api.I2.FirewallAppRulesViewModel.c(o2);
                    o2 = ((api.C5.Holder) o2).a();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I2.FirewallAppRulesViewModel$f.class);
                    o5 = api.f7.q.m();
                    o6 = api.f7.q.m();
                    i11 = 121;
                    i12 = 0;
                    o12 = null;
                    i4 = 0;
                    o4 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o2 = api.I2.FirewallAppRulesViewModel$f.b(o3, i4, o5, o6, i7, i8, o9, o10, i11, o12);
                    ((api.C5.Holder) o1).b(o2);
                    o1 = ((api.I2.FirewallAppRulesViewModel$j) self).e;
                    o1 = ((api.I2.FirewallAppRulesViewModel) o1).getAppsLiveData();
                    o2 = ((api.I2.FirewallAppRulesViewModel$j) self).e;
                    o2 = api.I2.FirewallAppRulesViewModel.c(o2);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    o1 = ((api.I2.FirewallAppRulesViewModel$j) self).e;
                    api.I2.FirewallAppRulesViewModel.g(o1, o0);
                    return;
            }
        }
    }
}
