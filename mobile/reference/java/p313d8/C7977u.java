package p313d8;

import java.io.IOException;
import p390k8.AbstractMessageLite2;
import p390k8.AbstractParser2;
import p390k8.ByteString4;
import p390k8.CodedInputStream2;
import p390k8.CodedOutputStream2;
import p390k8.ExtensionRegistryLite2;
import p390k8.GeneratedMessageLite2;
import p390k8.InterfaceC9292s;
import p390k8.InvalidProtocolBufferException2;
import p390k8.MessageLiteOrBuilder2;

/* JADX INFO: renamed from: d8.u */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7977u extends GeneratedMessageLite2.d<C7977u> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: t */
    public static final C7977u f27209t;

    /* JADX INFO: renamed from: u */
    public static InterfaceC9292s<C7977u> f27210u = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f27211j;

    /* JADX INFO: renamed from: k */
    public int f27212k;

    /* JADX INFO: renamed from: l */
    public int f27213l;

    /* JADX INFO: renamed from: m */
    public int f27214m;

    /* JADX INFO: renamed from: n */
    public C7973q f27215n;

    /* JADX INFO: renamed from: o */
    public int f27216o;

    /* JADX INFO: renamed from: p */
    public C7973q f27217p;

    /* JADX INFO: renamed from: q */
    public int f27218q;

    /* JADX INFO: renamed from: r */
    public byte f27219r;

    /* JADX INFO: renamed from: s */
    public int f27220s;

    /* JADX INFO: renamed from: d8.u$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7977u> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7977u mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7977u(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7977u c7977u = new C7977u(true);
        f27209t = c7977u;
        c7977u.m27423W();
    }

    /* JADX INFO: renamed from: I */
    public static C7977u m27422I() {
        return f27209t;
    }

    /* JADX INFO: renamed from: W */
    private void m27423W() {
        this.f27213l = 0;
        this.f27214m = 0;
        this.f27215n = C7973q.m27194Y();
        this.f27216o = 0;
        this.f27217p = C7973q.m27194Y();
        this.f27218q = 0;
    }

    /* JADX INFO: renamed from: Y */
    public static b m27424Y() {
        return b.m27443w();
    }

    /* JADX INFO: renamed from: Z */
    public static b m27425Z(C7977u c7977u) {
        return m27424Y().mo26481l(c7977u);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C7977u mo26638a() {
        return f27209t;
    }

    /* JADX INFO: renamed from: K */
    public int m27427K() {
        return this.f27213l;
    }

    /* JADX INFO: renamed from: L */
    public int m27428L() {
        return this.f27214m;
    }

    /* JADX INFO: renamed from: M */
    public C7973q m27429M() {
        return this.f27215n;
    }

    /* JADX INFO: renamed from: N */
    public int m27430N() {
        return this.f27216o;
    }

    /* JADX INFO: renamed from: O */
    public C7973q m27431O() {
        return this.f27217p;
    }

    /* JADX INFO: renamed from: P */
    public int m27432P() {
        return this.f27218q;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m27433Q() {
        return (this.f27212k & 1) == 1;
    }

    /* JADX INFO: renamed from: R */
    public boolean m27434R() {
        return (this.f27212k & 2) == 2;
    }

    /* JADX INFO: renamed from: S */
    public boolean m27435S() {
        return (this.f27212k & 4) == 4;
    }

    /* JADX INFO: renamed from: T */
    public boolean m27436T() {
        return (this.f27212k & 8) == 8;
    }

    /* JADX INFO: renamed from: U */
    public boolean m27437U() {
        return (this.f27212k & 16) == 16;
    }

    /* JADX INFO: renamed from: V */
    public boolean m27438V() {
        return (this.f27212k & 32) == 32;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27424Y();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27425Z(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27220s;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f27212k & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f27213l) : 0;
        if ((this.f27212k & 2) == 2) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f27214m);
        }
        if ((this.f27212k & 4) == 4) {
            iM33970o += CodedOutputStream2.m33974s(3, this.f27215n);
        }
        if ((this.f27212k & 16) == 16) {
            iM33970o += CodedOutputStream2.m33974s(4, this.f27217p);
        }
        if ((this.f27212k & 8) == 8) {
            iM33970o += CodedOutputStream2.m33970o(5, this.f27216o);
        }
        if ((this.f27212k & 32) == 32) {
            iM33970o += CodedOutputStream2.m33970o(6, this.f27218q);
        }
        int iM34074t = iM33970o + m34074t() + this.f27211j.size();
        this.f27220s = iM34074t;
        return iM34074t;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7977u> mo26453e() {
        return f27210u;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f27212k & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f27213l);
        }
        if ((this.f27212k & 2) == 2) {
            codedOutputStream2.m33999a0(2, this.f27214m);
        }
        if ((this.f27212k & 4) == 4) {
            codedOutputStream2.m34002d0(3, this.f27215n);
        }
        if ((this.f27212k & 16) == 16) {
            codedOutputStream2.m34002d0(4, this.f27217p);
        }
        if ((this.f27212k & 8) == 8) {
            codedOutputStream2.m33999a0(5, this.f27216o);
        }
        if ((this.f27212k & 32) == 32) {
            codedOutputStream2.m33999a0(6, this.f27218q);
        }
        aVarM34079y.m34081a(200, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f27211j);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27219r;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m27434R()) {
            this.f27219r = (byte) 0;
            return false;
        }
        if (m27435S() && !m27429M().isInitialized()) {
            this.f27219r = (byte) 0;
            return false;
        }
        if (m27437U() && !m27431O().isInitialized()) {
            this.f27219r = (byte) 0;
            return false;
        }
        if (m34073r()) {
            this.f27219r = (byte) 1;
            return true;
        }
        this.f27219r = (byte) 0;
        return false;
    }

    public C7977u(GeneratedMessageLite2.c<C7977u, ?> cVar) {
        super(cVar);
        this.f27219r = (byte) -1;
        this.f27220s = -1;
        this.f27211j = cVar.m34066k();
    }

    public C7977u(boolean z9) {
        this.f27219r = (byte) -1;
        this.f27220s = -1;
        this.f27211j = ByteString4.f36577e;
    }

    public C7977u(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        C7973q.c cVarMo26450b;
        this.f27219r = (byte) -1;
        this.f27220s = -1;
        m27423W();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K == 8) {
                            this.f27212k |= 1;
                            this.f27213l = codedInputStream2.m33939s();
                        } else if (iM33915K != 16) {
                            if (iM33915K == 26) {
                                cVarMo26450b = (this.f27212k & 4) == 4 ? this.f27215n.mo26450b() : null;
                                C7973q c7973q = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                                this.f27215n = c7973q;
                                if (cVarMo26450b != null) {
                                    cVarMo26450b.mo26481l(c7973q);
                                    this.f27215n = cVarMo26450b.m27280u();
                                }
                                this.f27212k |= 4;
                            } else if (iM33915K == 34) {
                                cVarMo26450b = (this.f27212k & 16) == 16 ? this.f27217p.mo26450b() : null;
                                C7973q c7973q2 = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                                this.f27217p = c7973q2;
                                if (cVarMo26450b != null) {
                                    cVarMo26450b.mo26481l(c7973q2);
                                    this.f27217p = cVarMo26450b.m27280u();
                                }
                                this.f27212k |= 16;
                            } else if (iM33915K == 40) {
                                this.f27212k |= 8;
                                this.f27216o = codedInputStream2.m33939s();
                            } else if (iM33915K != 48) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                this.f27212k |= 32;
                                this.f27218q = codedInputStream2.m33939s();
                            }
                        } else {
                            this.f27212k |= 2;
                            this.f27214m = codedInputStream2.m33939s();
                        }
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e10) {
                    throw e10.m34102i(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException2(e11.getMessage()).m34102i(this);
                }
            } catch (Throwable th) {
                try {
                    codedOutputStream2M33955J.m33982I();
                } catch (IOException unused) {
                } finally {
                    this.f27211j = bVarM33881r.m33900v();
                }
                mo34064l();
                throw th;
            }
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27211j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.u$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7977u, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f27221k;

        /* JADX INFO: renamed from: l */
        public int f27222l;

        /* JADX INFO: renamed from: m */
        public int f27223m;

        /* JADX INFO: renamed from: o */
        public int f27225o;

        /* JADX INFO: renamed from: q */
        public int f27227q;

        /* JADX INFO: renamed from: n */
        public C7973q f27224n = C7973q.m27194Y();

        /* JADX INFO: renamed from: p */
        public C7973q f27226p = C7973q.m27194Y();

        public b() {
            m27444x();
        }

        /* JADX INFO: renamed from: w */
        public static b m27443w() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m27445A(C7973q c7973q) {
            if ((this.f27221k & 4) != 4 || this.f27224n == C7973q.m27194Y()) {
                this.f27224n = c7973q;
            } else {
                this.f27224n = C7973q.m27197z0(this.f27224n).mo26481l(c7973q).m27280u();
            }
            this.f27221k |= 4;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m27446B(C7973q c7973q) {
            if ((this.f27221k & 16) != 16 || this.f27226p == C7973q.m27194Y()) {
                this.f27226p = c7973q;
            } else {
                this.f27226p = C7973q.m27197z0(this.f27226p).mo26481l(c7973q).m27280u();
            }
            this.f27221k |= 16;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m27447C(int i10) {
            this.f27221k |= 1;
            this.f27222l = i10;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m27448D(int i10) {
            this.f27221k |= 2;
            this.f27223m = i10;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m27449E(int i10) {
            this.f27221k |= 8;
            this.f27225o = i10;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m27450F(int i10) {
            this.f27221k |= 32;
            this.f27227q = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7977u build() {
            C7977u c7977uM27452u = m27452u();
            if (c7977uM27452u.isInitialized()) {
                return c7977uM27452u;
            }
            throw AbstractMessageLite2.a.m33859i(c7977uM27452u);
        }

        /* JADX INFO: renamed from: u */
        public C7977u m27452u() {
            C7977u c7977u = new C7977u(this);
            int i10 = this.f27221k;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7977u.f27213l = this.f27222l;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7977u.f27214m = this.f27223m;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7977u.f27215n = this.f27224n;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c7977u.f27216o = this.f27225o;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c7977u.f27217p = this.f27226p;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            c7977u.f27218q = this.f27227q;
            c7977u.f27212k = i11;
            return c7977u;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27443w().mo26481l(m27452u());
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7977u c7977u) {
            if (c7977u == C7977u.m27422I()) {
                return this;
            }
            if (c7977u.m27433Q()) {
                m27447C(c7977u.m27427K());
            }
            if (c7977u.m27434R()) {
                m27448D(c7977u.m27428L());
            }
            if (c7977u.m27435S()) {
                m27445A(c7977u.m27429M());
            }
            if (c7977u.m27436T()) {
                m27449E(c7977u.m27430N());
            }
            if (c7977u.m27437U()) {
                m27446B(c7977u.m27431O());
            }
            if (c7977u.m27438V()) {
                m27450F(c7977u.m27432P());
            }
            m34071r(c7977u);
            m34067m(m34066k().m33883b(c7977u.f27211j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7977u c7977u = null;
            try {
                try {
                    C7977u c7977uMo26458d = C7977u.f27210u.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7977uMo26458d != null) {
                        mo26481l(c7977uMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7977u c7977u2 = (C7977u) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7977u = c7977u2;
                        if (c7977u != null) {
                            mo26481l(c7977u);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7977u != null) {
                    mo26481l(c7977u);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m27444x() {
        }
    }
}
