package lowered.com.adguard.android.ui.activity;

/** MigrationSplashActivity.kt (com.adguard.android.ui.activity.MigrationSplashActivity$c) */
public final class MigrationSplashActivity$c {
    /** Lcom/adguard/android/ui/activity/MigrationSplashActivity; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    o2 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o2);
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.u(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i2 = api.e.e.V;
                    ((api.android.widget.ImageView) arg1).setImageResource(i2);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.A(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    i3 = api.e.l.Qf;
                    o2 = ((api.android.content.Context) o2).getString(i3);
                    ((api.android.widget.TextView) arg1).setText(o2);
                case 5:
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    i2 = api.e.b.E;
                    iA1 = api.y3.ColorExtensions.a(arg1, i2);
                    arg1 = api.y3.ColorExtensions.c(iA1, i1);
                    o2 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    o2 = api.com.adguard.android.ui.activity.MigrationSplashActivity.z(o2);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    o3 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    i4 = api.e.l.Pf;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    block = 10; continue;
                case 9:
                    arg1 = api.java.util.Arrays.copyOf(arg1, i0);
                    arg1 = ((api.android.content.Context) o3).getString(i4, arg1);
                    i3 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i3);
                case 10:
                    ((api.android.widget.TextView) o2).setText(arg1);
                case 11:
                    o3 = api.h5.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.x(arg1);
                    o4 = new api.android.view.View[i0];
                    ((Object[]) o4)[i1] = arg1;
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.w(arg1);
                    o6 = new api.android.view.View[i0];
                    ((Object[]) o6)[i1] = arg1;
                    o8 = api.com.adguard.android.ui.activity.MigrationSplashActivity$c$a.$allocate();
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c) self).e;
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity$c$a) o8).$init(arg1);
                    i9 = 10;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    api.h5.Animation.r(o3, o4, i5, o6, i7, o8, i9, o10);
                    return;
            }
        }
    }
}
