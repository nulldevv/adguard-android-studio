package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p259Z8.Buffer;
import p259Z8.BufferedSink;
import p259Z8.ByteString;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.squareup.wire.w, reason: use source file name */
/* JADX INFO: compiled from: ReverseProtoWriter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000e\u0018\u0000 !2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u001cJ\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010 J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u00108\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u00106\u001a\u0004\b0\u00107R\u001b\u0010:\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b3\u00109R\u0011\u0010<\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b,\u0010;¨\u0006="}, m34209d2 = {"Lcom/squareup/wire/w;", "", "<init>", "()V", "LZ8/c;", "sink", "Le7/E;", "n", "(LZ8/c;)V", "Lkotlin/Function1;", "Lcom/squareup/wire/u;", "block", "j", "(Lkotlin/jvm/functions/Function1;)V", "LZ8/e;", "value", "g", "(LZ8/e;)V", "", "l", "(Ljava/lang/String;)V", "", "fieldNumber", "Lcom/squareup/wire/d;", "fieldEncoding", "m", "(ILcom/squareup/wire/d;)V", "k", "(I)V", "o", "", "p", "(J)V", "h", IntegerTokenConverter.CONVERTER_KEY, "minByteCount", "f", "b", "LZ8/b;", "a", "LZ8/b;", "tail", "head", "LZ8/b$a;", "c", "LZ8/b$a;", "cursor", "", DateTokenConverter.CONVERTER_KEY, "[B", "array", "e", "I", "arrayLimit", "Le7/g;", "()LZ8/b;", "forwardBuffer", "()Lcom/squareup/wire/u;", "forwardWriter", "()I", "byteCount", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ReverseProtoWriter {

    /* JADX INFO: renamed from: i */
    public static final byte[] f26550i = new byte[0];

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Buffer tail = new Buffer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Buffer head = new Buffer();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Buffer.a cursor = new Buffer.a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public byte[] array = f26550i;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int arrayLimit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy5 forwardBuffer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy5 forwardWriter;

    /* JADX INFO: renamed from: com.squareup.wire.w$b */
    /* JADX INFO: compiled from: ReverseProtoWriter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LZ8/b;", "a", "()LZ8/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Buffer> {

        /* JADX INFO: renamed from: e */
        public static final b f26558e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Buffer invoke() {
            return new Buffer();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.w$c */
    /* JADX INFO: compiled from: ReverseProtoWriter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/squareup/wire/u;", "a", "()Lcom/squareup/wire/u;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<ProtoWriter> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ProtoWriter invoke() {
            return new ProtoWriter(ReverseProtoWriter.this.m26309d());
        }
    }

    public ReverseProtoWriter() {
        Lazy7 lazy7 = Lazy7.NONE;
        this.forwardBuffer = LazyJVM.m27661a(lazy7, b.f26558e);
        this.forwardWriter = LazyJVM.m27661a(lazy7, new c());
    }

    /* JADX INFO: renamed from: b */
    public final void m26307b() {
        byte[] bArr = this.array;
        byte[] bArr2 = f26550i;
        if (bArr == bArr2) {
            return;
        }
        this.cursor.close();
        this.head.skip(this.arrayLimit);
        this.head.mo14106A0(this.tail);
        Buffer buffer = this.tail;
        this.tail = this.head;
        this.head = buffer;
        this.array = bArr2;
        this.arrayLimit = 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m26308c() {
        return ((int) this.tail.getSize()) + (this.array.length - this.arrayLimit);
    }

    /* JADX INFO: renamed from: d */
    public final Buffer m26309d() {
        return (Buffer) this.forwardBuffer.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final ProtoWriter m26310e() {
        return (ProtoWriter) this.forwardWriter.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final void m26311f(int minByteCount) {
        if (this.arrayLimit >= minByteCount) {
            return;
        }
        m26307b();
        this.head.m14154s0(this.cursor);
        this.cursor.m14162f(minByteCount);
        Buffer.a aVar = this.cursor;
        if (aVar.androidx.constraintlayout.core.motion.utils.TypedValues.Cycle.S_WAVE_OFFSET java.lang.String == 0) {
            int i10 = aVar.end;
            byte[] bArr = aVar.data;
            Intrinsics3.m34264d(bArr);
            if (i10 == bArr.length) {
                byte[] bArr2 = this.cursor.data;
                Intrinsics3.m34264d(bArr2);
                this.array = bArr2;
                this.arrayLimit = this.cursor.end;
                return;
            }
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* JADX INFO: renamed from: g */
    public final void m26312g(ByteString value) {
        Intrinsics3.m34267g(value, "value");
        int iM14179u = value.m14179u();
        while (iM14179u != 0) {
            m26311f(1);
            int iMin = Math.min(this.arrayLimit, iM14179u);
            int i10 = this.arrayLimit - iMin;
            this.arrayLimit = i10;
            iM14179u -= iMin;
            value.mo14166d(iM14179u, this.array, i10, iMin);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m26313h(int value) {
        m26311f(4);
        int i10 = this.arrayLimit;
        int i11 = i10 - 4;
        this.arrayLimit = i11;
        byte[] bArr = this.array;
        bArr[i11] = (byte) (value & 255);
        bArr[i10 - 3] = (byte) ((value >>> 8) & 255);
        bArr[i10 - 2] = (byte) ((value >>> 16) & 255);
        bArr[i10 - 1] = (byte) ((value >>> 24) & 255);
    }

    /* JADX INFO: renamed from: i */
    public final void m26314i(long value) {
        m26311f(8);
        int i10 = this.arrayLimit;
        int i11 = i10 - 8;
        this.arrayLimit = i11;
        byte[] bArr = this.array;
        bArr[i11] = (byte) (value & 255);
        bArr[i10 - 7] = (byte) ((value >>> 8) & 255);
        bArr[i10 - 6] = (byte) ((value >>> 16) & 255);
        bArr[i10 - 5] = (byte) ((value >>> 24) & 255);
        bArr[i10 - 4] = (byte) ((value >>> 32) & 255);
        bArr[i10 - 3] = (byte) ((value >>> 40) & 255);
        bArr[i10 - 2] = (byte) ((value >>> 48) & 255);
        bArr[i10 - 1] = (byte) ((value >>> 56) & 255);
    }

    /* JADX INFO: renamed from: j */
    public final void m26315j(Function1<? super ProtoWriter, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        block.invoke(m26310e());
        m26312g(m26309d().m14115I0());
    }

    /* JADX INFO: renamed from: k */
    public final void m26316k(int value) {
        if (value >= 0) {
            m26320o(value);
        } else {
            m26321p(value);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m26317l(String value) {
        Intrinsics3.m34267g(value, "value");
        int length = value.length() - 1;
        while (length >= 0) {
            int i10 = length - 1;
            char cCharAt = value.charAt(length);
            if (cCharAt < 128) {
                m26311f(1);
                int i11 = this.arrayLimit;
                byte[] bArr = this.array;
                int i12 = i11 - 1;
                bArr[i12] = (byte) cCharAt;
                int iMax = Math.max(-1, i10 - i12);
                int i13 = i12;
                length = i10;
                while (length > iMax) {
                    char cCharAt2 = value.charAt(length);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    length--;
                    i13--;
                    bArr[i13] = (byte) cCharAt2;
                }
                this.arrayLimit = i13;
            } else {
                if (cCharAt < 2048) {
                    m26311f(2);
                    byte[] bArr2 = this.array;
                    int i14 = this.arrayLimit;
                    bArr2[i14 - 1] = (byte) (128 | (cCharAt & '?'));
                    int i15 = i14 - 2;
                    this.arrayLimit = i15;
                    bArr2[i15] = (byte) ((cCharAt >> 6) | 192);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    m26311f(3);
                    byte[] bArr3 = this.array;
                    int i16 = this.arrayLimit;
                    bArr3[i16 - 1] = (byte) ((cCharAt & '?') | 128);
                    bArr3[i16 - 2] = (byte) (128 | (63 & (cCharAt >> 6)));
                    int i17 = i16 - 3;
                    this.arrayLimit = i17;
                    bArr3[i17] = (byte) ((cCharAt >> '\f') | 224);
                } else {
                    char cCharAt3 = i10 >= 0 ? value.charAt(i10) : (char) 65535;
                    if (cCharAt3 > 56319 || 56320 > cCharAt || cCharAt >= 57344) {
                        m26311f(1);
                        byte[] bArr4 = this.array;
                        int i18 = this.arrayLimit - 1;
                        this.arrayLimit = i18;
                        bArr4[i18] = 63;
                    } else {
                        length -= 2;
                        int i19 = (((cCharAt3 & 1023) << 10) | (cCharAt & 1023)) + 65536;
                        m26311f(4);
                        byte[] bArr5 = this.array;
                        int i20 = this.arrayLimit;
                        bArr5[i20 - 1] = (byte) ((i19 & 63) | 128);
                        bArr5[i20 - 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr5[i20 - 3] = (byte) (128 | (63 & (i19 >> 12)));
                        int i21 = i20 - 4;
                        this.arrayLimit = i21;
                        bArr5[i21] = (byte) ((i19 >> 18) | 240);
                    }
                }
                length = i10;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m26318m(int fieldNumber, FieldEncoding fieldEncoding) {
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        m26320o(ProtoWriter.INSTANCE.m26294f(fieldNumber, fieldEncoding));
    }

    /* JADX INFO: renamed from: n */
    public final void m26319n(BufferedSink sink) {
        Intrinsics3.m34267g(sink, "sink");
        m26307b();
        sink.mo14106A0(this.tail);
    }

    /* JADX INFO: renamed from: o */
    public final void m26320o(int value) {
        int iM26296h = ProtoWriter.INSTANCE.m26296h(value);
        m26311f(iM26296h);
        int i10 = this.arrayLimit - iM26296h;
        this.arrayLimit = i10;
        while ((value & (-128)) != 0) {
            this.array[i10] = (byte) ((value & 127) | 128);
            value >>>= 7;
            i10++;
        }
        this.array[i10] = (byte) value;
    }

    /* JADX INFO: renamed from: p */
    public final void m26321p(long value) {
        int iM26297i = ProtoWriter.INSTANCE.m26297i(value);
        m26311f(iM26297i);
        int i10 = this.arrayLimit - iM26297i;
        this.arrayLimit = i10;
        while (((-128) & value) != 0) {
            this.array[i10] = (byte) ((127 & value) | 128);
            value >>>= 7;
            i10++;
        }
        this.array[i10] = (byte) value;
    }
}
