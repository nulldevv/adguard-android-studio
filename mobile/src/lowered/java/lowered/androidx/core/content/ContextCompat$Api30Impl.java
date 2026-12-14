package lowered.androidx.core.content;

/** androidx.core.content.ContextCompat$Api30Impl */
public final class ContextCompat$Api30Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createAttributionContext(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Context; */
    public static Object createAttributionContext(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.content.Context) arg1).createAttributionContext(arg2);
        return arg1;
    }

    /** getAttributionTag(Landroid/content/Context;)Ljava/lang/String; */
    public static Object getAttributionTag(Object arg1) throws Throwable {
        arg1 = ((api.android.content.Context) arg1).getAttributionTag();
        return arg1;
    }

    /** getDisplayOrDefault(Landroid/content/Context;)Landroid/view/Display; */
    public static Object getDisplayOrDefault(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getDisplay();
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The context:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " is not associated with any display. Return a fallback display instead.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "ContextCompat";
                    api.io.sentry.android.core.w0.f(o1, o0);
                    o0 = api.android.hardware.display.DisplayManager.class;
                    arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.hardware.display.DisplayManager.class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.hardware.display.DisplayManager) arg1).getDisplay(i0);
                    return arg1;
            }
        }
    }
}
