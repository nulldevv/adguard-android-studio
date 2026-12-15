package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) */
public final class AppsManagementFragment$h {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ZZZZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).i;
                    i1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.F(o1, arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    api.p5.FirstBottomImage$a.a(o0, i1, i2, i3, o4);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).i;
                    i5 = 1;
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).j;
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    i6 = i5;
                    block = 4; continue;
                case 3:
                    i6 = i2;
                case 4:
                    i1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.E(o1, i6);
                    api.p5.SecondBottomImage$a.a(o0, i1, i2, i3, o4);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).i;
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).k;
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    i6 = i5;
                    block = 8; continue;
                case 7:
                    i6 = i2;
                case 8:
                    i1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.H(o1, i6);
                    api.p5.ThirdBottomImage$a.a(o0, i1, i2, i3, o4);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).i;
                    if (arg1 == 0) { block = 11; continue; }
                case 9:
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).l;
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    i6 = i5;
                    block = 12; continue;
                case 11:
                    i6 = i2;
                case 12:
                    i1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.I(o1, i6);
                    api.p5.FourthBottomImage$a.a(o0, i1, i2, i3, o4);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).i;
                    if (arg1 == 0) { block = 15; continue; }
                case 13:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).m;
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i5 = i2;
                case 16:
                    arg1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.G(o1, i5);
                    api.p5.FifthBottomImage$a.a(o0, arg1, i2, i3, o4);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
