package lowered.B3;

/** LayoutInflaterHolder.kt (B3.p) */
public final class LayoutInflaterHolder {
    /** Landroid/view/LayoutInflater; */
    public Object layoutInflater;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;)Landroid/view/LayoutInflater; */
    public static Object a(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = ((api.B3.LayoutInflaterHolder) self).layoutInflater;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    context = api.android.view.LayoutInflater.from(context);
                    api.kotlin.jvm.internal.Intrinsics.c(context);
                    ((api.B3.LayoutInflaterHolder) self).layoutInflater = context;
                    o0 = "also(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(context, o0);
                    block = 11; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                    o2 = "layoutInflater";
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.w(o2);
                    o0 = o1;
                case 4:
                    o0 = ((api.android.view.LayoutInflater) o0).getContext();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, context);
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.B3.LayoutInflaterHolder) self).layoutInflater;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.w(o2);
                    block = 8; continue;
                case 7:
                    o1 = o0;
                case 8:
                    context = ((api.android.view.LayoutInflater) o1).cloneInContext(context);
                    o0 = "cloneInContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(context, o0);
                    block = 11; continue;
                case 9:
                    context = ((api.B3.LayoutInflaterHolder) self).layoutInflater;
                    if (context != null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.w(o2);
                    context = o1;
                case 11:
                    return context;
            }
        }
    }
}
