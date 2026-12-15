package lowered.x8;

/** Message.java (x8.X) */
public final class Message {
    /** [Lx8/v0; */
    public static Object[] n;
    /** [Lx8/s0; */
    public static Object[] o;
    /** Lx8/E; */
    public Object e;
    /** [Ljava/util/List; */
    public Object[] i;
    public int j;
    public int k;
    public int l;
    public int m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = new api.x8.Record[i0];
        api.x8.Message.n = o1;
        o0 = new api.x8.RRset[i0];
        api.x8.Message.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.x8.Header.$allocate();
        ((api.x8.Header) o0).$init();
        ((api.x8.Message) self).$init$2(o0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.x8.Header.$allocate();
        ((api.x8.Header) o0).$init(arg1);
        ((api.x8.Message) self).$init$2(o0);
        return;
    }

    /** <init>(Lx8/E;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 4;
        o0 = new api.java.util.List[i0];
        ((api.x8.Message) self).i = o0;
        ((api.x8.Message) self).e = arg1;
        return;
    }

    /** <init>(Lx8/s;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Header.$allocate();
                    ((api.x8.Header) o0).$init(arg1);
                    ((api.x8.Message) self).$init$2(o0);
                    o0 = ((api.x8.Message) self).e;
                    i0 = ((api.x8.Header) o0).f();
                    i1 = 5;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    o1 = ((api.x8.Message) self).e;
                    i3 = 6;
                    i1 = ((api.x8.Header) o1).c(i3);
                    i3 = i2;
                case 4:
                    i4 = 4;
                    if (i3 >= i4) { block = 21; continue; }
                case 5:
                    try {
                        o4 = ((api.x8.Message) self).e;
                        i4 = ((api.x8.Header) o4).b(i3);
                        if (i4 <= 0) { block = 8; continue; }
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.x8.Message) self).i;
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init(i4);
                        ((Object[]) o5)[i3] = o6;
                        block = 8; continue;
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i5 = i2;
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        if (i5 >= i4) { block = 17; continue; }
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i6 = ((api.x8.DNSInput) arg1).b();
                        o7 = api.x8.Record.j(arg1, i3, i0);
                        o8 = ((api.x8.Message) self).i;
                        o8 = ((Object[]) o8)[i3];
                        ((api.java.util.List) o8).add(o7);
                        i8 = 3;
                        if (i3 != i8) { block = 16; continue; }
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        i8 = ((api.x8.Record) o7).s();
                        i9 = 250;
                        if (i8 != i9) { block = 13; continue; }
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        ((api.x8.Message) self).k = i6;
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i8 = ((api.x8.Record) o7).s();
                        i9 = 24;
                        if (i8 != i9) { block = 16; continue; }
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o7 = bridge.Runtime.cast(o7, api.x8.SIGRecord.class);
                        i7 = ((api.x8.SIGBase) o7).I();
                        if (i7 != 0) { block = 16; continue; }
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        ((api.x8.Message) self).m = i6;
                    } catch (caught.x8.WireParseException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    i5 = i5 + 1;
                    block = 9; continue;
                case 17:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 18:
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    throw (Throwable) o0;
                case 21:
                    iA1 = ((api.x8.DNSInput) arg1).b();
                    ((api.x8.Message) self).j = iA1;
                    return;
            }
        }
    }

    /** <init>([B)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.x8.DNSInput.$allocate();
        ((api.x8.DNSInput) o0).$init(arg1);
        ((api.x8.Message) self).$init$3(o0);
        return;
    }

    /** k(Lx8/v0;)Lx8/X; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.x8.Message.$allocate();
        ((api.x8.Message) o0).$init();
        o1 = ((api.x8.Message) o0).e;
        i2 = 0;
        o2 = null;
        ((api.x8.Header) o1).n(i2);
        o1 = ((api.x8.Message) o0).e;
        i3 = 7;
        ((api.x8.Header) o1).l(i3);
        ((api.x8.Message) o0).a(arg1, i2);
        return o0;
    }

    /** m(Lx8/v0;Lx8/v0;)Z */
    public static int m(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Record) arg1).q();
                    i1 = ((api.x8.Record) arg2).q();
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.x8.Record) arg1).l();
                    i1 = ((api.x8.Record) arg2).l();
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    arg1 = ((api.x8.Record) arg1).o();
                    arg2 = ((api.x8.Record) arg2).o();
                    iA0 = ((api.x8.Name) arg1).$equals(arg2);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** a(Lx8/v0;I)V */
    public static void a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Message) self).i;
                    o1 = ((Object[]) o0)[arg2];
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o1).$init();
                    ((Object[]) o0)[arg2] = o1;
                case 2:
                    o0 = ((api.x8.Message) self).e;
                    ((api.x8.Header) o0).h(arg2);
                    o0 = ((api.x8.Message) self).i;
                    oA2 = ((Object[]) o0)[arg2];
                    ((api.java.util.List) oA2).add(arg1);
                    return;
            }
        }
    }

    /** b()Lx8/E; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.x8.Message) self).e;
        return o0;
    }

    /** c()Lx8/l0; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = ((api.x8.Message) self).f(i0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                    i3 = (o2 instanceof api.x8.OPTRecord ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.x8.OPTRecord.class);
                    return o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.Message.$allocate();
                    ((api.x8.Message) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.x8.Message) self).i;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) o2)[i1];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.x8.Message) o0).i;
                    o3 = api.java.util.LinkedList.$allocate();
                    o4 = ((api.x8.Message) self).i;
                    o4 = ((Object[]) o4)[i1];
                    ((api.java.util.LinkedList) o3).$init(o4);
                    ((Object[]) o2)[i1] = o3;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.x8.Message) self).e;
                    o1 = ((api.x8.Header) o1).$clone();
                    o1 = bridge.Runtime.cast(o1, api.x8.Header.class);
                    ((api.x8.Message) o0).e = o1;
                    i1 = ((api.x8.Message) self).j;
                    ((api.x8.Message) o0).j = i1;
                    return o0;
            }
        }
    }

    /** d()Lx8/v0; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Message) self).i;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i2 = ((api.java.util.List) o0).size();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.x8.Record.class);
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Message) self).e;
                    i0 = ((api.x8.Header) o0).g();
                    o1 = ((api.x8.Message) self).c();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.x8.OPTRecord) o1).I();
                    i1 = i1 << 4;
                    i0 = i0 + i1;
                case 2:
                    return i0;
            }
        }
    }

    /** f(I)[Lx8/v0; */
    public static Object f(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Message) self).i;
                    oA1 = ((Object[]) o0)[arg1];
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.x8.Message.n;
                    return oA1;
                case 2:
                    i0 = ((api.java.util.List) oA1).size();
                    o0 = new api.x8.Record[i0];
                    oA1 = ((api.java.util.List) oA1).toArray(o0);
                    oA1 = bridge.Runtime.cast(oA1, api.x8.Record[].class);
                    return oA1;
            }
        }
    }

    /** g(I)[Lx8/s0; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Message) self).i;
                    o0 = ((Object[]) o0)[arg1];
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.x8.Message.o;
                    return oA1;
                case 2:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    oA1 = ((api.x8.Message) self).f(arg1);
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = java.lang.reflect.Array.getLength(oA1);
                    if (i2 >= i3) { block = 14; continue; }
                case 4:
                    o3 = ((Object[]) oA1)[i2];
                    o3 = ((api.x8.Record) o3).o();
                    i4 = ((api.java.util.Set) o1).contains(o3);
                    if (i4 == 0) { block = 12; continue; }
                case 5:
                    i4 = ((api.java.util.List) o0).size();
                    i4 = i4 + -1;
                case 6:
                    if (i4 < 0) { block = 12; continue; }
                case 7:
                    o5 = ((api.java.util.List) o0).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.x8.RRset.class);
                    i6 = ((api.x8.RRset) o5).getType();
                    o7 = ((Object[]) oA1)[i2];
                    i7 = ((api.x8.Record) o7).q();
                    if (i6 != i7) { block = 11; continue; }
                case 8:
                    i6 = ((api.x8.RRset) o5).e();
                    o7 = ((Object[]) oA1)[i2];
                    i7 = ((api.x8.Record) o7).l();
                    if (i6 != i7) { block = 11; continue; }
                case 9:
                    o6 = ((api.x8.RRset) o5).f();
                    i6 = ((api.x8.Name) o6).$equals(o3);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((Object[]) oA1)[i2];
                    ((api.x8.RRset) o5).c(o3);
                    block = 13; continue;
                case 11:
                    i4 = i4 + -1;
                    block = 6; continue;
                case 12:
                    o4 = api.x8.RRset.$allocate();
                    o5 = ((Object[]) oA1)[i2];
                    ((api.x8.RRset) o4).$init(o5);
                    ((api.java.util.List) o0).add(o4);
                    ((api.java.util.Set) o1).add(o3);
                case 13:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 14:
                    arg1 = ((api.java.util.List) o0).size();
                    oA1 = new api.x8.RRset[arg1];
                    oA1 = ((api.java.util.List) o0).toArray(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.x8.RRset[].class);
                    return oA1;
            }
        }
    }

    /** h()Lx8/S0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Message) self).e;
                    i1 = 3;
                    i0 = ((api.x8.Header) o0).b(i1);
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o3 = ((api.x8.Message) self).i;
                    o1 = ((Object[]) o3)[i1];
                    i0 = i0 + -1;
                    o0 = ((api.java.util.List) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.x8.Record.class);
                    i1 = ((api.x8.Record) o0).i;
                    i3 = 250;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.x8.TSIGRecord.class);
                    return o0;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Message) self).l;
                    i1 = 3;
                    i2 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    i1 = 4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    return i2;
            }
        }
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.Message) self).l;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** l()I */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.x8.Message) self).j;
        return i0;
    }

    /** n(I)Ljava/lang/String; */
    public static Object n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.x8.Message) self).f(arg1);
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    if (i2 >= i3) { block = 8; continue; }
                case 4:
                    o3 = ((Object[]) o1)[i2];
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    o4 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o4).$init();
                    o5 = ";;\t";
                    ((api.java.lang.StringBuffer) o4).append(o5);
                    o5 = ((api.x8.Record) o3).e;
                    ((api.java.lang.StringBuffer) o4).append$2(o5);
                    o4 = ((api.java.lang.StringBuffer) o4).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o4);
                    o4 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o4).$init();
                    o5 = ", type = ";
                    ((api.java.lang.StringBuffer) o4).append(o5);
                    i5 = ((api.x8.Record) o3).i;
                    o5 = api.x8.Type.d(i5);
                    ((api.java.lang.StringBuffer) o4).append(o5);
                    o4 = ((api.java.lang.StringBuffer) o4).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o4);
                    o4 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o4).$init();
                    o5 = ", class = ";
                    ((api.java.lang.StringBuffer) o4).append(o5);
                    i3 = ((api.x8.Record) o3).j;
                    o3 = api.x8.DClass.b(i3);
                    ((api.java.lang.StringBuffer) o4).append(o3);
                    o3 = ((api.java.lang.StringBuffer) o4).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    block = 7; continue;
                case 6:
                    ((api.java.lang.StringBuffer) o0).append$2(o3);
                case 7:
                    o3 = "\n";
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 8:
                    oA1 = ((api.java.lang.StringBuffer) o0).$toString();
                    return oA1;
            }
        }
    }

    /** o(Lx8/u;ILx8/n;I)I */
    public static int o(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.Message) self).i;
                    o0 = ((Object[]) o0)[arg2];
                    i0 = ((api.java.util.List) o0).size();
                    i1 = ((api.x8.DNSOutput) arg1).b();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = i2;
                    o5 = o3;
                    i3 = i4;
                case 1:
                    if (i2 >= i0) { block = 12; continue; }
                case 2:
                    o6 = ((api.x8.Message) self).i;
                    o6 = ((Object[]) o6)[arg2];
                    o6 = ((api.java.util.List) o6).get(i2);
                    o6 = bridge.Runtime.cast(o6, api.x8.Record.class);
                    i7 = 3;
                    if (arg2 != i7) { block = 5; continue; }
                case 3:
                    i7 = (o6 instanceof api.x8.OPTRecord ? 1 : 0);
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    i3 = i3 + 1;
                    block = 11; continue;
                case 5:
                    if (o5 == null) { block = 8; continue; }
                case 6:
                    i5 = api.x8.Message.m(o6, o5);
                    if (i5 != 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.x8.DNSOutput) arg1).b();
                    i4 = i2;
                case 8:
                    ((api.x8.Record) o6).D(arg1, arg2, arg3);
                    i5 = ((api.x8.DNSOutput) arg1).b();
                    if (i5 <= arg4) { block = 10; continue; }
                case 9:
                    ((api.x8.DNSOutput) arg1).c(i1);
                    i0 = i0 - i4;
                    i0 = i0 + i3;
                    return i0;
                case 10:
                    o5 = o6;
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    return i3;
            }
        }
    }

    /** p(Lx8/u;I)Z */
    public static int p(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 12;
                    i1 = 0;
                    o1 = null;
                    if (arg2 >= i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.x8.Message) self).c();
                    i2 = 3;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.x8.Record) o0).E(i2);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    arg2 = arg2 - i3;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i3 = ((api.x8.DNSOutput) arg1).b();
                    o4 = ((api.x8.Message) self).e;
                    ((api.x8.Header) o4).p(arg1);
                    o4 = api.x8.Compression$n.$allocate();
                    ((api.x8.Compression$n) o4).$init();
                    o5 = ((api.x8.Message) self).e;
                    i5 = ((api.x8.Header) o5).d();
                    i6 = i1;
                    i7 = i6;
                case 6:
                    i8 = 4;
                    i9 = 1;
                    if (i6 >= i8) { block = 17; continue; }
                case 7:
                    o8 = ((api.x8.Message) self).i;
                    o8 = ((Object[]) o8)[i6];
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    i8 = ((api.x8.Message) self).o(arg1, i6, o4, arg2);
                    if (i8 == 0) { block = 14; continue; }
                case 10:
                    if (i6 == i2) { block = 14; continue; }
                case 11:
                    arg2 = 6;
                    i5 = api.x8.Header.k(i5, arg2, i9);
                    oA2 = ((api.x8.Message) self).e;
                    arg2 = ((api.x8.Header) oA2).b(i6);
                    arg2 = arg2 - i8;
                    i4 = i3 + 4;
                    i8 = i6 * 2;
                    i8 = i8 + i4;
                    ((api.x8.DNSOutput) arg1).j(arg2, i8);
                    i6 = i6 + i9;
                case 12:
                    if (i6 >= i2) { block = 17; continue; }
                case 13:
                    arg2 = i6 * 2;
                    arg2 = arg2 + i4;
                    ((api.x8.DNSOutput) arg1).j(i1, arg2);
                    i6 = i6 + 1;
                    block = 12; continue;
                case 14:
                    if (i6 != i2) { block = 16; continue; }
                case 15:
                    o7 = ((api.x8.Message) self).e;
                    i7 = ((api.x8.Header) o7).b(i6);
                    i7 = i7 - i8;
                case 16:
                    i6 = i6 + 1;
                    block = 6; continue;
                case 17:
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    ((api.x8.DNSOutput) arg1).f(o0);
                    i7 = i7 + 1;
                case 19:
                    oA2 = ((api.x8.Message) self).e;
                    arg2 = ((api.x8.Header) oA2).d();
                    if (i5 == arg2) { block = 21; continue; }
                case 20:
                    arg2 = i3 + 2;
                    ((api.x8.DNSOutput) arg1).j(i5, arg2);
                case 21:
                    oA2 = ((api.x8.Message) self).e;
                    arg2 = ((api.x8.Header) oA2).b(i2);
                    if (i7 == arg2) { block = 23; continue; }
                case 22:
                    i3 = i3 + 10;
                    ((api.x8.DNSOutput) arg1).j(i7, i3);
                case 23:
                    return i9;
            }
        }
    }

    /** q(I)[B */
    public static Object q(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.x8.DNSOutput.$allocate();
        ((api.x8.DNSOutput) o0).$init();
        ((api.x8.Message) self).p(o0, arg1);
        arg1 = ((api.x8.DNSOutput) o0).b();
        ((api.x8.Message) self).j = arg1;
        oA1 = ((api.x8.DNSOutput) o0).e();
        return oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.x8.Message) self).c();
                    o2 = "\n";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o3 = ((api.x8.Message) self).e;
                    i4 = ((api.x8.Message) self).e();
                    o3 = ((api.x8.Header) o3).o(i4);
                    ((api.java.lang.StringBuffer) o1).append(o3);
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o3 = ((api.x8.Message) self).e;
                    ((api.java.lang.StringBuffer) o1).append$2(o3);
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 3:
                    i1 = ((api.x8.Message) self).i();
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    o1 = ";; TSIG ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.Message) self).j();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = "ok";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 7; continue;
                case 6:
                    o1 = "invalid";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 7:
                    i1 = 10;
                    ((api.java.lang.StringBuffer) o0).append(i1);
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    i3 = 4;
                    if (i1 >= i3) { block = 14; continue; }
                case 10:
                    o3 = ((api.x8.Message) self).e;
                    i3 = ((api.x8.Header) o3).f();
                    i4 = 5;
                    o5 = ":\n";
                    o6 = ";; ";
                    if (i3 == i4) { block = 12; continue; }
                case 11:
                    o3 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o3).$init();
                    ((api.java.lang.StringBuffer) o3).append(o6);
                    o4 = api.x8.Section.a(i1);
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    ((api.java.lang.StringBuffer) o3).append(o5);
                    o3 = ((api.java.lang.StringBuffer) o3).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    block = 13; continue;
                case 12:
                    o3 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o3).$init();
                    ((api.java.lang.StringBuffer) o3).append(o6);
                    o4 = api.x8.Section.c(i1);
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    ((api.java.lang.StringBuffer) o3).append(o5);
                    o3 = ((api.java.lang.StringBuffer) o3).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 13:
                    o3 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o3).$init();
                    o4 = ((api.x8.Message) self).n(i1);
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    ((api.java.lang.StringBuffer) o3).append(o2);
                    o3 = ((api.java.lang.StringBuffer) o3).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    i1 = i1 + 1;
                    block = 9; continue;
                case 14:
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = ";; Message size: ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    i2 = ((api.x8.Message) self).l();
                    ((api.java.lang.StringBuffer) o1).append$2(i2);
                    o2 = " bytes";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
