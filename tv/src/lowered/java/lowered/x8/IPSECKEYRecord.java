package lowered.x8;

/** IPSECKEYRecord.java (x8.F) */
public final class IPSECKEYRecord {
    public int m;
    public int n;
    public int o;
    /** Ljava/lang/Object; */
    public Object p;
    /** [B */
    public byte[] q;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.x8.Record) self).$init();
        return;
    }

    /** A(Lx8/u;Lx8/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.x8.IPSECKEYRecord) self).m;
                    ((api.x8.DNSOutput) arg1).l(iA2);
                    iA2 = ((api.x8.IPSECKEYRecord) self).n;
                    ((api.x8.DNSOutput) arg1).l(iA2);
                    iA2 = ((api.x8.IPSECKEYRecord) self).o;
                    ((api.x8.DNSOutput) arg1).l(iA2);
                    iA2 = ((api.x8.IPSECKEYRecord) self).n;
                    i0 = 1;
                    if (iA2 == i0) { block = 5; continue; }
                case 1:
                    i0 = 2;
                    if (iA2 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA2 == i0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg2 = ((api.x8.IPSECKEYRecord) self).p;
                    arg2 = bridge.Runtime.cast(arg2, api.x8.Name.class);
                    i0 = 0;
                    o0 = null;
                    ((api.x8.Name) arg2).A(arg1, o0, arg3);
                    block = 6; continue;
                case 5:
                    arg2 = ((api.x8.IPSECKEYRecord) self).p;
                    arg2 = bridge.Runtime.cast(arg2, api.java.net.InetAddress.class);
                    arg2 = ((api.java.net.InetAddress) arg2).getAddress();
                    ((api.x8.DNSOutput) arg1).f(arg2);
                case 6:
                    arg2 = ((api.x8.IPSECKEYRecord) self).q;
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    ((api.x8.DNSOutput) arg1).f(arg2);
                case 8:
                    return;
            }
        }
    }

    /** p()Lx8/v0; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.x8.IPSECKEYRecord.$allocate();
        ((api.x8.IPSECKEYRecord) o0).$init();
        return o0;
    }

    /** y(Lx8/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.DNSInput) arg1).j();
                    ((api.x8.IPSECKEYRecord) self).m = i0;
                    i0 = ((api.x8.DNSInput) arg1).j();
                    ((api.x8.IPSECKEYRecord) self).n = i0;
                    i0 = ((api.x8.DNSInput) arg1).j();
                    ((api.x8.IPSECKEYRecord) self).o = i0;
                    i0 = ((api.x8.IPSECKEYRecord) self).n;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 3;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = api.x8.Name.$allocate();
                    ((api.x8.Name) o0).$init$2(arg1);
                    ((api.x8.IPSECKEYRecord) self).p = o0;
                    block = 9; continue;
                case 5:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "invalid gateway type";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    i0 = 16;
                    o0 = ((api.x8.DNSInput) arg1).f(i0);
                    o0 = api.java.net.InetAddress.getByAddress(o0);
                    ((api.x8.IPSECKEYRecord) self).p = o0;
                    block = 9; continue;
                case 7:
                    i0 = 4;
                    o0 = ((api.x8.DNSInput) arg1).f(i0);
                    o0 = api.java.net.InetAddress.getByAddress(o0);
                    ((api.x8.IPSECKEYRecord) self).p = o0;
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                    ((api.x8.IPSECKEYRecord) self).p = o0;
                case 9:
                    i0 = ((api.x8.DNSInput) arg1).k();
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.x8.DNSInput) arg1).e();
                    ((api.x8.IPSECKEYRecord) self).q = arg1;
                case 11:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = ((api.x8.IPSECKEYRecord) self).m;
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o1 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i2 = ((api.x8.IPSECKEYRecord) self).n;
                    ((api.java.lang.StringBuffer) o0).append$2(i2);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i2 = ((api.x8.IPSECKEYRecord) self).o;
                    ((api.java.lang.StringBuffer) o0).append$2(i2);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i2 = ((api.x8.IPSECKEYRecord) self).n;
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    i3 = 1;
                    if (i2 == i3) { block = 6; continue; }
                case 2:
                    i3 = 2;
                    if (i2 == i3) { block = 6; continue; }
                case 3:
                    i3 = 3;
                    if (i2 == i3) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o2 = ((api.x8.IPSECKEYRecord) self).p;
                    ((api.java.lang.StringBuffer) o0).append$2(o2);
                    block = 8; continue;
                case 6:
                    o2 = ((api.x8.IPSECKEYRecord) self).p;
                    o2 = bridge.Runtime.cast(o2, api.java.net.InetAddress.class);
                    o2 = ((api.java.net.InetAddress) o2).getHostAddress();
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    block = 8; continue;
                case 7:
                    o2 = ".";
                    ((api.java.lang.StringBuffer) o0).append(o2);
                case 8:
                    o2 = ((api.x8.IPSECKEYRecord) self).q;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = ((api.x8.IPSECKEYRecord) self).q;
                    o1 = api.z8.c.b(o1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 10:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
