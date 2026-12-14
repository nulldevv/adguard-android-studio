package lowered.W4;

/** W4.q */
public final class q {

    /** a(Landroid/view/ViewGroup;Z)V */
    public static void a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    ((api.android.view.View) o2).setEnabled(arg2);
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    api.W4.q.b(o2, arg2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** b(Landroid/view/ViewGroup;Z)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).setEnabled(arg2);
        api.W4.q.a(arg1, arg2);
        return;
    }
}
