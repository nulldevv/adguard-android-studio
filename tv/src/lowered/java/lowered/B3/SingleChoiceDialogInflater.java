package lowered.B3;

/** SingleChoiceDialogInflater.kt (B3.u) */
public final class SingleChoiceDialogInflater {
    public int layoutId;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = api.z3.DialogType.SingleChoice;
        ((api.B3.DialogInflater) self).$init(o0, context);
        iA1 = api.l2.f.h;
        ((api.B3.SingleChoiceDialogInflater) self).layoutId = iA1;
        return;
    }

    /** f()I */
    public static int getLayoutId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.SingleChoiceDialogInflater) self).layoutId;
        return i0;
    }

    /** o(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V */
    public static void o(Object self, Object rootView, Object dialogInterface, Object dismissWithAnimation, Object dismissImmediately) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootView";
                    api.kotlin.jvm.internal.Intrinsics.f(rootView, o0);
                    o0 = "dialogInterface";
                    api.kotlin.jvm.internal.Intrinsics.f(dialogInterface, o0);
                    o0 = "dismissWithAnimation";
                    api.kotlin.jvm.internal.Intrinsics.f(dismissWithAnimation, o0);
                    o0 = "dismissImmediately";
                    api.kotlin.jvm.internal.Intrinsics.f(dismissImmediately, o0);
                    o0 = ((api.B3.DialogInflater) self).getContainers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.B3.ViewContainers$w.class);
                    o2 = ((api.B3.ViewContainers$w) o1).getViews();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$x.class);
                    i4 = (o3 instanceof api.B3.ViewInfos$v ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$v.class);
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                    ((api.B3.DialogInflater) self).n(o3, rootView, i4);
                    block = 3; continue;
                case 6:
                    i4 = (o3 instanceof api.B3.ViewInfos$q ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$q.class);
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                    ((api.B3.DialogInflater) self).m(o3, rootView, i4, dialogInterface);
                    block = 3; continue;
                case 8:
                    i4 = (o3 instanceof api.B3.ViewInfos$s ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$s.class);
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                    ((api.B3.SingleChoiceDialogInflater) self).q(o3, rootView, i4, dialogInterface);
                    block = 3; continue;
                case 10:
                    o4 = api.B3.DialogInflater.e();
                    o3 = ((api.B3.ViewInfos$x) o3).b();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unknown element type ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.AsyncLoggerDecorator) o4).warn(o3);
                    block = 3; continue;
                case 11:
                    api.z3.DialogViewExtensions$h.m(rootView);
                    api.z3.DialogViewExtensions$h.c(rootView, dismissImmediately);
                    iA2 = api.l2.e.x;
                    dialogInterface = ((api.android.view.View) rootView).findViewById(iA2);
                    dismissImmediately = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(dialogInterface, dismissImmediately);
                    dialogInterface = bridge.Runtime.cast(dialogInterface, api.android.view.ViewGroup.class);
                    iA4 = ((api.B3.DialogInflater) self).getRounded();
                    api.z3.DialogViewExtensions$h.k(dialogInterface, iA4);
                    rootView = ((api.android.view.View) rootView).getParent();
                    iA2 = (rootView instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    rootView = bridge.Runtime.cast(rootView, api.android.view.ViewGroup.class);
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    rootView = null;
                case 14:
                    if (rootView == null) { block = 16; continue; }
                case 15:
                    iA2 = ((api.B3.DialogInflater) self).getCancelableOnTouchOutside();
                    api.z3.DialogViewExtensions$h.i(rootView, iA2, dismissWithAnimation);
                case 16:
                    return;
            }
        }
    }

    /** q(LB3/s;Landroid/view/ViewGroup;ILz3/b;)V */
    public static void q(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0, iA4 = 0;
        o0 = api.B3.SingleChoiceDialogInflater$b.$allocate();
        ((api.B3.SingleChoiceDialogInflater$b) o0).$init(arg2);
        arg2 = api.z3.DialogViewExtensions$h.f(arg2, arg3, o0);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
        arg3 = 0;
        oA3 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) arg2).setClipToPadding(arg3);
        ((api.android.view.ViewGroup) arg2).setClipChildren(arg3);
        arg3 = ((api.B3.ViewInfos$x) arg1).a();
        api.z3.DialogViewExtensions$h.g(arg2, arg3);
        oA3 = api.B3.SingleChoiceDialogInflater$a.$allocate();
        ((api.B3.SingleChoiceDialogInflater$a) oA3).$init(arg1, arg4);
        iA1 = 2;
        iA4 = 0;
        arg4 = null;
        api.L3.LinearRecyclerPackager$l.b(arg2, arg4, oA3, iA1, arg4);
        return;
    }
}
