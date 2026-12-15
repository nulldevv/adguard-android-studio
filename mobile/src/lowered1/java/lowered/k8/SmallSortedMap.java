package lowered.k8;

/** SmallSortedMap.java (k8.v) */
public final class SmallSortedMap {
    public int e;
    /** Ljava/util/List; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    public boolean k;
    /** Lk8/v$e; */
    public volatile Object l;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.java.util.AbstractMap) self).$init();
        ((api.k8.SmallSortedMap) self).e = arg1;
        oA1 = api.java.util.Collections.emptyList();
        ((api.k8.SmallSortedMap) self).i = oA1;
        oA1 = api.java.util.Collections.emptyMap();
        ((api.k8.SmallSortedMap) self).j = oA1;
        return;
    }

    /** <init>(ILk8/v$a;)V */
    public static void initialize$2(Object self, int arg1, Object arg2) throws Throwable {
        ((api.k8.SmallSortedMap) self).$init(arg1);
        return;
    }

    /** a(Lk8/v;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.k8.SmallSortedMap) arg1).f();
        return;
    }

    /** b(Lk8/v;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.k8.SmallSortedMap) arg1).i;
        return arg1;
    }

    /** c(Lk8/v;I)Ljava/lang/Object; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.k8.SmallSortedMap) arg1).p(arg2);
        return arg1;
    }

    /** d(Lk8/v;)Ljava/util/Map; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.k8.SmallSortedMap) arg1).j;
        return arg1;
    }

    /** n(I)Lk8/v; */
    public static Object n(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k8.SmallSortedMap$a.$allocate();
        ((api.k8.SmallSortedMap$a) o0).$init(arg1);
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.SmallSortedMap) self).f();
                    o0 = ((api.k8.SmallSortedMap) self).i;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.k8.SmallSortedMap) self).i;
                    ((api.java.util.List) o0).clear();
                case 2:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    ((api.java.util.Map) o0).clear();
                case 4:
                    return;
            }
        }
    }

    /** containsKey(Ljava/lang/Object;)Z */
    public static int containsKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Comparable.class);
                    i0 = ((api.k8.SmallSortedMap) self).e(arg1);
                    if (i0 >= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    iA1 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** e(Ljava/lang/Comparable;)I */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.SmallSortedMap) self).i;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = i0 + -1;
                    if (i1 < 0) { block = 6; continue; }
                case 1:
                    o2 = ((api.k8.SmallSortedMap) self).i;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.k8.SmallSortedMap$c.class);
                    o2 = ((api.k8.SmallSortedMap$c) o2).e();
                    i2 = ((api.java.lang.Comparable) arg1).compareTo(o2);
                    if (i2 <= 0) { block = 4; continue; }
                case 2:
                    i0 = i0 + 1;
                case 3:
                    iA1 = -i0;
                    return iA1;
                case 4:
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (i0 > i1) { block = 13; continue; }
                case 8:
                    i2 = i0 + i1;
                    i2 = i2 / 2;
                    o3 = ((api.k8.SmallSortedMap) self).i;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.k8.SmallSortedMap$c.class);
                    o3 = ((api.k8.SmallSortedMap$c) o3).e();
                    i3 = ((api.java.lang.Comparable) arg1).compareTo(o3);
                    if (i3 >= 0) { block = 10; continue; }
                case 9:
                    i2 = i2 + -1;
                    i1 = i2;
                    block = 7; continue;
                case 10:
                    if (i3 <= 0) { block = 12; continue; }
                case 11:
                    i2 = i2 + 1;
                    i0 = i2;
                    block = 7; continue;
                case 12:
                    return i2;
                case 13:
                    i0 = i0 + 1;
                    block = 3; continue;
            }
        }
    }

    /** entrySet()Ljava/util/Set; */
    public static Object entrySet(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.SmallSortedMap) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.k8.SmallSortedMap$e.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.k8.SmallSortedMap$e) o0).$init(self, o1);
                    ((api.k8.SmallSortedMap) self).l = o0;
                case 2:
                    o0 = ((api.k8.SmallSortedMap) self).l;
                    return o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.SmallSortedMap) self).k;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.SmallSortedMap) self).f();
                    o0 = ((api.k8.SmallSortedMap) self).i;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.k8.SmallSortedMap) self).i;
                    i0 = (o0 instanceof api.java.util.ArrayList ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.k8.SmallSortedMap) self).e;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.k8.SmallSortedMap) self).i = o0;
                case 3:
                    return;
            }
        }
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Comparable.class);
                    i0 = ((api.k8.SmallSortedMap) self).e(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.k8.SmallSortedMap) self).i;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.k8.SmallSortedMap$c.class);
                    arg1 = ((api.k8.SmallSortedMap$c) arg1).getValue();
                    return arg1;
                case 2:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    return arg1;
            }
        }
    }

    /** h(I)Ljava/util/Map$Entry; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.k8.SmallSortedMap) self).i;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.java.util.Map$Entry.class);
        return oA1;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.k8.SmallSortedMap) self).i;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** j()Ljava/lang/Iterable; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.k8.SmallSortedMap$b.b();
                    block = 3; continue;
                case 2:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    o0 = ((api.java.util.Map) o0).entrySet();
                case 3:
                    return o0;
            }
        }
    }

    /** k()Ljava/util/SortedMap; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.SmallSortedMap) self).f();
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    i0 = (o0 instanceof api.java.util.TreeMap ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                    ((api.k8.SmallSortedMap) self).j = o0;
                case 3:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    o0 = bridge.Runtime.cast(o0, api.java.util.SortedMap.class);
                    return o0;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k8.SmallSortedMap) self).k;
        return i0;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.SmallSortedMap) self).k;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.Collections.emptyMap();
                    block = 4; continue;
                case 3:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    o0 = api.java.util.Collections.unmodifiableMap(o0);
                case 4:
                    ((api.k8.SmallSortedMap) self).j = o0;
                    i0 = 1;
                    ((api.k8.SmallSortedMap) self).k = i0;
                case 5:
                    return;
            }
        }
    }

    /** o(Ljava/lang/Comparable;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.SmallSortedMap) self).f();
                    i0 = ((api.k8.SmallSortedMap) self).e(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.k8.SmallSortedMap) self).i;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.k8.SmallSortedMap$c.class);
                    arg1 = ((api.k8.SmallSortedMap$c) arg1).setValue(arg2);
                    return arg1;
                case 2:
                    ((api.k8.SmallSortedMap) self).g();
                    i0 = i0 + 1;
                    i0 = -i0;
                    i1 = ((api.k8.SmallSortedMap) self).e;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.k8.SmallSortedMap) self).k();
                    arg1 = ((api.java.util.Map) o0).put(arg1, arg2);
                    return arg1;
                case 4:
                    o1 = ((api.k8.SmallSortedMap) self).i;
                    i1 = ((api.java.util.List) o1).size();
                    i2 = ((api.k8.SmallSortedMap) self).e;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    o1 = ((api.k8.SmallSortedMap) self).i;
                    i2 = i2 + -1;
                    o1 = ((api.java.util.List) o1).remove(i2);
                    o1 = bridge.Runtime.cast(o1, api.k8.SmallSortedMap$c.class);
                    o2 = ((api.k8.SmallSortedMap) self).k();
                    o3 = ((api.k8.SmallSortedMap$c) o1).e();
                    o1 = ((api.k8.SmallSortedMap$c) o1).getValue();
                    ((api.java.util.Map) o2).put(o3, o1);
                case 6:
                    o1 = ((api.k8.SmallSortedMap) self).i;
                    o2 = api.k8.SmallSortedMap$c.$allocate();
                    ((api.k8.SmallSortedMap$c) o2).$init(self, arg1, arg2);
                    ((api.java.util.List) o1).add(i0, o2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** p(I)Ljava/lang/Object; */
    public static Object p(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.SmallSortedMap) self).f();
                    o0 = ((api.k8.SmallSortedMap) self).i;
                    oA1 = ((api.java.util.List) o0).remove(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.k8.SmallSortedMap$c.class);
                    oA1 = ((api.k8.SmallSortedMap$c) oA1).getValue();
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.k8.SmallSortedMap) self).k();
                    o0 = ((api.java.util.SortedMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    o1 = ((api.k8.SmallSortedMap) self).i;
                    o2 = api.k8.SmallSortedMap$c.$allocate();
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    ((api.k8.SmallSortedMap$c) o2).$init(self, o3);
                    ((api.java.util.List) o1).add(o2);
                    ((api.java.util.Iterator) o0).remove();
                case 2:
                    return oA1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.k8.SmallSortedMap) self).f();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Comparable.class);
                    i0 = ((api.k8.SmallSortedMap) self).e(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.k8.SmallSortedMap) self).p(i0);
                    return arg1;
                case 2:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    o0 = ((api.k8.SmallSortedMap) self).j;
                    arg1 = ((api.java.util.Map) o0).remove(arg1);
                    return arg1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.k8.SmallSortedMap) self).i;
        i0 = ((api.java.util.List) o0).size();
        o1 = ((api.k8.SmallSortedMap) self).j;
        i1 = ((api.java.util.Map) o1).size();
        i0 = i0 + i1;
        return i0;
    }
}
