package lowered.o2;

/** RootSettingActions.kt (o2.l0) */
public final class RootSettingActions {
    /** Lo2/l0; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.o2.RootSettingActions.$allocate();
        ((api.o2.RootSettingActions) o0).$init();
        api.o2.RootSettingActions.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lo2/l0;Landroid/app/Activity;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.o2.RootSettingActions) arg1).c(arg2);
        return;
    }

    /** b(Lo2/z0;Landroid/view/View;ZLkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void b(Object self, Object host, Object sourceView, int showDialog, Object onExitConfirmed, Object onDialogShown) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(host, o0);
                    o0 = "sourceView";
                    api.kotlin.jvm.internal.Intrinsics.g(sourceView, o0);
                    o0 = "onExitConfirmed";
                    api.kotlin.jvm.internal.Intrinsics.g(onExitConfirmed, o0);
                    o0 = "onDialogShown";
                    api.kotlin.jvm.internal.Intrinsics.g(onDialogShown, o0);
                    o1 = ((api.o2.SettingHost) host).k();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (showDialog != 0) { block = 4; continue; }
                case 3:
                    ((api.o2.RootSettingActions) self).c(o1);
                    iA1 = 0;
                    host = null;
                    ((api.kotlin.jvm.functions.Function1) onExitConfirmed).invoke(host);
                    return;
                case 4:
                    o5 = api.o2.RootSettingActions$a.$allocate();
                    ((api.o2.RootSettingActions$a) o5).$init(o1, onExitConfirmed, onDialogShown);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o2 = "Exit dialog";
                    i3 = 0;
                    o3 = null;
                    o4 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o1, o2, o3, o4, o5, i6, o7);
                    return;
            }
        }
    }

    /** c(Landroid/app/Activity;)V */
    public static void c(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    o0 = ((api.android.app.Activity) activity).getSystemService(o0);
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
                    o2 = api.e7.Unit.a;
                case 9:
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    ((api.android.app.Activity) activity).finishAndRemoveTask();
                case 11:
                    return;
            }
        }
    }
}
