package lowered.n6;

/** n6.h */
public final class h {
    /** Ln6/h$a; */
    public static Object k;
    /** [Ljava/lang/Object; */
    public static Object[] l;
    public int e;
    /** [Ljava/lang/Object; */
    public Object[] i;
    public int j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.n6.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n6.h$a) o0).$init(o1);
        api.n6.h.k = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        api.n6.h.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.n6.e) self).$init();
        o0 = api.n6.h.l;
        ((api.n6.h) self).i = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.n6.e) self).$init();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.n6.h.l;
                    block = 4; continue;
                case 2:
                    if (arg1 <= 0) { block = 5; continue; }
                case 3:
                    oA1 = new api.java.lang.Object[arg1];
                case 4:
                    ((api.n6.h) self).i = oA1;
                    return;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal Capacity: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.n6.h) self).j;
        return i0;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.c.e;
                    i1 = ((api.n6.e) self).size();
                    ((api.n6.c$a) o0).c(arg1, i1);
                    i0 = ((api.n6.e) self).size();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.n6.h) self).addLast(arg2);
                    return;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    ((api.n6.h) self).addFirst(arg2);
                    return;
                case 4:
                    i0 = ((api.n6.e) self).size();
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.n6.h) self).g(i0);
                    i0 = ((api.n6.h) self).e;
                    i0 = i0 + arg1;
                    i0 = ((api.n6.h) self).r(i0);
                    i2 = ((api.n6.e) self).size();
                    i2 = i2 + i1;
                    i2 = i2 >> i1;
                    i3 = 0;
                    o3 = null;
                    if (arg1 >= i2) { block = 9; continue; }
                case 5:
                    arg1 = ((api.n6.h) self).e(i0);
                    i0 = ((api.n6.h) self).e;
                    i0 = ((api.n6.h) self).e(i0);
                    i2 = ((api.n6.h) self).e;
                    if (arg1 < i2) { block = 7; continue; }
                case 6:
                    o3 = ((api.n6.h) self).i;
                    o4 = ((Object[]) o3)[i2];
                    ((Object[]) o3)[i0] = o4;
                    i4 = i2 + 1;
                    i5 = arg1 + 1;
                    api.n6.i.h(o3, o3, i2, i4, i5);
                    block = 8; continue;
                case 7:
                    o4 = ((api.n6.h) self).i;
                    i5 = i2 + -1;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    api.n6.i.h(o4, o4, i5, i2, i6);
                    o2 = ((api.n6.h) self).i;
                    i4 = java.lang.reflect.Array.getLength(o2);
                    i4 = i4 - i1;
                    o5 = ((Object[]) o2)[i3];
                    ((Object[]) o2)[i4] = o5;
                    i4 = arg1 + 1;
                    api.n6.i.h(o2, o2, i3, i1, i4);
                case 8:
                    o2 = ((api.n6.h) self).i;
                    ((Object[]) o2)[arg1] = arg2;
                    ((api.n6.h) self).e = i0;
                    block = 13; continue;
                case 9:
                    arg1 = ((api.n6.h) self).e;
                    i2 = ((api.n6.e) self).size();
                    arg1 = arg1 + i2;
                    arg1 = ((api.n6.h) self).r(arg1);
                    if (i0 >= arg1) { block = 11; continue; }
                case 10:
                    o2 = ((api.n6.h) self).i;
                    i3 = i0 + 1;
                    api.n6.i.h(o2, o2, i3, i0, arg1);
                    block = 12; continue;
                case 11:
                    o2 = ((api.n6.h) self).i;
                    api.n6.i.h(o2, o2, i1, i3, arg1);
                    oA1 = ((api.n6.h) self).i;
                    i2 = java.lang.reflect.Array.getLength(oA1);
                    i2 = i2 - i1;
                    o2 = ((Object[]) oA1)[i2];
                    ((Object[]) oA1)[i3] = o2;
                    i2 = i0 + 1;
                    i3 = java.lang.reflect.Array.getLength(oA1);
                    i3 = i3 - i1;
                    api.n6.i.h(oA1, oA1, i2, i0, i3);
                case 12:
                    oA1 = ((api.n6.h) self).i;
                    ((Object[]) oA1)[i0] = arg2;
                case 13:
                    arg1 = ((api.n6.e) self).size();
                    arg1 = arg1 + i1;
                    ((api.n6.h) self).j = arg1;
                    return;
            }
        }
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.n6.h) self).addLast(arg1);
        iA1 = 1;
        return iA1;
    }

    /** addAll(ILjava/util/Collection;)Z */
    public static int addAll(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.n6.c.e;
                    i1 = ((api.n6.e) self).size();
                    ((api.n6.c$a) o0).c(arg1, i1);
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.n6.e) self).size();
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.n6.h) self).addAll(arg2);
                    return arg1;
                case 4:
                    i0 = ((api.n6.e) self).size();
                    i2 = ((api.java.util.Collection) arg2).size();
                    i0 = i0 + i2;
                    ((api.n6.h) self).g(i0);
                    i0 = ((api.n6.h) self).e;
                    i2 = ((api.n6.e) self).size();
                    i0 = i0 + i2;
                    i0 = ((api.n6.h) self).r(i0);
                    i2 = ((api.n6.h) self).e;
                    i2 = i2 + arg1;
                    i2 = ((api.n6.h) self).r(i2);
                    i3 = ((api.java.util.Collection) arg2).size();
                    i4 = ((api.n6.e) self).size();
                    i5 = 1;
                    i4 = i4 + i5;
                    i4 = i4 >> i5;
                    if (arg1 >= i4) { block = 15; continue; }
                case 5:
                    arg1 = ((api.n6.h) self).e;
                    i0 = arg1 - i3;
                    if (i2 < arg1) { block = 11; continue; }
                case 6:
                    if (i0 < 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.n6.h) self).i;
                    api.n6.i.h(o1, o1, i0, arg1, i2);
                    block = 14; continue;
                case 8:
                    o4 = ((api.n6.h) self).i;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    i0 = i0 + i6;
                    i6 = i2 - arg1;
                    i7 = java.lang.reflect.Array.getLength(o4);
                    i7 = i7 - i0;
                    if (i7 < i6) { block = 10; continue; }
                case 9:
                    api.n6.i.h(o4, o4, i0, arg1, i2);
                    block = 14; continue;
                case 10:
                    i6 = arg1 + i7;
                    api.n6.i.h(o4, o4, i0, arg1, i6);
                    oA1 = ((api.n6.h) self).i;
                    i4 = ((api.n6.h) self).e;
                    i4 = i4 + i7;
                    api.n6.i.h(oA1, oA1, i1, i4, i2);
                    block = 14; continue;
                case 11:
                    o4 = ((api.n6.h) self).i;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    api.n6.i.h(o4, o4, i0, arg1, i6);
                    if (i3 < i2) { block = 13; continue; }
                case 12:
                    oA1 = ((api.n6.h) self).i;
                    i4 = java.lang.reflect.Array.getLength(oA1);
                    i4 = i4 - i3;
                    api.n6.i.h(oA1, oA1, i4, i1, i2);
                    block = 14; continue;
                case 13:
                    oA1 = ((api.n6.h) self).i;
                    i4 = java.lang.reflect.Array.getLength(oA1);
                    i4 = i4 - i3;
                    api.n6.i.h(oA1, oA1, i4, i1, i3);
                    oA1 = ((api.n6.h) self).i;
                    api.n6.i.h(oA1, oA1, i1, i3, i2);
                case 14:
                    ((api.n6.h) self).e = i0;
                    i2 = i2 - i3;
                    arg1 = ((api.n6.h) self).q(i2);
                    ((api.n6.h) self).c(arg1, arg2);
                    block = 25; continue;
                case 15:
                    arg1 = i2 + i3;
                    if (i2 >= i0) { block = 21; continue; }
                case 16:
                    i3 = i3 + i0;
                    o4 = ((api.n6.h) self).i;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (i3 > i6) { block = 18; continue; }
                case 17:
                    api.n6.i.h(o4, o4, arg1, i2, i0);
                    block = 24; continue;
                case 18:
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (arg1 < i6) { block = 20; continue; }
                case 19:
                    i1 = java.lang.reflect.Array.getLength(o4);
                    arg1 = arg1 - i1;
                    api.n6.i.h(o4, o4, arg1, i2, i0);
                    block = 24; continue;
                case 20:
                    i6 = java.lang.reflect.Array.getLength(o4);
                    i3 = i3 - i6;
                    i3 = i0 - i3;
                    api.n6.i.h(o4, o4, i1, i3, i0);
                    o0 = ((api.n6.h) self).i;
                    api.n6.i.h(o0, o0, arg1, i2, i3);
                    block = 24; continue;
                case 21:
                    o4 = ((api.n6.h) self).i;
                    api.n6.i.h(o4, o4, i3, i1, i0);
                    o0 = ((api.n6.h) self).i;
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i4) { block = 23; continue; }
                case 22:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    arg1 = arg1 - i1;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    api.n6.i.h(o0, o0, arg1, i2, i1);
                    block = 24; continue;
                case 23:
                    i4 = java.lang.reflect.Array.getLength(o0);
                    i4 = i4 - i3;
                    i6 = java.lang.reflect.Array.getLength(o0);
                    api.n6.i.h(o0, o0, i1, i4, i6);
                    o0 = ((api.n6.h) self).i;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 - i3;
                    api.n6.i.h(o0, o0, arg1, i2, i1);
                case 24:
                    ((api.n6.h) self).c(i2, arg2);
                case 25:
                    return i5;
            }
        }
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = ((api.n6.e) self).size();
                    i1 = ((api.java.util.Collection) arg1).size();
                    i0 = i0 + i1;
                    ((api.n6.h) self).g(i0);
                    i0 = ((api.n6.h) self).e;
                    i1 = ((api.n6.e) self).size();
                    i0 = i0 + i1;
                    i0 = ((api.n6.h) self).r(i0);
                    ((api.n6.h) self).c(i0, arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** addFirst(Ljava/lang/Object;)V */
    public static void addFirst(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = ((api.n6.e) self).size();
        i0 = i0 + 1;
        ((api.n6.h) self).g(i0);
        i0 = ((api.n6.h) self).e;
        i0 = ((api.n6.h) self).e(i0);
        ((api.n6.h) self).e = i0;
        o1 = ((api.n6.h) self).i;
        ((Object[]) o1)[i0] = arg1;
        iA1 = ((api.n6.e) self).size();
        iA1 = iA1 + 1;
        ((api.n6.h) self).j = iA1;
        return;
    }

    /** addLast(Ljava/lang/Object;)V */
    public static void addLast(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.n6.e) self).size();
        i0 = i0 + 1;
        ((api.n6.h) self).g(i0);
        o0 = ((api.n6.h) self).i;
        i1 = ((api.n6.h) self).e;
        i2 = ((api.n6.e) self).size();
        i1 = i1 + i2;
        i1 = ((api.n6.h) self).r(i1);
        ((Object[]) o0)[i1] = arg1;
        iA1 = ((api.n6.e) self).size();
        iA1 = iA1 + 1;
        ((api.n6.h) self).j = iA1;
        return;
    }

    /** b(I)Ljava/lang/Object; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.c.e;
                    i1 = ((api.n6.e) self).size();
                    ((api.n6.c$a) o0).b(arg1, i1);
                    i0 = api.n6.q.o(self);
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.n6.h) self).removeLast();
                    return oA1;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.n6.h) self).removeFirst();
                    return oA1;
                case 4:
                    i0 = ((api.n6.h) self).e;
                    i0 = i0 + arg1;
                    i0 = ((api.n6.h) self).r(i0);
                    o1 = ((api.n6.h) self).i;
                    o1 = ((Object[]) o1)[i0];
                    i2 = ((api.n6.e) self).size();
                    i3 = 1;
                    i2 = i2 >> i3;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    if (arg1 >= i2) { block = 9; continue; }
                case 5:
                    arg1 = ((api.n6.h) self).e;
                    if (i0 < arg1) { block = 7; continue; }
                case 6:
                    o2 = ((api.n6.h) self).i;
                    i5 = arg1 + 1;
                    api.n6.i.h(o2, o2, i5, arg1, i0);
                    block = 8; continue;
                case 7:
                    oA1 = ((api.n6.h) self).i;
                    api.n6.i.h(oA1, oA1, i3, i5, i0);
                    oA1 = ((api.n6.h) self).i;
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    i0 = i0 - i3;
                    o0 = ((Object[]) oA1)[i0];
                    ((Object[]) oA1)[i5] = o0;
                    i0 = ((api.n6.h) self).e;
                    i2 = i0 + 1;
                    i5 = java.lang.reflect.Array.getLength(oA1);
                    i5 = i5 - i3;
                    api.n6.i.h(oA1, oA1, i2, i0, i5);
                case 8:
                    oA1 = ((api.n6.h) self).i;
                    i0 = ((api.n6.h) self).e;
                    ((Object[]) oA1)[i0] = o4;
                    arg1 = ((api.n6.h) self).k(i0);
                    ((api.n6.h) self).e = arg1;
                    block = 13; continue;
                case 9:
                    arg1 = ((api.n6.h) self).e;
                    i2 = api.n6.q.o(self);
                    arg1 = arg1 + i2;
                    arg1 = ((api.n6.h) self).r(arg1);
                    if (i0 > arg1) { block = 11; continue; }
                case 10:
                    o2 = ((api.n6.h) self).i;
                    i5 = i0 + 1;
                    i6 = arg1 + 1;
                    api.n6.i.h(o2, o2, i0, i5, i6);
                    block = 12; continue;
                case 11:
                    o2 = ((api.n6.h) self).i;
                    i6 = i0 + 1;
                    i7 = java.lang.reflect.Array.getLength(o2);
                    api.n6.i.h(o2, o2, i0, i6, i7);
                    o0 = ((api.n6.h) self).i;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 - i3;
                    o6 = ((Object[]) o0)[i5];
                    ((Object[]) o0)[i2] = o6;
                    i2 = arg1 + 1;
                    api.n6.i.h(o0, o0, i5, i3, i2);
                case 12:
                    o0 = ((api.n6.h) self).i;
                    ((Object[]) o0)[arg1] = o4;
                case 13:
                    arg1 = ((api.n6.e) self).size();
                    arg1 = arg1 - i3;
                    ((api.n6.h) self).j = arg1;
                    return o1;
            }
        }
    }

    /** c(ILjava/util/Collection;)V */
    public static void c(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Collection) arg2).iterator();
                    o1 = ((api.n6.h) self).i;
                    i1 = java.lang.reflect.Array.getLength(o1);
                case 1:
                    if (arg1 >= i1) { block = 4; continue; }
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.n6.h) self).i;
                    o3 = ((api.java.util.Iterator) o0).next();
                    ((Object[]) o2)[arg1] = o3;
                    arg1 = arg1 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = ((api.n6.h) self).e;
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= arg1) { block = 8; continue; }
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.n6.h) self).i;
                    o3 = ((api.java.util.Iterator) o0).next();
                    ((Object[]) o2)[i1] = o3;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 8:
                    arg1 = ((api.n6.e) self).size();
                    iA2 = ((api.java.util.Collection) arg2).size();
                    arg1 = arg1 + iA2;
                    ((api.n6.h) self).j = arg1;
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).e;
                    i1 = ((api.n6.e) self).size();
                    i0 = i0 + i1;
                    i0 = ((api.n6.h) self).r(i0);
                    i1 = ((api.n6.h) self).e;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i0) { block = 2; continue; }
                case 1:
                    o4 = ((api.n6.h) self).i;
                    api.n6.l.n(o4, o3, i1, i0);
                    block = 4; continue;
                case 2:
                    i1 = ((api.java.util.Collection) self).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.n6.h) self).i;
                    i4 = ((api.n6.h) self).e;
                    i5 = java.lang.reflect.Array.getLength(o1);
                    api.n6.l.n(o1, o3, i4, i5);
                    o1 = ((api.n6.h) self).i;
                    api.n6.l.n(o1, o3, i2, i0);
                case 4:
                    ((api.n6.h) self).e = i2;
                    ((api.n6.h) self).j = i2;
                    return;
            }
        }
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.n6.h) self).indexOf(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        oA1 = new api.java.lang.Object[arg1];
        o0 = ((api.n6.h) self).i;
        i1 = ((api.n6.h) self).e;
        i2 = java.lang.reflect.Array.getLength(o0);
        i3 = 0;
        o3 = null;
        api.n6.i.h(o0, oA1, i3, i1, i2);
        o0 = ((api.n6.h) self).i;
        i1 = java.lang.reflect.Array.getLength(o0);
        i2 = ((api.n6.h) self).e;
        i1 = i1 - i2;
        api.n6.i.h(o0, oA1, i1, i3, i2);
        ((api.n6.h) self).e = i3;
        ((api.n6.h) self).i = oA1;
        return;
    }

    /** e(I)I */
    public static int e(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.n6.h) self).i;
                    arg1 = api.n6.i.M(oA1);
                    block = 3; continue;
                case 2:
                    arg1 = arg1 + -1;
                case 3:
                    return arg1;
            }
        }
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.n6.h) self).i;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 > i1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.n6.h.l;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    i0 = 10;
                    arg1 = api.H6.l.c(arg1, i0);
                    oA1 = new api.java.lang.Object[arg1];
                    ((api.n6.h) self).i = oA1;
                    return;
                case 5:
                    o1 = api.n6.c.e;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    arg1 = ((api.n6.c$a) o1).e(i0, arg1);
                    ((api.n6.h) self).d(arg1);
                    return;
                case 6:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Deque is too big.";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        o0 = api.n6.c.e;
        i1 = ((api.n6.e) self).size();
        ((api.n6.c$a) o0).b(arg1, i1);
        o0 = ((api.n6.h) self).i;
        i1 = ((api.n6.h) self).e;
        i1 = i1 + arg1;
        arg1 = ((api.n6.h) self).r(i1);
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** h()Ljava/lang/Object; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.h) self).i;
                    i1 = ((api.n6.h) self).e;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    o1 = "ArrayDeque is empty.";
                    ((api.java.util.NoSuchElementException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).e;
                    i1 = ((api.n6.e) self).size();
                    i0 = i0 + i1;
                    i0 = ((api.n6.h) self).r(i0);
                    i1 = ((api.n6.h) self).e;
                    if (i1 >= i0) { block = 6; continue; }
                case 1:
                    if (i1 >= i0) { block = 17; continue; }
                case 2:
                    o2 = ((api.n6.h) self).i;
                    o2 = ((Object[]) o2)[i1];
                    i2 = api.kotlin.jvm.internal.p.a(arg1, o2);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.n6.h) self).e;
                case 4:
                    i1 = i1 - iA1;
                    return i1;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    if (i1 < i0) { block = 17; continue; }
                case 7:
                    o2 = ((api.n6.h) self).i;
                    i2 = java.lang.reflect.Array.getLength(o2);
                case 8:
                    if (i1 >= i2) { block = 12; continue; }
                case 9:
                    o3 = ((api.n6.h) self).i;
                    o3 = ((Object[]) o3)[i1];
                    i3 = api.kotlin.jvm.internal.p.a(arg1, o3);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    iA1 = ((api.n6.h) self).e;
                    block = 4; continue;
                case 11:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 12:
                    i1 = 0;
                    o1 = null;
                case 13:
                    if (i1 >= i0) { block = 17; continue; }
                case 14:
                    o2 = ((api.n6.h) self).i;
                    o2 = ((Object[]) o2)[i1];
                    i2 = api.kotlin.jvm.internal.p.a(arg1, o2);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.n6.h) self).i;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 + iA1;
                    iA1 = ((api.n6.h) self).e;
                    block = 4; continue;
                case 16:
                    i1 = i1 + 1;
                    block = 13; continue;
                case 17:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.e) self).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** j()Ljava/lang/Object; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.n6.h) self).i;
                    i1 = ((api.n6.h) self).e;
                    o0 = ((Object[]) o0)[i1];
                case 3:
                    return o0;
            }
        }
    }

    /** k(I)I */
    public static int k(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n6.h) self).i;
                    i0 = api.n6.i.M(o0);
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = arg1 + 1;
                case 3:
                    return arg1;
            }
        }
    }

    /** l()Ljava/lang/Object; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.h) self).i;
                    i1 = ((api.n6.h) self).e;
                    i2 = api.n6.q.o(self);
                    i1 = i1 + i2;
                    i1 = ((api.n6.h) self).r(i1);
                    o0 = ((Object[]) o0)[i1];
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    o1 = "ArrayDeque is empty.";
                    ((api.java.util.NoSuchElementException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).e;
                    i1 = ((api.n6.e) self).size();
                    i0 = i0 + i1;
                    i0 = ((api.n6.h) self).r(i0);
                    i1 = ((api.n6.h) self).e;
                    i2 = -1;
                    if (i1 >= i0) { block = 7; continue; }
                case 1:
                    i0 = i0 + -1;
                    if (i1 > i0) { block = 18; continue; }
                case 2:
                    o3 = ((api.n6.h) self).i;
                    o3 = ((Object[]) o3)[i0];
                    i3 = api.kotlin.jvm.internal.p.a(arg1, o3);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.n6.h) self).e;
                case 4:
                    i0 = i0 - iA1;
                    return i0;
                case 5:
                    if (i0 == i1) { block = 18; continue; }
                case 6:
                    i0 = i0 + -1;
                    block = 2; continue;
                case 7:
                    if (i1 <= i0) { block = 18; continue; }
                case 8:
                    i0 = i0 + -1;
                case 9:
                    if (i2 >= i0) { block = 13; continue; }
                case 10:
                    o1 = ((api.n6.h) self).i;
                    o1 = ((Object[]) o1)[i0];
                    i1 = api.kotlin.jvm.internal.p.a(arg1, o1);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.n6.h) self).i;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + iA1;
                    iA1 = ((api.n6.h) self).e;
                    block = 4; continue;
                case 12:
                    i0 = i0 + -1;
                    block = 9; continue;
                case 13:
                    o0 = ((api.n6.h) self).i;
                    i0 = api.n6.i.M(o0);
                    i1 = ((api.n6.h) self).e;
                    if (i1 > i0) { block = 18; continue; }
                case 14:
                    o3 = ((api.n6.h) self).i;
                    o3 = ((Object[]) o3)[i0];
                    i3 = api.kotlin.jvm.internal.p.a(arg1, o3);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    iA1 = ((api.n6.h) self).e;
                    block = 4; continue;
                case 16:
                    if (i0 == i1) { block = 18; continue; }
                case 17:
                    i0 = i0 + -1;
                    block = 14; continue;
                case 18:
                    return i2;
            }
        }
    }

    /** p()Ljava/lang/Object; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.n6.h) self).i;
                    i1 = ((api.n6.h) self).e;
                    i2 = api.n6.q.o(self);
                    i1 = i1 + i2;
                    i1 = ((api.n6.h) self).r(i1);
                    o0 = ((Object[]) o0)[i1];
                case 3:
                    return o0;
            }
        }
    }

    /** q(I)I */
    public static int q(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.h) self).i;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    arg1 = arg1 + i0;
                case 2:
                    return arg1;
            }
        }
    }

    /** r(I)I */
    public static int r(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n6.h) self).i;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    arg1 = arg1 - i0;
                case 2:
                    return arg1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.n6.h) self).indexOf(arg1);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    ((api.n6.e) self).remove(iA1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.n6.h) self).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 26; continue; }
                case 1:
                    o0 = ((api.n6.h) self).i;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 26; continue;
                case 3:
                    i0 = ((api.n6.h) self).e;
                    i2 = ((api.n6.e) self).size();
                    i0 = i0 + i2;
                    i0 = ((api.n6.h) self).r(i0);
                    i2 = ((api.n6.h) self).e;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 >= i0) { block = 11; continue; }
                case 4:
                    i5 = i2;
                case 5:
                    if (i2 >= i0) { block = 10; continue; }
                case 6:
                    o6 = ((api.n6.h) self).i;
                    o6 = ((Object[]) o6)[i2];
                    i7 = ((api.java.util.Collection) arg1).contains(o6);
                    i7 = i7 ^ i4;
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = ((api.n6.h) self).i;
                    i8 = i5 + 1;
                    ((Object[]) o7)[i5] = o6;
                    i5 = i8;
                    block = 9; continue;
                case 8:
                    i1 = i4;
                case 9:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 10:
                    arg1 = ((api.n6.h) self).i;
                    api.n6.l.n(arg1, o3, i5, i0);
                    block = 24; continue;
                case 11:
                    o5 = ((api.n6.h) self).i;
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i7 = i1;
                    i6 = i2;
                case 12:
                    if (i2 >= i5) { block = 17; continue; }
                case 13:
                    o8 = ((api.n6.h) self).i;
                    o9 = ((Object[]) o8)[i2];
                    ((Object[]) o8)[i2] = o3;
                    i8 = ((api.java.util.Collection) arg1).contains(o9);
                    i8 = i8 ^ i4;
                    if (i8 == 0) { block = 15; continue; }
                case 14:
                    o8 = ((api.n6.h) self).i;
                    i10 = i6 + 1;
                    ((Object[]) o8)[i6] = o9;
                    i6 = i10;
                    block = 16; continue;
                case 15:
                    i7 = i4;
                case 16:
                    i2 = i2 + 1;
                    block = 12; continue;
                case 17:
                    i2 = ((api.n6.h) self).r(i6);
                    i5 = i2;
                case 18:
                    if (i1 >= i0) { block = 23; continue; }
                case 19:
                    o2 = ((api.n6.h) self).i;
                    o6 = ((Object[]) o2)[i1];
                    ((Object[]) o2)[i1] = o3;
                    i2 = ((api.java.util.Collection) arg1).contains(o6);
                    i2 = i2 ^ i4;
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o2 = ((api.n6.h) self).i;
                    ((Object[]) o2)[i5] = o6;
                    i5 = ((api.n6.h) self).k(i5);
                    block = 22; continue;
                case 21:
                    i7 = i4;
                case 22:
                    i1 = i1 + 1;
                    block = 18; continue;
                case 23:
                    i1 = i7;
                case 24:
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    iA1 = ((api.n6.h) self).e;
                    i5 = i5 - iA1;
                    iA1 = ((api.n6.h) self).q(i5);
                    ((api.n6.h) self).j = iA1;
                case 26:
                    return i1;
            }
        }
    }

    /** removeFirst()Ljava/lang/Object; */
    public static Object removeFirst(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.n6.h) self).i;
                    i1 = ((api.n6.h) self).e;
                    o2 = ((Object[]) o0)[i1];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o0)[i1] = o3;
                    i0 = ((api.n6.h) self).k(i1);
                    ((api.n6.h) self).e = i0;
                    i0 = ((api.n6.e) self).size();
                    i0 = i0 + -1;
                    ((api.n6.h) self).j = i0;
                    return o2;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    o1 = "ArrayDeque is empty.";
                    ((api.java.util.NoSuchElementException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** removeLast()Ljava/lang/Object; */
    public static Object removeLast(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.n6.h) self).e;
                    i1 = api.n6.q.o(self);
                    i0 = i0 + i1;
                    i0 = ((api.n6.h) self).r(i0);
                    o1 = ((api.n6.h) self).i;
                    o2 = ((Object[]) o1)[i0];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o1)[i0] = o3;
                    i0 = ((api.n6.e) self).size();
                    i0 = i0 + -1;
                    ((api.n6.h) self).j = i0;
                    return o2;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    o1 = "ArrayDeque is empty.";
                    ((api.java.util.NoSuchElementException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.n6.h) self).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 26; continue; }
                case 1:
                    o0 = ((api.n6.h) self).i;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 26; continue;
                case 3:
                    i0 = ((api.n6.h) self).e;
                    i2 = ((api.n6.e) self).size();
                    i0 = i0 + i2;
                    i0 = ((api.n6.h) self).r(i0);
                    i2 = ((api.n6.h) self).e;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 >= i0) { block = 11; continue; }
                case 4:
                    i5 = i2;
                case 5:
                    if (i2 >= i0) { block = 10; continue; }
                case 6:
                    o6 = ((api.n6.h) self).i;
                    o6 = ((Object[]) o6)[i2];
                    i7 = ((api.java.util.Collection) arg1).contains(o6);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = ((api.n6.h) self).i;
                    i8 = i5 + 1;
                    ((Object[]) o7)[i5] = o6;
                    i5 = i8;
                    block = 9; continue;
                case 8:
                    i1 = i4;
                case 9:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 10:
                    arg1 = ((api.n6.h) self).i;
                    api.n6.l.n(arg1, o3, i5, i0);
                    block = 24; continue;
                case 11:
                    o5 = ((api.n6.h) self).i;
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i7 = i1;
                    i6 = i2;
                case 12:
                    if (i2 >= i5) { block = 17; continue; }
                case 13:
                    o8 = ((api.n6.h) self).i;
                    o9 = ((Object[]) o8)[i2];
                    ((Object[]) o8)[i2] = o3;
                    i8 = ((api.java.util.Collection) arg1).contains(o9);
                    if (i8 == 0) { block = 15; continue; }
                case 14:
                    o8 = ((api.n6.h) self).i;
                    i10 = i6 + 1;
                    ((Object[]) o8)[i6] = o9;
                    i6 = i10;
                    block = 16; continue;
                case 15:
                    i7 = i4;
                case 16:
                    i2 = i2 + 1;
                    block = 12; continue;
                case 17:
                    i2 = ((api.n6.h) self).r(i6);
                    i5 = i2;
                case 18:
                    if (i1 >= i0) { block = 23; continue; }
                case 19:
                    o2 = ((api.n6.h) self).i;
                    o6 = ((Object[]) o2)[i1];
                    ((Object[]) o2)[i1] = o3;
                    i2 = ((api.java.util.Collection) arg1).contains(o6);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o2 = ((api.n6.h) self).i;
                    ((Object[]) o2)[i5] = o6;
                    i5 = ((api.n6.h) self).k(i5);
                    block = 22; continue;
                case 21:
                    i7 = i4;
                case 22:
                    i1 = i1 + 1;
                    block = 18; continue;
                case 23:
                    i1 = i7;
                case 24:
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    iA1 = ((api.n6.h) self).e;
                    i5 = i5 - iA1;
                    iA1 = ((api.n6.h) self).q(i5);
                    ((api.n6.h) self).j = iA1;
                case 26:
                    return i1;
            }
        }
    }

    /** s()Ljava/lang/Object; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n6.h) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.n6.h) self).removeFirst();
                case 3:
                    return o0;
            }
        }
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.n6.c.e;
        i1 = ((api.n6.e) self).size();
        ((api.n6.c$a) o0).b(arg1, i1);
        i0 = ((api.n6.h) self).e;
        i0 = i0 + arg1;
        arg1 = ((api.n6.h) self).r(i0);
        o0 = ((api.n6.h) self).i;
        o1 = ((Object[]) o0)[arg1];
        ((Object[]) o0)[arg1] = arg2;
        return o1;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.n6.e) self).size();
        o0 = new api.java.lang.Object[i0];
        o0 = ((api.n6.h) self).toArray(o0);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "array";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.n6.e) self).size();
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = ((api.n6.e) self).size();
                    arg1 = api.n6.j.a(arg1, i0);
                case 3:
                    i0 = ((api.n6.h) self).e;
                    i1 = ((api.n6.e) self).size();
                    i0 = i0 + i1;
                    i4 = ((api.n6.h) self).r(i0);
                    i3 = ((api.n6.h) self).e;
                    if (i3 >= i4) { block = 5; continue; }
                case 4:
                    o0 = ((api.n6.h) self).i;
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o1 = arg1;
                    api.n6.i.j(o0, o1, i2, i3, i4, i5, o6);
                    block = 7; continue;
                case 5:
                    i0 = ((api.java.util.Collection) self).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.n6.h) self).i;
                    i1 = ((api.n6.h) self).e;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    api.n6.i.h(o0, arg1, i3, i1, i2);
                    o0 = ((api.n6.h) self).i;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.n6.h) self).e;
                    i1 = i1 - i2;
                    api.n6.i.h(o0, arg1, i1, i3, i4);
                case 7:
                    i0 = ((api.n6.e) self).size();
                    arg1 = api.n6.q.g(i0, arg1);
                    return arg1;
            }
        }
    }
}
