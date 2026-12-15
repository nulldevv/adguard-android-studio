package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** ActivityExtensions.kt (com.adguard.mobile.multikit.common.ui.extension.a) */
public final class ActivityExtensions {

    /** a(Landroid/app/Activity;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    o1 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.c(o0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    o2 = "uimode";
                    o0 = ((api.android.content.Context) o0).getSystemService(o2);
                    i2 = (o0 instanceof api.android.app.UiModeManager ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.app.UiModeManager.class);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    i0 = ((api.android.app.UiModeManager) o0).getCurrentModeType();
                    if (i0 != 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) o0).orientation;
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    iA0 = 2;
                    if (i0 == iA0) { block = 12; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    o0 = ((api.android.app.Activity) arg1).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    i0 = ((api.android.view.View) o0).getWidth();
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    arg1 = ((api.android.view.Window) arg1).getDecorView();
                    iA0 = ((api.android.view.View) arg1).getHeight();
                    if (i0 <= iA0) { block = 10; continue; }
                case 12:
                    return i1;
            }
        }
    }

    /** b(Landroid/app/Activity;Ljava/lang/String;[ILkotlin/jvm/functions/Function1;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "manifestPermission";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "grantResults";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "processPermissionRequestResult";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    iA2 = ((int[]) arg3)[i1];
                    if (iA2 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.z3.RequestResult.Granted;
                    block = 9; continue;
                case 6:
                    iA0 = api.androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(arg1, arg2);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.z3.RequestResult.Denied;
                    block = 9; continue;
                case 8:
                    arg1 = api.z3.RequestResult.DeniedForever;
                case 9:
                    ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    return;
            }
        }
    }
}
