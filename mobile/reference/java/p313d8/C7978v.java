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
import p390k8.Internal3;
import p390k8.InvalidProtocolBufferException2;
import p390k8.MessageLiteOrBuilder2;

/* JADX INFO: renamed from: d8.v */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7978v extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: s */
    public static final C7978v f27228s;

    /* JADX INFO: renamed from: t */
    public static InterfaceC9292s<C7978v> f27229t = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f27230i;

    /* JADX INFO: renamed from: j */
    public int f27231j;

    /* JADX INFO: renamed from: k */
    public int f27232k;

    /* JADX INFO: renamed from: l */
    public int f27233l;

    /* JADX INFO: renamed from: m */
    public c f27234m;

    /* JADX INFO: renamed from: n */
    public int f27235n;

    /* JADX INFO: renamed from: o */
    public int f27236o;

    /* JADX INFO: renamed from: p */
    public d f27237p;

    /* JADX INFO: renamed from: q */
    public byte f27238q;

    /* JADX INFO: renamed from: r */
    public int f27239r;

    /* JADX INFO: renamed from: d8.v$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7978v> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7978v mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7978v(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: d8.v$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: d8.v$c$a */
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
                return WARNING;
            }
            if (i10 == 1) {
                return ERROR;
            }
            if (i10 != 2) {
                return null;
            }
            return HIDDEN;
        }
    }

    /* JADX INFO: renamed from: d8.v$d */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements Internal3.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);

        private static Internal3.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: d8.v$d$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a implements Internal3.b<d> {
            @Override // p390k8.Internal3.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d mo26553a(int i10) {
                return d.valueOf(i10);
            }
        }

        d(int i10, int i11) {
            this.value = i11;
        }

        @Override // p390k8.Internal3.a
        public final int getNumber() {
            return this.value;
        }

        public static d valueOf(int i10) {
            if (i10 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i10 == 1) {
                return COMPILER_VERSION;
            }
            if (i10 != 2) {
                return null;
            }
            return API_VERSION;
        }
    }

    static {
        C7978v c7978v = new C7978v(true);
        f27228s = c7978v;
        c7978v.m27456M();
    }

    /* JADX INFO: renamed from: M */
    private void m27456M() {
        this.f27232k = 0;
        this.f27233l = 0;
        this.f27234m = c.ERROR;
        this.f27235n = 0;
        this.f27236o = 0;
        this.f27237p = d.LANGUAGE_VERSION;
    }

    /* JADX INFO: renamed from: N */
    public static b m27457N() {
        return b.m27484r();
    }

    /* JADX INFO: renamed from: O */
    public static b m27458O(C7978v c7978v) {
        return m27457N().mo26481l(c7978v);
    }

    /* JADX INFO: renamed from: z */
    public static C7978v m27467z() {
        return f27228s;
    }

    /* JADX INFO: renamed from: A */
    public int m27468A() {
        return this.f27235n;
    }

    /* JADX INFO: renamed from: B */
    public c m27469B() {
        return this.f27234m;
    }

    /* JADX INFO: renamed from: C */
    public int m27470C() {
        return this.f27236o;
    }

    /* JADX INFO: renamed from: D */
    public int m27471D() {
        return this.f27232k;
    }

    /* JADX INFO: renamed from: E */
    public int m27472E() {
        return this.f27233l;
    }

    /* JADX INFO: renamed from: F */
    public d m27473F() {
        return this.f27237p;
    }

    /* JADX INFO: renamed from: G */
    public boolean m27474G() {
        return (this.f27231j & 8) == 8;
    }

    /* JADX INFO: renamed from: H */
    public boolean m27475H() {
        return (this.f27231j & 4) == 4;
    }

    /* JADX INFO: renamed from: I */
    public boolean m27476I() {
        return (this.f27231j & 16) == 16;
    }

    /* JADX INFO: renamed from: J */
    public boolean m27477J() {
        return (this.f27231j & 1) == 1;
    }

    /* JADX INFO: renamed from: K */
    public boolean m27478K() {
        return (this.f27231j & 2) == 2;
    }

    /* JADX INFO: renamed from: L */
    public boolean m27479L() {
        return (this.f27231j & 32) == 32;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27457N();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27458O(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27239r;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f27231j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f27232k) : 0;
        if ((this.f27231j & 2) == 2) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f27233l);
        }
        if ((this.f27231j & 4) == 4) {
            iM33970o += CodedOutputStream2.m33963h(3, this.f27234m.getNumber());
        }
        if ((this.f27231j & 8) == 8) {
            iM33970o += CodedOutputStream2.m33970o(4, this.f27235n);
        }
        if ((this.f27231j & 16) == 16) {
            iM33970o += CodedOutputStream2.m33970o(5, this.f27236o);
        }
        if ((this.f27231j & 32) == 32) {
            iM33970o += CodedOutputStream2.m33963h(6, this.f27237p.getNumber());
        }
        int size = iM33970o + this.f27230i.size();
        this.f27239r = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7978v> mo26453e() {
        return f27229t;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        if ((this.f27231j & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f27232k);
        }
        if ((this.f27231j & 2) == 2) {
            codedOutputStream2.m33999a0(2, this.f27233l);
        }
        if ((this.f27231j & 4) == 4) {
            codedOutputStream2.m33991S(3, this.f27234m.getNumber());
        }
        if ((this.f27231j & 8) == 8) {
            codedOutputStream2.m33999a0(4, this.f27235n);
        }
        if ((this.f27231j & 16) == 16) {
            codedOutputStream2.m33999a0(5, this.f27236o);
        }
        if ((this.f27231j & 32) == 32) {
            codedOutputStream2.m33991S(6, this.f27237p.getNumber());
        }
        codedOutputStream2.m34007i0(this.f27230i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27238q;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27238q = (byte) 1;
        return true;
    }

    public C7978v(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f27238q = (byte) -1;
        this.f27239r = -1;
        this.f27230i = bVar.m34066k();
    }

    public C7978v(boolean z9) {
        this.f27238q = (byte) -1;
        this.f27239r = -1;
        this.f27230i = ByteString4.f36577e;
    }

    public C7978v(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27238q = (byte) -1;
        this.f27239r = -1;
        m27456M();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K == 8) {
                            this.f27231j |= 1;
                            this.f27232k = codedInputStream2.m33939s();
                        } else if (iM33915K == 16) {
                            this.f27231j |= 2;
                            this.f27233l = codedInputStream2.m33939s();
                        } else if (iM33915K == 24) {
                            int iM33934n = codedInputStream2.m33934n();
                            c cVarValueOf = c.valueOf(iM33934n);
                            if (cVarValueOf == null) {
                                codedOutputStream2M33955J.m34013o0(iM33915K);
                                codedOutputStream2M33955J.m34013o0(iM33934n);
                            } else {
                                this.f27231j |= 4;
                                this.f27234m = cVarValueOf;
                            }
                        } else if (iM33915K == 32) {
                            this.f27231j |= 8;
                            this.f27235n = codedInputStream2.m33939s();
                        } else if (iM33915K == 40) {
                            this.f27231j |= 16;
                            this.f27236o = codedInputStream2.m33939s();
                        } else if (iM33915K != 48) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            int iM33934n2 = codedInputStream2.m33934n();
                            d dVarValueOf = d.valueOf(iM33934n2);
                            if (dVarValueOf == null) {
                                codedOutputStream2M33955J.m34013o0(iM33915K);
                                codedOutputStream2M33955J.m34013o0(iM33934n2);
                            } else {
                                this.f27231j |= 32;
                                this.f27237p = dVarValueOf;
                            }
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27230i = bVarM33881r.m33900v();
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
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27230i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.v$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7978v, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f27240i;

        /* JADX INFO: renamed from: j */
        public int f27241j;

        /* JADX INFO: renamed from: k */
        public int f27242k;

        /* JADX INFO: renamed from: m */
        public int f27244m;

        /* JADX INFO: renamed from: n */
        public int f27245n;

        /* JADX INFO: renamed from: l */
        public c f27243l = c.ERROR;

        /* JADX INFO: renamed from: o */
        public d f27246o = d.LANGUAGE_VERSION;

        public b() {
            m27485s();
        }

        /* JADX INFO: renamed from: r */
        public static b m27484r() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m27486A(d dVar) {
            dVar.getClass();
            this.f27240i |= 32;
            this.f27246o = dVar;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7978v build() {
            C7978v c7978vM27488p = m27488p();
            if (c7978vM27488p.isInitialized()) {
                return c7978vM27488p;
            }
            throw AbstractMessageLite2.a.m33859i(c7978vM27488p);
        }

        /* JADX INFO: renamed from: p */
        public C7978v m27488p() {
            C7978v c7978v = new C7978v(this);
            int i10 = this.f27240i;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7978v.f27232k = this.f27241j;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7978v.f27233l = this.f27242k;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7978v.f27234m = this.f27243l;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c7978v.f27235n = this.f27244m;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c7978v.f27236o = this.f27245n;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            c7978v.f27237p = this.f27246o;
            c7978v.f27231j = i11;
            return c7978v;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27484r().mo26481l(m27488p());
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7978v c7978v) {
            if (c7978v == C7978v.m27467z()) {
                return this;
            }
            if (c7978v.m27477J()) {
                m27495y(c7978v.m27471D());
            }
            if (c7978v.m27478K()) {
                m27496z(c7978v.m27472E());
            }
            if (c7978v.m27475H()) {
                m27493w(c7978v.m27469B());
            }
            if (c7978v.m27474G()) {
                m27492v(c7978v.m27468A());
            }
            if (c7978v.m27476I()) {
                m27494x(c7978v.m27470C());
            }
            if (c7978v.m27479L()) {
                m27486A(c7978v.m27473F());
            }
            m34067m(m34066k().m33883b(c7978v.f27230i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7978v c7978v = null;
            try {
                try {
                    C7978v c7978vMo26458d = C7978v.f27229t.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7978vMo26458d != null) {
                        mo26481l(c7978vMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7978v c7978v2 = (C7978v) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7978v = c7978v2;
                        if (c7978v != null) {
                            mo26481l(c7978v);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7978v != null) {
                    mo26481l(c7978v);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: v */
        public b m27492v(int i10) {
            this.f27240i |= 8;
            this.f27244m = i10;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m27493w(c cVar) {
            cVar.getClass();
            this.f27240i |= 4;
            this.f27243l = cVar;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m27494x(int i10) {
            this.f27240i |= 16;
            this.f27245n = i10;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m27495y(int i10) {
            this.f27240i |= 1;
            this.f27241j = i10;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m27496z(int i10) {
            this.f27240i |= 2;
            this.f27242k = i10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        private void m27485s() {
        }
    }
}
