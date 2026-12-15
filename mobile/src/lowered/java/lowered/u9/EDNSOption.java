package lowered.u9;

/** EDNSOption.java (u9.w) */
public abstract class EDNSOption {
    public int a;

    /** c(Lu9/s;)V */
    public abstract void c(Object arg1);

    /** d()Ljava/lang/String; */
    public abstract String d();

    /** e(Lu9/u;)V */
    public abstract void e(Object arg1);

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "code";
        arg1 = api.u9.Record.e(o0, arg1);
        ((api.u9.EDNSOption) self).a = arg1;
        return;
    }

    /** a(Lu9/s;)Lu9/w; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.DNSInput) arg1).h();
                    i1 = ((api.u9.DNSInput) arg1).h();
                    i2 = ((api.u9.DNSInput) arg1).k();
                    if (i2 < i1) { block = 7; continue; }
                case 1:
                    i2 = ((api.u9.DNSInput) arg1).p();
                    ((api.u9.DNSInput) arg1).q(i1);
                    i1 = 3;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 8;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o1 = api.u9.GenericEDNSOption.$allocate();
                    ((api.u9.GenericEDNSOption) o1).$init(i0);
                    block = 6; continue;
                case 4:
                    o1 = api.u9.ClientSubnetOption.$allocate();
                    ((api.u9.ClientSubnetOption) o1).$init();
                    block = 6; continue;
                case 5:
                    o1 = api.u9.NSIDOption.$allocate();
                    ((api.u9.NSIDOption) o1).$init();
                case 6:
                    ((api.u9.EDNSOption) o1).c(arg1);
                    ((api.u9.DNSInput) arg1).n(i2);
                    return o1;
                case 7:
                    arg1 = api.u9.WireParseException.$allocate();
                    o0 = "truncated option";
                    ((api.u9.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()[B */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u9.DNSOutput.$allocate();
        ((api.u9.DNSOutput) o0).$init();
        ((api.u9.EDNSOption) self).e(o0);
        o0 = ((api.u9.DNSOutput) o0).e();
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
                    i1 = (arg1 instanceof api.u9.EDNSOption ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.u9.EDNSOption.class);
                    i1 = ((api.u9.EDNSOption) self).a;
                    i2 = ((api.u9.EDNSOption) arg1).a;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    o0 = ((api.u9.EDNSOption) self).b();
                    arg1 = ((api.u9.EDNSOption) arg1).b();
                    iA1 = api.java.util.Arrays.$equals$4(o0, arg1);
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** f(Lu9/u;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.u9.EDNSOption) self).a;
        ((api.u9.DNSOutput) arg1).i(i0);
        i0 = ((api.u9.DNSOutput) arg1).b();
        i1 = 0;
        o1 = null;
        ((api.u9.DNSOutput) arg1).i(i1);
        ((api.u9.EDNSOption) self).e(arg1);
        i1 = ((api.u9.DNSOutput) arg1).b();
        i1 = i1 - i0;
        i1 = i1 + -2;
        ((api.u9.DNSOutput) arg1).j(i1, i0);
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
                    o0 = ((api.u9.EDNSOption) self).b();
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
        i1 = ((api.u9.EDNSOption) self).a;
        o1 = api.u9.EDNSOption$a.a(i1);
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = ((api.u9.EDNSOption) self).d();
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = "}";
        ((api.java.lang.StringBuffer) o0).append(o1);
        o0 = ((api.java.lang.StringBuffer) o0).$toString();
        return o0;
    }
}
