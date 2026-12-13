package p367l7;

import java.io.IOException;
import java.io.InputStream;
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
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.m */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6539m extends GeneratedMessageLite2.d<C6539m> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: r */
    public static final C6539m f17812r;

    /* JADX INFO: renamed from: s */
    public static Parser9<C6539m> f17813s = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17814j;

    /* JADX INFO: renamed from: k */
    public int f17815k;

    /* JADX INFO: renamed from: l */
    public C6542p f17816l;

    /* JADX INFO: renamed from: m */
    public C6541o f17817m;

    /* JADX INFO: renamed from: n */
    public C6538l f17818n;

    /* JADX INFO: renamed from: o */
    public List<C6529c> f17819o;

    /* JADX INFO: renamed from: p */
    public byte f17820p;

    /* JADX INFO: renamed from: q */
    public int f17821q;

    /* JADX INFO: renamed from: l7.m$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6539m> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6539m mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6539m(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6539m c6539m = new C6539m(true);
        f17812r = c6539m;
        c6539m.m20611S();
    }

    /* JADX INFO: renamed from: K */
    public static C6539m m20610K() {
        return f17812r;
    }

    /* JADX INFO: renamed from: S */
    private void m20611S() {
        this.f17816l = C6542p.m20772u();
        this.f17817m = C6541o.m20721u();
        this.f17818n = C6538l.m20568K();
        this.f17819o = Collections.emptyList();
    }

    /* JADX INFO: renamed from: T */
    public static b m20612T() {
        return b.m20629w();
    }

    /* JADX INFO: renamed from: U */
    public static b m20613U(C6539m c6539m) {
        return m20612T().mo20094l(c6539m);
    }

    /* JADX INFO: renamed from: X */
    public static C6539m m20614X(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f17813s.mo23920a(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: H */
    public C6529c m20615H(int i9) {
        return this.f17819o.get(i9);
    }

    /* JADX INFO: renamed from: I */
    public int m20616I() {
        return this.f17819o.size();
    }

    /* JADX INFO: renamed from: J */
    public List<C6529c> m20617J() {
        return this.f17819o;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C6539m mo20251a() {
        return f17812r;
    }

    /* JADX INFO: renamed from: M */
    public C6538l m20619M() {
        return this.f17818n;
    }

    /* JADX INFO: renamed from: N */
    public C6541o m20620N() {
        return this.f17817m;
    }

    /* JADX INFO: renamed from: O */
    public C6542p m20621O() {
        return this.f17816l;
    }

    /* JADX INFO: renamed from: P */
    public boolean m20622P() {
        return (this.f17815k & 4) == 4;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m20623Q() {
        return (this.f17815k & 2) == 2;
    }

    /* JADX INFO: renamed from: R */
    public boolean m20624R() {
        return (this.f17815k & 1) == 1;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20612T();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20613U(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17821q;
        if (i9 != -1) {
            return i9;
        }
        int iM24034s = (this.f17815k & 1) == 1 ? CodedOutputStream2.m24034s(1, this.f17816l) : 0;
        if ((this.f17815k & 2) == 2) {
            iM24034s += CodedOutputStream2.m24034s(2, this.f17817m);
        }
        if ((this.f17815k & 4) == 4) {
            iM24034s += CodedOutputStream2.m24034s(3, this.f17818n);
        }
        for (int i10 = 0; i10 < this.f17819o.size(); i10++) {
            iM24034s += CodedOutputStream2.m24034s(4, this.f17819o.get(i10));
        }
        int iM24134t = iM24034s + m24134t() + this.f17814j.size();
        this.f17821q = iM24134t;
        return iM24134t;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6539m> mo20066e() {
        return f17813s;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17815k & 1) == 1) {
            codedOutputStream2.m24062d0(1, this.f17816l);
        }
        if ((this.f17815k & 2) == 2) {
            codedOutputStream2.m24062d0(2, this.f17817m);
        }
        if ((this.f17815k & 4) == 4) {
            codedOutputStream2.m24062d0(3, this.f17818n);
        }
        for (int i9 = 0; i9 < this.f17819o.size(); i9++) {
            codedOutputStream2.m24062d0(4, this.f17819o.get(i9));
        }
        aVarM24139y.m24141a(200, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17814j);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17820p;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m20623Q() && !m20620N().isInitialized()) {
            this.f17820p = (byte) 0;
            return false;
        }
        if (m20622P() && !m20619M().isInitialized()) {
            this.f17820p = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20616I(); i9++) {
            if (!m20615H(i9).isInitialized()) {
                this.f17820p = (byte) 0;
                return false;
            }
        }
        if (m24133s()) {
            this.f17820p = (byte) 1;
            return true;
        }
        this.f17820p = (byte) 0;
        return false;
    }

    public C6539m(GeneratedMessageLite2.c<C6539m, ?> cVar) {
        super(cVar);
        this.f17820p = (byte) -1;
        this.f17821q = -1;
        this.f17814j = cVar.m24126k();
    }

    public C6539m(boolean z9) {
        this.f17820p = (byte) -1;
        this.f17821q = -1;
        this.f17814j = ByteString4.f20256e;
    }

    public C6539m(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17820p = (byte) -1;
        this.f17821q = -1;
        m20611S();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        char c9 = 0;
        while (!z9) {
            try {
                try {
                    try {
                        int iM23975K = codedInputStream2.m23975K();
                        if (iM23975K != 0) {
                            if (iM23975K == 10) {
                                C6542p.b bVarMo20063b = (this.f17815k & 1) == 1 ? this.f17816l.mo20063b() : null;
                                C6542p c6542p = (C6542p) codedInputStream2.m24001u(C6542p.f17885n, extensionRegistryLite2);
                                this.f17816l = c6542p;
                                if (bVarMo20063b != null) {
                                    bVarMo20063b.mo20094l(c6542p);
                                    this.f17816l = bVarMo20063b.m20785p();
                                }
                                this.f17815k |= 1;
                            } else if (iM23975K == 18) {
                                C6541o.b bVarMo20063b2 = (this.f17815k & 2) == 2 ? this.f17817m.mo20063b() : null;
                                C6541o c6541o = (C6541o) codedInputStream2.m24001u(C6541o.f17864n, extensionRegistryLite2);
                                this.f17817m = c6541o;
                                if (bVarMo20063b2 != null) {
                                    bVarMo20063b2.mo20094l(c6541o);
                                    this.f17817m = bVarMo20063b2.m20734p();
                                }
                                this.f17815k |= 2;
                            } else if (iM23975K == 26) {
                                C6538l.b bVarMo20063b3 = (this.f17815k & 4) == 4 ? this.f17818n.mo20063b() : null;
                                C6538l c6538l = (C6538l) codedInputStream2.m24001u(C6538l.f17796t, extensionRegistryLite2);
                                this.f17818n = c6538l;
                                if (bVarMo20063b3 != null) {
                                    bVarMo20063b3.mo20094l(c6538l);
                                    this.f17818n = bVarMo20063b3.m20601u();
                                }
                                this.f17815k |= 4;
                            } else if (iM23975K != 34) {
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                }
                            } else {
                                int i9 = (c9 == true ? 1 : 0) & '\b';
                                c9 = c9;
                                if (i9 != 8) {
                                    this.f17819o = new ArrayList();
                                    c9 = '\b';
                                }
                                this.f17819o.add((C6529c) codedInputStream2.m24001u(C6529c.f17633S, extensionRegistryLite2));
                            }
                        }
                        z9 = true;
                    } catch (InvalidProtocolBufferException2 e9) {
                        throw e9.m24162i(this);
                    }
                } catch (IOException e10) {
                    throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                }
            } catch (Throwable th) {
                if (((c9 == true ? 1 : 0) & '\b') == 8) {
                    this.f17819o = Collections.unmodifiableList(this.f17819o);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17814j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if (((c9 == true ? 1 : 0) & '\b') == 8) {
            this.f17819o = Collections.unmodifiableList(this.f17819o);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17814j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.m$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6539m, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17822k;

        /* JADX INFO: renamed from: l */
        public C6542p f17823l = C6542p.m20772u();

        /* JADX INFO: renamed from: m */
        public C6541o f17824m = C6541o.m20721u();

        /* JADX INFO: renamed from: n */
        public C6538l f17825n = C6538l.m20568K();

        /* JADX INFO: renamed from: o */
        public List<C6529c> f17826o = Collections.emptyList();

        public b() {
            m20630y();
        }

        /* JADX INFO: renamed from: w */
        public static b m20629w() {
            return new b();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6539m c6539m = null;
            try {
                try {
                    C6539m c6539mMo20071b = C6539m.f17813s.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6539mMo20071b != null) {
                        mo20094l(c6539mMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6539m c6539m2 = (C6539m) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6539m = c6539m2;
                        if (c6539m != null) {
                            mo20094l(c6539m);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6539m != null) {
                    mo20094l(c6539m);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: B */
        public b m20632B(C6538l c6538l) {
            if ((this.f17822k & 4) != 4 || this.f17825n == C6538l.m20568K()) {
                this.f17825n = c6538l;
            } else {
                this.f17825n = C6538l.m20571c0(this.f17825n).mo20094l(c6538l).m20601u();
            }
            this.f17822k |= 4;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m20633C(C6541o c6541o) {
            if ((this.f17822k & 2) != 2 || this.f17824m == C6541o.m20721u()) {
                this.f17824m = c6541o;
            } else {
                this.f17824m = C6541o.m20724z(this.f17824m).mo20094l(c6541o).m20734p();
            }
            this.f17822k |= 2;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m20634D(C6542p c6542p) {
            if ((this.f17822k & 1) != 1 || this.f17823l == C6542p.m20772u()) {
                this.f17823l = c6542p;
            } else {
                this.f17823l = C6542p.m20775z(this.f17823l).mo20094l(c6542p).m20785p();
            }
            this.f17822k |= 1;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6539m build() {
            C6539m c6539mM20636u = m20636u();
            if (c6539mM20636u.isInitialized()) {
                return c6539mM20636u;
            }
            throw AbstractMessageLite2.a.m23919i(c6539mM20636u);
        }

        /* JADX INFO: renamed from: u */
        public C6539m m20636u() {
            C6539m c6539m = new C6539m(this);
            int i9 = this.f17822k;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6539m.f17816l = this.f17823l;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6539m.f17817m = this.f17824m;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6539m.f17818n = this.f17825n;
            if ((this.f17822k & 8) == 8) {
                this.f17826o = Collections.unmodifiableList(this.f17826o);
                this.f17822k &= -9;
            }
            c6539m.f17819o = this.f17826o;
            c6539m.f17815k = i10;
            return c6539m;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20629w().mo20094l(m20636u());
        }

        /* JADX INFO: renamed from: x */
        public final void m20638x() {
            if ((this.f17822k & 8) != 8) {
                this.f17826o = new ArrayList(this.f17826o);
                this.f17822k |= 8;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6539m c6539m) {
            if (c6539m == C6539m.m20610K()) {
                return this;
            }
            if (c6539m.m20624R()) {
                m20634D(c6539m.m20621O());
            }
            if (c6539m.m20623Q()) {
                m20633C(c6539m.m20620N());
            }
            if (c6539m.m20622P()) {
                m20632B(c6539m.m20619M());
            }
            if (!c6539m.f17819o.isEmpty()) {
                if (this.f17826o.isEmpty()) {
                    this.f17826o = c6539m.f17819o;
                    this.f17822k &= -9;
                } else {
                    m20638x();
                    this.f17826o.addAll(c6539m.f17819o);
                }
            }
            m24131r(c6539m);
            m24127m(m24126k().m23943b(c6539m.f17814j));
            return this;
        }

        /* JADX INFO: renamed from: y */
        private void m20630y() {
        }
    }
}
