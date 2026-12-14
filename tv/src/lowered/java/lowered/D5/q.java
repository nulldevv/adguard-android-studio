package lowered.D5;

/** D5.q */
public final class q {
    /** LD5/q$a; */
    public static Object c;
    /** LD5/q$b; */
    public Object a;
    /** Landroid/os/Handler; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.D5.q$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D5.q$a) o0).$init(o1);
        api.D5.q.c = o0;
        return;
    }

    /** <init>(LD5/q$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "youTubePlayerOwner";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D5.q) self).a = arg1;
        arg1 = api.android.os.Handler.$allocate();
        o0 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) arg1).$init(o0);
        ((api.D5.q) self).b = arg1;
        return;
    }

    /** a(LD5/q;F)V */
    public static void a(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.D5.q.v(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** b(LD5/q;)V */
    public static void b(Object arg1) throws Throwable {
        api.D5.q.p(arg1);
        return;
    }

    /** c(LD5/q;Ljava/lang/String;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.D5.q.x(arg1, arg2);
        return;
    }

    /** d(LD5/q;LD5/a;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.D5.q.r(arg1, arg2);
        return;
    }

    /** e(LD5/q;LD5/c;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.D5.q.q(arg1, arg2);
        return;
    }

    /** f(LD5/q;F)V */
    public static void f(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.D5.q.y(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** g(LD5/q;F)V */
    public static void g(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        api.D5.q.w(arg1, Float.intBitsToFloat(bits1));
        return;
    }

    /** h(LD5/q;)V */
    public static void h(Object arg1) throws Throwable {
        api.D5.q.z(arg1);
        return;
    }

    /** i(LD5/q;LD5/d;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        api.D5.q.u(arg1, arg2);
        return;
    }

    /** j(LD5/q;LD5/b;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        api.D5.q.s(arg1, arg2);
        return;
    }

    /** k(LD5/q;)V */
    public static void k(Object arg1) throws Throwable {
        api.D5.q.t(arg1);
        return;
    }

    /** p(LD5/q;)V */
    public static void p(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).b(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** q(LD5/q;LD5/c;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$playerError";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).f(o2, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** r(LD5/q;LD5/a;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$playbackQuality";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).a(o2, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** s(LD5/q;LD5/b;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$playbackRate";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).e(o2, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** t(LD5/q;)V */
    public static void t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).h(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** u(LD5/q;LD5/d;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$playerState";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).k(o2, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** v(LD5/q;F)V */
    public static void v(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).i(o2, Float.intBitsToFloat(bits1));
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** w(LD5/q;F)V */
    public static void w(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).j(o2, Float.intBitsToFloat(bits1));
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** x(LD5/q;Ljava/lang/String;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$videoId";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).g(o2, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** y(LD5/q;F)V */
    public static void y(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.D5.q) arg1).a;
                    o0 = ((api.D5.q$b) o0).getListeners();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.d.class);
                    o2 = ((api.D5.q) arg1).a;
                    o2 = ((api.D5.q$b) o2).getInstance();
                    ((api.E5.d) o1).c(o2, Float.intBitsToFloat(bits1));
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** z(LD5/q;)V */
    public static void z(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.D5.q) arg1).a;
        ((api.D5.q$b) arg1).a();
        return;
    }

    /** l(Ljava/lang/String;)LD5/a; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "small";
                    i1 = 1;
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.D5.a.SMALL;
                    block = 15; continue;
                case 2:
                    o0 = "medium";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.D5.a.MEDIUM;
                    block = 15; continue;
                case 4:
                    o0 = "large";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.D5.a.LARGE;
                    block = 15; continue;
                case 6:
                    o0 = "hd720";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.D5.a.HD720;
                    block = 15; continue;
                case 8:
                    o0 = "hd1080";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.D5.a.HD1080;
                    block = 15; continue;
                case 10:
                    o0 = "highres";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.D5.a.HIGH_RES;
                    block = 15; continue;
                case 12:
                    o0 = "default";
                    iA1 = api.V7.o.x(arg1, o0, i1);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.D5.a.DEFAULT;
                    block = 15; continue;
                case 14:
                    arg1 = api.D5.a.UNKNOWN;
                case 15:
                    return arg1;
            }
        }
    }

    /** m(Ljava/lang/String;)LD5/b; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "0.25";
                    i1 = 1;
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.D5.b.RATE_0_25;
                    block = 11; continue;
                case 2:
                    o0 = "0.5";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.D5.b.RATE_0_5;
                    block = 11; continue;
                case 4:
                    o0 = "1";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.D5.b.RATE_1;
                    block = 11; continue;
                case 6:
                    o0 = "1.5";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.D5.b.RATE_1_5;
                    block = 11; continue;
                case 8:
                    o0 = "2";
                    iA1 = api.V7.o.x(arg1, o0, i1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.D5.b.RATE_2;
                    block = 11; continue;
                case 10:
                    arg1 = api.D5.b.UNKNOWN;
                case 11:
                    return arg1;
            }
        }
    }

    /** n(Ljava/lang/String;)LD5/c; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "2";
                    i1 = 1;
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.D5.c.INVALID_PARAMETER_IN_REQUEST;
                    block = 11; continue;
                case 2:
                    o0 = "5";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.D5.c.HTML_5_PLAYER;
                    block = 11; continue;
                case 4:
                    o0 = "100";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.D5.c.VIDEO_NOT_FOUND;
                    block = 11; continue;
                case 6:
                    o0 = "101";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.D5.c.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER;
                    block = 11; continue;
                case 8:
                    o0 = "150";
                    iA1 = api.V7.o.x(arg1, o0, i1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.D5.c.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER;
                    block = 11; continue;
                case 10:
                    arg1 = api.D5.c.UNKNOWN;
                case 11:
                    return arg1;
            }
        }
    }

    /** o(Ljava/lang/String;)LD5/d; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "UNSTARTED";
                    i1 = 1;
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.D5.d.UNSTARTED;
                    block = 13; continue;
                case 2:
                    o0 = "ENDED";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.D5.d.ENDED;
                    block = 13; continue;
                case 4:
                    o0 = "PLAYING";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.D5.d.PLAYING;
                    block = 13; continue;
                case 6:
                    o0 = "PAUSED";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.D5.d.PAUSED;
                    block = 13; continue;
                case 8:
                    o0 = "BUFFERING";
                    i0 = api.V7.o.x(arg1, o0, i1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.D5.d.BUFFERING;
                    block = 13; continue;
                case 10:
                    o0 = "CUED";
                    iA1 = api.V7.o.x(arg1, o0, i1);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.D5.d.VIDEO_CUED;
                    block = 13; continue;
                case 12:
                    arg1 = api.D5.d.UNKNOWN;
                case 13:
                    return arg1;
            }
        }
    }

    /** sendApiChange()Z */
    public static int sendApiChange(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.l.$allocate();
        ((api.D5.l) o1).$init(self);
        i0 = ((api.android.os.Handler) o0).post(o1);
        return i0;
    }

    /** sendError(Ljava/lang/String;)V */
    public static void sendError(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "error";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.D5.q) self).n(arg1);
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.o.$allocate();
        ((api.D5.o) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** sendPlaybackQualityChange(Ljava/lang/String;)V */
    public static void sendPlaybackQualityChange(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "quality";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.D5.q) self).l(arg1);
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.h.$allocate();
        ((api.D5.h) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** sendPlaybackRateChange(Ljava/lang/String;)V */
    public static void sendPlaybackRateChange(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rate";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.D5.q) self).m(arg1);
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.j.$allocate();
        ((api.D5.j) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** sendReady()Z */
    public static int sendReady(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.m.$allocate();
        ((api.D5.m) o1).$init(self);
        i0 = ((api.android.os.Handler) o0).post(o1);
        return i0;
    }

    /** sendStateChange(Ljava/lang/String;)V */
    public static void sendStateChange(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "state";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.D5.q) self).o(arg1);
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.p.$allocate();
        ((api.D5.p) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** sendVideoCurrentTime(Ljava/lang/String;)V */
    public static void sendVideoCurrentTime(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "seconds";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        iA1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.D5.q) self).b;
                    o1 = api.D5.f.$allocate();
                    ((api.D5.f) o1).$init(self, Float.intBitsToFloat(iA1));
                    ((api.android.os.Handler) o0).post(o1);
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    return;
            }
        }
    }

    /** sendVideoDuration(Ljava/lang/String;)V */
    public static void sendVideoDuration(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "seconds";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        i0 = api.android.text.TextUtils.isEmpty(arg1);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = "0";
                        block = 4; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    o0 = ((api.D5.q) self).b;
                    o1 = api.D5.i.$allocate();
                    ((api.D5.i) o1).$init(self, Float.intBitsToFloat(iA1));
                    ((api.android.os.Handler) o0).post(o1);
                    return;
                case 6:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    return;
            }
        }
    }

    /** sendVideoId(Ljava/lang/String;)Z */
    public static int sendVideoId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "videoId";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.k.$allocate();
        ((api.D5.k) o1).$init(self, arg1);
        iA1 = ((api.android.os.Handler) o0).post(o1);
        return iA1;
    }

    /** sendVideoLoadedFraction(Ljava/lang/String;)V */
    public static void sendVideoLoadedFraction(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fraction";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        iA1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.D5.q) self).b;
                    o1 = api.D5.n.$allocate();
                    ((api.D5.n) o1).$init(self, Float.intBitsToFloat(iA1));
                    ((api.android.os.Handler) o0).post(o1);
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    return;
            }
        }
    }

    /** sendYouTubeIFrameAPIReady()Z */
    public static int sendYouTubeIFrameAPIReady(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.D5.q) self).b;
        o1 = api.D5.g.$allocate();
        ((api.D5.g) o1).$init(self);
        i0 = ((api.android.os.Handler) o0).post(o1);
        return i0;
    }
}
