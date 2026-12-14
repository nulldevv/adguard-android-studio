package lowered.S2;

/** S2.b$j */
public final class b$j {
    /** LS2/b; */
    public Object e;
    public int i;
    public boolean j;

    /** <init>(LS2/b;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.S2.b$j) self).e = arg1;
        ((api.S2.b$j) self).i = arg2;
        ((api.S2.b$j) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.S2.b$j) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.b$j) self).e;
                    o0 = api.S2.b.e(o0);
                    i1 = ((api.S2.b$j) self).i;
                    o2 = api.S2.b$j$a.$allocate();
                    i3 = ((api.S2.b$j) self).j;
                    ((api.S2.b$j$a) o2).$init(i3);
                    o0 = ((api.J.i) o0).T6(i1, o2);
                    ((api.m3.s) o0).c();
                    o0 = ((api.S2.b$j) self).e;
                    o0 = api.S2.b.c(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.S2.b$j) self).e;
                    o1 = api.S2.b.e(o1);
                    o1 = ((api.J.i) o1).C1();
                    ((api.J.h) o0).e(o1);
                case 2:
                    o0 = ((api.S2.b$j) self).e;
                    o0 = api.S2.b.d(o0);
                    o0 = ((api.C5.b) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.S2.b$g.class);
                    if (o0 == null) { block = 16; continue; }
                case 3:
                    i1 = ((api.S2.b$j) self).i;
                    i2 = ((api.S2.b$j) self).j;
                    o3 = ((api.S2.b$g) o0).a();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.S2.b$d.class);
                    i6 = ((api.S2.b$d) o6).e();
                    if (i6 != i1) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o4 = o5;
                case 8:
                    o4 = bridge.Runtime.cast(o4, api.S2.b$d.class);
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    ((api.S2.b$d) o4).f(i2);
                    block = 16; continue;
                case 10:
                    o0 = ((api.S2.b$g) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.S2.b$e.class);
                    o4 = ((api.S2.b$e) o4).a();
                    i4 = ((api.h.d$d) o4).c();
                    if (i4 != i1) { block = 11; continue; }
                case 13:
                    o5 = o3;
                case 14:
                    o5 = bridge.Runtime.cast(o5, api.S2.b$e.class);
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    ((api.S2.b$e) o5).e(i2);
                case 16:
                    return;
            }
        }
    }
}
