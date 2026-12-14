package lowered.y2;

/** y2.h */
public final class h {
    /** Lm3/e; */
    public Object a;
    /** Ly2/d; */
    public Object b;

    /** <init>(Lm3/e;Ly2/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "launcher";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y2.h) self).a = arg1;
        ((api.y2.h) self).b = arg2;
        return;
    }

    /** <init>(Lm3/e;Ly2/d;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.y2.b.a;
                case 2:
                    ((api.y2.h) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** b(Ly2/h;)Ly2/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y2.h) arg1).b;
        return arg1;
    }

    /** a(Landroid/content/Context;Ly2/c;Landroid/net/Uri;I)Ly2/g; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.y2.c$i.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o4 = "navigate to apps management";
                    o1 = api.y2.h.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = arg1;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.y2.d) o1).a(o2, o3, o4, o5, i6);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 2:
                    o0 = api.y2.c$j.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o4 = "navigate to apps operating through proxy";
                    o1 = api.y2.h.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = arg1;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.y2.d) o1).a(o2, o3, o4, o5, i6);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 4:
                    i0 = (arg2 instanceof api.y2.c$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.h2.a.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$c.class);
                    o2 = ((api.y2.c$c) arg2).a();
                    arg2 = ((api.y2.c$c) arg2).b();
                    ((api.h2.a) o1).$init(o2, arg2);
                    arg2 = api.h2.a.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to dns servers";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 6:
                    i0 = (arg2 instanceof api.y2.c$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.h2.b.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$d.class);
                    arg2 = ((api.y2.c$d) arg2).a();
                    ((api.h2.b) o1).$init(arg2);
                    arg2 = api.h2.b.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to dns servers";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 8:
                    i0 = (arg2 instanceof api.y2.c$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.X1.a.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$b.class);
                    arg2 = ((api.y2.c$b) arg2).a();
                    ((api.X1.a) o1).$init(arg2);
                    arg2 = api.X1.a.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to custom filter group";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 10:
                    i0 = (arg2 instanceof api.y2.c$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.P1.a.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$f.class);
                    arg2 = ((api.y2.c$f) arg2).a();
                    ((api.P1.a) o1).$init(arg2);
                    arg2 = api.P1.a.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to apply settings fragment";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 12:
                    o0 = api.y2.c$l.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o4 = "navigate to about license";
                    o1 = api.y2.h.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = arg1;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.y2.d) o1).a(o2, o3, o4, o5, i6);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 14:
                    i0 = (arg2 instanceof api.y2.c$a ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.w2.a.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$a.class);
                    arg2 = ((api.y2.c$a) arg2).a();
                    ((api.w2.a) o1).$init(arg2);
                    arg2 = api.w2.a.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to about license";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 16:
                    i0 = (arg2 instanceof api.y2.c$g ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 17:
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$g.class);
                    o0 = ((api.y2.c$g) arg2).a();
                    o1 = api.y2.h$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    o2 = api.w2.c.class;
                    if (i0 == i1) { block = 21; continue; }
                case 18:
                    i1 = 2;
                    if (i0 != i1) { block = 20; continue; }
                case 19:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.w2.c.$allocate();
                    arg2 = ((api.y2.c$g) arg2).b();
                    ((api.w2.c) o1).$init(arg2);
                    arg2 = api.kotlin.jvm.internal.H.b(o2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.PromoActivity.class;
                    i5 = 0;
                    o5 = null;
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 20:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 21:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.w2.c.$allocate();
                    arg2 = ((api.y2.c$g) arg2).b();
                    ((api.w2.c) o1).$init(arg2);
                    arg2 = api.kotlin.jvm.internal.H.b(o2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to about license";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 22:
                    o0 = api.y2.c$k.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o4 = "navigate to firewall quick actions";
                    o1 = api.y2.h.b(self);
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o2 = arg1;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.y2.d) o1).a(o2, o3, o4, o5, i6);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 24:
                    i0 = (arg2 instanceof api.y2.c$e ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.W1.q.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$e.class);
                    arg2 = ((api.y2.c$e) arg2).a();
                    ((api.W1.q) o1).$init(arg2);
                    arg2 = api.W1.q.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to extensions";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                    block = 28; continue;
                case 26:
                    i0 = (arg2 instanceof api.y2.c$h ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    o0 = ((api.y2.h) self).a;
                    o1 = api.P1.v0.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.y2.c$h.class);
                    arg2 = ((api.y2.c$h) arg2).a();
                    ((api.P1.v0) o1).$init(arg2);
                    arg2 = api.P1.v0.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    ((api.m3.e) o0).a(arg2, o1);
                    o2 = api.y2.h.b(self);
                    o4 = api.com.adguard.android.ui.activity.MainActivity.class;
                    o5 = "navigate to import settings by link";
                    o3 = arg1;
                    o6 = arg3;
                    i7 = arg4;
                    ((api.y2.d) o2).a(o3, o4, o5, o6, i7);
                    arg1 = api.y2.g$a.a;
                case 28:
                    return arg1;
                case 29:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
