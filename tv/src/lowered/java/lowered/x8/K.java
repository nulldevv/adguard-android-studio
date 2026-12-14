package lowered.x8;

/** x8.K */
public final class K {
    public int m;
    public int n;
    public int o;
    /** [B */
    public byte[] p;
    public int q;
    /** Ljava/security/PublicKey; */
    public Object r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.x8.v0) self).$init();
        i0 = -1;
        ((api.x8.K) self).q = i0;
        i0 = 0;
        o0 = null;
        ((api.x8.K) self).r = o0;
        return;
    }

    /** A(Lx8/u;Lx8/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.x8.K) self).m;
                    ((api.x8.u) arg1).i(iA2);
                    iA2 = ((api.x8.K) self).n;
                    ((api.x8.u) arg1).l(iA2);
                    iA2 = ((api.x8.K) self).o;
                    ((api.x8.u) arg1).l(iA2);
                    arg2 = ((api.x8.K) self).p;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.x8.u) arg1).f(arg2);
                case 2:
                    return;
            }
        }
    }

    /** I()I */
    public static int I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.K) self).q;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = api.x8.u.$allocate();
                    ((api.x8.u) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    ((api.x8.K) self).A(o0, o1, i2);
                    o0 = ((api.x8.u) o0).e();
                    i1 = ((api.x8.K) self).o;
                    i3 = 65535;
                    i4 = 1;
                    if (i1 != i4) { block = 5; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + -3;
                    i1 = ((byte[]) o0)[i1];
                    i1 = i1 & 255;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 + -2;
                    i0 = ((byte[]) o0)[i2];
                    i0 = i0 & 255;
                    i1 = i1 << 8;
                case 4:
                    i1 = i1 + i0;
                    block = 11; continue;
                case 5:
                    i1 = i2;
                case 6:
                    i5 = java.lang.reflect.Array.getLength(o0);
                    i5 = i5 - i4;
                    if (i2 >= i5) { block = 8; continue; }
                case 7:
                    i5 = ((byte[]) o0)[i2];
                    i5 = i5 & 255;
                    i6 = i2 + 1;
                    i6 = ((byte[]) o0)[i6];
                    i6 = i6 & 255;
                    i5 = i5 << 8;
                    i5 = i5 + i6;
                    i1 = i1 + i5;
                    i2 = i2 + 2;
                    block = 6; continue;
                case 8:
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i4) { block = 10; continue; }
                case 9:
                    i0 = ((byte[]) o0)[i2];
                    i0 = i0 & 255;
                    i0 = i0 << 8;
                    i1 = i1 + i0;
                case 10:
                    i0 = i1 >> 16;
                    i0 = i0 & i3;
                    block = 4; continue;
                case 11:
                    i0 = i1 & i3;
                    ((api.x8.K) self).q = i0;
                    return i0;
            }
        }
    }

    /** y(Lx8/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.s) arg1).h();
                    ((api.x8.K) self).m = i0;
                    i0 = ((api.x8.s) arg1).j();
                    ((api.x8.K) self).n = i0;
                    i0 = ((api.x8.s) arg1).j();
                    ((api.x8.K) self).o = i0;
                    i0 = ((api.x8.s) arg1).k();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.x8.s) arg1).e();
                    ((api.x8.K) self).p = arg1;
                case 2:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = ((api.x8.K) self).m;
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o1 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i2 = ((api.x8.K) self).n;
                    ((api.java.lang.StringBuffer) o0).append$2(i2);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i2 = ((api.x8.K) self).o;
                    ((api.java.lang.StringBuffer) o0).append$2(i2);
                    o2 = ((api.x8.K) self).p;
                    if (o2 == null) { block = 4; continue; }
                case 1:
                    o2 = "multiline";
                    i2 = api.x8.n0.a(o2);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = " (\n";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = ((api.x8.K) self).p;
                    o2 = "\t";
                    i3 = 1;
                    i4 = 64;
                    o1 = api.z8.c.a(o1, i4, o2, i3);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = " ; key_tag = ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.K) self).I();
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    block = 4; continue;
                case 3:
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = ((api.x8.K) self).p;
                    o1 = api.z8.c.b(o1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 4:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
