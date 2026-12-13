package p367l7;

import androidx.recyclerview.widget.ItemTouchHelper;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p437s7.AbstractMessageLite2;
import p437s7.AbstractParser2;
import p437s7.ByteString4;
import p437s7.CodedInputStream2;
import p437s7.CodedOutputStream2;
import p437s7.ExtensionRegistryLite2;
import p437s7.GeneratedMessageLite2;
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.n */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6540n extends GeneratedMessageLite2.d<C6540n> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: C */
    public static final C6540n f17827C;

    /* JADX INFO: renamed from: D */
    public static Parser9<C6540n> f17828D = new a();

    /* JADX INFO: renamed from: A */
    public byte f17829A;

    /* JADX INFO: renamed from: B */
    public int f17830B;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17831j;

    /* JADX INFO: renamed from: k */
    public int f17832k;

    /* JADX INFO: renamed from: l */
    public int f17833l;

    /* JADX INFO: renamed from: m */
    public int f17834m;

    /* JADX INFO: renamed from: n */
    public int f17835n;

    /* JADX INFO: renamed from: o */
    public C6543q f17836o;

    /* JADX INFO: renamed from: p */
    public int f17837p;

    /* JADX INFO: renamed from: q */
    public List<C6545s> f17838q;

    /* JADX INFO: renamed from: r */
    public C6543q f17839r;

    /* JADX INFO: renamed from: s */
    public int f17840s;

    /* JADX INFO: renamed from: t */
    public List<C6543q> f17841t;

    /* JADX INFO: renamed from: u */
    public List<Integer> f17842u;

    /* JADX INFO: renamed from: v */
    public int f17843v;

    /* JADX INFO: renamed from: w */
    public C6547u f17844w;

    /* JADX INFO: renamed from: x */
    public int f17845x;

    /* JADX INFO: renamed from: y */
    public int f17846y;

    /* JADX INFO: renamed from: z */
    public List<Integer> f17847z;

    /* JADX INFO: renamed from: l7.n$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6540n> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6540n mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6540n(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6540n c6540n = new C6540n(true);
        f17827C = c6540n;
        c6540n.m20663z0();
    }

    /* JADX INFO: renamed from: A0 */
    public static b m20641A0() {
        return b.m20699w();
    }

    /* JADX INFO: renamed from: B0 */
    public static b m20643B0(C6540n c6540n) {
        return m20641A0().mo20094l(c6540n);
    }

    /* JADX INFO: renamed from: Z */
    public static C6540n m20662Z() {
        return f17827C;
    }

    /* JADX INFO: renamed from: z0 */
    private void m20663z0() {
        this.f17833l = 518;
        this.f17834m = 2054;
        this.f17835n = 0;
        this.f17836o = C6543q.m20807Y();
        this.f17837p = 0;
        this.f17838q = Collections.emptyList();
        this.f17839r = C6543q.m20807Y();
        this.f17840s = 0;
        this.f17841t = Collections.emptyList();
        this.f17842u = Collections.emptyList();
        this.f17844w = C6547u.m21035I();
        this.f17845x = 0;
        this.f17846y = 0;
        this.f17847z = Collections.emptyList();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20641A0();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20643B0(this);
    }

    /* JADX INFO: renamed from: U */
    public C6543q m20666U(int i9) {
        return this.f17841t.get(i9);
    }

    /* JADX INFO: renamed from: V */
    public int m20667V() {
        return this.f17841t.size();
    }

    /* JADX INFO: renamed from: X */
    public List<Integer> m20668X() {
        return this.f17842u;
    }

    /* JADX INFO: renamed from: Y */
    public List<C6543q> m20669Y() {
        return this.f17841t;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public C6540n mo20251a() {
        return f17827C;
    }

    /* JADX INFO: renamed from: b0 */
    public int m20671b0() {
        return this.f17833l;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17830B;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17832k & 2) == 2 ? CodedOutputStream2.m24030o(1, this.f17834m) : 0;
        if ((this.f17832k & 4) == 4) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f17835n);
        }
        if ((this.f17832k & 8) == 8) {
            iM24030o += CodedOutputStream2.m24034s(3, this.f17836o);
        }
        for (int i10 = 0; i10 < this.f17838q.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(4, this.f17838q.get(i10));
        }
        if ((this.f17832k & 32) == 32) {
            iM24030o += CodedOutputStream2.m24034s(5, this.f17839r);
        }
        if ((this.f17832k & 128) == 128) {
            iM24030o += CodedOutputStream2.m24034s(6, this.f17844w);
        }
        if ((this.f17832k & 256) == 256) {
            iM24030o += CodedOutputStream2.m24030o(7, this.f17845x);
        }
        if ((this.f17832k & 512) == 512) {
            iM24030o += CodedOutputStream2.m24030o(8, this.f17846y);
        }
        if ((this.f17832k & 16) == 16) {
            iM24030o += CodedOutputStream2.m24030o(9, this.f17837p);
        }
        if ((this.f17832k & 64) == 64) {
            iM24030o += CodedOutputStream2.m24030o(10, this.f17840s);
        }
        if ((this.f17832k & 1) == 1) {
            iM24030o += CodedOutputStream2.m24030o(11, this.f17833l);
        }
        for (int i11 = 0; i11 < this.f17841t.size(); i11++) {
            iM24030o += CodedOutputStream2.m24034s(12, this.f17841t.get(i11));
        }
        int iM24031p = 0;
        for (int i12 = 0; i12 < this.f17842u.size(); i12++) {
            iM24031p += CodedOutputStream2.m24031p(this.f17842u.get(i12).intValue());
        }
        int iM24031p2 = iM24030o + iM24031p;
        if (!m20668X().isEmpty()) {
            iM24031p2 = iM24031p2 + 1 + CodedOutputStream2.m24031p(iM24031p);
        }
        this.f17843v = iM24031p;
        int iM24031p3 = 0;
        for (int i13 = 0; i13 < this.f17847z.size(); i13++) {
            iM24031p3 += CodedOutputStream2.m24031p(this.f17847z.get(i13).intValue());
        }
        int size = iM24031p2 + iM24031p3 + (m20684o0().size() * 2) + m24134t() + this.f17831j.size();
        this.f17830B = size;
        return size;
    }

    /* JADX INFO: renamed from: c0 */
    public int m20672c0() {
        return this.f17845x;
    }

    /* JADX INFO: renamed from: d0 */
    public int m20673d0() {
        return this.f17835n;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6540n> mo20066e() {
        return f17828D;
    }

    /* JADX INFO: renamed from: e0 */
    public int m20674e0() {
        return this.f17834m;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17832k & 2) == 2) {
            codedOutputStream2.m24059a0(1, this.f17834m);
        }
        if ((this.f17832k & 4) == 4) {
            codedOutputStream2.m24059a0(2, this.f17835n);
        }
        if ((this.f17832k & 8) == 8) {
            codedOutputStream2.m24062d0(3, this.f17836o);
        }
        for (int i9 = 0; i9 < this.f17838q.size(); i9++) {
            codedOutputStream2.m24062d0(4, this.f17838q.get(i9));
        }
        if ((this.f17832k & 32) == 32) {
            codedOutputStream2.m24062d0(5, this.f17839r);
        }
        if ((this.f17832k & 128) == 128) {
            codedOutputStream2.m24062d0(6, this.f17844w);
        }
        if ((this.f17832k & 256) == 256) {
            codedOutputStream2.m24059a0(7, this.f17845x);
        }
        if ((this.f17832k & 512) == 512) {
            codedOutputStream2.m24059a0(8, this.f17846y);
        }
        if ((this.f17832k & 16) == 16) {
            codedOutputStream2.m24059a0(9, this.f17837p);
        }
        if ((this.f17832k & 64) == 64) {
            codedOutputStream2.m24059a0(10, this.f17840s);
        }
        if ((this.f17832k & 1) == 1) {
            codedOutputStream2.m24059a0(11, this.f17833l);
        }
        for (int i10 = 0; i10 < this.f17841t.size(); i10++) {
            codedOutputStream2.m24062d0(12, this.f17841t.get(i10));
        }
        if (m20668X().size() > 0) {
            codedOutputStream2.m24073o0(106);
            codedOutputStream2.m24073o0(this.f17843v);
        }
        for (int i11 = 0; i11 < this.f17842u.size(); i11++) {
            codedOutputStream2.m24060b0(this.f17842u.get(i11).intValue());
        }
        for (int i12 = 0; i12 < this.f17847z.size(); i12++) {
            codedOutputStream2.m24059a0(31, this.f17847z.get(i12).intValue());
        }
        aVarM24139y.m24141a(19000, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17831j);
    }

    /* JADX INFO: renamed from: f0 */
    public C6543q m20675f0() {
        return this.f17839r;
    }

    /* JADX INFO: renamed from: g0 */
    public int m20676g0() {
        return this.f17840s;
    }

    /* JADX INFO: renamed from: h0 */
    public C6543q m20677h0() {
        return this.f17836o;
    }

    /* JADX INFO: renamed from: i0 */
    public int m20678i0() {
        return this.f17837p;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17829A;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m20687r0()) {
            this.f17829A = (byte) 0;
            return false;
        }
        if (m20691v0() && !m20677h0().isInitialized()) {
            this.f17829A = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20682m0(); i9++) {
            if (!m20681l0(i9).isInitialized()) {
                this.f17829A = (byte) 0;
                return false;
            }
        }
        if (m20689t0() && !m20675f0().isInitialized()) {
            this.f17829A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m20667V(); i10++) {
            if (!m20666U(i10).isInitialized()) {
                this.f17829A = (byte) 0;
                return false;
            }
        }
        if (m20694y0() && !m20680k0().isInitialized()) {
            this.f17829A = (byte) 0;
            return false;
        }
        if (m24133s()) {
            this.f17829A = (byte) 1;
            return true;
        }
        this.f17829A = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public int m20679j0() {
        return this.f17846y;
    }

    /* JADX INFO: renamed from: k0 */
    public C6547u m20680k0() {
        return this.f17844w;
    }

    /* JADX INFO: renamed from: l0 */
    public C6545s m20681l0(int i9) {
        return this.f17838q.get(i9);
    }

    /* JADX INFO: renamed from: m0 */
    public int m20682m0() {
        return this.f17838q.size();
    }

    /* JADX INFO: renamed from: n0 */
    public List<C6545s> m20683n0() {
        return this.f17838q;
    }

    /* JADX INFO: renamed from: o0 */
    public List<Integer> m20684o0() {
        return this.f17847z;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m20685p0() {
        return (this.f17832k & 1) == 1;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m20686q0() {
        return (this.f17832k & 256) == 256;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m20687r0() {
        return (this.f17832k & 4) == 4;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m20688s0() {
        return (this.f17832k & 2) == 2;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m20689t0() {
        return (this.f17832k & 32) == 32;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m20690u0() {
        return (this.f17832k & 64) == 64;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m20691v0() {
        return (this.f17832k & 8) == 8;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m20692w0() {
        return (this.f17832k & 16) == 16;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m20693x0() {
        return (this.f17832k & 512) == 512;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m20694y0() {
        return (this.f17832k & 128) == 128;
    }

    public C6540n(GeneratedMessageLite2.c<C6540n, ?> cVar) {
        super(cVar);
        this.f17843v = -1;
        this.f17829A = (byte) -1;
        this.f17830B = -1;
        this.f17831j = cVar.m24126k();
    }

    public C6540n(boolean z9) {
        this.f17843v = -1;
        this.f17829A = (byte) -1;
        this.f17830B = -1;
        this.f17831j = ByteString4.f20256e;
    }

    public C6540n(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17843v = -1;
        this.f17829A = (byte) -1;
        this.f17830B = -1;
        m20663z0();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        int i9 = 0;
        while (!z9) {
            try {
                try {
                    try {
                        int iM23975K = codedInputStream2.m23975K();
                        switch (iM23975K) {
                            case 0:
                                break;
                            case 8:
                                this.f17832k |= 2;
                                this.f17834m = codedInputStream2.m23999s();
                                continue;
                            case 16:
                                this.f17832k |= 4;
                                this.f17835n = codedInputStream2.m23999s();
                                continue;
                            case 26:
                                C6543q.c cVarM20812B0 = (this.f17832k & 8) == 8 ? this.f17836o.mo20063b() : null;
                                C6543q c6543q = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                                this.f17836o = c6543q;
                                if (cVarM20812B0 != null) {
                                    cVarM20812B0.mo20094l(c6543q);
                                    this.f17836o = cVarM20812B0.m20893u();
                                }
                                this.f17832k |= 8;
                                continue;
                            case 34:
                                int i10 = (i9 == true ? 1 : 0) & 32;
                                i9 = i9;
                                if (i10 != 32) {
                                    this.f17838q = new ArrayList();
                                    i9 = (i9 == true ? 1 : 0) | 32;
                                }
                                this.f17838q.add((C6545s) codedInputStream2.m24001u(C6545s.f17967v, extensionRegistryLite2));
                                continue;
                            case 42:
                                C6543q.c cVarM20812B1 = (this.f17832k & 32) == 32 ? this.f17839r.mo20063b() : null;
                                C6543q c6543q2 = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                                this.f17839r = c6543q2;
                                if (cVarM20812B1 != null) {
                                    cVarM20812B1.mo20094l(c6543q2);
                                    this.f17839r = cVarM20812B1.m20893u();
                                }
                                this.f17832k |= 32;
                                continue;
                            case 50:
                                C6547u.b bVarM21053b0 = (this.f17832k & 128) == 128 ? this.f17844w.mo20063b() : null;
                                C6547u c6547u = (C6547u) codedInputStream2.m24001u(C6547u.f17999u, extensionRegistryLite2);
                                this.f17844w = c6547u;
                                if (bVarM21053b0 != null) {
                                    bVarM21053b0.mo20094l(c6547u);
                                    this.f17844w = bVarM21053b0.m21065u();
                                }
                                this.f17832k |= 128;
                                continue;
                            case SyslogConstants.LOG_NEWS /* 56 */:
                                this.f17832k |= 256;
                                this.f17845x = codedInputStream2.m23999s();
                                continue;
                            case 64:
                                this.f17832k |= 512;
                                this.f17846y = codedInputStream2.m23999s();
                                continue;
                            case SyslogConstants.LOG_CRON /* 72 */:
                                this.f17832k |= 16;
                                this.f17837p = codedInputStream2.m23999s();
                                continue;
                            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                this.f17832k |= 64;
                                this.f17840s = codedInputStream2.m23999s();
                                continue;
                            case SyslogConstants.LOG_FTP /* 88 */:
                                this.f17832k |= 1;
                                this.f17833l = codedInputStream2.m23999s();
                                continue;
                            case 98:
                                int i11 = (i9 == true ? 1 : 0) & 256;
                                i9 = i9;
                                if (i11 != 256) {
                                    this.f17841t = new ArrayList();
                                    i9 = (i9 == true ? 1 : 0) | 256;
                                }
                                this.f17841t.add((C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2));
                                continue;
                            case 104:
                                int i12 = (i9 == true ? 1 : 0) & 512;
                                i9 = i9;
                                if (i12 != 512) {
                                    this.f17842u = new ArrayList();
                                    i9 = (i9 == true ? 1 : 0) | 512;
                                }
                                this.f17842u.add(Integer.valueOf(codedInputStream2.m23999s()));
                                continue;
                            case 106:
                                int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                int i13 = (i9 == true ? 1 : 0) & 512;
                                i9 = i9;
                                if (i13 != 512) {
                                    i9 = i9;
                                    if (codedInputStream2.m23987e() > 0) {
                                        this.f17842u = new ArrayList();
                                        i9 = (i9 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17842u.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j);
                                continue;
                            case 248:
                                int i14 = (i9 == true ? 1 : 0) & 8192;
                                i9 = i9;
                                if (i14 != 8192) {
                                    this.f17847z = new ArrayList();
                                    i9 = (i9 == true ? 1 : 0) | 8192;
                                }
                                this.f17847z.add(Integer.valueOf(codedInputStream2.m23999s()));
                                continue;
                            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                int iM23990j2 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                int i15 = (i9 == true ? 1 : 0) & 8192;
                                i9 = i9;
                                if (i15 != 8192) {
                                    i9 = i9;
                                    if (codedInputStream2.m23987e() > 0) {
                                        this.f17847z = new ArrayList();
                                        i9 = (i9 == true ? 1 : 0) | 8192;
                                    }
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17847z.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j2);
                                continue;
                            default:
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                    break;
                                }
                                break;
                        }
                        z9 = true;
                    } catch (IOException e9) {
                        throw new InvalidProtocolBufferException2(e9.getMessage()).m24162i(this);
                    }
                } catch (InvalidProtocolBufferException2 e10) {
                    throw e10.m24162i(this);
                }
            } catch (Throwable th) {
                if (((i9 == true ? 1 : 0) & 32) == 32) {
                    this.f17838q = Collections.unmodifiableList(this.f17838q);
                }
                if (((i9 == true ? 1 : 0) & 256) == 256) {
                    this.f17841t = Collections.unmodifiableList(this.f17841t);
                }
                if (((i9 == true ? 1 : 0) & 512) == 512) {
                    this.f17842u = Collections.unmodifiableList(this.f17842u);
                }
                if (((i9 == true ? 1 : 0) & 8192) == 8192) {
                    this.f17847z = Collections.unmodifiableList(this.f17847z);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17831j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if (((i9 == true ? 1 : 0) & 32) == 32) {
            this.f17838q = Collections.unmodifiableList(this.f17838q);
        }
        if (((i9 == true ? 1 : 0) & 256) == 256) {
            this.f17841t = Collections.unmodifiableList(this.f17841t);
        }
        if (((i9 == true ? 1 : 0) & 512) == 512) {
            this.f17842u = Collections.unmodifiableList(this.f17842u);
        }
        if (((i9 == true ? 1 : 0) & 8192) == 8192) {
            this.f17847z = Collections.unmodifiableList(this.f17847z);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17831j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.n$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6540n, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17848k;

        /* JADX INFO: renamed from: n */
        public int f17851n;

        /* JADX INFO: renamed from: p */
        public int f17853p;

        /* JADX INFO: renamed from: s */
        public int f17856s;

        /* JADX INFO: renamed from: w */
        public int f17860w;

        /* JADX INFO: renamed from: x */
        public int f17861x;

        /* JADX INFO: renamed from: l */
        public int f17849l = 518;

        /* JADX INFO: renamed from: m */
        public int f17850m = 2054;

        /* JADX INFO: renamed from: o */
        public C6543q f17852o = C6543q.m20807Y();

        /* JADX INFO: renamed from: q */
        public List<C6545s> f17854q = Collections.emptyList();

        /* JADX INFO: renamed from: r */
        public C6543q f17855r = C6543q.m20807Y();

        /* JADX INFO: renamed from: t */
        public List<C6543q> f17857t = Collections.emptyList();

        /* JADX INFO: renamed from: u */
        public List<Integer> f17858u = Collections.emptyList();

        /* JADX INFO: renamed from: v */
        public C6547u f17859v = C6547u.m21035I();

        /* JADX INFO: renamed from: y */
        public List<Integer> f17862y = Collections.emptyList();

        public b() {
            m20697B();
        }

        /* JADX INFO: renamed from: A */
        private void m20696A() {
            if ((this.f17848k & 8192) != 8192) {
                this.f17862y = new ArrayList(this.f17862y);
                this.f17848k |= 8192;
            }
        }

        /* JADX INFO: renamed from: w */
        public static b m20699w() {
            return new b();
        }

        /* JADX INFO: renamed from: x */
        private void m20700x() {
            if ((this.f17848k & 512) != 512) {
                this.f17858u = new ArrayList(this.f17858u);
                this.f17848k |= 512;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m20701y() {
            if ((this.f17848k & 256) != 256) {
                this.f17857t = new ArrayList(this.f17857t);
                this.f17848k |= 256;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m20702z() {
            if ((this.f17848k & 32) != 32) {
                this.f17854q = new ArrayList(this.f17854q);
                this.f17848k |= 32;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6540n c6540n) {
            if (c6540n == C6540n.m20662Z()) {
                return this;
            }
            if (c6540n.m20685p0()) {
                m20708H(c6540n.m20671b0());
            }
            if (c6540n.m20688s0()) {
                m20711K(c6540n.m20674e0());
            }
            if (c6540n.m20687r0()) {
                m20710J(c6540n.m20673d0());
            }
            if (c6540n.m20691v0()) {
                m20706F(c6540n.m20677h0());
            }
            if (c6540n.m20692w0()) {
                m20713M(c6540n.m20678i0());
            }
            if (!c6540n.f17838q.isEmpty()) {
                if (this.f17854q.isEmpty()) {
                    this.f17854q = c6540n.f17838q;
                    this.f17848k &= -33;
                } else {
                    m20702z();
                    this.f17854q.addAll(c6540n.f17838q);
                }
            }
            if (c6540n.m20689t0()) {
                m20705E(c6540n.m20675f0());
            }
            if (c6540n.m20690u0()) {
                m20712L(c6540n.m20676g0());
            }
            if (!c6540n.f17841t.isEmpty()) {
                if (this.f17857t.isEmpty()) {
                    this.f17857t = c6540n.f17841t;
                    this.f17848k &= -257;
                } else {
                    m20701y();
                    this.f17857t.addAll(c6540n.f17841t);
                }
            }
            if (!c6540n.f17842u.isEmpty()) {
                if (this.f17858u.isEmpty()) {
                    this.f17858u = c6540n.f17842u;
                    this.f17848k &= -513;
                } else {
                    m20700x();
                    this.f17858u.addAll(c6540n.f17842u);
                }
            }
            if (c6540n.m20694y0()) {
                m20707G(c6540n.m20680k0());
            }
            if (c6540n.m20686q0()) {
                m20709I(c6540n.m20672c0());
            }
            if (c6540n.m20693x0()) {
                m20714O(c6540n.m20679j0());
            }
            if (!c6540n.f17847z.isEmpty()) {
                if (this.f17862y.isEmpty()) {
                    this.f17862y = c6540n.f17847z;
                    this.f17848k &= -8193;
                } else {
                    m20696A();
                    this.f17862y.addAll(c6540n.f17847z);
                }
            }
            m24131r(c6540n);
            m24127m(m24126k().m23943b(c6540n.f17831j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6540n c6540n = null;
            try {
                try {
                    C6540n c6540nMo20071b = C6540n.f17828D.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6540nMo20071b != null) {
                        mo20094l(c6540nMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6540n c6540n2 = (C6540n) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6540n = c6540n2;
                        if (c6540n != null) {
                            mo20094l(c6540n);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6540n != null) {
                    mo20094l(c6540n);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: E */
        public b m20705E(C6543q c6543q) {
            if ((this.f17848k & 64) != 64 || this.f17855r == C6543q.m20807Y()) {
                this.f17855r = c6543q;
            } else {
                this.f17855r = C6543q.m20810z0(this.f17855r).mo20094l(c6543q).m20893u();
            }
            this.f17848k |= 64;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m20706F(C6543q c6543q) {
            if ((this.f17848k & 8) != 8 || this.f17852o == C6543q.m20807Y()) {
                this.f17852o = c6543q;
            } else {
                this.f17852o = C6543q.m20810z0(this.f17852o).mo20094l(c6543q).m20893u();
            }
            this.f17848k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m20707G(C6547u c6547u) {
            if ((this.f17848k & 1024) != 1024 || this.f17859v == C6547u.m21035I()) {
                this.f17859v = c6547u;
            } else {
                this.f17859v = C6547u.m21038Z(this.f17859v).mo20094l(c6547u).m21065u();
            }
            this.f17848k |= 1024;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m20708H(int i9) {
            this.f17848k |= 1;
            this.f17849l = i9;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m20709I(int i9) {
            this.f17848k |= 2048;
            this.f17860w = i9;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m20710J(int i9) {
            this.f17848k |= 4;
            this.f17851n = i9;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public b m20711K(int i9) {
            this.f17848k |= 2;
            this.f17850m = i9;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public b m20712L(int i9) {
            this.f17848k |= 128;
            this.f17856s = i9;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public b m20713M(int i9) {
            this.f17848k |= 16;
            this.f17853p = i9;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public b m20714O(int i9) {
            this.f17848k |= 4096;
            this.f17861x = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6540n build() {
            C6540n c6540nM20716u = m20716u();
            if (c6540nM20716u.isInitialized()) {
                return c6540nM20716u;
            }
            throw AbstractMessageLite2.a.m23919i(c6540nM20716u);
        }

        /* JADX INFO: renamed from: u */
        public C6540n m20716u() {
            C6540n c6540n = new C6540n(this);
            int i9 = this.f17848k;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6540n.f17833l = this.f17849l;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6540n.f17834m = this.f17850m;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6540n.f17835n = this.f17851n;
            if ((i9 & 8) == 8) {
                i10 |= 8;
            }
            c6540n.f17836o = this.f17852o;
            if ((i9 & 16) == 16) {
                i10 |= 16;
            }
            c6540n.f17837p = this.f17853p;
            if ((this.f17848k & 32) == 32) {
                this.f17854q = Collections.unmodifiableList(this.f17854q);
                this.f17848k &= -33;
            }
            c6540n.f17838q = this.f17854q;
            if ((i9 & 64) == 64) {
                i10 |= 32;
            }
            c6540n.f17839r = this.f17855r;
            if ((i9 & 128) == 128) {
                i10 |= 64;
            }
            c6540n.f17840s = this.f17856s;
            if ((this.f17848k & 256) == 256) {
                this.f17857t = Collections.unmodifiableList(this.f17857t);
                this.f17848k &= -257;
            }
            c6540n.f17841t = this.f17857t;
            if ((this.f17848k & 512) == 512) {
                this.f17858u = Collections.unmodifiableList(this.f17858u);
                this.f17848k &= -513;
            }
            c6540n.f17842u = this.f17858u;
            if ((i9 & 1024) == 1024) {
                i10 |= 128;
            }
            c6540n.f17844w = this.f17859v;
            if ((i9 & 2048) == 2048) {
                i10 |= 256;
            }
            c6540n.f17845x = this.f17860w;
            if ((i9 & 4096) == 4096) {
                i10 |= 512;
            }
            c6540n.f17846y = this.f17861x;
            if ((this.f17848k & 8192) == 8192) {
                this.f17862y = Collections.unmodifiableList(this.f17862y);
                this.f17848k &= -8193;
            }
            c6540n.f17847z = this.f17862y;
            c6540n.f17832k = i10;
            return c6540n;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20699w().mo20094l(m20716u());
        }

        /* JADX INFO: renamed from: B */
        private void m20697B() {
        }
    }
}
