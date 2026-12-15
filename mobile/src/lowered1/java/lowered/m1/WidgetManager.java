package lowered.m1;

/** WidgetManager.kt (m1.b) */
public final class WidgetManager {
    /** Lm1/b$d; */
    public static Object j;
    /** LC3/a; */
    public static Object k;
    /** Landroid/content/Context; */
    public Object context;
    /** LE1/a0; */
    public Object storage;
    /** LT0/g; */
    public Object protectionManager;
    /** La1/a; */
    public Object settingsManager;
    /** LF5/f; */
    public Object localization;
    /** Ljava/lang/Object; */
    public Object sync;
    /** Lm1/a; */
    public Object state;
    /** Lg1/a$a; */
    public Object dataChangedEvent;
    /** Lm1/b$c; */
    public Object assistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.m1.WidgetManager$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m1.WidgetManager$d) o0).$init(o1);
        api.m1.WidgetManager.j = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.m1.WidgetManager.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.m1.WidgetManager.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/a0;LT0/g;La1/a;LF5/f;Lm3/e;)V */
    public static void initialize(Object self, Object context, Object storage, Object protectionManager, Object settingsManager, Object localization, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m1.WidgetManager) self).context = context;
        ((api.m1.WidgetManager) self).storage = storage;
        ((api.m1.WidgetManager) self).protectionManager = protectionManager;
        ((api.m1.WidgetManager) self).settingsManager = settingsManager;
        ((api.m1.WidgetManager) self).localization = localization;
        context = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) context).$init();
        ((api.m1.WidgetManager) self).sync = context;
        context = api.m1.State.Stopped;
        ((api.m1.WidgetManager) self).state = context;
        context = api.m1.WidgetManager$c.$allocate();
        ((api.m1.WidgetManager$c) context).$init();
        ((api.m1.WidgetManager) self).assistant = context;
        o5 = api.m1.WidgetManager$a.$allocate();
        ((api.m1.WidgetManager$a) o5).$init(self);
        context = api.T0.StateInfo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(context);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        o0 = api.m1.WidgetManager$b.$allocate();
        ((api.m1.WidgetManager$b) o0).$init(self);
        context = api.g1.CurrentProtectionSessionStrategy$a.class;
        storage = api.kotlin.jvm.internal.Reflection.b(context);
        iA3 = 0;
        protectionManager = null;
        iA4 = 0;
        settingsManager = null;
        iA5 = 1;
        context = bus;
        bus = o0;
        ((api.m3.Bus$e) context).b(storage, iA3, iA4, iA5, bus);
        ((api.m1.WidgetManager) self).v();
        context = api.m1.WidgetManager.k;
        storage = "Widget Manager is initialized";
        ((api.C3.AsyncLoggerDecorator) context).info(storage);
        return;
    }

    /** a(Lm1/b;Lg1/a$a;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.m1.WidgetManager) arg1).h(arg2);
        return;
    }

    /** b(Lm1/b;LT0/i;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.m1.WidgetManager) arg1).i(arg2);
        return;
    }

    /** c(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent; */
    public static Object c(Object self, Object context, Object action) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.com.adguard.android.receiver.WidgetProvider.class;
        ((api.android.content.Intent) o0).$init(context, o1);
        action = ((api.android.content.Intent) o0).setAction(action);
        i0 = 0x8000000;
        i0 = api.x3.PendingIntentExtensions.a(i0);
        i1 = 0;
        o1 = null;
        context = api.android.app.PendingIntent.getBroadcast(context, i1, action, i0);
        return context;
    }

    /** d(Lg1/a$a;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object d(Object self, Object dataChangedEvent, Object getCount) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (dataChangedEvent == null) { block = 2; continue; }
                case 1:
                    dataChangedEvent = ((api.kotlin.jvm.functions.Function1) getCount).invoke(dataChangedEvent);
                    dataChangedEvent = bridge.Runtime.cast(dataChangedEvent, api.java.lang.Number.class);
                    l1 = ((api.java.lang.Number) dataChangedEvent).longValue();
                    dataChangedEvent = api.Z2.DataConverters.a;
                    getCount = ((api.m1.WidgetManager) self).localization;
                    i0 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.Z2.DataConverters.b(dataChangedEvent, getCount, o3, i0, o3);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    dataChangedEvent = api.y5.DataConverter.b(o0, l1, i3, i4, o5);
                    getCount = ((api.m1.WidgetManager) self).context;
                    dataChangedEvent = api.g.TupleDoubleDataUnitExtensions.f(dataChangedEvent, getCount);
                    if (dataChangedEvent != null) { block = 3; continue; }
                case 2:
                    dataChangedEvent = "0";
                case 3:
                    return dataChangedEvent;
            }
        }
    }

    /** e()Ljava/util/Map; */
    public static Object getWidgetAlpha(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.WidgetManager) self).storage;
                    o0 = ((api.E1.WidgetSettingsStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.m1.WidgetManager) self).assistant;
                    o0 = ((api.m1.WidgetManager$c) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/String;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.m1.WidgetManager) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.m1.WidgetManager.k;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Start handling action ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).debug(o2);
                        i2 = ((api.java.lang.String) arg1).$hashCode();
                        i3 = -689938766;
                        if (i2 == i3) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i3 = 0x59c1c177;
                        if (i2 == i3) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i3 = 0x7b546d97;
                        if (i2 == i3) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o2 = "Stop protection";
                        i2 = ((api.java.lang.String) arg1).$equals(o2);
                        if (i2 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        ((api.m1.WidgetManager) self).o();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o2 = "Start protection";
                        i2 = ((api.java.lang.String) arg1).$equals(o2);
                        if (i2 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        ((api.m1.WidgetManager) self).n();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o2 = "android.appwidget.action.APPWIDGET_UPDATE_OPTIONS";
                        i2 = ((api.java.lang.String) arg1).$equals(o2);
                        if (i2 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Received unknown action ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).debug(arg1);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        ((api.m1.WidgetManager) self).v();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    bridge.Runtime.unlock(o0);
                    return;
                case 16:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = api.m1.WidgetManager.k;
        o1 = "The application is not configured, navigate to splash activity";
        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
        o2 = api.g5.Navigation.a;
        o3 = ((api.m1.WidgetManager) self).context;
        i9 = 8;
        i10 = 0;
        o10 = null;
        o4 = api.com.adguard.android.ui.activity.SplashActivity.class;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0x4000000;
        api.g5.Navigation.x(o2, o3, o4, o5, o6, o7, i8, i9, o10);
        return;
    }

    /** h(Lg1/a$a;)V */
    public static void h(Object self, Object event) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.WidgetManager) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.m1.WidgetManager) self).dataChangedEvent = event;
                        ((api.m1.WidgetManager) self).v();
                        event = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    event = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) event;
            }
        }
    }

    /** i(LT0/i;)V */
    public static void i(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.WidgetManager) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        event = ((api.T0.StateInfo) event).f();
                        o1 = api.m1.WidgetManager$e.a;
                        iA1 = ((api.java.lang.Enum) event).ordinal();
                        iA1 = ((int[]) o1)[iA1];
                        i1 = 1;
                        if (iA1 == i1) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i1 = 2;
                        if (iA1 == i1) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i1 = 3;
                        if (iA1 == i1) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i1 = 4;
                        if (iA1 == i1) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i1 = 5;
                        if (iA1 != i1) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        event = api.m1.State.Paused;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        event = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        event = api.e7.NoWhenBranchMatchedException.$allocate();
                        ((api.e7.NoWhenBranchMatchedException) event).$init();
                        throw (Throwable) event;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        event = api.m1.State.Started;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        event = api.m1.State.Stopped;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        ((api.m1.WidgetManager) self).state = event;
                        ((api.m1.WidgetManager) self).v();
                        event = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) event;
            }
        }
    }

    /** j(ILandroid/os/Bundle;)I */
    public static int j(Object self, int widgetId, Object options) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "appWidgetMinWidth";
                    i0 = ((api.android.os.BaseBundle) options).getInt(o0);
                    o1 = "appWidgetMinHeight";
                    i1 = ((api.android.os.BaseBundle) options).getInt(o1);
                    o2 = "appWidgetMaxHeight";
                    i2 = ((api.android.os.BaseBundle) options).getInt(o2);
                    o3 = "appWidgetMaxWidth";
                    iA2 = ((api.android.os.BaseBundle) options).getInt(o3);
                    o3 = api.m1.WidgetManager.k;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Widget id=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(widgetId);
                    oA1 = ", min size=[";
                    ((api.java.lang.StringBuilder) o4).append(oA1);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    oA1 = "x";
                    ((api.java.lang.StringBuilder) o4).append(oA1);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o5 = "], max size=[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(iA2);
                    ((api.java.lang.StringBuilder) o4).append(oA1);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    oA1 = "]";
                    ((api.java.lang.StringBuilder) o4).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o3).debug(oA1);
                    widgetId = 90;
                    if (i0 >= widgetId) { block = 2; continue; }
                case 1:
                    widgetId = api.e.g.C5;
                    block = 13; continue;
                case 2:
                    widgetId = 180;
                    if (i0 >= widgetId) { block = 4; continue; }
                case 3:
                    widgetId = api.e.g.B5;
                    block = 13; continue;
                case 4:
                    widgetId = i1 + 1;
                    iA2 = 120;
                    if (widgetId > iA2) { block = 7; continue; }
                case 5:
                    if (iA2 >= i2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    if (i1 <= iA2) { block = 9; continue; }
                case 8:
                    widgetId = api.e.g.z5;
                    block = 13; continue;
                case 9:
                    widgetId = 96;
                    if (widgetId > i1) { block = 12; continue; }
                case 10:
                    if (i1 >= iA2) { block = 12; continue; }
                case 11:
                    widgetId = api.e.g.y5;
                    block = 13; continue;
                case 12:
                    widgetId = api.e.g.A5;
                case 13:
                    return widgetId;
            }
        }
    }

    /** k(Lm1/a;Landroid/widget/RemoteViews;I)V */
    public static void k(Object self, Object state, Object remoteViews, int widgetId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.WidgetManager) self).dataChangedEvent;
                    o0 = ((api.m1.WidgetManager) self).t(state, o0);
                    i1 = api.e.f.z6;
                    i2 = ((api.m1.WidgetManager) self).r(state);
                    ((api.android.widget.RemoteViews) remoteViews).setImageViewResource(i1, i2);
                    i1 = api.e.f.x6;
                    i2 = ((api.m1.WidgetManager) self).q(state);
                    ((api.android.widget.RemoteViews) remoteViews).setImageViewResource(i1, i2);
                    i1 = api.e.f.n9;
                    i2 = ((api.m1.WidgetManager) self).u(state);
                    ((api.android.widget.RemoteViews) remoteViews).setImageViewResource(i1, i2);
                    i1 = api.e.f.n9;
                    o2 = ((api.m1.WidgetManager) self).p(state);
                    ((api.android.widget.RemoteViews) remoteViews).setContentDescription(i1, o2);
                    i1 = api.e.f.a9;
                    o2 = api.z5.InformationQuantityConverter.$allocate();
                    ((api.z5.InformationQuantityConverter) o2).$init();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l3 = ((api.g1.CurrentProtectionSessionStrategy$a) o0).d();
                    block = 3; continue;
                case 2:
                    l3 = 0L;
                case 3:
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = api.y5.DataConverter.b(o2, l3, i5, i6, o7);
                    o3 = ((api.m1.WidgetManager) self).context;
                    o2 = api.g.TupleDoubleDataUnitExtensions.a(o2, o3);
                    ((api.android.widget.RemoteViews) remoteViews).setTextViewText(i1, o2);
                    i1 = api.e.f.Z8;
                    o2 = api.m1.WidgetManager$f.e;
                    o2 = ((api.m1.WidgetManager) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) remoteViews).setTextViewText(i1, o2);
                    i1 = api.e.f.c9;
                    o2 = api.m1.WidgetManager$g.e;
                    o2 = ((api.m1.WidgetManager) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) remoteViews).setTextViewText(i1, o2);
                    i1 = api.e.f.b9;
                    o2 = api.m1.WidgetManager$h.e;
                    o2 = ((api.m1.WidgetManager) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) remoteViews).setTextViewText(i1, o2);
                    i1 = api.e.f.Y8;
                    o2 = api.m1.WidgetManager$i.e;
                    o0 = ((api.m1.WidgetManager) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) remoteViews).setTextViewText(i1, o0);
                    i0 = api.e.f.p1;
                    o1 = ((api.m1.WidgetManager) self).getWidgetAlpha();
                    oA3 = api.java.lang.Integer.valueOf(widgetId);
                    oA3 = ((api.java.util.Map) o1).get(oA3);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    if (oA3 == null) { block = 5; continue; }
                case 4:
                    widgetId = ((api.java.lang.Integer) oA3).intValue();
                    block = 6; continue;
                case 5:
                    widgetId = 255;
                case 6:
                    o1 = "setImageAlpha";
                    ((api.android.widget.RemoteViews) remoteViews).setInt(i0, o1, widgetId);
                    widgetId = api.e.f.I5;
                    state = ((api.m1.WidgetManager) self).s(state);
                    ((api.android.widget.RemoteViews) remoteViews).setOnClickPendingIntent(widgetId, state);
                    return;
            }
        }
    }

    /** l(Ljava/util/Map;)V */
    public static void setWidgetAlpha(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.m1.WidgetManager) self).storage;
        ((api.E1.WidgetSettingsStorage) o0).b(arg1);
        return;
    }

    /** m(II)V */
    public static void m(Object self, int widgetId, int alpha) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = ((api.m1.WidgetManager) self).getWidgetAlpha();
        o0 = api.f7.L.w(o0);
        oA1 = api.java.lang.Integer.valueOf(widgetId);
        oA2 = api.java.lang.Integer.valueOf(alpha);
        ((api.java.util.Map) o0).put(oA1, oA2);
        ((api.m1.WidgetManager) self).setWidgetAlpha(o0);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.WidgetManager) self).settingsManager;
                    i0 = ((api.a1.SettingsManager) o0).r7();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.m1.WidgetManager) self).g();
                    return;
                case 2:
                    o0 = ((api.m1.WidgetManager) self).protectionManager;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    api.T0.ProtectionStarter$a.a(o0, o2, i1, o2);
                    return;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.WidgetManager) self).settingsManager;
                    i0 = ((api.a1.SettingsManager) o0).r7();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.m1.WidgetManager) self).g();
                    return;
                case 2:
                    o0 = ((api.m1.WidgetManager) self).protectionManager;
                    ((api.T0.ProtectionManager) o0).d1();
                    return;
            }
        }
    }

    /** p(Lm1/a;)Ljava/lang/String; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m1.WidgetManager$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.m1.WidgetManager) self).context;
                    i0 = api.e.l.CF;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.m1.WidgetManager) self).context;
                    i0 = api.e.l.AF;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.m1.WidgetManager) self).context;
                    i0 = api.e.l.BF;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }

    /** q(Lm1/a;)I */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m1.WidgetManager$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.e.I3;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.e.K3;
                case 7:
                    return iA1;
            }
        }
    }

    /** r(Lm1/a;)I */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m1.WidgetManager$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.e.J3;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.e.L3;
                case 7:
                    return iA1;
            }
        }
    }

    /** s(Lm1/a;)Landroid/app/PendingIntent; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m1.WidgetManager$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.m1.WidgetManager) self).context;
                    o0 = "Start protection";
                    arg1 = ((api.m1.WidgetManager) self).c(arg1, o0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.m1.WidgetManager) self).context;
                    o0 = "Stop protection";
                    arg1 = ((api.m1.WidgetManager) self).c(arg1, o0);
                case 7:
                    return arg1;
            }
        }
    }

    /** t(Lm1/a;Lg1/a$a;)Lg1/a$a; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m1.WidgetManager$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA2 = 0;
                    arg2 = null;
                case 6:
                    return arg2;
            }
        }
    }

    /** u(Lm1/a;)I */
    public static int u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m1.WidgetManager$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA1 = api.e.e.M3;
                    block = 7; continue;
                case 6:
                    iA1 = api.e.e.N3;
                case 7:
                    return iA1;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.WidgetManager) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.android.content.ComponentName.$allocate();
                        o2 = ((api.m1.WidgetManager) self).context;
                        o3 = api.com.adguard.android.receiver.WidgetProvider.class;
                        ((api.android.content.ComponentName) o1).$init(o2, o3);
                        o2 = ((api.m1.WidgetManager) self).context;
                        o2 = api.android.appwidget.AppWidgetManager.getInstance(o2);
                        o1 = ((api.android.appwidget.AppWidgetManager) o2).getAppWidgetIds(o1);
                        o3 = "getAppWidgetIds(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                        i3 = java.lang.reflect.Array.getLength(o1);
                        i4 = 0;
                        o4 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (i4 >= i3) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i5 = ((int[]) o1)[i4];
                        o6 = ((api.android.appwidget.AppWidgetManager) o2).getAppWidgetOptions(i5);
                        api.kotlin.jvm.internal.Intrinsics.d(o6);
                        i6 = ((api.m1.WidgetManager) self).j(i5, o6);
                        o7 = api.android.widget.RemoteViews.$allocate();
                        o8 = ((api.m1.WidgetManager) self).context;
                        o8 = ((api.android.content.Context) o8).getPackageName();
                        ((api.android.widget.RemoteViews) o7).$init(o8, i6);
                        o6 = ((api.m1.WidgetManager) self).state;
                        ((api.m1.WidgetManager) self).k(o6, o7, i5);
                        ((api.android.appwidget.AppWidgetManager) o2).updateAppWidget(i5, o7);
                        i4 = i4 + 1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
