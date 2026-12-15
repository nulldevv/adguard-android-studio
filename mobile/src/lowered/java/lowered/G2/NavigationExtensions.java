package lowered.G2;

/** NavigationExtensions.kt (G2.d) */
public final class NavigationExtensions {

    /** a(Landroid/content/Context;)Landroid/content/Intent; */
    public static Object a(Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ca_certificate";
                    o1 = api.G2.NavigationExtensions$a.e;
                    context = api.G2.ContextExtensions.b(context, o0, o1);
                    if (context != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    context = null;
                    return context;
                case 2:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "com.android.settings.action.SETTINGS_SEARCH";
                    ((api.android.content.Intent) o0).$init(o1);
                    o1 = "query";
                    ((api.android.content.Intent) o0).putExtra$2(o1, context);
                    iA0 = 0x10000000;
                    ((api.android.content.Intent) o0).setFlags(iA0);
                    return o0;
            }
        }
    }

    /** b(Lg5/k;Landroid/content/Context;Lt7/a;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                case 1:
                    try {
                        arg1 = api.android.content.Intent.$allocate();
                        o0 = "android.settings.SETTINGS";
                        ((api.android.content.Intent) arg1).$init(o0);
                        i0 = 0x14000000;
                        ((api.android.content.Intent) arg1).setFlags(i0);
                        ((api.android.content.Context) arg2).startActivity(arg1);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.t7.Functions$a) arg3).invoke();
                    block = 5; continue;
                case 4:
                    ((api.t7.Functions$a) arg3).invoke();
                case 5:
                    return;
            }
        }
    }

    /** c(Lg5/k;Landroid/content/Context;Lt7/a;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "fallbackBehavior";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.G2.NavigationExtensions.a(arg2);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.android.content.Context) arg2).getPackageManager();
                    o1 = ((api.android.content.Intent) o0).resolveActivity(o1);
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    try {
                        ((api.android.content.Context) arg2).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    ((api.g5.Navigation) arg1).p(arg2, arg3);
                    return;
            }
        }
    }
}
