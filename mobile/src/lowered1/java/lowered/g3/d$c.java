package lowered.g3;

/** g3.d$c */
public final class d$c {
    /** Lg3/d; */
    public Object a;

    /** <init>(Lg3/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.g3.d$c) self).a = arg1;
        ((api.v6.a) self).$init();
        return;
    }

    /** e(Lu6/e;Lu6/c;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "youTubePlayer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "error";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = api.g3.d.O();
        o0 = ((api.g3.d$c) self).a;
        o0 = ((api.g3.d) o0).P();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Error playing video ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ": ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.a) arg1).warn(arg2);
        arg1 = ((api.g3.d$c) self).a;
        ((api.g3.d) arg1).a0();
        return;
    }

    /** g(Lu6/e;F)V */
    public static void g(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = "youTubePlayer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.v6.a) self).$parent$g(arg1, Float.intBitsToFloat(bits2));
        arg1 = ((api.g3.d$c) self).a;
        api.g3.d.H(arg1, Float.intBitsToFloat(bits2));
        return;
    }

    /** h(Lu6/e;Ljava/lang/String;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "youTubePlayer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "videoId";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = api.g3.d.O();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Opened recommended video: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.C3.a) arg1).info(o0);
        arg1 = api.g3.h.a;
        o0 = ((api.g3.d$c) self).a;
        o0 = ((api.g3.d) o0).N();
        o0 = ((api.g3.d$d) o0).b();
        o0 = ((api.t7.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        o1 = ((api.g3.d$c) self).a;
        ((api.g3.h) arg1).e(arg2, o0, o1);
        return;
    }

    /** j(Lu6/e;Lu6/d;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayer";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.u6.d.PAUSED;
                    if (arg2 != o0) { block = 4; continue; }
                case 1:
                    o0 = ((api.g3.d$c) self).a;
                    o0 = api.g3.d.t(o0);
                    o1 = api.u6.d.PLAYING;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    o0 = ((api.g3.d$c) self).a;
                    o0 = ((api.androidx.activity.ComponentActivity) o0).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i0 = ((api.androidx.lifecycle.Lifecycle$State) o0).isAtLeast(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.u6.e) arg1).c();
                    return;
                case 4:
                    arg1 = ((api.g3.d$c) self).a;
                    api.g3.d.E(arg1, arg2);
                    arg1 = api.u6.d.ENDED;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.g3.d$c) self).a;
                    ((api.g3.d) arg1).M();
                    block = 11; continue;
                case 6:
                    o0 = ((api.g3.d$c) self).a;
                    o1 = api.g3.d.C(o0);
                    arg1 = ((api.g3.d$c) self).a;
                    o2 = api.g3.d.z(arg1);
                    arg1 = ((api.g3.d$c) self).a;
                    o3 = api.g3.d.B(arg1);
                    arg1 = api.u6.d.PLAYING;
                    if (arg2 != arg1) { block = 9; continue; }
                case 7:
                    iA1 = 1;
                case 8:
                    i4 = iA1;
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 10:
                    arg1 = ((api.g3.d$c) self).a;
                    i5 = Float.floatToRawIntBits(api.g3.d.u(arg1));
                    arg1 = ((api.g3.d$c) self).a;
                    i6 = Float.floatToRawIntBits(api.g3.d.A(arg1));
                    ((api.g3.d) o0).b0(o1, o2, o3, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                case 11:
                    arg1 = ((api.g3.d$c) self).a;
                    ((api.androidx.appcompat.app.AppCompatActivity) arg1).invalidateOptionsMenu();
                    return;
            }
        }
    }

    /** k(Lu6/e;F)V */
    public static void k(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayer";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.v6.a) self).$parent$k(arg1, Float.intBitsToFloat(bits2));
                    arg1 = ((api.g3.d$c) self).a;
                    api.g3.d.F(arg1, Float.intBitsToFloat(bits2));
                    arg1 = ((api.g3.d$c) self).a;
                    arg1 = api.g3.d.t(arg1);
                    oA2 = api.u6.d.PLAYING;
                    if (arg1 == oA2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.g3.d$c) self).a;
                    o1 = api.g3.d.C(o0);
                    arg1 = ((api.g3.d$c) self).a;
                    o2 = api.g3.d.z(arg1);
                    arg1 = ((api.g3.d$c) self).a;
                    o3 = api.g3.d.B(arg1);
                    arg1 = ((api.g3.d$c) self).a;
                    i5 = Float.floatToRawIntBits(api.g3.d.u(arg1));
                    arg1 = ((api.g3.d$c) self).a;
                    i6 = Float.floatToRawIntBits(api.g3.d.A(arg1));
                    i4 = 1;
                    ((api.g3.d) o0).b0(o1, o2, o3, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    return;
            }
        }
    }
}
