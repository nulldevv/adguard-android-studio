package p367l7;

import androidx.recyclerview.widget.ItemTouchHelper;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.io.InputStream;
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

/* JADX INFO: renamed from: l7.i */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6535i extends GeneratedMessageLite2.d<C6535i> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: C */
    public static final C6535i f17759C;

    /* JADX INFO: renamed from: D */
    public static Parser9<C6535i> f17760D = new a();

    /* JADX INFO: renamed from: A */
    public byte f17761A;

    /* JADX INFO: renamed from: B */
    public int f17762B;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17763j;

    /* JADX INFO: renamed from: k */
    public int f17764k;

    /* JADX INFO: renamed from: l */
    public int f17765l;

    /* JADX INFO: renamed from: m */
    public int f17766m;

    /* JADX INFO: renamed from: n */
    public int f17767n;

    /* JADX INFO: renamed from: o */
    public C6543q f17768o;

    /* JADX INFO: renamed from: p */
    public int f17769p;

    /* JADX INFO: renamed from: q */
    public List<C6545s> f17770q;

    /* JADX INFO: renamed from: r */
    public C6543q f17771r;

    /* JADX INFO: renamed from: s */
    public int f17772s;

    /* JADX INFO: renamed from: t */
    public List<C6543q> f17773t;

    /* JADX INFO: renamed from: u */
    public List<Integer> f17774u;

    /* JADX INFO: renamed from: v */
    public int f17775v;

    /* JADX INFO: renamed from: w */
    public List<C6547u> f17776w;

    /* JADX INFO: renamed from: x */
    public C6546t f17777x;

    /* JADX INFO: renamed from: y */
    public List<Integer> f17778y;

    /* JADX INFO: renamed from: z */
    public C6531e f17779z;

    /* JADX INFO: renamed from: l7.i$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6535i> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6535i mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6535i(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6535i c6535i = new C6535i(true);
        f17759C = c6535i;
        c6535i.m20477B0();
    }

    /* JADX INFO: renamed from: B0 */
    private void m20477B0() {
        this.f17765l = 6;
        this.f17766m = 6;
        this.f17767n = 0;
        this.f17768o = C6543q.m20807Y();
        this.f17769p = 0;
        this.f17770q = Collections.emptyList();
        this.f17771r = C6543q.m20807Y();
        this.f17772s = 0;
        this.f17773t = Collections.emptyList();
        this.f17774u = Collections.emptyList();
        this.f17776w = Collections.emptyList();
        this.f17777x = C6546t.m21008w();
        this.f17778y = Collections.emptyList();
        this.f17779z = C6531e.m20351u();
    }

    /* JADX INFO: renamed from: C0 */
    public static b m20479C0() {
        return b.m20538w();
    }

    /* JADX INFO: renamed from: D0 */
    public static b m20481D0(C6535i c6535i) {
        return m20479C0().mo20094l(c6535i);
    }

    /* JADX INFO: renamed from: F0 */
    public static C6535i m20484F0(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f17760D.mo23920a(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: b0 */
    public static C6535i m20500b0() {
        return f17759C;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m20501A0() {
        return (this.f17764k & 128) == 128;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20479C0();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20481D0(this);
    }

    /* JADX INFO: renamed from: V */
    public C6543q m20504V(int i9) {
        return this.f17773t.get(i9);
    }

    /* JADX INFO: renamed from: X */
    public int m20505X() {
        return this.f17773t.size();
    }

    /* JADX INFO: renamed from: Y */
    public List<Integer> m20506Y() {
        return this.f17774u;
    }

    /* JADX INFO: renamed from: Z */
    public List<C6543q> m20507Z() {
        return this.f17773t;
    }

    /* JADX INFO: renamed from: a0 */
    public C6531e m20508a0() {
        return this.f17779z;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17762B;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17764k & 2) == 2 ? CodedOutputStream2.m24030o(1, this.f17766m) : 0;
        if ((this.f17764k & 4) == 4) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f17767n);
        }
        if ((this.f17764k & 8) == 8) {
            iM24030o += CodedOutputStream2.m24034s(3, this.f17768o);
        }
        for (int i10 = 0; i10 < this.f17770q.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(4, this.f17770q.get(i10));
        }
        if ((this.f17764k & 32) == 32) {
            iM24030o += CodedOutputStream2.m24034s(5, this.f17771r);
        }
        for (int i11 = 0; i11 < this.f17776w.size(); i11++) {
            iM24030o += CodedOutputStream2.m24034s(6, this.f17776w.get(i11));
        }
        if ((this.f17764k & 16) == 16) {
            iM24030o += CodedOutputStream2.m24030o(7, this.f17769p);
        }
        if ((this.f17764k & 64) == 64) {
            iM24030o += CodedOutputStream2.m24030o(8, this.f17772s);
        }
        if ((this.f17764k & 1) == 1) {
            iM24030o += CodedOutputStream2.m24030o(9, this.f17765l);
        }
        for (int i12 = 0; i12 < this.f17773t.size(); i12++) {
            iM24030o += CodedOutputStream2.m24034s(10, this.f17773t.get(i12));
        }
        int iM24031p = 0;
        for (int i13 = 0; i13 < this.f17774u.size(); i13++) {
            iM24031p += CodedOutputStream2.m24031p(this.f17774u.get(i13).intValue());
        }
        int iM24034s = iM24030o + iM24031p;
        if (!m20506Y().isEmpty()) {
            iM24034s = iM24034s + 1 + CodedOutputStream2.m24031p(iM24031p);
        }
        this.f17775v = iM24031p;
        if ((this.f17764k & 128) == 128) {
            iM24034s += CodedOutputStream2.m24034s(30, this.f17777x);
        }
        int iM24031p2 = 0;
        for (int i14 = 0; i14 < this.f17778y.size(); i14++) {
            iM24031p2 += CodedOutputStream2.m24031p(this.f17778y.get(i14).intValue());
        }
        int size = iM24034s + iM24031p2 + (m20524r0().size() * 2);
        if ((this.f17764k & 256) == 256) {
            size += CodedOutputStream2.m24034s(32, this.f17779z);
        }
        int iM24134t = size + m24134t() + this.f17763j.size();
        this.f17762B = iM24134t;
        return iM24134t;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public C6535i mo20251a() {
        return f17759C;
    }

    /* JADX INFO: renamed from: d0 */
    public int m20510d0() {
        return this.f17765l;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6535i> mo20066e() {
        return f17760D;
    }

    /* JADX INFO: renamed from: e0 */
    public int m20511e0() {
        return this.f17767n;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17764k & 2) == 2) {
            codedOutputStream2.m24059a0(1, this.f17766m);
        }
        if ((this.f17764k & 4) == 4) {
            codedOutputStream2.m24059a0(2, this.f17767n);
        }
        if ((this.f17764k & 8) == 8) {
            codedOutputStream2.m24062d0(3, this.f17768o);
        }
        for (int i9 = 0; i9 < this.f17770q.size(); i9++) {
            codedOutputStream2.m24062d0(4, this.f17770q.get(i9));
        }
        if ((this.f17764k & 32) == 32) {
            codedOutputStream2.m24062d0(5, this.f17771r);
        }
        for (int i10 = 0; i10 < this.f17776w.size(); i10++) {
            codedOutputStream2.m24062d0(6, this.f17776w.get(i10));
        }
        if ((this.f17764k & 16) == 16) {
            codedOutputStream2.m24059a0(7, this.f17769p);
        }
        if ((this.f17764k & 64) == 64) {
            codedOutputStream2.m24059a0(8, this.f17772s);
        }
        if ((this.f17764k & 1) == 1) {
            codedOutputStream2.m24059a0(9, this.f17765l);
        }
        for (int i11 = 0; i11 < this.f17773t.size(); i11++) {
            codedOutputStream2.m24062d0(10, this.f17773t.get(i11));
        }
        if (m20506Y().size() > 0) {
            codedOutputStream2.m24073o0(90);
            codedOutputStream2.m24073o0(this.f17775v);
        }
        for (int i12 = 0; i12 < this.f17774u.size(); i12++) {
            codedOutputStream2.m24060b0(this.f17774u.get(i12).intValue());
        }
        if ((this.f17764k & 128) == 128) {
            codedOutputStream2.m24062d0(30, this.f17777x);
        }
        for (int i13 = 0; i13 < this.f17778y.size(); i13++) {
            codedOutputStream2.m24059a0(31, this.f17778y.get(i13).intValue());
        }
        if ((this.f17764k & 256) == 256) {
            codedOutputStream2.m24062d0(32, this.f17779z);
        }
        aVarM24139y.m24141a(19000, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17763j);
    }

    /* JADX INFO: renamed from: f0 */
    public int m20512f0() {
        return this.f17766m;
    }

    /* JADX INFO: renamed from: g0 */
    public C6543q m20513g0() {
        return this.f17771r;
    }

    /* JADX INFO: renamed from: h0 */
    public int m20514h0() {
        return this.f17772s;
    }

    /* JADX INFO: renamed from: i0 */
    public C6543q m20515i0() {
        return this.f17768o;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17761A;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m20527u0()) {
            this.f17761A = (byte) 0;
            return false;
        }
        if (m20531y0() && !m20515i0().isInitialized()) {
            this.f17761A = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20518l0(); i9++) {
            if (!m20517k0(i9).isInitialized()) {
                this.f17761A = (byte) 0;
                return false;
            }
        }
        if (m20529w0() && !m20513g0().isInitialized()) {
            this.f17761A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m20505X(); i10++) {
            if (!m20504V(i10).isInitialized()) {
                this.f17761A = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m20522p0(); i11++) {
            if (!m20521o0(i11).isInitialized()) {
                this.f17761A = (byte) 0;
                return false;
            }
        }
        if (m20501A0() && !m20520n0().isInitialized()) {
            this.f17761A = (byte) 0;
            return false;
        }
        if (m20525s0() && !m20508a0().isInitialized()) {
            this.f17761A = (byte) 0;
            return false;
        }
        if (m24133s()) {
            this.f17761A = (byte) 1;
            return true;
        }
        this.f17761A = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public int m20516j0() {
        return this.f17769p;
    }

    /* JADX INFO: renamed from: k0 */
    public C6545s m20517k0(int i9) {
        return this.f17770q.get(i9);
    }

    /* JADX INFO: renamed from: l0 */
    public int m20518l0() {
        return this.f17770q.size();
    }

    /* JADX INFO: renamed from: m0 */
    public List<C6545s> m20519m0() {
        return this.f17770q;
    }

    /* JADX INFO: renamed from: n0 */
    public C6546t m20520n0() {
        return this.f17777x;
    }

    /* JADX INFO: renamed from: o0 */
    public C6547u m20521o0(int i9) {
        return this.f17776w.get(i9);
    }

    /* JADX INFO: renamed from: p0 */
    public int m20522p0() {
        return this.f17776w.size();
    }

    /* JADX INFO: renamed from: q0 */
    public List<C6547u> m20523q0() {
        return this.f17776w;
    }

    /* JADX INFO: renamed from: r0 */
    public List<Integer> m20524r0() {
        return this.f17778y;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m20525s0() {
        return (this.f17764k & 256) == 256;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m20526t0() {
        return (this.f17764k & 1) == 1;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m20527u0() {
        return (this.f17764k & 4) == 4;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m20528v0() {
        return (this.f17764k & 2) == 2;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m20529w0() {
        return (this.f17764k & 32) == 32;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m20530x0() {
        return (this.f17764k & 64) == 64;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m20531y0() {
        return (this.f17764k & 8) == 8;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m20532z0() {
        return (this.f17764k & 16) == 16;
    }

    public C6535i(GeneratedMessageLite2.c<C6535i, ?> cVar) {
        super(cVar);
        this.f17775v = -1;
        this.f17761A = (byte) -1;
        this.f17762B = -1;
        this.f17763j = cVar.m24126k();
    }

    public C6535i(boolean z9) {
        this.f17775v = -1;
        this.f17761A = (byte) -1;
        this.f17762B = -1;
        this.f17763j = ByteString4.f20256e;
    }

    public C6535i(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17775v = -1;
        this.f17761A = (byte) -1;
        this.f17762B = -1;
        m20477B0();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        int i9 = 0;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    switch (iM23975K) {
                        case 0:
                            break;
                        case 8:
                            this.f17764k |= 2;
                            this.f17766m = codedInputStream2.m23999s();
                            continue;
                        case 16:
                            this.f17764k |= 4;
                            this.f17767n = codedInputStream2.m23999s();
                            continue;
                        case 26:
                            C6543q.c cVarM20812B0 = (this.f17764k & 8) == 8 ? this.f17768o.mo20063b() : null;
                            C6543q c6543q = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                            this.f17768o = c6543q;
                            if (cVarM20812B0 != null) {
                                cVarM20812B0.mo20094l(c6543q);
                                this.f17768o = cVarM20812B0.m20893u();
                            }
                            this.f17764k |= 8;
                            continue;
                        case 34:
                            int i10 = (i9 == true ? 1 : 0) & 32;
                            i9 = i9;
                            if (i10 != 32) {
                                this.f17770q = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 32;
                            }
                            this.f17770q.add((C6545s) codedInputStream2.m24001u(C6545s.f17967v, extensionRegistryLite2));
                            continue;
                        case 42:
                            C6543q.c cVarM20812B1 = (this.f17764k & 32) == 32 ? this.f17771r.mo20063b() : null;
                            C6543q c6543q2 = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                            this.f17771r = c6543q2;
                            if (cVarM20812B1 != null) {
                                cVarM20812B1.mo20094l(c6543q2);
                                this.f17771r = cVarM20812B1.m20893u();
                            }
                            this.f17764k |= 32;
                            continue;
                        case 50:
                            int i11 = (i9 == true ? 1 : 0) & 1024;
                            i9 = i9;
                            if (i11 != 1024) {
                                this.f17776w = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 1024;
                            }
                            this.f17776w.add((C6547u) codedInputStream2.m24001u(C6547u.f17999u, extensionRegistryLite2));
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.f17764k |= 16;
                            this.f17769p = codedInputStream2.m23999s();
                            continue;
                        case 64:
                            this.f17764k |= 64;
                            this.f17772s = codedInputStream2.m23999s();
                            continue;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            this.f17764k |= 1;
                            this.f17765l = codedInputStream2.m23999s();
                            continue;
                        case 82:
                            int i12 = (i9 == true ? 1 : 0) & 256;
                            i9 = i9;
                            if (i12 != 256) {
                                this.f17773t = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 256;
                            }
                            this.f17773t.add((C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2));
                            continue;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            int i13 = (i9 == true ? 1 : 0) & 512;
                            i9 = i9;
                            if (i13 != 512) {
                                this.f17774u = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 512;
                            }
                            this.f17774u.add(Integer.valueOf(codedInputStream2.m23999s()));
                            continue;
                        case 90:
                            int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                            int i14 = (i9 == true ? 1 : 0) & 512;
                            i9 = i9;
                            if (i14 != 512) {
                                i9 = i9;
                                if (codedInputStream2.m23987e() > 0) {
                                    this.f17774u = new ArrayList();
                                    i9 = (i9 == true ? 1 : 0) | 512;
                                }
                            }
                            while (codedInputStream2.m23987e() > 0) {
                                this.f17774u.add(Integer.valueOf(codedInputStream2.m23999s()));
                            }
                            codedInputStream2.m23989i(iM23990j);
                            continue;
                        case 242:
                            C6546t.b bVarM21012G = (this.f17764k & 128) == 128 ? this.f17777x.mo20063b() : null;
                            C6546t c6546t = (C6546t) codedInputStream2.m24001u(C6546t.f17988p, extensionRegistryLite2);
                            this.f17777x = c6546t;
                            if (bVarM21012G != null) {
                                bVarM21012G.mo20094l(c6546t);
                                this.f17777x = bVarM21012G.m21021p();
                            }
                            this.f17764k |= 128;
                            continue;
                        case 248:
                            int i15 = (i9 == true ? 1 : 0) & 4096;
                            i9 = i9;
                            if (i15 != 4096) {
                                this.f17778y = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 4096;
                            }
                            this.f17778y.add(Integer.valueOf(codedInputStream2.m23999s()));
                            continue;
                        case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                            int iM23990j2 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                            int i16 = (i9 == true ? 1 : 0) & 4096;
                            i9 = i9;
                            if (i16 != 4096) {
                                i9 = i9;
                                if (codedInputStream2.m23987e() > 0) {
                                    this.f17778y = new ArrayList();
                                    i9 = (i9 == true ? 1 : 0) | 4096;
                                }
                            }
                            while (codedInputStream2.m23987e() > 0) {
                                this.f17778y.add(Integer.valueOf(codedInputStream2.m23999s()));
                            }
                            codedInputStream2.m23989i(iM23990j2);
                            continue;
                        case 258:
                            C6531e.b bVarM20356B = (this.f17764k & 256) == 256 ? this.f17779z.mo20063b() : null;
                            C6531e c6531e = (C6531e) codedInputStream2.m24001u(C6531e.f17707n, extensionRegistryLite2);
                            this.f17779z = c6531e;
                            if (bVarM20356B != null) {
                                bVarM20356B.mo20094l(c6531e);
                                this.f17779z = bVarM20356B.m20364p();
                            }
                            this.f17764k |= 256;
                            continue;
                        default:
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e9) {
                    throw e9.m24162i(this);
                } catch (IOException e10) {
                    throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                }
            } catch (Throwable th) {
                if (((i9 == true ? 1 : 0) & 32) == 32) {
                    this.f17770q = Collections.unmodifiableList(this.f17770q);
                }
                if (((i9 == true ? 1 : 0) & 1024) == 1024) {
                    this.f17776w = Collections.unmodifiableList(this.f17776w);
                }
                if (((i9 == true ? 1 : 0) & 256) == 256) {
                    this.f17773t = Collections.unmodifiableList(this.f17773t);
                }
                if (((i9 == true ? 1 : 0) & 512) == 512) {
                    this.f17774u = Collections.unmodifiableList(this.f17774u);
                }
                if (((i9 == true ? 1 : 0) & 4096) == 4096) {
                    this.f17778y = Collections.unmodifiableList(this.f17778y);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17763j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if (((i9 == true ? 1 : 0) & 32) == 32) {
            this.f17770q = Collections.unmodifiableList(this.f17770q);
        }
        if (((i9 == true ? 1 : 0) & 1024) == 1024) {
            this.f17776w = Collections.unmodifiableList(this.f17776w);
        }
        if (((i9 == true ? 1 : 0) & 256) == 256) {
            this.f17773t = Collections.unmodifiableList(this.f17773t);
        }
        if (((i9 == true ? 1 : 0) & 512) == 512) {
            this.f17774u = Collections.unmodifiableList(this.f17774u);
        }
        if (((i9 == true ? 1 : 0) & 4096) == 4096) {
            this.f17778y = Collections.unmodifiableList(this.f17778y);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17763j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.i$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6535i, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17780k;

        /* JADX INFO: renamed from: n */
        public int f17783n;

        /* JADX INFO: renamed from: p */
        public int f17785p;

        /* JADX INFO: renamed from: s */
        public int f17788s;

        /* JADX INFO: renamed from: l */
        public int f17781l = 6;

        /* JADX INFO: renamed from: m */
        public int f17782m = 6;

        /* JADX INFO: renamed from: o */
        public C6543q f17784o = C6543q.m20807Y();

        /* JADX INFO: renamed from: q */
        public List<C6545s> f17786q = Collections.emptyList();

        /* JADX INFO: renamed from: r */
        public C6543q f17787r = C6543q.m20807Y();

        /* JADX INFO: renamed from: t */
        public List<C6543q> f17789t = Collections.emptyList();

        /* JADX INFO: renamed from: u */
        public List<Integer> f17790u = Collections.emptyList();

        /* JADX INFO: renamed from: v */
        public List<C6547u> f17791v = Collections.emptyList();

        /* JADX INFO: renamed from: w */
        public C6546t f17792w = C6546t.m21008w();

        /* JADX INFO: renamed from: x */
        public List<Integer> f17793x = Collections.emptyList();

        /* JADX INFO: renamed from: y */
        public C6531e f17794y = C6531e.m20351u();

        public b() {
            m20536C();
        }

        /* JADX INFO: renamed from: A */
        private void m20534A() {
            if ((this.f17780k & 1024) != 1024) {
                this.f17791v = new ArrayList(this.f17791v);
                this.f17780k |= 1024;
            }
        }

        /* JADX INFO: renamed from: B */
        private void m20535B() {
            if ((this.f17780k & 4096) != 4096) {
                this.f17793x = new ArrayList(this.f17793x);
                this.f17780k |= 4096;
            }
        }

        /* JADX INFO: renamed from: w */
        public static b m20538w() {
            return new b();
        }

        /* JADX INFO: renamed from: x */
        private void m20539x() {
            if ((this.f17780k & 512) != 512) {
                this.f17790u = new ArrayList(this.f17790u);
                this.f17780k |= 512;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m20540y() {
            if ((this.f17780k & 256) != 256) {
                this.f17789t = new ArrayList(this.f17789t);
                this.f17780k |= 256;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m20541z() {
            if ((this.f17780k & 32) != 32) {
                this.f17786q = new ArrayList(this.f17786q);
                this.f17780k |= 32;
            }
        }

        /* JADX INFO: renamed from: D */
        public b m20542D(C6531e c6531e) {
            if ((this.f17780k & 8192) != 8192 || this.f17794y == C6531e.m20351u()) {
                this.f17794y = c6531e;
            } else {
                this.f17794y = C6531e.m20354z(this.f17794y).mo20094l(c6531e).m20364p();
            }
            this.f17780k |= 8192;
            return this;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6535i c6535i) {
            if (c6535i == C6535i.m20500b0()) {
                return this;
            }
            if (c6535i.m20526t0()) {
                m20548J(c6535i.m20510d0());
            }
            if (c6535i.m20528v0()) {
                m20550L(c6535i.m20512f0());
            }
            if (c6535i.m20527u0()) {
                m20549K(c6535i.m20511e0());
            }
            if (c6535i.m20531y0()) {
                m20546H(c6535i.m20515i0());
            }
            if (c6535i.m20532z0()) {
                m20552O(c6535i.m20516j0());
            }
            if (!c6535i.f17770q.isEmpty()) {
                if (this.f17786q.isEmpty()) {
                    this.f17786q = c6535i.f17770q;
                    this.f17780k &= -33;
                } else {
                    m20541z();
                    this.f17786q.addAll(c6535i.f17770q);
                }
            }
            if (c6535i.m20529w0()) {
                m20545G(c6535i.m20513g0());
            }
            if (c6535i.m20530x0()) {
                m20551M(c6535i.m20514h0());
            }
            if (!c6535i.f17773t.isEmpty()) {
                if (this.f17789t.isEmpty()) {
                    this.f17789t = c6535i.f17773t;
                    this.f17780k &= -257;
                } else {
                    m20540y();
                    this.f17789t.addAll(c6535i.f17773t);
                }
            }
            if (!c6535i.f17774u.isEmpty()) {
                if (this.f17790u.isEmpty()) {
                    this.f17790u = c6535i.f17774u;
                    this.f17780k &= -513;
                } else {
                    m20539x();
                    this.f17790u.addAll(c6535i.f17774u);
                }
            }
            if (!c6535i.f17776w.isEmpty()) {
                if (this.f17791v.isEmpty()) {
                    this.f17791v = c6535i.f17776w;
                    this.f17780k &= -1025;
                } else {
                    m20534A();
                    this.f17791v.addAll(c6535i.f17776w);
                }
            }
            if (c6535i.m20501A0()) {
                m20547I(c6535i.m20520n0());
            }
            if (!c6535i.f17778y.isEmpty()) {
                if (this.f17793x.isEmpty()) {
                    this.f17793x = c6535i.f17778y;
                    this.f17780k &= -4097;
                } else {
                    m20535B();
                    this.f17793x.addAll(c6535i.f17778y);
                }
            }
            if (c6535i.m20525s0()) {
                m20542D(c6535i.m20508a0());
            }
            m24131r(c6535i);
            m24127m(m24126k().m23943b(c6535i.f17763j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6535i c6535i = null;
            try {
                try {
                    C6535i c6535iMo20071b = C6535i.f17760D.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6535iMo20071b != null) {
                        mo20094l(c6535iMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6535i c6535i2 = (C6535i) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6535i = c6535i2;
                        if (c6535i != null) {
                            mo20094l(c6535i);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6535i != null) {
                    mo20094l(c6535i);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: G */
        public b m20545G(C6543q c6543q) {
            if ((this.f17780k & 64) != 64 || this.f17787r == C6543q.m20807Y()) {
                this.f17787r = c6543q;
            } else {
                this.f17787r = C6543q.m20810z0(this.f17787r).mo20094l(c6543q).m20893u();
            }
            this.f17780k |= 64;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m20546H(C6543q c6543q) {
            if ((this.f17780k & 8) != 8 || this.f17784o == C6543q.m20807Y()) {
                this.f17784o = c6543q;
            } else {
                this.f17784o = C6543q.m20810z0(this.f17784o).mo20094l(c6543q).m20893u();
            }
            this.f17780k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m20547I(C6546t c6546t) {
            if ((this.f17780k & 2048) != 2048 || this.f17792w == C6546t.m21008w()) {
                this.f17792w = c6546t;
            } else {
                this.f17792w = C6546t.m21002E(this.f17792w).mo20094l(c6546t).m21021p();
            }
            this.f17780k |= 2048;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m20548J(int i9) {
            this.f17780k |= 1;
            this.f17781l = i9;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public b m20549K(int i9) {
            this.f17780k |= 4;
            this.f17783n = i9;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public b m20550L(int i9) {
            this.f17780k |= 2;
            this.f17782m = i9;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public b m20551M(int i9) {
            this.f17780k |= 128;
            this.f17788s = i9;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public b m20552O(int i9) {
            this.f17780k |= 16;
            this.f17785p = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6535i build() {
            C6535i c6535iM20554u = m20554u();
            if (c6535iM20554u.isInitialized()) {
                return c6535iM20554u;
            }
            throw AbstractMessageLite2.a.m23919i(c6535iM20554u);
        }

        /* JADX INFO: renamed from: u */
        public C6535i m20554u() {
            C6535i c6535i = new C6535i(this);
            int i9 = this.f17780k;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6535i.f17765l = this.f17781l;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6535i.f17766m = this.f17782m;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6535i.f17767n = this.f17783n;
            if ((i9 & 8) == 8) {
                i10 |= 8;
            }
            c6535i.f17768o = this.f17784o;
            if ((i9 & 16) == 16) {
                i10 |= 16;
            }
            c6535i.f17769p = this.f17785p;
            if ((this.f17780k & 32) == 32) {
                this.f17786q = Collections.unmodifiableList(this.f17786q);
                this.f17780k &= -33;
            }
            c6535i.f17770q = this.f17786q;
            if ((i9 & 64) == 64) {
                i10 |= 32;
            }
            c6535i.f17771r = this.f17787r;
            if ((i9 & 128) == 128) {
                i10 |= 64;
            }
            c6535i.f17772s = this.f17788s;
            if ((this.f17780k & 256) == 256) {
                this.f17789t = Collections.unmodifiableList(this.f17789t);
                this.f17780k &= -257;
            }
            c6535i.f17773t = this.f17789t;
            if ((this.f17780k & 512) == 512) {
                this.f17790u = Collections.unmodifiableList(this.f17790u);
                this.f17780k &= -513;
            }
            c6535i.f17774u = this.f17790u;
            if ((this.f17780k & 1024) == 1024) {
                this.f17791v = Collections.unmodifiableList(this.f17791v);
                this.f17780k &= -1025;
            }
            c6535i.f17776w = this.f17791v;
            if ((i9 & 2048) == 2048) {
                i10 |= 128;
            }
            c6535i.f17777x = this.f17792w;
            if ((this.f17780k & 4096) == 4096) {
                this.f17793x = Collections.unmodifiableList(this.f17793x);
                this.f17780k &= -4097;
            }
            c6535i.f17778y = this.f17793x;
            if ((i9 & 8192) == 8192) {
                i10 |= 256;
            }
            c6535i.f17779z = this.f17794y;
            c6535i.f17764k = i10;
            return c6535i;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20538w().mo20094l(m20554u());
        }

        /* JADX INFO: renamed from: C */
        private void m20536C() {
        }
    }
}
