package lowered.m1;

/** m1.b */
public final class b {
    /** Lm1/b$d; */
    public static Object j;
    /** LC3/a; */
    public static Object k;
    /** Landroid/content/Context; */
    public Object a;
    /** LE1/a0; */
    public Object b;
    /** LT0/g; */
    public Object c;
    /** La1/a; */
    public Object d;
    /** LF5/f; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object f;
    /** Lm1/a; */
    public Object g;
    /** Lg1/a$a; */
    public Object h;
    /** Lm1/b$c; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.m1.b$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m1.b$d) o0).$init(o1);
        api.m1.b.j = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.m1.b.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.m1.b.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/a0;LT0/g;La1/a;LF5/f;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m1.b) self).a = arg1;
        ((api.m1.b) self).b = arg2;
        ((api.m1.b) self).c = arg3;
        ((api.m1.b) self).d = arg4;
        ((api.m1.b) self).e = arg5;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.m1.b) self).f = arg1;
        arg1 = api.m1.a.Stopped;
        ((api.m1.b) self).g = arg1;
        arg1 = api.m1.b$c.$allocate();
        ((api.m1.b$c) arg1).$init();
        ((api.m1.b) self).i = arg1;
        o5 = api.m1.b$a.$allocate();
        ((api.m1.b$a) o5).$init(self);
        arg1 = api.T0.i.class;
        o1 = api.kotlin.jvm.internal.H.b(arg1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg6;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        o0 = api.m1.b$b.$allocate();
        ((api.m1.b$b) o0).$init(self);
        arg1 = api.g1.a$a.class;
        arg2 = api.kotlin.jvm.internal.H.b(arg1);
        iA3 = 0;
        arg3 = null;
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        arg1 = arg6;
        arg6 = o0;
        ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        ((api.m1.b) self).v();
        arg1 = api.m1.b.k;
        arg2 = "Widget Manager is initialized";
        ((api.C3.a) arg1).info(arg2);
        return;
    }

    /** a(Lm1/b;Lg1/a$a;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.m1.b) arg1).h(arg2);
        return;
    }

    /** b(Lm1/b;LT0/i;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.m1.b) arg1).i(arg2);
        return;
    }

    /** c(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = api.com.adguard.android.receiver.WidgetProvider.class;
        ((api.android.content.Intent) o0).$init(arg1, o1);
        arg2 = ((api.android.content.Intent) o0).setAction(arg2);
        i0 = 0x8000000;
        i0 = api.x3.t.a(i0);
        i1 = 0;
        o1 = null;
        arg1 = api.android.app.PendingIntent.getBroadcast(arg1, i1, arg2, i0);
        return arg1;
    }

    /** d(Lg1/a$a;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l1 = ((api.java.lang.Number) arg1).longValue();
                    arg1 = api.Z2.a.a;
                    arg2 = ((api.m1.b) self).e;
                    i0 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.Z2.a.b(arg1, arg2, o3, i0, o3);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.y5.b.b(o0, l1, i3, i4, o5);
                    arg2 = ((api.m1.b) self).a;
                    arg1 = api.g.q.f(arg1, arg2);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = "0";
                case 3:
                    return arg1;
            }
        }
    }

    /** e()Ljava/util/Map; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.b) self).b;
                    o0 = ((api.E1.a0) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.m1.b) self).i;
                    o0 = ((api.m1.b$c) o0).a();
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.m1.b) self).f;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.m1.b.k;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Start handling action ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.a) o1).debug(o2);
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
                        ((api.m1.b) self).o();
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
                        ((api.m1.b) self).n();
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
                        ((api.C3.a) o1).debug(arg1);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        ((api.m1.b) self).v();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        arg1 = api.e7.E.a;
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
        o0 = api.m1.b.k;
        o1 = "The application is not configured, navigate to splash activity";
        ((api.C3.a) o0).info(o1);
        o2 = api.g5.k.a;
        o3 = ((api.m1.b) self).a;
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
        api.g5.k.x(o2, o3, o4, o5, o6, o7, i8, i9, o10);
        return;
    }

    /** h(Lg1/a$a;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.b) self).f;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.m1.b) self).h = arg1;
                        ((api.m1.b) self).v();
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(LT0/i;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.b) self).f;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.T0.i) arg1).f();
                        o1 = api.m1.b$e.a;
                        iA1 = ((api.java.lang.Enum) arg1).ordinal();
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
                        arg1 = api.m1.a.Paused;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = api.e7.l.$allocate();
                        ((api.e7.l) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = api.m1.a.Started;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        arg1 = api.m1.a.Stopped;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        ((api.m1.b) self).g = arg1;
                        ((api.m1.b) self).v();
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(ILandroid/os/Bundle;)I */
    public static int j(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "appWidgetMinWidth";
                    i0 = ((api.android.os.BaseBundle) arg2).getInt(o0);
                    o1 = "appWidgetMinHeight";
                    i1 = ((api.android.os.BaseBundle) arg2).getInt(o1);
                    o2 = "appWidgetMaxHeight";
                    i2 = ((api.android.os.BaseBundle) arg2).getInt(o2);
                    o3 = "appWidgetMaxWidth";
                    iA2 = ((api.android.os.BaseBundle) arg2).getInt(o3);
                    o3 = api.m1.b.k;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Widget id=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg1);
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
                    ((api.C3.a) o3).debug(oA1);
                    arg1 = 90;
                    if (i0 >= arg1) { block = 2; continue; }
                case 1:
                    arg1 = api.e.g.C5;
                    block = 13; continue;
                case 2:
                    arg1 = 180;
                    if (i0 >= arg1) { block = 4; continue; }
                case 3:
                    arg1 = api.e.g.B5;
                    block = 13; continue;
                case 4:
                    arg1 = i1 + 1;
                    iA2 = 120;
                    if (arg1 > iA2) { block = 7; continue; }
                case 5:
                    if (iA2 >= i2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    if (i1 <= iA2) { block = 9; continue; }
                case 8:
                    arg1 = api.e.g.z5;
                    block = 13; continue;
                case 9:
                    arg1 = 96;
                    if (arg1 > i1) { block = 12; continue; }
                case 10:
                    if (i1 >= iA2) { block = 12; continue; }
                case 11:
                    arg1 = api.e.g.y5;
                    block = 13; continue;
                case 12:
                    arg1 = api.e.g.A5;
                case 13:
                    return arg1;
            }
        }
    }

    /** k(Lm1/a;Landroid/widget/RemoteViews;I)V */
    public static void k(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m1.b) self).h;
                    o0 = ((api.m1.b) self).t(arg1, o0);
                    i1 = api.e.f.z6;
                    i2 = ((api.m1.b) self).r(arg1);
                    ((api.android.widget.RemoteViews) arg2).setImageViewResource(i1, i2);
                    i1 = api.e.f.x6;
                    i2 = ((api.m1.b) self).q(arg1);
                    ((api.android.widget.RemoteViews) arg2).setImageViewResource(i1, i2);
                    i1 = api.e.f.n9;
                    i2 = ((api.m1.b) self).u(arg1);
                    ((api.android.widget.RemoteViews) arg2).setImageViewResource(i1, i2);
                    i1 = api.e.f.n9;
                    o2 = ((api.m1.b) self).p(arg1);
                    ((api.android.widget.RemoteViews) arg2).setContentDescription(i1, o2);
                    i1 = api.e.f.a9;
                    o2 = api.z5.a.$allocate();
                    ((api.z5.a) o2).$init();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l3 = ((api.g1.a$a) o0).d();
                    block = 3; continue;
                case 2:
                    l3 = 0L;
                case 3:
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = api.y5.b.b(o2, l3, i5, i6, o7);
                    o3 = ((api.m1.b) self).a;
                    o2 = api.g.q.a(o2, o3);
                    ((api.android.widget.RemoteViews) arg2).setTextViewText(i1, o2);
                    i1 = api.e.f.Z8;
                    o2 = api.m1.b$f.e;
                    o2 = ((api.m1.b) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) arg2).setTextViewText(i1, o2);
                    i1 = api.e.f.c9;
                    o2 = api.m1.b$g.e;
                    o2 = ((api.m1.b) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) arg2).setTextViewText(i1, o2);
                    i1 = api.e.f.b9;
                    o2 = api.m1.b$h.e;
                    o2 = ((api.m1.b) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) arg2).setTextViewText(i1, o2);
                    i1 = api.e.f.Y8;
                    o2 = api.m1.b$i.e;
                    o0 = ((api.m1.b) self).d(o0, o2);
                    ((api.android.widget.RemoteViews) arg2).setTextViewText(i1, o0);
                    i0 = api.e.f.p1;
                    o1 = ((api.m1.b) self).e();
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    oA3 = ((api.java.util.Map) o1).get(oA3);
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Integer.class);
                    if (oA3 == null) { block = 5; continue; }
                case 4:
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    block = 6; continue;
                case 5:
                    arg3 = 255;
                case 6:
                    o1 = "setImageAlpha";
                    ((api.android.widget.RemoteViews) arg2).setInt(i0, o1, arg3);
                    arg3 = api.e.f.I5;
                    arg1 = ((api.m1.b) self).s(arg1);
                    ((api.android.widget.RemoteViews) arg2).setOnClickPendingIntent(arg3, arg1);
                    return;
            }
        }
    }

    /** l(Ljava/util/Map;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.m1.b) self).b;
        ((api.E1.a0) o0).b(arg1);
        return;
    }

    /** m(II)V */
    public static void m(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = ((api.m1.b) self).e();
        o0 = api.f7.L.w(o0);
        oA1 = api.java.lang.Integer.valueOf(arg1);
        oA2 = api.java.lang.Integer.valueOf(arg2);
        ((api.java.util.Map) o0).put(oA1, oA2);
        ((api.m1.b) self).l(o0);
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
                    o0 = ((api.m1.b) self).d;
                    i0 = ((api.a1.a) o0).r7();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.m1.b) self).g();
                    return;
                case 2:
                    o0 = ((api.m1.b) self).c;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    api.T0.h$a.a(o0, o2, i1, o2);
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
                    o0 = ((api.m1.b) self).d;
                    i0 = ((api.a1.a) o0).r7();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.m1.b) self).g();
                    return;
                case 2:
                    o0 = ((api.m1.b) self).c;
                    ((api.T0.g) o0).d1();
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
                    o0 = api.m1.b$e.b;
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
                    arg1 = ((api.m1.b) self).a;
                    i0 = api.e.l.CF;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.m1.b) self).a;
                    i0 = api.e.l.AF;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.m1.b) self).a;
                    i0 = api.e.l.BF;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                case 7:
                    api.kotlin.jvm.internal.p.d(arg1);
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
                    o0 = api.m1.b$e.b;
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
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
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
                    o0 = api.m1.b$e.b;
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
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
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
                    o0 = api.m1.b$e.b;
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
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.m1.b) self).a;
                    o0 = "Start protection";
                    arg1 = ((api.m1.b) self).c(arg1, o0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.m1.b) self).a;
                    o0 = "Stop protection";
                    arg1 = ((api.m1.b) self).c(arg1, o0);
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
                    o0 = api.m1.b$e.b;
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
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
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
                    o0 = api.m1.b$e.b;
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
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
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
                    o0 = ((api.m1.b) self).f;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.android.content.ComponentName.$allocate();
                        o2 = ((api.m1.b) self).a;
                        o3 = api.com.adguard.android.receiver.WidgetProvider.class;
                        ((api.android.content.ComponentName) o1).$init(o2, o3);
                        o2 = ((api.m1.b) self).a;
                        o2 = api.android.appwidget.AppWidgetManager.getInstance(o2);
                        o1 = ((api.android.appwidget.AppWidgetManager) o2).getAppWidgetIds(o1);
                        o3 = "getAppWidgetIds(...)";
                        api.kotlin.jvm.internal.p.f(o1, o3);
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
                        api.kotlin.jvm.internal.p.d(o6);
                        i6 = ((api.m1.b) self).j(i5, o6);
                        o7 = api.android.widget.RemoteViews.$allocate();
                        o8 = ((api.m1.b) self).a;
                        o8 = ((api.android.content.Context) o8).getPackageName();
                        ((api.android.widget.RemoteViews) o7).$init(o8, i6);
                        o6 = ((api.m1.b) self).g;
                        ((api.m1.b) self).k(o6, o7, i5);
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
                        o1 = api.e7.E.a;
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
