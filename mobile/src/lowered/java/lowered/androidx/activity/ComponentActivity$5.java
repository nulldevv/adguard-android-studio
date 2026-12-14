package lowered.androidx.activity;

/** androidx.activity.ComponentActivity$5 */
public final class ComponentActivity$5 {
    /** Landroidx/activity/ComponentActivity; */
    public Object this$0;

    /** <init>(Landroidx/activity/ComponentActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.activity.ComponentActivity$5) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.activity.ComponentActivity$5) self).this$0;
                        api.androidx.activity.ComponentActivity.access$001(o0);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 8; continue;
                case 2:
                    o0 = caughtError;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 7; continue;
                case 4:
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = "Attempt to invoke virtual method \'android.os.Handler android.app.FragmentHostCallback.getHandler()\' on a null object reference";
                    i1 = api.android.text.TextUtils.$equals(o1, o2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    throw (Throwable) o0;
                case 7:
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = "Can not perform this action after onSaveInstanceState";
                    i1 = api.android.text.TextUtils.$equals(o1, o2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    throw (Throwable) o0;
            }
        }
    }
}
