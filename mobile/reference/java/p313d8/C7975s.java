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
import p390k8.Internal3;
import p390k8.InvalidProtocolBufferException2;
import p390k8.MessageLiteOrBuilder2;

/* JADX INFO: renamed from: d8.s */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7975s extends GeneratedMessageLite2.d<C7975s> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: u */
    public static final C7975s f27177u;

    /* JADX INFO: renamed from: v */
    public static InterfaceC9292s<C7975s> f27178v = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f27179j;

    /* JADX INFO: renamed from: k */
    public int f27180k;

    /* JADX INFO: renamed from: l */
    public int f27181l;

    /* JADX INFO: renamed from: m */
    public int f27182m;

    /* JADX INFO: renamed from: n */
    public boolean f27183n;

    /* JADX INFO: renamed from: o */
    public c f27184o;

    /* JADX INFO: renamed from: p */
    public List<C7973q> f27185p;

    /* JADX INFO: renamed from: q */
    public List<Integer> f27186q;

    /* JADX INFO: renamed from: r */
    public int f27187r;

    /* JADX INFO: renamed from: s */
    public byte f27188s;

    /* JADX INFO: renamed from: t */
    public int f27189t;

    /* JADX INFO: renamed from: d8.s$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7975s> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7975s mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7975s(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: d8.s$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: d8.s$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a implements Internal3.b<c> {
            @Override // p390k8.Internal3.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo26553a(int i10) {
                return c.valueOf(i10);
            }
        }

        c(int i10, int i11) {
            this.value = i11;
        }

        @Override // p390k8.Internal3.a
        public final int getNumber() {
            return this.value;
        }

        public static c valueOf(int i10) {
            if (i10 == 0) {
                return IN;
            }
            if (i10 == 1) {
                return OUT;
            }
            if (i10 != 2) {
                return null;
            }
            return INV;
        }
    }

    static {
        C7975s c7975s = new C7975s(true);
        f27177u = c7975s;
        c7975s.m27353Z();
    }

    /* JADX INFO: renamed from: K */
    public static C7975s m27352K() {
        return f27177u;
    }

    /* JADX INFO: renamed from: Z */
    private void m27353Z() {
        this.f27181l = 0;
        this.f27182m = 0;
        this.f27183n = false;
        this.f27184o = c.INV;
        this.f27185p = Collections.emptyList();
        this.f27186q = Collections.emptyList();
    }

    /* JADX INFO: renamed from: a0 */
    public static b m27354a0() {
        return b.m27373w();
    }

    /* JADX INFO: renamed from: b0 */
    public static b m27355b0(C7975s c7975s) {
        return m27354a0().mo26481l(c7975s);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C7975s mo26638a() {
        return f27177u;
    }

    /* JADX INFO: renamed from: M */
    public int m27357M() {
        return this.f27181l;
    }

    /* JADX INFO: renamed from: N */
    public int m27358N() {
        return this.f27182m;
    }

    /* JADX INFO: renamed from: O */
    public boolean m27359O() {
        return this.f27183n;
    }

    /* JADX INFO: renamed from: P */
    public C7973q m27360P(int i10) {
        return this.f27185p.get(i10);
    }

    /* JADX INFO: renamed from: Q */
    public int m27361Q() {
        return this.f27185p.size();
    }

    /* JADX INFO: renamed from: R */
    public List<Integer> m27362R() {
        return this.f27186q;
    }

    /* JADX INFO: renamed from: S */
    public List<C7973q> m27363S() {
        return this.f27185p;
    }

    /* JADX INFO: renamed from: T */
    public c m27364T() {
        return this.f27184o;
    }

    /* JADX INFO: renamed from: U */
    public boolean m27365U() {
        return (this.f27180k & 1) == 1;
    }

    /* JADX INFO: renamed from: V */
    public boolean m27366V() {
        return (this.f27180k & 2) == 2;
    }

    /* JADX INFO: renamed from: W */
    public boolean m27367W() {
        return (this.f27180k & 4) == 4;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m27368Y() {
        return (this.f27180k & 8) == 8;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27189t;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f27180k & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f27181l) : 0;
        if ((this.f27180k & 2) == 2) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f27182m);
        }
        if ((this.f27180k & 4) == 4) {
            iM33970o += CodedOutputStream2.m33956a(3, this.f27183n);
        }
        if ((this.f27180k & 8) == 8) {
            iM33970o += CodedOutputStream2.m33963h(4, this.f27184o.getNumber());
        }
        for (int i11 = 0; i11 < this.f27185p.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(5, this.f27185p.get(i11));
        }
        int iM33971p = 0;
        for (int i12 = 0; i12 < this.f27186q.size(); i12++) {
            iM33971p += CodedOutputStream2.m33971p(this.f27186q.get(i12).intValue());
        }
        int iM33971p2 = iM33970o + iM33971p;
        if (!m27362R().isEmpty()) {
            iM33971p2 = iM33971p2 + 1 + CodedOutputStream2.m33971p(iM33971p);
        }
        this.f27187r = iM33971p;
        int iM34074t = iM33971p2 + m34074t() + this.f27179j.size();
        this.f27189t = iM34074t;
        return iM34074t;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27354a0();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27355b0(this);
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7975s> mo26453e() {
        return f27178v;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f27180k & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f27181l);
        }
        if ((this.f27180k & 2) == 2) {
            codedOutputStream2.m33999a0(2, this.f27182m);
        }
        if ((this.f27180k & 4) == 4) {
            codedOutputStream2.m33984L(3, this.f27183n);
        }
        if ((this.f27180k & 8) == 8) {
            codedOutputStream2.m33991S(4, this.f27184o.getNumber());
        }
        for (int i10 = 0; i10 < this.f27185p.size(); i10++) {
            codedOutputStream2.m34002d0(5, this.f27185p.get(i10));
        }
        if (m27362R().size() > 0) {
            codedOutputStream2.m34013o0(50);
            codedOutputStream2.m34013o0(this.f27187r);
        }
        for (int i11 = 0; i11 < this.f27186q.size(); i11++) {
            codedOutputStream2.m34000b0(this.f27186q.get(i11).intValue());
        }
        aVarM34079y.m34081a(1000, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f27179j);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27188s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m27365U()) {
            this.f27188s = (byte) 0;
            return false;
        }
        if (!m27366V()) {
            this.f27188s = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m27361Q(); i10++) {
            if (!m27360P(i10).isInitialized()) {
                this.f27188s = (byte) 0;
                return false;
            }
        }
        if (m34073r()) {
            this.f27188s = (byte) 1;
            return true;
        }
        this.f27188s = (byte) 0;
        return false;
    }

    public C7975s(GeneratedMessageLite2.c<C7975s, ?> cVar) {
        super(cVar);
        this.f27187r = -1;
        this.f27188s = (byte) -1;
        this.f27189t = -1;
        this.f27179j = cVar.m34066k();
    }

    public C7975s(boolean z9) {
        this.f27187r = -1;
        this.f27188s = (byte) -1;
        this.f27189t = -1;
        this.f27179j = ByteString4.f36577e;
    }

    public C7975s(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27187r = -1;
        this.f27188s = (byte) -1;
        this.f27189t = -1;
        m27353Z();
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
                            this.f27180k |= 1;
                            this.f27181l = codedInputStream2.m33939s();
                        } else if (iM33915K == 16) {
                            this.f27180k |= 2;
                            this.f27182m = codedInputStream2.m33939s();
                        } else if (iM33915K == 24) {
                            this.f27180k |= 4;
                            this.f27183n = codedInputStream2.m33931k();
                        } else if (iM33915K == 32) {
                            int iM33934n = codedInputStream2.m33934n();
                            c cVarValueOf = c.valueOf(iM33934n);
                            if (cVarValueOf == null) {
                                codedOutputStream2M33955J.m34013o0(iM33915K);
                                codedOutputStream2M33955J.m34013o0(iM33934n);
                            } else {
                                this.f27180k |= 8;
                                this.f27184o = cVarValueOf;
                            }
                        } else if (iM33915K == 42) {
                            if ((i10 & 16) != 16) {
                                this.f27185p = new ArrayList();
                                i10 |= 16;
                            }
                            this.f27185p.add((C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2));
                        } else if (iM33915K == 48) {
                            if ((i10 & 32) != 32) {
                                this.f27186q = new ArrayList();
                                i10 |= 32;
                            }
                            this.f27186q.add(Integer.valueOf(codedInputStream2.m33939s()));
                        } else if (iM33915K != 50) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 32) != 32 && codedInputStream2.m33927e() > 0) {
                                this.f27186q = new ArrayList();
                                i10 |= 32;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f27186q.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j);
                        }
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e10) {
                    throw e10.m34102i(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException2(e11.getMessage()).m34102i(this);
                }
            } catch (Throwable th) {
                if ((i10 & 16) == 16) {
                    this.f27185p = Collections.unmodifiableList(this.f27185p);
                }
                if ((i10 & 32) == 32) {
                    this.f27186q = Collections.unmodifiableList(this.f27186q);
                }
                try {
                    codedOutputStream2M33955J.m33982I();
                } catch (IOException unused) {
                } finally {
                    this.f27179j = bVarM33881r.m33900v();
                }
                mo34064l();
                throw th;
            }
        }
        if ((i10 & 16) == 16) {
            this.f27185p = Collections.unmodifiableList(this.f27185p);
        }
        if ((i10 & 32) == 32) {
            this.f27186q = Collections.unmodifiableList(this.f27186q);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27179j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.s$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7975s, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f27190k;

        /* JADX INFO: renamed from: l */
        public int f27191l;

        /* JADX INFO: renamed from: m */
        public int f27192m;

        /* JADX INFO: renamed from: n */
        public boolean f27193n;

        /* JADX INFO: renamed from: o */
        public c f27194o = c.INV;

        /* JADX INFO: renamed from: p */
        public List<C7973q> f27195p = Collections.emptyList();

        /* JADX INFO: renamed from: q */
        public List<Integer> f27196q = Collections.emptyList();

        public b() {
            m27374z();
        }

        /* JADX INFO: renamed from: w */
        public static b m27373w() {
            return new b();
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7975s c7975s) {
            if (c7975s == C7975s.m27352K()) {
                return this;
            }
            if (c7975s.m27365U()) {
                m27377C(c7975s.m27357M());
            }
            if (c7975s.m27366V()) {
                m27378D(c7975s.m27358N());
            }
            if (c7975s.m27367W()) {
                m27379E(c7975s.m27359O());
            }
            if (c7975s.m27368Y()) {
                m27380F(c7975s.m27364T());
            }
            if (!c7975s.f27185p.isEmpty()) {
                if (this.f27195p.isEmpty()) {
                    this.f27195p = c7975s.f27185p;
                    this.f27190k &= -17;
                } else {
                    m27385y();
                    this.f27195p.addAll(c7975s.f27185p);
                }
            }
            if (!c7975s.f27186q.isEmpty()) {
                if (this.f27196q.isEmpty()) {
                    this.f27196q = c7975s.f27186q;
                    this.f27190k &= -33;
                } else {
                    m27384x();
                    this.f27196q.addAll(c7975s.f27186q);
                }
            }
            m34071r(c7975s);
            m34067m(m34066k().m33883b(c7975s.f27179j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7975s c7975s = null;
            try {
                try {
                    C7975s c7975sMo26458d = C7975s.f27178v.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7975sMo26458d != null) {
                        mo26481l(c7975sMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7975s c7975s2 = (C7975s) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7975s = c7975s2;
                        if (c7975s != null) {
                            mo26481l(c7975s);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7975s != null) {
                    mo26481l(c7975s);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: C */
        public b m27377C(int i10) {
            this.f27190k |= 1;
            this.f27191l = i10;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m27378D(int i10) {
            this.f27190k |= 2;
            this.f27192m = i10;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m27379E(boolean z9) {
            this.f27190k |= 4;
            this.f27193n = z9;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m27380F(c cVar) {
            cVar.getClass();
            this.f27190k |= 8;
            this.f27194o = cVar;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7975s build() {
            C7975s c7975sM27382u = m27382u();
            if (c7975sM27382u.isInitialized()) {
                return c7975sM27382u;
            }
            throw AbstractMessageLite2.a.m33859i(c7975sM27382u);
        }

        /* JADX INFO: renamed from: u */
        public C7975s m27382u() {
            C7975s c7975s = new C7975s(this);
            int i10 = this.f27190k;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7975s.f27181l = this.f27191l;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7975s.f27182m = this.f27192m;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7975s.f27183n = this.f27193n;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c7975s.f27184o = this.f27194o;
            if ((this.f27190k & 16) == 16) {
                this.f27195p = Collections.unmodifiableList(this.f27195p);
                this.f27190k &= -17;
            }
            c7975s.f27185p = this.f27195p;
            if ((this.f27190k & 32) == 32) {
                this.f27196q = Collections.unmodifiableList(this.f27196q);
                this.f27190k &= -33;
            }
            c7975s.f27186q = this.f27196q;
            c7975s.f27180k = i11;
            return c7975s;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27373w().mo26481l(m27382u());
        }

        /* JADX INFO: renamed from: x */
        public final void m27384x() {
            if ((this.f27190k & 32) != 32) {
                this.f27196q = new ArrayList(this.f27196q);
                this.f27190k |= 32;
            }
        }

        /* JADX INFO: renamed from: y */
        public final void m27385y() {
            if ((this.f27190k & 16) != 16) {
                this.f27195p = new ArrayList(this.f27195p);
                this.f27190k |= 16;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m27374z() {
        }
    }
}
