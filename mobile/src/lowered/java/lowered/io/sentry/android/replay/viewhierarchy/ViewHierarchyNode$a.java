package lowered.io.sentry.android.replay.viewhierarchy;

/** ViewHierarchyNode.kt (io.sentry.android.replay.viewhierarchy.b$a) */
public final class ViewHierarchyNode$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) self).$init();
        return;
    }

    /** a(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;ILio/sentry/q2;)Lio/sentry/android/replay/viewhierarchy/b; */
    public static Object a(Object self, Object view, Object parent, int distance, Object options) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o9 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o11 = parent;
                    o1 = options;
                    o2 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    o2 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = api.io.sentry.android.replay.util.Views$p.d(view);
                    o3 = ((api.e7.Tuples$n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i14 = ((api.java.lang.Boolean) o3).booleanValue();
                    o2 = ((api.e7.Tuples$n) o2).b();
                    o15 = o2;
                    o15 = bridge.Runtime.cast(o15, api.android.graphics.Rect.class);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o13 = self;
                    if (i14 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) o13).e(o0, o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i12 = i3;
                    block = 4; continue;
                case 3:
                    i12 = i2;
                case 4:
                    i1 = (o0 instanceof api.android.widget.TextView ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    if (o11 == null) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o11).g(i3);
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o1 = ((api.android.widget.TextView) o0).getLayout();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = api.io.sentry.android.replay.util.Views$a.$allocate();
                    ((api.io.sentry.android.replay.util.Views$a) o2).$init(o1);
                    o1 = o2;
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    i2 = ((api.android.widget.TextView) o0).getCurrentTextColor();
                    i2 = api.io.sentry.android.replay.util.Views$p.e(i2);
                    i3 = ((api.android.widget.TextView) o0).getTotalPaddingLeft();
                    i5 = api.io.sentry.android.replay.util.Views$p.getTotalPaddingTopSafe(o0);
                    i6 = Float.floatToRawIntBits(((api.android.view.View) o0).getX());
                    i7 = Float.floatToRawIntBits(((api.android.view.View) o0).getY());
                    i8 = ((api.android.view.View) o0).getWidth();
                    i9 = ((api.android.view.View) o0).getHeight();
                    if (o11 == null) { block = 12; continue; }
                case 11:
                    i4 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) parent).getElevation());
                case 12:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getElevation());
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    o16 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d.$allocate();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i17 = 1;
                    o0 = o16;
                    i4 = i5;
                    i5 = i6;
                    i6 = i7;
                    i7 = i8;
                    i8 = i9;
                    i9 = i10;
                    i10 = distance;
                    o11 = parent;
                    i13 = i17;
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o0).$init(o1, o2, i3, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, i8, Float.intBitsToFloat(i9), i10, o11, i12, i13, i14, o15);
                    return o16;
                case 13:
                    i1 = (o0 instanceof api.android.widget.ImageView ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 14:
                    if (o11 == null) { block = 16; continue; }
                case 15:
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o11).g(i3);
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    i1 = Float.floatToRawIntBits(((api.android.view.View) o0).getX());
                    i5 = Float.floatToRawIntBits(((api.android.view.View) o0).getY());
                    i6 = ((api.android.view.View) o0).getWidth();
                    i7 = ((api.android.view.View) o0).getHeight();
                    if (o11 == null) { block = 18; continue; }
                case 17:
                    i4 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) parent).getElevation());
                case 18:
                    i8 = Float.floatToRawIntBits(((api.android.view.View) o0).getElevation());
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i4));
                    if (i12 == 0) { block = 22; continue; }
                case 19:
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    if (o0 == null) { block = 22; continue; }
                case 20:
                    i0 = api.io.sentry.android.replay.util.Views$p.c(o0);
                    if (i0 != i3) { block = 22; continue; }
                case 21:
                    i9 = i3;
                    block = 23; continue;
                case 22:
                    i9 = i2;
                case 23:
                    o12 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$c.$allocate();
                    i10 = 1;
                    o0 = o12;
                    i2 = i5;
                    i3 = i6;
                    i4 = i7;
                    i5 = i8;
                    i6 = distance;
                    o7 = parent;
                    i8 = i9;
                    i9 = i10;
                    i10 = i14;
                    o11 = o15;
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$c) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), i3, i4, Float.intBitsToFloat(i5), i6, o7, i8, i9, i10, o11);
                    return o12;
                case 24:
                    o13 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$b.$allocate();
                    i1 = Float.floatToRawIntBits(((api.android.view.View) view).getX());
                    i2 = Float.floatToRawIntBits(((api.android.view.View) view).getY());
                    i3 = ((api.android.view.View) view).getWidth();
                    i5 = ((api.android.view.View) view).getHeight();
                    if (o11 == null) { block = 26; continue; }
                case 25:
                    i4 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) parent).getElevation());
                case 26:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) view).getElevation());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    i9 = 0;
                    o9 = null;
                    o0 = o13;
                    i4 = i5;
                    i5 = i6;
                    i6 = distance;
                    o7 = parent;
                    i8 = i12;
                    i10 = i14;
                    o11 = o15;
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$b) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), i3, i4, Float.intBitsToFloat(i5), i6, o7, i8, i9, i10, o11);
                    return o13;
            }
        }
    }

    /** b(Ljava/lang/Class;Ljava/util/Set;)Z */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.Class) arg1).getName();
                    i0 = ((api.java.util.Set) arg2).contains(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    block = 0; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** c(Landroid/view/View;Lio/sentry/q2;)Z */
    public static int c(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                    arg2 = ((api.io.sentry.ExperimentalOptions) arg2).a();
                    arg2 = ((api.io.sentry.SentryReplayOptions) arg2).f();
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** d(Landroid/view/ViewParent;Lio/sentry/q2;)Z */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                    arg2 = ((api.io.sentry.ExperimentalOptions) arg2).a();
                    arg2 = ((api.io.sentry.SentryReplayOptions) arg2).m();
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** e(Landroid/view/View;Lio/sentry/q2;)Z */
    public static int e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getTag();
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    i1 = 2;
                    o3 = "this as java.lang.String).toLowerCase(Locale.ROOT)";
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o6 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o6 = "sentry-unmask";
                    i0 = api.N8.o.P(o0, o6, i5, i1, o2);
                    if (i0 != i4) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = api.io.sentry.android.replay.e.a;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o6 = "unmask";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o6);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i5;
                case 9:
                    o0 = ((api.android.view.View) arg1).getTag();
                    i6 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 12; continue;
                case 11:
                    o0 = o2;
                case 12:
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o6 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o3 = "sentry-mask";
                    i0 = api.N8.o.P(o0, o3, i5, i1, o2);
                    if (i0 != i4) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = api.io.sentry.android.replay.e.a;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o1 = "mask";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    return i4;
                case 18:
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) self).c(arg1, arg2);
                    if (i0 != 0) { block = 22; continue; }
                case 19:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 == null) { block = 22; continue; }
                case 20:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o1 = "this.parent";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) self).d(o0, arg2);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    return i5;
                case 22:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                    o1 = ((api.io.sentry.ExperimentalOptions) o1).a();
                    o1 = ((api.io.sentry.SentryReplayOptions) o1).l();
                    o2 = "options.experimental.ses\u2026nReplay.unmaskViewClasses";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) self).b(o0, o1);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    return i5;
                case 24:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                    arg2 = ((api.io.sentry.ExperimentalOptions) arg2).a();
                    arg2 = ((api.io.sentry.SentryReplayOptions) arg2).e();
                    o0 = "options.experimental.sessionReplay.maskViewClasses";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    iA1 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$a) self).b(arg1, arg2);
                    return iA1;
            }
        }
    }
}
