package lowered.Z2;

/** Z2.a */
public final class a {
    /** LZ2/a; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;
    /** Ljava/util/Set; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = api.Z2.a.$allocate();
        ((api.Z2.a) o0).$init();
        api.Z2.a.a = o0;
        o6 = "zh";
        o7 = "ja";
        o1 = "ko-KO";
        o2 = "ko";
        o3 = "zh-rCN";
        o4 = "zh-rTW";
        o5 = "zh-rHK";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o0 = api.f7.V.i(o0);
        api.Z2.a.b = o0;
        o0 = "hi";
        o0 = api.f7.V.c(o0);
        api.Z2.a.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(LZ2/a;LF5/f;LZ2/a$a;ILjava/lang/Object;)Ly5/b; */
    public static Object b(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.Z2.a$a.SinceZeroOrLess;
                case 2:
                    arg1 = ((api.Z2.a) arg1).a(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(LF5/f;LZ2/a$a;)Ly5/b; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 0;
                    o1 = null;
                    i2 = 3;
                    i3 = 1;
                    i4 = 2;
                    o5 = "localization";
                    api.kotlin.jvm.internal.p.g(arg1, o5);
                    o5 = "strategy";
                    api.kotlin.jvm.internal.p.g(arg2, o5);
                    o5 = ((api.F5.f) arg1).a();
                    o5 = ((api.F5.e) o5).a();
                    arg1 = ((api.F5.f) arg1).a();
                    arg1 = ((api.F5.e) arg1).c();
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) arg1};
                    arg1 = api.f7.V.i(arg1);
                    o5 = api.Z2.a.b;
                    o5 = api.f7.q.d1(o5);
                    o6 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 4; continue; }
                case 2:
                    o7 = ((api.java.util.Iterator) o6).next();
                    i7 = ((api.java.util.Set) o5).contains(o7);
                    if (i7 == 0) { block = 1; continue; }
                case 3:
                    arg1 = api.Z2.a$b.Asian;
                    block = 9; continue;
                case 4:
                    o5 = api.Z2.a.c;
                    o5 = api.f7.q.d1(o5);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) arg1).next();
                    i6 = ((api.java.util.Set) o5).contains(o6);
                    if (i6 == 0) { block = 5; continue; }
                case 7:
                    arg1 = api.Z2.a$b.Hindi;
                    block = 9; continue;
                case 8:
                    arg1 = api.Z2.a$b.General;
                case 9:
                    o5 = api.Z2.a$c.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o5)[iA1];
                    if (iA1 == i3) { block = 23; continue; }
                case 10:
                    if (iA1 == i4) { block = 18; continue; }
                case 11:
                    if (iA1 != i2) { block = 17; continue; }
                case 12:
                    arg1 = api.Z2.a$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) arg1)[iA2];
                    if (iA1 == i3) { block = 16; continue; }
                case 13:
                    if (iA1 != i4) { block = 15; continue; }
                case 14:
                    arg1 = api.A5.c.$allocate();
                    arg2 = new api.A5.d[i2];
                    o0 = api.A5.d$l.b;
                    ((Object[]) arg2)[i1] = o0;
                    o0 = api.A5.d$g.b;
                    ((Object[]) arg2)[i3] = o0;
                    o0 = api.A5.d$c.b;
                    ((Object[]) arg2)[i4] = o0;
                    arg2 = api.f7.q.p(arg2);
                    o0 = api.A5.e.Units;
                    ((api.A5.c) arg1).$init(arg2, o0);
                    block = 28; continue;
                case 15:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.A5.c.$allocate();
                    ((api.A5.c) arg1).$init();
                    block = 28; continue;
                case 17:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.Z2.a$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) arg1)[iA2];
                    if (iA1 == i3) { block = 22; continue; }
                case 19:
                    if (iA1 != i4) { block = 21; continue; }
                case 20:
                    arg1 = api.A5.b.$allocate();
                    arg2 = new api.A5.d[i0];
                    o0 = api.A5.d$l.b;
                    ((Object[]) arg2)[i1] = o0;
                    o0 = api.A5.d$g.b;
                    ((Object[]) arg2)[i3] = o0;
                    o0 = api.A5.d$i.b;
                    ((Object[]) arg2)[i4] = o0;
                    o0 = api.A5.d$h.b;
                    ((Object[]) arg2)[i2] = o0;
                    arg2 = api.f7.q.p(arg2);
                    o0 = api.A5.e.Units;
                    ((api.A5.b) arg1).$init(arg2, o0);
                    block = 28; continue;
                case 21:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 22:
                    arg1 = api.A5.b.$allocate();
                    ((api.A5.b) arg1).$init();
                    block = 28; continue;
                case 23:
                    arg1 = api.Z2.a$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) arg1)[iA2];
                    if (iA1 == i3) { block = 27; continue; }
                case 24:
                    if (iA1 != i4) { block = 26; continue; }
                case 25:
                    arg1 = api.A5.a.$allocate();
                    arg2 = new api.A5.d[i0];
                    o0 = api.A5.d$l.b;
                    ((Object[]) arg2)[i1] = o0;
                    o0 = api.A5.d$g.b;
                    ((Object[]) arg2)[i3] = o0;
                    o0 = api.A5.d$d.b;
                    ((Object[]) arg2)[i4] = o0;
                    o0 = api.A5.d$b.b;
                    ((Object[]) arg2)[i2] = o0;
                    arg2 = api.f7.q.p(arg2);
                    o0 = api.A5.e.Units;
                    ((api.A5.a) arg1).$init(arg2, o0);
                    block = 28; continue;
                case 26:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 27:
                    arg1 = api.A5.a.$allocate();
                    ((api.A5.a) arg1).$init();
                case 28:
                    return arg1;
            }
        }
    }
}
