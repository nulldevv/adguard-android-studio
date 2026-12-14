package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.y$d */
public final class y$d {
    /** Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public Object e;
    public int i;
    /** Lcom/google/crypto/tink/shaded/protobuf/u0$b; */
    public Object j;
    public boolean k;
    public boolean l;

    /** a()Lcom/google/crypto/tink/shaded/protobuf/u0$b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).j;
        return o0;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/u0$c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).j;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.u0$b) o0).getJavaType();
        return o0;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.y$d.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).d(arg1);
        return iA1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/y$d;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).i;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) arg1).i;
        i0 = i0 - iA1;
        return i0;
    }

    /** e()Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).e;
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).i;
        return i0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/S$a;Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.y$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.y.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) arg1).v(arg2);
        return arg1;
    }

    /** isPacked()Z */
    public static int isPacked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).l;
        return i0;
    }

    /** isRepeated()Z */
    public static int isRepeated(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.y$d) self).k;
        return i0;
    }
}
