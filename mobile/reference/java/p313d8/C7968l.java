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

/* JADX INFO: renamed from: d8.l */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7968l extends GeneratedMessageLite2.d<C7968l> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: s */
    public static final C7968l f27006s;

    /* JADX INFO: renamed from: t */
    public static InterfaceC9292s<C7968l> f27007t = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f27008j;

    /* JADX INFO: renamed from: k */
    public int f27009k;

    /* JADX INFO: renamed from: l */
    public List<C7965i> f27010l;

    /* JADX INFO: renamed from: m */
    public List<C7970n> f27011m;

    /* JADX INFO: renamed from: n */
    public List<C7974r> f27012n;

    /* JADX INFO: renamed from: o */
    public C7976t f27013o;

    /* JADX INFO: renamed from: p */
    public C7979w f27014p;

    /* JADX INFO: renamed from: q */
    public byte f27015q;

    /* JADX INFO: renamed from: r */
    public int f27016r;

    /* JADX INFO: renamed from: d8.l$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7968l> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7968l mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7968l(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7968l c7968l = new C7968l(true);
        f27006s = c7968l;
        c7968l.m26956a0();
    }

    /* JADX INFO: renamed from: K */
    public static C7968l m26955K() {
        return f27006s;
    }

    /* JADX INFO: renamed from: a0 */
    private void m26956a0() {
        this.f27010l = Collections.emptyList();
        this.f27011m = Collections.emptyList();
        this.f27012n = Collections.emptyList();
        this.f27013o = C7976t.m27395w();
        this.f27014p = C7979w.m27502u();
    }

    /* JADX INFO: renamed from: b0 */
    public static b m26957b0() {
        return b.m26979w();
    }

    /* JADX INFO: renamed from: c0 */
    public static b m26958c0(C7968l c7968l) {
        return m26957b0().mo26481l(c7968l);
    }

    /* JADX INFO: renamed from: e0 */
    public static C7968l m26959e0(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f27007t.mo33862c(inputStream, extensionRegistryLite2);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C7968l mo26638a() {
        return f27006s;
    }

    /* JADX INFO: renamed from: M */
    public C7965i m26961M(int i10) {
        return this.f27010l.get(i10);
    }

    /* JADX INFO: renamed from: N */
    public int m26962N() {
        return this.f27010l.size();
    }

    /* JADX INFO: renamed from: O */
    public List<C7965i> m26963O() {
        return this.f27010l;
    }

    /* JADX INFO: renamed from: P */
    public C7970n m26964P(int i10) {
        return this.f27011m.get(i10);
    }

    /* JADX INFO: renamed from: Q */
    public int m26965Q() {
        return this.f27011m.size();
    }

    /* JADX INFO: renamed from: R */
    public List<C7970n> m26966R() {
        return this.f27011m;
    }

    /* JADX INFO: renamed from: S */
    public C7974r m26967S(int i10) {
        return this.f27012n.get(i10);
    }

    /* JADX INFO: renamed from: T */
    public int m26968T() {
        return this.f27012n.size();
    }

    /* JADX INFO: renamed from: U */
    public List<C7974r> m26969U() {
        return this.f27012n;
    }

    /* JADX INFO: renamed from: V */
    public C7976t m26970V() {
        return this.f27013o;
    }

    /* JADX INFO: renamed from: W */
    public C7979w m26971W() {
        return this.f27014p;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m26972Y() {
        return (this.f27009k & 1) == 1;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m26973Z() {
        return (this.f27009k & 2) == 2;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27016r;
        if (i10 != -1) {
            return i10;
        }
        int iM33974s = 0;
        for (int i11 = 0; i11 < this.f27010l.size(); i11++) {
            iM33974s += CodedOutputStream2.m33974s(3, this.f27010l.get(i11));
        }
        for (int i12 = 0; i12 < this.f27011m.size(); i12++) {
            iM33974s += CodedOutputStream2.m33974s(4, this.f27011m.get(i12));
        }
        for (int i13 = 0; i13 < this.f27012n.size(); i13++) {
            iM33974s += CodedOutputStream2.m33974s(5, this.f27012n.get(i13));
        }
        if ((this.f27009k & 1) == 1) {
            iM33974s += CodedOutputStream2.m33974s(30, this.f27013o);
        }
        if ((this.f27009k & 2) == 2) {
            iM33974s += CodedOutputStream2.m33974s(32, this.f27014p);
        }
        int iM34074t = iM33974s + m34074t() + this.f27008j.size();
        this.f27016r = iM34074t;
        return iM34074t;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26957b0();
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7968l> mo26453e() {
        return f27007t;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        for (int i10 = 0; i10 < this.f27010l.size(); i10++) {
            codedOutputStream2.m34002d0(3, this.f27010l.get(i10));
        }
        for (int i11 = 0; i11 < this.f27011m.size(); i11++) {
            codedOutputStream2.m34002d0(4, this.f27011m.get(i11));
        }
        for (int i12 = 0; i12 < this.f27012n.size(); i12++) {
            codedOutputStream2.m34002d0(5, this.f27012n.get(i12));
        }
        if ((this.f27009k & 1) == 1) {
            codedOutputStream2.m34002d0(30, this.f27013o);
        }
        if ((this.f27009k & 2) == 2) {
            codedOutputStream2.m34002d0(32, this.f27014p);
        }
        aVarM34079y.m34081a(200, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f27008j);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26958c0(this);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27015q;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m26962N(); i10++) {
            if (!m26961M(i10).isInitialized()) {
                this.f27015q = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m26965Q(); i11++) {
            if (!m26964P(i11).isInitialized()) {
                this.f27015q = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m26968T(); i12++) {
            if (!m26967S(i12).isInitialized()) {
                this.f27015q = (byte) 0;
                return false;
            }
        }
        if (m26972Y() && !m26970V().isInitialized()) {
            this.f27015q = (byte) 0;
            return false;
        }
        if (m34073r()) {
            this.f27015q = (byte) 1;
            return true;
        }
        this.f27015q = (byte) 0;
        return false;
    }

    public C7968l(GeneratedMessageLite2.c<C7968l, ?> cVar) {
        super(cVar);
        this.f27015q = (byte) -1;
        this.f27016r = -1;
        this.f27008j = cVar.m34066k();
    }

    public C7968l(boolean z9) {
        this.f27015q = (byte) -1;
        this.f27016r = -1;
        this.f27008j = ByteString4.f36577e;
    }

    public C7968l(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27015q = (byte) -1;
        this.f27016r = -1;
        m26956a0();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        int i10 = 0;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.f27010l = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.f27010l.add((C7965i) codedInputStream2.m33941u(C7965i.f26971D, extensionRegistryLite2));
                        } else if (iM33915K == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.f27011m = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.f27011m.add((C7970n) codedInputStream2.m33941u(C7970n.f27039D, extensionRegistryLite2));
                        } else if (iM33915K != 42) {
                            if (iM33915K == 242) {
                                C7976t.b bVarM27399G = (this.f27009k & 1) == 1 ? this.f27013o.mo26450b() : null;
                                C7976t c7976t = (C7976t) codedInputStream2.m33941u(C7976t.f27199p, extensionRegistryLite2);
                                this.f27013o = c7976t;
                                if (bVarM27399G != null) {
                                    bVarM27399G.mo26481l(c7976t);
                                    this.f27013o = bVarM27399G.m27408p();
                                }
                                this.f27009k |= 1;
                            } else if (iM33915K != 258) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                C7979w.b bVarM27507B = (this.f27009k & 2) == 2 ? this.f27014p.mo26450b() : null;
                                C7979w c7979w = (C7979w) codedInputStream2.m33941u(C7979w.f27248n, extensionRegistryLite2);
                                this.f27014p = c7979w;
                                if (bVarM27507B != null) {
                                    bVarM27507B.mo26481l(c7979w);
                                    this.f27014p = bVarM27507B.m27515p();
                                }
                                this.f27009k |= 2;
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f27012n = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f27012n.add((C7974r) codedInputStream2.m33941u(C7974r.f27153x, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (((i10 == true ? 1 : 0) & 1) == 1) {
                        this.f27010l = Collections.unmodifiableList(this.f27010l);
                    }
                    if (((i10 == true ? 1 : 0) & 2) == 2) {
                        this.f27011m = Collections.unmodifiableList(this.f27011m);
                    }
                    if (((i10 == true ? 1 : 0) & 4) == 4) {
                        this.f27012n = Collections.unmodifiableList(this.f27012n);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27008j = bVarM33881r.m33900v();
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
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.f27010l = Collections.unmodifiableList(this.f27010l);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.f27011m = Collections.unmodifiableList(this.f27011m);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f27012n = Collections.unmodifiableList(this.f27012n);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27008j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.l$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7968l, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f27017k;

        /* JADX INFO: renamed from: l */
        public List<C7965i> f27018l = Collections.emptyList();

        /* JADX INFO: renamed from: m */
        public List<C7970n> f27019m = Collections.emptyList();

        /* JADX INFO: renamed from: n */
        public List<C7974r> f27020n = Collections.emptyList();

        /* JADX INFO: renamed from: o */
        public C7976t f27021o = C7976t.m27395w();

        /* JADX INFO: renamed from: p */
        public C7979w f27022p = C7979w.m27502u();

        public b() {
            m26977A();
        }

        /* JADX INFO: renamed from: w */
        public static b m26979w() {
            return new b();
        }

        /* JADX INFO: renamed from: x */
        private void m26980x() {
            if ((this.f27017k & 1) != 1) {
                this.f27018l = new ArrayList(this.f27018l);
                this.f27017k |= 1;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m26981y() {
            if ((this.f27017k & 2) != 2) {
                this.f27019m = new ArrayList(this.f27019m);
                this.f27017k |= 2;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m26982z() {
            if ((this.f27017k & 4) != 4) {
                this.f27020n = new ArrayList(this.f27020n);
                this.f27017k |= 4;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7968l c7968l) {
            if (c7968l == C7968l.m26955K()) {
                return this;
            }
            if (!c7968l.f27010l.isEmpty()) {
                if (this.f27018l.isEmpty()) {
                    this.f27018l = c7968l.f27010l;
                    this.f27017k &= -2;
                } else {
                    m26980x();
                    this.f27018l.addAll(c7968l.f27010l);
                }
            }
            if (!c7968l.f27011m.isEmpty()) {
                if (this.f27019m.isEmpty()) {
                    this.f27019m = c7968l.f27011m;
                    this.f27017k &= -3;
                } else {
                    m26981y();
                    this.f27019m.addAll(c7968l.f27011m);
                }
            }
            if (!c7968l.f27012n.isEmpty()) {
                if (this.f27020n.isEmpty()) {
                    this.f27020n = c7968l.f27012n;
                    this.f27017k &= -5;
                } else {
                    m26982z();
                    this.f27020n.addAll(c7968l.f27012n);
                }
            }
            if (c7968l.m26972Y()) {
                m26985D(c7968l.m26970V());
            }
            if (c7968l.m26973Z()) {
                m26986E(c7968l.m26971W());
            }
            m34071r(c7968l);
            m34067m(m34066k().m33883b(c7968l.f27008j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7968l c7968l = null;
            try {
                try {
                    C7968l c7968lMo26458d = C7968l.f27007t.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7968lMo26458d != null) {
                        mo26481l(c7968lMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7968l c7968l2 = (C7968l) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7968l = c7968l2;
                        if (c7968l != null) {
                            mo26481l(c7968l);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7968l != null) {
                    mo26481l(c7968l);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: D */
        public b m26985D(C7976t c7976t) {
            if ((this.f27017k & 8) != 8 || this.f27021o == C7976t.m27395w()) {
                this.f27021o = c7976t;
            } else {
                this.f27021o = C7976t.m27389E(this.f27021o).mo26481l(c7976t).m27408p();
            }
            this.f27017k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m26986E(C7979w c7979w) {
            if ((this.f27017k & 16) != 16 || this.f27022p == C7979w.m27502u()) {
                this.f27022p = c7979w;
            } else {
                this.f27022p = C7979w.m27505z(this.f27022p).mo26481l(c7979w).m27515p();
            }
            this.f27017k |= 16;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7968l build() {
            C7968l c7968lM26988u = m26988u();
            if (c7968lM26988u.isInitialized()) {
                return c7968lM26988u;
            }
            throw AbstractMessageLite2.a.m33859i(c7968lM26988u);
        }

        /* JADX INFO: renamed from: u */
        public C7968l m26988u() {
            C7968l c7968l = new C7968l(this);
            int i10 = this.f27017k;
            if ((i10 & 1) == 1) {
                this.f27018l = Collections.unmodifiableList(this.f27018l);
                this.f27017k &= -2;
            }
            c7968l.f27010l = this.f27018l;
            if ((this.f27017k & 2) == 2) {
                this.f27019m = Collections.unmodifiableList(this.f27019m);
                this.f27017k &= -3;
            }
            c7968l.f27011m = this.f27019m;
            if ((this.f27017k & 4) == 4) {
                this.f27020n = Collections.unmodifiableList(this.f27020n);
                this.f27017k &= -5;
            }
            c7968l.f27012n = this.f27020n;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            c7968l.f27013o = this.f27021o;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            c7968l.f27014p = this.f27022p;
            c7968l.f27009k = i11;
            return c7968l;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26979w().mo26481l(m26988u());
        }

        /* JADX INFO: renamed from: A */
        private void m26977A() {
        }
    }
}
