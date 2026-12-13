package p313d8;

import ch.qos.logback.core.net.SyslogConstants;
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

/* JADX INFO: renamed from: d8.q */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7973q extends GeneratedMessageLite2.d<C7973q> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: B */
    public static final C7973q f27103B;

    /* JADX INFO: renamed from: C */
    public static InterfaceC9292s<C7973q> f27104C = new a();

    /* JADX INFO: renamed from: A */
    public int f27105A;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f27106j;

    /* JADX INFO: renamed from: k */
    public int f27107k;

    /* JADX INFO: renamed from: l */
    public List<b> f27108l;

    /* JADX INFO: renamed from: m */
    public boolean f27109m;

    /* JADX INFO: renamed from: n */
    public int f27110n;

    /* JADX INFO: renamed from: o */
    public C7973q f27111o;

    /* JADX INFO: renamed from: p */
    public int f27112p;

    /* JADX INFO: renamed from: q */
    public int f27113q;

    /* JADX INFO: renamed from: r */
    public int f27114r;

    /* JADX INFO: renamed from: s */
    public int f27115s;

    /* JADX INFO: renamed from: t */
    public int f27116t;

    /* JADX INFO: renamed from: u */
    public C7973q f27117u;

    /* JADX INFO: renamed from: v */
    public int f27118v;

    /* JADX INFO: renamed from: w */
    public C7973q f27119w;

    /* JADX INFO: renamed from: x */
    public int f27120x;

    /* JADX INFO: renamed from: y */
    public int f27121y;

    /* JADX INFO: renamed from: z */
    public byte f27122z;

    /* JADX INFO: renamed from: d8.q$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7973q> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7973q mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7973q(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7973q c7973q = new C7973q(true);
        f27103B = c7973q;
        c7973q.m27195x0();
    }

    /* JADX INFO: renamed from: Y */
    public static C7973q m27194Y() {
        return f27103B;
    }

    /* JADX INFO: renamed from: x0 */
    private void m27195x0() {
        this.f27108l = Collections.emptyList();
        this.f27109m = false;
        this.f27110n = 0;
        this.f27111o = m27194Y();
        this.f27112p = 0;
        this.f27113q = 0;
        this.f27114r = 0;
        this.f27115s = 0;
        this.f27116t = 0;
        this.f27117u = m27194Y();
        this.f27118v = 0;
        this.f27119w = m27194Y();
        this.f27120x = 0;
        this.f27121y = 0;
    }

    /* JADX INFO: renamed from: y0 */
    public static c m27196y0() {
        return c.m27262w();
    }

    /* JADX INFO: renamed from: z0 */
    public static c m27197z0(C7973q c7973q) {
        return m27196y0().mo26481l(c7973q);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public c mo26452d() {
        return m27196y0();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public c mo26450b() {
        return m27197z0(this);
    }

    /* JADX INFO: renamed from: R */
    public C7973q m27200R() {
        return this.f27119w;
    }

    /* JADX INFO: renamed from: S */
    public int m27201S() {
        return this.f27120x;
    }

    /* JADX INFO: renamed from: T */
    public b m27202T(int i10) {
        return this.f27108l.get(i10);
    }

    /* JADX INFO: renamed from: U */
    public int m27203U() {
        return this.f27108l.size();
    }

    /* JADX INFO: renamed from: V */
    public List<b> m27204V() {
        return this.f27108l;
    }

    /* JADX INFO: renamed from: W */
    public int m27205W() {
        return this.f27113q;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public C7973q mo26638a() {
        return f27103B;
    }

    /* JADX INFO: renamed from: a0 */
    public int m27207a0() {
        return this.f27121y;
    }

    /* JADX INFO: renamed from: b0 */
    public int m27208b0() {
        return this.f27110n;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27105A;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f27107k & 4096) == 4096 ? CodedOutputStream2.m33970o(1, this.f27121y) : 0;
        for (int i11 = 0; i11 < this.f27108l.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(2, this.f27108l.get(i11));
        }
        if ((this.f27107k & 1) == 1) {
            iM33970o += CodedOutputStream2.m33956a(3, this.f27109m);
        }
        if ((this.f27107k & 2) == 2) {
            iM33970o += CodedOutputStream2.m33970o(4, this.f27110n);
        }
        if ((this.f27107k & 4) == 4) {
            iM33970o += CodedOutputStream2.m33974s(5, this.f27111o);
        }
        if ((this.f27107k & 16) == 16) {
            iM33970o += CodedOutputStream2.m33970o(6, this.f27113q);
        }
        if ((this.f27107k & 32) == 32) {
            iM33970o += CodedOutputStream2.m33970o(7, this.f27114r);
        }
        if ((this.f27107k & 8) == 8) {
            iM33970o += CodedOutputStream2.m33970o(8, this.f27112p);
        }
        if ((this.f27107k & 64) == 64) {
            iM33970o += CodedOutputStream2.m33970o(9, this.f27115s);
        }
        if ((this.f27107k & 256) == 256) {
            iM33970o += CodedOutputStream2.m33974s(10, this.f27117u);
        }
        if ((this.f27107k & 512) == 512) {
            iM33970o += CodedOutputStream2.m33970o(11, this.f27118v);
        }
        if ((this.f27107k & 128) == 128) {
            iM33970o += CodedOutputStream2.m33970o(12, this.f27116t);
        }
        if ((this.f27107k & 1024) == 1024) {
            iM33970o += CodedOutputStream2.m33974s(13, this.f27119w);
        }
        if ((this.f27107k & 2048) == 2048) {
            iM33970o += CodedOutputStream2.m33970o(14, this.f27120x);
        }
        int iM34074t = iM33970o + m34074t() + this.f27106j.size();
        this.f27105A = iM34074t;
        return iM34074t;
    }

    /* JADX INFO: renamed from: c0 */
    public C7973q m27209c0() {
        return this.f27111o;
    }

    /* JADX INFO: renamed from: d0 */
    public int m27210d0() {
        return this.f27112p;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7973q> mo26453e() {
        return f27104C;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m27211e0() {
        return this.f27109m;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f27107k & 4096) == 4096) {
            codedOutputStream2.m33999a0(1, this.f27121y);
        }
        for (int i10 = 0; i10 < this.f27108l.size(); i10++) {
            codedOutputStream2.m34002d0(2, this.f27108l.get(i10));
        }
        if ((this.f27107k & 1) == 1) {
            codedOutputStream2.m33984L(3, this.f27109m);
        }
        if ((this.f27107k & 2) == 2) {
            codedOutputStream2.m33999a0(4, this.f27110n);
        }
        if ((this.f27107k & 4) == 4) {
            codedOutputStream2.m34002d0(5, this.f27111o);
        }
        if ((this.f27107k & 16) == 16) {
            codedOutputStream2.m33999a0(6, this.f27113q);
        }
        if ((this.f27107k & 32) == 32) {
            codedOutputStream2.m33999a0(7, this.f27114r);
        }
        if ((this.f27107k & 8) == 8) {
            codedOutputStream2.m33999a0(8, this.f27112p);
        }
        if ((this.f27107k & 64) == 64) {
            codedOutputStream2.m33999a0(9, this.f27115s);
        }
        if ((this.f27107k & 256) == 256) {
            codedOutputStream2.m34002d0(10, this.f27117u);
        }
        if ((this.f27107k & 512) == 512) {
            codedOutputStream2.m33999a0(11, this.f27118v);
        }
        if ((this.f27107k & 128) == 128) {
            codedOutputStream2.m33999a0(12, this.f27116t);
        }
        if ((this.f27107k & 1024) == 1024) {
            codedOutputStream2.m34002d0(13, this.f27119w);
        }
        if ((this.f27107k & 2048) == 2048) {
            codedOutputStream2.m33999a0(14, this.f27120x);
        }
        aVarM34079y.m34081a(200, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f27106j);
    }

    /* JADX INFO: renamed from: f0 */
    public C7973q m27212f0() {
        return this.f27117u;
    }

    /* JADX INFO: renamed from: g0 */
    public int m27213g0() {
        return this.f27118v;
    }

    /* JADX INFO: renamed from: h0 */
    public int m27214h0() {
        return this.f27116t;
    }

    /* JADX INFO: renamed from: i0 */
    public int m27215i0() {
        return this.f27114r;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27122z;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m27203U(); i10++) {
            if (!m27202T(i10).isInitialized()) {
                this.f27122z = (byte) 0;
                return false;
            }
        }
        if (m27222p0() && !m27209c0().isInitialized()) {
            this.f27122z = (byte) 0;
            return false;
        }
        if (m27225s0() && !m27212f0().isInitialized()) {
            this.f27122z = (byte) 0;
            return false;
        }
        if (m27217k0() && !m27200R().isInitialized()) {
            this.f27122z = (byte) 0;
            return false;
        }
        if (m34073r()) {
            this.f27122z = (byte) 1;
            return true;
        }
        this.f27122z = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public int m27216j0() {
        return this.f27115s;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m27217k0() {
        return (this.f27107k & 1024) == 1024;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m27218l0() {
        return (this.f27107k & 2048) == 2048;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m27219m0() {
        return (this.f27107k & 16) == 16;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m27220n0() {
        return (this.f27107k & 4096) == 4096;
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m27221o0() {
        return (this.f27107k & 2) == 2;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m27222p0() {
        return (this.f27107k & 4) == 4;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m27223q0() {
        return (this.f27107k & 8) == 8;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m27224r0() {
        return (this.f27107k & 1) == 1;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m27225s0() {
        return (this.f27107k & 256) == 256;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m27226t0() {
        return (this.f27107k & 512) == 512;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m27227u0() {
        return (this.f27107k & 128) == 128;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m27228v0() {
        return (this.f27107k & 32) == 32;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m27229w0() {
        return (this.f27107k & 64) == 64;
    }

    /* JADX INFO: renamed from: d8.q$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: p */
        public static final b f27123p;

        /* JADX INFO: renamed from: q */
        public static InterfaceC9292s<b> f27124q = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f27125i;

        /* JADX INFO: renamed from: j */
        public int f27126j;

        /* JADX INFO: renamed from: k */
        public c f27127k;

        /* JADX INFO: renamed from: l */
        public C7973q f27128l;

        /* JADX INFO: renamed from: m */
        public int f27129m;

        /* JADX INFO: renamed from: n */
        public byte f27130n;

        /* JADX INFO: renamed from: o */
        public int f27131o;

        /* JADX INFO: renamed from: d8.q$b$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a extends AbstractParser2<b> {
            @Override // p390k8.InterfaceC9292s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new b(codedInputStream2, extensionRegistryLite2);
            }
        }

        /* JADX INFO: renamed from: d8.q$b$c */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum c implements Internal3.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);

            private static Internal3.b<c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: d8.q$b$c$a */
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
                if (i10 == 2) {
                    return INV;
                }
                if (i10 != 3) {
                    return null;
                }
                return STAR;
            }
        }

        static {
            b bVar = new b(true);
            f27123p = bVar;
            bVar.m27231D();
        }

        /* JADX INFO: renamed from: D */
        private void m27231D() {
            this.f27127k = c.INV;
            this.f27128l = C7973q.m27194Y();
            this.f27129m = 0;
        }

        /* JADX INFO: renamed from: E */
        public static C11561b m27232E() {
            return C11561b.m27250r();
        }

        /* JADX INFO: renamed from: F */
        public static C11561b m27233F(b bVar) {
            return m27232E().mo26481l(bVar);
        }

        /* JADX INFO: renamed from: w */
        public static b m27239w() {
            return f27123p;
        }

        /* JADX INFO: renamed from: A */
        public boolean m27240A() {
            return (this.f27126j & 1) == 1;
        }

        /* JADX INFO: renamed from: B */
        public boolean m27241B() {
            return (this.f27126j & 2) == 2;
        }

        /* JADX INFO: renamed from: C */
        public boolean m27242C() {
            return (this.f27126j & 4) == 4;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public C11561b mo26452d() {
            return m27232E();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public C11561b mo26450b() {
            return m27233F(this);
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo26451c() {
            int i10 = this.f27131o;
            if (i10 != -1) {
                return i10;
            }
            int iM33963h = (this.f27126j & 1) == 1 ? CodedOutputStream2.m33963h(1, this.f27127k.getNumber()) : 0;
            if ((this.f27126j & 2) == 2) {
                iM33963h += CodedOutputStream2.m33974s(2, this.f27128l);
            }
            if ((this.f27126j & 4) == 4) {
                iM33963h += CodedOutputStream2.m33970o(3, this.f27129m);
            }
            int size = iM33963h + this.f27125i.size();
            this.f27131o = size;
            return size;
        }

        @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
        /* JADX INFO: renamed from: e */
        public InterfaceC9292s<b> mo26453e() {
            return f27124q;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo26451c();
            if ((this.f27126j & 1) == 1) {
                codedOutputStream2.m33991S(1, this.f27127k.getNumber());
            }
            if ((this.f27126j & 2) == 2) {
                codedOutputStream2.m34002d0(2, this.f27128l);
            }
            if ((this.f27126j & 4) == 4) {
                codedOutputStream2.m33999a0(3, this.f27129m);
            }
            codedOutputStream2.m34007i0(this.f27125i);
        }

        @Override // p390k8.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b10 = this.f27130n;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!m27241B() || m27246y().isInitialized()) {
                this.f27130n = (byte) 1;
                return true;
            }
            this.f27130n = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: x */
        public c m27245x() {
            return this.f27127k;
        }

        /* JADX INFO: renamed from: y */
        public C7973q m27246y() {
            return this.f27128l;
        }

        /* JADX INFO: renamed from: z */
        public int m27247z() {
            return this.f27129m;
        }

        public b(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f27130n = (byte) -1;
            this.f27131o = -1;
            this.f27125i = bVar.m34066k();
        }

        public b(boolean z9) {
            this.f27130n = (byte) -1;
            this.f27131o = -1;
            this.f27125i = ByteString4.f36577e;
        }

        public b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f27130n = (byte) -1;
            this.f27131o = -1;
            m27231D();
            ByteString4.b bVarM33881r = ByteString4.m33881r();
            CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        try {
                            int iM33915K = codedInputStream2.m33915K();
                            if (iM33915K != 0) {
                                if (iM33915K == 8) {
                                    int iM33934n = codedInputStream2.m33934n();
                                    c cVarValueOf = c.valueOf(iM33934n);
                                    if (cVarValueOf == null) {
                                        codedOutputStream2M33955J.m34013o0(iM33915K);
                                        codedOutputStream2M33955J.m34013o0(iM33934n);
                                    } else {
                                        this.f27126j |= 1;
                                        this.f27127k = cVarValueOf;
                                    }
                                } else if (iM33915K == 18) {
                                    c cVarMo26450b = (this.f27126j & 2) == 2 ? this.f27128l.mo26450b() : null;
                                    C7973q c7973q = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                                    this.f27128l = c7973q;
                                    if (cVarMo26450b != null) {
                                        cVarMo26450b.mo26481l(c7973q);
                                        this.f27128l = cVarMo26450b.m27280u();
                                    }
                                    this.f27126j |= 2;
                                } else if (iM33915K != 24) {
                                    if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                    }
                                } else {
                                    this.f27126j |= 4;
                                    this.f27129m = codedInputStream2.m33939s();
                                }
                            }
                            z9 = true;
                        } catch (InvalidProtocolBufferException2 e10) {
                            throw e10.m34102i(this);
                        }
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException2(e11.getMessage()).m34102i(this);
                    }
                } catch (Throwable th) {
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27125i = bVarM33881r.m33900v();
                    }
                    mo34064l();
                    throw th;
                }
            }
            try {
                codedOutputStream2M33955J.m33982I();
            } catch (IOException unused2) {
            } finally {
                this.f27125i = bVarM33881r.m33900v();
            }
            mo34064l();
        }

        /* JADX INFO: renamed from: d8.q$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class C11561b extends GeneratedMessageLite2.b<b, C11561b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f27132i;

            /* JADX INFO: renamed from: j */
            public c f27133j = c.INV;

            /* JADX INFO: renamed from: k */
            public C7973q f27134k = C7973q.m27194Y();

            /* JADX INFO: renamed from: l */
            public int f27135l;

            public C11561b() {
                m27251s();
            }

            /* JADX INFO: renamed from: r */
            public static C11561b m27250r() {
                return new C11561b();
            }

            @Override // p390k8.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM27253p = m27253p();
                if (bVarM27253p.isInitialized()) {
                    return bVarM27253p;
                }
                throw AbstractMessageLite2.a.m33859i(bVarM27253p);
            }

            /* JADX INFO: renamed from: p */
            public b m27253p() {
                b bVar = new b(this);
                int i10 = this.f27132i;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f27127k = this.f27133j;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f27128l = this.f27134k;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.f27129m = this.f27135l;
                bVar.f27126j = i11;
                return bVar;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public C11561b mo26478g() {
                return m27250r().mo26481l(m27253p());
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C11561b mo26481l(b bVar) {
                if (bVar == b.m27239w()) {
                    return this;
                }
                if (bVar.m27240A()) {
                    m27258w(bVar.m27245x());
                }
                if (bVar.m27241B()) {
                    m27257v(bVar.m27246y());
                }
                if (bVar.m27242C()) {
                    m27259x(bVar.m27247z());
                }
                m34067m(m34066k().m33883b(bVar.f27125i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p390k8.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C11561b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarMo26458d = b.f27124q.mo26458d(codedInputStream2, extensionRegistryLite2);
                        if (bVarMo26458d != null) {
                            mo26481l(bVarMo26458d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e10) {
                        b bVar2 = (b) e10.m34101a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar2;
                            if (bVar != null) {
                                mo26481l(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        mo26481l(bVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public C11561b m27257v(C7973q c7973q) {
                if ((this.f27132i & 2) != 2 || this.f27134k == C7973q.m27194Y()) {
                    this.f27134k = c7973q;
                } else {
                    this.f27134k = C7973q.m27197z0(this.f27134k).mo26481l(c7973q).m27280u();
                }
                this.f27132i |= 2;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C11561b m27258w(c cVar) {
                cVar.getClass();
                this.f27132i |= 1;
                this.f27133j = cVar;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public C11561b m27259x(int i10) {
                this.f27132i |= 4;
                this.f27135l = i10;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m27251s() {
            }
        }
    }

    public C7973q(GeneratedMessageLite2.c<C7973q, ?> cVar) {
        super(cVar);
        this.f27122z = (byte) -1;
        this.f27105A = -1;
        this.f27106j = cVar.m34066k();
    }

    public C7973q(boolean z9) {
        this.f27122z = (byte) -1;
        this.f27105A = -1;
        this.f27106j = ByteString4.f36577e;
    }

    public C7973q(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        c cVarMo26450b;
        this.f27122z = (byte) -1;
        this.f27105A = -1;
        m27195x0();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    switch (iM33915K) {
                        case 0:
                            break;
                        case 8:
                            this.f27107k |= 4096;
                            this.f27121y = codedInputStream2.m33939s();
                            continue;
                        case 18:
                            if (!(z10 & true)) {
                                this.f27108l = new ArrayList();
                                z10 = true;
                            }
                            this.f27108l.add((b) codedInputStream2.m33941u(b.f27124q, extensionRegistryLite2));
                            continue;
                        case 24:
                            this.f27107k |= 1;
                            this.f27109m = codedInputStream2.m33931k();
                            continue;
                        case 32:
                            this.f27107k |= 2;
                            this.f27110n = codedInputStream2.m33939s();
                            continue;
                        case 42:
                            cVarMo26450b = (this.f27107k & 4) == 4 ? this.f27111o.mo26450b() : null;
                            C7973q c7973q = (C7973q) codedInputStream2.m33941u(f27104C, extensionRegistryLite2);
                            this.f27111o = c7973q;
                            if (cVarMo26450b != null) {
                                cVarMo26450b.mo26481l(c7973q);
                                this.f27111o = cVarMo26450b.m27280u();
                            }
                            this.f27107k |= 4;
                            continue;
                        case 48:
                            this.f27107k |= 16;
                            this.f27113q = codedInputStream2.m33939s();
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.f27107k |= 32;
                            this.f27114r = codedInputStream2.m33939s();
                            continue;
                        case 64:
                            this.f27107k |= 8;
                            this.f27112p = codedInputStream2.m33939s();
                            continue;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            this.f27107k |= 64;
                            this.f27115s = codedInputStream2.m33939s();
                            continue;
                        case 82:
                            cVarMo26450b = (this.f27107k & 256) == 256 ? this.f27117u.mo26450b() : null;
                            C7973q c7973q2 = (C7973q) codedInputStream2.m33941u(f27104C, extensionRegistryLite2);
                            this.f27117u = c7973q2;
                            if (cVarMo26450b != null) {
                                cVarMo26450b.mo26481l(c7973q2);
                                this.f27117u = cVarMo26450b.m27280u();
                            }
                            this.f27107k |= 256;
                            continue;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            this.f27107k |= 512;
                            this.f27118v = codedInputStream2.m33939s();
                            continue;
                        case SyslogConstants.LOG_NTP /* 96 */:
                            this.f27107k |= 128;
                            this.f27116t = codedInputStream2.m33939s();
                            continue;
                        case 106:
                            cVarMo26450b = (this.f27107k & 1024) == 1024 ? this.f27119w.mo26450b() : null;
                            C7973q c7973q3 = (C7973q) codedInputStream2.m33941u(f27104C, extensionRegistryLite2);
                            this.f27119w = c7973q3;
                            if (cVarMo26450b != null) {
                                cVarMo26450b.mo26481l(c7973q3);
                                this.f27119w = cVarMo26450b.m27280u();
                            }
                            this.f27107k |= 1024;
                            continue;
                        case SyslogConstants.LOG_ALERT /* 112 */:
                            this.f27107k |= 2048;
                            this.f27120x = codedInputStream2.m33939s();
                            continue;
                        default:
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f27108l = Collections.unmodifiableList(this.f27108l);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27106j = bVarM33881r.m33900v();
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
        if (z10 & true) {
            this.f27108l = Collections.unmodifiableList(this.f27108l);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27106j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.q$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends GeneratedMessageLite2.c<C7973q, c> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f27137k;

        /* JADX INFO: renamed from: m */
        public boolean f27139m;

        /* JADX INFO: renamed from: n */
        public int f27140n;

        /* JADX INFO: renamed from: p */
        public int f27142p;

        /* JADX INFO: renamed from: q */
        public int f27143q;

        /* JADX INFO: renamed from: r */
        public int f27144r;

        /* JADX INFO: renamed from: s */
        public int f27145s;

        /* JADX INFO: renamed from: t */
        public int f27146t;

        /* JADX INFO: renamed from: v */
        public int f27148v;

        /* JADX INFO: renamed from: x */
        public int f27150x;

        /* JADX INFO: renamed from: y */
        public int f27151y;

        /* JADX INFO: renamed from: l */
        public List<b> f27138l = Collections.emptyList();

        /* JADX INFO: renamed from: o */
        public C7973q f27141o = C7973q.m27194Y();

        /* JADX INFO: renamed from: u */
        public C7973q f27147u = C7973q.m27194Y();

        /* JADX INFO: renamed from: w */
        public C7973q f27149w = C7973q.m27194Y();

        public c() {
            m27264y();
        }

        /* JADX INFO: renamed from: w */
        public static c m27262w() {
            return new c();
        }

        /* JADX INFO: renamed from: x */
        private void m27263x() {
            if ((this.f27137k & 1) != 1) {
                this.f27138l = new ArrayList(this.f27138l);
                this.f27137k |= 1;
            }
        }

        /* JADX INFO: renamed from: A */
        public c m27265A(C7973q c7973q) {
            if ((this.f27137k & 8) != 8 || this.f27141o == C7973q.m27194Y()) {
                this.f27141o = c7973q;
            } else {
                this.f27141o = C7973q.m27197z0(this.f27141o).mo26481l(c7973q).m27280u();
            }
            this.f27137k |= 8;
            return this;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public c mo26481l(C7973q c7973q) {
            if (c7973q == C7973q.m27194Y()) {
                return this;
            }
            if (!c7973q.f27108l.isEmpty()) {
                if (this.f27138l.isEmpty()) {
                    this.f27138l = c7973q.f27108l;
                    this.f27137k &= -2;
                } else {
                    m27263x();
                    this.f27138l.addAll(c7973q.f27108l);
                }
            }
            if (c7973q.m27224r0()) {
                m27274J(c7973q.m27211e0());
            }
            if (c7973q.m27221o0()) {
                m27272H(c7973q.m27208b0());
            }
            if (c7973q.m27222p0()) {
                m27265A(c7973q.m27209c0());
            }
            if (c7973q.m27223q0()) {
                m27273I(c7973q.m27210d0());
            }
            if (c7973q.m27219m0()) {
                m27270F(c7973q.m27205W());
            }
            if (c7973q.m27228v0()) {
                m27277M(c7973q.m27215i0());
            }
            if (c7973q.m27229w0()) {
                m27278O(c7973q.m27216j0());
            }
            if (c7973q.m27227u0()) {
                m27276L(c7973q.m27214h0());
            }
            if (c7973q.m27225s0()) {
                m27268D(c7973q.m27212f0());
            }
            if (c7973q.m27226t0()) {
                m27275K(c7973q.m27213g0());
            }
            if (c7973q.m27217k0()) {
                m27282z(c7973q.m27200R());
            }
            if (c7973q.m27218l0()) {
                m27269E(c7973q.m27201S());
            }
            if (c7973q.m27220n0()) {
                m27271G(c7973q.m27207a0());
            }
            m34071r(c7973q);
            m34067m(m34066k().m33883b(c7973q.f27106j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7973q c7973q = null;
            try {
                try {
                    C7973q c7973qMo26458d = C7973q.f27104C.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7973qMo26458d != null) {
                        mo26481l(c7973qMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7973q c7973q2 = (C7973q) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7973q = c7973q2;
                        if (c7973q != null) {
                            mo26481l(c7973q);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7973q != null) {
                    mo26481l(c7973q);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: D */
        public c m27268D(C7973q c7973q) {
            if ((this.f27137k & 512) != 512 || this.f27147u == C7973q.m27194Y()) {
                this.f27147u = c7973q;
            } else {
                this.f27147u = C7973q.m27197z0(this.f27147u).mo26481l(c7973q).m27280u();
            }
            this.f27137k |= 512;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public c m27269E(int i10) {
            this.f27137k |= 4096;
            this.f27150x = i10;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public c m27270F(int i10) {
            this.f27137k |= 32;
            this.f27143q = i10;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public c m27271G(int i10) {
            this.f27137k |= 8192;
            this.f27151y = i10;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public c m27272H(int i10) {
            this.f27137k |= 4;
            this.f27140n = i10;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public c m27273I(int i10) {
            this.f27137k |= 16;
            this.f27142p = i10;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public c m27274J(boolean z9) {
            this.f27137k |= 2;
            this.f27139m = z9;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public c m27275K(int i10) {
            this.f27137k |= 1024;
            this.f27148v = i10;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public c m27276L(int i10) {
            this.f27137k |= 256;
            this.f27146t = i10;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public c m27277M(int i10) {
            this.f27137k |= 64;
            this.f27144r = i10;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public c m27278O(int i10) {
            this.f27137k |= 128;
            this.f27145s = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7973q build() {
            C7973q c7973qM27280u = m27280u();
            if (c7973qM27280u.isInitialized()) {
                return c7973qM27280u;
            }
            throw AbstractMessageLite2.a.m33859i(c7973qM27280u);
        }

        /* JADX INFO: renamed from: u */
        public C7973q m27280u() {
            C7973q c7973q = new C7973q(this);
            int i10 = this.f27137k;
            if ((i10 & 1) == 1) {
                this.f27138l = Collections.unmodifiableList(this.f27138l);
                this.f27137k &= -2;
            }
            c7973q.f27108l = this.f27138l;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            c7973q.f27109m = this.f27139m;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            c7973q.f27110n = this.f27140n;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c7973q.f27111o = this.f27141o;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            c7973q.f27112p = this.f27142p;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            c7973q.f27113q = this.f27143q;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c7973q.f27114r = this.f27144r;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c7973q.f27115s = this.f27145s;
            if ((i10 & 256) == 256) {
                i11 |= 128;
            }
            c7973q.f27116t = this.f27146t;
            if ((i10 & 512) == 512) {
                i11 |= 256;
            }
            c7973q.f27117u = this.f27147u;
            if ((i10 & 1024) == 1024) {
                i11 |= 512;
            }
            c7973q.f27118v = this.f27148v;
            if ((i10 & 2048) == 2048) {
                i11 |= 1024;
            }
            c7973q.f27119w = this.f27149w;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            c7973q.f27120x = this.f27150x;
            if ((i10 & 8192) == 8192) {
                i11 |= 4096;
            }
            c7973q.f27121y = this.f27151y;
            c7973q.f27107k = i11;
            return c7973q;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public c mo26478g() {
            return m27262w().mo26481l(m27280u());
        }

        /* JADX INFO: renamed from: z */
        public c m27282z(C7973q c7973q) {
            if ((this.f27137k & 2048) != 2048 || this.f27149w == C7973q.m27194Y()) {
                this.f27149w = c7973q;
            } else {
                this.f27149w = C7973q.m27197z0(this.f27149w).mo26481l(c7973q).m27280u();
            }
            this.f27137k |= 2048;
            return this;
        }

        /* JADX INFO: renamed from: y */
        private void m27264y() {
        }
    }
}
