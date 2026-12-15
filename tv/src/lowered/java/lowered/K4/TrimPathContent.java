package lowered.K4;

/** TrimPathContent.java (K4.u) */
public final class TrimPathContent {
    public String a;
    public boolean b;
    /** Ljava/util/List; */
    public Object c;
    /** LP4/s$a; */
    public Object d;
    /** LL4/a; */
    public Object e;
    /** LL4/a; */
    public Object f;
    /** LL4/a; */
    public Object g;

    /** <init>(LQ4/b;LP4/s;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.K4.TrimPathContent) self).c = o0;
        o0 = ((api.P4.ShapeTrimPath) arg2).c();
        ((api.K4.TrimPathContent) self).a = o0;
        i0 = ((api.P4.ShapeTrimPath) arg2).g();
        ((api.K4.TrimPathContent) self).b = i0;
        o0 = ((api.P4.ShapeTrimPath) arg2).f();
        ((api.K4.TrimPathContent) self).d = o0;
        o0 = ((api.P4.ShapeTrimPath) arg2).e();
        o0 = ((api.O4.AnimatableFloatValue) o0).m();
        ((api.K4.TrimPathContent) self).e = o0;
        o1 = ((api.P4.ShapeTrimPath) arg2).b();
        o1 = ((api.O4.AnimatableFloatValue) o1).m();
        ((api.K4.TrimPathContent) self).f = o1;
        arg2 = ((api.P4.ShapeTrimPath) arg2).d();
        arg2 = ((api.O4.AnimatableFloatValue) arg2).m();
        ((api.K4.TrimPathContent) self).g = arg2;
        ((api.Q4.BaseLayer) arg1).i(o0);
        ((api.Q4.BaseLayer) arg1).i(o1);
        ((api.Q4.BaseLayer) arg1).i(arg2);
        ((api.L4.BaseKeyframeAnimation) o0).a(self);
        ((api.L4.BaseKeyframeAnimation) o1).a(self);
        ((api.L4.BaseKeyframeAnimation) arg2).a(self);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.K4.TrimPathContent) self).c;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.K4.TrimPathContent) self).c;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.L4.BaseKeyframeAnimation$b.class);
                    ((api.L4.BaseKeyframeAnimation$b) o1).a();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** c(LL4/a$b;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.TrimPathContent) self).c;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** f()LL4/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.TrimPathContent) self).f;
        return o0;
    }

    /** g()LL4/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.TrimPathContent) self).g;
        return o0;
    }

    /** i()LL4/a; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.TrimPathContent) self).e;
        return o0;
    }

    /** j()LP4/s$a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.TrimPathContent) self).d;
        return o0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.K4.TrimPathContent) self).b;
        return i0;
    }
}
