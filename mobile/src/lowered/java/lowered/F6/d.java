package lowered.F6;

/** F6.d */
public final class d {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Ljava/lang/String;)Landroid/net/Uri; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.android.net.Uri.parse(arg1);
                    o0 = ((api.android.net.Uri) arg1).getScheme();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.net.Uri) arg1).buildUpon();
                    o0 = "https";
                    arg1 = ((api.android.net.Uri$Builder) arg1).scheme(o0);
                    arg1 = ((api.android.net.Uri$Builder) arg1).build();
                case 2:
                    return arg1;
            }
        }
    }

    /** a(Landroid/view/View;Ljava/lang/String;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F6.d.b(arg2);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o1).$init$2(o2, o0);
                    o0 = ((api.android.content.Context) arg1).getPackageName();
                    o2 = "com.android.browser.application_id";
                    ((api.android.content.Intent) o1).putExtra$2(o2, o0);
                case 1:
                    try {
                        ((api.android.content.Context) arg1).startActivity(o1);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Actvity was not found for the link: \'";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = "\'";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "LinkResolverDef";
                    api.io.sentry.android.core.w0.f(arg2, arg1);
                case 4:
                    return;
            }
        }
    }
}
