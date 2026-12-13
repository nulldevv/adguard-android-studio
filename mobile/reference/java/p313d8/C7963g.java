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

/* JADX INFO: renamed from: d8.g */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7963g extends GeneratedMessageLite2.d<C7963g> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: o */
    public static final C7963g f26940o;

    /* JADX INFO: renamed from: p */
    public static InterfaceC9292s<C7963g> f26941p = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f26942j;

    /* JADX INFO: renamed from: k */
    public int f26943k;

    /* JADX INFO: renamed from: l */
    public int f26944l;

    /* JADX INFO: renamed from: m */
    public byte f26945m;

    /* JADX INFO: renamed from: n */
    public int f26946n;

    /* JADX INFO: renamed from: d8.g$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7963g> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7963g mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7963g(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7963g c7963g = new C7963g(true);
        f26940o = c7963g;
        c7963g.m26796H();
    }

    /* JADX INFO: renamed from: D */
    public static C7963g m26795D() {
        return f26940o;
    }

    /* JADX INFO: renamed from: H */
    private void m26796H() {
        this.f26944l = 0;
    }

    /* JADX INFO: renamed from: I */
    public static b m26797I() {
        return b.m26806w();
    }

    /* JADX INFO: renamed from: J */
    public static b m26798J(C7963g c7963g) {
        return m26797I().mo26481l(c7963g);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C7963g mo26638a() {
        return f26940o;
    }

    /* JADX INFO: renamed from: F */
    public int m26800F() {
        return this.f26944l;
    }

    /* JADX INFO: renamed from: G */
    public boolean m26801G() {
        return (this.f26943k & 1) == 1;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26797I();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26798J(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26946n;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = ((this.f26943k & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f26944l) : 0) + m34074t() + this.f26942j.size();
        this.f26946n = iM33970o;
        return iM33970o;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7963g> mo26453e() {
        return f26941p;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f26943k & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f26944l);
        }
        aVarM34079y.m34081a(200, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f26942j);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26945m;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (m34073r()) {
            this.f26945m = (byte) 1;
            return true;
        }
        this.f26945m = (byte) 0;
        return false;
    }

    public C7963g(GeneratedMessageLite2.c<C7963g, ?> cVar) {
        super(cVar);
        this.f26945m = (byte) -1;
        this.f26946n = -1;
        this.f26942j = cVar.m34066k();
    }

    public C7963g(boolean z9) {
        this.f26945m = (byte) -1;
        this.f26946n = -1;
        this.f26942j = ByteString4.f36577e;
    }

    public C7963g(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f26945m = (byte) -1;
        this.f26946n = -1;
        m26796H();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    try {
                        int iM33915K = codedInputStream2.m33915K();
                        if (iM33915K != 0) {
                            if (iM33915K != 8) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                this.f26943k |= 1;
                                this.f26944l = codedInputStream2.m33939s();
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
                    this.f26942j = bVarM33881r.m33900v();
                }
                mo34064l();
                throw th;
            }
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26942j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.g$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7963g, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f26947k;

        /* JADX INFO: renamed from: l */
        public int f26948l;

        public b() {
            m26807x();
        }

        /* JADX INFO: renamed from: w */
        public static b m26806w() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m26808A(int i10) {
            this.f26947k |= 1;
            this.f26948l = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7963g build() {
            C7963g c7963gM26810u = m26810u();
            if (c7963gM26810u.isInitialized()) {
                return c7963gM26810u;
            }
            throw AbstractMessageLite2.a.m33859i(c7963gM26810u);
        }

        /* JADX INFO: renamed from: u */
        public C7963g m26810u() {
            C7963g c7963g = new C7963g(this);
            int i10 = (this.f26947k & 1) != 1 ? 0 : 1;
            c7963g.f26944l = this.f26948l;
            c7963g.f26943k = i10;
            return c7963g;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26806w().mo26481l(m26810u());
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7963g c7963g) {
            if (c7963g == C7963g.m26795D()) {
                return this;
            }
            if (c7963g.m26801G()) {
                m26808A(c7963g.m26800F());
            }
            m34071r(c7963g);
            m34067m(m34066k().m33883b(c7963g.f26942j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7963g c7963g = null;
            try {
                try {
                    C7963g c7963gMo26458d = C7963g.f26941p.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7963gMo26458d != null) {
                        mo26481l(c7963gMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7963g c7963g2 = (C7963g) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7963g = c7963g2;
                        if (c7963g != null) {
                            mo26481l(c7963g);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7963g != null) {
                    mo26481l(c7963g);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m26807x() {
        }
    }
}
