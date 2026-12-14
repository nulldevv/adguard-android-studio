package lowered.g3;

/** g3.h */
public final class h {
    /** Lg3/h; */
    public static Object a;
    /** LC3/n; */
    public static Object b;
    /** Le7/g; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.g3.h.$allocate();
        ((api.g3.h) o0).$init();
        api.g3.h.a = o0;
        o0 = api.C3.q.a;
        o1 = api.g3.h.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.g3.h.b = o0;
        o0 = api.g3.h$b.e;
        o0 = api.e7.h.b(o0);
        api.g3.h.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lg3/h;Ljava/lang/String;Ljava/lang/String;Lg3/g;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.g3.h) arg1).d(arg2, arg3, arg4);
        return;
    }

    /** b(Ljava/lang/String;)Landroid/graphics/Bitmap; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) o1).$init(arg1);
                        o1 = ((api.java.net.URL) o1).openConnection();
                        o2 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                        api.kotlin.jvm.internal.p.e(o1, o2);
                        o1 = bridge.Runtime.cast(o1, api.java.net.HttpURLConnection.class);
                        i2 = 1;
                        ((api.java.net.URLConnection) o1).setDoInput(i2);
                        ((api.java.net.URLConnection) o1).connect();
                        o1 = ((api.java.net.URLConnection) o1).getInputStream();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.graphics.BitmapFactory.decodeStream(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.c.a(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = o2;
                    block = 11; continue;
                case 5:
                    o1 = caughtError;
                    block = 10; continue;
                case 6:
                    o2 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o3 = caughtError;
                case 9:
                    try {
                        api.q7.c.a(o1, o2);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    o2 = api.g3.h.b;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Error loading bitmap from ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o2).warn(arg1, o1);
                case 11:
                    return o0;
            }
        }
    }

    /** c()Lm3/L; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g3.h.c;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.L.class);
        return o0;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;Lg3/g;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i5 = 0, i7 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "itemprop";
                    o1 = "property";
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "https://www.youtube.com/watch?v=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = "&hl=";
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        ((api.java.lang.StringBuilder) o2).append(arg2);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        arg1 = api.i9.c.a(arg1);
                        arg2 = "Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/85.0.4183.121 Safari/537.36";
                        arg1 = ((api.i9.a) arg1).a(arg2);
                        arg1 = ((api.i9.a) arg1).get();
                        arg2 = api.g3.h.b;
                        o2 = ((api.l9.f) arg1).W0();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Video page title: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.n) arg2).info(o2);
                        arg2 = "meta";
                        arg2 = ((api.l9.h) arg1).l0(arg2);
                        arg2 = ((api.java.util.AbstractCollection) arg2).iterator();
                        i2 = 0;
                        o2 = null;
                        o3 = o2;
                        o4 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i5 = ((api.java.util.Iterator) arg2).hasNext();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    o6 = "content";
                    if (i5 == 0) { block = 10; continue; }
                case 4:
                    try {
                        o5 = ((api.java.util.Iterator) arg2).next();
                        o5 = bridge.Runtime.cast(o5, api.l9.h.class);
                        o7 = ((api.l9.m) o5).c(o1);
                        o8 = "og:title";
                        i7 = api.kotlin.jvm.internal.p.b(o7, o8);
                        if (i7 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.l9.m) o5).c(o6);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o7 = ((api.l9.m) o5).c(o1);
                        o8 = "og:image";
                        i7 = api.kotlin.jvm.internal.p.b(o7, o8);
                        if (i7 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o5 = ((api.l9.m) o5).c(o6);
                        if (o5 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o4 = ((api.g3.h) self).b(o5);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        arg2 = "author";
                        arg1 = ((api.l9.h) arg1).k0(o0, arg2);
                        arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        iA2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (iA2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        arg2 = ((api.java.util.Iterator) arg1).next();
                        arg2 = bridge.Runtime.cast(arg2, api.l9.h.class);
                        o1 = "name";
                        arg2 = ((api.l9.h) arg2).k0(o0, o1);
                        api.kotlin.jvm.internal.p.d(arg2);
                        i1 = ((api.java.util.Collection) arg2).isEmpty();
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        i1 = 0;
                        o1 = null;
                        arg2 = ((api.java.util.AbstractList) arg2).get(i1);
                        arg2 = bridge.Runtime.cast(arg2, api.l9.h.class);
                        o2 = ((api.l9.m) arg2).c(o6);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        ((api.g3.g) arg3).f(o3, o2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    arg2 = api.g3.h.b;
                    o0 = "Error fetching video page!";
                    ((api.C3.n) arg2).warn(o0, arg1);
                    ((api.g3.g) arg3).g(arg1);
                case 17:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/String;Lg3/g;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "videoId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "locale";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.g3.h) self).c();
        o1 = api.g3.h$a.$allocate();
        ((api.g3.h$a) o1).$init(arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
