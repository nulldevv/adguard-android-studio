package lowered.k8;

/** RopeByteString.java (k8.u$c) */
public final class RopeByteString$c {
    /** Ljava/util/Stack; */
    public Object e;
    /** Lk8/p; */
    public Object i;

    /** <init>(Lk8/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) o0).$init();
        ((api.k8.RopeByteString$c) self).e = o0;
        arg1 = ((api.k8.RopeByteString$c) self).a(arg1);
        ((api.k8.RopeByteString$c) self).i = arg1;
        return;
    }

    /** <init>(Lk8/d;Lk8/u$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.k8.RopeByteString$c) self).$init(arg1);
        return;
    }

    /** a(Lk8/d;)Lk8/p; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.k8.RopeByteString ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.k8.RopeByteString.class);
                    o0 = ((api.k8.RopeByteString$c) self).e;
                    ((api.java.util.Stack) o0).push(arg1);
                    arg1 = api.k8.RopeByteString.B(arg1);
                    block = 0; continue;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.k8.LiteralByteString.class);
                    return arg1;
            }
        }
    }

    /** b()Lk8/p; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.RopeByteString$c) self).e;
                    i0 = ((api.java.util.AbstractCollection) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.k8.RopeByteString$c) self).e;
                    o0 = ((api.java.util.Stack) o0).pop();
                    o0 = bridge.Runtime.cast(o0, api.k8.RopeByteString.class);
                    o0 = api.k8.RopeByteString.C(o0);
                    o0 = ((api.k8.RopeByteString$c) self).a(o0);
                    i1 = ((api.k8.ByteString) o0).isEmpty();
                    if (i1 != 0) { block = 0; continue; }
                case 3:
                    return o0;
            }
        }
    }

    /** c()Lk8/p; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.RopeByteString$c) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.k8.RopeByteString$c) self).b();
                    ((api.k8.RopeByteString$c) self).i = o1;
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k8.RopeByteString$c) self).i;
                    if (o0 == null) { block = 2; continue; }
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

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k8.RopeByteString$c) self).c();
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }
}
