package com.squareup.wire;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import p328h8.Buffer;
import p328h8.BufferedSource;
import p328h8.ByteString2;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.squareup.wire.t, reason: use source file name */
/* JADX INFO: compiled from: ProtoReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u000fJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010\u000fJ\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\bJ\u0015\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\r¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u000fJ\u0017\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010\u000fJ\u0017\u0010.\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010$J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00100R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u00101R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00101R\u0016\u00105\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0016\u0010\"\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00101R\u0018\u00109\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010<¨\u0006>"}, m19802d2 = {"Lcom/squareup/wire/t;", "", "Lh8/d;", "source", "<init>", "(Lh8/d;)V", "", "e", "()J", "token", "Lh8/e;", "f", "(J)Lh8/e;", "", "j", "()I", "Lcom/squareup/wire/d;", "k", "()Lcom/squareup/wire/d;", "Lm6/E;", "s", "()V", "l", "()Lh8/e;", "", DateTokenConverter.CONVERTER_KEY, "()Z", "", "o", "()Ljava/lang/String;", "q", "r", "m", "n", "tag", "p", "(I)V", "fieldEncoding", "value", "a", "(ILcom/squareup/wire/d;Ljava/lang/Object;)V", IntegerTokenConverter.CONVERTER_KEY, "g", "expectedEndTag", "t", "h", "b", "c", "Lh8/d;", "J", "pos", "limit", "I", "recursionDepth", "state", "pushedLimit", "Lcom/squareup/wire/d;", "nextFieldEncoding", "", "Lh8/b;", "Ljava/util/List;", "bufferStack", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12042a;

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
            f12042a = iArr;
        }
    }

    public ProtoReader(BufferedSource source) {
        Intrinsics.m19859f(source, "source");
        this.source = source;
        this.limit = LocationRequestCompat.PASSIVE_INTERVAL;
        this.state = 2;
        this.tag = -1;
        this.pushedLimit = -1L;
        this.bufferStack = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m14186a(int tag, FieldEncoding fieldEncoding, Object value) {
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        ProtoWriter protoWriter = new ProtoWriter(this.bufferStack.get(this.recursionDepth - 1));
        AbstractC5259q<?> abstractC5259qRawProtoAdapter = fieldEncoding.rawProtoAdapter();
        Intrinsics.m19857d(abstractC5259qRawProtoAdapter, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        abstractC5259qRawProtoAdapter.encodeWithTag(protoWriter, tag, value);
    }

    /* JADX INFO: renamed from: b */
    public final void m14187b(int fieldEncoding) throws IOException {
        if (this.state == fieldEncoding) {
            this.state = 6;
            return;
        }
        long j9 = this.pos;
        long j10 = this.limit;
        if (j9 > j10) {
            throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
        }
        if (j9 != j10) {
            this.state = 7;
            return;
        }
        this.limit = this.pushedLimit;
        this.pushedLimit = -1L;
        this.state = 6;
    }

    /* JADX INFO: renamed from: c */
    public final long m14188c() throws ProtocolException {
        if (this.state != 2) {
            throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.state);
        }
        long j9 = this.limit - this.pos;
        this.source.mo15392E0(j9);
        this.state = 6;
        this.pos = this.limit;
        this.limit = this.pushedLimit;
        this.pushedLimit = -1L;
        return j9;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m14189d() throws ProtocolException {
        int i9 = this.state;
        if (i9 == 0 || i9 == 1) {
            return true;
        }
        if (i9 != 2) {
            if (i9 == 5) {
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
    public final long m14190e() {
        if (this.state != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()".toString());
        }
        int i9 = this.recursionDepth + 1;
        this.recursionDepth = i9;
        if (i9 > 65) {
            throw new IOException("Wire recursion limit exceeded");
        }
        if (i9 > this.bufferStack.size()) {
            this.bufferStack.add(new Buffer());
        }
        long j9 = this.pushedLimit;
        this.pushedLimit = -1L;
        this.state = 6;
        return j9;
    }

    /* JADX INFO: renamed from: f */
    public final ByteString2 m14191f(long token) {
        if (this.state != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()".toString());
        }
        int i9 = this.recursionDepth - 1;
        this.recursionDepth = i9;
        if (i9 < 0 || this.pushedLimit != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()".toString());
        }
        if (this.pos == this.limit || i9 == 0) {
            this.limit = token;
            Buffer buffer = this.bufferStack.get(i9);
            return buffer.getSize() > 0 ? buffer.m15390D0() : ByteString2.f13770l;
        }
        throw new IOException("Expected to end at " + this.limit + " but was " + this.pos);
    }

    /* JADX INFO: renamed from: g */
    public final int m14192g() throws ProtocolException, EOFException {
        this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        this.state = 2;
        int iM14193h = m14193h();
        if (iM14193h < 0) {
            throw new ProtocolException("Negative length: " + iM14193h);
        }
        if (this.pushedLimit != -1) {
            throw new IllegalStateException();
        }
        long j9 = this.limit;
        this.pushedLimit = j9;
        long j10 = this.pos + ((long) iM14193h);
        this.limit = j10;
        if (j10 <= j9) {
            return iM14193h;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: h */
    public final int m14193h() throws ProtocolException {
        int i9;
        this.source.mo15392E0(1L);
        this.pos++;
        byte b9 = this.source.readByte();
        if (b9 >= 0) {
            return b9;
        }
        int i10 = b9 & 127;
        this.source.mo15392E0(1L);
        this.pos++;
        byte b10 = this.source.readByte();
        if (b10 >= 0) {
            i9 = b10 << 7;
        } else {
            i10 |= (b10 & 127) << 7;
            this.source.mo15392E0(1L);
            this.pos++;
            byte b11 = this.source.readByte();
            if (b11 >= 0) {
                i9 = b11 << 14;
            } else {
                i10 |= (b11 & 127) << 14;
                this.source.mo15392E0(1L);
                this.pos++;
                byte b12 = this.source.readByte();
                if (b12 < 0) {
                    int i11 = i10 | ((b12 & 127) << 21);
                    this.source.mo15392E0(1L);
                    this.pos++;
                    byte b13 = this.source.readByte();
                    int i12 = i11 | (b13 << 28);
                    if (b13 >= 0) {
                        return i12;
                    }
                    for (int i13 = 0; i13 < 5; i13++) {
                        this.source.mo15392E0(1L);
                        this.pos++;
                        if (this.source.readByte() >= 0) {
                            return i12;
                        }
                    }
                    throw new ProtocolException("Malformed VARINT");
                }
                i9 = b12 << 21;
            }
        }
        return i10 | i9;
    }

    /* JADX INFO: renamed from: i */
    public final long m14194i() {
        FieldEncoding fieldEncoding = this.nextFieldEncoding;
        int i9 = fieldEncoding == null ? -1 : b.f12042a[fieldEncoding.ordinal()];
        if (i9 == -1) {
            throw new IllegalStateException("nextFieldEncoding is not set");
        }
        if (i9 == 1) {
            return this.limit - this.pos;
        }
        if (i9 == 2) {
            return 4L;
        }
        if (i9 == 3) {
            return 8L;
        }
        if (i9 == 4) {
            return 1L;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j */
    public final int m14195j() {
        int i9 = this.state;
        if (i9 == 7) {
            this.state = 2;
            return this.tag;
        }
        if (i9 != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.pos < this.limit && !this.source.mo15394G()) {
            int iM14193h = m14193h();
            if (iM14193h == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i10 = iM14193h >> 3;
            this.tag = i10;
            int i11 = iM14193h & 7;
            if (i11 == 0) {
                this.nextFieldEncoding = FieldEncoding.VARINT;
                this.state = 0;
                return i10;
            }
            if (i11 == 1) {
                this.nextFieldEncoding = FieldEncoding.FIXED64;
                this.state = 1;
                return i10;
            }
            if (i11 == 2) {
                m14192g();
                return this.tag;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i11 == 5) {
                    this.nextFieldEncoding = FieldEncoding.FIXED32;
                    this.state = 5;
                    return i10;
                }
                throw new ProtocolException("Unexpected field encoding: " + i11);
            }
            m14205t(i10);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final FieldEncoding getNextFieldEncoding() {
        return this.nextFieldEncoding;
    }

    /* JADX INFO: renamed from: l */
    public final ByteString2 m14197l() throws ProtocolException {
        long jM14188c = m14188c();
        this.source.mo15392E0(jM14188c);
        return this.source.mo15435s(jM14188c);
    }

    /* JADX INFO: renamed from: m */
    public final int m14198m() throws IOException {
        int i9 = this.state;
        if (i9 != 5 && i9 != 2) {
            throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.mo15392E0(4L);
        this.pos += (long) 4;
        int iMo15433q0 = this.source.mo15433q0();
        m14187b(5);
        return iMo15433q0;
    }

    /* JADX INFO: renamed from: n */
    public final long m14199n() throws IOException {
        int i9 = this.state;
        if (i9 != 1 && i9 != 2) {
            throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.state);
        }
        this.source.mo15392E0(8L);
        this.pos += (long) 8;
        long jMo15441z0 = this.source.mo15441z0();
        m14187b(1);
        return jMo15441z0;
    }

    /* JADX INFO: renamed from: o */
    public final String m14200o() throws ProtocolException {
        long jM14188c = m14188c();
        this.source.mo15392E0(jM14188c);
        return this.source.mo15432p(jM14188c);
    }

    /* JADX INFO: renamed from: p */
    public final void m14201p(int tag) {
        FieldEncoding nextFieldEncoding = getNextFieldEncoding();
        Intrinsics.m19856c(nextFieldEncoding);
        m14186a(tag, nextFieldEncoding, nextFieldEncoding.rawProtoAdapter().decode(this));
    }

    /* JADX INFO: renamed from: q */
    public final int m14202q() {
        int i9 = this.state;
        if (i9 == 0 || i9 == 2) {
            int iM14193h = m14193h();
            m14187b(0);
            return iM14193h;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
    }

    /* JADX INFO: renamed from: r */
    public final long m14203r() throws IOException {
        int i9 = this.state;
        if (i9 != 0 && i9 != 2) {
            throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
        }
        long j9 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            this.source.mo15392E0(1L);
            this.pos++;
            byte b9 = this.source.readByte();
            j9 |= ((long) (b9 & 127)) << i10;
            if ((b9 & 128) == 0) {
                m14187b(0);
                return j9;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    /* JADX INFO: renamed from: s */
    public final void m14204s() {
        int i9 = this.state;
        if (i9 == 0) {
            m14203r();
            return;
        }
        if (i9 == 1) {
            m14199n();
            return;
        }
        if (i9 == 2) {
            this.source.skip(m14188c());
        } else {
            if (i9 != 5) {
                throw new IllegalStateException("Unexpected call to skip()");
            }
            m14198m();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m14205t(int expectedEndTag) throws IOException {
        while (this.pos < this.limit && !this.source.mo15394G()) {
            int iM14193h = m14193h();
            if (iM14193h == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i9 = iM14193h >> 3;
            int i10 = iM14193h & 7;
            if (i10 == 0) {
                this.state = 0;
                m14203r();
            } else if (i10 == 1) {
                this.state = 1;
                m14199n();
            } else if (i10 == 2) {
                long jM14193h = m14193h();
                this.pos += jM14193h;
                this.source.skip(jM14193h);
            } else if (i10 == 3) {
                m14205t(i9);
            } else if (i10 == 4) {
                if (i9 != expectedEndTag) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else {
                if (i10 != 5) {
                    throw new ProtocolException("Unexpected field encoding: " + i10);
                }
                this.state = 5;
                m14198m();
            }
        }
        throw new EOFException();
    }
}
