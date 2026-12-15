package lowered.A4;

/** DefaultDialogInflater.kt (A4.t) */
public final class DefaultDialogInflater {
    /** LA4/t$b; */
    public static Object w;
    /** LC3/n; */
    public static Object x;
    public boolean compactScrollButtons;
    public boolean compactRearrangePreview;
    public boolean buttonsAbove;
    /** LA4/y; */
    public Object previewInfo;
    /** LA4/l; */
    public Object customViewInfo;
    /** LA4/t$a; */
    public Object buttonsInfo;
    /** LA4/w; */
    public Object inflaterHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A4.DefaultDialogInflater$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A4.DefaultDialogInflater$b) o0).$init(o1);
        api.A4.DefaultDialogInflater.w = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.A4.DefaultDialogInflater.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.A4.DefaultDialogInflater.x = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = api.y4.DialogType.Default;
        ((api.A4.DialogInflater) self).$init(o0, context);
        i0 = api.i3.b.v0;
        i1 = 0;
        o1 = null;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i0 = api.y3.BooleanExtensions.b(context, i0, i1, i2, o3);
        ((api.A4.DefaultDialogInflater) self).compactScrollButtons = i0;
        i0 = api.i3.b.u0;
        iA1 = api.y3.BooleanExtensions.b(context, i0, i1, i2, o3);
        ((api.A4.DefaultDialogInflater) self).compactRearrangePreview = iA1;
        context = api.A4.LayoutInflaterHolder.$allocate();
        ((api.A4.LayoutInflaterHolder) context).$init();
        ((api.A4.DefaultDialogInflater) self).inflaterHolder = context;
        return;
    }

    /** A()LC3/n; */
    public static Object A() throws Throwable {
        Object o0 = null;
        o0 = api.A4.DefaultDialogInflater.x;
        return o0;
    }

    /** C(LD4/c;Ly4/b;LD4/m;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "$config";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$dialogInterface";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$progress";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        arg1 = ((api.D4.Buttons$c) arg1).b();
        ((api.y4.DialogInterface$b) arg1).a(arg2, arg3);
        return;
    }

    /** y(LD4/c;Ly4/b;LD4/m;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.A4.DefaultDialogInflater.C(arg1, arg2, arg3, arg4);
        return;
    }

    /** z(LA4/t;)LA4/w; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.A4.DefaultDialogInflater) arg1).inflaterHolder;
        return arg1;
    }

    /** B(Landroid/view/ViewGroup;ILD4/c;Ly4/b;)Landroid/widget/Button; */
    public static Object B(Object self, Object parent, int containerId, Object config, Object dialogInterface) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, i11 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D4.Buttons$c) config).h();
                    o0 = ((api.i5.TextLambdaHolder) o0).k();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    i2 = ((api.D4.Buttons$c) config).g();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    o2 = ((api.D4.Buttons$c) config).f();
                    o6 = ((api.i5.TextLambdaHolder) o2).k();
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.random());
                    i4 = 0x7fffffff;
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
                    i9 = (int) Double.longBitsToDouble(l2);
                    o10 = api.android.widget.Button.$allocate();
                    o2 = ((api.android.view.View) parent).getContext();
                    i3 = ((api.D4.Buttons$c) config).g();
                    i11 = 0;
                    o11 = null;
                    ((api.android.widget.Button) o10).$init(o2, o1, i11, i3);
                    ((api.android.view.View) o10).setId(i9);
                    o12 = api.D4.DialogProgressAnimation$m.$allocate();
                    o3 = ((api.D4.Buttons$c) config).d();
                    i7 = ((api.D4.Buttons$c) config).e();
                    o8 = ((api.D4.Buttons$c) config).a();
                    o1 = o12;
                    o2 = parent;
                    o4 = o10;
                    o5 = o0;
                    ((api.D4.DialogProgressAnimation$m) o1).$init(o2, o3, o4, o5, o6, i7, o8);
                    o1 = api.androidx.constraintlayout.widget.ConstraintLayout.$allocate();
                    o2 = ((api.android.view.View) parent).getContext();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o1).$init(o2);
                    o2 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
                    i3 = -1;
                    i4 = -2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).$init(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).topToTop = i11;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).bottomToBottom = i11;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).startToStart = i11;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).endToEnd = i11;
                    o3 = api.e7.Unit.a;
                    ((api.android.view.ViewGroup) o1).addView(o10, o2);
                    o2 = ((api.android.view.View) parent).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i4 = api.i3.b.q0;
                    i2 = api.y3.DimensionExtensions.d(o2, i4);
                    o4 = ((api.android.view.View) parent).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    i3 = api.i3.b.p0;
                    i3 = api.y3.DimensionExtensions.d(o4, i3);
                    o4 = ((api.D4.DialogProgressAnimation$m) o12).getProgressBar();
                    o5 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).$init(i2, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).topToTop = i9;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).bottomToBottom = i9;
                    o2 = ((api.D4.Buttons$c) config).d();
                    o6 = api.A4.DefaultDialogInflater$c.a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o6)[i2];
                    i6 = 1;
                    if (i2 == i6) { block = 11; continue; }
                case 6:
                    i6 = 2;
                    if (i2 == i6) { block = 10; continue; }
                case 7:
                    i6 = 3;
                    if (i2 == i6) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).startToStart = i9;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).endToEnd = i9;
                    block = 12; continue;
                case 10:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).endToEnd = i9;
                    block = 12; continue;
                case 11:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).startToStart = i9;
                case 12:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o5).setMargins(i3, i11, i3, i11);
                    ((api.android.view.ViewGroup) o1).addView(o4, o5);
                    o2 = ((api.D4.DialogProgressAnimation$m) o12).getProgressBar();
                    ((api.android.view.View) o2).requestLayout();
                    o2 = api.A4.DefaultDialogInflater$d.$allocate();
                    ((api.A4.DefaultDialogInflater$d) o2).$init(o1);
                    o1 = parent;
                    i3 = containerId;
                    api.y4.DialogViewExtensions$j.f(parent, containerId, o2);
                    ((api.android.widget.TextView) o10).setText(o0);
                    i0 = ((api.D4.Buttons$c) config).g();
                    api.W4.ApplyConfigExtensions.f(o10, i0);
                    o0 = api.A4.s.$allocate();
                    o1 = config;
                    o2 = dialogInterface;
                    ((api.A4.s) o0).$init(o1, o2, o12);
                    ((api.android.view.View) o10).setOnClickListener(o0);
                    return o10;
                case 13:
                    return o1;
            }
        }
    }

    /** D(LD4/g;)LA4/t$a; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D4.Buttons$g) arg1).getUserOrder();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    o0 = api.A4.Comparisons$e.$allocate();
                    ((api.A4.Comparisons$e) o0).$init();
                    api.f7.q.B(arg1, o0);
                case 3:
                    o0 = api.A4.DefaultDialogInflater$a.$allocate();
                    ((api.A4.DefaultDialogInflater$a) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                    i2 = 0;
                    o2 = null;
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = i2 + 1;
                    if (i2 >= 0) { block = 7; continue; }
                case 6:
                    api.f7.q.w();
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.D4.Buttons$c.class);
                    o5 = api.A4.ViewInfos$k.$allocate();
                    ((api.A4.ViewInfos$k) o5).$init(o3);
                    ((api.java.util.AbstractCollection) o0).add(o5);
                    i3 = api.f7.q.o(arg1);
                    if (i2 == i3) { block = 10; continue; }
                case 8:
                    i2 = ((api.D4.Buttons$g) arg1).getEnableDividers();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.A4.ViewInfos$v.$allocate();
                    ((api.A4.ViewInfos$v) o2).$init();
                    ((api.java.util.AbstractCollection) o0).add(o2);
                case 10:
                    i2 = i4;
                    block = 4; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** E(LA4/y;LA4/D;LA4/x;LA4/l;Ljava/util/List;)V */
    public static void E(Object self, Object preview, Object title, Object message, Object customView, Object buttons) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A4.DialogInflater) self).e();
                    o1 = api.A4.ViewContainers$p.$allocate();
                    o2 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i3 = 5;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).$init(i3);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).a(preview);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).a(title);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).a(message);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).a(customView);
                    iA1 = 0;
                    preview = null;
                    if (buttons == null) { block = 2; continue; }
                case 1:
                    title = new api.A4.ViewInfos$F[iA1];
                    title = ((api.java.util.Collection) buttons).toArray(title);
                    title = bridge.Runtime.cast(title, api.A4.ViewInfos$F[].class);
                    if (title != null) { block = 3; continue; }
                case 2:
                    title = new api.A4.ViewInfos$F[iA1];
                case 3:
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).b(title);
                    iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o2).c();
                    preview = new api.A4.ViewInfos$F[iA1];
                    preview = ((api.kotlin.jvm.internal.SpreadBuilder) o2).d(preview);
                    preview = bridge.Runtime.cast(preview, api.A4.ViewInfos$F[].class);
                    ((api.A4.ViewContainers$p) o1).$init(preview);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** F(LA4/y;LA4/D;LA4/x;LA4/l;Ljava/util/List;)V */
    public static void F(Object self, Object preview, Object title, Object message, Object customView, Object buttons) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A4.DialogInflater) self).e();
                    o1 = api.A4.ViewContainers$r.$allocate();
                    i2 = 4;
                    o2 = new api.A4.ViewInfos$F[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = preview;
                    iA1 = 1;
                    ((Object[]) o2)[iA1] = title;
                    iA1 = 2;
                    ((Object[]) o2)[iA1] = message;
                    iA1 = 3;
                    ((Object[]) o2)[iA1] = customView;
                    ((api.A4.ViewContainers$r) o1).$init(o2);
                    ((api.java.util.ArrayList) o0).add(o1);
                    preview = ((api.A4.DialogInflater) self).e();
                    title = api.A4.ViewContainers$q.$allocate();
                    if (buttons == null) { block = 2; continue; }
                case 1:
                    message = new api.A4.ViewInfos$F[i3];
                    message = ((api.java.util.Collection) buttons).toArray(message);
                    message = bridge.Runtime.cast(message, api.A4.ViewInfos$F[].class);
                    if (message != null) { block = 3; continue; }
                case 2:
                    message = new api.A4.ViewInfos$F[i3];
                case 3:
                    iA4 = java.lang.reflect.Array.getLength(message);
                    message = api.java.util.Arrays.copyOf(message, iA4);
                    message = bridge.Runtime.cast(message, api.A4.ViewInfos$F[].class);
                    ((api.A4.ViewContainers$q) title).$init(message);
                    ((api.java.util.ArrayList) preview).add(title);
                    return;
            }
        }
    }

    /** G(Landroid/view/View;)I */
    public static int G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        o0 = api.kotlin.jvm.internal.Ref$E.$allocate();
        ((api.kotlin.jvm.internal.Ref$E) o0).$init();
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
        iA1 = 0x10100f5;
        o3 = new int[] {iA1};
        i5 = api.i3.i.d;
        o6 = api.A4.DefaultDialogInflater$f.$allocate();
        ((api.A4.DefaultDialogInflater$f) o6).$init(o0);
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        api.y3.ResourceExtensions.d(o1, o2, o3, i4, i5, o6);
        iA1 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
        return iA1;
    }

    /** H(LA4/y;Landroid/view/ViewGroup;ILy4/b;)Landroid/view/View; */
    public static Object H(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A4.DefaultDialogInflater$g.$allocate();
                    ((api.A4.DefaultDialogInflater$g) o0).$init(self, arg2, arg1);
                    arg2 = api.y4.DialogViewExtensions$j.f(arg2, arg3, o0);
                    arg1 = ((api.A4.ViewInfos$y) arg1).getViewConfiguration();
                    arg1 = ((api.D4.ViewConfiguration$r) arg1).a();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.D4.ViewConfiguration$i) arg1).a(arg2, arg4);
                case 2:
                    return arg2;
            }
        }
    }

    /** I(LA4/k;Landroid/view/ViewGroup;ILy4/b;)V */
    public static void I(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A4.ViewInfos$k) arg1).getConfig();
                    arg2 = ((api.A4.DefaultDialogInflater) self).B(arg2, arg3, o0, arg4);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.A4.ViewInfos$F) arg1).a();
                    api.y4.DialogViewExtensions$j.g(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** J(LA4/l;Landroid/view/ViewGroup;ILy4/b;)V */
    public static void J(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A4.DefaultDialogInflater$h.$allocate();
                    ((api.A4.DefaultDialogInflater$h) o0).$init(self, arg2, arg1);
                    arg2 = api.y4.DialogViewExtensions$j.f(arg2, arg3, o0);
                    oA3 = ((api.A4.ViewInfos$l) arg1).getViewConfiguration();
                    oA3 = ((api.D4.ViewConfiguration$r) oA3).a();
                    if (oA3 == null) { block = 2; continue; }
                case 1:
                    ((api.D4.ViewConfiguration$i) oA3).a(arg2, arg4);
                case 2:
                    iA1 = ((api.A4.ViewInfos$F) arg1).a();
                    api.y4.DialogViewExtensions$j.g(arg2, iA1);
                    return;
            }
        }
    }

    /** K(LA4/v;Landroid/view/ViewGroup;I)V */
    public static void K(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        o0 = api.android.view.View.$allocate();
        o1 = ((api.android.view.View) arg2).getContext();
        i2 = 0;
        o2 = null;
        i3 = api.i3.i.d;
        i4 = 0;
        o4 = null;
        ((api.android.view.View) o0).$init(o1, o4, i2, i3);
        oA3 = ((api.android.view.View) arg2).findViewById(arg3);
        oA3 = bridge.Runtime.cast(oA3, api.android.widget.LinearLayout.class);
        o1 = api.android.view.ViewGroup$LayoutParams.$allocate();
        i2 = -1;
        iA2 = ((api.A4.DefaultDialogInflater) self).G(arg2);
        ((api.android.view.ViewGroup$LayoutParams) o1).$init(i2, iA2);
        ((api.android.view.ViewGroup) oA3).addView(o0, o1);
        iA2 = api.i3.i.d;
        api.W4.ApplyConfigExtensions.f(o0, iA2);
        iA1 = ((api.A4.ViewInfos$F) arg1).a();
        api.y4.DialogViewExtensions$j.g(o0, iA1);
        return;
    }

    /** L(LC4/d;)V */
    public static void L(Object self, Object settingsBundle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "settingsBundle";
                    api.kotlin.jvm.internal.Intrinsics.g(settingsBundle, o0);
                    o0 = ((api.C4.SettingsBundle$d) settingsBundle).l();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.D4.ViewConfiguration$r) o0).c();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = ((api.A4.DefaultDialogInflater) self).compactScrollButtons;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.A4.DialogInflater) self).f();
                    i0 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.a(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    block = 7; continue;
                case 6:
                    o0 = ((api.C4.SettingsBundle$d) settingsBundle).k();
                    i1 = ((api.D4.Buttons$g) o0).getButtonsAbove();
                case 7:
                    ((api.A4.DefaultDialogInflater) self).buttonsAbove = i1;
                    o0 = ((api.C4.SettingsBundle$d) settingsBundle).m();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o2 = api.A4.ViewInfos$y.$allocate();
                    ((api.A4.ViewInfos$y) o2).$init(o0);
                    block = 10; continue;
                case 9:
                    o2 = o1;
                case 10:
                    ((api.A4.DefaultDialogInflater) self).previewInfo = o2;
                    o0 = ((api.C4.SettingsBundle$d) settingsBundle).l();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.A4.ViewInfos$l.$allocate();
                    ((api.A4.ViewInfos$l) o1).$init(o0);
                case 12:
                    ((api.A4.DefaultDialogInflater) self).customViewInfo = o1;
                    settingsBundle = ((api.C4.SettingsBundle$d) settingsBundle).k();
                    settingsBundle = ((api.A4.DefaultDialogInflater) self).D(settingsBundle);
                    ((api.A4.DefaultDialogInflater) self).buttonsInfo = settingsBundle;
                    return;
            }
        }
    }

    /** M(Landroid/view/ViewGroup;I)V */
    public static void M(Object self, Object dialogLayout, int containerId) throws Throwable {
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
                    api.W4.ShadowExtensions$o.f(dialogLayout, o0, oA2, i1, oA2);
                case 8:
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A4.DefaultDialogInflater) self).previewInfo;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.A4.DialogInflater) self).q();
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.C0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    o0 = ((api.A4.DialogInflater) self).j();
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.B0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    o0 = ((api.A4.DefaultDialogInflater) self).customViewInfo;
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.z0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    o0 = ((api.A4.DefaultDialogInflater) self).buttonsInfo;
                    if (o0 == null) { block = 14; continue; }
                case 2:
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.A4.DefaultDialogInflater$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 3:
                    o0 = ((api.A4.DialogInflater) self).q();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.A4.DialogInflater) self).j();
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.B0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    o0 = ((api.A4.DefaultDialogInflater) self).customViewInfo;
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.z0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    o0 = ((api.A4.DefaultDialogInflater) self).buttonsInfo;
                    if (o0 == null) { block = 14; continue; }
                case 5:
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.A4.DefaultDialogInflater$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 6:
                    o0 = ((api.A4.DialogInflater) self).j();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.A4.DefaultDialogInflater) self).customViewInfo;
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.z0;
                    ((api.A4.DialogInflater) self).x(o0, o1, i2);
                    o0 = ((api.A4.DefaultDialogInflater) self).buttonsInfo;
                    if (o0 == null) { block = 14; continue; }
                case 8:
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.A4.DefaultDialogInflater$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 9:
                    o0 = ((api.A4.DefaultDialogInflater) self).customViewInfo;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o0 = ((api.A4.DefaultDialogInflater) self).buttonsInfo;
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.A4.DefaultDialogInflater$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 12:
                    o0 = ((api.A4.DefaultDialogInflater) self).buttonsInfo;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.A4.DialogInflater) self).f();
                    i2 = 0;
                    o2 = null;
                    i3 = api.i3.b.y0;
                    ((api.A4.DefaultDialogInflater$a) o0).g(o1, i2, i3);
                case 14:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A4.DefaultDialogInflater) self).buttonsAbove;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.A4.DefaultDialogInflater) self).previewInfo;
                    o3 = ((api.A4.DialogInflater) self).q();
                    o4 = ((api.A4.DialogInflater) self).j();
                    o5 = ((api.A4.DefaultDialogInflater) self).customViewInfo;
                    o6 = ((api.A4.DefaultDialogInflater) self).buttonsInfo;
                    o1 = self;
                    ((api.A4.DefaultDialogInflater) o1).F(o2, o3, o4, o5, o6);
                    block = 3; continue;
                case 2:
                    o8 = ((api.A4.DefaultDialogInflater) self).previewInfo;
                    o9 = ((api.A4.DialogInflater) self).q();
                    o10 = ((api.A4.DialogInflater) self).j();
                    o11 = ((api.A4.DefaultDialogInflater) self).customViewInfo;
                    o12 = ((api.A4.DefaultDialogInflater) self).buttonsInfo;
                    o7 = self;
                    ((api.A4.DefaultDialogInflater) o7).E(o8, o9, o10, o11, o12);
                case 3:
                    return;
            }
        }
    }

    /** i()I */
    public static int getLayoutId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A4.DefaultDialogInflater) self).customViewInfo;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.A4.ViewInfos$l) o0).getViewConfiguration();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.D4.ViewConfiguration$r) o0).c();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = api.i3.g.u;
                    block = 7; continue;
                case 4:
                    i0 = ((api.A4.DefaultDialogInflater) self).buttonsAbove;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = api.i3.g.t;
                    block = 7; continue;
                case 6:
                    i0 = api.i3.g.s;
                case 7:
                    return i0;
            }
        }
    }

    /** t(Landroid/view/ViewGroup;Ly4/b;Lt7/a;Lt7/a;)V */
    public static void t(Object self, Object rootView, Object dialogInterface, Object dismissWithAnimation, Object dismissImmediately) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0, iA4 = 0;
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
                    o0 = ((api.android.view.View) rootView).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.a(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.A4.DefaultDialogInflater) self).compactRearrangePreview;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.A4.DefaultDialogInflater) self).previewInfo;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.y4.DialogViewExtensions$j.l(rootView);
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    o2 = ((api.A4.DialogInflater) self).e();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 34; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.A4.ViewContainers$E.class);
                    o4 = ((api.A4.ViewContainers$E) o3).b();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 8:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$F.class);
                    i6 = (o5 instanceof api.A4.ViewInfos$y ? 1 : 0);
                    if (i6 == 0) { block = 14; continue; }
                case 10:
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$y.class);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    i6 = ((api.y4.DialogViewExtensions$k) o0).b();
                    block = 13; continue;
                case 12:
                    i6 = ((api.A4.ViewContainers$E) o3).a();
                case 13:
                    ((api.A4.DefaultDialogInflater) self).H(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 14:
                    i6 = (o5 instanceof api.A4.ViewInfos$D ? 1 : 0);
                    if (i6 == 0) { block = 19; continue; }
                case 15:
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$D.class);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i6 = ((api.y4.DialogViewExtensions$k) o0).a();
                    block = 18; continue;
                case 17:
                    i6 = ((api.A4.ViewContainers$E) o3).a();
                case 18:
                    ((api.A4.DialogInflater) self).s(o5, rootView, i6);
                    block = 8; continue;
                case 19:
                    i6 = (o5 instanceof api.A4.ViewInfos$x ? 1 : 0);
                    if (i6 == 0) { block = 24; continue; }
                case 20:
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$x.class);
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    i6 = ((api.y4.DialogViewExtensions$k) o0).a();
                    block = 23; continue;
                case 22:
                    i6 = ((api.A4.ViewContainers$E) o3).a();
                case 23:
                    ((api.A4.DialogInflater) self).r(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 24:
                    i6 = (o5 instanceof api.A4.ViewInfos$l ? 1 : 0);
                    if (i6 == 0) { block = 29; continue; }
                case 25:
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$l.class);
                    if (o0 == null) { block = 27; continue; }
                case 26:
                    i6 = ((api.y4.DialogViewExtensions$k) o0).a();
                    block = 28; continue;
                case 27:
                    i6 = ((api.A4.ViewContainers$E) o3).a();
                case 28:
                    ((api.A4.DefaultDialogInflater) self).J(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 29:
                    i6 = (o5 instanceof api.A4.ViewInfos$k ? 1 : 0);
                    if (i6 == 0) { block = 31; continue; }
                case 30:
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$k.class);
                    i6 = ((api.A4.ViewContainers$E) o3).a();
                    ((api.A4.DefaultDialogInflater) self).I(o5, rootView, i6, dialogInterface);
                    block = 8; continue;
                case 31:
                    i6 = (o5 instanceof api.A4.ViewInfos$v ? 1 : 0);
                    if (i6 == 0) { block = 33; continue; }
                case 32:
                    o5 = bridge.Runtime.cast(o5, api.A4.ViewInfos$v.class);
                    i6 = ((api.A4.ViewContainers$E) o3).a();
                    ((api.A4.DefaultDialogInflater) self).K(o5, rootView, i6);
                    block = 8; continue;
                case 33:
                    o6 = api.A4.DefaultDialogInflater.x;
                    o5 = ((api.A4.ViewInfos$F) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Unknown element type ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o6).warn(o5);
                    block = 8; continue;
                case 34:
                    api.y4.DialogViewExtensions$j.m(rootView);
                    api.y4.DialogViewExtensions$j.c(rootView, dismissImmediately);
                    iA2 = api.i3.f.B;
                    dialogInterface = ((api.android.view.View) rootView).findViewById(iA2);
                    dismissImmediately = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(dialogInterface, dismissImmediately);
                    dialogInterface = bridge.Runtime.cast(dialogInterface, api.android.view.ViewGroup.class);
                    iA4 = ((api.A4.DialogInflater) self).p();
                    api.y4.DialogViewExtensions$j.k(dialogInterface, iA4);
                    dialogInterface = ((api.android.view.View) rootView).getParent();
                    iA4 = (dialogInterface instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (iA4 == 0) { block = 36; continue; }
                case 35:
                    o1 = dialogInterface;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                case 36:
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    api.y4.DialogViewExtensions$j.n(rootView, o1);
                case 38:
                    if (o1 == null) { block = 40; continue; }
                case 39:
                    iA2 = ((api.A4.DialogInflater) self).d();
                    api.y4.DialogViewExtensions$j.i(o1, iA2, dismissWithAnimation);
                case 40:
                    iA2 = ((api.A4.DefaultDialogInflater) self).buttonsAbove;
                    if (iA2 == 0) { block = 42; continue; }
                case 41:
                    dialogInterface = ((api.A4.DialogInflater) self).e();
                    dialogInterface = api.f7.q.l0(dialogInterface);
                    dialogInterface = bridge.Runtime.cast(dialogInterface, api.A4.ViewContainers$E.class);
                    iA2 = ((api.A4.ViewContainers$E) dialogInterface).a();
                    ((api.A4.DefaultDialogInflater) self).M(rootView, iA2);
                case 42:
                    return;
            }
        }
    }

    /** v(LC4/j;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.SettingsBundle$d.class);
        ((api.A4.DefaultDialogInflater) self).L(arg1);
        return;
    }
}
