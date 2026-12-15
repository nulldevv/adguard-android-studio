package lowered.io.sentry.android.replay;

/** ScreenshotRecorder.kt (io.sentry.android.replay.q$b) */
public final class ScreenshotRecorder$b {
    /** Lio/sentry/android/replay/q; */
    public Object e;
    /** Landroid/graphics/Bitmap; */
    public Object i;
    /** Landroid/graphics/Canvas; */
    public Object j;

    /** <init>(Lio/sentry/android/replay/q;Landroid/graphics/Bitmap;Landroid/graphics/Canvas;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).e = arg1;
        ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).i = arg2;
        ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lio/sentry/android/replay/viewhierarchy/b;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "node";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getShouldMask();
                    if (i0 == 0) { block = 18; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getWidth();
                    if (i0 <= 0) { block = 18; continue; }
                case 2:
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getHeight();
                    if (i0 <= 0) { block = 18; continue; }
                case 3:
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getVisibleRect();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 5:
                    i0 = (arg1 instanceof api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$c ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getVisibleRect();
                    o0 = api.f7.q.e(o0);
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).e;
                    o2 = ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).i;
                    arg1 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getVisibleRect();
                    iA1 = api.io.sentry.android.replay.ScreenshotRecorder$q.d(o1, o2, arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = api.e7.Tuples$t.a(o0, arg1);
                    block = 15; continue;
                case 7:
                    i0 = (arg1 instanceof api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d ? 1 : 0);
                    i1 = -16777216;
                    if (i0 == 0) { block = 14; continue; }
                case 8:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d.class);
                    o2 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o0).getLayout();
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    o2 = ((api.io.sentry.android.replay.util.TextLayout) o2).f();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Integer) o2).intValue();
                    block = 13; continue;
                case 11:
                    o2 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o0).getDominantColor();
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    block = 10; continue;
                case 13:
                    o2 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o0).getLayout();
                    arg1 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getVisibleRect();
                    i3 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o0).getPaddingLeft();
                    i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o0).getPaddingTop();
                    arg1 = api.io.sentry.android.replay.util.Views$p.b(o2, arg1, i3, i0);
                    o0 = api.java.lang.Integer.valueOf(i1);
                    arg1 = api.e7.Tuples$t.a(arg1, o0);
                    block = 15; continue;
                case 14:
                    arg1 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) arg1).getVisibleRect();
                    arg1 = api.f7.q.e(arg1);
                    o0 = api.java.lang.Integer.valueOf(i1);
                    arg1 = api.e7.Tuples$t.a(arg1, o0);
                case 15:
                    o0 = ((api.e7.Tuples$n) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    arg1 = ((api.e7.Tuples$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).e;
                    o1 = api.io.sentry.android.replay.ScreenshotRecorder$q.e(o1);
                    ((api.android.graphics.Paint) o1).setColor(iA1);
                    arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).j;
                    o1 = ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.Rect.class);
                    o3 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o3).$init$2(o2);
                    o2 = api.io.sentry.android.replay.ScreenshotRecorder$q.e(o1);
                    i4 = 0x41200000;
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i4), o2);
                    block = 16; continue;
                case 18:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode.class);
        arg1 = ((api.io.sentry.android.replay.ScreenshotRecorder$b) self).a(arg1);
        return arg1;
    }
}
