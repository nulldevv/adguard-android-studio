package lowered.H5;

/** H5.c$a$b */
public final class c$a$b {
    /** LH5/c; */
    public Object e;

    /** <init>(LH5/c;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.H5.c$a$b) self).e = arg1;
        ((api.android.widget.FrameLayout) self).$init(arg2);
        return;
    }

    /** dispatchWindowFocusChanged(Z)V */
    public static void dispatchWindowFocusChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H5.c$a$b) self).e;
                    i0 = ((api.H5.c) o0).f();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.android.view.View) self).$parent$dispatchWindowFocusChanged(arg1);
                    return;
            }
        }
    }

    /** dispatchWindowVisibilityChanged(I)V */
    public static void dispatchWindowVisibilityChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H5.c$a$b) self).e;
                    i0 = ((api.H5.c) o0).f();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = 8;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    i0 = 4;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.android.view.View) self).$parent$dispatchWindowVisibilityChanged(arg1);
                    return;
            }
        }
    }
}
