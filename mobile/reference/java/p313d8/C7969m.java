package p313d8;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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

/* JADX INFO: renamed from: d8.m */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7969m extends GeneratedMessageLite2.d<C7969m> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: r */
    public static final C7969m f27023r;

    /* JADX INFO: renamed from: s */
    public static InterfaceC9292s<C7969m> f27024s = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f27025j;

    /* JADX INFO: renamed from: k */
    public int f27026k;

    /* JADX INFO: renamed from: l */
    public C7972p f27027l;

    /* JADX INFO: renamed from: m */
    public C7971o f27028m;

    /* JADX INFO: renamed from: n */
    public C7968l f27029n;

    /* JADX INFO: renamed from: o */
    public List<C7959c> f27030o;

    /* JADX INFO: renamed from: p */
    public byte f27031p;

    /* JADX INFO: renamed from: q */
    public int f27032q;

    /* JADX INFO: renamed from: d8.m$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7969m> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7969m mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7969m(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7969m c7969m = new C7969m(true);
        f27023r = c7969m;
        c7969m.m26998S();
    }

    /* JADX INFO: renamed from: K */
    public static C7969m m26997K() {
        return f27023r;
    }

    /* JADX INFO: renamed from: S */
    private void m26998S() {
        this.f27027l = C7972p.m27159u();
        this.f27028m = C7971o.m27108u();
        this.f27029n = C7968l.m26955K();
        this.f27030o = Collections.emptyList();
    }

    /* JADX INFO: renamed from: T */
    public static b m26999T() {
        return b.m27016w();
    }

    /* JADX INFO: renamed from: U */
    public static b m27000U(C7969m c7969m) {
        return m26999T().mo26481l(c7969m);
    }

    /* JADX INFO: renamed from: W */
    public static C7969m m27001W(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f27024s.mo33862c(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: H */
    public C7959c m27002H(int i10) {
        return this.f27030o.get(i10);
    }

    /* JADX INFO: renamed from: I */
    public int m27003I() {
        return this.f27030o.size();
    }

    /* JADX INFO: renamed from: J */
    public List<C7959c> m27004J() {
        return this.f27030o;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C7969m mo26638a() {
        return f27023r;
    }

    /* JADX INFO: renamed from: M */
    public C7968l m27006M() {
        return this.f27029n;
    }

    /* JADX INFO: renamed from: N */
    public C7971o m27007N() {
        return this.f27028m;
    }

    /* JADX INFO: renamed from: O */
    public C7972p m27008O() {
        return this.f27027l;
    }

    /* JADX INFO: renamed from: P */
    public boolean m27009P() {
        return (this.f27026k & 4) == 4;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m27010Q() {
        return (this.f27026k & 2) == 2;
    }

    /* JADX INFO: renamed from: R */
    public boolean m27011R() {
        return (this.f27026k & 1) == 1;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26999T();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27000U(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27032q;
        if (i10 != -1) {
            return i10;
        }
        int iM33974s = (this.f27026k & 1) == 1 ? CodedOutputStream2.m33974s(1, this.f27027l) : 0;
        if ((this.f27026k & 2) == 2) {
            iM33974s += CodedOutputStream2.m33974s(2, this.f27028m);
        }
        if ((this.f27026k & 4) == 4) {
            iM33974s += CodedOutputStream2.m33974s(3, this.f27029n);
        }
        for (int i11 = 0; i11 < this.f27030o.size(); i11++) {
            iM33974s += CodedOutputStream2.m33974s(4, this.f27030o.get(i11));
        }
        int iM34074t = iM33974s + m34074t() + this.f27025j.size();
        this.f27032q = iM34074t;
        return iM34074t;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7969m> mo26453e() {
        return f27024s;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f27026k & 1) == 1) {
            codedOutputStream2.m34002d0(1, this.f27027l);
        }
        if ((this.f27026k & 2) == 2) {
            codedOutputStream2.m34002d0(2, this.f27028m);
        }
        if ((this.f27026k & 4) == 4) {
            codedOutputStream2.m34002d0(3, this.f27029n);
        }
        for (int i10 = 0; i10 < this.f27030o.size(); i10++) {
            codedOutputStream2.m34002d0(4, this.f27030o.get(i10));
        }
        aVarM34079y.m34081a(200, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f27025j);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27031p;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (m27010Q() && !m27007N().isInitialized()) {
            this.f27031p = (byte) 0;
            return false;
        }
        if (m27009P() && !m27006M().isInitialized()) {
            this.f27031p = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m27003I(); i10++) {
            if (!m27002H(i10).isInitialized()) {
                this.f27031p = (byte) 0;
                return false;
            }
        }
        if (m34073r()) {
            this.f27031p = (byte) 1;
            return true;
        }
        this.f27031p = (byte) 0;
        return false;
    }

    public C7969m(GeneratedMessageLite2.c<C7969m, ?> cVar) {
        super(cVar);
        this.f27031p = (byte) -1;
        this.f27032q = -1;
        this.f27025j = cVar.m34066k();
    }

    public C7969m(boolean z9) {
        this.f27031p = (byte) -1;
        this.f27032q = -1;
        this.f27025j = ByteString4.f36577e;
    }

    public C7969m(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27031p = (byte) -1;
        this.f27032q = -1;
        m26998S();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        char c10 = 0;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K == 10) {
                            C7972p.b bVarMo26450b = (this.f27026k & 1) == 1 ? this.f27027l.mo26450b() : null;
                            C7972p c7972p = (C7972p) codedInputStream2.m33941u(C7972p.f27096n, extensionRegistryLite2);
                            this.f27027l = c7972p;
                            if (bVarMo26450b != null) {
                                bVarMo26450b.mo26481l(c7972p);
                                this.f27027l = bVarMo26450b.m27172p();
                            }
                            this.f27026k |= 1;
                        } else if (iM33915K == 18) {
                            C7971o.b bVarMo26450b2 = (this.f27026k & 2) == 2 ? this.f27028m.mo26450b() : null;
                            C7971o c7971o = (C7971o) codedInputStream2.m33941u(C7971o.f27075n, extensionRegistryLite2);
                            this.f27028m = c7971o;
                            if (bVarMo26450b2 != null) {
                                bVarMo26450b2.mo26481l(c7971o);
                                this.f27028m = bVarMo26450b2.m27121p();
                            }
                            this.f27026k |= 2;
                        } else if (iM33915K == 26) {
                            C7968l.b bVarMo26450b3 = (this.f27026k & 4) == 4 ? this.f27029n.mo26450b() : null;
                            C7968l c7968l = (C7968l) codedInputStream2.m33941u(C7968l.f27007t, extensionRegistryLite2);
                            this.f27029n = c7968l;
                            if (bVarMo26450b3 != null) {
                                bVarMo26450b3.mo26481l(c7968l);
                                this.f27029n = bVarMo26450b3.m26988u();
                            }
                            this.f27026k |= 4;
                        } else if (iM33915K != 34) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            int i10 = (c10 == true ? 1 : 0) & '\b';
                            c10 = c10;
                            if (i10 != 8) {
                                this.f27030o = new ArrayList();
                                c10 = '\b';
                            }
                            this.f27030o.add((C7959c) codedInputStream2.m33941u(C7959c.f26844S, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (((c10 == true ? 1 : 0) & '\b') == 8) {
                        this.f27030o = Collections.unmodifiableList(this.f27030o);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27025j = bVarM33881r.m33900v();
                    }
                    mo34064l();
                    throw th;
                }
            } catch (InvalidProtocolBufferException2 e10) {
                throw e10.m34102i(this);
            } catch (IOException e11) {
                throw new InvalidProtocolBufferException2(e11.getMessage()).m34102i(this);
            }
        }
        if (((c10 == true ? 1 : 0) & '\b') == 8) {
            this.f27030o = Collections.unmodifiableList(this.f27030o);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27025j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.m$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7969m, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f27033k;

        /* JADX INFO: renamed from: l */
        public C7972p f27034l = C7972p.m27159u();

        /* JADX INFO: renamed from: m */
        public C7971o f27035m = C7971o.m27108u();

        /* JADX INFO: renamed from: n */
        public C7968l f27036n = C7968l.m26955K();

        /* JADX INFO: renamed from: o */
        public List<C7959c> f27037o = Collections.emptyList();

        public b() {
            m27017y();
        }

        /* JADX INFO: renamed from: w */
        public static b m27016w() {
            return new b();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7969m c7969m = null;
            try {
                try {
                    C7969m c7969mMo26458d = C7969m.f27024s.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7969mMo26458d != null) {
                        mo26481l(c7969mMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7969m c7969m2 = (C7969m) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7969m = c7969m2;
                        if (c7969m != null) {
                            mo26481l(c7969m);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7969m != null) {
                    mo26481l(c7969m);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: B */
        public b m27019B(C7968l c7968l) {
            if ((this.f27033k & 4) != 4 || this.f27036n == C7968l.m26955K()) {
                this.f27036n = c7968l;
            } else {
                this.f27036n = C7968l.m26958c0(this.f27036n).mo26481l(c7968l).m26988u();
            }
            this.f27033k |= 4;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m27020C(C7971o c7971o) {
            if ((this.f27033k & 2) != 2 || this.f27035m == C7971o.m27108u()) {
                this.f27035m = c7971o;
            } else {
                this.f27035m = C7971o.m27111z(this.f27035m).mo26481l(c7971o).m27121p();
            }
            this.f27033k |= 2;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m27021D(C7972p c7972p) {
            if ((this.f27033k & 1) != 1 || this.f27034l == C7972p.m27159u()) {
                this.f27034l = c7972p;
            } else {
                this.f27034l = C7972p.m27162z(this.f27034l).mo26481l(c7972p).m27172p();
            }
            this.f27033k |= 1;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7969m build() {
            C7969m c7969mM27023u = m27023u();
            if (c7969mM27023u.isInitialized()) {
                return c7969mM27023u;
            }
            throw AbstractMessageLite2.a.m33859i(c7969mM27023u);
        }

        /* JADX INFO: renamed from: u */
        public C7969m m27023u() {
            C7969m c7969m = new C7969m(this);
            int i10 = this.f27033k;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7969m.f27027l = this.f27034l;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7969m.f27028m = this.f27035m;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7969m.f27029n = this.f27036n;
            if ((this.f27033k & 8) == 8) {
                this.f27037o = Collections.unmodifiableList(this.f27037o);
                this.f27033k &= -9;
            }
            c7969m.f27030o = this.f27037o;
            c7969m.f27026k = i11;
            return c7969m;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27016w().mo26481l(m27023u());
        }

        /* JADX INFO: renamed from: x */
        public final void m27025x() {
            if ((this.f27033k & 8) != 8) {
                this.f27037o = new ArrayList(this.f27037o);
                this.f27033k |= 8;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7969m c7969m) {
            if (c7969m == C7969m.m26997K()) {
                return this;
            }
            if (c7969m.m27011R()) {
                m27021D(c7969m.m27008O());
            }
            if (c7969m.m27010Q()) {
                m27020C(c7969m.m27007N());
            }
            if (c7969m.m27009P()) {
                m27019B(c7969m.m27006M());
            }
            if (!c7969m.f27030o.isEmpty()) {
                if (this.f27037o.isEmpty()) {
                    this.f27037o = c7969m.f27030o;
                    this.f27033k &= -9;
                } else {
                    m27025x();
                    this.f27037o.addAll(c7969m.f27030o);
                }
            }
            m34071r(c7969m);
            m34067m(m34066k().m33883b(c7969m.f27025j));
            return this;
        }

        /* JADX INFO: renamed from: y */
        private void m27017y() {
        }
    }
}
