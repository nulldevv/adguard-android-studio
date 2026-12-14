package lowered.o2;

/** o2.M */
public final class M {
    public static int a;
    public static int b;
    /** Lo2/F0$a; */
    public static Object c;
    /** Lo2/F0$a; */
    public static Object d;
    /** Lo2/F0$a; */
    public static Object e;
    /** Lo2/F0$a; */
    public static Object f;
    /** LC3/a; */
    public static Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = api.e.b.E;
        api.o2.M.a = i0;
        i1 = api.e.b.C;
        api.o2.M.b = i1;
        o1 = api.o2.F0$a.$allocate();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.Fk;
        i4 = 0;
        o4 = null;
        i5 = 2;
        ((api.o2.F0$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.F0$a) o1).$init(i0, o2);
        api.o2.M.c = o1;
        o1 = api.o2.F0$a.$allocate();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.Bk;
        ((api.o2.F0$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.F0$a) o1).$init(i0, o2);
        api.o2.M.d = o1;
        o1 = api.o2.F0$a.$allocate();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.Gk;
        ((api.o2.F0$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.F0$a) o1).$init(i0, o2);
        api.o2.M.e = o1;
        o1 = api.o2.F0$a.$allocate();
        o2 = api.o2.F0$g.$allocate();
        i3 = api.e.l.Ck;
        ((api.o2.F0$g) o2).$init(i3, o4, i5, o4);
        ((api.o2.F0$a) o1).$init(i0, o2);
        api.o2.M.f = o1;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.o2.L.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.o2.M.g = o0;
        return;
    }

    /** a(LJ/l;LI5/b;I)Lo2/p; */
    public static Object a(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.o2.M.b(arg1, arg2, arg3);
        return arg1;
    }

    /** b(LJ/l;LI5/b;I)Lo2/p; */
    public static Object b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.J.l) arg1).c();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.J.b) arg1).f();
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.J.b) arg1).d();
                    block = 6; continue;
                case 5:
                    o2 = o0;
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.J.b) arg1).g();
                    block = 9; continue;
                case 8:
                    arg1 = o0;
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    i3 = -1;
                    block = 12; continue;
                case 11:
                    o3 = api.o2.M$a.b;
                    i4 = ((api.java.lang.Enum) arg1).ordinal();
                    i3 = ((int[]) o3)[i4];
                case 12:
                    i4 = 2;
                    switch (i3) {
                        case -1: block = 100; continue;
                        case 0: block = 13; continue;
                        case 1: block = 100; continue;
                        case 2: block = 89; continue;
                        case 3: block = 84; continue;
                        case 4: block = 84; continue;
                        case 5: block = 77; continue;
                        case 6: block = 63; continue;
                        case 7: block = 54; continue;
                        case 8: block = 39; continue;
                        case 9: block = 32; continue;
                        case 10: block = 32; continue;
                        case 11: block = 23; continue;
                        case 12: block = 23; continue;
                        case 13: block = 14; continue;
                        case 14: block = 14; continue;
                        case 15: block = 14; continue;
                        case 16: block = 14; continue;
                    }
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 14:
                    arg3 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (arg3 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.o2.M.g(arg1);
                    block = 104; continue;
                case 16:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 22; continue; }
                case 17:
                    if (o1 == null) { block = 21; continue; }
                case 18:
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.e;
                    oA2 = api.o2.M.f;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 21:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 22:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 23:
                    arg3 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (arg3 == 0) { block = 25; continue; }
                case 24:
                    arg1 = api.o2.M.g(arg1);
                    block = 104; continue;
                case 25:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 31; continue; }
                case 26:
                    if (o1 == null) { block = 30; continue; }
                case 27:
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.f(o1);
                    oA2 = api.o2.M.f;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 30:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 31:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 32:
                    arg3 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (arg3 == 0) { block = 34; continue; }
                case 33:
                    arg1 = api.o2.M.g(arg1);
                    block = 104; continue;
                case 34:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 38; continue; }
                case 35:
                    if (o2 != null) { block = 37; continue; }
                case 36:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 37:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.f;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 38:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 39:
                    i0 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    arg1 = api.o2.M.g(arg1);
                    block = 104; continue;
                case 41:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 53; continue; }
                case 42:
                    if (o1 == null) { block = 52; continue; }
                case 43:
                    if (o2 != null) { block = 45; continue; }
                case 44:
                    block = 52; continue;
                case 45:
                    arg1 = api.J.p.Companion;
                    arg2 = bridge.Runtime.cast(arg2, api.I5.b$c.class);
                    arg2 = ((api.I5.b$c) arg2).a();
                    arg1 = ((api.J.p$a) arg1).a(arg2, arg3);
                    arg2 = api.o2.M$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) arg2)[iA0];
                    iA1 = 1;
                    if (iA0 == iA1) { block = 51; continue; }
                case 46:
                    if (iA0 == i4) { block = 50; continue; }
                case 47:
                    iA1 = 3;
                    if (iA0 != iA1) { block = 49; continue; }
                case 48:
                    block = 50; continue;
                case 49:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 50:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.d(o2);
                    oA2 = api.o2.M.e;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 51:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.f(o1);
                    oA2 = api.o2.M.d(o2);
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 52:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 53:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 54:
                    arg3 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (arg3 == 0) { block = 56; continue; }
                case 55:
                    arg1 = api.o2.M.g(arg1);
                    block = 104; continue;
                case 56:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 62; continue; }
                case 57:
                    if (o1 == null) { block = 61; continue; }
                case 58:
                    if (o2 != null) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.f(o1);
                    oA2 = api.o2.M.d(o2);
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 61:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 62:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 63:
                    iA0 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (iA0 == 0) { block = 67; continue; }
                case 64:
                    if (o1 != null) { block = 66; continue; }
                case 65:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    ((api.o2.p) arg1).$init(arg2, o0);
                    block = 104; continue;
                case 66:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.f(o1);
                    ((api.o2.p) arg1).$init(arg2, o0);
                    block = 104; continue;
                case 67:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 76; continue; }
                case 68:
                    if (o1 == null) { block = 75; continue; }
                case 69:
                    if (o2 != null) { block = 71; continue; }
                case 70:
                    block = 75; continue;
                case 71:
                    iA0 = api.o2.M.e(o1);
                    if (iA0 == 0) { block = 73; continue; }
                case 72:
                    arg1 = api.o2.M.e;
                    block = 74; continue;
                case 73:
                    arg1 = api.o2.F0$a.$allocate();
                    iA1 = api.o2.M.a;
                    oA2 = api.o2.F0$g.$allocate();
                    i1 = api.e.l.Dk;
                    ((api.o2.F0$g) oA2).$init(i1, o0, i4, o0);
                    ((api.o2.F0$a) arg1).$init(iA1, oA2);
                case 74:
                    arg2 = api.o2.p.$allocate();
                    oA2 = api.o2.M.d(o2);
                    ((api.o2.p) arg2).$init(oA2, arg1);
                    arg1 = arg2;
                    block = 104; continue;
                case 75:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 76:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 77:
                    arg3 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (arg3 == 0) { block = 79; continue; }
                case 78:
                    arg1 = api.o2.M.g(arg1);
                    block = 104; continue;
                case 79:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 83; continue; }
                case 80:
                    if (o2 != null) { block = 82; continue; }
                case 81:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 82:
                    arg1 = api.o2.p.$allocate();
                    iA1 = api.e.l.Ak;
                    arg3 = api.e.l.Gk;
                    arg2 = api.o2.M.c(iA1, arg3, o2);
                    oA2 = api.o2.M.c;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 83:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 84:
                    arg3 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (arg3 == 0) { block = 86; continue; }
                case 85:
                    arg1 = api.o2.M.g(arg1);
                    block = 104; continue;
                case 86:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 88; continue; }
                case 87:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.e;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 88:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 89:
                    iA0 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (iA0 == 0) { block = 94; continue; }
                case 90:
                    arg1 = api.o2.p.$allocate();
                    if (o1 != null) { block = 92; continue; }
                case 91:
                    arg2 = api.o2.M.c;
                    block = 93; continue;
                case 92:
                    arg2 = api.o2.M.f(o1);
                case 93:
                    ((api.o2.p) arg1).$init(arg2, o0);
                    block = 104; continue;
                case 94:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 99; continue; }
                case 95:
                    arg1 = api.o2.p.$allocate();
                    if (o1 != null) { block = 97; continue; }
                case 96:
                    arg2 = api.o2.M.c;
                    block = 98; continue;
                case 97:
                    arg2 = api.o2.M.f(o1);
                case 98:
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                    block = 104; continue;
                case 99:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 100:
                    iA0 = (arg2 instanceof api.I5.b$a ? 1 : 0);
                    if (iA0 == 0) { block = 102; continue; }
                case 101:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    ((api.o2.p) arg1).$init(arg2, o0);
                    block = 104; continue;
                case 102:
                    iA0 = (arg2 instanceof api.I5.b$c ? 1 : 0);
                    if (iA0 == 0) { block = 105; continue; }
                case 103:
                    arg1 = api.o2.p.$allocate();
                    arg2 = api.o2.M.c;
                    oA2 = api.o2.M.d;
                    ((api.o2.p) arg1).$init(arg2, oA2);
                case 104:
                    return arg1;
                case 105:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(IILjava/util/Date;)Lo2/F0; */
    public static Object c(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.o2.M.e(arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.o2.F0$a.$allocate();
                    iA2 = api.o2.M.a;
                    o0 = api.o2.F0$g.$allocate();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    ((api.o2.F0$g) o0).$init(arg2, o2, i1, o2);
                    ((api.o2.F0$a) oA0).$init(iA2, o0);
                    block = 3; continue;
                case 2:
                    oA1 = api.o2.F0$a.$allocate();
                    i0 = api.o2.M.b;
                    o1 = api.o2.F0$b.$allocate();
                    ((api.o2.F0$b) o1).$init(arg1, arg3);
                    ((api.o2.F0$a) oA1).$init(i0, o1);
                    oA0 = oA1;
                case 3:
                    return oA0;
            }
        }
    }

    /** d(Ljava/util/Date;)Lo2/F0; */
    public static Object d(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.e.l.Ak;
        i1 = api.e.l.Ck;
        arg1 = api.o2.M.c(i0, i1, arg1);
        return arg1;
    }

    /** e(Ljava/util/Date;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o0).$init();
        iA0 = ((api.java.util.Date) arg1).before(o0);
        return iA0;
    }

    /** f(Ljava/util/Date;)Lo2/F0; */
    public static Object f(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.e.l.Ek;
        i1 = api.e.l.Gk;
        arg1 = api.o2.M.c(i0, i1, arg1);
        return arg1;
    }

    /** g(LJ/c;)Lo2/p; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.o2.M.g;
        arg1 = ((api.java.lang.Enum) arg1).name();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Suspicious configuration was received with state =[";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "]";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.a) o0).info(arg1);
        arg1 = api.o2.p.$allocate();
        o0 = api.o2.M.c;
        i1 = 0;
        o1 = null;
        ((api.o2.p) arg1).$init(o0, o1);
        return arg1;
    }
}
