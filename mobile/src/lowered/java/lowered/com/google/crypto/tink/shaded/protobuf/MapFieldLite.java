package lowered.com.google.crypto.tink.shaded.protobuf;

/** MapFieldLite.java (com.google.crypto.tink.shaded.protobuf.L) */
public final class MapFieldLite {
    /** Lcom/google/crypto/tink/shaded/protobuf/L; */
    public static Object i;
    public boolean e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.i = o0;
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) o0).i();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.util.LinkedHashMap) self).$init();
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e = i0;
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.java.util.LinkedHashMap) self).$init(arg1);
        iA1 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e = iA1;
        return;
    }

    /** a(Ljava/util/Map;)I */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.b(o2);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.b(o1);
                    i1 = i1 ^ i2;
                    i0 = i0 + i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** b(Ljava/lang/Object;)I */
    public static int b(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Internal.d(arg1);
                    return iA0;
                case 2:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.Internal$c ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.java.lang.Object) arg1).$hashCode();
                    return iA0;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/util/Map;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    api.com.google.crypto.tink.shaded.protobuf.Internal.a(o1);
                    o1 = ((api.java.util.Map) arg1).get(o1);
                    api.com.google.crypto.tink.shaded.protobuf.Internal.a(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/L; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.i;
        return o0;
    }

    /** f(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg2 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    iA0 = api.java.util.Arrays.$equals$4(arg1, arg2);
                    return iA0;
                case 3:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    return iA0;
            }
        }
    }

    /** g(Ljava/util/Map;Ljava/util/Map;)Z */
    public static int g(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.java.util.Map) arg1).size();
                    i2 = ((api.java.util.Map) arg2).size();
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.util.Map) arg2).containsKey(o2);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    i1 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.f(o2, o1);
                    if (i1 != 0) { block = 5; continue; }
                case 9:
                    return i3;
                case 10:
                    return i0;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e();
        ((api.java.util.LinkedHashMap) self).$parent$clear();
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).h();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** entrySet()Ljava/util/Set; */
    public static Object entrySet(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractMap) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptySet();
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.util.LinkedHashMap) self).$parent$entrySet();
                case 3:
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.g(self, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.a(self);
        return i0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e = i0;
        return;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/L;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e();
                    i0 = ((api.java.util.AbstractMap) arg1).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).putAll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** k()Lcom/google/crypto/tink/shaded/protobuf/L; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractMap) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) o0).$init();
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) o0).$init(self);
                case 3:
                    return o0;
            }
        }
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e();
        api.com.google.crypto.tink.shaded.protobuf.Internal.a(arg1);
        api.com.google.crypto.tink.shaded.protobuf.Internal.a(arg2);
        arg1 = ((api.java.util.AbstractMap) self).$parent$put(arg1, arg2);
        return arg1;
    }

    /** putAll(Ljava/util/Map;)V */
    public static void putAll(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e();
        api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.c(arg1);
        ((api.java.util.AbstractMap) self).$parent$putAll(arg1);
        return;
    }

    /** remove(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) self).e();
        arg1 = ((api.java.util.AbstractMap) self).$parent$remove(arg1);
        return arg1;
    }
}
