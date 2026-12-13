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

/* JADX INFO: renamed from: d8.f */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7962f extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: q */
    public static final C7962f f26925q;

    /* JADX INFO: renamed from: r */
    public static InterfaceC9292s<C7962f> f26926r = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f26927i;

    /* JADX INFO: renamed from: j */
    public int f26928j;

    /* JADX INFO: renamed from: k */
    public c f26929k;

    /* JADX INFO: renamed from: l */
    public List<C7964h> f26930l;

    /* JADX INFO: renamed from: m */
    public C7964h f26931m;

    /* JADX INFO: renamed from: n */
    public d f26932n;

    /* JADX INFO: renamed from: o */
    public byte f26933o;

    /* JADX INFO: renamed from: p */
    public int f26934p;

    /* JADX INFO: renamed from: d8.f$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7962f> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7962f mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7962f(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: d8.f$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: d8.f$c$a */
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
                return RETURNS_CONSTANT;
            }
            if (i10 == 1) {
                return CALLS;
            }
            if (i10 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }
    }

    /* JADX INFO: renamed from: d8.f$d */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements Internal3.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);

        private static Internal3.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: d8.f$d$a */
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
                return AT_MOST_ONCE;
            }
            if (i10 == 1) {
                return EXACTLY_ONCE;
            }
            if (i10 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }
    }

    static {
        C7962f c7962f = new C7962f(true);
        f26925q = c7962f;
        c7962f.m26756H();
    }

    /* JADX INFO: renamed from: H */
    private void m26756H() {
        this.f26929k = c.RETURNS_CONSTANT;
        this.f26930l = Collections.emptyList();
        this.f26931m = C7964h.m26816F();
        this.f26932n = d.AT_MOST_ONCE;
    }

    /* JADX INFO: renamed from: I */
    public static b m26757I() {
        return b.m26779r();
    }

    /* JADX INFO: renamed from: J */
    public static b m26758J(C7962f c7962f) {
        return m26757I().mo26481l(c7962f);
    }

    /* JADX INFO: renamed from: z */
    public static C7962f m26766z() {
        return f26925q;
    }

    /* JADX INFO: renamed from: A */
    public C7964h m26767A(int i10) {
        return this.f26930l.get(i10);
    }

    /* JADX INFO: renamed from: B */
    public int m26768B() {
        return this.f26930l.size();
    }

    /* JADX INFO: renamed from: C */
    public c m26769C() {
        return this.f26929k;
    }

    /* JADX INFO: renamed from: D */
    public d m26770D() {
        return this.f26932n;
    }

    /* JADX INFO: renamed from: E */
    public boolean m26771E() {
        return (this.f26928j & 2) == 2;
    }

    /* JADX INFO: renamed from: F */
    public boolean m26772F() {
        return (this.f26928j & 1) == 1;
    }

    /* JADX INFO: renamed from: G */
    public boolean m26773G() {
        return (this.f26928j & 4) == 4;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26757I();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26758J(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26934p;
        if (i10 != -1) {
            return i10;
        }
        int iM33963h = (this.f26928j & 1) == 1 ? CodedOutputStream2.m33963h(1, this.f26929k.getNumber()) : 0;
        for (int i11 = 0; i11 < this.f26930l.size(); i11++) {
            iM33963h += CodedOutputStream2.m33974s(2, this.f26930l.get(i11));
        }
        if ((this.f26928j & 2) == 2) {
            iM33963h += CodedOutputStream2.m33974s(3, this.f26931m);
        }
        if ((this.f26928j & 4) == 4) {
            iM33963h += CodedOutputStream2.m33963h(4, this.f26932n.getNumber());
        }
        int size = iM33963h + this.f26927i.size();
        this.f26934p = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7962f> mo26453e() {
        return f26926r;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        if ((this.f26928j & 1) == 1) {
            codedOutputStream2.m33991S(1, this.f26929k.getNumber());
        }
        for (int i10 = 0; i10 < this.f26930l.size(); i10++) {
            codedOutputStream2.m34002d0(2, this.f26930l.get(i10));
        }
        if ((this.f26928j & 2) == 2) {
            codedOutputStream2.m34002d0(3, this.f26931m);
        }
        if ((this.f26928j & 4) == 4) {
            codedOutputStream2.m33991S(4, this.f26932n.getNumber());
        }
        codedOutputStream2.m34007i0(this.f26927i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26933o;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m26768B(); i10++) {
            if (!m26767A(i10).isInitialized()) {
                this.f26933o = (byte) 0;
                return false;
            }
        }
        if (!m26771E() || m26776y().isInitialized()) {
            this.f26933o = (byte) 1;
            return true;
        }
        this.f26933o = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: y */
    public C7964h m26776y() {
        return this.f26931m;
    }

    public C7962f(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f26933o = (byte) -1;
        this.f26934p = -1;
        this.f26927i = bVar.m34066k();
    }

    public C7962f(boolean z9) {
        this.f26933o = (byte) -1;
        this.f26934p = -1;
        this.f26927i = ByteString4.f36577e;
    }

    public C7962f(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f26933o = (byte) -1;
        this.f26934p = -1;
        m26756H();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        char c10 = 0;
        while (!z9) {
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
                                this.f26928j |= 1;
                                this.f26929k = cVarValueOf;
                            }
                        } else if (iM33915K == 18) {
                            if ((c10 & 2) != 2) {
                                this.f26930l = new ArrayList();
                                c10 = 2;
                            }
                            this.f26930l.add((C7964h) codedInputStream2.m33941u(C7964h.f26950u, extensionRegistryLite2));
                        } else if (iM33915K == 26) {
                            C7964h.b bVarMo26450b = (this.f26928j & 2) == 2 ? this.f26931m.mo26450b() : null;
                            C7964h c7964h = (C7964h) codedInputStream2.m33941u(C7964h.f26950u, extensionRegistryLite2);
                            this.f26931m = c7964h;
                            if (bVarMo26450b != null) {
                                bVarMo26450b.mo26481l(c7964h);
                                this.f26931m = bVarMo26450b.m26852p();
                            }
                            this.f26928j |= 2;
                        } else if (iM33915K != 32) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            int iM33934n2 = codedInputStream2.m33934n();
                            d dVarValueOf = d.valueOf(iM33934n2);
                            if (dVarValueOf == null) {
                                codedOutputStream2M33955J.m34013o0(iM33915K);
                                codedOutputStream2M33955J.m34013o0(iM33934n2);
                            } else {
                                this.f26928j |= 4;
                                this.f26932n = dVarValueOf;
                            }
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f26930l = Collections.unmodifiableList(this.f26930l);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f26927i = bVarM33881r.m33900v();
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
        if ((c10 & 2) == 2) {
            this.f26930l = Collections.unmodifiableList(this.f26930l);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26927i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.f$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7962f, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f26935i;

        /* JADX INFO: renamed from: j */
        public c f26936j = c.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: k */
        public List<C7964h> f26937k = Collections.emptyList();

        /* JADX INFO: renamed from: l */
        public C7964h f26938l = C7964h.m26816F();

        /* JADX INFO: renamed from: m */
        public d f26939m = d.AT_MOST_ONCE;

        public b() {
            m26780t();
        }

        /* JADX INFO: renamed from: r */
        public static b m26779r() {
            return new b();
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7962f build() {
            C7962f c7962fM26782p = m26782p();
            if (c7962fM26782p.isInitialized()) {
                return c7962fM26782p;
            }
            throw AbstractMessageLite2.a.m33859i(c7962fM26782p);
        }

        /* JADX INFO: renamed from: p */
        public C7962f m26782p() {
            C7962f c7962f = new C7962f(this);
            int i10 = this.f26935i;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7962f.f26929k = this.f26936j;
            if ((this.f26935i & 2) == 2) {
                this.f26937k = Collections.unmodifiableList(this.f26937k);
                this.f26935i &= -3;
            }
            c7962f.f26930l = this.f26937k;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            c7962f.f26931m = this.f26938l;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c7962f.f26932n = this.f26939m;
            c7962f.f26928j = i11;
            return c7962f;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26779r().mo26481l(m26782p());
        }

        /* JADX INFO: renamed from: s */
        public final void m26784s() {
            if ((this.f26935i & 2) != 2) {
                this.f26937k = new ArrayList(this.f26937k);
                this.f26935i |= 2;
            }
        }

        /* JADX INFO: renamed from: u */
        public b m26785u(C7964h c7964h) {
            if ((this.f26935i & 4) != 4 || this.f26938l == C7964h.m26816F()) {
                this.f26938l = c7964h;
            } else {
                this.f26938l = C7964h.m26819T(this.f26938l).mo26481l(c7964h).m26852p();
            }
            this.f26935i |= 4;
            return this;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7962f c7962f) {
            if (c7962f == C7962f.m26766z()) {
                return this;
            }
            if (c7962f.m26772F()) {
                m26788x(c7962f.m26769C());
            }
            if (!c7962f.f26930l.isEmpty()) {
                if (this.f26937k.isEmpty()) {
                    this.f26937k = c7962f.f26930l;
                    this.f26935i &= -3;
                } else {
                    m26784s();
                    this.f26937k.addAll(c7962f.f26930l);
                }
            }
            if (c7962f.m26771E()) {
                m26785u(c7962f.m26776y());
            }
            if (c7962f.m26773G()) {
                m26789y(c7962f.m26770D());
            }
            m34067m(m34066k().m33883b(c7962f.f26927i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7962f c7962f = null;
            try {
                try {
                    C7962f c7962fMo26458d = C7962f.f26926r.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7962fMo26458d != null) {
                        mo26481l(c7962fMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7962f c7962f2 = (C7962f) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7962f = c7962f2;
                        if (c7962f != null) {
                            mo26481l(c7962f);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7962f != null) {
                    mo26481l(c7962f);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        public b m26788x(c cVar) {
            cVar.getClass();
            this.f26935i |= 1;
            this.f26936j = cVar;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m26789y(d dVar) {
            dVar.getClass();
            this.f26935i |= 8;
            this.f26939m = dVar;
            return this;
        }

        /* JADX INFO: renamed from: t */
        private void m26780t() {
        }
    }
}
