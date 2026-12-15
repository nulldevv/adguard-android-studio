package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$h$b$a) */
public final class HomeFragment$h$b$a {
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    public boolean j;
    /** Lcom/adguard/android/ui/fragment/HomeFragment$h; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Ljava/util/List;ZLcom/adguard/android/ui/fragment/HomeFragment$h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    ((api.I2.HomeViewModel) o0).y0(o2);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.K(o0);
                    i1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).j;
                    ((api.I2.HomeViewModel) o0).z0(i1);
                    o2 = api.h5.Animation.a;
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).k;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$h.e(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).k;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$h.j(o1);
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).k;
                    o3 = api.com.adguard.android.ui.fragment.HomeFragment$h.f(o3);
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).k;
                    o4 = api.com.adguard.android.ui.fragment.HomeFragment$h.g(o4);
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).k;
                    o5 = api.com.adguard.android.ui.fragment.HomeFragment$h.i(o5);
                    o6 = ((api.com.adguard.android.ui.fragment.HomeFragment$h$b$a) self).k;
                    o6 = api.com.adguard.android.ui.fragment.HomeFragment$h.h(o6);
                    i7 = 6;
                    o7 = new api.android.view.View[i7];
                    i8 = 0;
                    o8 = null;
                    ((Object[]) o7)[i8] = o0;
                    i0 = 1;
                    ((Object[]) o7)[i0] = o1;
                    i0 = 2;
                    ((Object[]) o7)[i0] = o3;
                    i0 = 3;
                    ((Object[]) o7)[i0] = o4;
                    i0 = 4;
                    ((Object[]) o7)[i0] = o5;
                    i0 = 5;
                    ((Object[]) o7)[i0] = o6;
                    i8 = 14;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    l5 = 0L;
                    i0 = 0;
                    o0 = null;
                    o3 = o7;
                    o7 = o0;
                    api.h5.Animation.l(o2, o3, i4, l5, o7, i8, o9);
                    return;
            }
        }
    }
}
