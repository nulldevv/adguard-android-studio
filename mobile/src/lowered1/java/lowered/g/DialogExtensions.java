package lowered.g;

/** DialogExtensions.kt (g.f) */
public final class DialogExtensions {

    /** a(Ly4/d;III)V */
    public static void a(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i0 = api.e.f.l6;
                    arg1 = ((api.android.app.Activity) arg1).findViewById(i0);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    api.g.ViewExtensions.e(arg1, arg2, arg3, arg4);
                case 6:
                    return;
            }
        }
    }
}
