package lowered.com.adguard.android.ui.activity;

/** HttpsCaActivationActivity.kt (com.adguard.android.ui.activity.HttpsCaActivationActivity$a) */
public final class HttpsCaActivationActivity$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a) self).$init();
        return;
    }

    /** c(Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;Landroid/app/Activity;ZLJ/q;ILjava/lang/Object;)V */
    public static void c(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA3 = 0;
                    arg4 = null;
                case 4:
                    ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a) arg1).a(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** d(Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;Landroidx/fragment/app/Fragment;ZLJ/q;ILjava/lang/Object;)V */
    public static void d(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA3 = 0;
                    arg4 = null;
                case 4:
                    ((api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a) arg1).b(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Landroid/app/Activity;ZLJ/q;)V */
    public static void a(Object self, Object activity, int curtailed, Object certificateType) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = api.android.content.Intent.$allocate();
        o1 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity.class;
        ((api.android.content.Intent) o0).$init(activity, o1);
        o1 = "curtailed";
        ((api.android.content.Intent) o0).putExtra$2(o1, curtailed);
        oA2 = "cert_type";
        ((api.android.content.Intent) o0).putExtra(oA2, certificateType);
        curtailed = 123;
        ((api.android.app.Activity) activity).startActivityForResult(o0, curtailed);
        return;
    }

    /** b(Landroidx/fragment/app/Fragment;ZLJ/q;)V */
    public static void b(Object self, Object fragment, int curtailed, Object certificateType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, o0);
        o0 = api.android.content.Intent.$allocate();
        o1 = ((api.androidx.fragment.app.Fragment) fragment).getActivity();
        o2 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity.class;
        ((api.android.content.Intent) o0).$init(o1, o2);
        o1 = "curtailed";
        ((api.android.content.Intent) o0).putExtra$2(o1, curtailed);
        oA2 = ((api.java.lang.Object) fragment).$getClass();
        o1 = api.com.adguard.android.ui.fragment.HomeFragment.class;
        curtailed = api.kotlin.jvm.internal.Intrinsics.b(oA2, o1);
        o1 = "started_from_main";
        ((api.android.content.Intent) o0).putExtra$2(o1, curtailed);
        oA2 = "cert_type";
        ((api.android.content.Intent) o0).putExtra(oA2, certificateType);
        curtailed = 123;
        ((api.androidx.fragment.app.Fragment) fragment).startActivityForResult(o0, curtailed);
        return;
    }
}
