package p313d8;

import java.io.IOException;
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

/* JADX INFO: renamed from: d8.d */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7960d extends GeneratedMessageLite2.d<C7960d> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: q */
    public static final C7960d f26904q;

    /* JADX INFO: renamed from: r */
    public static InterfaceC9292s<C7960d> f26905r = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f26906j;

    /* JADX INFO: renamed from: k */
    public int f26907k;

    /* JADX INFO: renamed from: l */
    public int f26908l;

    /* JADX INFO: renamed from: m */
    public List<C7977u> f26909m;

    /* JADX INFO: renamed from: n */
    public List<Integer> f26910n;

    /* JADX INFO: renamed from: o */
    public byte f26911o;

    /* JADX INFO: renamed from: p */
    public int f26912p;

    /* JADX INFO: renamed from: d8.d$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7960d> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7960d mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7960d(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7960d c7960d = new C7960d(true);
        f26904q = c7960d;
        c7960d.m26711P();
    }

    /* JADX INFO: renamed from: H */
    public static C7960d m26710H() {
        return f26904q;
    }

    /* JADX INFO: renamed from: P */
    private void m26711P() {
        this.f26908l = 6;
        this.f26909m = Collections.emptyList();
        this.f26910n = Collections.emptyList();
    }

    /* JADX INFO: renamed from: Q */
    public static b m26712Q() {
        return b.m26725w();
    }

    /* JADX INFO: renamed from: R */
    public static b m26713R(C7960d c7960d) {
        return m26712Q().mo26481l(c7960d);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public C7960d mo26638a() {
        return f26904q;
    }

    /* JADX INFO: renamed from: J */
    public int m26715J() {
        return this.f26908l;
    }

    /* JADX INFO: renamed from: K */
    public C7977u m26716K(int i10) {
        return this.f26909m.get(i10);
    }

    /* JADX INFO: renamed from: L */
    public int m26717L() {
        return this.f26909m.size();
    }

    /* JADX INFO: renamed from: M */
    public List<C7977u> m26718M() {
        return this.f26909m;
    }

    /* JADX INFO: renamed from: N */
    public List<Integer> m26719N() {
        return this.f26910n;
    }

    /* JADX INFO: renamed from: O */
    public boolean m26720O() {
        return (this.f26907k & 1) == 1;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26712Q();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26713R(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26912p;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f26907k & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f26908l) : 0;
        for (int i11 = 0; i11 < this.f26909m.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(2, this.f26909m.get(i11));
        }
        int iM33971p = 0;
        for (int i12 = 0; i12 < this.f26910n.size(); i12++) {
            iM33971p += CodedOutputStream2.m33971p(this.f26910n.get(i12).intValue());
        }
        int size = iM33970o + iM33971p + (m26719N().size() * 2) + m34074t() + this.f26906j.size();
        this.f26912p = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7960d> mo26453e() {
        return f26905r;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f26907k & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f26908l);
        }
        for (int i10 = 0; i10 < this.f26909m.size(); i10++) {
            codedOutputStream2.m34002d0(2, this.f26909m.get(i10));
        }
        for (int i11 = 0; i11 < this.f26910n.size(); i11++) {
            codedOutputStream2.m33999a0(31, this.f26910n.get(i11).intValue());
        }
        aVarM34079y.m34081a(19000, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f26906j);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26911o;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m26717L(); i10++) {
            if (!m26716K(i10).isInitialized()) {
                this.f26911o = (byte) 0;
                return false;
            }
        }
        if (m34073r()) {
            this.f26911o = (byte) 1;
            return true;
        }
        this.f26911o = (byte) 0;
        return false;
    }

    public C7960d(GeneratedMessageLite2.c<C7960d, ?> cVar) {
        super(cVar);
        this.f26911o = (byte) -1;
        this.f26912p = -1;
        this.f26906j = cVar.m34066k();
    }

    public C7960d(boolean z9) {
        this.f26911o = (byte) -1;
        this.f26912p = -1;
        this.f26906j = ByteString4.f36577e;
    }

    public C7960d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f26911o = (byte) -1;
        this.f26912p = -1;
        m26711P();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        int i10 = 0;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K == 8) {
                            this.f26907k |= 1;
                            this.f26908l = codedInputStream2.m33939s();
                        } else if (iM33915K == 18) {
                            if ((i10 & 2) != 2) {
                                this.f26909m = new ArrayList();
                                i10 |= 2;
                            }
                            this.f26909m.add((C7977u) codedInputStream2.m33941u(C7977u.f27210u, extensionRegistryLite2));
                        } else if (iM33915K == 248) {
                            if ((i10 & 4) != 4) {
                                this.f26910n = new ArrayList();
                                i10 |= 4;
                            }
                            this.f26910n.add(Integer.valueOf(codedInputStream2.m33939s()));
                        } else if (iM33915K != 250) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 4) != 4 && codedInputStream2.m33927e() > 0) {
                                this.f26910n = new ArrayList();
                                i10 |= 4;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26910n.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j);
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((i10 & 2) == 2) {
                        this.f26909m = Collections.unmodifiableList(this.f26909m);
                    }
                    if ((i10 & 4) == 4) {
                        this.f26910n = Collections.unmodifiableList(this.f26910n);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f26906j = bVarM33881r.m33900v();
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
        if ((i10 & 2) == 2) {
            this.f26909m = Collections.unmodifiableList(this.f26909m);
        }
        if ((i10 & 4) == 4) {
            this.f26910n = Collections.unmodifiableList(this.f26910n);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26906j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.d$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7960d, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f26913k;

        /* JADX INFO: renamed from: l */
        public int f26914l = 6;

        /* JADX INFO: renamed from: m */
        public List<C7977u> f26915m = Collections.emptyList();

        /* JADX INFO: renamed from: n */
        public List<Integer> f26916n = Collections.emptyList();

        public b() {
            m26727z();
        }

        /* JADX INFO: renamed from: w */
        public static b m26725w() {
            return new b();
        }

        /* JADX INFO: renamed from: y */
        private void m26726y() {
            if ((this.f26913k & 4) != 4) {
                this.f26916n = new ArrayList(this.f26916n);
                this.f26913k |= 4;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7960d c7960d) {
            if (c7960d == C7960d.m26710H()) {
                return this;
            }
            if (c7960d.m26720O()) {
                m26730C(c7960d.m26715J());
            }
            if (!c7960d.f26909m.isEmpty()) {
                if (this.f26915m.isEmpty()) {
                    this.f26915m = c7960d.f26909m;
                    this.f26913k &= -3;
                } else {
                    m26734x();
                    this.f26915m.addAll(c7960d.f26909m);
                }
            }
            if (!c7960d.f26910n.isEmpty()) {
                if (this.f26916n.isEmpty()) {
                    this.f26916n = c7960d.f26910n;
                    this.f26913k &= -5;
                } else {
                    m26726y();
                    this.f26916n.addAll(c7960d.f26910n);
                }
            }
            m34071r(c7960d);
            m34067m(m34066k().m33883b(c7960d.f26906j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7960d c7960d = null;
            try {
                try {
                    C7960d c7960dMo26458d = C7960d.f26905r.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7960dMo26458d != null) {
                        mo26481l(c7960dMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7960d c7960d2 = (C7960d) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7960d = c7960d2;
                        if (c7960d != null) {
                            mo26481l(c7960d);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7960d != null) {
                    mo26481l(c7960d);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: C */
        public b m26730C(int i10) {
            this.f26913k |= 1;
            this.f26914l = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7960d build() {
            C7960d c7960dM26732u = m26732u();
            if (c7960dM26732u.isInitialized()) {
                return c7960dM26732u;
            }
            throw AbstractMessageLite2.a.m33859i(c7960dM26732u);
        }

        /* JADX INFO: renamed from: u */
        public C7960d m26732u() {
            C7960d c7960d = new C7960d(this);
            int i10 = (this.f26913k & 1) != 1 ? 0 : 1;
            c7960d.f26908l = this.f26914l;
            if ((this.f26913k & 2) == 2) {
                this.f26915m = Collections.unmodifiableList(this.f26915m);
                this.f26913k &= -3;
            }
            c7960d.f26909m = this.f26915m;
            if ((this.f26913k & 4) == 4) {
                this.f26916n = Collections.unmodifiableList(this.f26916n);
                this.f26913k &= -5;
            }
            c7960d.f26910n = this.f26916n;
            c7960d.f26907k = i10;
            return c7960d;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26725w().mo26481l(m26732u());
        }

        /* JADX INFO: renamed from: x */
        public final void m26734x() {
            if ((this.f26913k & 2) != 2) {
                this.f26915m = new ArrayList(this.f26915m);
                this.f26913k |= 2;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m26727z() {
        }
    }
}
