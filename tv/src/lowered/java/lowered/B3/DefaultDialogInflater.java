package lowered.B3;

/** DefaultDialogInflater.kt (B3.m) */
public final class DefaultDialogInflater {
    /** LB3/m$a; */
    public static Object p;
    /** LF2/n; */
    public static Object q;
    public boolean compactScrollButtons;
    public boolean compactRearrangePreview;
    public boolean buttonsAbove;
    /** LB3/r; */
    public Object previewInfo;
    /** LB3/l; */
    public Object customViewInfo;
    /** LB3/p; */
    public Object inflaterHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.B3.DefaultDialogInflater$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B3.DefaultDialogInflater$a) o0).$init(o1);
        api.B3.DefaultDialogInflater.p = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.B3.DefaultDialogInflater.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.B3.DefaultDialogInflater.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = api.z3.DialogType.Default;
        ((api.B3.DialogInflater) self).$init(o0, context);
        i0 = api.l2.b.l0;
        i1 = 0;
        o1 = null;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i0 = api.B2.BooleanExtensions.b(context, i0, i1, i2, o3);
        ((api.B3.DefaultDialogInflater) self).compactScrollButtons = i0;
        i0 = api.l2.b.k0;
        iA1 = api.B2.BooleanExtensions.b(context, i0, i1, i2, o3);
        ((api.B3.DefaultDialogInflater) self).compactRearrangePreview = iA1;
        context = api.B3.LayoutInflaterHolder.$allocate();
        ((api.B3.LayoutInflaterHolder) context).$init();
        ((api.B3.DefaultDialogInflater) self).inflaterHolder = context;
        return;
    }

    /** q(LB3/m;)LB3/p; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.B3.DefaultDialogInflater) arg1).inflaterHolder;
        return arg1;
    }

    /** f()I */
    public static int getLayoutId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B3.DefaultDialogInflater) self).customViewInfo;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.B3.ViewInfos$l) o0).getViewConfiguration();
                case 2:
                    i0 = ((api.B3.DefaultDialogInflater) self).buttonsAbove;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = api.l2.f.f;
                    block = 5; continue;
                case 4:
                    i0 = api.l2.f.e;
                case 5:
                    return i0;
            }
        }
    }

    /** o(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V */
    public static void o(Object self, Object rootView, Object dialogInterface, Object dismissWithAnimation, Object dismissImmediately) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0, iA4 = 0;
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
                    o0 = ((api.android.view.View) rootView).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.a(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.B3.DefaultDialogInflater) self).compactRearrangePreview;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.B3.DefaultDialogInflater) self).previewInfo;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.z3.DialogViewExtensions$h.l(rootView);
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    o2 = ((api.B3.DialogInflater) self).getContainers();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 34; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewContainers$w.class);
                    o4 = ((api.B3.ViewContainers$w) o3).getViews();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 8:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.B3.ViewInfos$x.class);
                    i6 = (o5 instanceof api.B3.ViewInfos$r ? 1 : 0);
                    if (i6 == 0) { block = 14; continue; }
                case 10:
                    o5 = bridge.Runtime.cast(o5, api.B3.ViewInfos$r.class);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    i6 = ((api.z3.DialogViewExtensions$i) o0).b();
                    block = 13; continue;
                case 12:
                    i6 = ((api.B3.ViewContainers$w) o3).getContainerId();
                case 13:
                    ((api.B3.DefaultDialogInflater) self).t(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 14:
                    i6 = (o5 instanceof api.B3.ViewInfos$v ? 1 : 0);
                    if (i6 == 0) { block = 19; continue; }
                case 15:
                    o5 = bridge.Runtime.cast(o5, api.B3.ViewInfos$v.class);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i6 = ((api.z3.DialogViewExtensions$i) o0).a();
                    block = 18; continue;
                case 17:
                    i6 = ((api.B3.ViewContainers$w) o3).getContainerId();
                case 18:
                    ((api.B3.DialogInflater) self).n(o5, rootView, i6);
                    block = 8; continue;
                case 19:
                    i6 = (o5 instanceof api.B3.ViewInfos$q ? 1 : 0);
                    if (i6 == 0) { block = 24; continue; }
                case 20:
                    o5 = bridge.Runtime.cast(o5, api.B3.ViewInfos$q.class);
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    i6 = ((api.z3.DialogViewExtensions$i) o0).a();
                    block = 23; continue;
                case 22:
                    i6 = ((api.B3.ViewContainers$w) o3).getContainerId();
                case 23:
                    ((api.B3.DialogInflater) self).m(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 24:
                    i6 = (o5 instanceof api.B3.ViewInfos$l ? 1 : 0);
                    if (i6 == 0) { block = 29; continue; }
                case 25:
                    o5 = bridge.Runtime.cast(o5, api.B3.ViewInfos$l.class);
                    if (o0 == null) { block = 27; continue; }
                case 26:
                    i6 = ((api.z3.DialogViewExtensions$i) o0).a();
                    block = 28; continue;
                case 27:
                    i6 = ((api.B3.ViewContainers$w) o3).getContainerId();
                case 28:
                    ((api.B3.DefaultDialogInflater) self).v(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 29:
                    i6 = (o5 instanceof api.B3.ViewInfos$k ? 1 : 0);
                    if (i6 == 0) { block = 31; continue; }
                case 30:
                    o5 = bridge.Runtime.cast(o5, api.B3.ViewInfos$k.class);
                    i6 = ((api.B3.ViewContainers$w) o3).getContainerId();
                    ((api.B3.DefaultDialogInflater) self).u(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 31:
                    i6 = (o5 instanceof api.B3.ViewInfos$o ? 1 : 0);
                    if (i6 == 0) { block = 33; continue; }
                case 32:
                    o5 = bridge.Runtime.cast(o5, api.B3.ViewInfos$o.class);
                    i6 = ((api.B3.ViewContainers$w) o3).getContainerId();
                    ((api.B3.DefaultDialogInflater) self).w(o5, rootView, i6);
                    block = 8; continue;
                case 33:
                    o6 = api.B3.DefaultDialogInflater.q;
                    o5 = ((api.B3.ViewInfos$x) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Unknown element type ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.Logger) o6).warn(o5);
                    block = 8; continue;
                case 34:
                    api.z3.DialogViewExtensions$h.m(rootView);
                    api.z3.DialogViewExtensions$h.c(rootView, dismissImmediately);
                    iA2 = api.l2.e.A;
                    dialogInterface = ((api.android.view.View) rootView).findViewById(iA2);
                    dismissImmediately = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(dialogInterface, dismissImmediately);
                    dialogInterface = bridge.Runtime.cast(dialogInterface, api.android.view.ViewGroup.class);
                    iA4 = ((api.B3.DialogInflater) self).getRounded();
                    api.z3.DialogViewExtensions$h.k(dialogInterface, iA4);
                    dialogInterface = ((api.android.view.View) rootView).getParent();
                    iA4 = (dialogInterface instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (iA4 == 0) { block = 36; continue; }
                case 35:
                    o1 = dialogInterface;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                case 36:
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    api.z3.DialogViewExtensions$h.n(rootView, o1);
                case 38:
                    if (o1 == null) { block = 40; continue; }
                case 39:
                    iA2 = ((api.B3.DialogInflater) self).getCancelableOnTouchOutside();
                    api.z3.DialogViewExtensions$h.i(o1, iA2, dismissWithAnimation);
                case 40:
                    iA2 = ((api.B3.DefaultDialogInflater) self).buttonsAbove;
                    if (iA2 == 0) { block = 42; continue; }
                case 41:
                    dialogInterface = ((api.B3.DialogInflater) self).getContainers();
                    dialogInterface = api.n6.q.m0(dialogInterface);
                    dialogInterface = bridge.Runtime.cast(dialogInterface, api.B3.ViewContainers$w.class);
                    iA2 = ((api.B3.ViewContainers$w) dialogInterface).getContainerId();
                    ((api.B3.DefaultDialogInflater) self).x(rootView, iA2);
                case 42:
                    return;
            }
        }
    }

    /** r(Landroid/view/ViewGroup;ILE3/c;Lz3/b;)Landroid/widget/Button; */
    public static Object r(Object self, Object parent, int containerId, Object config, Object dialogInterface) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        parent = null;
        throw (Throwable) parent;
    }

    /** s(Landroid/view/View;)I */
    public static int s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        o0 = api.kotlin.jvm.internal.Ref$E.$allocate();
        ((api.kotlin.jvm.internal.Ref$E) o0).$init();
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, arg1);
        iA1 = 0x10100f5;
        o3 = new int[] {iA1};
        i5 = api.l2.h.d;
        o6 = api.B3.DefaultDialogInflater$b.$allocate();
        ((api.B3.DefaultDialogInflater$b) o6).$init(o0);
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        api.B2.ResourceExtensions.c(o1, o2, o3, i4, i5, o6);
        iA1 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
        return iA1;
    }

    /** t(LB3/r;Landroid/view/ViewGroup;ILz3/b;)Landroid/view/View; */
    public static Object t(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        arg4 = api.B3.DefaultDialogInflater$c.$allocate();
        ((api.B3.DefaultDialogInflater$c) arg4).$init(self, arg2, arg1);
        api.z3.DialogViewExtensions$h.f(arg2, arg3, arg4);
        ((api.B3.ViewInfos$r) arg1).getViewConfiguration();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** u(LB3/k;Landroid/view/ViewGroup;ILz3/b;)V */
    public static void u(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.B3.ViewInfos$k) arg1).getConfig();
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.B3.DefaultDialogInflater) self).r(arg2, arg3, o0, arg4);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.B3.ViewInfos$x) arg1).a();
                    api.z3.DialogViewExtensions$h.g(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** v(LB3/l;Landroid/view/ViewGroup;ILz3/b;)V */
    public static void v(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        arg4 = api.B3.DefaultDialogInflater$d.$allocate();
        ((api.B3.DefaultDialogInflater$d) arg4).$init(self, arg2, arg1);
        api.z3.DialogViewExtensions$h.f(arg2, arg3, arg4);
        ((api.B3.ViewInfos$l) arg1).getViewConfiguration();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** w(LB3/o;Landroid/view/ViewGroup;I)V */
    public static void w(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        o0 = api.android.view.View.$allocate();
        o1 = ((api.android.view.View) arg2).getContext();
        i2 = 0;
        o2 = null;
        i3 = api.l2.h.d;
        i4 = 0;
        o4 = null;
        ((api.android.view.View) o0).$init(o1, o4, i2, i3);
        oA3 = ((api.android.view.View) arg2).findViewById(arg3);
        oA3 = bridge.Runtime.cast(oA3, api.android.widget.LinearLayout.class);
        o1 = api.android.view.ViewGroup$LayoutParams.$allocate();
        i2 = -1;
        iA2 = ((api.B3.DefaultDialogInflater) self).s(arg2);
        ((api.android.view.ViewGroup$LayoutParams) o1).$init(i2, iA2);
        ((api.android.view.ViewGroup) oA3).addView(o0, o1);
        iA2 = api.l2.h.d;
        api.T3.ApplyConfigExtensions.f(o0, iA2);
        iA1 = ((api.B3.ViewInfos$x) arg1).a();
        api.z3.DialogViewExtensions$h.g(o0, iA1);
        return;
    }

    /** x(Landroid/view/ViewGroup;I)V */
    public static void x(Object self, Object dialogLayout, int containerId) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    dialogLayout = ((api.android.view.View) dialogLayout).findViewById(containerId);
                    containerId = 0;
                    oA2 = null;
                    if (dialogLayout == null) { block = 2; continue; }
                case 1:
                    dialogLayout = ((api.android.view.View) dialogLayout).getParent();
                    block = 3; continue;
                case 2:
                    dialogLayout = oA2;
                case 3:
                    i0 = (dialogLayout instanceof api.android.widget.ScrollView ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    dialogLayout = bridge.Runtime.cast(dialogLayout, api.android.widget.ScrollView.class);
                    block = 6; continue;
                case 5:
                    dialogLayout = oA2;
                case 6:
                    if (dialogLayout == null) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.android.view.View[i0];
                    i1 = 2;
                    api.T3.ShadowExtensions$n.f(dialogLayout, o0, oA2, i1, oA2);
                case 8:
                    return;
            }
        }
    }
}
