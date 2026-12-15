package lowered.com.google.crypto.tink.shaded.protobuf;

/** MapFieldSchemaLite.java (com.google.crypto.tink.shaded.protobuf.N) */
public final class MapFieldSchemaLite {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** i(ILjava/lang/Object;Ljava/lang/Object;)I */
    public static int i(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.class);
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.MapEntryLite.class);
                    i0 = ((api.java.util.AbstractMap) arg2).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MapEntryLite) arg3).a(arg1, o2, o0);
                    i1 = i1 + i0;
                    block = 3; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** j(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/L; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.class);
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.class);
                    i0 = ((api.java.util.AbstractMap) arg2).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) arg1).h();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) arg1).k();
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) arg1).j(arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.MapFieldSchemaLite.j(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = arg1;
        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.class);
        ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) o0).i();
        return arg1;
    }

    /** c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/K$a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.MapEntryLite.class);
        ((api.com.google.crypto.tink.shaded.protobuf.MapEntryLite) arg1).c();
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** d(Ljava/lang/Object;)Ljava/util/Map; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.class);
        return arg1;
    }

    /** e(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.d();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) arg1).k();
        return arg1;
    }

    /** f(ILjava/lang/Object;Ljava/lang/Object;)I */
    public static int f(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.MapFieldSchemaLite.i(arg1, arg2, arg3);
        return arg1;
    }

    /** g(Ljava/lang/Object;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldLite) arg1).h();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** h(Ljava/lang/Object;)Ljava/util/Map; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.MapFieldLite.class);
        return arg1;
    }
}
