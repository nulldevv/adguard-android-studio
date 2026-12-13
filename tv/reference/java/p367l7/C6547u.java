package p367l7;

import java.io.IOException;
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

/* JADX INFO: renamed from: l7.u */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6547u extends GeneratedMessageLite2.d<C6547u> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: t */
    public static final C6547u f17998t;

    /* JADX INFO: renamed from: u */
    public static Parser9<C6547u> f17999u = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f18000j;

    /* JADX INFO: renamed from: k */
    public int f18001k;

    /* JADX INFO: renamed from: l */
    public int f18002l;

    /* JADX INFO: renamed from: m */
    public int f18003m;

    /* JADX INFO: renamed from: n */
    public C6543q f18004n;

    /* JADX INFO: renamed from: o */
    public int f18005o;

    /* JADX INFO: renamed from: p */
    public C6543q f18006p;

    /* JADX INFO: renamed from: q */
    public int f18007q;

    /* JADX INFO: renamed from: r */
    public byte f18008r;

    /* JADX INFO: renamed from: s */
    public int f18009s;

    /* JADX INFO: renamed from: l7.u$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6547u> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6547u mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6547u(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6547u c6547u = new C6547u(true);
        f17998t = c6547u;
        c6547u.m21036X();
    }

    /* JADX INFO: renamed from: I */
    public static C6547u m21035I() {
        return f17998t;
    }

    /* JADX INFO: renamed from: X */
    private void m21036X() {
        this.f18002l = 0;
        this.f18003m = 0;
        this.f18004n = C6543q.m20807Y();
        this.f18005o = 0;
        this.f18006p = C6543q.m20807Y();
        this.f18007q = 0;
    }

    /* JADX INFO: renamed from: Y */
    public static b m21037Y() {
        return b.m21056w();
    }

    /* JADX INFO: renamed from: Z */
    public static b m21038Z(C6547u c6547u) {
        return m21037Y().mo20094l(c6547u);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C6547u mo20251a() {
        return f17998t;
    }

    /* JADX INFO: renamed from: K */
    public int m21040K() {
        return this.f18002l;
    }

    /* JADX INFO: renamed from: L */
    public int m21041L() {
        return this.f18003m;
    }

    /* JADX INFO: renamed from: M */
    public C6543q m21042M() {
        return this.f18004n;
    }

    /* JADX INFO: renamed from: N */
    public int m21043N() {
        return this.f18005o;
    }

    /* JADX INFO: renamed from: O */
    public C6543q m21044O() {
        return this.f18006p;
    }

    /* JADX INFO: renamed from: P */
    public int m21045P() {
        return this.f18007q;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m21046Q() {
        return (this.f18001k & 1) == 1;
    }

    /* JADX INFO: renamed from: R */
    public boolean m21047R() {
        return (this.f18001k & 2) == 2;
    }

    /* JADX INFO: renamed from: S */
    public boolean m21048S() {
        return (this.f18001k & 4) == 4;
    }

    /* JADX INFO: renamed from: T */
    public boolean m21049T() {
        return (this.f18001k & 8) == 8;
    }

    /* JADX INFO: renamed from: U */
    public boolean m21050U() {
        return (this.f18001k & 16) == 16;
    }

    /* JADX INFO: renamed from: V */
    public boolean m21051V() {
        return (this.f18001k & 32) == 32;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m21037Y();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m21038Z(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f18009s;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f18001k & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f18002l) : 0;
        if ((this.f18001k & 2) == 2) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f18003m);
        }
        if ((this.f18001k & 4) == 4) {
            iM24030o += CodedOutputStream2.m24034s(3, this.f18004n);
        }
        if ((this.f18001k & 16) == 16) {
            iM24030o += CodedOutputStream2.m24034s(4, this.f18006p);
        }
        if ((this.f18001k & 8) == 8) {
            iM24030o += CodedOutputStream2.m24030o(5, this.f18005o);
        }
        if ((this.f18001k & 32) == 32) {
            iM24030o += CodedOutputStream2.m24030o(6, this.f18007q);
        }
        int iM24134t = iM24030o + m24134t() + this.f18000j.size();
        this.f18009s = iM24134t;
        return iM24134t;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6547u> mo20066e() {
        return f17999u;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f18001k & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f18002l);
        }
        if ((this.f18001k & 2) == 2) {
            codedOutputStream2.m24059a0(2, this.f18003m);
        }
        if ((this.f18001k & 4) == 4) {
            codedOutputStream2.m24062d0(3, this.f18004n);
        }
        if ((this.f18001k & 16) == 16) {
            codedOutputStream2.m24062d0(4, this.f18006p);
        }
        if ((this.f18001k & 8) == 8) {
            codedOutputStream2.m24059a0(5, this.f18005o);
        }
        if ((this.f18001k & 32) == 32) {
            codedOutputStream2.m24059a0(6, this.f18007q);
        }
        aVarM24139y.m24141a(200, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f18000j);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f18008r;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m21047R()) {
            this.f18008r = (byte) 0;
            return false;
        }
        if (m21048S() && !m21042M().isInitialized()) {
            this.f18008r = (byte) 0;
            return false;
        }
        if (m21050U() && !m21044O().isInitialized()) {
            this.f18008r = (byte) 0;
            return false;
        }
        if (m24133s()) {
            this.f18008r = (byte) 1;
            return true;
        }
        this.f18008r = (byte) 0;
        return false;
    }

    public C6547u(GeneratedMessageLite2.c<C6547u, ?> cVar) {
        super(cVar);
        this.f18008r = (byte) -1;
        this.f18009s = -1;
        this.f18000j = cVar.m24126k();
    }

    public C6547u(boolean z9) {
        this.f18008r = (byte) -1;
        this.f18009s = -1;
        this.f18000j = ByteString4.f20256e;
    }

    public C6547u(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        C6543q.c cVarMo20063b;
        this.f18008r = (byte) -1;
        this.f18009s = -1;
        m21036X();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 8) {
                            this.f18001k |= 1;
                            this.f18002l = codedInputStream2.m23999s();
                        } else if (iM23975K != 16) {
                            if (iM23975K == 26) {
                                cVarMo20063b = (this.f18001k & 4) == 4 ? this.f18004n.mo20063b() : null;
                                C6543q c6543q = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                                this.f18004n = c6543q;
                                if (cVarMo20063b != null) {
                                    cVarMo20063b.mo20094l(c6543q);
                                    this.f18004n = cVarMo20063b.m20893u();
                                }
                                this.f18001k |= 4;
                            } else if (iM23975K == 34) {
                                cVarMo20063b = (this.f18001k & 16) == 16 ? this.f18006p.mo20063b() : null;
                                C6543q c6543q2 = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                                this.f18006p = c6543q2;
                                if (cVarMo20063b != null) {
                                    cVarMo20063b.mo20094l(c6543q2);
                                    this.f18006p = cVarMo20063b.m20893u();
                                }
                                this.f18001k |= 16;
                            } else if (iM23975K == 40) {
                                this.f18001k |= 8;
                                this.f18005o = codedInputStream2.m23999s();
                            } else if (iM23975K != 48) {
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                }
                            } else {
                                this.f18001k |= 32;
                                this.f18007q = codedInputStream2.m23999s();
                            }
                        } else {
                            this.f18001k |= 2;
                            this.f18003m = codedInputStream2.m23999s();
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f18000j = bVarM23941r.m23960u();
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
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f18000j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.u$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6547u, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f18010k;

        /* JADX INFO: renamed from: l */
        public int f18011l;

        /* JADX INFO: renamed from: m */
        public int f18012m;

        /* JADX INFO: renamed from: o */
        public int f18014o;

        /* JADX INFO: renamed from: q */
        public int f18016q;

        /* JADX INFO: renamed from: n */
        public C6543q f18013n = C6543q.m20807Y();

        /* JADX INFO: renamed from: p */
        public C6543q f18015p = C6543q.m20807Y();

        public b() {
            m21057x();
        }

        /* JADX INFO: renamed from: w */
        public static b m21056w() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m21058A(C6543q c6543q) {
            if ((this.f18010k & 4) != 4 || this.f18013n == C6543q.m20807Y()) {
                this.f18013n = c6543q;
            } else {
                this.f18013n = C6543q.m20810z0(this.f18013n).mo20094l(c6543q).m20893u();
            }
            this.f18010k |= 4;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m21059B(C6543q c6543q) {
            if ((this.f18010k & 16) != 16 || this.f18015p == C6543q.m20807Y()) {
                this.f18015p = c6543q;
            } else {
                this.f18015p = C6543q.m20810z0(this.f18015p).mo20094l(c6543q).m20893u();
            }
            this.f18010k |= 16;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m21060C(int i9) {
            this.f18010k |= 1;
            this.f18011l = i9;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m21061D(int i9) {
            this.f18010k |= 2;
            this.f18012m = i9;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m21062E(int i9) {
            this.f18010k |= 8;
            this.f18014o = i9;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m21063F(int i9) {
            this.f18010k |= 32;
            this.f18016q = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6547u build() {
            C6547u c6547uM21065u = m21065u();
            if (c6547uM21065u.isInitialized()) {
                return c6547uM21065u;
            }
            throw AbstractMessageLite2.a.m23919i(c6547uM21065u);
        }

        /* JADX INFO: renamed from: u */
        public C6547u m21065u() {
            C6547u c6547u = new C6547u(this);
            int i9 = this.f18010k;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6547u.f18002l = this.f18011l;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6547u.f18003m = this.f18012m;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6547u.f18004n = this.f18013n;
            if ((i9 & 8) == 8) {
                i10 |= 8;
            }
            c6547u.f18005o = this.f18014o;
            if ((i9 & 16) == 16) {
                i10 |= 16;
            }
            c6547u.f18006p = this.f18015p;
            if ((i9 & 32) == 32) {
                i10 |= 32;
            }
            c6547u.f18007q = this.f18016q;
            c6547u.f18001k = i10;
            return c6547u;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m21056w().mo20094l(m21065u());
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6547u c6547u) {
            if (c6547u == C6547u.m21035I()) {
                return this;
            }
            if (c6547u.m21046Q()) {
                m21060C(c6547u.m21040K());
            }
            if (c6547u.m21047R()) {
                m21061D(c6547u.m21041L());
            }
            if (c6547u.m21048S()) {
                m21058A(c6547u.m21042M());
            }
            if (c6547u.m21049T()) {
                m21062E(c6547u.m21043N());
            }
            if (c6547u.m21050U()) {
                m21059B(c6547u.m21044O());
            }
            if (c6547u.m21051V()) {
                m21063F(c6547u.m21045P());
            }
            m24131r(c6547u);
            m24127m(m24126k().m23943b(c6547u.f18000j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6547u c6547u = null;
            try {
                try {
                    C6547u c6547uMo20071b = C6547u.f17999u.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6547uMo20071b != null) {
                        mo20094l(c6547uMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6547u c6547u2 = (C6547u) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6547u = c6547u2;
                        if (c6547u != null) {
                            mo20094l(c6547u);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6547u != null) {
                    mo20094l(c6547u);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m21057x() {
        }
    }
}
