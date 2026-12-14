package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ContextUtils */
public final class ContextUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getActivity(Landroid/content/Context;)Landroid/app/Activity; */
    public static Object getActivity(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    return arg1;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    block = 0; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
