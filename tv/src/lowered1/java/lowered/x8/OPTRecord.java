package lowered.x8;

/** OPTRecord.java (x8.l0) */
public final class OPTRecord {
    /** Ljava/util/List; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.x8.Record) self).$init();
        return;
    }

    /** A(Lx8/u;Lx8/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.x8.OPTRecord) self).m;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 3:
                    arg3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    oA3 = ((api.java.util.Iterator) arg2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.x8.EDNSOption.class);
                    ((api.x8.EDNSOption) oA3).f(arg1);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** I()I */
    public static int I(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L;
        l0 = ((api.x8.Record) self).k;
        i2 = 24;
        l0 = l0 >>> i2;
        i0 = (int) l0;
        return i0;
    }

    /** J()I */
    public static int J(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.x8.Record) self).k;
        l2 = 65535L;
        l0 = l0 & l2;
        i0 = (int) l0;
        return i0;
    }

    /** K()I */
    public static int K(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.x8.Record) self).j;
        return i0;
    }

    /** L()I */
    public static int L(Object self) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.x8.Record) self).k;
        i2 = 16;
        l0 = l0 >>> i2;
        l2 = 255L;
        l0 = l0 & l2;
        i0 = (int) l0;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Record) self).$parent$$equals(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    l0 = ((api.x8.Record) self).k;
                    arg1 = bridge.Runtime.cast(arg1, api.x8.OPTRecord.class);
                    l2 = ((api.x8.Record) arg1).k;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** p()Lx8/v0; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.x8.OPTRecord.$allocate();
        ((api.x8.OPTRecord) o0).$init();
        return o0;
    }

    /** y(Lx8/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.DNSInput) arg1).k();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.x8.OPTRecord) self).m = o0;
                case 2:
                    i0 = ((api.x8.DNSInput) arg1).k();
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = api.x8.EDNSOption.a(arg1);
                    o1 = ((api.x8.OPTRecord) self).m;
                    ((api.java.util.List) o1).add(o0);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.x8.OPTRecord) self).m;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) o0).append$2(o1);
                    o1 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 2:
                    o1 = " ; payload ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.OPTRecord) self).K();
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o1 = ", xrcode ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.OPTRecord) self).I();
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o1 = ", version ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.OPTRecord) self).L();
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o1 = ", flags ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.OPTRecord) self).J();
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
