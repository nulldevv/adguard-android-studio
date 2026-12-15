package lowered.com.squareup.wire;

/** Message.kt (com.squareup.wire.m) */
public abstract class Message {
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
        o0 = api.com.squareup.wire.Message$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.Message$b) o0).$init(o1);
        api.com.squareup.wire.Message.Companion = o0;
        return;
    }

    /** <init>(Lcom/squareup/wire/q;LZ8/e;)V */
    public static void initialize(Object self, Object adapter, Object unknownFields) throws Throwable {
        Object o0 = null;
        o0 = "adapter";
        api.kotlin.jvm.internal.Intrinsics.g(adapter, o0);
        o0 = "unknownFields";
        api.kotlin.jvm.internal.Intrinsics.g(unknownFields, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.squareup.wire.Message) self).adapter = adapter;
        ((api.com.squareup.wire.Message) self).unknownFields = unknownFields;
        return;
    }

    /** adapter()Lcom/squareup/wire/q; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.Message) self).adapter;
        return o0;
    }

    /** encode(LZ8/c;)V */
    public static void encode(Object self, Object sink) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
        o0 = ((api.com.squareup.wire.Message) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.Intrinsics.e(self, o1);
        ((api.com.squareup.wire.q) o0).encode3(sink, self);
        return;
    }

    /** encode(Ljava/io/OutputStream;)V */
    public static void encode2(Object self, Object stream) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "stream";
        api.kotlin.jvm.internal.Intrinsics.g(stream, o0);
        o0 = ((api.com.squareup.wire.Message) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.Intrinsics.e(self, o1);
        ((api.com.squareup.wire.q) o0).encode4(stream, self);
        return;
    }

    /** encode()[B */
    public static Object encode3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.squareup.wire.Message) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.Intrinsics.e(self, o1);
        o0 = ((api.com.squareup.wire.q) o0).encode(self);
        return o0;
    }

    /** encodeByteString()LZ8/e; */
    public static Object encodeByteString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.squareup.wire.Message) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.Intrinsics.e(self, o1);
        o0 = ((api.com.squareup.wire.q) o0).encodeByteString(self);
        return o0;
    }

    /** getCachedSerializedSize$wire_runtime()I */
    public static int getCachedSerializedSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.squareup.wire.Message) self).cachedSerializedSize;
        return i0;
    }

    /** setCachedSerializedSize$wire_runtime(I)V */
    public static void setCachedSerializedSize(Object self, int arg1) throws Throwable {
        ((api.com.squareup.wire.Message) self).cachedSerializedSize = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.squareup.wire.Message) self).adapter;
        o1 = "null cannot be cast to non-null type M of com.squareup.wire.Message";
        api.kotlin.jvm.internal.Intrinsics.e(self, o1);
        o0 = ((api.com.squareup.wire.q) o0).$toString(self);
        return o0;
    }

    /** unknownFields()LZ8/e; */
    public static Object getUnknownFields(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.Message) self).unknownFields;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.Z8.ByteString.l;
                case 2:
                    return o0;
            }
        }
    }

    /** withoutUnknownFields()Lcom/squareup/wire/m; */
    public static Object withoutUnknownFields(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.Message) self).newBuilder();
        o0 = ((api.com.squareup.wire.Message$a) o0).d();
        o0 = ((api.com.squareup.wire.Message$a) o0).b();
        return o0;
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.squareup.wire.MessageSerializedForm.$allocate();
        o1 = ((api.com.squareup.wire.Message) self).encode();
        o2 = ((api.java.lang.Object) self).$getClass();
        o3 = "null cannot be cast to non-null type java.lang.Class<M of com.squareup.wire.Message>";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        ((api.com.squareup.wire.MessageSerializedForm) o0).$init(o1, o2);
        return o0;
    }
}
