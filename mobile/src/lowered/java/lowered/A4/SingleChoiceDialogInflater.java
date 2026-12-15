package lowered.A4;

/** SingleChoiceDialogInflater.kt (A4.C) */
public final class SingleChoiceDialogInflater {
    public int layoutId;
    /** LA4/z; */
    public Object recyclerViewInfo;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = api.y4.DialogType.SingleChoice;
        ((api.A4.DialogInflater) self).$init(o0, context);
        iA1 = api.i3.g.w;
        ((api.A4.SingleChoiceDialogInflater) self).layoutId = iA1;
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A4.DialogInflater) self).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.A4.DialogInflater) self).j();
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.B0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    o0 = ((api.A4.SingleChoiceDialogInflater) self).recyclerViewInfo;
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.D0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    block = 4; continue;
                case 2:
                    o0 = ((api.A4.DialogInflater) self).j();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.A4.SingleChoiceDialogInflater) self).recyclerViewInfo;
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.D0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                case 4:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = ((api.A4.DialogInflater) self).e();
        o1 = api.A4.ViewContainers$B.$allocate();
        o2 = ((api.A4.DialogInflater) self).q();
        o3 = ((api.A4.DialogInflater) self).j();
        o4 = ((api.A4.SingleChoiceDialogInflater) self).recyclerViewInfo;
        i5 = 3;
        o5 = new api.A4.ViewInfos$F[i5];
        i6 = 0;
        o6 = null;
        ((Object[]) o5)[i6] = o2;
        i2 = 1;
        ((Object[]) o5)[i2] = o3;
        i2 = 2;
        ((Object[]) o5)[i2] = o4;
        ((api.A4.ViewContainers$B) o1).$init(o5);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** i()I */
    public static int getLayoutId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.SingleChoiceDialogInflater) self).layoutId;
        return i0;
    }

    /** t(Landroid/view/ViewGroup;Ly4/b;Lt7/a;Lt7/a;)V */
    public static void t(Object self, Object rootView, Object dialogInterface, Object dismissWithAnimation, Object dismissImmediately) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootView";
                    api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
                    o0 = "dialogInterface";
                    api.kotlin.jvm.internal.Intrinsics.g(dialogInterface, o0);
                    o0 = "dismissWithAnimation";
                    api.kotlin.jvm.internal.Intrinsics.g(dismissWithAnimation, o0);
                    o0 = "dismissImmediately";
                    api.kotlin.jvm.internal.Intrinsics.g(dismissImmediately, o0);
                    o0 = ((api.A4.DialogInflater) self).e();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.A4.ViewContainers$E.class);
                    o2 = ((api.A4.ViewContainers$E) o1).b();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.A4.ViewInfos$F.class);
                    i4 = (o3 instanceof api.A4.ViewInfos$D ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.A4.ViewInfos$D.class);
                    i4 = ((api.A4.ViewContainers$E) o1).a();
                    ((api.A4.DialogInflater) self).s(o3, rootView, i4);
                    block = 3; continue;
                case 6:
                    i4 = (o3 instanceof api.A4.ViewInfos$x ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.A4.ViewInfos$x.class);
                    i4 = ((api.A4.ViewContainers$E) o1).a();
                    ((api.A4.DialogInflater) self).r(o3, rootView, i4, dialogInterface);
                    block = 3; continue;
                case 8:
                    i4 = (o3 instanceof api.A4.ViewInfos$z ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.A4.ViewInfos$z.class);
                    i4 = ((api.A4.ViewContainers$E) o1).a();
                    ((api.A4.SingleChoiceDialogInflater) self).y(o3, rootView, i4, dialogInterface);
                    block = 3; continue;
                case 10:
                    o4 = api.A4.DialogInflater.h();
                    o3 = ((api.A4.ViewInfos$F) o3).b();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unknown element type ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).warn(o3);
                    block = 3; continue;
                case 11:
                    api.y4.DialogViewExtensions$j.m(rootView);
                    api.y4.DialogViewExtensions$j.c(rootView, dismissImmediately);
                    iA2 = api.i3.f.x;
                    dialogInterface = ((api.android.view.View) rootView).findViewById(iA2);
                    dismissImmediately = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(dialogInterface, dismissImmediately);
                    dialogInterface = bridge.Runtime.cast(dialogInterface, api.android.view.ViewGroup.class);
                    iA4 = ((api.A4.DialogInflater) self).p();
                    api.y4.DialogViewExtensions$j.k(dialogInterface, iA4);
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
                    iA2 = ((api.A4.DialogInflater) self).d();
                    api.y4.DialogViewExtensions$j.i(rootView, iA2, dismissWithAnimation);
                case 16:
                    return;
            }
        }
    }

    /** v(LC4/j;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.SettingsBundle$m.class);
        ((api.A4.SingleChoiceDialogInflater) self).z(arg1);
        return;
    }

    /** y(LA4/z;Landroid/view/ViewGroup;ILy4/b;)V */
    public static void y(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0, iA4 = 0;
        o0 = api.A4.SingleChoiceDialogInflater$b.$allocate();
        ((api.A4.SingleChoiceDialogInflater$b) o0).$init(arg2);
        arg2 = api.y4.DialogViewExtensions$j.f(arg2, arg3, o0);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
        arg3 = 0;
        oA3 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) arg2).setClipToPadding(arg3);
        ((api.android.view.ViewGroup) arg2).setClipChildren(arg3);
        arg3 = ((api.A4.ViewInfos$F) arg1).a();
        api.y4.DialogViewExtensions$j.g(arg2, arg3);
        oA3 = api.A4.SingleChoiceDialogInflater$a.$allocate();
        ((api.A4.SingleChoiceDialogInflater$a) oA3).$init(arg1, arg4);
        iA1 = 2;
        iA4 = 0;
        arg4 = null;
        api.N4.LinearRecyclerPackager$K.d(arg2, arg4, oA3, iA1, arg4);
        return;
    }

    /** z(LC4/m;)V */
    public static void z(Object self, Object settingsBundle) throws Throwable {
        Object o0 = null;
        o0 = "settingsBundle";
        api.kotlin.jvm.internal.Intrinsics.g(settingsBundle, o0);
        o0 = api.A4.ViewInfos$z.$allocate();
        settingsBundle = ((api.C4.SettingsBundle$m) settingsBundle).k();
        ((api.A4.ViewInfos$z) o0).$init(settingsBundle);
        ((api.A4.SingleChoiceDialogInflater) self).recyclerViewInfo = o0;
        return;
    }
}
