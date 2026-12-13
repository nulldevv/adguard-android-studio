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

/* JADX INFO: renamed from: d8.h */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7964h extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: t */
    public static final C7964h f26949t;

    /* JADX INFO: renamed from: u */
    public static InterfaceC9292s<C7964h> f26950u = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f26951i;

    /* JADX INFO: renamed from: j */
    public int f26952j;

    /* JADX INFO: renamed from: k */
    public int f26953k;

    /* JADX INFO: renamed from: l */
    public int f26954l;

    /* JADX INFO: renamed from: m */
    public c f26955m;

    /* JADX INFO: renamed from: n */
    public C7973q f26956n;

    /* JADX INFO: renamed from: o */
    public int f26957o;

    /* JADX INFO: renamed from: p */
    public List<C7964h> f26958p;

    /* JADX INFO: renamed from: q */
    public List<C7964h> f26959q;

    /* JADX INFO: renamed from: r */
    public byte f26960r;

    /* JADX INFO: renamed from: s */
    public int f26961s;

    /* JADX INFO: renamed from: d8.h$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7964h> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7964h mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7964h(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: d8.h$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: d8.h$c$a */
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
                return TRUE;
            }
            if (i10 == 1) {
                return FALSE;
            }
            if (i10 != 2) {
                return null;
            }
            return NULL;
        }
    }

    static {
        C7964h c7964h = new C7964h(true);
        f26949t = c7964h;
        c7964h.m26817R();
    }

    /* JADX INFO: renamed from: F */
    public static C7964h m26816F() {
        return f26949t;
    }

    /* JADX INFO: renamed from: R */
    private void m26817R() {
        this.f26953k = 0;
        this.f26954l = 0;
        this.f26955m = c.TRUE;
        this.f26956n = C7973q.m27194Y();
        this.f26957o = 0;
        this.f26958p = Collections.emptyList();
        this.f26959q = Collections.emptyList();
    }

    /* JADX INFO: renamed from: S */
    public static b m26818S() {
        return b.m26847r();
    }

    /* JADX INFO: renamed from: T */
    public static b m26819T(C7964h c7964h) {
        return m26818S().mo26481l(c7964h);
    }

    /* JADX INFO: renamed from: C */
    public C7964h m26829C(int i10) {
        return this.f26958p.get(i10);
    }

    /* JADX INFO: renamed from: D */
    public int m26830D() {
        return this.f26958p.size();
    }

    /* JADX INFO: renamed from: E */
    public c m26831E() {
        return this.f26955m;
    }

    /* JADX INFO: renamed from: G */
    public int m26832G() {
        return this.f26953k;
    }

    /* JADX INFO: renamed from: H */
    public C7973q m26833H() {
        return this.f26956n;
    }

    /* JADX INFO: renamed from: I */
    public int m26834I() {
        return this.f26957o;
    }

    /* JADX INFO: renamed from: J */
    public C7964h m26835J(int i10) {
        return this.f26959q.get(i10);
    }

    /* JADX INFO: renamed from: K */
    public int m26836K() {
        return this.f26959q.size();
    }

    /* JADX INFO: renamed from: L */
    public int m26837L() {
        return this.f26954l;
    }

    /* JADX INFO: renamed from: M */
    public boolean m26838M() {
        return (this.f26952j & 4) == 4;
    }

    /* JADX INFO: renamed from: N */
    public boolean m26839N() {
        return (this.f26952j & 1) == 1;
    }

    /* JADX INFO: renamed from: O */
    public boolean m26840O() {
        return (this.f26952j & 8) == 8;
    }

    /* JADX INFO: renamed from: P */
    public boolean m26841P() {
        return (this.f26952j & 16) == 16;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m26842Q() {
        return (this.f26952j & 2) == 2;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26818S();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26819T(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26961s;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f26952j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f26953k) : 0;
        if ((this.f26952j & 2) == 2) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f26954l);
        }
        if ((this.f26952j & 4) == 4) {
            iM33970o += CodedOutputStream2.m33963h(3, this.f26955m.getNumber());
        }
        if ((this.f26952j & 8) == 8) {
            iM33970o += CodedOutputStream2.m33974s(4, this.f26956n);
        }
        if ((this.f26952j & 16) == 16) {
            iM33970o += CodedOutputStream2.m33970o(5, this.f26957o);
        }
        for (int i11 = 0; i11 < this.f26958p.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(6, this.f26958p.get(i11));
        }
        for (int i12 = 0; i12 < this.f26959q.size(); i12++) {
            iM33970o += CodedOutputStream2.m33974s(7, this.f26959q.get(i12));
        }
        int size = iM33970o + this.f26951i.size();
        this.f26961s = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7964h> mo26453e() {
        return f26950u;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        if ((this.f26952j & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f26953k);
        }
        if ((this.f26952j & 2) == 2) {
            codedOutputStream2.m33999a0(2, this.f26954l);
        }
        if ((this.f26952j & 4) == 4) {
            codedOutputStream2.m33991S(3, this.f26955m.getNumber());
        }
        if ((this.f26952j & 8) == 8) {
            codedOutputStream2.m34002d0(4, this.f26956n);
        }
        if ((this.f26952j & 16) == 16) {
            codedOutputStream2.m33999a0(5, this.f26957o);
        }
        for (int i10 = 0; i10 < this.f26958p.size(); i10++) {
            codedOutputStream2.m34002d0(6, this.f26958p.get(i10));
        }
        for (int i11 = 0; i11 < this.f26959q.size(); i11++) {
            codedOutputStream2.m34002d0(7, this.f26959q.get(i11));
        }
        codedOutputStream2.m34007i0(this.f26951i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26960r;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (m26840O() && !m26833H().isInitialized()) {
            this.f26960r = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m26830D(); i10++) {
            if (!m26829C(i10).isInitialized()) {
                this.f26960r = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m26836K(); i11++) {
            if (!m26835J(i11).isInitialized()) {
                this.f26960r = (byte) 0;
                return false;
            }
        }
        this.f26960r = (byte) 1;
        return true;
    }

    public C7964h(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f26960r = (byte) -1;
        this.f26961s = -1;
        this.f26951i = bVar.m34066k();
    }

    public C7964h(boolean z9) {
        this.f26960r = (byte) -1;
        this.f26961s = -1;
        this.f26951i = ByteString4.f36577e;
    }

    public C7964h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f26960r = (byte) -1;
        this.f26961s = -1;
        m26817R();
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
                            this.f26952j |= 1;
                            this.f26953k = codedInputStream2.m33939s();
                        } else if (iM33915K == 16) {
                            this.f26952j |= 2;
                            this.f26954l = codedInputStream2.m33939s();
                        } else if (iM33915K == 24) {
                            int iM33934n = codedInputStream2.m33934n();
                            c cVarValueOf = c.valueOf(iM33934n);
                            if (cVarValueOf == null) {
                                codedOutputStream2M33955J.m34013o0(iM33915K);
                                codedOutputStream2M33955J.m34013o0(iM33934n);
                            } else {
                                this.f26952j |= 4;
                                this.f26955m = cVarValueOf;
                            }
                        } else if (iM33915K == 34) {
                            C7973q.c cVarMo26450b = (this.f26952j & 8) == 8 ? this.f26956n.mo26450b() : null;
                            C7973q c7973q = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                            this.f26956n = c7973q;
                            if (cVarMo26450b != null) {
                                cVarMo26450b.mo26481l(c7973q);
                                this.f26956n = cVarMo26450b.m27280u();
                            }
                            this.f26952j |= 8;
                        } else if (iM33915K == 40) {
                            this.f26952j |= 16;
                            this.f26957o = codedInputStream2.m33939s();
                        } else if (iM33915K == 50) {
                            if ((i10 & 32) != 32) {
                                this.f26958p = new ArrayList();
                                i10 |= 32;
                            }
                            this.f26958p.add((C7964h) codedInputStream2.m33941u(f26950u, extensionRegistryLite2));
                        } else if (iM33915K != 58) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            if ((i10 & 64) != 64) {
                                this.f26959q = new ArrayList();
                                i10 |= 64;
                            }
                            this.f26959q.add((C7964h) codedInputStream2.m33941u(f26950u, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f26958p = Collections.unmodifiableList(this.f26958p);
                    }
                    if ((i10 & 64) == 64) {
                        this.f26959q = Collections.unmodifiableList(this.f26959q);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f26951i = bVarM33881r.m33900v();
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
        if ((i10 & 32) == 32) {
            this.f26958p = Collections.unmodifiableList(this.f26958p);
        }
        if ((i10 & 64) == 64) {
            this.f26959q = Collections.unmodifiableList(this.f26959q);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26951i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.h$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7964h, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f26962i;

        /* JADX INFO: renamed from: j */
        public int f26963j;

        /* JADX INFO: renamed from: k */
        public int f26964k;

        /* JADX INFO: renamed from: n */
        public int f26967n;

        /* JADX INFO: renamed from: l */
        public c f26965l = c.TRUE;

        /* JADX INFO: renamed from: m */
        public C7973q f26966m = C7973q.m27194Y();

        /* JADX INFO: renamed from: o */
        public List<C7964h> f26968o = Collections.emptyList();

        /* JADX INFO: renamed from: p */
        public List<C7964h> f26969p = Collections.emptyList();

        public b() {
            m26848u();
        }

        /* JADX INFO: renamed from: r */
        public static b m26847r() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m26849A(int i10) {
            this.f26962i |= 16;
            this.f26967n = i10;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m26850B(int i10) {
            this.f26962i |= 2;
            this.f26964k = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7964h build() {
            C7964h c7964hM26852p = m26852p();
            if (c7964hM26852p.isInitialized()) {
                return c7964hM26852p;
            }
            throw AbstractMessageLite2.a.m33859i(c7964hM26852p);
        }

        /* JADX INFO: renamed from: p */
        public C7964h m26852p() {
            C7964h c7964h = new C7964h(this);
            int i10 = this.f26962i;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7964h.f26953k = this.f26963j;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7964h.f26954l = this.f26964k;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7964h.f26955m = this.f26965l;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c7964h.f26956n = this.f26966m;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c7964h.f26957o = this.f26967n;
            if ((this.f26962i & 32) == 32) {
                this.f26968o = Collections.unmodifiableList(this.f26968o);
                this.f26962i &= -33;
            }
            c7964h.f26958p = this.f26968o;
            if ((this.f26962i & 64) == 64) {
                this.f26969p = Collections.unmodifiableList(this.f26969p);
                this.f26962i &= -65;
            }
            c7964h.f26959q = this.f26969p;
            c7964h.f26952j = i11;
            return c7964h;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26847r().mo26481l(m26852p());
        }

        /* JADX INFO: renamed from: s */
        public final void m26854s() {
            if ((this.f26962i & 32) != 32) {
                this.f26968o = new ArrayList(this.f26968o);
                this.f26962i |= 32;
            }
        }

        /* JADX INFO: renamed from: t */
        public final void m26855t() {
            if ((this.f26962i & 64) != 64) {
                this.f26969p = new ArrayList(this.f26969p);
                this.f26962i |= 64;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7964h c7964h) {
            if (c7964h == C7964h.m26816F()) {
                return this;
            }
            if (c7964h.m26839N()) {
                m26860z(c7964h.m26832G());
            }
            if (c7964h.m26842Q()) {
                m26850B(c7964h.m26837L());
            }
            if (c7964h.m26838M()) {
                m26859y(c7964h.m26831E());
            }
            if (c7964h.m26840O()) {
                m26858x(c7964h.m26833H());
            }
            if (c7964h.m26841P()) {
                m26849A(c7964h.m26834I());
            }
            if (!c7964h.f26958p.isEmpty()) {
                if (this.f26968o.isEmpty()) {
                    this.f26968o = c7964h.f26958p;
                    this.f26962i &= -33;
                } else {
                    m26854s();
                    this.f26968o.addAll(c7964h.f26958p);
                }
            }
            if (!c7964h.f26959q.isEmpty()) {
                if (this.f26969p.isEmpty()) {
                    this.f26969p = c7964h.f26959q;
                    this.f26962i &= -65;
                } else {
                    m26855t();
                    this.f26969p.addAll(c7964h.f26959q);
                }
            }
            m34067m(m34066k().m33883b(c7964h.f26951i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7964h c7964h = null;
            try {
                try {
                    C7964h c7964hMo26458d = C7964h.f26950u.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7964hMo26458d != null) {
                        mo26481l(c7964hMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7964h c7964h2 = (C7964h) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7964h = c7964h2;
                        if (c7964h != null) {
                            mo26481l(c7964h);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7964h != null) {
                    mo26481l(c7964h);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        public b m26858x(C7973q c7973q) {
            if ((this.f26962i & 8) != 8 || this.f26966m == C7973q.m27194Y()) {
                this.f26966m = c7973q;
            } else {
                this.f26966m = C7973q.m27197z0(this.f26966m).mo26481l(c7973q).m27280u();
            }
            this.f26962i |= 8;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m26859y(c cVar) {
            cVar.getClass();
            this.f26962i |= 4;
            this.f26965l = cVar;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m26860z(int i10) {
            this.f26962i |= 1;
            this.f26963j = i10;
            return this;
        }

        /* JADX INFO: renamed from: u */
        private void m26848u() {
        }
    }
}
