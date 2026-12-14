package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c */
public final class ExtensionsFragment$o$b$a$c {
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object e;
    /** Lkotlin/jvm/internal/E; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/E;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$undo";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.o2.D0 ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.D0.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 11; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c) self).i;
                    arg1 = ((api.o2.D0) arg1).b();
                    arg1 = ((api.o2.y0) arg1).e();
                    i3 = (arg1 instanceof api.o2.A0$a ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.A0$a.class);
                    block = 7; continue;
                case 6:
                    arg1 = o1;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.o2.A0$a) arg1).a();
                case 9:
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.J(o0);
                    arg1 = api.kotlin.jvm.internal.M.d(arg1);
                    arg1 = ((api.java.util.Map) arg1).remove(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.C.a.class);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(o0);
                    i2 = ((api.kotlin.jvm.internal.E) o2).e;
                    ((api.I2.w) o1).t(arg1, i2);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.M(o0);
                    ((api.I2.p) arg1).f();
                case 11:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
