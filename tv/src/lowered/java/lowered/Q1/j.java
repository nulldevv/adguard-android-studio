package lowered.Q1;

/** Q1.j */
public final class j {
    /** Lp2/e; */
    public Object a;
    /** LQ1/d; */
    public Object b;

    /** <init>(Lp2/e;LQ1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "launcher";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Q1.j) self).a = arg1;
        ((api.Q1.j) self).b = arg2;
        return;
    }

    /** <init>(Lp2/e;LQ1/d;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.Q1.b.a;
                case 2:
                    ((api.Q1.j) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** b(LQ1/j;)LQ1/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.Q1.j) arg1).b;
        return arg1;
    }

    /** a(Landroid/content/Context;LQ1/c;Landroid/net/Uri;I)LQ1/g; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = (arg2 instanceof api.Q1.c$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Q1.j) self).a;
                    o1 = api.F1.a.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.Q1.c$c.class);
                    o2 = ((api.Q1.c$c) arg2).a();
                    arg2 = ((api.Q1.c$c) arg2).b();
                    ((api.F1.a) o1).$init(o2, arg2);
                    arg2 = api.F1.a.class;
                    arg2 = api.kotlin.jvm.internal.G.b(arg2);
                    ((api.p2.e) o0).b(arg2, o1);
                    o2 = api.Q1.j.b(self);
                    o4 = api.com.adguard.android.ui.activity.tv.TvMainActivity.class;
                    o5 = "navigate to tv dns servers";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.Q1.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.Q1.g$a.a;
                    block = 24; continue;
                case 2:
                    i0 = (arg2 instanceof api.Q1.c$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.Q1.j) self).a;
                    o1 = api.F1.b.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.Q1.c$d.class);
                    arg2 = ((api.Q1.c$d) arg2).a();
                    ((api.F1.b) o1).$init(arg2);
                    arg2 = api.F1.b.class;
                    arg2 = api.kotlin.jvm.internal.G.b(arg2);
                    ((api.p2.e) o0).b(arg2, o1);
                    o2 = api.Q1.j.b(self);
                    o4 = api.com.adguard.android.ui.activity.tv.TvMainActivity.class;
                    o5 = "navigate to tv dns servers";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.Q1.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.Q1.g$a.a;
                    block = 24; continue;
                case 4:
                    o0 = api.Q1.c$l.a;
                    i0 = api.kotlin.jvm.internal.p.a(arg2, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.Q1.j.b(self);
                    o3 = api.com.adguard.android.ui.activity.tv.TvMainActivity.class;
                    o4 = "navigate to tv about license";
                    o2 = arg1;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.Q1.d) o1).a(o2, o3, o4, o5, i6);
                    arg1 = api.Q1.g$a.a;
                    block = 24; continue;
                case 6:
                    arg1 = api.Q1.c$i.a;
                    iA1 = api.kotlin.jvm.internal.p.a(arg2, arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 23; continue;
                case 8:
                    arg1 = api.Q1.c$j.a;
                    iA1 = api.kotlin.jvm.internal.p.a(arg2, arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 23; continue;
                case 10:
                    iA1 = (arg2 instanceof api.Q1.c$b ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    block = 23; continue;
                case 12:
                    iA1 = (arg2 instanceof api.Q1.c$f ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 23; continue;
                case 14:
                    iA1 = (arg2 instanceof api.Q1.c$a ? 1 : 0);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    block = 23; continue;
                case 16:
                    iA1 = (arg2 instanceof api.Q1.c$g ? 1 : 0);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    block = 23; continue;
                case 18:
                    arg1 = api.Q1.c$k.a;
                    iA1 = api.kotlin.jvm.internal.p.a(arg2, arg1);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    block = 23; continue;
                case 20:
                    iA1 = (arg2 instanceof api.Q1.c$e ? 1 : 0);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    iA1 = (arg2 instanceof api.Q1.c$h ? 1 : 0);
                    if (iA1 == 0) { block = 25; continue; }
                case 23:
                    arg1 = api.Q1.g$b.a;
                case 24:
                    return arg1;
                case 25:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
