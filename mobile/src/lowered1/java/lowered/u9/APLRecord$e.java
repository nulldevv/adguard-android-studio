package lowered.u9;

/** APLRecord.java (u9.e) */
public final class APLRecord$e {
    /** Ljava/util/List; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u9.Record) self).$init();
        return;
    }

    /** I(II)Z */
    public static int I(int arg1, int arg2) throws Throwable {
        arg1 = api.u9.APLRecord$e.L(arg1, arg2);
        return arg1;
    }

    /** J([B)I */
    public static int J(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    i1 = ((byte[]) arg1)[i0];
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                    return i0;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** K([BI)[B */
    public static Object K(Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 > arg2) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != arg2) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    oA1 = new byte[arg2];
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    api.java.lang.System.arraycopy(arg1, i1, oA1, i1, i0);
                    return oA1;
                case 4:
                    arg1 = api.u9.WireParseException.$allocate();
                    oA1 = "invalid address length";
                    ((api.u9.WireParseException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** L(II)Z */
    public static int L(int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 < 0) { block = 9; continue; }
                case 1:
                    i1 = 256;
                    if (arg2 < i1) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i1 = 1;
                    if (arg1 != i1) { block = 5; continue; }
                case 4:
                    i2 = 32;
                    if (arg2 > i2) { block = 7; continue; }
                case 5:
                    i2 = 2;
                    if (arg1 != i2) { block = 8; continue; }
                case 6:
                    arg1 = 128;
                    if (arg2 <= arg1) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    return i1;
                case 9:
                    return i0;
            }
        }
    }

    /** A(Lu9/u;Lu9/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.u9.APLRecord$e) self).m;
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    arg3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg3 == 0) { block = 11; continue; }
                case 2:
                    oA3 = ((api.java.util.Iterator) arg2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.u9.APLRecord$a.class);
                    i0 = ((api.u9.APLRecord$a) oA3).a;
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 2;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.u9.APLRecord$a) oA3).d;
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    block = 7; continue;
                case 6:
                    o0 = ((api.u9.APLRecord$a) oA3).d;
                    o0 = bridge.Runtime.cast(o0, api.java.net.InetAddress.class);
                    o0 = ((api.java.net.InetAddress) o0).getAddress();
                    i1 = api.u9.APLRecord$e.J(o0);
                case 7:
                    i2 = ((api.u9.APLRecord$a) oA3).b;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i2 = i1 | 128;
                    block = 10; continue;
                case 9:
                    i2 = i1;
                case 10:
                    i3 = ((api.u9.APLRecord$a) oA3).a;
                    ((api.u9.DNSOutput) arg1).i(i3);
                    arg3 = ((api.u9.APLRecord$a) oA3).c;
                    ((api.u9.DNSOutput) arg1).l(arg3);
                    ((api.u9.DNSOutput) arg1).l(i2);
                    arg3 = 0;
                    oA3 = null;
                    ((api.u9.DNSOutput) arg1).g(o0, arg3, i1);
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** o()Lu9/v0; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u9.APLRecord$e.$allocate();
        ((api.u9.APLRecord$e) o0).$init();
        return o0;
    }

    /** y(Lu9/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 1;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.u9.APLRecord$e) self).m = o0;
                case 1:
                    i0 = ((api.u9.DNSInput) arg1).k();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    i3 = ((api.u9.DNSInput) arg1).h();
                    i6 = ((api.u9.DNSInput) arg1).j();
                    i0 = ((api.u9.DNSInput) arg1).j();
                    i2 = i0 & 128;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i4 = i1;
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                    i4 = i2;
                case 5:
                    i0 = i0 & -129;
                    o5 = ((api.u9.DNSInput) arg1).f(i0);
                    i0 = api.u9.APLRecord$e.L(i3, i6);
                    if (i0 == 0) { block = 12; continue; }
                case 6:
                    if (i3 == i1) { block = 10; continue; }
                case 7:
                    i0 = 2;
                    if (i3 != i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.u9.APLRecord$a.$allocate();
                    i7 = 0;
                    o7 = null;
                    o2 = o0;
                    ((api.u9.APLRecord$a) o2).$init(i3, i4, o5, i6, o7);
                    block = 11; continue;
                case 10:
                    i0 = api.u9.Address.a(i3);
                    o0 = api.u9.APLRecord$e.K(o5, i0);
                    o0 = api.java.net.InetAddress.getByAddress(o0);
                    o2 = api.u9.APLRecord$a.$allocate();
                    ((api.u9.APLRecord$a) o2).$init(i4, o0, i6);
                    o0 = o2;
                case 11:
                    o2 = ((api.u9.APLRecord$e) self).m;
                    ((api.java.util.List) o2).add(o0);
                    block = 1; continue;
                case 12:
                    arg1 = api.u9.WireParseException.$allocate();
                    o0 = "invalid prefix length";
                    ((api.u9.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 13:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.u9.APLRecord$e) self).m;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.u9.APLRecord$a.class);
                    ((api.java.lang.StringBuffer) o0).append$2(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
