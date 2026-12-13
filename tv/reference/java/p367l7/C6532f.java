package p367l7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p437s7.AbstractMessageLite2;
import p437s7.AbstractParser2;
import p437s7.ByteString4;
import p437s7.CodedInputStream2;
import p437s7.CodedOutputStream2;
import p437s7.ExtensionRegistryLite2;
import p437s7.GeneratedMessageLite2;
import p437s7.Internal3;
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.f */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6532f extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: q */
    public static final C6532f f17714q;

    /* JADX INFO: renamed from: r */
    public static Parser9<C6532f> f17715r = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f17716i;

    /* JADX INFO: renamed from: j */
    public int f17717j;

    /* JADX INFO: renamed from: k */
    public c f17718k;

    /* JADX INFO: renamed from: l */
    public List<C6534h> f17719l;

    /* JADX INFO: renamed from: m */
    public C6534h f17720m;

    /* JADX INFO: renamed from: n */
    public d f17721n;

    /* JADX INFO: renamed from: o */
    public byte f17722o;

    /* JADX INFO: renamed from: p */
    public int f17723p;

    /* JADX INFO: renamed from: l7.f$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6532f> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6532f mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6532f(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: l7.f$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: l7.f$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a implements Internal3.b<c> {
            @Override // p437s7.Internal3.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo20166a(int i9) {
                return c.valueOf(i9);
            }
        }

        c(int i9, int i10) {
            this.value = i10;
        }

        @Override // p437s7.Internal3.a
        public final int getNumber() {
            return this.value;
        }

        public static c valueOf(int i9) {
            if (i9 == 0) {
                return RETURNS_CONSTANT;
            }
            if (i9 == 1) {
                return CALLS;
            }
            if (i9 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }
    }

    /* JADX INFO: renamed from: l7.f$d */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements Internal3.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);

        private static Internal3.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: l7.f$d$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a implements Internal3.b<d> {
            @Override // p437s7.Internal3.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d mo20166a(int i9) {
                return d.valueOf(i9);
            }
        }

        d(int i9, int i10) {
            this.value = i10;
        }

        @Override // p437s7.Internal3.a
        public final int getNumber() {
            return this.value;
        }

        public static d valueOf(int i9) {
            if (i9 == 0) {
                return AT_MOST_ONCE;
            }
            if (i9 == 1) {
                return EXACTLY_ONCE;
            }
            if (i9 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }
    }

    static {
        C6532f c6532f = new C6532f(true);
        f17714q = c6532f;
        c6532f.m20369H();
    }

    /* JADX INFO: renamed from: H */
    private void m20369H() {
        this.f17718k = c.RETURNS_CONSTANT;
        this.f17719l = Collections.emptyList();
        this.f17720m = C6534h.m20429F();
        this.f17721n = d.AT_MOST_ONCE;
    }

    /* JADX INFO: renamed from: I */
    public static b m20370I() {
        return b.m20392r();
    }

    /* JADX INFO: renamed from: J */
    public static b m20371J(C6532f c6532f) {
        return m20370I().mo20094l(c6532f);
    }

    /* JADX INFO: renamed from: z */
    public static C6532f m20379z() {
        return f17714q;
    }

    /* JADX INFO: renamed from: A */
    public C6534h m20380A(int i9) {
        return this.f17719l.get(i9);
    }

    /* JADX INFO: renamed from: B */
    public int m20381B() {
        return this.f17719l.size();
    }

    /* JADX INFO: renamed from: C */
    public c m20382C() {
        return this.f17718k;
    }

    /* JADX INFO: renamed from: D */
    public d m20383D() {
        return this.f17721n;
    }

    /* JADX INFO: renamed from: E */
    public boolean m20384E() {
        return (this.f17717j & 2) == 2;
    }

    /* JADX INFO: renamed from: F */
    public boolean m20385F() {
        return (this.f17717j & 1) == 1;
    }

    /* JADX INFO: renamed from: G */
    public boolean m20386G() {
        return (this.f17717j & 4) == 4;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20370I();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20371J(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17723p;
        if (i9 != -1) {
            return i9;
        }
        int iM24023h = (this.f17717j & 1) == 1 ? CodedOutputStream2.m24023h(1, this.f17718k.getNumber()) : 0;
        for (int i10 = 0; i10 < this.f17719l.size(); i10++) {
            iM24023h += CodedOutputStream2.m24034s(2, this.f17719l.get(i10));
        }
        if ((this.f17717j & 2) == 2) {
            iM24023h += CodedOutputStream2.m24034s(3, this.f17720m);
        }
        if ((this.f17717j & 4) == 4) {
            iM24023h += CodedOutputStream2.m24023h(4, this.f17721n.getNumber());
        }
        int size = iM24023h + this.f17716i.size();
        this.f17723p = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6532f> mo20066e() {
        return f17715r;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        if ((this.f17717j & 1) == 1) {
            codedOutputStream2.m24051S(1, this.f17718k.getNumber());
        }
        for (int i9 = 0; i9 < this.f17719l.size(); i9++) {
            codedOutputStream2.m24062d0(2, this.f17719l.get(i9));
        }
        if ((this.f17717j & 2) == 2) {
            codedOutputStream2.m24062d0(3, this.f17720m);
        }
        if ((this.f17717j & 4) == 4) {
            codedOutputStream2.m24051S(4, this.f17721n.getNumber());
        }
        codedOutputStream2.m24067i0(this.f17716i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17722o;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i9 = 0; i9 < m20381B(); i9++) {
            if (!m20380A(i9).isInitialized()) {
                this.f17722o = (byte) 0;
                return false;
            }
        }
        if (!m20384E() || m20389y().isInitialized()) {
            this.f17722o = (byte) 1;
            return true;
        }
        this.f17722o = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: y */
    public C6534h m20389y() {
        return this.f17720m;
    }

    public C6532f(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f17722o = (byte) -1;
        this.f17723p = -1;
        this.f17716i = bVar.m24126k();
    }

    public C6532f(boolean z9) {
        this.f17722o = (byte) -1;
        this.f17723p = -1;
        this.f17716i = ByteString4.f20256e;
    }

    public C6532f(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17722o = (byte) -1;
        this.f17723p = -1;
        m20369H();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        char c9 = 0;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 8) {
                            int iM23994n = codedInputStream2.m23994n();
                            c cVarValueOf = c.valueOf(iM23994n);
                            if (cVarValueOf == null) {
                                codedOutputStream2M24015J.m24073o0(iM23975K);
                                codedOutputStream2M24015J.m24073o0(iM23994n);
                            } else {
                                this.f17717j |= 1;
                                this.f17718k = cVarValueOf;
                            }
                        } else if (iM23975K == 18) {
                            if ((c9 & 2) != 2) {
                                this.f17719l = new ArrayList();
                                c9 = 2;
                            }
                            this.f17719l.add((C6534h) codedInputStream2.m24001u(C6534h.f17739u, extensionRegistryLite2));
                        } else if (iM23975K == 26) {
                            C6534h.b bVarMo20063b = (this.f17717j & 2) == 2 ? this.f17720m.mo20063b() : null;
                            C6534h c6534h = (C6534h) codedInputStream2.m24001u(C6534h.f17739u, extensionRegistryLite2);
                            this.f17720m = c6534h;
                            if (bVarMo20063b != null) {
                                bVarMo20063b.mo20094l(c6534h);
                                this.f17720m = bVarMo20063b.m20465p();
                            }
                            this.f17717j |= 2;
                        } else if (iM23975K != 32) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            int iM23994n2 = codedInputStream2.m23994n();
                            d dVarValueOf = d.valueOf(iM23994n2);
                            if (dVarValueOf == null) {
                                codedOutputStream2M24015J.m24073o0(iM23975K);
                                codedOutputStream2M24015J.m24073o0(iM23994n2);
                            } else {
                                this.f17717j |= 4;
                                this.f17721n = dVarValueOf;
                            }
                        }
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e9) {
                    throw e9.m24162i(this);
                } catch (IOException e10) {
                    throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                }
            } catch (Throwable th) {
                if ((c9 & 2) == 2) {
                    this.f17719l = Collections.unmodifiableList(this.f17719l);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17716i = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if ((c9 & 2) == 2) {
            this.f17719l = Collections.unmodifiableList(this.f17719l);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17716i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.f$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6532f, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f17724i;

        /* JADX INFO: renamed from: j */
        public c f17725j = c.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: k */
        public List<C6534h> f17726k = Collections.emptyList();

        /* JADX INFO: renamed from: l */
        public C6534h f17727l = C6534h.m20429F();

        /* JADX INFO: renamed from: m */
        public d f17728m = d.AT_MOST_ONCE;

        public b() {
            m20393t();
        }

        /* JADX INFO: renamed from: r */
        public static b m20392r() {
            return new b();
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6532f build() {
            C6532f c6532fM20395p = m20395p();
            if (c6532fM20395p.isInitialized()) {
                return c6532fM20395p;
            }
            throw AbstractMessageLite2.a.m23919i(c6532fM20395p);
        }

        /* JADX INFO: renamed from: p */
        public C6532f m20395p() {
            C6532f c6532f = new C6532f(this);
            int i9 = this.f17724i;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6532f.f17718k = this.f17725j;
            if ((this.f17724i & 2) == 2) {
                this.f17726k = Collections.unmodifiableList(this.f17726k);
                this.f17724i &= -3;
            }
            c6532f.f17719l = this.f17726k;
            if ((i9 & 4) == 4) {
                i10 |= 2;
            }
            c6532f.f17720m = this.f17727l;
            if ((i9 & 8) == 8) {
                i10 |= 4;
            }
            c6532f.f17721n = this.f17728m;
            c6532f.f17717j = i10;
            return c6532f;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20392r().mo20094l(m20395p());
        }

        /* JADX INFO: renamed from: s */
        public final void m20397s() {
            if ((this.f17724i & 2) != 2) {
                this.f17726k = new ArrayList(this.f17726k);
                this.f17724i |= 2;
            }
        }

        /* JADX INFO: renamed from: u */
        public b m20398u(C6534h c6534h) {
            if ((this.f17724i & 4) != 4 || this.f17727l == C6534h.m20429F()) {
                this.f17727l = c6534h;
            } else {
                this.f17727l = C6534h.m20432T(this.f17727l).mo20094l(c6534h).m20465p();
            }
            this.f17724i |= 4;
            return this;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6532f c6532f) {
            if (c6532f == C6532f.m20379z()) {
                return this;
            }
            if (c6532f.m20385F()) {
                m20401x(c6532f.m20382C());
            }
            if (!c6532f.f17719l.isEmpty()) {
                if (this.f17726k.isEmpty()) {
                    this.f17726k = c6532f.f17719l;
                    this.f17724i &= -3;
                } else {
                    m20397s();
                    this.f17726k.addAll(c6532f.f17719l);
                }
            }
            if (c6532f.m20384E()) {
                m20398u(c6532f.m20389y());
            }
            if (c6532f.m20386G()) {
                m20402y(c6532f.m20383D());
            }
            m24127m(m24126k().m23943b(c6532f.f17716i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6532f c6532f = null;
            try {
                try {
                    C6532f c6532fMo20071b = C6532f.f17715r.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6532fMo20071b != null) {
                        mo20094l(c6532fMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6532f c6532f2 = (C6532f) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6532f = c6532f2;
                        if (c6532f != null) {
                            mo20094l(c6532f);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6532f != null) {
                    mo20094l(c6532f);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        public b m20401x(c cVar) {
            cVar.getClass();
            this.f17724i |= 1;
            this.f17725j = cVar;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m20402y(d dVar) {
            dVar.getClass();
            this.f17724i |= 8;
            this.f17728m = dVar;
            return this;
        }

        /* JADX INFO: renamed from: t */
        private void m20393t() {
        }
    }
}
