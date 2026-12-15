package lowered.x8;

/** EDNSOption.java (x8.w) */
public abstract class EDNSOption {
    public int a;

    /** c(Lx8/s;)V */
    public abstract void c(Object arg1);

    /** d()Ljava/lang/String; */
    public abstract String d();

    /** e(Lx8/u;)V */
    public abstract void e(Object arg1);

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "code";
        arg1 = api.x8.Record.f(o0, arg1);
        ((api.x8.EDNSOption) self).a = arg1;
        return;
    }

    /** a(Lx8/s;)Lx8/w; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.DNSInput) arg1).h();
                    i1 = ((api.x8.DNSInput) arg1).h();
                    i2 = ((api.x8.DNSInput) arg1).k();
                    if (i2 < i1) { block = 7; continue; }
                case 1:
                    i2 = ((api.x8.DNSInput) arg1).p();
                    ((api.x8.DNSInput) arg1).q(i1);
                    i1 = 3;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 8;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o1 = api.x8.GenericEDNSOption.$allocate();
                    ((api.x8.GenericEDNSOption) o1).$init(i0);
                    block = 6; continue;
                case 4:
                    o1 = api.x8.ClientSubnetOption.$allocate();
                    ((api.x8.ClientSubnetOption) o1).$init();
                    block = 6; continue;
                case 5:
                    o1 = api.x8.NSIDOption.$allocate();
                    ((api.x8.NSIDOption) o1).$init();
                case 6:
                    ((api.x8.EDNSOption) o1).c(arg1);
                    ((api.x8.DNSInput) arg1).n(i2);
                    return o1;
                case 7:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "truncated option";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()[B */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.x8.DNSOutput.$allocate();
        ((api.x8.DNSOutput) o0).$init();
        ((api.x8.EDNSOption) self).e(o0);
        o0 = ((api.x8.DNSOutput) o0).e();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = (arg1 instanceof api.x8.EDNSOption ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.x8.EDNSOption.class);
                    i1 = ((api.x8.EDNSOption) self).a;
                    i2 = ((api.x8.EDNSOption) arg1).a;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    o0 = ((api.x8.EDNSOption) self).b();
                    arg1 = ((api.x8.EDNSOption) arg1).b();
                    iA1 = api.java.util.Arrays.$equals(o0, arg1);
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** f(Lx8/u;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.x8.EDNSOption) self).a;
        ((api.x8.DNSOutput) arg1).i(i0);
        i0 = ((api.x8.DNSOutput) arg1).b();
        i1 = 0;
        o1 = null;
        ((api.x8.DNSOutput) arg1).i(i1);
        ((api.x8.EDNSOption) self).e(arg1);
        i1 = ((api.x8.DNSOutput) arg1).b();
        i1 = i1 - i0;
        i1 = i1 + -2;
        ((api.x8.DNSOutput) arg1).j(i1, i0);
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.EDNSOption) self).b();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i3) { block = 3; continue; }
                case 2:
                    i3 = i2 << 3;
                    i4 = ((byte[]) o0)[i1];
                    i4 = i4 & 255;
                    i3 = i3 + i4;
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return i2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        o1 = "{";
        ((api.java.lang.StringBuffer) o0).append(o1);
        i1 = ((api.x8.EDNSOption) self).a;
        o1 = api.x8.EDNSOption$a.a(i1);
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = ((api.x8.EDNSOption) self).d();
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = "}";
        ((api.java.lang.StringBuffer) o0).append(o1);
        o0 = ((api.java.lang.StringBuffer) o0).$toString();
        return o0;
    }
}
