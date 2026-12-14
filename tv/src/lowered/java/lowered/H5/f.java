package lowered.H5;

/** H5.f */
public final class f {
    /** Landroid/webkit/WebView; */
    public Object a;
    /** Landroid/os/Handler; */
    public Object b;
    /** Ljava/util/Set; */
    public Object c;

    /** <init>(Landroid/webkit/WebView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "webView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.H5.f) self).a = arg1;
        arg1 = api.android.os.Handler.$allocate();
        o0 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) arg1).$init(o0);
        ((api.H5.f) self).b = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.H5.f) self).c = arg1;
        return;
    }

    /** f(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/List;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.H5.f.i(arg1, arg2, arg3);
        return;
    }

    /** i(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/List;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "$this_invoke";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "$function";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "$stringArgs";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        i8 = 62;
        i9 = 0;
        o9 = null;
        o2 = ",";
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = arg3;
        arg3 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "javascript:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = "(";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg2 = ")";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.android.webkit.WebView) arg1).loadUrl(arg2);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.H5.f) self).a;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o2 = "pauseVideo";
        ((api.H5.f) self).h(o0, o2, o1);
        return;
    }

    /** b(Ljava/lang/String;F)V */
    public static void b(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        o0 = "videoId";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.H5.f) self).a;
        oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA2};
        oA2 = "cueVideo";
        ((api.H5.f) self).h(o0, oA2, arg1);
        return;
    }

    /** c(LE5/d;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.H5.f) self).c;
        iA1 = ((api.java.util.Set) o0).remove(arg1);
        return iA1;
    }

    /** d(Ljava/lang/String;F)V */
    public static void d(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        o0 = "videoId";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.H5.f) self).a;
        oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA2};
        oA2 = "loadVideo";
        ((api.H5.f) self).h(o0, oA2, arg1);
        return;
    }

    /** e(LE5/d;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.H5.f) self).c;
        iA1 = ((api.java.util.Set) o0).add(arg1);
        return iA1;
    }

    /** g()Ljava/util/Set; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H5.f) self).c;
        return o0;
    }

    /** h(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 6; continue; }
                case 2:
                    o3 = ((Object[]) arg3)[i2];
                    i4 = (o3 instanceof api.java.lang.String ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "\'";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    block = 5; continue;
                case 4:
                    o3 = ((api.java.lang.Object) o3).$toString();
                case 5:
                    ((api.java.util.Collection) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    arg3 = ((api.H5.f) self).b;
                    o1 = api.H5.e.$allocate();
                    ((api.H5.e) o1).$init(arg1, arg2, o0);
                    ((api.android.os.Handler) arg3).post(o1);
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.H5.f) self).c;
        ((api.java.util.Set) o0).clear();
        o0 = ((api.H5.f) self).b;
        i1 = 0;
        o1 = null;
        ((api.android.os.Handler) o0).removeCallbacksAndMessages(o1);
        return;
    }
}
