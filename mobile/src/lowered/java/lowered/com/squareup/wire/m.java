package lowered.com.squareup.wire;

/** com.squareup.wire.m */
public abstract class m {
    /** Lcom/squareup/wire/m$b; */
    public static Object Companion;
    public static long serialVersionUID;
    /** Lcom/squareup/wire/q; */
    public transient Object adapter;
    public transient int cachedSerializedSize;
    public transient int $hashCode;
    /** LZ8/e; */
    public transient Object unknownFields;

    /** newBuilder()Lcom/squareup/wire/m$a; */
    public abstract Object newBuilder();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.squareup.wire.m$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.m$b) o0).$init(o1);
        api.com.squareup.wire.m.Companion = o0;
        return;
    }

    /** <init>(Lcom/squareup/wire/q;LZ8/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "adapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "unknownFields";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.squareup.wire.m) self).adapter = arg1;
        ((api.com.squareup.wire.m) self).unknownFields = arg2;
        return;
    }

    /** adapter()Lcom/squareup/wire/q; */
    public static Object adapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.m) self).adapter;
        return o0;
    }

    /** encode(LZ8/c;)V */
    public static void encode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.squareup.wire.m) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.p.e(self, o1);
        ((api.com.squareup.wire.q) o0).encode$3(arg1, self);
        return;
    }

    /** encode(Ljava/io/OutputStream;)V */
    public static void encode$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "stream";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.squareup.wire.m) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.p.e(self, o1);
        ((api.com.squareup.wire.q) o0).encode$4(arg1, self);
        return;
    }

    /** encode()[B */
    public static Object encode$3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.squareup.wire.m) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.p.e(self, o1);
        o0 = ((api.com.squareup.wire.q) o0).encode(self);
        return o0;
    }

    /** encodeByteString()LZ8/e; */
    public static Object encodeByteString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.squareup.wire.m) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.p.e(self, o1);
        o0 = ((api.com.squareup.wire.q) o0).encodeByteString(self);
        return o0;
    }

    /** getCachedSerializedSize$wire_runtime()I */
    public static int getCachedSerializedSize$wire_runtime(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.squareup.wire.m) self).cachedSerializedSize;
        return i0;
    }

    /** setCachedSerializedSize$wire_runtime(I)V */
    public static void setCachedSerializedSize$wire_runtime(Object self, int arg1) throws Throwable {
        ((api.com.squareup.wire.m) self).cachedSerializedSize = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.squareup.wire.m) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.p.e(self, o1);
        o0 = ((api.com.squareup.wire.q) o0).$toString(self);
        return o0;
    }

    /** unknownFields()LZ8/e; */
    public static Object unknownFields(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.m) self).unknownFields;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.Z8.e.l;
                case 2:
                    return o0;
            }
        }
    }

    /** withoutUnknownFields()Lcom/squareup/wire/m; */
    public static Object withoutUnknownFields(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.m) self).newBuilder();
        o0 = ((api.com.squareup.wire.m$a) o0).d();
        o0 = ((api.com.squareup.wire.m$a) o0).b();
        return o0;
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.squareup.wire.n.$allocate();
        o1 = ((api.com.squareup.wire.m) self).encode();
        o2 = ((api.java.lang.Object) self).$getClass();
        o3 = "null cannot be cast to non-null type java.lang.Class<M of com.squareup.wire.Message>";
        api.kotlin.jvm.internal.p.e(o2, o3);
        ((api.com.squareup.wire.n) o0).$init(o1, o2);
        return o0;
    }
}
