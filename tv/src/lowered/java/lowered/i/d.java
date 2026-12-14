package lowered.i;

/** i.d */
public final class d {
    /** Li/d$c; */
    public static Object t;
    /** LF2/n; */
    public static Object u;
    /** Lm2/b$a; */
    public static Object v;
    /** Landroid/content/Context; */
    public Object g;
    /** Ls1/h; */
    public Object h;
    /** LU0/a; */
    public Object i;
    /** LB0/c; */
    public Object j;
    /** Ls1/a; */
    public Object k;
    /** LB4/f; */
    public Object l;
    /** LT2/a; */
    public Object m;
    /** La3/c; */
    public Object n;
    /** Lp2/M; */
    public Object o;
    /** Lq2/c; */
    public Object p;
    public volatile int q;
    /** Li/b; */
    public Object r;
    /** Lm2/a; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.i.d$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i.d$c) o0).$init(o1);
        api.i.d.t = o0;
        o0 = api.F2.q.a;
        o1 = api.i.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.i.d.u = o0;
        o0 = api.m2.b$a.$allocate();
        l1 = 1800000L;
        ((api.m2.b$a) o0).$init(l1);
        api.i.d.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/h;LU0/a;LB0/c;Ls1/a;LB4/f;Lp2/e;LT2/a;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null;
        int i3 = 0, i4 = 0, i5 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        long l3 = 0L, l16 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg8;
        o8 = arg9;
        o9 = arg10;
        o10 = "context";
        api.kotlin.jvm.internal.p.f(o1, o10);
        o10 = "links";
        api.kotlin.jvm.internal.p.f(o2, o10);
        o10 = "settingsManager";
        api.kotlin.jvm.internal.p.f(o3, o10);
        o10 = "notificationManager";
        api.kotlin.jvm.internal.p.f(o4, o10);
        o10 = "configurations";
        api.kotlin.jvm.internal.p.f(o5, o10);
        o10 = "localization";
        api.kotlin.jvm.internal.p.f(o6, o10);
        o10 = "bus";
        o11 = arg7;
        api.kotlin.jvm.internal.p.f(o11, o10);
        o10 = "httpClient";
        api.kotlin.jvm.internal.p.f(o7, o10);
        o10 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(o8, o10);
        o10 = "threading";
        api.kotlin.jvm.internal.p.f(o9, o10);
        o10 = "application";
        ((api.P2.a) o0).$init(o10, o9);
        ((api.i.d) o0).g = o1;
        ((api.i.d) o0).h = o2;
        ((api.i.d) o0).i = o3;
        ((api.i.d) o0).j = o4;
        ((api.i.d) o0).k = o5;
        ((api.i.d) o0).l = o6;
        ((api.i.d) o0).m = o7;
        ((api.i.d) o0).n = o8;
        ((api.i.d) o0).o = o9;
        o2 = api.q2.c.$allocate();
        o3 = api.m2.a.$allocate();
        o13 = api.m2.b$d.b;
        o16 = api.i.d$h.e;
        i17 = 6;
        i18 = 0;
        o18 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        o12 = o3;
        ((api.m2.a) o12).$init(o13, i14, i15, o16, i17, o18);
        o4 = api.q2.a.WithReceivedLastEvent;
        ((api.q2.c) o2).$init(o3, o9, o4);
        ((api.i.d) o0).p = o2;
        o2 = api.i.b.$allocate();
        o13 = api.i.d$e.$allocate();
        ((api.i.d$e) o13).$init(o0);
        o14 = ((api.s1.a) arg5).k();
        o15 = ((api.s1.a) arg5).n();
        i3 = ((api.s1.a) arg5).e();
        l3 = (long) i3;
        o1 = ((api.android.content.Context) arg1).getPackageManager();
        o5 = "getPackageManager(...)";
        api.kotlin.jvm.internal.p.e(o1, o5);
        o12 = o2;
        l16 = l3;
        o18 = o1;
        ((api.i.b) o12).$init(o13, o14, o15, l16, o18);
        ((api.i.d) o0).r = o2;
        o1 = api.m2.a.$allocate();
        o17 = api.i.d.v;
        o2 = api.i.d$f.$allocate();
        ((api.i.d$f) o2).$init(o0);
        i21 = 4;
        i22 = 0;
        o22 = null;
        i18 = 1;
        i19 = 0;
        o19 = null;
        o16 = o1;
        o20 = o2;
        ((api.m2.a) o16).$init(o17, i18, i19, o20, i21, o22);
        ((api.i.d) o0).s = o1;
        o1 = api.i.d$a.$allocate();
        ((api.i.d$a) o1).$init(o0);
        o2 = api.h3.b.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        arg1 = arg7;
        arg2 = o2;
        iA3 = i3;
        iA4 = i4;
        iA5 = i5;
        arg6 = o1;
        ((api.p2.e) arg1).c(arg2, iA3, iA4, iA5, arg6);
        return;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.i.d.u;
        return o0;
    }

    /** V1(Li/d;Ljava/io/File;Ljava/lang/String;)Li/a; */
    public static Object V1(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.i.d) arg1).i2(arg2, arg3);
        return arg1;
    }

    /** W1(Li/d;Lq2/d;Ljava/lang/String;Ljava/lang/String;)V */
    public static void W1(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.i.d) arg1).k2(arg2, arg3, arg4);
        return;
    }

    /** X1(Li/d;)LT2/l; */
    public static Object X1(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).l2();
        return arg1;
    }

    /** Y1(Li/d;)Li/b; */
    public static Object Y1(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).r;
        return arg1;
    }

    /** Z1(Li/d;)Lm2/a; */
    public static Object Z1(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).s;
        return arg1;
    }

    /** a2(Li/d;)Ls1/a; */
    public static Object a2(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).k;
        return arg1;
    }

    /** b2(Li/d;)La3/c; */
    public static Object b2(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).n;
        return arg1;
    }

    /** c2(Li/d;)Ls1/h; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).h;
        return arg1;
    }

    /** d2(Li/d;)LB4/f; */
    public static Object d2(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).l;
        return arg1;
    }

    /** e2(Li/d;)LU0/a; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).i;
        return arg1;
    }

    /** f2(Li/d;Lh3/b;)V */
    public static void f2(Object arg1, Object arg2) throws Throwable {
        ((api.i.d) arg1).p2(arg2);
        return;
    }

    /** g2(Li/d;)Ljava/util/List; */
    public static Object g2(Object arg1) throws Throwable {
        arg1 = ((api.i.d) arg1).s2();
        return arg1;
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.i.d$k.$allocate();
        ((api.i.d$k) o0).$init(self);
        i1 = 2;
        o1 = new api.B6.a[i1];
        o2 = api.i.d$j.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.n6.q.p(o1);
        return o0;
    }

    /** h2()V */
    public static void h2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.i.d) self).j;
        o1 = api.B0.c$e.b;
        ((api.P3.b) o0).k(o1);
        o0 = ((api.i.d) self).i;
        i1 = 0;
        o1 = null;
        ((api.U0.a) o0).S0(i1);
        o0 = ((api.i.d) self).i;
        ((api.U0.a) o0).C0(i1);
        return;
    }

    /** i2(Ljava/io/File;Ljava/lang/String;)Li/a; */
    public static Object i2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.d) self).r;
                    arg1 = ((api.i.b) o0).a(arg1, arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.i.a$b.$allocate();
                    arg2 = api.i.a$b$a.FileOperationFailed;
                    ((api.i.a$b) arg1).$init(arg2);
                    return arg1;
                case 2:
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    i0 = api.V7.o.y(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    o0 = ((api.i.d) self).r;
                    i0 = ((api.i.b) o0).j(arg1, arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = api.i.d.u;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The downloaded APK does not belong to version ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).info(arg2);
                    ((api.java.io.File) arg1).delete();
                    arg1 = api.i.a$b.$allocate();
                    arg2 = api.i.a$b$a.InvalidApk;
                    ((api.i.a$b) arg1).$init(arg2);
                    return arg1;
                case 7:
                    arg2 = ((api.i.d) self).r;
                    ((api.i.b) arg2).o(arg1);
                    arg2 = ((api.i.d) self).g;
                    arg1 = ((api.i.d) self).m2(arg2, arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = api.i.a$b.$allocate();
                    arg2 = api.i.a$b$a.EmptyFileUri;
                    ((api.i.a$b) arg1).$init(arg2);
                    return arg1;
                case 9:
                    arg2 = api.i.a$a.$allocate();
                    ((api.i.a$a) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** j2(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V */
    public static void j2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "processProgress";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = ((api.i.d) self).p;
        oA3 = ((api.q2.c) o0).i(arg4, arg3);
        arg4 = api.i.d$g.$allocate();
        ((api.i.d$g) arg4).$init(self, arg1, arg2);
        ((api.q2.d) oA3).h(arg4);
        return;
    }

    /** k2(Lq2/d;Ljava/lang/String;Ljava/lang/String;)V */
    public static void k2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.d) self).r;
                    o0 = ((api.i.b) o0).e(arg3);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.i.d) self).g;
                    o1 = ((api.i.d) self).m2(o1, o0);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg2 = api.i.d.u;
                    arg3 = ((api.java.io.File) o0).getName();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Reusing the stored APK ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) arg2).info(arg3);
                    arg2 = api.i.a$a.$allocate();
                    ((api.i.a$a) arg2).$init(o1);
                    ((api.q2.d) arg1).g(arg2);
                    ((api.q2.d) arg1).c();
                    return;
                case 3:
                    o1 = api.i.d.u;
                    o0 = ((api.java.io.File) o0).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The stored APK ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " cannot be handed to the installer, downloading the APK again";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).warn(o0);
                case 4:
                    o0 = ((api.i.d) self).r;
                    o0 = ((api.i.b) o0).q(arg3);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg2 = api.i.d.u;
                    arg3 = "APK downloading error, the file path is empty";
                    ((api.F2.n) arg2).info(arg3);
                    arg2 = api.i.a$b.$allocate();
                    arg3 = api.i.a$b$a.EmptyFilePath;
                    ((api.i.a$b) arg2).$init(arg3);
                    ((api.q2.d) arg1).g(arg2);
                    ((api.q2.d) arg1).c();
                    return;
                case 6:
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i1 = ((api.java.io.File) o0).delete();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    arg2 = api.i.d.u;
                    arg3 = "APK downloading error, the existing file not deleted";
                    ((api.F2.n) arg2).info(arg3);
                    arg2 = api.i.a$b.$allocate();
                    arg3 = api.i.a$b$a.FileNotDeleted;
                    ((api.i.a$b) arg2).$init(arg3);
                    ((api.q2.d) arg1).g(arg2);
                    ((api.q2.d) arg1).c();
                    return;
                case 9:
                    o1 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i2 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o1).$init(i2);
                case 10:
                    try {
                        o2 = api.G2.a.a;
                        arg3 = ((api.i.d) self).o2(arg1, o0, arg3, o1);
                        iA2 = ((api.G2.a) o2).e(o0, arg2, arg3);
                        ((api.i.d) self).q = iA2;
                        ((api.java.util.concurrent.CountDownLatch) o1).await();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    ((api.java.io.File) o0).delete();
                    ((api.q2.d) arg1).c();
                    return;
                case 12:
                    arg1 = caughtError;
                    ((api.java.io.File) o0).delete();
                    throw (Throwable) arg1;
            }
        }
    }

    /** l2()LT2/l; */
    public static Object l2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i.d.u;
                    o1 = "Requesting app updates";
                    ((api.F2.n) o0).info(o1);
                    o0 = ((api.i.d) self).m;
                    o1 = ((api.i.d) self).h;
                    o1 = ((api.s1.h) o1).b();
                    o2 = api.i.d$i.$allocate();
                    ((api.i.d$i) o2).$init(self);
                    o0 = ((api.T2.a) o0).d(o1, o2);
                    i1 = ((api.T2.l) o0).c();
                    i2 = 200;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** m2(Landroid/content/Context;Ljava/io/File;)Landroid/net/Uri; */
    public static Object m2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.d) self).k;
                    o0 = ((api.s1.a) o0).n();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ".file.provider";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 1:
                    try {
                        arg1 = api.androidx.core.content.FileProvider.getUriForFile(arg1, o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.i.d.u;
                    arg2 = ((api.java.io.File) arg2).getPath();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to get uri for file ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) arg1).warn(arg2);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** n2(Landroid/app/Activity;Landroid/net/Uri;)V */
    public static void n2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.i.d) self).h2();
        o0 = api.t4.a.a;
        ((api.t4.a) o0).c(arg1, arg2);
        return;
    }

    /** o2(Lq2/d;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/CountDownLatch;)Li/d$l; */
    public static Object o2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.i.d$l.$allocate();
        o0 = o6;
        o1 = arg1;
        o2 = arg4;
        o3 = self;
        o4 = arg2;
        o5 = arg3;
        ((api.i.d$l) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** p2(Lh3/b;)V */
    public static void p2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.h3.b) arg1).a();
                    o0 = api.o1.p.UpdateChannel;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.i.d) self).s;
                    ((api.m2.a) arg1).g();
                case 2:
                    return;
            }
        }
    }

    /** q2(I)V */
    public static void q2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B0.c$e.b;
                    i0 = ((api.P3.e) o0).a();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.i.d) self).i;
                    i0 = 0;
                    o0 = null;
                    ((api.U0.a) oA1).C0(i0);
                case 2:
                    return;
            }
        }
    }

    /** r2()V */
    public static void r2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.i.d) self).o;
        o0 = ((api.p2.M) o0).getBackground();
        o1 = api.i.d$m.$allocate();
        ((api.i.d$m) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** s2()Ljava/util/List; */
    public static Object s2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.i.d) self).g;
                    o1 = ((api.android.content.Context) o1).getExternalCacheDir();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o3 = api.i.b$b.$allocate();
                    ((api.i.b$b) o3).$init(o1, i2);
                    ((api.java.util.Collection) o0).add(o3);
                case 2:
                    o1 = api.android.os.Environment.DIRECTORY_DOWNLOADS;
                    o1 = api.android.os.Environment.getExternalStoragePublicDirectory(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o3 = api.i.b$b.$allocate();
                    i4 = 1;
                    ((api.i.b$b) o3).$init(o1, i4);
                    ((api.java.util.Collection) o0).add(o3);
                case 4:
                    o1 = api.i.b$b.$allocate();
                    o3 = ((api.i.d) self).g;
                    o3 = ((api.android.content.Context) o3).getCacheDir();
                    o4 = "getCacheDir(...)";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    ((api.i.b$b) o1).$init(o3, i2);
                    ((api.java.util.Collection) o0).add(o1);
                    return o0;
            }
        }
    }
}
