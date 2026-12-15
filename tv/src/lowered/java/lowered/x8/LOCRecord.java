package lowered.x8;

/** LOCRecord.java (x8.N) */
public final class LOCRecord {
    /** Ljava/text/NumberFormat; */
    public static Object s;
    /** Ljava/text/NumberFormat; */
    public static Object t;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.text.DecimalFormat.$allocate();
        ((api.java.text.DecimalFormat) o0).$init();
        api.x8.LOCRecord.s = o0;
        i1 = 2;
        ((api.java.text.NumberFormat) o0).setMinimumIntegerDigits(i1);
        o0 = api.java.text.DecimalFormat.$allocate();
        ((api.java.text.DecimalFormat) o0).$init();
        api.x8.LOCRecord.t = o0;
        i1 = 3;
        ((api.java.text.NumberFormat) o0).setMinimumIntegerDigits(i1);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.x8.Record) self).$init();
        return;
    }

    /** I(I)J */
    public static long I(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 >> 4;
                    l0 = (long) i0;
                    arg1 = arg1 & 15;
                    l2 = 9L;
                    i2 = Long.compare(l0, l2);
                    if (i2 > 0) { block = 5; continue; }
                case 1:
                    i2 = 9;
                    if (arg1 > i2) { block = 5; continue; }
                case 2:
                    i2 = arg1 + -1;
                    if (arg1 <= 0) { block = 4; continue; }
                case 3:
                    l3 = 10L;
                    l0 = l0 * l3;
                    arg1 = i2;
                    block = 2; continue;
                case 4:
                    return l0;
                case 5:
                    oA0 = api.x8.WireParseException.$allocate();
                    o0 = "Invalid LOC Encoding";
                    ((api.x8.WireParseException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** A(Lx8/u;Lx8/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA2 = 0;
        long lA2 = 0L;
        iA2 = 0;
        arg2 = null;
        ((api.x8.DNSOutput) arg1).l(iA2);
        lA2 = ((api.x8.LOCRecord) self).m;
        iA2 = ((api.x8.LOCRecord) self).L(lA2);
        ((api.x8.DNSOutput) arg1).l(iA2);
        lA2 = ((api.x8.LOCRecord) self).n;
        iA2 = ((api.x8.LOCRecord) self).L(lA2);
        ((api.x8.DNSOutput) arg1).l(iA2);
        lA2 = ((api.x8.LOCRecord) self).o;
        iA2 = ((api.x8.LOCRecord) self).L(lA2);
        ((api.x8.DNSOutput) arg1).l(iA2);
        lA2 = ((api.x8.LOCRecord) self).p;
        ((api.x8.DNSOutput) arg1).k(lA2);
        lA2 = ((api.x8.LOCRecord) self).q;
        ((api.x8.DNSOutput) arg1).k(lA2);
        lA2 = ((api.x8.LOCRecord) self).r;
        ((api.x8.DNSOutput) arg1).k(lA2);
        return;
    }

    /** J(JCC)Ljava/lang/String; */
    public static Object J(Object self, long arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, oA1 = null, oA4 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o7).$init();
                    l0 = 2147483648L;
                    arg1 = arg1 - l0;
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = -arg1;
                    arg2 = arg3;
                case 2:
                    l0 = 3600000L;
                    l2 = arg1 / l0;
                    ((api.java.lang.StringBuffer) o7).append(l2);
                    arg1 = arg1 % l0;
                    oA4 = " ";
                    ((api.java.lang.StringBuffer) o7).append(oA4);
                    l0 = 60000L;
                    l2 = arg1 / l0;
                    ((api.java.lang.StringBuffer) o7).append(l2);
                    l3 = arg1 % l0;
                    ((api.java.lang.StringBuffer) o7).append(oA4);
                    o2 = api.x8.LOCRecord.t;
                    l5 = 1000L;
                    o0 = self;
                    o1 = o7;
                    ((api.x8.LOCRecord) o0).K(o1, o2, l3, l5);
                    ((api.java.lang.StringBuffer) o7).append(oA4);
                    ((api.java.lang.StringBuffer) o7).append(arg2);
                    oA1 = ((api.java.lang.StringBuffer) o7).$toString();
                    return oA1;
            }
        }
    }

    /** K(Ljava/lang/StringBuffer;Ljava/text/NumberFormat;JJ)V */
    public static void K(Object self, Object arg1, Object arg2, long arg3, long arg4) throws Throwable {
        Object oA5 = null;
        int iA5 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg3 / arg4;
                    ((api.java.lang.StringBuffer) arg1).append(l0);
                    arg3 = arg3 % arg4;
                    arg4 = 0L;
                    iA5 = Long.compare(arg3, arg4);
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    oA5 = ".";
                    ((api.java.lang.StringBuffer) arg1).append(oA5);
                    arg2 = ((api.java.text.NumberFormat) arg2).format(arg3);
                    ((api.java.lang.StringBuffer) arg1).append(arg2);
                case 2:
                    return;
            }
        }
    }

    /** L(J)I */
    public static int L(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    l1 = 9L;
                    i1 = Long.compare(arg1, l1);
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    i0 = i0 + 1;
                    i0 = (byte) i0;
                    l1 = 10L;
                    arg1 = arg1 / l1;
                    block = 1; continue;
                case 3:
                    i1 = 4;
                    arg1 = arg1 << i1;
                    l0 = (long) i0;
                    arg1 = arg1 + l0;
                    iA1 = (int) arg1;
                    return iA1;
            }
        }
    }

    /** p()Lx8/v0; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.x8.LOCRecord.$allocate();
        ((api.x8.LOCRecord) o0).$init();
        return o0;
    }

    /** y(Lx8/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.DNSInput) arg1).j();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.x8.DNSInput) arg1).j();
                    l0 = api.x8.LOCRecord.I(i0);
                    ((api.x8.LOCRecord) self).m = l0;
                    i0 = ((api.x8.DNSInput) arg1).j();
                    l0 = api.x8.LOCRecord.I(i0);
                    ((api.x8.LOCRecord) self).n = l0;
                    i0 = ((api.x8.DNSInput) arg1).j();
                    l0 = api.x8.LOCRecord.I(i0);
                    ((api.x8.LOCRecord) self).o = l0;
                    l0 = ((api.x8.DNSInput) arg1).i();
                    ((api.x8.LOCRecord) self).p = l0;
                    l0 = ((api.x8.DNSInput) arg1).i();
                    ((api.x8.LOCRecord) self).q = l0;
                    l0 = ((api.x8.DNSInput) arg1).i();
                    ((api.x8.LOCRecord) self).r = l0;
                    return;
                case 2:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "Invalid LOC version";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L;
        o7 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o7).$init();
        l0 = ((api.x8.LOCRecord) self).p;
        i2 = 78;
        i3 = 83;
        o0 = ((api.x8.LOCRecord) self).J(l0, i2, i3);
        ((api.java.lang.StringBuffer) o7).append(o0);
        o0 = " ";
        ((api.java.lang.StringBuffer) o7).append(o0);
        l1 = ((api.x8.LOCRecord) self).q;
        i3 = 69;
        i4 = 87;
        o1 = ((api.x8.LOCRecord) self).J(l1, i3, i4);
        ((api.java.lang.StringBuffer) o7).append(o1);
        ((api.java.lang.StringBuffer) o7).append(o0);
        o2 = api.x8.LOCRecord.s;
        l0 = ((api.x8.LOCRecord) self).r;
        l3 = 10000000L;
        l3 = l0 - l3;
        l5 = 100L;
        o0 = self;
        o1 = o7;
        ((api.x8.LOCRecord) o0).K(o1, o2, l3, l5);
        o8 = "m ";
        ((api.java.lang.StringBuffer) o7).append(o8);
        o2 = api.x8.LOCRecord.s;
        l3 = ((api.x8.LOCRecord) self).m;
        ((api.x8.LOCRecord) o0).K(o1, o2, l3, l5);
        ((api.java.lang.StringBuffer) o7).append(o8);
        o2 = api.x8.LOCRecord.s;
        l3 = ((api.x8.LOCRecord) self).n;
        ((api.x8.LOCRecord) o0).K(o1, o2, l3, l5);
        ((api.java.lang.StringBuffer) o7).append(o8);
        o2 = api.x8.LOCRecord.s;
        l3 = ((api.x8.LOCRecord) self).o;
        ((api.x8.LOCRecord) o0).K(o1, o2, l3, l5);
        o0 = "m";
        ((api.java.lang.StringBuffer) o7).append(o0);
        o0 = ((api.java.lang.StringBuffer) o7).$toString();
        return o0;
    }
}
