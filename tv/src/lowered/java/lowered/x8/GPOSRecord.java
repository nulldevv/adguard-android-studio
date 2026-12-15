package lowered.x8;

/** GPOSRecord.java (x8.B) */
public final class GPOSRecord {
    /** [B */
    public byte[] m;
    /** [B */
    public byte[] n;
    /** [B */
    public byte[] o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.x8.Record) self).$init();
        return;
    }

    /** A(Lx8/u;Lx8/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg2 = ((api.x8.GPOSRecord) self).n;
        ((api.x8.DNSOutput) arg1).h(arg2);
        arg2 = ((api.x8.GPOSRecord) self).m;
        ((api.x8.DNSOutput) arg1).h(arg2);
        arg2 = ((api.x8.GPOSRecord) self).o;
        ((api.x8.DNSOutput) arg1).h(arg2);
        return;
    }

    /** I()D */
    public static double I(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.x8.GPOSRecord) self).J();
        l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
        return Double.longBitsToDouble(l0);
    }

    /** J()Ljava/lang/String; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.x8.GPOSRecord) self).m;
        i1 = 0;
        o1 = null;
        o0 = api.x8.Record.d(o0, i1);
        return o0;
    }

    /** K()D */
    public static double K(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.x8.GPOSRecord) self).L();
        l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
        return Double.longBitsToDouble(l0);
    }

    /** L()Ljava/lang/String; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.x8.GPOSRecord) self).n;
        i1 = 0;
        o1 = null;
        o0 = api.x8.Record.d(o0, i1);
        return o0;
    }

    /** M(DD)V */
    public static void M(Object self, double arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -4587338432941916160L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    l0 = 4636033603912859648L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i0 > 0) { block = 6; continue; }
                case 2:
                    bits1 = -4582834833314545664L;
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits2), Double.longBitsToDouble(bits1));
                    if (iA1 < 0) { block = 5; continue; }
                case 3:
                    bits1 = 4640537203540230144L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits2), Double.longBitsToDouble(bits1));
                    if (iA1 > 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) oA2).$init();
                    o0 = "illegal latitude ";
                    ((api.java.lang.StringBuffer) oA2).append(o0);
                    ((api.java.lang.StringBuffer) oA2).append(Double.longBitsToDouble(bits2));
                    oA2 = ((api.java.lang.StringBuffer) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 6:
                    oA3 = api.java.lang.IllegalArgumentException.$allocate();
                    oA4 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) oA4).$init();
                    o0 = "illegal longitude ";
                    ((api.java.lang.StringBuffer) oA4).append(o0);
                    ((api.java.lang.StringBuffer) oA4).append(Double.longBitsToDouble(bits1));
                    oA1 = ((api.java.lang.StringBuffer) oA4).$toString();
                    ((api.java.lang.IllegalArgumentException) oA3).$init(oA1);
                    throw (Throwable) oA3;
            }
        }
    }

    /** p()Lx8/v0; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.x8.GPOSRecord.$allocate();
        ((api.x8.GPOSRecord) o0).$init();
        return o0;
    }

    /** y(Lx8/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.DNSInput) arg1).g();
                    ((api.x8.GPOSRecord) self).n = o0;
                    o0 = ((api.x8.DNSInput) arg1).g();
                    ((api.x8.GPOSRecord) self).m = o0;
                    arg1 = ((api.x8.DNSInput) arg1).g();
                    ((api.x8.GPOSRecord) self).o = arg1;
                case 1:
                    try {
                        l0 = Double.doubleToRawLongBits(((api.x8.GPOSRecord) self).K());
                        l2 = Double.doubleToRawLongBits(((api.x8.GPOSRecord) self).I());
                        ((api.x8.GPOSRecord) self).M(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    arg1 = caughtError;
                    o0 = api.x8.WireParseException.$allocate();
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.x8.WireParseException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        o1 = ((api.x8.GPOSRecord) self).n;
        i2 = 1;
        o1 = api.x8.Record.d(o1, i2);
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = " ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        o3 = ((api.x8.GPOSRecord) self).m;
        o3 = api.x8.Record.d(o3, i2);
        ((api.java.lang.StringBuffer) o0).append(o3);
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = ((api.x8.GPOSRecord) self).o;
        o1 = api.x8.Record.d(o1, i2);
        ((api.java.lang.StringBuffer) o0).append(o1);
        o0 = ((api.java.lang.StringBuffer) o0).$toString();
        return o0;
    }
}
