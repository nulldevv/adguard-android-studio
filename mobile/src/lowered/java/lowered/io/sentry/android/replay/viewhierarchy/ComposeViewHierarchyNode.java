package lowered.io.sentry.android.replay.viewhierarchy;

/** ComposeViewHierarchyNode.kt (io.sentry.android.replay.viewhierarchy.a) */
public final class ComposeViewHierarchyNode {
    /** Lio/sentry/android/replay/viewhierarchy/a; */
    public static Object a;
    /** Landroidx/compose/ui/layout/LayoutCoordinates; */
    public static Object _rootCoordinates;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode.$allocate();
        ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) o0).$init();
        api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;IZLio/sentry/q2;)Lio/sentry/android/replay/viewhierarchy/b; */
    public static Object a(Object self, Object node, Object parent, int distance, int isComposeRoot, Object options) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        long l3 = 0L, l9 = 0L, l10 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = node;
                    o12 = parent;
                    o2 = options;
                    i3 = ((api.androidx.compose.ui.node.LayoutNode) node).isPlaced();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 72; continue; }
                case 1:
                    i3 = ((api.androidx.compose.ui.node.LayoutNode) node).isAttached();
                    if (i3 == 0) { block = 72; continue; }
                case 2:
                    if (isComposeRoot == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.androidx.compose.ui.node.LayoutNode) node).getCoordinates();
                    o3 = api.androidx.compose.ui.layout.LayoutCoordinatesKt.findRootCoordinates(o3);
                    api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode._rootCoordinates = o3;
                case 4:
                    o3 = ((api.androidx.compose.ui.node.LayoutNode) node).getCollapsedSemantics$ui_release();
                    o5 = ((api.androidx.compose.ui.node.LayoutNode) node).getCoordinates();
                    o6 = api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode._rootCoordinates;
                    o15 = api.io.sentry.android.replay.util.Nodes$j.a(o5, o6);
                    o5 = ((api.androidx.compose.ui.node.LayoutNode) node).getOuterCoordinator$ui_release();
                    i5 = ((api.androidx.compose.ui.node.NodeCoordinator) o5).isTransparent();
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    if (i5 != 0) { block = 10; continue; }
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o5 = api.androidx.compose.ui.semantics.SemanticsProperties.INSTANCE;
                    o5 = ((api.androidx.compose.ui.semantics.SemanticsProperties) o5).getInvisibleToUser();
                    i5 = ((api.androidx.compose.ui.semantics.SemanticsConfiguration) o3).contains(o5);
                    if (i5 != 0) { block = 10; continue; }
                case 7:
                    i5 = ((api.android.graphics.Rect) o15).height();
                    if (i5 <= 0) { block = 10; continue; }
                case 8:
                    i5 = ((api.android.graphics.Rect) o15).width();
                    if (i5 <= 0) { block = 10; continue; }
                case 9:
                    i16 = i7;
                    block = 11; continue;
                case 10:
                    i16 = i6;
                case 11:
                    if (o3 == null) { block = 14; continue; }
                case 12:
                    o5 = api.androidx.compose.ui.semantics.SemanticsActions.INSTANCE;
                    o5 = ((api.androidx.compose.ui.semantics.SemanticsActions) o5).getSetText();
                    i5 = ((api.androidx.compose.ui.semantics.SemanticsConfiguration) o3).contains(o5);
                    if (i5 != i7) { block = 14; continue; }
                case 13:
                    i5 = i7;
                    block = 15; continue;
                case 14:
                    i5 = i6;
                case 15:
                    i8 = 0;
                    o8 = null;
                    if (o3 == null) { block = 18; continue; }
                case 16:
                    o9 = api.androidx.compose.ui.semantics.SemanticsProperties.INSTANCE;
                    o9 = ((api.androidx.compose.ui.semantics.SemanticsProperties) o9).getText();
                    i9 = ((api.androidx.compose.ui.semantics.SemanticsConfiguration) o3).contains(o9);
                    if (i9 != i7) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    if (i5 == 0) { block = 49; continue; }
                case 19:
                    if (i16 == 0) { block = 22; continue; }
                case 20:
                    i2 = ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) o0).d(o1, i6, o2);
                    if (i2 == 0) { block = 22; continue; }
                case 21:
                    i13 = i7;
                    block = 23; continue;
                case 22:
                    i13 = i6;
                case 23:
                    if (o12 == null) { block = 25; continue; }
                case 24:
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o12).g(i7);
                case 25:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    if (o3 == null) { block = 29; continue; }
                case 26:
                    o6 = api.androidx.compose.ui.semantics.SemanticsActions.INSTANCE;
                    o6 = ((api.androidx.compose.ui.semantics.SemanticsActions) o6).getGetTextLayoutResult();
                    o3 = api.androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(o3, o6);
                    o3 = bridge.Runtime.cast(o3, api.androidx.compose.ui.semantics.AccessibilityAction.class);
                    if (o3 == null) { block = 29; continue; }
                case 27:
                    o3 = ((api.androidx.compose.ui.semantics.AccessibilityAction) o3).getAction();
                    o3 = bridge.Runtime.cast(o3, api.kotlin.jvm.functions.Function1.class);
                    if (o3 == null) { block = 29; continue; }
                case 28:
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                case 29:
                    o3 = api.io.sentry.android.replay.util.Nodes$j.c(node);
                    o6 = ((api.io.sentry.android.replay.util.Nodes$n) o3).a();
                    i3 = ((api.io.sentry.android.replay.util.Nodes$n) o3).b();
                    o9 = api.f7.q.n0(o2);
                    o9 = bridge.Runtime.cast(o9, api.androidx.compose.ui.text.TextLayoutResult.class);
                    if (o9 == null) { block = 33; continue; }
                case 30:
                    o9 = ((api.androidx.compose.ui.text.TextLayoutResult) o9).getLayoutInput();
                    if (o9 == null) { block = 33; continue; }
                case 31:
                    o9 = ((api.androidx.compose.ui.text.TextLayoutInput) o9).getStyle();
                    if (o9 == null) { block = 33; continue; }
                case 32:
                    l9 = ((api.androidx.compose.ui.text.TextStyle) o9).getColor$u002d0d7_KjU();
                    o9 = api.androidx.compose.ui.graphics.Color.box$u002dimpl(l9);
                    block = 34; continue;
                case 33:
                    o9 = o4;
                case 34:
                    if (o9 == null) { block = 37; continue; }
                case 35:
                    l10 = ((api.androidx.compose.ui.graphics.Color) o9).unbox$u002dimpl();
                    o14 = api.androidx.compose.ui.graphics.Color.Companion;
                    l17 = ((api.androidx.compose.ui.graphics.Color$Companion) o14).getUnspecified$u002d0d7_KjU();
                    i10 = Long.compare(l10, l17);
                    if (i10 != 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    o6 = o9;
                case 38:
                    o19 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d.$allocate();
                    i9 = ((api.java.util.Collection) o2).isEmpty();
                    i7 = i7 ^ i9;
                    if (i7 == 0) { block = 41; continue; }
                case 39:
                    if (i5 != 0) { block = 41; continue; }
                case 40:
                    o5 = api.io.sentry.android.replay.util.Nodes$b.$allocate();
                    o2 = api.f7.q.l0(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.compose.ui.text.TextLayoutResult.class);
                    ((api.io.sentry.android.replay.util.Nodes$b) o5).$init(o2, i3);
                    o2 = o5;
                    block = 42; continue;
                case 41:
                    o2 = o4;
                case 42:
                    if (o6 == null) { block = 44; continue; }
                case 43:
                    l3 = ((api.androidx.compose.ui.graphics.Color) o6).unbox$u002dimpl();
                    i3 = api.androidx.compose.ui.graphics.ColorKt.toArgb$u002d8_81llA(l3);
                    i3 = api.io.sentry.android.replay.util.Views$p.e(i3);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 45; continue;
                case 44:
                    o3 = o4;
                case 45:
                    i4 = ((api.android.graphics.Rect) o15).left;
                    i6 = Float.floatToRawIntBits((float) i4);
                    i4 = ((api.android.graphics.Rect) o15).top;
                    i7 = Float.floatToRawIntBits((float) i4);
                    i9 = ((api.androidx.compose.ui.node.LayoutNode) node).getWidth();
                    i10 = ((api.androidx.compose.ui.node.LayoutNode) node).getHeight();
                    if (o12 == null) { block = 47; continue; }
                case 46:
                    i1 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) parent).getElevation());
                    i11 = i1;
                    block = 48; continue;
                case 47:
                    i11 = i8;
                case 48:
                    i17 = 12;
                    i18 = 0;
                    o18 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i14 = 1;
                    o1 = o19;
                    i8 = i9;
                    i9 = i10;
                    i10 = i11;
                    i11 = distance;
                    o12 = parent;
                    oA4 = o15;
                    i15 = i16;
                    o16 = oA4;
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o1).$init(o2, o3, i4, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8, i9, Float.intBitsToFloat(i10), i11, o12, i13, i14, i15, o16, i17, o18);
                    block = 71; continue;
                case 49:
                    oA4 = o15;
                    o3 = api.io.sentry.android.replay.util.Nodes$j.b(node);
                    if (o3 == null) { block = 63; continue; }
                case 50:
                    if (i16 == 0) { block = 53; continue; }
                case 51:
                    i2 = ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) o0).d(o1, i7, o2);
                    if (i2 == 0) { block = 53; continue; }
                case 52:
                    i2 = i7;
                    block = 54; continue;
                case 53:
                    i2 = i6;
                case 54:
                    if (o12 == null) { block = 56; continue; }
                case 55:
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o12).g(i7);
                case 56:
                    o13 = oA4;
                    i4 = ((api.android.graphics.Rect) o13).left;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = ((api.android.graphics.Rect) o13).top;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i9 = ((api.androidx.compose.ui.node.LayoutNode) node).getWidth();
                    i10 = ((api.androidx.compose.ui.node.LayoutNode) node).getHeight();
                    if (o12 == null) { block = 58; continue; }
                case 57:
                    i1 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) parent).getElevation());
                    i8 = i1;
                case 58:
                    if (i2 == 0) { block = 61; continue; }
                case 59:
                    i1 = api.io.sentry.android.replay.util.Nodes$j.d(o3);
                    if (i1 == 0) { block = 61; continue; }
                case 60:
                    i11 = i7;
                    block = 62; continue;
                case 61:
                    i11 = i6;
                case 62:
                    o19 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$c.$allocate();
                    i14 = 1;
                    o1 = o19;
                    i2 = i4;
                    i3 = i5;
                    i4 = i9;
                    i5 = i10;
                    i6 = i8;
                    i7 = distance;
                    o8 = parent;
                    i9 = i11;
                    i10 = i14;
                    i11 = i16;
                    o12 = o13;
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$c) o1).$init(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5, Float.intBitsToFloat(i6), i7, o8, i9, i10, i11, o12);
                    block = 71; continue;
                case 63:
                    o13 = oA4;
                    if (i16 == 0) { block = 66; continue; }
                case 64:
                    i2 = ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) o0).d(o1, i6, o2);
                    if (i2 == 0) { block = 66; continue; }
                case 65:
                    i9 = i7;
                    block = 67; continue;
                case 66:
                    i9 = i6;
                case 67:
                    o19 = api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$b.$allocate();
                    i2 = ((api.android.graphics.Rect) o13).left;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = ((api.android.graphics.Rect) o13).top;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = ((api.androidx.compose.ui.node.LayoutNode) node).getWidth();
                    i5 = ((api.androidx.compose.ui.node.LayoutNode) node).getHeight();
                    if (o12 == null) { block = 69; continue; }
                case 68:
                    i1 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) parent).getElevation());
                    i6 = i1;
                    block = 70; continue;
                case 69:
                    i6 = i8;
                case 70:
                    i10 = 0;
                    o10 = null;
                    o1 = o19;
                    i7 = distance;
                    o8 = parent;
                    i11 = i16;
                    o12 = o13;
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$b) o1).$init(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5, Float.intBitsToFloat(i6), i7, o8, i9, i10, i11, o12);
                case 71:
                    return o19;
                case 72:
                    return o4;
            }
        }
    }

    /** b(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;Lio/sentry/q2;)Z */
    public static int b(Object self, Object arg1, Object parent, Object options) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(options, o0);
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    o1 = "view::class.java.name";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "AndroidComposeView";
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i0 = api.N8.o.P(o0, o1, i2, i3, o4);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    if (parent != null) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    try {
                        i0 = (arg1 instanceof api.androidx.compose.ui.node.Owner ? 1 : 0);
                        if (i0 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = arg1;
                        o4 = bridge.Runtime.cast(o4, api.androidx.compose.ui.node.Owner.class);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        if (o4 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.androidx.compose.ui.node.Owner) o4).getRoot();
                        if (arg1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        i0 = 1;
                        ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) self).e(arg1, parent, i0, options);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    return i0;
                case 12:
                    return i2;
                case 13:
                    parent = ((api.io.sentry.SentryOptions) options).getLogger();
                    options = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Error traversing Compose tree. Most likely you\'re using an unsupported version of\nandroidx.compose.ui:ui. The minimum supported version is 1.5.0. If it\'s a newer\nversion, please open a github issue with the version you\'re using, so we can add\nsupport for it.";
                    o1 = new api.java.lang.Object[i2];
                    ((api.io.sentry.ILogger) parent).a(options, arg1, o0, o1);
                    return i2;
            }
        }
    }

    /** c(Landroidx/compose/ui/node/LayoutNode;Z)Ljava/lang/String; */
    public static Object c(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "android.widget.ImageView";
                    block = 9; continue;
                case 2:
                    oA2 = ((api.androidx.compose.ui.node.LayoutNode) arg1).getCollapsedSemantics$ui_release();
                    i0 = 1;
                    if (oA2 == null) { block = 5; continue; }
                case 3:
                    o1 = api.androidx.compose.ui.semantics.SemanticsProperties.INSTANCE;
                    o1 = ((api.androidx.compose.ui.semantics.SemanticsProperties) o1).getText();
                    arg2 = ((api.androidx.compose.ui.semantics.SemanticsConfiguration) oA2).contains(o1);
                    if (arg2 != i0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    arg1 = ((api.androidx.compose.ui.node.LayoutNode) arg1).getCollapsedSemantics$ui_release();
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    oA2 = api.androidx.compose.ui.semantics.SemanticsActions.INSTANCE;
                    oA2 = ((api.androidx.compose.ui.semantics.SemanticsActions) oA2).getSetText();
                    iA1 = ((api.androidx.compose.ui.semantics.SemanticsConfiguration) arg1).contains(oA2);
                    if (iA1 != i0) { block = 8; continue; }
                case 7:
                    arg1 = "android.widget.TextView";
                    block = 9; continue;
                case 8:
                    arg1 = "android.view.View";
                case 9:
                    return arg1;
            }
        }
    }

    /** d(Landroidx/compose/ui/node/LayoutNode;ZLio/sentry/q2;)Z */
    public static int d(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.compose.ui.node.LayoutNode) arg1).getCollapsedSemantics$ui_release();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.io.sentry.android.replay.ModifierExtensions.a;
                    o1 = ((api.io.sentry.android.replay.ModifierExtensions) o1).getSentryPrivacy();
                    o0 = api.androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = "unmask";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o1 = "mask";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    arg1 = ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) self).c(arg1, arg2);
                    oA2 = ((api.io.sentry.SentryOptions) arg3).getExperimental();
                    oA2 = ((api.io.sentry.ExperimentalOptions) oA2).a();
                    oA2 = ((api.io.sentry.SentryReplayOptions) oA2).l();
                    arg2 = ((api.java.util.Set) oA2).contains(arg1);
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    oA2 = ((api.io.sentry.SentryOptions) arg3).getExperimental();
                    oA2 = ((api.io.sentry.ExperimentalOptions) oA2).a();
                    oA2 = ((api.io.sentry.SentryReplayOptions) oA2).e();
                    iA1 = ((api.java.util.Set) oA2).contains(arg1);
                    return iA1;
            }
        }
    }

    /** e(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;ZLio/sentry/q2;)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.compose.ui.node.LayoutNode) arg1).getChildren$ui_release();
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 0;
                    o2 = null;
                    i9 = i2;
                case 3:
                    if (i9 >= i1) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.util.List) arg1).get(i9);
                    o10 = o3;
                    o10 = bridge.Runtime.cast(o10, api.androidx.compose.ui.node.LayoutNode.class);
                    o3 = self;
                    o4 = o10;
                    o5 = arg2;
                    i6 = i9;
                    i7 = arg3;
                    o8 = arg4;
                    o3 = ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) o3).a(o4, o5, i6, i7, o8);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    ((api.java.util.ArrayList) o0).add(o3);
                    ((api.io.sentry.android.replay.viewhierarchy.ComposeViewHierarchyNode) self).e(o10, o3, i2, arg4);
                case 6:
                    i9 = i9 + 1;
                    block = 3; continue;
                case 7:
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg2).setChildren(o0);
                    return;
            }
        }
    }
}
