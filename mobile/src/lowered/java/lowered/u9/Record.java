package lowered.u9;

/** Record.java (u9.v0) */
public abstract class Record {
    /** Ljava/text/DecimalFormat; */
    public static Object l;
    /** Lu9/j0; */
    public Object e;
    public int i;
    public int j;
    public long k;

    /** A(Lu9/u;Lu9/n;Z)V */
    public abstract void A(Object arg1, Object arg2, boolean arg3);

    /** o()Lu9/v0; */
    public abstract Object o();

    /** y(Lu9/s;)V */
    public abstract void y(Object arg1);

    /** z()Ljava/lang/String; */
    public abstract String z();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.text.DecimalFormat.$allocate();
        ((api.java.text.DecimalFormat) o0).$init();
        api.u9.Record.l = o0;
        i1 = 3;
        ((api.java.text.DecimalFormat) o0).setMinimumIntegerDigits(i1);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lu9/j0;IIJ)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, long arg4) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.u9.Name) arg1).p();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.u9.Type.a(arg2);
                    api.u9.DClass.a(arg3);
                    api.u9.TTL.a(arg4);
                    ((api.u9.Record) self).e = arg1;
                    ((api.u9.Record) self).i = arg2;
                    ((api.u9.Record) self).j = arg3;
                    ((api.u9.Record) self).k = arg4;
                    return;
                case 2:
                    oA2 = api.u9.RelativeNameException.$allocate();
                    ((api.u9.RelativeNameException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** H([B)Ljava/lang/String; */
    public static Object H(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        o1 = "\\# ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        i1 = java.lang.reflect.Array.getLength(arg1);
        ((api.java.lang.StringBuffer) o0).append$2(i1);
        o1 = " ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        arg1 = api.w9.a.a(arg1);
        ((api.java.lang.StringBuffer) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuffer) o0).$toString();
        return arg1;
    }

    /** c([BZ)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = 34;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) o0).append(i1);
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 14; continue; }
                case 4:
                    i3 = ((byte[]) arg1)[i2];
                    i3 = i3 & 255;
                    i4 = 32;
                    i5 = 92;
                    if (i3 < i4) { block = 12; continue; }
                case 5:
                    i4 = 127;
                    if (i3 < i4) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    if (i3 == i1) { block = 11; continue; }
                case 8:
                    if (i3 != i5) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i3 = (char) i3;
                    ((api.java.lang.StringBuffer) o0).append(i3);
                    block = 13; continue;
                case 11:
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    i3 = (char) i3;
                    ((api.java.lang.StringBuffer) o0).append(i3);
                    block = 13; continue;
                case 12:
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    o4 = api.u9.Record.l;
                    l5 = (long) i3;
                    o3 = ((api.java.text.NumberFormat) o4).format(l5);
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 13:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 14:
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    ((api.java.lang.StringBuffer) o0).append(i1);
                case 16:
                    arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;Lu9/j0;)Lu9/j0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.u9.Name) arg2).p();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = api.u9.RelativeNameException.$allocate();
                    ((api.u9.RelativeNameException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Ljava/lang/String;I)I */
    public static int e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = 65535;
                    if (arg2 > i0) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "\"";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = "\" ";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    ((api.java.lang.StringBuffer) o1).append$2(arg2);
                    arg1 = " must be an unsigned 16 ";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = "bit value";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Ljava/lang/String;J)J */
    public static long f(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    l0 = 4294967295L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "\"";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = "\" ";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    ((api.java.lang.StringBuffer) o1).append(arg2);
                    arg1 = " must be an unsigned 32 ";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = "bit value";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Lu9/s;IZ)Lu9/v0; */
    public static Object j(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u9.Name.$allocate();
                    ((api.u9.Name) o0).$init$2(arg1);
                    i1 = ((api.u9.DNSInput) arg1).h();
                    i2 = ((api.u9.DNSInput) arg1).h();
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.u9.Record.t(o0, i1, i2);
                    return arg1;
                case 2:
                    l3 = ((api.u9.DNSInput) arg1).i();
                    i5 = ((api.u9.DNSInput) arg1).h();
                    if (i5 != 0) { block = 7; continue; }
                case 3:
                    if (arg3 == 0) { block = 7; continue; }
                case 4:
                    arg3 = 1;
                    if (arg2 == arg3) { block = 6; continue; }
                case 5:
                    arg3 = 2;
                    if (arg2 != arg3) { block = 7; continue; }
                case 6:
                    arg1 = api.u9.Record.u(o0, i1, i2, l3);
                    return arg1;
                case 7:
                    o6 = arg1;
                    arg1 = api.u9.Record.v(o0, i1, i2, l3, i5, o6);
                    return arg1;
            }
        }
    }

    /** m(Lu9/j0;IIJZ)Lu9/v0; */
    public static Object m(Object arg1, int arg2, int arg3, long arg4, int arg5) throws Throwable {
        Object oA5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == 0) { block = 4; continue; }
                case 1:
                    oA5 = api.u9.Type.b(arg2);
                    if (oA5 == null) { block = 3; continue; }
                case 2:
                    oA5 = ((api.u9.Record) oA5).o();
                    block = 5; continue;
                case 3:
                    oA5 = api.u9.UNKRecord.$allocate();
                    ((api.u9.UNKRecord) oA5).$init();
                    block = 5; continue;
                case 4:
                    oA5 = api.u9.EmptyRecord.$allocate();
                    ((api.u9.EmptyRecord) oA5).$init();
                case 5:
                    ((api.u9.Record) oA5).e = arg1;
                    ((api.u9.Record) oA5).i = arg2;
                    ((api.u9.Record) oA5).j = arg3;
                    ((api.u9.Record) oA5).k = arg4;
                    return oA5;
            }
        }
    }

    /** t(Lu9/j0;II)Lu9/v0; */
    public static Object t(Object arg1, int arg2, int arg3) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        arg1 = api.u9.Record.u(arg1, arg2, arg3, l0);
        return arg1;
    }

    /** u(Lu9/j0;IIJ)Lu9/v0; */
    public static Object u(Object arg1, int arg2, int arg3, long arg4) throws Throwable {
        Object o1 = null, o6 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.Name) arg1).p();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.u9.Type.a(arg2);
                    api.u9.DClass.a(arg3);
                    api.u9.TTL.a(arg4);
                    i6 = 0;
                    o6 = null;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    l4 = arg4;
                    arg1 = api.u9.Record.m(o1, i2, i3, l4, i6);
                    return arg1;
                case 2:
                    oA1 = api.u9.RelativeNameException.$allocate();
                    ((api.u9.RelativeNameException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** v(Lu9/j0;IIJILu9/s;)Lu9/v0; */
    public static Object v(Object arg1, int arg2, int arg3, long arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 == null) { block = 3; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    i6 = i0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    l4 = arg4;
                    arg1 = api.u9.Record.m(o1, i2, i3, l4, i6);
                    if (arg6 == null) { block = 10; continue; }
                case 5:
                    arg2 = ((api.u9.DNSInput) arg6).k();
                    if (arg2 < arg5) { block = 9; continue; }
                case 6:
                    ((api.u9.DNSInput) arg6).q(arg5);
                    ((api.u9.Record) arg1).y(arg6);
                    arg2 = ((api.u9.DNSInput) arg6).k();
                    if (arg2 > 0) { block = 8; continue; }
                case 7:
                    ((api.u9.DNSInput) arg6).a();
                    block = 10; continue;
                case 8:
                    arg1 = api.u9.WireParseException.$allocate();
                    oA1 = "invalid record length";
                    ((api.u9.WireParseException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.u9.WireParseException.$allocate();
                    oA1 = "truncated record";
                    ((api.u9.WireParseException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 10:
                    return arg1;
            }
        }
    }

    /** B(Lu9/v0;)Z */
    public static int B(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.Record) self).p();
                    i1 = ((api.u9.Record) arg1).p();
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.u9.Record) self).j;
                    i1 = ((api.u9.Record) arg1).j;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.u9.Record) self).e;
                    arg1 = ((api.u9.Record) arg1).e;
                    iA1 = ((api.u9.Name) o0).$equals(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** C(J)V */
    public static void C(Object self, long arg1) throws Throwable {
        ((api.u9.Record) self).k = arg1;
        return;
    }

    /** D(Lu9/u;ILu9/n;)V */
    public static void D(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.Record) self).e;
                    ((api.u9.Name) o0).z(arg1, arg3);
                    i0 = ((api.u9.Record) self).i;
                    ((api.u9.DNSOutput) arg1).i(i0);
                    i0 = ((api.u9.Record) self).j;
                    ((api.u9.DNSOutput) arg1).i(i0);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = ((api.u9.Record) self).k;
                    ((api.u9.DNSOutput) arg1).k(l0);
                    arg2 = ((api.u9.DNSOutput) arg1).b();
                    i0 = 0;
                    o0 = null;
                    ((api.u9.DNSOutput) arg1).i(i0);
                    ((api.u9.Record) self).A(arg1, arg3, i0);
                    iA3 = ((api.u9.DNSOutput) arg1).b();
                    iA3 = iA3 - arg2;
                    iA3 = iA3 + -2;
                    ((api.u9.DNSOutput) arg1).j(iA3, arg2);
                    return;
            }
        }
    }

    /** E(I)[B */
    public static Object E(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        o0 = api.u9.DNSOutput.$allocate();
        ((api.u9.DNSOutput) o0).$init();
        i1 = 0;
        o1 = null;
        ((api.u9.Record) self).D(o0, arg1, o1);
        oA1 = ((api.u9.DNSOutput) o0).e();
        return oA1;
    }

    /** F(Lu9/u;Z)V */
    public static void F(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.Record) self).e;
                    ((api.u9.Name) o0).B(arg1);
                    i0 = ((api.u9.Record) self).i;
                    ((api.u9.DNSOutput) arg1).i(i0);
                    i0 = ((api.u9.Record) self).j;
                    ((api.u9.DNSOutput) arg1).i(i0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    ((api.u9.DNSOutput) arg1).k(l0);
                    block = 3; continue;
                case 2:
                    l0 = ((api.u9.Record) self).k;
                    ((api.u9.DNSOutput) arg1).k(l0);
                case 3:
                    arg2 = ((api.u9.DNSOutput) arg1).b();
                    i0 = 0;
                    o0 = null;
                    ((api.u9.DNSOutput) arg1).i(i0);
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    ((api.u9.Record) self).A(arg1, o0, i1);
                    i0 = ((api.u9.DNSOutput) arg1).b();
                    i0 = i0 - arg2;
                    i0 = i0 + -2;
                    ((api.u9.DNSOutput) arg1).j(i0, arg2);
                    return;
            }
        }
    }

    /** G(Z)[B */
    public static Object G(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.u9.DNSOutput.$allocate();
        ((api.u9.DNSOutput) o0).$init();
        ((api.u9.Record) self).F(o0, arg1);
        oA1 = ((api.u9.DNSOutput) o0).e();
        return oA1;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.u9.Record.class);
                    i0 = 0;
                    o0 = null;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.u9.Record) self).e;
                    o2 = ((api.u9.Record) arg1).e;
                    i1 = ((api.u9.Name) o1).compareTo(o2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = ((api.u9.Record) self).j;
                    i2 = ((api.u9.Record) arg1).j;
                    i1 = i1 - i2;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i1 = ((api.u9.Record) self).i;
                    i2 = ((api.u9.Record) arg1).i;
                    i1 = i1 - i2;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o1 = ((api.u9.Record) self).x();
                    arg1 = ((api.u9.Record) arg1).x();
                case 9:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 14; continue; }
                case 10:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i2) { block = 14; continue; }
                case 11:
                    i2 = ((byte[]) o1)[i0];
                    i2 = i2 & 255;
                    i3 = ((byte[]) arg1)[i0];
                    i3 = i3 & 255;
                    i2 = i2 - i3;
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    i0 = i0 + 1;
                    block = 9; continue;
                case 14:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - iA1;
                    return i0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i1 = (arg1 instanceof api.u9.Record ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.u9.Record.class);
                    i1 = ((api.u9.Record) self).i;
                    i2 = ((api.u9.Record) arg1).i;
                    if (i1 != i2) { block = 8; continue; }
                case 4:
                    i1 = ((api.u9.Record) self).j;
                    i2 = ((api.u9.Record) arg1).j;
                    if (i1 != i2) { block = 8; continue; }
                case 5:
                    o1 = ((api.u9.Record) self).e;
                    o2 = ((api.u9.Record) arg1).e;
                    i1 = ((api.u9.Name) o1).$equals(o2);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.u9.Record) self).x();
                    arg1 = ((api.u9.Record) arg1).x();
                    iA1 = api.java.util.Arrays.$equals$4(o0, arg1);
                    return iA1;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o0 = ((api.u9.Record) self).G(i0);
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

    /** i()Lu9/v0; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) self).$clone();
                        o0 = bridge.Runtime.cast(o0, api.u9.Record.class);
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** k()Lu9/j0; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** l()I */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u9.Record) self).j;
        return i0;
    }

    /** n()Lu9/j0; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u9.Record) self).e;
        return o0;
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.Record) self).i;
                    i1 = 46;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.u9.RRSIGRecord.class);
                    i0 = ((api.u9.SIGBase) o0).I();
                case 2:
                    return i0;
            }
        }
    }

    /** q()J */
    public static long q(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.u9.Record) self).k;
        return l0;
    }

    /** r()I */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u9.Record) self).i;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.u9.Record) self).e;
                    ((api.java.lang.StringBuffer) o0).append$2(o1);
                    i1 = ((api.java.lang.StringBuffer) o0).length();
                    i2 = 8;
                    o3 = "\t";
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 2:
                    i1 = ((api.java.lang.StringBuffer) o0).length();
                    i2 = 16;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 4:
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    o1 = "BINDTTL";
                    i1 = api.u9.Options.a(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    l1 = ((api.u9.Record) self).k;
                    o1 = api.u9.TTL.b(l1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 7; continue;
                case 6:
                    l1 = ((api.u9.Record) self).k;
                    ((api.java.lang.StringBuffer) o0).append(l1);
                case 7:
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    i1 = ((api.u9.Record) self).j;
                    i2 = 1;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    o1 = "noPrintIN";
                    i1 = api.u9.Options.a(o1);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.u9.Record) self).j;
                    o1 = api.u9.DClass.b(i1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 10:
                    i1 = ((api.u9.Record) self).i;
                    o1 = api.u9.Type.d(i1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = ((api.u9.Record) self).z();
                    o2 = "";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 12:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }

    /** w()Ljava/lang/String; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u9.Record) self).z();
        return o0;
    }

    /** x()[B */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.u9.DNSOutput.$allocate();
        ((api.u9.DNSOutput) o0).$init();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.u9.Record) self).A(o0, o1, i2);
        o0 = ((api.u9.DNSOutput) o0).e();
        return o0;
    }
}
