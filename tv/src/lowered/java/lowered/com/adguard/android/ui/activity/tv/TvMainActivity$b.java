package lowered.com.adguard.android.ui.activity.tv;

/** TvMainActivity.kt (com.adguard.android.ui.activity.tv.TvMainActivity$b) */
public final class TvMainActivity$b {
    /** Lcom/adguard/android/ui/activity/tv/TvMainActivity; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity$b) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.activity.tv.TvMainActivity$b) self).e;
                    arg1 = api.com.adguard.android.ui.activity.tv.TvMainActivity.N(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = api.e.e.W1;
                    ((api.androidx.navigation.NavController) arg1).navigate(i0);
                case 2:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.com.adguard.android.ui.activity.tv.TvMainActivity$b) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
