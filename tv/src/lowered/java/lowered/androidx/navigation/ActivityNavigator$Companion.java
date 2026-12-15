package lowered.androidx.navigation;

/** ActivityNavigator.kt (androidx.navigation.ActivityNavigator$Companion) */
public final class ActivityNavigator$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.ActivityNavigator$Companion) self).$init();
        return;
    }

    /** applyPopAnimationsToPendingTransition(Landroid/app/Activity;)V */
    public static void applyPopAnimationsToPendingTransition(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
                    o0 = ((api.android.app.Activity) activity).getIntent();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = "android-support-navigation:ActivityNavigator:popEnterAnim";
                    i2 = -1;
                    i1 = ((api.android.content.Intent) o0).getIntExtra(o1, i2);
                    o3 = "android-support-navigation:ActivityNavigator:popExitAnim";
                    i0 = ((api.android.content.Intent) o0).getIntExtra(o3, i2);
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    if (i0 == i2) { block = 11; continue; }
                case 4:
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = i3;
                case 7:
                    if (i0 == i2) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i3;
                case 10:
                    ((api.android.app.Activity) activity).overridePendingTransition(i1, i0);
                case 11:
                    return;
            }
        }
    }
}
