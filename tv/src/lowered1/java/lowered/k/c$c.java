package lowered.k;

/** k.c$c */
public final class c$c {
    /** Lk/c; */
    public Object e;
    public String i;
    public boolean j;
    public String k;
    /** Ll/b; */
    public Object l;

    /** <init>(Lk/c;Ljava/lang/String;ZLjava/lang/String;Ll/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.k.c$c) self).e = arg1;
        ((api.k.c$c) self).i = arg2;
        ((api.k.c$c) self).j = arg3;
        ((api.k.c$c) self).k = arg4;
        ((api.k.c$c) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.k.c$c) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.c$c) self).e;
                    i0 = ((api.k.c) o0).U1();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.k.c.R1();
                    o1 = "Automation is disabled, automation action will not be executed";
                    ((api.F2.n) o0).error(o1);
                    return;
                case 2:
                    o0 = ((api.k.c$c) self).i;
                    o1 = ((api.k.c$c) self).e;
                    o1 = ((api.k.c) o1).V1();
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o4 = "getString(...)";
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.k.c.R1();
                    o5 = "Received wrong password, automation action will not be executed";
                    ((api.F2.n) o0).error(o5);
                    i0 = ((api.k.c$c) self).j;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.k.c$c) self).e;
                    o0 = api.k.c.S1(o0);
                    o5 = ((api.k.c$c) self).e;
                    o5 = api.k.c.O0(o5);
                    i6 = api.e.j.y;
                    o5 = ((api.android.content.Context) o5).getString(i6);
                    api.kotlin.jvm.internal.p.e(o5, o4);
                    api.B0.c.O(o0, o5, i2, i1, o3);
                case 5:
                    return;
                case 6:
                    o0 = api.k.c.R1();
                    o5 = ((api.k.c$c) self).k;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Starting executing automation action \'";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = "\'";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.n) o0).info(o5);
                    o0 = ((api.k.c$c) self).k;
                    o5 = ((api.k.c$c) self).e;
                    o6 = ((api.k.c$c) self).l;
                    o7 = api.k.c.z0(o5);
                    o0 = ((api.java.util.HashMap) o7).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.k.a.class);
                    i7 = (o0 instanceof api.k.a$b ? 1 : 0);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.k.a$b.class);
                    o0 = ((api.k.a$b) o0).c();
                    block = 21; continue;
                case 8:
                    i7 = (o0 instanceof api.k.a$a ? 1 : 0);
                    if (i7 == 0) { block = 19; continue; }
                case 9:
                    i7 = (o6 instanceof api.l.a ? 1 : 0);
                    if (i7 == 0) { block = 11; continue; }
                case 10:
                    o6 = bridge.Runtime.cast(o6, api.l.a.class);
                    block = 12; continue;
                case 11:
                    o6 = o3;
                case 12:
                    if (o6 == null) { block = 18; continue; }
                case 13:
                    o6 = ((api.l.a) o6).a();
                    if (o6 == null) { block = 18; continue; }
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.k.a$a.class);
                    o7 = ((api.k.a$a) o0).b();
                    o6 = ((api.android.os.BaseBundle) o6).get(o7);
                    if (o6 == null) { block = 18; continue; }
                case 15:
                    o6 = ((api.java.lang.Object) o6).$toString();
                    if (o6 == null) { block = 18; continue; }
                case 16:
                    o0 = ((api.k.a$a) o0).a(o6);
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    o0 = api.k.c.O0(o5);
                    i5 = api.e.j.n;
                    o0 = ((api.android.content.Context) o0).getString(i5);
                    api.kotlin.jvm.internal.p.e(o0, o4);
                    block = 21; continue;
                case 19:
                    if (o0 != null) { block = 24; continue; }
                case 20:
                    o0 = api.k.c.O0(o5);
                    i5 = api.e.j.m;
                    o0 = ((api.android.content.Context) o0).getString(i5);
                    api.kotlin.jvm.internal.p.e(o0, o4);
                case 21:
                    i4 = ((api.k.c$c) self).j;
                    if (i4 != 0) { block = 23; continue; }
                case 22:
                    o4 = ((api.k.c$c) self).e;
                    o4 = api.k.c.S1(o4);
                    api.B0.c.O(o4, o0, i2, i1, o3);
                case 23:
                    return;
                case 24:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
