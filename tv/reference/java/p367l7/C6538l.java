package p367l7;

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

/* JADX INFO: renamed from: l7.l */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6538l extends GeneratedMessageLite2.d<C6538l> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: s */
    public static final C6538l f17795s;

    /* JADX INFO: renamed from: t */
    public static Parser9<C6538l> f17796t = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17797j;

    /* JADX INFO: renamed from: k */
    public int f17798k;

    /* JADX INFO: renamed from: l */
    public List<C6535i> f17799l;

    /* JADX INFO: renamed from: m */
    public List<C6540n> f17800m;

    /* JADX INFO: renamed from: n */
    public List<C6544r> f17801n;

    /* JADX INFO: renamed from: o */
    public C6546t f17802o;

    /* JADX INFO: renamed from: p */
    public C6549w f17803p;

    /* JADX INFO: renamed from: q */
    public byte f17804q;

    /* JADX INFO: renamed from: r */
    public int f17805r;

    /* JADX INFO: renamed from: l7.l$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6538l> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6538l mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6538l(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6538l c6538l = new C6538l(true);
        f17795s = c6538l;
        c6538l.m20569a0();
    }

    /* JADX INFO: renamed from: K */
    public static C6538l m20568K() {
        return f17795s;
    }

    /* JADX INFO: renamed from: a0 */
    private void m20569a0() {
        this.f17799l = Collections.emptyList();
        this.f17800m = Collections.emptyList();
        this.f17801n = Collections.emptyList();
        this.f17802o = C6546t.m21008w();
        this.f17803p = C6549w.m21115u();
    }

    /* JADX INFO: renamed from: b0 */
    public static b m20570b0() {
        return b.m20592w();
    }

    /* JADX INFO: renamed from: c0 */
    public static b m20571c0(C6538l c6538l) {
        return m20570b0().mo20094l(c6538l);
    }

    /* JADX INFO: renamed from: e0 */
    public static C6538l m20572e0(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f17796t.mo23920a(inputStream, extensionRegistryLite2);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C6538l mo20251a() {
        return f17795s;
    }

    /* JADX INFO: renamed from: M */
    public C6535i m20574M(int i9) {
        return this.f17799l.get(i9);
    }

    /* JADX INFO: renamed from: N */
    public int m20575N() {
        return this.f17799l.size();
    }

    /* JADX INFO: renamed from: O */
    public List<C6535i> m20576O() {
        return this.f17799l;
    }

    /* JADX INFO: renamed from: P */
    public C6540n m20577P(int i9) {
        return this.f17800m.get(i9);
    }

    /* JADX INFO: renamed from: Q */
    public int m20578Q() {
        return this.f17800m.size();
    }

    /* JADX INFO: renamed from: R */
    public List<C6540n> m20579R() {
        return this.f17800m;
    }

    /* JADX INFO: renamed from: S */
    public C6544r m20580S(int i9) {
        return this.f17801n.get(i9);
    }

    /* JADX INFO: renamed from: T */
    public int m20581T() {
        return this.f17801n.size();
    }

    /* JADX INFO: renamed from: U */
    public List<C6544r> m20582U() {
        return this.f17801n;
    }

    /* JADX INFO: renamed from: V */
    public C6546t m20583V() {
        return this.f17802o;
    }

    /* JADX INFO: renamed from: X */
    public C6549w m20584X() {
        return this.f17803p;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m20585Y() {
        return (this.f17798k & 1) == 1;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m20586Z() {
        return (this.f17798k & 2) == 2;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17805r;
        if (i9 != -1) {
            return i9;
        }
        int iM24034s = 0;
        for (int i10 = 0; i10 < this.f17799l.size(); i10++) {
            iM24034s += CodedOutputStream2.m24034s(3, this.f17799l.get(i10));
        }
        for (int i11 = 0; i11 < this.f17800m.size(); i11++) {
            iM24034s += CodedOutputStream2.m24034s(4, this.f17800m.get(i11));
        }
        for (int i12 = 0; i12 < this.f17801n.size(); i12++) {
            iM24034s += CodedOutputStream2.m24034s(5, this.f17801n.get(i12));
        }
        if ((this.f17798k & 1) == 1) {
            iM24034s += CodedOutputStream2.m24034s(30, this.f17802o);
        }
        if ((this.f17798k & 2) == 2) {
            iM24034s += CodedOutputStream2.m24034s(32, this.f17803p);
        }
        int iM24134t = iM24034s + m24134t() + this.f17797j.size();
        this.f17805r = iM24134t;
        return iM24134t;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20570b0();
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6538l> mo20066e() {
        return f17796t;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        for (int i9 = 0; i9 < this.f17799l.size(); i9++) {
            codedOutputStream2.m24062d0(3, this.f17799l.get(i9));
        }
        for (int i10 = 0; i10 < this.f17800m.size(); i10++) {
            codedOutputStream2.m24062d0(4, this.f17800m.get(i10));
        }
        for (int i11 = 0; i11 < this.f17801n.size(); i11++) {
            codedOutputStream2.m24062d0(5, this.f17801n.get(i11));
        }
        if ((this.f17798k & 1) == 1) {
            codedOutputStream2.m24062d0(30, this.f17802o);
        }
        if ((this.f17798k & 2) == 2) {
            codedOutputStream2.m24062d0(32, this.f17803p);
        }
        aVarM24139y.m24141a(200, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17797j);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20571c0(this);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17804q;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i9 = 0; i9 < m20575N(); i9++) {
            if (!m20574M(i9).isInitialized()) {
                this.f17804q = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < m20578Q(); i10++) {
            if (!m20577P(i10).isInitialized()) {
                this.f17804q = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m20581T(); i11++) {
            if (!m20580S(i11).isInitialized()) {
                this.f17804q = (byte) 0;
                return false;
            }
        }
        if (m20585Y() && !m20583V().isInitialized()) {
            this.f17804q = (byte) 0;
            return false;
        }
        if (m24133s()) {
            this.f17804q = (byte) 1;
            return true;
        }
        this.f17804q = (byte) 0;
        return false;
    }

    public C6538l(GeneratedMessageLite2.c<C6538l, ?> cVar) {
        super(cVar);
        this.f17804q = (byte) -1;
        this.f17805r = -1;
        this.f17797j = cVar.m24126k();
    }

    public C6538l(boolean z9) {
        this.f17804q = (byte) -1;
        this.f17805r = -1;
        this.f17797j = ByteString4.f20256e;
    }

    public C6538l(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17804q = (byte) -1;
        this.f17805r = -1;
        m20569a0();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        int i9 = 0;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 26) {
                            int i10 = (i9 == true ? 1 : 0) & 1;
                            i9 = i9;
                            if (i10 != 1) {
                                this.f17799l = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 1;
                            }
                            this.f17799l.add((C6535i) codedInputStream2.m24001u(C6535i.f17760D, extensionRegistryLite2));
                        } else if (iM23975K == 34) {
                            int i11 = (i9 == true ? 1 : 0) & 2;
                            i9 = i9;
                            if (i11 != 2) {
                                this.f17800m = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 2;
                            }
                            this.f17800m.add((C6540n) codedInputStream2.m24001u(C6540n.f17828D, extensionRegistryLite2));
                        } else if (iM23975K != 42) {
                            if (iM23975K == 242) {
                                C6546t.b bVarM21012G = (this.f17798k & 1) == 1 ? this.f17802o.mo20063b() : null;
                                C6546t c6546t = (C6546t) codedInputStream2.m24001u(C6546t.f17988p, extensionRegistryLite2);
                                this.f17802o = c6546t;
                                if (bVarM21012G != null) {
                                    bVarM21012G.mo20094l(c6546t);
                                    this.f17802o = bVarM21012G.m21021p();
                                }
                                this.f17798k |= 1;
                            } else if (iM23975K != 258) {
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                }
                            } else {
                                C6549w.b bVarM21120B = (this.f17798k & 2) == 2 ? this.f17803p.mo20063b() : null;
                                C6549w c6549w = (C6549w) codedInputStream2.m24001u(C6549w.f18037n, extensionRegistryLite2);
                                this.f17803p = c6549w;
                                if (bVarM21120B != null) {
                                    bVarM21120B.mo20094l(c6549w);
                                    this.f17803p = bVarM21120B.m21128p();
                                }
                                this.f17798k |= 2;
                            }
                        } else {
                            int i12 = (i9 == true ? 1 : 0) & 4;
                            i9 = i9;
                            if (i12 != 4) {
                                this.f17801n = new ArrayList();
                                i9 = (i9 == true ? 1 : 0) | 4;
                            }
                            this.f17801n.add((C6544r) codedInputStream2.m24001u(C6544r.f17942x, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (((i9 == true ? 1 : 0) & 1) == 1) {
                        this.f17799l = Collections.unmodifiableList(this.f17799l);
                    }
                    if (((i9 == true ? 1 : 0) & 2) == 2) {
                        this.f17800m = Collections.unmodifiableList(this.f17800m);
                    }
                    if (((i9 == true ? 1 : 0) & 4) == 4) {
                        this.f17801n = Collections.unmodifiableList(this.f17801n);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17797j = bVarM23941r.m23960u();
                    }
                    mo24124l();
                    throw th;
                }
            } catch (InvalidProtocolBufferException2 e9) {
                throw e9.m24162i(this);
            } catch (IOException e10) {
                throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
            }
        }
        if (((i9 == true ? 1 : 0) & 1) == 1) {
            this.f17799l = Collections.unmodifiableList(this.f17799l);
        }
        if (((i9 == true ? 1 : 0) & 2) == 2) {
            this.f17800m = Collections.unmodifiableList(this.f17800m);
        }
        if (((i9 == true ? 1 : 0) & 4) == 4) {
            this.f17801n = Collections.unmodifiableList(this.f17801n);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17797j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.l$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6538l, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17806k;

        /* JADX INFO: renamed from: l */
        public List<C6535i> f17807l = Collections.emptyList();

        /* JADX INFO: renamed from: m */
        public List<C6540n> f17808m = Collections.emptyList();

        /* JADX INFO: renamed from: n */
        public List<C6544r> f17809n = Collections.emptyList();

        /* JADX INFO: renamed from: o */
        public C6546t f17810o = C6546t.m21008w();

        /* JADX INFO: renamed from: p */
        public C6549w f17811p = C6549w.m21115u();

        public b() {
            m20590A();
        }

        /* JADX INFO: renamed from: w */
        public static b m20592w() {
            return new b();
        }

        /* JADX INFO: renamed from: x */
        private void m20593x() {
            if ((this.f17806k & 1) != 1) {
                this.f17807l = new ArrayList(this.f17807l);
                this.f17806k |= 1;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m20594y() {
            if ((this.f17806k & 2) != 2) {
                this.f17808m = new ArrayList(this.f17808m);
                this.f17806k |= 2;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m20595z() {
            if ((this.f17806k & 4) != 4) {
                this.f17809n = new ArrayList(this.f17809n);
                this.f17806k |= 4;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6538l c6538l) {
            if (c6538l == C6538l.m20568K()) {
                return this;
            }
            if (!c6538l.f17799l.isEmpty()) {
                if (this.f17807l.isEmpty()) {
                    this.f17807l = c6538l.f17799l;
                    this.f17806k &= -2;
                } else {
                    m20593x();
                    this.f17807l.addAll(c6538l.f17799l);
                }
            }
            if (!c6538l.f17800m.isEmpty()) {
                if (this.f17808m.isEmpty()) {
                    this.f17808m = c6538l.f17800m;
                    this.f17806k &= -3;
                } else {
                    m20594y();
                    this.f17808m.addAll(c6538l.f17800m);
                }
            }
            if (!c6538l.f17801n.isEmpty()) {
                if (this.f17809n.isEmpty()) {
                    this.f17809n = c6538l.f17801n;
                    this.f17806k &= -5;
                } else {
                    m20595z();
                    this.f17809n.addAll(c6538l.f17801n);
                }
            }
            if (c6538l.m20585Y()) {
                m20598D(c6538l.m20583V());
            }
            if (c6538l.m20586Z()) {
                m20599E(c6538l.m20584X());
            }
            m24131r(c6538l);
            m24127m(m24126k().m23943b(c6538l.f17797j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6538l c6538l = null;
            try {
                try {
                    C6538l c6538lMo20071b = C6538l.f17796t.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6538lMo20071b != null) {
                        mo20094l(c6538lMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6538l c6538l2 = (C6538l) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6538l = c6538l2;
                        if (c6538l != null) {
                            mo20094l(c6538l);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6538l != null) {
                    mo20094l(c6538l);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: D */
        public b m20598D(C6546t c6546t) {
            if ((this.f17806k & 8) != 8 || this.f17810o == C6546t.m21008w()) {
                this.f17810o = c6546t;
            } else {
                this.f17810o = C6546t.m21002E(this.f17810o).mo20094l(c6546t).m21021p();
            }
            this.f17806k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m20599E(C6549w c6549w) {
            if ((this.f17806k & 16) != 16 || this.f17811p == C6549w.m21115u()) {
                this.f17811p = c6549w;
            } else {
                this.f17811p = C6549w.m21118z(this.f17811p).mo20094l(c6549w).m21128p();
            }
            this.f17806k |= 16;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6538l build() {
            C6538l c6538lM20601u = m20601u();
            if (c6538lM20601u.isInitialized()) {
                return c6538lM20601u;
            }
            throw AbstractMessageLite2.a.m23919i(c6538lM20601u);
        }

        /* JADX INFO: renamed from: u */
        public C6538l m20601u() {
            C6538l c6538l = new C6538l(this);
            int i9 = this.f17806k;
            if ((i9 & 1) == 1) {
                this.f17807l = Collections.unmodifiableList(this.f17807l);
                this.f17806k &= -2;
            }
            c6538l.f17799l = this.f17807l;
            if ((this.f17806k & 2) == 2) {
                this.f17808m = Collections.unmodifiableList(this.f17808m);
                this.f17806k &= -3;
            }
            c6538l.f17800m = this.f17808m;
            if ((this.f17806k & 4) == 4) {
                this.f17809n = Collections.unmodifiableList(this.f17809n);
                this.f17806k &= -5;
            }
            c6538l.f17801n = this.f17809n;
            int i10 = (i9 & 8) != 8 ? 0 : 1;
            c6538l.f17802o = this.f17810o;
            if ((i9 & 16) == 16) {
                i10 |= 2;
            }
            c6538l.f17803p = this.f17811p;
            c6538l.f17798k = i10;
            return c6538l;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20592w().mo20094l(m20601u());
        }

        /* JADX INFO: renamed from: A */
        private void m20590A() {
        }
    }
}
