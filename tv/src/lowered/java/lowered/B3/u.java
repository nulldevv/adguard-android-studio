package lowered.B3;

/** B3.u */
public final class u {
    public int j;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.z3.e.SingleChoice;
        ((api.B3.n) self).$init(o0, arg1);
        iA1 = api.l2.f.h;
        ((api.B3.u) self).j = iA1;
        return;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.u) self).j;
        return i0;
    }

    /** o(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V */
    public static void o(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "dialogInterface";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "dismissWithAnimation";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "dismissImmediately";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    o0 = ((api.B3.n) self).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.B3.w.class);
                    o2 = ((api.B3.w) o1).b();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.B3.x.class);
                    i4 = (o3 instanceof api.B3.v ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.B3.v.class);
                    i4 = ((api.B3.w) o1).a();
                    ((api.B3.n) self).n(o3, arg1, i4);
                    block = 3; continue;
                case 6:
                    i4 = (o3 instanceof api.B3.q ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.B3.q.class);
                    i4 = ((api.B3.w) o1).a();
                    ((api.B3.n) self).m(o3, arg1, i4, arg2);
                    block = 3; continue;
                case 8:
                    i4 = (o3 instanceof api.B3.s ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.B3.s.class);
                    i4 = ((api.B3.w) o1).a();
                    ((api.B3.u) self).q(o3, arg1, i4, arg2);
                    block = 3; continue;
                case 10:
                    o4 = api.B3.n.e();
                    o3 = ((api.B3.x) o3).b();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unknown element type ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.a) o4).warn(o3);
                    block = 3; continue;
                case 11:
                    api.z3.h.m(arg1);
                    api.z3.h.c(arg1, arg4);
                    iA2 = api.l2.e.x;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg4 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(arg2, arg4);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.ViewGroup.class);
                    iA4 = ((api.B3.n) self).l();
                    api.z3.h.k(arg2, iA4);
                    arg1 = ((api.android.view.View) arg1).getParent();
                    iA2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                case 14:
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    iA2 = ((api.B3.n) self).b();
                    api.z3.h.i(arg1, iA2, arg3);
                case 16:
                    return;
            }
        }
    }

    /** q(LB3/s;Landroid/view/ViewGroup;ILz3/b;)V */
    public static void q(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0, iA4 = 0;
        o0 = api.B3.u$b.$allocate();
        ((api.B3.u$b) o0).$init(arg2);
        arg2 = api.z3.h.f(arg2, arg3, o0);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
        arg3 = 0;
        oA3 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) arg2).setClipToPadding(arg3);
        ((api.android.view.ViewGroup) arg2).setClipChildren(arg3);
        arg3 = ((api.B3.x) arg1).a();
        api.z3.h.g(arg2, arg3);
        oA3 = api.B3.u$a.$allocate();
        ((api.B3.u$a) oA3).$init(arg1, arg4);
        iA1 = 2;
        iA4 = 0;
        arg4 = null;
        api.L3.l.b(arg2, arg4, oA3, iA1, arg4);
        return;
    }
}
