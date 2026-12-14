package lowered.ch.qos.logback.core.helpers;

/** ch.qos.logback.core.helpers.CyclicBuffer */
public final class CyclicBuffer {
    /** [Ljava/lang/Object; */
    public Object[] ea;
    public int first;
    public int last;
    public int maxSize;
    public int numElems;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).init(arg1);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The maxSize argument (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ") is not a positive integer.";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** <init>(Lch/qos/logback/core/helpers/CyclicBuffer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).maxSize;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize = i0;
        o1 = new api.java.lang.Object[i0];
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).ea = o1;
        o2 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).ea;
        i3 = 0;
        o3 = null;
        api.java.lang.System.arraycopy(o2, i3, o1, i3, i0);
        i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).last;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).last = i0;
        i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).first;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i0;
        iA1 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) arg1).numElems;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems = iA1;
        return;
    }

    /** init(I)V */
    public static void init(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize = arg1;
        oA1 = new api.java.lang.Object[arg1];
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).ea = oA1;
        arg1 = 0;
        oA1 = null;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = arg1;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).last = arg1;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems = arg1;
        return;
    }

    /** add(Ljava/lang/Object;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).ea;
                    i1 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).last;
                    ((Object[]) o0)[i1] = arg1;
                    i1 = i1 + 1;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).last = i1;
                    iA1 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize;
                    i0 = 0;
                    o0 = null;
                    if (i1 != iA1) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).last = i0;
                case 2:
                    i1 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems;
                    if (i1 >= iA1) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems = i1;
                    block = 6; continue;
                case 4:
                    i1 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first;
                    i1 = i1 + 1;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i1;
                    if (i1 != iA1) { block = 6; continue; }
                case 5:
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i0;
                case 6:
                    return;
            }
        }
    }

    /** asList()Ljava/util/List; */
    public static Object asList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).length();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).get(i1);
                    ((api.java.util.List) o0).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize;
        ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).init(i0);
        return;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i0 = i0 + -1;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems = i0;
                    o0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).ea;
                    i2 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first;
                    o3 = ((Object[]) o0)[i2];
                    ((Object[]) o0)[i2] = o1;
                    i2 = i2 + 1;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i2;
                    i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize;
                    if (i2 != i0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i0;
                case 3:
                    o1 = o3;
                case 4:
                    return o1;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems;
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).ea;
                    i1 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first;
                    i1 = i1 + arg1;
                    arg1 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize;
                    i1 = i1 % arg1;
                    oA1 = ((Object[]) o0)[i1];
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getMaxSize()I */
    public static int getMaxSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize;
        return i0;
    }

    /** length()I */
    public static int length(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems;
        return i0;
    }

    /** resize(I)V */
    public static void resize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 14; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = new api.java.lang.Object[arg1];
                    if (arg1 >= i0) { block = 5; continue; }
                case 4:
                    i0 = arg1;
                case 5:
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 6:
                    if (i3 >= i0) { block = 10; continue; }
                case 7:
                    o4 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).ea;
                    i5 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first;
                    o6 = ((Object[]) o4)[i5];
                    ((Object[]) o1)[i3] = o6;
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o4)[i5] = o6;
                    i5 = i5 + 1;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i5;
                    i4 = ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems;
                    if (i5 != i4) { block = 9; continue; }
                case 8:
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i2;
                case 9:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 10:
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).ea = o1;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).first = i2;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).numElems = i0;
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).maxSize = arg1;
                    if (i0 != arg1) { block = 12; continue; }
                case 11:
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).last = i2;
                    block = 13; continue;
                case 12:
                    ((api.ch.qos.logback.core.helpers.CyclicBuffer) self).last = i0;
                case 13:
                    return;
                case 14:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Negative array size [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = "] not allowed.";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }
}
