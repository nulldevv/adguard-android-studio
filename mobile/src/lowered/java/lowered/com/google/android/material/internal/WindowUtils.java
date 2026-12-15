package lowered.com.google.android.material.internal;

/** WindowUtils.java (com.google.android.material.internal.WindowUtils) */
public final class WindowUtils {
    public static final String TAG = "WindowUtils";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$000()Ljava/lang/String; */
    public static Object access$000() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.WindowUtils.TAG;
        return o0;
    }

    /** getCurrentWindowBounds(Landroid/content/Context;)Landroid/graphics/Rect; */
    public static Object getCurrentWindowBounds(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "window";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.WindowManager.class);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.internal.WindowUtils$Api30Impl.getCurrentWindowBounds(arg1);
                    return arg1;
                case 2:
                    arg1 = api.com.google.android.material.internal.WindowUtils$Api17Impl.getCurrentWindowBounds(arg1);
                    return arg1;
            }
        }
    }
}
