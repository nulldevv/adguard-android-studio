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

/* JADX INFO: renamed from: l7.h */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6534h extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: t */
    public static final C6534h f17738t;

    /* JADX INFO: renamed from: u */
    public static Parser9<C6534h> f17739u = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f17740i;

    /* JADX INFO: renamed from: j */
    public int f17741j;

    /* JADX INFO: renamed from: k */
    public int f17742k;

    /* JADX INFO: renamed from: l */
    public int f17743l;

    /* JADX INFO: renamed from: m */
    public c f17744m;

    /* JADX INFO: renamed from: n */
    public C6543q f17745n;

    /* JADX INFO: renamed from: o */
    public int f17746o;

    /* JADX INFO: renamed from: p */
    public List<C6534h> f17747p;

    /* JADX INFO: renamed from: q */
    public List<C6534h> f17748q;

    /* JADX INFO: renamed from: r */
    public byte f17749r;

    /* JADX INFO: renamed from: s */
    public int f17750s;

    /* JADX INFO: renamed from: l7.h$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6534h> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6534h mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6534h(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: l7.h$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: l7.h$c$a */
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
                return TRUE;
            }
            if (i9 == 1) {
                return FALSE;
            }
            if (i9 != 2) {
                return null;
            }
            return NULL;
        }
    }

    static {
        C6534h c6534h = new C6534h(true);
        f17738t = c6534h;
        c6534h.m20430R();
    }

    /* JADX INFO: renamed from: F */
    public static C6534h m20429F() {
        return f17738t;
    }

    /* JADX INFO: renamed from: R */
    private void m20430R() {
        this.f17742k = 0;
        this.f17743l = 0;
        this.f17744m = c.TRUE;
        this.f17745n = C6543q.m20807Y();
        this.f17746o = 0;
        this.f17747p = Collections.emptyList();
        this.f17748q = Collections.emptyList();
    }

    /* JADX INFO: renamed from: S */
    public static b m20431S() {
        return b.m20460r();
    }

    /* JADX INFO: renamed from: T */
    public static b m20432T(C6534h c6534h) {
        return m20431S().mo20094l(c6534h);
    }

    /* JADX INFO: renamed from: C */
    public C6534h m20442C(int i9) {
        return this.f17747p.get(i9);
    }

    /* JADX INFO: renamed from: D */
    public int m20443D() {
        return this.f17747p.size();
    }

    /* JADX INFO: renamed from: E */
    public c m20444E() {
        return this.f17744m;
    }

    /* JADX INFO: renamed from: G */
    public int m20445G() {
        return this.f17742k;
    }

    /* JADX INFO: renamed from: H */
    public C6543q m20446H() {
        return this.f17745n;
    }

    /* JADX INFO: renamed from: I */
    public int m20447I() {
        return this.f17746o;
    }

    /* JADX INFO: renamed from: J */
    public C6534h m20448J(int i9) {
        return this.f17748q.get(i9);
    }

    /* JADX INFO: renamed from: K */
    public int m20449K() {
        return this.f17748q.size();
    }

    /* JADX INFO: renamed from: L */
    public int m20450L() {
        return this.f17743l;
    }

    /* JADX INFO: renamed from: M */
    public boolean m20451M() {
        return (this.f17741j & 4) == 4;
    }

    /* JADX INFO: renamed from: N */
    public boolean m20452N() {
        return (this.f17741j & 1) == 1;
    }

    /* JADX INFO: renamed from: O */
    public boolean m20453O() {
        return (this.f17741j & 8) == 8;
    }

    /* JADX INFO: renamed from: P */
    public boolean m20454P() {
        return (this.f17741j & 16) == 16;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m20455Q() {
        return (this.f17741j & 2) == 2;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20431S();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20432T(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17750s;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17741j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17742k) : 0;
        if ((this.f17741j & 2) == 2) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f17743l);
        }
        if ((this.f17741j & 4) == 4) {
            iM24030o += CodedOutputStream2.m24023h(3, this.f17744m.getNumber());
        }
        if ((this.f17741j & 8) == 8) {
            iM24030o += CodedOutputStream2.m24034s(4, this.f17745n);
        }
        if ((this.f17741j & 16) == 16) {
            iM24030o += CodedOutputStream2.m24030o(5, this.f17746o);
        }
        for (int i10 = 0; i10 < this.f17747p.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(6, this.f17747p.get(i10));
        }
        for (int i11 = 0; i11 < this.f17748q.size(); i11++) {
            iM24030o += CodedOutputStream2.m24034s(7, this.f17748q.get(i11));
        }
        int size = iM24030o + this.f17740i.size();
        this.f17750s = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6534h> mo20066e() {
        return f17739u;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        if ((this.f17741j & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f17742k);
        }
        if ((this.f17741j & 2) == 2) {
            codedOutputStream2.m24059a0(2, this.f17743l);
        }
        if ((this.f17741j & 4) == 4) {
            codedOutputStream2.m24051S(3, this.f17744m.getNumber());
        }
        if ((this.f17741j & 8) == 8) {
            codedOutputStream2.m24062d0(4, this.f17745n);
        }
        if ((this.f17741j & 16) == 16) {
            codedOutputStream2.m24059a0(5, this.f17746o);
        }
        for (int i9 = 0; i9 < this.f17747p.size(); i9++) {
            codedOutputStream2.m24062d0(6, this.f17747p.get(i9));
        }
        for (int i10 = 0; i10 < this.f17748q.size(); i10++) {
            codedOutputStream2.m24062d0(7, this.f17748q.get(i10));
        }
        codedOutputStream2.m24067i0(this.f17740i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17749r;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m20453O() && !m20446H().isInitialized()) {
            this.f17749r = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20443D(); i9++) {
            if (!m20442C(i9).isInitialized()) {
                this.f17749r = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < m20449K(); i10++) {
            if (!m20448J(i10).isInitialized()) {
                this.f17749r = (byte) 0;
                return false;
            }
        }
        this.f17749r = (byte) 1;
        return true;
    }

    public C6534h(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f17749r = (byte) -1;
        this.f17750s = -1;
        this.f17740i = bVar.m24126k();
    }

    public C6534h(boolean z9) {
        this.f17749r = (byte) -1;
        this.f17750s = -1;
        this.f17740i = ByteString4.f20256e;
    }

    public C6534h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17749r = (byte) -1;
        this.f17750s = -1;
        m20430R();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        int i9 = 0;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 8) {
                            this.f17741j |= 1;
                            this.f17742k = codedInputStream2.m23999s();
                        } else if (iM23975K == 16) {
                            this.f17741j |= 2;
                            this.f17743l = codedInputStream2.m23999s();
                        } else if (iM23975K == 24) {
                            int iM23994n = codedInputStream2.m23994n();
                            c cVarValueOf = c.valueOf(iM23994n);
                            if (cVarValueOf == null) {
                                codedOutputStream2M24015J.m24073o0(iM23975K);
                                codedOutputStream2M24015J.m24073o0(iM23994n);
                            } else {
                                this.f17741j |= 4;
                                this.f17744m = cVarValueOf;
                            }
                        } else if (iM23975K == 34) {
                            C6543q.c cVarMo20063b = (this.f17741j & 8) == 8 ? this.f17745n.mo20063b() : null;
                            C6543q c6543q = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                            this.f17745n = c6543q;
                            if (cVarMo20063b != null) {
                                cVarMo20063b.mo20094l(c6543q);
                                this.f17745n = cVarMo20063b.m20893u();
                            }
                            this.f17741j |= 8;
                        } else if (iM23975K == 40) {
                            this.f17741j |= 16;
                            this.f17746o = codedInputStream2.m23999s();
                        } else if (iM23975K == 50) {
                            if ((i9 & 32) != 32) {
                                this.f17747p = new ArrayList();
                                i9 |= 32;
                            }
                            this.f17747p.add((C6534h) codedInputStream2.m24001u(f17739u, extensionRegistryLite2));
                        } else if (iM23975K != 58) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            if ((i9 & 64) != 64) {
                                this.f17748q = new ArrayList();
                                i9 |= 64;
                            }
                            this.f17748q.add((C6534h) codedInputStream2.m24001u(f17739u, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((i9 & 32) == 32) {
                        this.f17747p = Collections.unmodifiableList(this.f17747p);
                    }
                    if ((i9 & 64) == 64) {
                        this.f17748q = Collections.unmodifiableList(this.f17748q);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17740i = bVarM23941r.m23960u();
                    }
                    mo24124l();
                    throw th;
                }
            } catch (InvalidProtocolBufferException2 e9) {
                throw e9.m24162i(this);
            } catch (IOException e10) {
                throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
            }
        }
        if ((i9 & 32) == 32) {
            this.f17747p = Collections.unmodifiableList(this.f17747p);
        }
        if ((i9 & 64) == 64) {
            this.f17748q = Collections.unmodifiableList(this.f17748q);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17740i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.h$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6534h, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f17751i;

        /* JADX INFO: renamed from: j */
        public int f17752j;

        /* JADX INFO: renamed from: k */
        public int f17753k;

        /* JADX INFO: renamed from: n */
        public int f17756n;

        /* JADX INFO: renamed from: l */
        public c f17754l = c.TRUE;

        /* JADX INFO: renamed from: m */
        public C6543q f17755m = C6543q.m20807Y();

        /* JADX INFO: renamed from: o */
        public List<C6534h> f17757o = Collections.emptyList();

        /* JADX INFO: renamed from: p */
        public List<C6534h> f17758p = Collections.emptyList();

        public b() {
            m20461u();
        }

        /* JADX INFO: renamed from: r */
        public static b m20460r() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m20462A(int i9) {
            this.f17751i |= 16;
            this.f17756n = i9;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m20463B(int i9) {
            this.f17751i |= 2;
            this.f17753k = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6534h build() {
            C6534h c6534hM20465p = m20465p();
            if (c6534hM20465p.isInitialized()) {
                return c6534hM20465p;
            }
            throw AbstractMessageLite2.a.m23919i(c6534hM20465p);
        }

        /* JADX INFO: renamed from: p */
        public C6534h m20465p() {
            C6534h c6534h = new C6534h(this);
            int i9 = this.f17751i;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6534h.f17742k = this.f17752j;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6534h.f17743l = this.f17753k;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6534h.f17744m = this.f17754l;
            if ((i9 & 8) == 8) {
                i10 |= 8;
            }
            c6534h.f17745n = this.f17755m;
            if ((i9 & 16) == 16) {
                i10 |= 16;
            }
            c6534h.f17746o = this.f17756n;
            if ((this.f17751i & 32) == 32) {
                this.f17757o = Collections.unmodifiableList(this.f17757o);
                this.f17751i &= -33;
            }
            c6534h.f17747p = this.f17757o;
            if ((this.f17751i & 64) == 64) {
                this.f17758p = Collections.unmodifiableList(this.f17758p);
                this.f17751i &= -65;
            }
            c6534h.f17748q = this.f17758p;
            c6534h.f17741j = i10;
            return c6534h;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20460r().mo20094l(m20465p());
        }

        /* JADX INFO: renamed from: s */
        public final void m20467s() {
            if ((this.f17751i & 32) != 32) {
                this.f17757o = new ArrayList(this.f17757o);
                this.f17751i |= 32;
            }
        }

        /* JADX INFO: renamed from: t */
        public final void m20468t() {
            if ((this.f17751i & 64) != 64) {
                this.f17758p = new ArrayList(this.f17758p);
                this.f17751i |= 64;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6534h c6534h) {
            if (c6534h == C6534h.m20429F()) {
                return this;
            }
            if (c6534h.m20452N()) {
                m20473z(c6534h.m20445G());
            }
            if (c6534h.m20455Q()) {
                m20463B(c6534h.m20450L());
            }
            if (c6534h.m20451M()) {
                m20472y(c6534h.m20444E());
            }
            if (c6534h.m20453O()) {
                m20471x(c6534h.m20446H());
            }
            if (c6534h.m20454P()) {
                m20462A(c6534h.m20447I());
            }
            if (!c6534h.f17747p.isEmpty()) {
                if (this.f17757o.isEmpty()) {
                    this.f17757o = c6534h.f17747p;
                    this.f17751i &= -33;
                } else {
                    m20467s();
                    this.f17757o.addAll(c6534h.f17747p);
                }
            }
            if (!c6534h.f17748q.isEmpty()) {
                if (this.f17758p.isEmpty()) {
                    this.f17758p = c6534h.f17748q;
                    this.f17751i &= -65;
                } else {
                    m20468t();
                    this.f17758p.addAll(c6534h.f17748q);
                }
            }
            m24127m(m24126k().m23943b(c6534h.f17740i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6534h c6534h = null;
            try {
                try {
                    C6534h c6534hMo20071b = C6534h.f17739u.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6534hMo20071b != null) {
                        mo20094l(c6534hMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6534h c6534h2 = (C6534h) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6534h = c6534h2;
                        if (c6534h != null) {
                            mo20094l(c6534h);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6534h != null) {
                    mo20094l(c6534h);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        public b m20471x(C6543q c6543q) {
            if ((this.f17751i & 8) != 8 || this.f17755m == C6543q.m20807Y()) {
                this.f17755m = c6543q;
            } else {
                this.f17755m = C6543q.m20810z0(this.f17755m).mo20094l(c6543q).m20893u();
            }
            this.f17751i |= 8;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m20472y(c cVar) {
            cVar.getClass();
            this.f17751i |= 4;
            this.f17754l = cVar;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m20473z(int i9) {
            this.f17751i |= 1;
            this.f17752j = i9;
            return this;
        }

        /* JADX INFO: renamed from: u */
        private void m20461u() {
        }
    }
}
