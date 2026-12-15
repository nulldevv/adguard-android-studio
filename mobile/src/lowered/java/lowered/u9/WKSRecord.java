package lowered.u9;

/** WKSRecord.java (u9.e1) */
public final class WKSRecord {
    /** [B */
    public byte[] m;
    public int n;
    /** [I */
    public int[] o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u9.Record) self).$init();
        return;
    }

    /** A(Lu9/u;Lu9/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.u9.WKSRecord) self).m;
                    ((api.u9.DNSOutput) arg1).f(arg2);
                    iA2 = ((api.u9.WKSRecord) self).n;
                    ((api.u9.DNSOutput) arg1).l(iA2);
                    arg2 = ((api.u9.WKSRecord) self).o;
                    arg3 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 1;
                    arg3 = arg3 - i0;
                    iA2 = ((int[]) arg2)[arg3];
                    iA2 = iA2 / 8;
                    iA2 = iA2 + i0;
                    arg2 = new byte[iA2];
                    arg3 = 0;
                    oA3 = null;
                case 1:
                    o1 = ((api.u9.WKSRecord) self).o;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (arg3 >= i2) { block = 3; continue; }
                case 2:
                    i1 = ((int[]) o1)[arg3];
                    i2 = i1 / 8;
                    i3 = ((byte[]) arg2)[i2];
                    i1 = i1 % 8;
                    i1 = 7 - i1;
                    i1 = i0 << i1;
                    i1 = i1 | i3;
                    i1 = (byte) i1;
                    ((byte[]) arg2)[i2] = (byte) i1;
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 3:
                    ((api.u9.DNSOutput) arg1).f(arg2);
                    return;
            }
        }
    }

    /** o()Lu9/v0; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u9.WKSRecord.$allocate();
        ((api.u9.WKSRecord) o0).$init();
        return o0;
    }

    /** y(Lu9/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    o0 = ((api.u9.DNSInput) arg1).f(i0);
                    ((api.u9.WKSRecord) self).m = o0;
                    i0 = ((api.u9.DNSInput) arg1).j();
                    ((api.u9.WKSRecord) self).n = i0;
                    arg1 = ((api.u9.DNSInput) arg1).e();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 8; continue; }
                case 2:
                    i3 = i1;
                case 3:
                    i4 = 8;
                    if (i3 >= i4) { block = 7; continue; }
                case 4:
                    i4 = ((byte[]) arg1)[i2];
                    i4 = i4 & 255;
                    i5 = 7 - i3;
                    i6 = 1;
                    i5 = i6 << i5;
                    i4 = i4 & i5;
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = api.java.lang.Integer.$allocate();
                    i5 = i2 * 8;
                    i5 = i5 + i3;
                    ((api.java.lang.Integer) o4).$init(i5);
                    ((api.java.util.List) o0).add(o4);
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    iA1 = ((api.java.util.List) o0).size();
                    arg1 = new int[iA1];
                    ((api.u9.WKSRecord) self).o = arg1;
                case 9:
                    iA1 = ((api.java.util.List) o0).size();
                    if (i1 >= iA1) { block = 11; continue; }
                case 10:
                    arg1 = ((api.u9.WKSRecord) self).o;
                    o2 = ((api.java.util.List) o0).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((int[]) arg1)[i1] = i2;
                    i1 = i1 + 1;
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.u9.WKSRecord) self).m;
                    o1 = api.u9.Address.c(o1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i2 = ((api.u9.WKSRecord) self).n;
                    ((api.java.lang.StringBuffer) o0).append$2(i2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.u9.WKSRecord) self).o;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o3).$init();
                    ((api.java.lang.StringBuffer) o3).append(o1);
                    o4 = ((api.u9.WKSRecord) self).o;
                    i4 = ((int[]) o4)[i2];
                    ((api.java.lang.StringBuffer) o3).append$2(i4);
                    o3 = ((api.java.lang.StringBuffer) o3).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
