package lowered.v2;

/** RelatedToCreateShorcutXiaomiExtensions.kt (v2.q) */
public final class RelatedToCreateShorcutXiaomiExtensions {

    /** a(Landroid/app/Activity;)V */
    public static void a(Object arg1) throws Throwable {
        api.v2.RelatedToCreateShorcutXiaomiExtensions.d(arg1);
        return;
    }

    /** b(Landroid/app/Activity;ILt7/a;)Lkotlin/jvm/functions/Function1; */
    public static Object b(Object activity, int nextScene, Object doNotShowAgainAction) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "doNotShowAgainAction";
        api.kotlin.jvm.internal.Intrinsics.g(doNotShowAgainAction, o0);
        o0 = api.v2.RelatedToCreateShorcutXiaomiExtensions$a.$allocate();
        ((api.v2.RelatedToCreateShorcutXiaomiExtensions$a) o0).$init(activity, nextScene, doNotShowAgainAction);
        return o0;
    }

    /** c(Lv2/w;Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)Ly4/d; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "sourceView";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = "doNotShowAgainAction";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg1);
        arg1 = "onDismissAction";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg1);
        arg1 = api.y4.DialogThemeStrategy.FollowParent;
        o0 = api.v2.RelatedToCreateShorcutXiaomiExtensions$b.$allocate();
        ((api.v2.RelatedToCreateShorcutXiaomiExtensions$b) o0).$init(arg2, arg5, arg4);
        arg4 = "Create shortcut Xiaomi dialog";
        arg1 = api.C4.DefaultDialogPackager$c.a(arg2, arg4, arg1, arg3, o0);
        return arg1;
    }

    /** d(Landroid/app/Activity;)V */
    public static void d(Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extra_pkgname";
                    o1 = "com.miui.securitycenter";
                    o2 = "miui.intent.action.APP_PERM_EDITOR";
                case 1:
                    try {
                        o3 = api.android.content.Intent.$allocate();
                        ((api.android.content.Intent) o3).$init(o2);
                        o4 = "com.miui.permcenter.permissions.AppPermissionsEditorActivity";
                        ((api.android.content.Intent) o3).setClassName(o1, o4);
                        o4 = ((api.android.content.Context) activity).getPackageName();
                        ((api.android.content.Intent) o3).putExtra$2(o0, o4);
                        ((api.android.app.Activity) activity).startActivity(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    try {
                        o3 = api.android.content.Intent.$allocate();
                        ((api.android.content.Intent) o3).$init(o2);
                        o2 = "com.miui.permcenter.permissions.PermissionsEditorActivity";
                        ((api.android.content.Intent) o3).setClassName(o1, o2);
                        o1 = ((api.android.content.Context) activity).getPackageName();
                        ((api.android.content.Intent) o3).putExtra$2(o0, o1);
                        ((api.android.app.Activity) activity).startActivity(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return;
                case 5:
                    o0 = api.g5.Navigation.a;
                    ((api.g5.Navigation) o0).z(activity);
                    return;
            }
        }
    }
}
