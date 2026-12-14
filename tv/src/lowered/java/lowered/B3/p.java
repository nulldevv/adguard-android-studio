package lowered.B3;

/** B3.p */
public final class p {
    /** Landroid/view/LayoutInflater; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;)Landroid/view/LayoutInflater; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.B3.p) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.view.LayoutInflater.from(arg1);
                    api.kotlin.jvm.internal.p.c(arg1);
                    ((api.B3.p) self).a = arg1;
                    o0 = "also(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    block = 11; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                    o2 = "layoutInflater";
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.w(o2);
                    o0 = o1;
                case 4:
                    o0 = ((api.android.view.LayoutInflater) o0).getContext();
                    i0 = api.kotlin.jvm.internal.p.a(o0, arg1);
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.B3.p) self).a;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.p.w(o2);
                    block = 8; continue;
                case 7:
                    o1 = o0;
                case 8:
                    arg1 = ((api.android.view.LayoutInflater) o1).cloneInContext(arg1);
                    o0 = "cloneInContext(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    block = 11; continue;
                case 9:
                    arg1 = ((api.B3.p) self).a;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.p.w(o2);
                    arg1 = o1;
                case 11:
                    return arg1;
            }
        }
    }
}
