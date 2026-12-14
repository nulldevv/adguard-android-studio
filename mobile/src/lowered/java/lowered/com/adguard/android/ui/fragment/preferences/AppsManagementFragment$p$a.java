package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a */
public final class AppsManagementFragment$p$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a) self).invoke(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o19 = null;
        int i5 = 0, i6 = 0, i7 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.p.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a) o0).e;
                    o2 = ((api.C5.b) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.I2.k$e.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.I2.k$e) o2).a();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a) o0).i;
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i7 = api.f7.q.x(o3, i6);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o7 = bridge.Runtime.cast(o7, api.I2.k$c.class);
                    o7 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.J(o4, o7);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 3; continue;
                case 5:
                    o3 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a$a) o3).$init();
                    o3 = api.f7.q.S0(o5, o3);
                    ((api.java.util.List) o1).addAll(o3);
                    o2 = ((api.I2.k$e) o2).b();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a) o0).i;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o2, i6);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 12; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.I2.k$d.class);
                    o6 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a.$allocate();
                    o7 = ((api.I2.k$d) o5).b();
                    o9 = ((api.h.d$d) o7).a();
                    o7 = ((api.I2.k$d) o5).b();
                    o10 = ((api.h.d$d) o7).b();
                    o7 = ((api.I2.k$d) o5).b();
                    i11 = ((api.h.d$d) o7).c();
                    o12 = api.C5.a.$allocate();
                    i7 = ((api.I2.k$d) o5).c();
                    o7 = api.java.lang.Boolean.valueOf(i7);
                    ((api.C5.a) o12).$init(o7);
                    o13 = ((api.I2.k$d) o5).f();
                    i14 = ((api.I2.k$d) o5).h();
                    i15 = ((api.I2.k$d) o5).a();
                    i16 = ((api.I2.k$d) o5).e();
                    i17 = ((api.I2.k$d) o5).g();
                    i18 = ((api.I2.k$d) o5).d();
                    i5 = ((api.I2.k$d) o5).h();
                    if (i5 != 0) { block = 10; continue; }
                case 8:
                    i5 = api.e.l.jj;
                    o5 = api.java.lang.Integer.valueOf(i5);
                case 9:
                    o19 = o5;
                    block = 11; continue;
                case 10:
                    i5 = 0;
                    o5 = null;
                    block = 9; continue;
                case 11:
                    o7 = o6;
                    o8 = o3;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a) o7).$init(o8, o9, o10, i11, o12, o13, i14, i15, i16, i17, i18, o19);
                    ((api.java.util.Collection) o4).add(o6);
                    block = 6; continue;
                case 12:
                    o2 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a$b) o2).$init();
                    o2 = api.f7.q.S0(o4, o2);
                    ((api.java.util.List) o1).addAll(o2);
                    return;
            }
        }
    }
}
