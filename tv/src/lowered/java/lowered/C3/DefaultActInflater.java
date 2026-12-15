package lowered.C3;

/** DefaultActInflater.kt (C3.c) */
public final class DefaultActInflater {
    /** Landroid/content/Context; */
    public Object context;
    public String name;
    public boolean compactScrollButtons;
    public boolean compactRearrangePreview;
    /** LB3/f; */
    public Object preview;
    /** LB3/c; */
    public Object customView;
    public boolean buttonsAbove;
    /** Ljava/util/ArrayList; */
    public Object containers;
    /** LB3/p; */
    public Object inflaterHolder;
    public int layoutId;

    /** <init>(ILandroid/content/Context;)V */
    public static void initialize(Object self, int id, Object context) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.C3.ActInflater) self).$init(id);
        ((api.C3.DefaultActInflater) self).context = context;
        id = api.l2.b.l0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        i2 = 0;
        o2 = null;
        id = api.B2.BooleanExtensions.b(context, id, i0, i1, o2);
        ((api.C3.DefaultActInflater) self).compactScrollButtons = id;
        id = api.l2.b.k0;
        id = api.B2.BooleanExtensions.b(context, id, i0, i1, o2);
        ((api.C3.DefaultActInflater) self).compactRearrangePreview = id;
        oA1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA1).$init();
        ((api.C3.DefaultActInflater) self).containers = oA1;
        oA1 = api.B3.LayoutInflaterHolder.$allocate();
        ((api.B3.LayoutInflaterHolder) oA1).$init();
        ((api.C3.DefaultActInflater) self).inflaterHolder = oA1;
        id = ((api.C3.DefaultActInflater) self).i();
        ((api.C3.DefaultActInflater) self).layoutId = id;
        return;
    }

    /** f(LC3/c;)LB3/p; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.C3.DefaultActInflater) arg1).inflaterHolder;
        return arg1;
    }

    /** d()I */
    public static int getLayoutId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.C3.DefaultActInflater) self).layoutId;
        return i0;
    }

    /** e(Landroid/view/ViewGroup;Lz3/n;I)V */
    public static void e(Object self, Object rootView, Object dialog, int minHeight) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = "rootView";
                    api.kotlin.jvm.internal.Intrinsics.f(rootView, oA3);
                    oA3 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.f(dialog, oA3);
                    oA3 = api.C3.ActInflater.c();
                    o0 = ((api.C3.DefaultActInflater) self).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting default ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " act inflating";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.AsyncLoggerDecorator) oA3).debug(o0);
                    oA3 = ((api.android.view.View) rootView).getContext();
                    oA3 = api.android.view.LayoutInflater.from(oA3);
                    i0 = ((api.C3.DefaultActInflater) self).i();
                    i1 = 0;
                    o1 = null;
                    oA3 = ((api.android.view.LayoutInflater) oA3).inflate(i0, rootView, i1);
                    ((api.android.view.ViewGroup) rootView).addView(oA3);
                    oA3 = ((api.android.view.View) rootView).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(oA3, o0);
                    minHeight = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.a(oA3);
                    if (minHeight == 0) { block = 4; continue; }
                case 1:
                    minHeight = ((api.C3.DefaultActInflater) self).compactRearrangePreview;
                    if (minHeight == 0) { block = 4; continue; }
                case 2:
                    oA3 = ((api.C3.DefaultActInflater) self).preview;
                    if (oA3 == null) { block = 4; continue; }
                case 3:
                    oA3 = api.z3.DialogViewExtensions$h.l(rootView);
                    block = 5; continue;
                case 4:
                    minHeight = 0;
                    oA3 = null;
                case 5:
                    o0 = ((api.C3.DefaultActInflater) self).containers;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 34; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.B3.ViewContainers$h.class);
                    o2 = ((api.B3.ViewContainers$w) o1).getViews();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$x.class);
                    i4 = (o3 instanceof api.B3.ViewInfos$f ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$f.class);
                    if (oA3 == null) { block = 12; continue; }
                case 11:
                    i4 = ((api.z3.DialogViewExtensions$i) oA3).b();
                    block = 13; continue;
                case 12:
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                case 13:
                    ((api.C3.DefaultActInflater) self).n(o3, rootView, i4, dialog);
                    block = 8; continue;
                case 14:
                    i4 = (o3 instanceof api.B3.ViewInfos$g ? 1 : 0);
                    if (i4 == 0) { block = 19; continue; }
                case 15:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$g.class);
                    if (oA3 == null) { block = 17; continue; }
                case 16:
                    i4 = ((api.z3.DialogViewExtensions$i) oA3).a();
                    block = 18; continue;
                case 17:
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                case 18:
                    ((api.C3.DefaultActInflater) self).o(o3, rootView, i4);
                    block = 8; continue;
                case 19:
                    i4 = (o3 instanceof api.B3.ViewInfos$e ? 1 : 0);
                    if (i4 == 0) { block = 24; continue; }
                case 20:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$e.class);
                    if (oA3 == null) { block = 22; continue; }
                case 21:
                    i4 = ((api.z3.DialogViewExtensions$i) oA3).a();
                    block = 23; continue;
                case 22:
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                case 23:
                    ((api.C3.DefaultActInflater) self).m(o3, rootView, i4, dialog);
                    block = 8; continue;
                case 24:
                    i4 = (o3 instanceof api.B3.ViewInfos$c ? 1 : 0);
                    if (i4 == 0) { block = 29; continue; }
                case 25:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$c.class);
                    if (oA3 == null) { block = 27; continue; }
                case 26:
                    i4 = ((api.z3.DialogViewExtensions$i) oA3).a();
                    block = 28; continue;
                case 27:
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                case 28:
                    ((api.C3.DefaultActInflater) self).k(o3, rootView, i4, dialog);
                    block = 8; continue;
                case 29:
                    i4 = (o3 instanceof api.B3.ViewInfos$b ? 1 : 0);
                    if (i4 == 0) { block = 31; continue; }
                case 30:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$b.class);
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                    ((api.C3.DefaultActInflater) self).j(o3, rootView, i4, dialog);
                    block = 8; continue;
                case 31:
                    i4 = (o3 instanceof api.B3.ViewInfos$d ? 1 : 0);
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    o3 = bridge.Runtime.cast(o3, api.B3.ViewInfos$d.class);
                    i4 = ((api.B3.ViewContainers$w) o1).getContainerId();
                    ((api.C3.DefaultActInflater) self).l(o3, rootView, i4);
                    block = 8; continue;
                case 33:
                    o4 = api.C3.ActInflater.c();
                    o3 = ((api.B3.ViewInfos$x) o3).b();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unknown element type ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.AsyncLoggerDecorator) o4).warn(o3);
                    block = 8; continue;
                case 34:
                    iA2 = ((api.C3.DefaultActInflater) self).buttonsAbove;
                    if (iA2 == 0) { block = 36; continue; }
                case 35:
                    dialog = ((api.C3.DefaultActInflater) self).containers;
                    dialog = api.n6.q.m0(dialog);
                    dialog = bridge.Runtime.cast(dialog, api.B3.ViewContainers$h.class);
                    iA2 = ((api.B3.ViewContainers$w) dialog).getContainerId();
                    ((api.C3.DefaultActInflater) self).p(rootView, iA2);
                case 36:
                    rootView = api.C3.ActInflater.c();
                    dialog = ((api.C3.DefaultActInflater) self).getName();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Default ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(dialog);
                    dialog = " act has been inflated successfully";
                    ((api.java.lang.StringBuilder) oA3).append(dialog);
                    dialog = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.F2.AsyncLoggerDecorator) rootView).debug(dialog);
                    return;
            }
        }
    }

    /** g(Landroid/view/ViewGroup;ILF3/b;Lz3/n;)Landroid/widget/Button; */
    public static Object g(Object self, Object parent, int containerId, Object config, Object dialog) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        parent = null;
        throw (Throwable) parent;
    }

    /** h()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C3.DefaultActInflater) self).name;
        return o0;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C3.DefaultActInflater) self).customView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.B3.ViewInfos$c) o0).getViewConfiguration();
                case 2:
                    i0 = ((api.C3.DefaultActInflater) self).buttonsAbove;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = api.l2.f.k;
                    block = 5; continue;
                case 4:
                    i0 = api.l2.f.l;
                case 5:
                    return i0;
            }
        }
    }

    /** j(LB3/b;Landroid/view/ViewGroup;ILz3/n;)V */
    public static void j(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.B3.ViewInfos$b) arg1).getConfig();
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.C3.DefaultActInflater) self).g(arg2, arg3, o0, arg4);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.B3.ViewInfos$x) arg1).a();
                    api.z3.DialogViewExtensions$h.g(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** k(LB3/c;Landroid/view/ViewGroup;ILz3/n;)V */
    public static void k(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        arg4 = api.C3.DefaultActInflater$b.$allocate();
        ((api.C3.DefaultActInflater$b) arg4).$init(self, arg2, arg1);
        arg2 = api.z3.DialogViewExtensions$h.f(arg2, arg3, arg4);
        arg3 = ((api.B3.ViewInfos$x) arg1).a();
        api.z3.DialogViewExtensions$h.g(arg2, arg3);
        ((api.B3.ViewInfos$c) arg1).getViewConfiguration();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** l(LB3/d;Landroid/view/ViewGroup;I)V */
    public static void l(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        o0 = api.android.view.View.$allocate();
        o1 = ((api.android.view.View) arg2).getContext();
        i2 = api.l2.h.d;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        ((api.android.view.View) o0).$init(o1, o3, i4, i2);
        oA3 = ((api.android.view.View) arg2).findViewById(arg3);
        oA3 = bridge.Runtime.cast(oA3, api.android.widget.LinearLayout.class);
        arg2 = ((api.android.view.View) arg2).getContext();
        i1 = api.l2.h.d;
        i2 = 0x10100f5;
        o2 = new int[] {i2};
        arg2 = ((api.android.content.Context) arg2).obtainStyledAttributes(i1, o2);
        i1 = -2;
        i1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i4, i1);
        ((api.android.content.res.TypedArray) arg2).recycle();
        arg2 = api.android.view.ViewGroup$LayoutParams.$allocate();
        i2 = -1;
        ((api.android.view.ViewGroup$LayoutParams) arg2).$init(i2, i1);
        ((api.android.view.ViewGroup) oA3).addView(o0, arg2);
        iA2 = api.l2.h.d;
        api.T3.ApplyConfigExtensions.f(o0, iA2);
        iA1 = ((api.B3.ViewInfos$x) arg1).a();
        api.z3.DialogViewExtensions$h.g(o0, iA1);
        return;
    }

    /** m(LB3/e;Landroid/view/ViewGroup;ILz3/n;)V */
    public static void m(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.B3.ViewInfos$e) arg1).getStyleId();
        ((api.B3.ViewInfos$e) arg1).getViewPackager();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** n(LB3/f;Landroid/view/ViewGroup;ILz3/n;)V */
    public static void n(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        arg4 = api.C3.DefaultActInflater$a.$allocate();
        ((api.C3.DefaultActInflater$a) arg4).$init(self, arg2, arg1);
        arg2 = api.z3.DialogViewExtensions$h.f(arg2, arg3, arg4);
        arg3 = ((api.B3.ViewInfos$x) arg1).a();
        api.z3.DialogViewExtensions$h.g(arg2, arg3);
        ((api.B3.ViewInfos$f) arg1).getViewConfiguration();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** o(LB3/g;Landroid/view/ViewGroup;I)V */
    public static void o(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i2 = ((api.B3.ViewInfos$g) arg1).getStyleId();
                    o0 = ((api.B3.ViewInfos$g) arg1).getTextLambda();
                    o3 = ((api.e4.TextLambdaHolder) o0).f();
                    i5 = 16;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = arg2;
                    i1 = arg3;
                    arg2 = api.z3.DialogViewExtensions$h.e(o0, i1, i2, o3, i4, i5, o6);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.B3.ViewInfos$x) arg1).a();
                    api.z3.DialogViewExtensions$h.g(arg2, arg3);
                    iA1 = ((api.B3.ViewInfos$g) arg1).getStyleId();
                    api.T3.ApplyConfigExtensions.c(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** p(Landroid/view/ViewGroup;I)V */
    public static void p(Object self, Object dialogLayout, int containerId) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    dialogLayout = ((api.android.view.View) dialogLayout).findViewById(containerId);
                    if (dialogLayout == null) { block = 2; continue; }
                case 1:
                    containerId = 0;
                    oA2 = null;
                    oA2 = new api.android.view.View[containerId];
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    api.T3.ShadowExtensions$n.f(dialogLayout, oA2, o1, i0, o1);
                case 2:
                    return;
            }
        }
    }
}
