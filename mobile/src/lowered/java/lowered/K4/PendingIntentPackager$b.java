package lowered.K4;

/** PendingIntentPackager.kt (K4.b$b) */
public final class PendingIntentPackager$b {
    /** LK4/b; */
    public Object e;
    /** Landroid/content/Intent; */
    public Object i;

    /** <init>(LK4/b;Landroid/content/Intent;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.K4.PendingIntentPackager$b) self).e = arg1;
        ((api.K4.PendingIntentPackager$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/content/Context;)Landroid/app/PendingIntent; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.K4.PendingIntentPackager$b) self).e;
                    o0 = api.K4.PendingIntentPackager.b(o0);
                    o1 = api.K4.PendingIntentPackager$b$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.K4.PendingIntentPackager$b$d.e;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o0 = api.K4.PendingIntentPackager$b$c.e;
                    block = 7; continue;
                case 6:
                    o0 = api.K4.PendingIntentPackager$b$b.e;
                case 7:
                    try {
                        o1 = ((api.K4.PendingIntentPackager$b) self).e;
                        i1 = api.K4.PendingIntentPackager.c(o1);
                        o1 = api.java.lang.Integer.valueOf(i1);
                        o2 = ((api.K4.PendingIntentPackager$b) self).i;
                        o3 = ((api.K4.PendingIntentPackager$b) self).e;
                        i3 = ((api.K4.PendingIntentPackager) o3).d();
                        i3 = api.x3.PendingIntentExtensions.a(i3);
                        o3 = api.java.lang.Integer.valueOf(i3);
                        arg1 = ((api.t7.Functions$p) o0).invoke(arg1, o1, o2, o3);
                        arg1 = bridge.Runtime.cast(arg1, api.android.app.PendingIntent.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    o0 = api.K4.PendingIntentPackager.a();
                    o1 = "PendingIntent count exceeded";
                    ((api.C3.Logger) o0).debug(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        arg1 = ((api.K4.PendingIntentPackager$b) self).a(arg1);
        return arg1;
    }
}
