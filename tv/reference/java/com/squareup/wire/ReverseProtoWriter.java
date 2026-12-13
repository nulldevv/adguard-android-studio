package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p328h8.Buffer;
import p328h8.BufferedSink;
import p328h8.ByteString2;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.squareup.wire.w, reason: use source file name */
/* JADX INFO: compiled from: ReverseProtoWriter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000e\u0018\u0000 !2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u001cJ\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010 J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u00108\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u00106\u001a\u0004\b0\u00107R\u001b\u0010:\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b3\u00109R\u0011\u0010<\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b,\u0010;¨\u0006="}, m19802d2 = {"Lcom/squareup/wire/w;", "", "<init>", "()V", "Lh8/c;", "sink", "Lm6/E;", "n", "(Lh8/c;)V", "Lkotlin/Function1;", "Lcom/squareup/wire/u;", "block", "j", "(Lkotlin/jvm/functions/Function1;)V", "Lh8/e;", "value", "g", "(Lh8/e;)V", "", "l", "(Ljava/lang/String;)V", "", "fieldNumber", "Lcom/squareup/wire/d;", "fieldEncoding", "m", "(ILcom/squareup/wire/d;)V", "k", "(I)V", "o", "", "p", "(J)V", "h", IntegerTokenConverter.CONVERTER_KEY, "minByteCount", "f", "b", "Lh8/b;", "a", "Lh8/b;", "tail", "head", "Lh8/b$a;", "c", "Lh8/b$a;", "cursor", "", DateTokenConverter.CONVERTER_KEY, "[B", "array", "e", "I", "arrayLimit", "Lm6/g;", "()Lh8/b;", "forwardBuffer", "()Lcom/squareup/wire/u;", "forwardWriter", "()I", "byteCount", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ReverseProtoWriter {

    /* JADX INFO: renamed from: i */
    public static final byte[] f12047i = new byte[0];

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Buffer tail = new Buffer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Buffer head = new Buffer();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Buffer.a cursor = new Buffer.a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public byte[] array = f12047i;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int arrayLimit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy5 forwardBuffer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy5 forwardWriter;

    /* JADX INFO: renamed from: com.squareup.wire.w$b */
    /* JADX INFO: compiled from: ReverseProtoWriter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lh8/b;", "a", "()Lh8/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Buffer> {

        /* JADX INFO: renamed from: e */
        public static final b f12055e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Buffer invoke() {
            return new Buffer();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.w$c */
    /* JADX INFO: compiled from: ReverseProtoWriter.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/squareup/wire/u;", "a", "()Lcom/squareup/wire/u;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<ProtoWriter> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ProtoWriter invoke() {
            return new ProtoWriter(ReverseProtoWriter.this.m14234d());
        }
    }

    public ReverseProtoWriter() {
        Lazy7 lazy7 = Lazy7.NONE;
        this.forwardBuffer = LazyJVM.m21606b(lazy7, b.f12055e);
        this.forwardWriter = LazyJVM.m21606b(lazy7, new c());
    }

    /* JADX INFO: renamed from: b */
    public final void m14232b() {
        byte[] bArr = this.array;
        byte[] bArr2 = f12047i;
        if (bArr == bArr2) {
            return;
        }
        this.cursor.close();
        this.head.skip(this.arrayLimit);
        this.head.mo15389C(this.tail);
        Buffer buffer = this.tail;
        this.tail = this.head;
        this.head = buffer;
        this.array = bArr2;
        this.arrayLimit = 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m14233c() {
        return ((int) this.tail.getSize()) + (this.array.length - this.arrayLimit);
    }

    /* JADX INFO: renamed from: d */
    public final Buffer m14234d() {
        return (Buffer) this.forwardBuffer.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final ProtoWriter m14235e() {
        return (ProtoWriter) this.forwardWriter.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final void m14236f(int minByteCount) {
        if (this.arrayLimit >= minByteCount) {
            return;
        }
        m14232b();
        this.head.m15436s0(this.cursor);
        this.cursor.m15442f(minByteCount);
        Buffer.a aVar = this.cursor;
        if (aVar.androidx.constraintlayout.core.motion.utils.TypedValues.Cycle.S_WAVE_OFFSET java.lang.String == 0) {
            int i9 = aVar.end;
            byte[] bArr = aVar.data;
            Intrinsics.m19856c(bArr);
            if (i9 == bArr.length) {
                byte[] bArr2 = this.cursor.data;
                Intrinsics.m19856c(bArr2);
                this.array = bArr2;
                this.arrayLimit = this.cursor.end;
                return;
            }
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* JADX INFO: renamed from: g */
    public final void m14237g(ByteString2 value) {
        Intrinsics.m19859f(value, "value");
        int iM15459u = value.m15459u();
        while (iM15459u != 0) {
            m14236f(1);
            int iMin = Math.min(this.arrayLimit, iM15459u);
            int i9 = this.arrayLimit - iMin;
            this.arrayLimit = i9;
            iM15459u -= iMin;
            value.mo15446e(iM15459u, this.array, i9, iMin);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m14238h(int value) {
        m14236f(4);
        int i9 = this.arrayLimit;
        int i10 = i9 - 4;
        this.arrayLimit = i10;
        byte[] bArr = this.array;
        bArr[i10] = (byte) (value & 255);
        bArr[i9 - 3] = (byte) ((value >>> 8) & 255);
        bArr[i9 - 2] = (byte) ((value >>> 16) & 255);
        bArr[i9 - 1] = (byte) ((value >>> 24) & 255);
    }

    /* JADX INFO: renamed from: i */
    public final void m14239i(long value) {
        m14236f(8);
        int i9 = this.arrayLimit;
        int i10 = i9 - 8;
        this.arrayLimit = i10;
        byte[] bArr = this.array;
        bArr[i10] = (byte) (value & 255);
        bArr[i9 - 7] = (byte) ((value >>> 8) & 255);
        bArr[i9 - 6] = (byte) ((value >>> 16) & 255);
        bArr[i9 - 5] = (byte) ((value >>> 24) & 255);
        bArr[i9 - 4] = (byte) ((value >>> 32) & 255);
        bArr[i9 - 3] = (byte) ((value >>> 40) & 255);
        bArr[i9 - 2] = (byte) ((value >>> 48) & 255);
        bArr[i9 - 1] = (byte) ((value >>> 56) & 255);
    }

    /* JADX INFO: renamed from: j */
    public final void m14240j(Function1<? super ProtoWriter, Unit> block) {
        Intrinsics.m19859f(block, "block");
        block.invoke(m14235e());
        m14237g(m14234d().m15390D0());
    }

    /* JADX INFO: renamed from: k */
    public final void m14241k(int value) {
        if (value >= 0) {
            m14245o(value);
        } else {
            m14246p(value);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m14242l(String value) {
        Intrinsics.m19859f(value, "value");
        int length = value.length() - 1;
        while (length >= 0) {
            int i9 = length - 1;
            char cCharAt = value.charAt(length);
            if (cCharAt < 128) {
                m14236f(1);
                int i10 = this.arrayLimit;
                byte[] bArr = this.array;
                int i11 = i10 - 1;
                bArr[i11] = (byte) cCharAt;
                int iMax = Math.max(-1, i9 - i11);
                int i12 = i11;
                length = i9;
                while (length > iMax) {
                    char cCharAt2 = value.charAt(length);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    length--;
                    i12--;
                    bArr[i12] = (byte) cCharAt2;
                }
                this.arrayLimit = i12;
            } else {
                if (cCharAt < 2048) {
                    m14236f(2);
                    byte[] bArr2 = this.array;
                    int i13 = this.arrayLimit;
                    bArr2[i13 - 1] = (byte) (128 | (cCharAt & '?'));
                    int i14 = i13 - 2;
                    this.arrayLimit = i14;
                    bArr2[i14] = (byte) ((cCharAt >> 6) | 192);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    m14236f(3);
                    byte[] bArr3 = this.array;
                    int i15 = this.arrayLimit;
                    bArr3[i15 - 1] = (byte) ((cCharAt & '?') | 128);
                    bArr3[i15 - 2] = (byte) (128 | (63 & (cCharAt >> 6)));
                    int i16 = i15 - 3;
                    this.arrayLimit = i16;
                    bArr3[i16] = (byte) ((cCharAt >> '\f') | 224);
                } else {
                    char cCharAt3 = i9 >= 0 ? value.charAt(i9) : (char) 65535;
                    if (cCharAt3 > 56319 || 56320 > cCharAt || cCharAt >= 57344) {
                        m14236f(1);
                        byte[] bArr4 = this.array;
                        int i17 = this.arrayLimit - 1;
                        this.arrayLimit = i17;
                        bArr4[i17] = 63;
                    } else {
                        length -= 2;
                        int i18 = (((cCharAt3 & 1023) << 10) | (cCharAt & 1023)) + 65536;
                        m14236f(4);
                        byte[] bArr5 = this.array;
                        int i19 = this.arrayLimit;
                        bArr5[i19 - 1] = (byte) ((i18 & 63) | 128);
                        bArr5[i19 - 2] = (byte) (((i18 >> 6) & 63) | 128);
                        bArr5[i19 - 3] = (byte) (128 | (63 & (i18 >> 12)));
                        int i20 = i19 - 4;
                        this.arrayLimit = i20;
                        bArr5[i20] = (byte) ((i18 >> 18) | 240);
                    }
                }
                length = i9;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m14243m(int fieldNumber, FieldEncoding fieldEncoding) {
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        m14245o(ProtoWriter.INSTANCE.m14219f(fieldNumber, fieldEncoding));
    }

    /* JADX INFO: renamed from: n */
    public final void m14244n(BufferedSink sink) {
        Intrinsics.m19859f(sink, "sink");
        m14232b();
        sink.mo15389C(this.tail);
    }

    /* JADX INFO: renamed from: o */
    public final void m14245o(int value) {
        int iM14221h = ProtoWriter.INSTANCE.m14221h(value);
        m14236f(iM14221h);
        int i9 = this.arrayLimit - iM14221h;
        this.arrayLimit = i9;
        while ((value & (-128)) != 0) {
            this.array[i9] = (byte) ((value & 127) | 128);
            value >>>= 7;
            i9++;
        }
        this.array[i9] = (byte) value;
    }

    /* JADX INFO: renamed from: p */
    public final void m14246p(long value) {
        int iM14222i = ProtoWriter.INSTANCE.m14222i(value);
        m14236f(iM14222i);
        int i9 = this.arrayLimit - iM14222i;
        this.arrayLimit = i9;
        while (((-128) & value) != 0) {
            this.array[i9] = (byte) ((127 & value) | 128);
            value >>>= 7;
            i9++;
        }
        this.array[i9] = (byte) value;
    }
}
