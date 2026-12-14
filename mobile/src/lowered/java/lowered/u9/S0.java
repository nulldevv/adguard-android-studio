package lowered.u9;

/** u9.S0 */
public final class S0 {
    /** Lu9/j0; */
    public Object m;
    /** Ljava/util/Date; */
    public Object n;
    public int o;
    /** [B */
    public byte[] p;
    public int q;
    public int r;
    /** [B */
    public byte[] s;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u9.v0) self).$init();
        return;
    }

    /** A(Lu9/u;Lu9/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        long l0 = 0L, l1 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.u9.S0) self).m;
                    i0 = 0;
                    o0 = null;
                    ((api.u9.j0) arg2).A(arg1, o0, arg3);
                    arg2 = ((api.u9.S0) self).n;
                    lA2 = ((api.java.util.Date) arg2).getTime();
                    l0 = 1000L;
                    lA2 = lA2 / l0;
                    i0 = 32;
                    l0 = lA2 >> i0;
                    i0 = (int) l0;
                    l1 = 4294967295L;
                    lA2 = lA2 & l1;
                    ((api.u9.u) arg1).i(i0);
                    ((api.u9.u) arg1).k(lA2);
                    iA2 = ((api.u9.S0) self).o;
                    ((api.u9.u) arg1).i(iA2);
                    arg2 = ((api.u9.S0) self).p;
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    ((api.u9.u) arg1).i(iA2);
                    arg2 = ((api.u9.S0) self).p;
                    ((api.u9.u) arg1).f(arg2);
                    iA2 = ((api.u9.S0) self).q;
                    ((api.u9.u) arg1).i(iA2);
                    iA2 = ((api.u9.S0) self).r;
                    ((api.u9.u) arg1).i(iA2);
                    arg2 = ((api.u9.S0) self).s;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    ((api.u9.u) arg1).i(iA2);
                    arg2 = ((api.u9.S0) self).s;
                    ((api.u9.u) arg1).f(arg2);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                    ((api.u9.u) arg1).i(iA2);
                case 3:
                    return;
            }
        }
    }

    /** o()Lu9/v0; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u9.S0.$allocate();
        ((api.u9.S0) o0).$init();
        return o0;
    }

    /** y(Lu9/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u9.j0.$allocate();
                    ((api.u9.j0) o0).$init$2(arg1);
                    ((api.u9.S0) self).m = o0;
                    i0 = ((api.u9.s) arg1).h();
                    l0 = (long) i0;
                    l2 = ((api.u9.s) arg1).i();
                    i4 = 32;
                    l0 = l0 << i4;
                    l0 = l0 + l2;
                    o2 = api.java.util.Date.$allocate();
                    l3 = 1000L;
                    l0 = l0 * l3;
                    ((api.java.util.Date) o2).$init(l0);
                    ((api.u9.S0) self).n = o2;
                    i0 = ((api.u9.s) arg1).h();
                    ((api.u9.S0) self).o = i0;
                    i0 = ((api.u9.s) arg1).h();
                    o0 = ((api.u9.s) arg1).f(i0);
                    ((api.u9.S0) self).p = o0;
                    i0 = ((api.u9.s) arg1).h();
                    ((api.u9.S0) self).q = i0;
                    i0 = ((api.u9.s) arg1).h();
                    ((api.u9.S0) self).r = i0;
                    i0 = ((api.u9.s) arg1).h();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.u9.s) arg1).f(i0);
                    ((api.u9.S0) self).s = arg1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.u9.S0) self).s = arg1;
                case 3:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i10 = 0;
        long l3 = 0L, l5 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.u9.S0) self).m;
                    ((api.java.lang.StringBuffer) o0).append$2(o1);
                    o1 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o2 = "multiline";
                    i3 = api.u9.n0.a(o2);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o3 = "(\n\t";
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 2:
                    o3 = ((api.u9.S0) self).n;
                    l3 = ((api.java.util.Date) o3).getTime();
                    l5 = 1000L;
                    l3 = l3 / l5;
                    ((api.java.lang.StringBuffer) o0).append(l3);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i3 = ((api.u9.S0) self).o;
                    ((api.java.lang.StringBuffer) o0).append$2(i3);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o3 = ((api.u9.S0) self).p;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    ((api.java.lang.StringBuffer) o0).append$2(i3);
                    i3 = api.u9.n0.a(o2);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = "\n";
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    o3 = ((api.u9.S0) self).p;
                    i7 = 64;
                    o8 = "\t";
                    o3 = api.w9.c.a(o3, i7, o8, i4);
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    block = 5; continue;
                case 4:
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o3 = ((api.u9.S0) self).p;
                    o3 = api.w9.c.b(o3);
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 5:
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i3 = ((api.u9.S0) self).r;
                    o3 = api.u9.u0.a(i3);
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o3 = ((api.u9.S0) self).s;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    ((api.java.lang.StringBuffer) o0).append$2(i4);
                    block = 15; continue;
                case 7:
                    i3 = java.lang.reflect.Array.getLength(o3);
                    ((api.java.lang.StringBuffer) o0).append$2(i3);
                    i3 = api.u9.n0.a(o2);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o1 = "\n\n\n\t";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 10; continue;
                case 9:
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 10:
                    i1 = ((api.u9.S0) self).r;
                    i3 = 18;
                    o7 = ">";
                    if (i1 != i3) { block = 14; continue; }
                case 11:
                    o1 = ((api.u9.S0) self).s;
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i8 = 6;
                    if (i3 == i8) { block = 13; continue; }
                case 12:
                    o1 = "<invalid BADTIME other data>";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 15; continue;
                case 13:
                    i3 = ((byte[]) o1)[i4];
                    i3 = i3 & 255;
                    l3 = (long) i3;
                    i8 = 40;
                    l3 = l3 << i8;
                    i8 = 1;
                    i8 = ((byte[]) o1)[i8];
                    i8 = i8 & 255;
                    l8 = (long) i8;
                    i10 = 32;
                    l8 = l8 << i10;
                    l3 = l3 + l8;
                    i8 = 2;
                    i8 = ((byte[]) o1)[i8];
                    i8 = i8 & 255;
                    i8 = i8 << 24;
                    l8 = (long) i8;
                    l3 = l3 + l8;
                    i8 = 3;
                    i8 = ((byte[]) o1)[i8];
                    i8 = i8 & 255;
                    i8 = i8 << 16;
                    l8 = (long) i8;
                    l3 = l3 + l8;
                    i8 = 4;
                    i8 = ((byte[]) o1)[i8];
                    i8 = i8 & 255;
                    i8 = i8 << 8;
                    l8 = (long) i8;
                    l3 = l3 + l8;
                    i8 = 5;
                    i1 = ((byte[]) o1)[i8];
                    i1 = i1 & 255;
                    l8 = (long) i1;
                    l3 = l3 + l8;
                    o1 = "<server time: ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = api.java.util.Date.$allocate();
                    l3 = l3 * l5;
                    ((api.java.util.Date) o1).$init(l3);
                    ((api.java.lang.StringBuffer) o0).append$2(o1);
                    ((api.java.lang.StringBuffer) o0).append(o7);
                    block = 15; continue;
                case 14:
                    o1 = "<";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = ((api.u9.S0) self).s;
                    o1 = api.w9.c.b(o1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    ((api.java.lang.StringBuffer) o0).append(o7);
                case 15:
                    i1 = api.u9.n0.a(o2);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o1 = " )";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 17:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
