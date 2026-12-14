package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.k0 */
public final class k0 {
    public int e;
    /** Ljava/util/List; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    public boolean k;
    /** Lcom/google/crypto/tink/shaded/protobuf/k0$g; */
    public volatile Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** Lcom/google/crypto/tink/shaded/protobuf/k0$c; */
    public volatile Object n;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.java.util.AbstractMap) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.k0) self).e = arg1;
        oA1 = api.java.util.Collections.emptyList();
        ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i = oA1;
        oA1 = api.java.util.Collections.emptyMap();
        ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j = oA1;
        oA1 = api.java.util.Collections.emptyMap();
        ((api.com.google.crypto.tink.shaded.protobuf.k0) self).m = oA1;
        return;
    }

    /** <init>(ILcom/google/crypto/tink/shaded/protobuf/k0$a;)V */
    public static void initialize$2(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.k0) self).$init(arg1);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/k0;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).g();
        return;
    }

    /** b(Lcom/google/crypto/tink/shaded/protobuf/k0;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).i;
        return arg1;
    }

    /** c(Lcom/google/crypto/tink/shaded/protobuf/k0;)Ljava/util/Map; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).j;
        return arg1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/k0;I)Ljava/lang/Object; */
    public static Object d(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).s(arg2);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/k0;)Ljava/util/Map; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).m;
        return arg1;
    }

    /** q(I)Lcom/google/crypto/tink/shaded/protobuf/k0; */
    public static Object q(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.k0$a.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.k0$a) o0).$init(arg1);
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
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).g();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    ((api.java.util.List) o0).clear();
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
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
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).f(arg1);
                    if (i0 >= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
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

    /** entrySet()Ljava/util/Set; */
    public static Object entrySet(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.k0$g.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.k0$g) o0).$init(self, o1);
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).l = o0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).l;
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.k0 ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.util.AbstractMap) self).$parent$$equals(arg1);
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.k0.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).size();
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).size();
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).k();
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).k();
                    if (i2 == i4) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).entrySet();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).entrySet();
                    iA1 = ((api.java.util.Set) o0).$equals(arg1);
                    return iA1;
                case 8:
                    i4 = i3;
                case 9:
                    if (i4 >= i2) { block = 13; continue; }
                case 10:
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j(i4);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).j(i4);
                    i5 = ((api.java.util.Map$Entry) o5).$equals(o6);
                    if (i5 != 0) { block = 12; continue; }
                case 11:
                    return i3;
                case 12:
                    i4 = i4 + 1;
                    block = 9; continue;
                case 13:
                    if (i2 == i1) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) arg1).j;
                    iA1 = ((api.java.util.Map) o0).$equals(arg1);
                    return iA1;
                case 15:
                    return i0;
            }
        }
    }

    /** f(Ljava/lang/Comparable;)I */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = i0 + -1;
                    if (i1 < 0) { block = 6; continue; }
                case 1:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.k0$e.class);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) o2).f();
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
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.k0$e.class);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) o3).f();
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

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).k;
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

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Comparable.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).f(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.k0$e.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) arg1).getValue();
                    return arg1;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    return arg1;
            }
        }
    }

    /** h()Ljava/util/Set; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).n;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.k0$c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.crypto.tink.shaded.protobuf.k0$c) o0).$init(self, o1);
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).n = o0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).n;
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).k();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.k0$e.class);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) o3).$hashCode();
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).l();
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = ((api.java.util.Map) o0).$hashCode();
                    i2 = i2 + i0;
                case 5:
                    return i2;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).g();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    i0 = (o0 instanceof api.java.util.ArrayList ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).e;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i = o0;
                case 3:
                    return;
            }
        }
    }

    /** j(I)Ljava/util/Map$Entry; */
    public static Object j(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.java.util.Map$Entry.class);
        return oA1;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** l()I */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
        i0 = ((api.java.util.Map) o0).size();
        return i0;
    }

    /** m()Ljava/lang/Iterable; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.k0$d.b();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    o0 = ((api.java.util.Map) o0).entrySet();
                case 3:
                    return o0;
            }
        }
    }

    /** n()Ljava/util/SortedMap; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).g();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = (o0 instanceof api.java.util.TreeMap ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j = o0;
                    o0 = ((api.java.util.TreeMap) o0).descendingMap();
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).m = o0;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    o0 = bridge.Runtime.cast(o0, api.java.util.SortedMap.class);
                    return o0;
            }
        }
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).k;
        return i0;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).k;
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.Collections.emptyMap();
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    o0 = api.java.util.Collections.unmodifiableMap(o0);
                case 4:
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j = o0;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).m;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.Collections.emptyMap();
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).m;
                    o0 = api.java.util.Collections.unmodifiableMap(o0);
                case 7:
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).m = o0;
                    i0 = 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).k = i0;
                case 8:
                    return;
            }
        }
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Comparable.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).r(arg1, arg2);
        return arg1;
    }

    /** r(Ljava/lang/Comparable;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).g();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).f(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.k0$e.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) arg1).setValue(arg2);
                    return arg1;
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i();
                    i0 = i0 + 1;
                    i0 = -i0;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).e;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).n();
                    arg1 = ((api.java.util.Map) o0).put(arg1, arg2);
                    return arg1;
                case 4:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    i1 = ((api.java.util.List) o1).size();
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).e;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    i2 = i2 + -1;
                    o1 = ((api.java.util.List) o1).remove(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.k0$e.class);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).n();
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) o1).f();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) o1).getValue();
                    ((api.java.util.Map) o2).put(o3, o1);
                case 6:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    o2 = api.com.google.crypto.tink.shaded.protobuf.k0$e.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.k0$e) o2).$init(self, arg1, arg2);
                    ((api.java.util.List) o1).add(i0, o2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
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
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).g();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Comparable.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).f(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).s(i0);
                    return arg1;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    arg1 = ((api.java.util.Map) o0).remove(arg1);
                    return arg1;
            }
        }
    }

    /** s(I)Ljava/lang/Object; */
    public static Object s(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.k0) self).g();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    oA1 = ((api.java.util.List) o0).remove(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.crypto.tink.shaded.protobuf.k0$e.class);
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.k0$e) oA1).getValue();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).n();
                    o0 = ((api.java.util.SortedMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
                    o2 = api.com.google.crypto.tink.shaded.protobuf.k0$e.$allocate();
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.k0$e) o2).$init(self, o3);
                    ((api.java.util.List) o1).add(o2);
                    ((api.java.util.Iterator) o0).remove();
                case 2:
                    return oA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).i;
        i0 = ((api.java.util.List) o0).size();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.k0) self).j;
        i1 = ((api.java.util.Map) o1).size();
        i0 = i0 + i1;
        return i0;
    }
}
