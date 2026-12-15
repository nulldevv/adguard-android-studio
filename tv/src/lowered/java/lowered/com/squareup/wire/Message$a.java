package lowered.com.squareup.wire;

/** Message.kt (com.squareup.wire.m$a) */
public abstract class Message$a {
    /** Lh8/e; */
    public transient Object a;
    /** Lh8/b; */
    public transient Object b;
    /** Lcom/squareup/wire/u; */
    public transient Object c;

    /** b()Lcom/squareup/wire/m; */
    public abstract Object b();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.h8.ByteString.l;
        ((api.com.squareup.wire.Message$a) self).unknownFieldsByteString = o0;
        return;
    }

    /** a(ILcom/squareup/wire/d;Ljava/lang/Object;)Lcom/squareup/wire/m$a; */
    public static Object a(Object self, int tag, Object fieldEncoding, Object value) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.Intrinsics.f(fieldEncoding, o0);
        ((api.com.squareup.wire.Message$a) self).e();
        fieldEncoding = ((api.com.squareup.wire.FieldEncoding) fieldEncoding).rawProtoAdapter();
        o0 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
        api.kotlin.jvm.internal.Intrinsics.d(fieldEncoding, o0);
        o0 = ((api.com.squareup.wire.Message$a) self).unknownFieldsWriter;
        api.kotlin.jvm.internal.Intrinsics.c(o0);
        ((api.com.squareup.wire.q) fieldEncoding).encodeWithTag(o0, tag, value);
        return self;
    }

    /** c()Lh8/e; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.Message$a) self).unknownFieldsBuffer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = ((api.h8.Buffer) o0).D0();
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsByteString = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsBuffer = o0;
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsWriter = o0;
                case 2:
                    o0 = ((api.com.squareup.wire.Message$a) self).unknownFieldsByteString;
                    return o0;
            }
        }
    }

    /** d()Lcom/squareup/wire/m$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h8.ByteString.l;
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsByteString = o0;
                    o0 = ((api.com.squareup.wire.Message$a) self).unknownFieldsBuffer;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.h8.Buffer) o0).f();
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsBuffer = o1;
                case 2:
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsWriter = o1;
                    return self;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.Message$a) self).unknownFieldsBuffer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.h8.Buffer.$allocate();
                    ((api.h8.Buffer) o0).$init();
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsBuffer = o0;
                    o0 = api.com.squareup.wire.ProtoWriter.$allocate();
                    o1 = ((api.com.squareup.wire.Message$a) self).unknownFieldsBuffer;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    ((api.com.squareup.wire.ProtoWriter) o0).$init(o1);
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsWriter = o0;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = ((api.com.squareup.wire.Message$a) self).unknownFieldsByteString;
                    ((api.com.squareup.wire.ProtoWriter) o0).a(o1);
                    o0 = api.h8.ByteString.l;
                    ((api.com.squareup.wire.Message$a) self).unknownFieldsByteString = o0;
                case 2:
                    return;
            }
        }
    }
}
