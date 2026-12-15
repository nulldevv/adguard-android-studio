package lowered.u9;

/** RRset.java (u9.s0) */
public final class RRset {
    /** Ljava/util/List; */
    public Object e;
    public short i;
    public short j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 1;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.u9.RRset) self).e = o0;
        i0 = 0;
        o0 = null;
        ((api.u9.RRset) self).i = i0;
        ((api.u9.RRset) self).j = i0;
        return;
    }

    /** <init>(Lu9/s0;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        o0 = ((api.u9.RRset) arg1).e;
                        o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                        o0 = ((api.java.util.ArrayList) o0).$clone();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        ((api.u9.RRset) self).e = o0;
                        i0 = ((api.u9.RRset) arg1).i;
                        ((api.u9.RRset) self).i = i0;
                        i0 = ((api.u9.RRset) arg1).j;
                        ((api.u9.RRset) self).j = i0;
                        bridge.Runtime.unlock(arg1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o0;
            }
        }
    }

    /** <init>(Lu9/v0;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.u9.RRset) self).$init();
        ((api.u9.RRset) self).k(arg1);
        return;
    }

    /** c(Lu9/v0;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u9.RRset) self).e;
                        i0 = ((api.java.util.List) o0).size();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.u9.RRset) self).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 16; continue;
                case 5:
                    try {
                        o0 = ((api.u9.RRset) self).d();
                        i1 = ((api.u9.Record) arg1).B(o0);
                        if (i1 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        l1 = ((api.u9.Record) arg1).q();
                        l3 = ((api.u9.Record) o0).q();
                        i1 = Long.compare(l1, l3);
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        l1 = ((api.u9.Record) arg1).q();
                        l3 = ((api.u9.Record) o0).q();
                        i1 = Long.compare(l1, l3);
                        if (i1 <= 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.u9.Record) arg1).i();
                        l0 = ((api.u9.Record) o0).q();
                        ((api.u9.Record) arg1).C(l0);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.u9.RRset) self).e;
                        i1 = ((api.java.util.List) o1).size();
                        if (i0 >= i1) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.u9.RRset) self).e;
                        o1 = ((api.java.util.List) o1).get(i0);
                        o1 = bridge.Runtime.cast(o1, api.u9.Record.class);
                        o1 = ((api.u9.Record) o1).i();
                        l2 = ((api.u9.Record) arg1).q();
                        ((api.u9.Record) o1).C(l2);
                        o2 = ((api.u9.RRset) self).e;
                        ((api.java.util.List) o2).set(i0, o1);
                        i0 = i0 + 1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.u9.RRset) self).e;
                        i0 = ((api.java.util.List) o0).contains(arg1);
                        if (i0 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        ((api.u9.RRset) self).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(self);
                    return;
                case 15:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "record does not match rrset";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d()Lu9/v0; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u9.RRset) self).e;
                        i0 = ((api.java.util.List) o0).size();
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.u9.RRset) self).e;
                        i1 = 0;
                        o1 = null;
                        o0 = ((api.java.util.List) o0).get(i1);
                        o0 = bridge.Runtime.cast(o0, api.u9.Record.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o0 = api.java.lang.IllegalStateException.$allocate();
                        o1 = "rrset is empty";
                        ((api.java.lang.IllegalStateException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.u9.RRset) self).d();
        i0 = ((api.u9.Record) o0).l();
        return i0;
    }

    /** f()Lu9/j0; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u9.RRset) self).d();
        o0 = ((api.u9.Record) o0).n();
        return o0;
    }

    /** g()J */
    public static long g(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u9.RRset) self).d();
                        l0 = ((api.u9.Record) o0).q();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return l0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getType()I */
    public static int getType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.u9.RRset) self).d();
        i0 = ((api.u9.Record) o0).p();
        return i0;
    }

    /** h(ZZ)Ljava/util/Iterator; */
    public static Object h(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.u9.RRset) self).e;
                        i0 = ((api.java.util.List) o0).size();
                        if (arg1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.u9.RRset) self).i;
                        i1 = i0 - i1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = ((api.u9.RRset) self).i;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (i1 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        oA1 = api.java.util.Collections.EMPTY_LIST;
                        oA1 = ((api.java.util.List) oA1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return oA1;
                case 8:
                    i2 = 0;
                    o2 = null;
                    if (arg1 == 0) { block = 14; continue; }
                case 9:
                    if (arg2 != 0) { block = 11; continue; }
                case 10:
                    arg2 = i2;
                    block = 15; continue;
                case 11:
                    try {
                        arg2 = ((api.u9.RRset) self).j;
                        if (arg2 < i1) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        ((api.u9.RRset) self).j = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        arg2 = ((api.u9.RRset) self).j;
                        i3 = arg2 + 1;
                        i3 = (short) i3;
                        ((api.u9.RRset) self).j = i3;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        arg2 = ((api.u9.RRset) self).i;
                        arg2 = i0 - arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o3 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o3).$init(i1);
                        if (arg1 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        oA1 = ((api.u9.RRset) self).e;
                        oA1 = ((api.java.util.List) oA1).subList(arg2, i1);
                        ((api.java.util.List) o3).addAll(oA1);
                        if (arg2 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        oA1 = ((api.u9.RRset) self).e;
                        oA1 = ((api.java.util.List) oA1).subList(i2, arg2);
                        ((api.java.util.List) o3).addAll(oA1);
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        oA1 = ((api.u9.RRset) self).e;
                        oA1 = ((api.java.util.List) oA1).subList(arg2, i0);
                        ((api.java.util.List) o3).addAll(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        oA1 = ((api.java.util.List) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    bridge.Runtime.unlock(self);
                    return oA1;
                case 21:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** i(Ljava/util/Iterator;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.u9.Record.class);
                    o2 = "[";
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    o1 = ((api.u9.Record) o1).w();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    o1 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 1; continue;
                case 4:
                    arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                    return arg1;
            }
        }
    }

    /** j()Ljava/util/Iterator; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 1;
                case 1:
                    try {
                        o0 = ((api.u9.RRset) self).h(i0, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Lu9/v0;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u9.RRSIGRecord ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.u9.RRset) self).i;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.u9.RRset) self).e;
                    ((api.java.util.List) o0).add(arg1);
                    block = 5; continue;
                case 3:
                    o0 = ((api.u9.RRset) self).e;
                    i1 = ((api.java.util.List) o0).size();
                    i2 = ((api.u9.RRset) self).i;
                    i1 = i1 - i2;
                    ((api.java.util.List) o0).add(i1, arg1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.u9.RRset) self).e;
                    ((api.java.util.List) o0).add(arg1);
                    iA1 = ((api.u9.RRset) self).i;
                    iA1 = iA1 + 1;
                    iA1 = (short) iA1;
                    ((api.u9.RRset) self).i = iA1;
                case 5:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u9.RRset) self).e;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "{empty}";
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = "{ ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = ((api.u9.RRset) self).f();
                    ((api.java.lang.StringBuffer) o1).append$2(o2);
                    o2 = " ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    l3 = ((api.u9.RRset) self).g();
                    ((api.java.lang.StringBuffer) o1).append(l3);
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    i3 = ((api.u9.RRset) self).e();
                    o3 = api.u9.DClass.b(i3);
                    ((api.java.lang.StringBuffer) o1).append(o3);
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    i3 = ((api.u9.RRset) self).getType();
                    o3 = api.u9.Type.d(i3);
                    ((api.java.lang.StringBuffer) o1).append(o3);
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.u9.RRset) self).h(i1, i2);
                    o1 = ((api.u9.RRset) self).i(o1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.u9.RRset) self).i;
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    o1 = " sigs: ";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = ((api.u9.RRset) self).h(i2, i2);
                    o1 = ((api.u9.RRset) self).i(o1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 4:
                    o1 = " }";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
