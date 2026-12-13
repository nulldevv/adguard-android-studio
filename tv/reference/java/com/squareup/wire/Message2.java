package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.squareup.wire.Message2;
import com.squareup.wire.Message2.a;
import java.io.OutputStream;
import java.io.Serializable;
import p328h8.Buffer;
import p328h8.BufferedSink;
import p328h8.ByteString2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.squareup.wire.m, reason: use source file name */
/* JADX INFO: compiled from: Message.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b&\u0018\u0000 ,*\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000*\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u00020\u0004:\u0002-.B\u001f\b\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00028\u0001H&¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u0018\u001a\u00020\u001a¢\u0006\u0004\b\u0018\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u0018\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\u0006\u0010\"R\u0017\u0010\b\u001a\u00020\u00078G¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b\b\u0010\u001dR\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020$8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b+\u0010&¨\u0006/"}, m19802d2 = {"Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "Ljava/io/Serializable;", "Lcom/squareup/wire/q;", "adapter", "Lh8/e;", "unknownFields", "<init>", "(Lcom/squareup/wire/q;Lh8/e;)V", "newBuilder", "()Lcom/squareup/wire/m$a;", "withoutUnknownFields", "()Lcom/squareup/wire/m;", "", "toString", "()Ljava/lang/String;", "", "writeReplace", "()Ljava/lang/Object;", "Lh8/c;", "sink", "Lm6/E;", "encode", "(Lh8/c;)V", "", "()[B", "encodeByteString", "()Lh8/e;", "Ljava/io/OutputStream;", "stream", "(Ljava/io/OutputStream;)V", "Lcom/squareup/wire/q;", "()Lcom/squareup/wire/q;", "Lh8/e;", "", "cachedSerializedSize", "I", "getCachedSerializedSize$wire_runtime", "()I", "setCachedSerializedSize$wire_runtime", "(I)V", "hashCode", "Companion", "a", "b", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class Message2<M extends Message2<M, B>, B extends a<M, B>> implements Serializable {
    private static final long serialVersionUID = 0;
    private final transient AbstractC5259q<M> adapter;
    private transient int cachedSerializedSize;
    protected transient int hashCode;
    private final transient ByteString2 unknownFields;

    /* JADX INFO: renamed from: com.squareup.wire.m$a */
    /* JADX INFO: compiled from: Message.kt */
    @Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0014\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0001*\u0014\b\u0003\u0010\u0003*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u00020\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0006R\"\u0010\u001b\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010)\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, m19802d2 = {"Lcom/squareup/wire/m$a;", "Lcom/squareup/wire/m;", "M", "B", "", "<init>", "()V", "", "tag", "Lcom/squareup/wire/d;", "fieldEncoding", "value", "a", "(ILcom/squareup/wire/d;Ljava/lang/Object;)Lcom/squareup/wire/m$a;", DateTokenConverter.CONVERTER_KEY, "()Lcom/squareup/wire/m$a;", "Lh8/e;", "c", "()Lh8/e;", "b", "()Lcom/squareup/wire/m;", "Lm6/E;", "e", "Lh8/e;", "getUnknownFieldsByteString$wire_runtime", "setUnknownFieldsByteString$wire_runtime", "(Lh8/e;)V", "unknownFieldsByteString", "Lh8/b;", "Lh8/b;", "getUnknownFieldsBuffer$wire_runtime", "()Lh8/b;", "setUnknownFieldsBuffer$wire_runtime", "(Lh8/b;)V", "unknownFieldsBuffer", "Lcom/squareup/wire/u;", "Lcom/squareup/wire/u;", "getUnknownFieldsWriter$wire_runtime", "()Lcom/squareup/wire/u;", "setUnknownFieldsWriter$wire_runtime", "(Lcom/squareup/wire/u;)V", "unknownFieldsWriter", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a<M extends Message2<M, B>, B extends a<M, B>> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public transient ByteString2 unknownFieldsByteString = ByteString2.f13770l;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public transient Buffer unknownFieldsBuffer;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public transient ProtoWriter unknownFieldsWriter;

        /* JADX INFO: renamed from: a */
        public final a<M, B> m14039a(int tag, FieldEncoding fieldEncoding, Object value) {
            Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
            m14042e();
            AbstractC5259q<?> abstractC5259qRawProtoAdapter = fieldEncoding.rawProtoAdapter();
            Intrinsics.m19857d(abstractC5259qRawProtoAdapter, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
            ProtoWriter protoWriter = this.unknownFieldsWriter;
            Intrinsics.m19856c(protoWriter);
            abstractC5259qRawProtoAdapter.encodeWithTag(protoWriter, tag, value);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public abstract M mo14007b();

        /* JADX INFO: renamed from: c */
        public final ByteString2 m14040c() {
            Buffer buffer = this.unknownFieldsBuffer;
            if (buffer != null) {
                Intrinsics.m19856c(buffer);
                this.unknownFieldsByteString = buffer.m15390D0();
                this.unknownFieldsBuffer = null;
                this.unknownFieldsWriter = null;
            }
            return this.unknownFieldsByteString;
        }

        /* JADX INFO: renamed from: d */
        public final a<M, B> m14041d() {
            this.unknownFieldsByteString = ByteString2.f13770l;
            Buffer buffer = this.unknownFieldsBuffer;
            if (buffer != null) {
                Intrinsics.m19856c(buffer);
                buffer.m15424f();
                this.unknownFieldsBuffer = null;
            }
            this.unknownFieldsWriter = null;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final void m14042e() {
            if (this.unknownFieldsBuffer == null) {
                this.unknownFieldsBuffer = new Buffer();
                Buffer buffer = this.unknownFieldsBuffer;
                Intrinsics.m19856c(buffer);
                ProtoWriter protoWriter = new ProtoWriter(buffer);
                this.unknownFieldsWriter = protoWriter;
                Intrinsics.m19856c(protoWriter);
                protoWriter.m14206a(this.unknownFieldsByteString);
                this.unknownFieldsByteString = ByteString2.f13770l;
            }
        }
    }

    public Message2(AbstractC5259q<M> adapter, ByteString2 unknownFields) {
        Intrinsics.m19859f(adapter, "adapter");
        Intrinsics.m19859f(unknownFields, "unknownFields");
        this.adapter = adapter;
        this.unknownFields = unknownFields;
    }

    public final AbstractC5259q<M> adapter() {
        return this.adapter;
    }

    public final void encode(BufferedSink sink) {
        Intrinsics.m19859f(sink, "sink");
        AbstractC5259q<M> abstractC5259q = this.adapter;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type M of com.squareup.wire.Message");
        abstractC5259q.encode(sink, this);
    }

    public final ByteString2 encodeByteString() {
        AbstractC5259q<M> abstractC5259q = this.adapter;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type M of com.squareup.wire.Message");
        return abstractC5259q.encodeByteString(this);
    }

    /* JADX INFO: renamed from: getCachedSerializedSize$wire_runtime, reason: from getter */
    public final int getCachedSerializedSize() {
        return this.cachedSerializedSize;
    }

    public abstract B newBuilder();

    public final void setCachedSerializedSize$wire_runtime(int i9) {
        this.cachedSerializedSize = i9;
    }

    public String toString() {
        AbstractC5259q<M> abstractC5259q = this.adapter;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type M of com.squareup.wire.Message");
        return abstractC5259q.toString(this);
    }

    public final ByteString2 unknownFields() {
        ByteString2 byteString2 = this.unknownFields;
        return byteString2 == null ? ByteString2.f13770l : byteString2;
    }

    public final M withoutUnknownFields() {
        return (M) newBuilder().m14041d().mo14007b();
    }

    public final Object writeReplace() {
        byte[] bArrEncode = encode();
        Class<?> cls = getClass();
        Intrinsics.m19857d(cls, "null cannot be cast to non-null type java.lang.Class<M of com.squareup.wire.Message>");
        return new MessageSerializedForm(bArrEncode, cls);
    }

    public final byte[] encode() {
        AbstractC5259q<M> abstractC5259q = this.adapter;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type M of com.squareup.wire.Message");
        return abstractC5259q.encode(this);
    }

    public final void encode(OutputStream stream) {
        Intrinsics.m19859f(stream, "stream");
        AbstractC5259q<M> abstractC5259q = this.adapter;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type M of com.squareup.wire.Message");
        abstractC5259q.encode(stream, this);
    }
}
