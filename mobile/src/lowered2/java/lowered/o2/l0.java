package lowered.o2;

/** o2.l0 */
public final class l0 {
    /** Lo2/l0; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.o2.l0.$allocate();
        ((api.o2.l0) o0).$init();
        api.o2.l0.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lo2/l0;Landroid/app/Activity;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.o2.l0) arg1).c(arg2);
        return;
    }

    /** b(Lo2/z0;Landroid/view/View;ZLkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void b(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "sourceView";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "onExitConfirmed";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "onDialogShown";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    o1 = ((api.o2.z0) arg1).k();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    ((api.o2.l0) self).c(o1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    return;
                case 4:
                    o5 = api.o2.l0$a.$allocate();
                    ((api.o2.l0$a) o5).$init(o1, arg4, arg5);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o2 = "Exit dialog";
                    i3 = 0;
                    o3 = null;
                    o4 = arg2;
                    api.C4.c.b(o1, o2, o3, o4, o5, i6, o7);
                    return;
            }
        }
    }

    /** c(Landroid/app/Activity;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    o0 = ((api.android.app.Activity) arg1).getSystemService(o0);
                    i1 = (o0 instanceof api.android.app.ActivityManager ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.app.ActivityManager.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    o0 = ((api.android.app.ActivityManager) o0).getAppTasks();
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.app.ActivityManager$AppTask.class);
                    ((api.android.app.ActivityManager$AppTask) o1).finishAndRemoveTask();
                    block = 6; continue;
                case 8:
                    o2 = api.e7.E.a;
                case 9:
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    ((api.android.app.Activity) arg1).finishAndRemoveTask();
                case 11:
                    return;
            }
        }
    }
}
