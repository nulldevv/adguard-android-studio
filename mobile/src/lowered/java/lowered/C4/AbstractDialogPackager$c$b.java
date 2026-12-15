package lowered.C4;

/** AbstractDialogPackager.kt (C4.a$c$b) */
public final class AbstractDialogPackager$c$b {
    /** LC4/a; */
    public Object e;
    /** Landroid/content/Intent; */
    public Object i;
    /** Landroid/os/Bundle; */
    public Object j;

    /** <init>(LC4/a;Landroid/content/Intent;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.C4.AbstractDialogPackager$c$b) self).e = arg1;
        ((api.C4.AbstractDialogPackager$c$b) self).i = arg2;
        ((api.C4.AbstractDialogPackager$c$b) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.C4.AbstractDialogPackager$c$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.C4.AbstractDialogPackager$c$b) self).e;
                        o0 = ((api.C4.AbstractDialogPackager) o0).j();
                        o1 = ((api.C4.AbstractDialogPackager$c$b) self).i;
                        o2 = ((api.C4.AbstractDialogPackager$c$b) self).j;
                        ((api.android.app.Activity) o0).startActivity(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.C4.AbstractDialogPackager.d();
                    o2 = "Failed to execute the \'startActivity\' function";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
