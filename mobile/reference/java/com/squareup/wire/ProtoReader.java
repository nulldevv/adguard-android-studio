package com.squareup.wire;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import p259Z8.Buffer;
import p259Z8.BufferedSource;
import p259Z8.ByteString;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.squareup.wire.t, reason: use source file name */
/* JADX INFO: compiled from: ProtoReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u000fJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010\u000fJ\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\bJ\u0015\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\r¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u000fJ\u0017\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010\u000fJ\u0017\u0010.\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010$J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00100R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u00101R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00101R\u0016\u00105\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0016\u0010\"\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00101R\u0018\u00109\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010<¨\u0006>"}, m34209d2 = {"Lcom/squareup/wire/t;", "", "LZ8/d;", "source", "<init>", "(LZ8/d;)V", "", "e", "()J", "token", "LZ8/e;", "f", "(J)LZ8/e;", "", "j", "()I", "Lcom/squareup/wire/d;", "k", "()Lcom/squareup/wire/d;", "Le7/E;", "s", "()V", "l", "()LZ8/e;", "", DateTokenConverter.CONVERTER_KEY, "()Z", "", "o", "()Ljava/lang/String;", "q", "r", "m", "n", "tag", "p", "(I)V", "fieldEncoding", "value", "a", "(ILcom/squareup/wire/d;Ljava/lang/Object;)V", IntegerTokenConverter.CONVERTER_KEY, "g", "expectedEndTag", "t", "h", "b", "c", "LZ8/d;", "J", "pos", "limit", "I", "recursionDepth", "state", "pushedLimit", "Lcom/squareup/wire/d;", "nextFieldEncoding", "", "LZ8/b;", "Ljava/util/List;", "bufferStack", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtoReader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BufferedSource source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long pos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long limit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int recursionDepth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int state;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int tag;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long pushedLimit;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public FieldEncoding nextFieldEncoding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<Buffer> bufferStack;

    /* JADX INFO: renamed from: com.squareup.wire.t$b */
    /* JADX INFO: compiled from: ProtoReader.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26545a;

        static {
            int[] iArr = new int[FieldEncoding.values().length];
            try {
                iArr[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FieldEncoding.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FieldEncoding.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FieldEncoding.VARINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26545a = iArr;
        }
    }

    public ProtoReader(BufferedSource source) {
        Intrinsics3.m34267g(source, "source");
        this.source = source;
        this.limit = LocationRequestCompat.PASSIVE_INTERVAL;
        this.state = 2;
        this.tag = -1;
        this.pushedLimit = -1L;
        this.bufferStack = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m26261a(int tag, FieldEncoding fieldEncoding, Object value) {
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        ProtoWriter protoWriter = new ProtoWriter(this.bufferStack.get(this.recursionDepth - 1));
        AbstractC7871q<?> abstractC7871qRawProtoAdapter = fieldEncoding.rawProtoAdapter();
        Intrinsics3.m34265e(abstractC7871qRawProtoAdapter, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        abstractC7871qRawProtoAdapter.encodeWithTag(protoWriter, tag, value);
    }

    /* JADX INFO: renamed from: b */
    public final void m26262b(int fieldEncoding) throws IOException {
        if (this.state == fieldEncoding) {
            this.state = 6;
            return;
        }
        long j10 = this.pos;
        long j11 = this.limit;
        if (j10 > j11) {
            throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
        }
        if (j10 != j11) {
            this.state = 7;
            return;
        }
        this.limit = this.pushedLimit;
        this.pushedLimit = -1L;
        this.state = 6;
    }

    /* JADX INFO: renamed from: c */
    public final long m26263c() throws ProtocolException {
        if (this.state != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.state);
        }
        long j10 = this.limit - this.pos;
        this.source.mo14119L0(j10);
        this.state = 6;
        this.pos = this.limit;
        this.limit = this.pushedLimit;
        this.pushedLimit = -1L;
        return j10;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26264d() throws ProtocolException {
        int i10 = this.state;
        if (i10 == 0 || i10 == 1) {
            return true;
        }
        if (i10 != 2) {
            if (i10 == 5) {
                return true;
            }
            throw new ProtocolException("unexpected state: " + this.state);
        }
        if (this.pos < this.limit) {
            return true;
        }
        this.limit = this.pushedLimit;
        this.pushedLimit = -1L;
        this.state = 6;
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final long m26265e() {
        if (this.state != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()".toString());
        }
        int i10 = this.recursionDepth + 1;
        this.recursionDepth = i10;
        if (i10 > 65) {
            throw new IOException("Wire recursion limit exceeded");
        }
        if (i10 > this.bufferStack.size()) {
            this.bufferStack.add(new Buffer());
        }
        long j10 = this.pushedLimit;
        this.pushedLimit = -1L;
        this.state = 6;
        return j10;
    }

    /* JADX INFO: renamed from: f */
    public final ByteString m26266f(long token) {
        if (this.state != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()".toString());
        }
        int i10 = this.recursionDepth - 1;
        this.recursionDepth = i10;
        if (i10 < 0 || this.pushedLimit != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()".toString());
        }
        if (this.pos == this.limit || i10 == 0) {
            this.limit = token;
            Buffer buffer = this.bufferStack.get(i10);
            return buffer.getSize() > 0 ? buffer.m14115I0() : ByteString.f12757l;
        }
        throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
    }

    /* JADX INFO: renamed from: g */
    public final int m26267g() throws ProtocolException, EOFException {
        this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        this.state = 2;
        int iM26268h = m26268h();
        if (iM26268h < 0) {
            throw new ProtocolException("Negative length: " + iM26268h);
        }
        if (this.pushedLimit != -1) {
            throw new IllegalStateException();
        }
        long j10 = this.limit;
        this.pushedLimit = j10;
        long j11 = this.pos + ((long) iM26268h);
        this.limit = j11;
        if (j11 <= j10) {
            return iM26268h;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: h */
    public final int m26268h() throws ProtocolException {
        int i10;
        this.source.mo14119L0(1L);
        this.pos++;
        byte b10 = this.source.readByte();
        if (b10 >= 0) {
            return b10;
        }
        int i11 = b10 & 127;
        this.source.mo14119L0(1L);
        this.pos++;
        byte b11 = this.source.readByte();
        if (b11 >= 0) {
            i10 = b11 << 7;
        } else {
            i11 |= (b11 & 127) << 7;
            this.source.mo14119L0(1L);
            this.pos++;
            byte b12 = this.source.readByte();
            if (b12 >= 0) {
                i10 = b12 << 14;
            } else {
                i11 |= (b12 & 127) << 14;
                this.source.mo14119L0(1L);
                this.pos++;
                byte b13 = this.source.readByte();
                if (b13 < 0) {
                    int i12 = i11 | ((b13 & 127) << 21);
                    this.source.mo14119L0(1L);
                    this.pos++;
                    byte b14 = this.source.readByte();
                    int i13 = i12 | (b14 << 28);
                    if (b14 >= 0) {
                        return i13;
                    }
                    for (int i14 = 0; i14 < 5; i14++) {
                        this.source.mo14119L0(1L);
                        this.pos++;
                        if (this.source.readByte() >= 0) {
                            return i13;
                        }
                    }
                    throw new ProtocolException("Malformed VARINT");
                }
                i10 = b13 << 21;
            }
        }
        return i11 | i10;
    }

    /* JADX INFO: renamed from: i */
    public final long m26269i() {
        FieldEncoding fieldEncoding = this.nextFieldEncoding;
        int i10 = fieldEncoding == null ? -1 : b.f26545a[fieldEncoding.ordinal()];
        if (i10 == -1) {
            throw new IllegalStateException("nextFieldEncoding is not set");
        }
        if (i10 == 1) {
            return this.limit - this.pos;
        }
        if (i10 == 2) {
            return 4L;
        }
        if (i10 == 3) {
            return 8L;
        }
        if (i10 == 4) {
            return 1L;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j */
    public final int m26270j() {
        int i10 = this.state;
        if (i10 == 7) {
            this.state = 2;
            return this.tag;
        }
        if (i10 != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.pos < this.limit && !this.source.mo14114I()) {
            int iM26268h = m26268h();
            if (iM26268h == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i11 = iM26268h >> 3;
            this.tag = i11;
            int i12 = iM26268h & 7;
            if (i12 == 0) {
                this.nextFieldEncoding = FieldEncoding.VARINT;
                this.state = 0;
                return i11;
            }
            if (i12 == 1) {
                this.nextFieldEncoding = FieldEncoding.FIXED64;
                this.state = 1;
                return i11;
            }
            if (i12 == 2) {
                m26267g();
                return this.tag;
            }
            if (i12 != 3) {
                if (i12 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i12 == 5) {
                    this.nextFieldEncoding = FieldEncoding.FIXED32;
                    this.state = 5;
                    return i11;
                }
                throw new ProtocolException("Unexpected field encoding: " + i12);
            }
            m26280t(i11);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final FieldEncoding getNextFieldEncoding() {
        return this.nextFieldEncoding;
    }

    /* JADX INFO: renamed from: l */
    public final ByteString m26272l() throws ProtocolException {
        long jM26263c = m26263c();
        this.source.mo14119L0(jM26263c);
        return this.source.mo14157u(jM26263c);
    }

    /* JADX INFO: renamed from: m */
    public final int m26273m() throws IOException {
        int i10 = this.state;
        if (i10 != 5 && i10 != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.mo14119L0(4L);
        this.pos += (long) 4;
        int iMo14153r0 = this.source.mo14153r0();
        m26262b(5);
        return iMo14153r0;
    }

    /* JADX INFO: renamed from: n */
    public final long m26274n() throws IOException {
        int i10 = this.state;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.mo14119L0(8L);
        this.pos += (long) 8;
        long jMo14109D0 = this.source.mo14109D0();
        m26262b(1);
        return jMo14109D0;
    }

    /* JADX INFO: renamed from: o */
    public final String m26275o() throws ProtocolException {
        long jM26263c = m26263c();
        this.source.mo14119L0(jM26263c);
        return this.source.mo14152r(jM26263c);
    }

    /* JADX INFO: renamed from: p */
    public final void m26276p(int tag) {
        FieldEncoding nextFieldEncoding = getNextFieldEncoding();
        Intrinsics3.m34264d(nextFieldEncoding);
        m26261a(tag, nextFieldEncoding, nextFieldEncoding.rawProtoAdapter().decode(this));
    }

    /* JADX INFO: renamed from: q */
    public final int m26277q() {
        int i10 = this.state;
        if (i10 == 0 || i10 == 2) {
            int iM26268h = m26268h();
            m26262b(0);
            return iM26268h;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
    }

    /* JADX INFO: renamed from: r */
    public final long m26278r() throws IOException {
        int i10 = this.state;
        if (i10 != 0 && i10 != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
        }
        long j10 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            this.source.mo14119L0(1L);
            this.pos++;
            byte b10 = this.source.readByte();
            j10 |= ((long) (b10 & 127)) << i11;
            if ((b10 & 128) == 0) {
                m26262b(0);
                return j10;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    /* JADX INFO: renamed from: s */
    public final void m26279s() {
        int i10 = this.state;
        if (i10 == 0) {
            m26278r();
            return;
        }
        if (i10 == 1) {
            m26274n();
            return;
        }
        if (i10 == 2) {
            this.source.skip(m26263c());
        } else {
            if (i10 != 5) {
                throw new IllegalStateException("Unexpected call to skip()");
            }
            m26273m();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m26280t(int expectedEndTag) throws IOException {
        while (this.pos < this.limit && !this.source.mo14114I()) {
            int iM26268h = m26268h();
            if (iM26268h == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i10 = iM26268h >> 3;
            int i11 = iM26268h & 7;
            if (i11 == 0) {
                this.state = 0;
                m26278r();
            } else if (i11 == 1) {
                this.state = 1;
                m26274n();
            } else if (i11 == 2) {
                long jM26268h = m26268h();
                this.pos += jM26268h;
                this.source.skip(jM26268h);
            } else if (i11 == 3) {
                m26280t(i10);
            } else if (i11 == 4) {
                if (i10 != expectedEndTag) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else {
                if (i11 != 5) {
                    throw new ProtocolException("Unexpected field encoding: " + i11);
                }
                this.state = 5;
                m26273m();
            }
        }
        throw new EOFException();
    }
}
