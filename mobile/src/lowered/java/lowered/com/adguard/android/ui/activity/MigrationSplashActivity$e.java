package lowered.com.adguard.android.ui.activity;

/** MigrationSplashActivity.kt (com.adguard.android.ui.activity.MigrationSplashActivity$e) */
public final class MigrationSplashActivity$e {
    /** Lcom/adguard/android/ui/activity/MigrationSplashActivity; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o2);
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.u(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i2 = api.e.e.X;
                    ((api.android.widget.ImageView) arg1).setImageResource(i2);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.A(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    i3 = api.e.l.Uf;
                    o2 = ((api.android.content.Context) o2).getString(i3);
                    ((api.android.widget.TextView) arg1).setText(o2);
                case 5:
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.z(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    i3 = api.e.l.Tf;
                    o2 = ((api.android.content.Context) o2).getString(i3);
                    ((api.android.widget.TextView) arg1).setText(o2);
                case 8:
                    o3 = api.h5.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.x(arg1);
                    o4 = new api.android.view.View[i1];
                    ((Object[]) o4)[i0] = arg1;
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    arg1 = api.com.adguard.android.ui.activity.MigrationSplashActivity.w(arg1);
                    o6 = new api.android.view.View[i1];
                    ((Object[]) o6)[i0] = arg1;
                    o8 = api.com.adguard.android.ui.activity.MigrationSplashActivity$e$a.$allocate();
                    arg1 = ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e) self).e;
                    ((api.com.adguard.android.ui.activity.MigrationSplashActivity$e$a) o8).$init(arg1);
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
