package lowered.Z4;

/** Z4.d$c */
public final class d$c {
    /** LZ4/d; */
    public Object e;
    public int i;
    /** Ljava/lang/Integer; */
    public Object j;

    /** <init>(LZ4/d;ILjava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.Z4.d$c) self).e = arg1;
        ((api.Z4.d$c) self).i = arg2;
        ((api.Z4.d$c) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.Z4.d$c) self).e;
                    arg1 = ((api.Z4.l) arg1).K();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.Z4.d$c) self).e;
                    o0 = ((api.Z4.d) o0).a0();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.u4.b) o0).e(arg1);
                case 3:
                    arg1 = ((api.Z4.d$c) self).e;
                    arg1 = ((api.Z4.d) arg1).Y();
                    arg1 = ((api.com.google.android.material.navigation.NavigationBarView) arg1).getMenu();
                    i0 = ((api.Z4.d$c) self).i;
                    arg1 = ((api.android.view.Menu) arg1).findItem(i0);
                    if (arg1 == null) { block = 17; continue; }
                case 4:
                    iA1 = ((api.Z4.d$c) self).i;
                    o0 = ((api.Z4.d$c) self).j;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (iA1 != i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.Z4.d$c) self).e;
                    arg1 = ((api.Z4.d) arg1).Y();
                    i0 = ((api.Z4.d$c) self).i;
                    ((api.com.google.android.material.navigation.NavigationBarView) arg1).setSelectedItemId(i0);
                    block = 17; continue;
                case 8:
                    arg1 = ((api.Z4.d$c) self).e;
                    arg1 = ((api.Z4.l) arg1).K();
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.Z4.d$c) self).j;
                    o1 = ((api.Z4.d$c) self).e;
                    o1 = ((api.Z4.d) o1).Y();
                    o1 = api.W4.h.a(o1);
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.k.b(arg1, o0, o1);
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                case 11:
                    o0 = ((api.Z4.d$c) self).e;
                    o0 = ((api.Z4.d) o0).Y();
                    o0 = ((api.com.google.android.material.navigation.NavigationBarView) o0).getMenu();
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    block = 14; continue;
                case 13:
                    iA1 = ((api.Z4.d$c) self).i;
                case 14:
                    arg1 = ((api.android.view.Menu) o0).findItem(iA1);
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = 1;
                    ((api.android.view.MenuItem) arg1).setChecked(i0);
                case 17:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.bottomnavigation.BottomNavigationView.class);
        ((api.Z4.d$c) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
