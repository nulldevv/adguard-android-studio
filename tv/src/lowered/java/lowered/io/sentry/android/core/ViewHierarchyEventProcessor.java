package lowered.io.sentry.android.core;

/** ViewHierarchyEventProcessor.java (io.sentry.android.core.ViewHierarchyEventProcessor) */
public final class ViewHierarchyEventProcessor {
    /** Lio/sentry/android/core/SentryAndroidOptions; */
    public Object e;
    /** Lio/sentry/android/core/internal/util/g; */
    public Object i;

    /** <init>(Lio/sentry/android/core/SentryAndroidOptions;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i4 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = "SentryAndroidOptions is required";
                    o0 = api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.SentryAndroidOptions.class);
                    ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).e = o0;
                    o0 = api.io.sentry.android.core.internal.util.Debouncer.$allocate();
                    o1 = api.io.sentry.android.core.internal.util.AndroidCurrentDateProvider.b();
                    l2 = 2000L;
                    i4 = 3;
                    ((api.io.sentry.android.core.internal.util.Debouncer) o0).$init(o1, l2, i4);
                    ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).i = o0;
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isAttachViewHierarchy();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "ViewHierarchy";
                    api.io.sentry.util.IntegrationUtils.a(arg1);
                case 2:
                    return;
            }
        }
    }

    /** a(Ljava/util/concurrent/atomic/AtomicReference;Landroid/view/View;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;Lio/sentry/ILogger;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.io.sentry.android.core.ViewHierarchyEventProcessor.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Landroid/view/View;Lio/sentry/protocol/D;Ljava/util/List;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.List) arg3).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.internal.viewhierarchy.ViewHierarchyExporter.class);
                    i1 = ((api.io.sentry.internal.viewhierarchy.ViewHierarchyExporter) o1).a(arg2, arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 9:
                    if (i2 >= i0) { block = 13; continue; }
                case 10:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    o4 = api.io.sentry.android.core.ViewHierarchyEventProcessor.g(o3);
                    ((api.java.util.List) o1).add(o4);
                    api.io.sentry.android.core.ViewHierarchyEventProcessor.b(o3, o4, arg3);
                case 12:
                    i2 = i2 + 1;
                    block = 9; continue;
                case 13:
                    ((api.io.sentry.protocol.ViewHierarchyNode) arg2).m(o1);
                    return;
            }
        }
    }

    /** c(Ljava/util/concurrent/atomic/AtomicReference;Landroid/view/View;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;Lio/sentry/ILogger;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg2 = api.io.sentry.android.core.ViewHierarchyEventProcessor.e(arg2, arg3);
                        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(arg2);
                        ((api.java.util.concurrent.CountDownLatch) arg4).countDown();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    arg2 = api.io.sentry.SentryLevel.ERROR;
                    arg3 = "Failed to process view hierarchy.";
                    ((api.io.sentry.ILogger) arg5).b(arg2, arg3, arg1);
                case 3:
                    return;
            }
        }
    }

    /** d(Landroid/app/Activity;Ljava/util/List;Lio/sentry/util/thread/a;Lio/sentry/ILogger;)Lio/sentry/protocol/C; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    arg2 = "Missing activity for view hierarchy snapshot.";
                    arg3 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg4).c(arg1, arg2, arg3);
                    return o1;
                case 2:
                    o2 = ((api.android.app.Activity) arg1).getWindow();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    arg2 = "Missing window for view hierarchy snapshot.";
                    arg3 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg4).c(arg1, arg2, arg3);
                    return o1;
                case 4:
                    o4 = ((api.android.view.Window) o2).peekDecorView();
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    arg2 = "Missing decor view for view hierarchy snapshot.";
                    arg3 = new api.java.lang.Object[i0];
                    ((api.io.sentry.ILogger) arg4).c(arg1, arg2, arg3);
                    return o1;
                case 6:
                    try {
                        iA2 = ((api.io.sentry.util.thread.IMainThreadChecker) arg3).a();
                        if (iA2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg1 = api.io.sentry.android.core.ViewHierarchyEventProcessor.e(o4, arg2);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg3 = api.java.util.concurrent.CountDownLatch.$allocate();
                        i0 = 1;
                        ((api.java.util.concurrent.CountDownLatch) arg3).$init(i0);
                        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init(o1);
                        o8 = api.io.sentry.android.core.D0.$allocate();
                        o2 = o8;
                        o3 = o0;
                        o5 = arg2;
                        o6 = arg3;
                        o7 = arg4;
                        ((api.io.sentry.android.core.D0) o2).$init(o3, o4, o5, o6, o7);
                        ((api.android.app.Activity) arg1).runOnUiThread(o8);
                        arg1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l2 = 1000L;
                        iA0 = ((api.java.util.concurrent.CountDownLatch) arg3).await(l2, arg1);
                        if (iA0 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.ViewHierarchy.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    return arg1;
                case 12:
                    arg2 = api.io.sentry.SentryLevel.ERROR;
                    arg3 = "Failed to process view hierarchy.";
                    ((api.io.sentry.ILogger) arg4).b(arg2, arg3, arg1);
                case 13:
                    return o1;
            }
        }
    }

    /** e(Landroid/view/View;Ljava/util/List;)Lio/sentry/protocol/C; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 1;
        ((api.java.util.ArrayList) o0).$init(i1);
        o1 = api.io.sentry.protocol.ViewHierarchy.$allocate();
        o2 = "android_view_system";
        ((api.io.sentry.protocol.ViewHierarchy) o1).$init(o2, o0);
        o2 = api.io.sentry.android.core.ViewHierarchyEventProcessor.g(arg1);
        ((api.java.util.List) o0).add(o2);
        api.io.sentry.android.core.ViewHierarchyEventProcessor.b(arg1, o2, arg2);
        return o1;
    }

    /** g(Landroid/view/View;)Lio/sentry/protocol/D; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.ViewHierarchyNode.$allocate();
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).$init();
                    o1 = api.io.sentry.android.core.internal.util.ClassUtil.a(arg1);
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).p(o1);
                case 1:
                    try {
                        o1 = api.io.sentry.android.core.internal.gestures.ViewUtils.b(arg1);
                        ((api.io.sentry.protocol.ViewHierarchyNode) o0).o(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getX());
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).t(o1);
                    i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getY());
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).u(o1);
                    i1 = ((api.android.view.View) arg1).getWidth();
                    l1 = Double.doubleToRawLongBits((double) i1);
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).s(o1);
                    i1 = ((api.android.view.View) arg1).getHeight();
                    l1 = Double.doubleToRawLongBits((double) i1);
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).n(o1);
                    i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).l(o1);
                    iA0 = ((api.android.view.View) arg1).getVisibility();
                    if (iA0 == 0) { block = 8; continue; }
                case 3:
                    i1 = 4;
                    if (iA0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 8;
                    if (iA0 == i1) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    arg1 = "gone";
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).r(arg1);
                    block = 9; continue;
                case 7:
                    arg1 = "invisible";
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).r(arg1);
                    block = 9; continue;
                case 8:
                    arg1 = "visible";
                    ((api.io.sentry.protocol.ViewHierarchyNode) o0).r(arg1);
                case 9:
                    return o0;
            }
        }
    }

    /** i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.SentryEvent) arg1).y0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).e;
                    i0 = ((api.io.sentry.android.core.SentryAndroidOptions) o0).isAttachViewHierarchy();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).e;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "attachViewHierarchy is disabled.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o2, o1);
                    return arg1;
                case 4:
                    i0 = api.io.sentry.util.HintUtils.i(arg2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    o0 = ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).i;
                    i0 = ((api.io.sentry.android.core.internal.util.Debouncer) o0).a();
                    o1 = ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).e;
                    ((api.io.sentry.android.core.SentryAndroidOptions) o1).getBeforeViewHierarchyCaptureCallback();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    o0 = api.io.sentry.android.core.CurrentActivityHolder.c();
                    o0 = ((api.io.sentry.android.core.CurrentActivityHolder) o0).b();
                    o1 = ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).e;
                    o1 = ((api.io.sentry.SentryOptions) o1).getViewHierarchyExporters();
                    o2 = ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getMainThreadChecker();
                    o3 = ((api.io.sentry.android.core.ViewHierarchyEventProcessor) self).e;
                    o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                    o0 = api.io.sentry.android.core.ViewHierarchyEventProcessor.d(o0, o1, o2, o3);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = api.io.sentry.Attachment.c(o0);
                    ((api.io.sentry.Hint) arg2).o(o0);
                case 10:
                    return arg1;
            }
        }
    }

    /** m(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        return arg1;
    }
}
