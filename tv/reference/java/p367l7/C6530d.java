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
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.d */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6530d extends GeneratedMessageLite2.d<C6530d> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: q */
    public static final C6530d f17693q;

    /* JADX INFO: renamed from: r */
    public static Parser9<C6530d> f17694r = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17695j;

    /* JADX INFO: renamed from: k */
    public int f17696k;

    /* JADX INFO: renamed from: l */
    public int f17697l;

    /* JADX INFO: renamed from: m */
    public List<C6547u> f17698m;

    /* JADX INFO: renamed from: n */
    public List<Integer> f17699n;

    /* JADX INFO: renamed from: o */
    public byte f17700o;

    /* JADX INFO: renamed from: p */
    public int f17701p;

    /* JADX INFO: renamed from: l7.d$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6530d> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6530d mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6530d(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6530d c6530d = new C6530d(true);
        f17693q = c6530d;
        c6530d.m20324P();
    }

    /* JADX INFO: renamed from: H */
    public static C6530d m20323H() {
        return f17693q;
    }

    /* JADX INFO: renamed from: P */
    private void m20324P() {
        this.f17697l = 6;
        this.f17698m = Collections.emptyList();
        this.f17699n = Collections.emptyList();
    }

    /* JADX INFO: renamed from: Q */
    public static b m20325Q() {
        return b.m20338w();
    }

    /* JADX INFO: renamed from: R */
    public static b m20326R(C6530d c6530d) {
        return m20325Q().mo20094l(c6530d);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public C6530d mo20251a() {
        return f17693q;
    }

    /* JADX INFO: renamed from: J */
    public int m20328J() {
        return this.f17697l;
    }

    /* JADX INFO: renamed from: K */
    public C6547u m20329K(int i9) {
        return this.f17698m.get(i9);
    }

    /* JADX INFO: renamed from: L */
    public int m20330L() {
        return this.f17698m.size();
    }

    /* JADX INFO: renamed from: M */
    public List<C6547u> m20331M() {
        return this.f17698m;
    }

    /* JADX INFO: renamed from: N */
    public List<Integer> m20332N() {
        return this.f17699n;
    }

    /* JADX INFO: renamed from: O */
    public boolean m20333O() {
        return (this.f17696k & 1) == 1;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20325Q();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20326R(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17701p;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17696k & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17697l) : 0;
        for (int i10 = 0; i10 < this.f17698m.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(2, this.f17698m.get(i10));
        }
        int iM24031p = 0;
        for (int i11 = 0; i11 < this.f17699n.size(); i11++) {
            iM24031p += CodedOutputStream2.m24031p(this.f17699n.get(i11).intValue());
        }
        int size = iM24030o + iM24031p + (m20332N().size() * 2) + m24134t() + this.f17695j.size();
        this.f17701p = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6530d> mo20066e() {
        return f17694r;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17696k & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f17697l);
        }
        for (int i9 = 0; i9 < this.f17698m.size(); i9++) {
            codedOutputStream2.m24062d0(2, this.f17698m.get(i9));
        }
        for (int i10 = 0; i10 < this.f17699n.size(); i10++) {
            codedOutputStream2.m24059a0(31, this.f17699n.get(i10).intValue());
        }
        aVarM24139y.m24141a(19000, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17695j);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17700o;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i9 = 0; i9 < m20330L(); i9++) {
            if (!m20329K(i9).isInitialized()) {
                this.f17700o = (byte) 0;
                return false;
            }
        }
        if (m24133s()) {
            this.f17700o = (byte) 1;
            return true;
        }
        this.f17700o = (byte) 0;
        return false;
    }

    public C6530d(GeneratedMessageLite2.c<C6530d, ?> cVar) {
        super(cVar);
        this.f17700o = (byte) -1;
        this.f17701p = -1;
        this.f17695j = cVar.m24126k();
    }

    public C6530d(boolean z9) {
        this.f17700o = (byte) -1;
        this.f17701p = -1;
        this.f17695j = ByteString4.f20256e;
    }

    public C6530d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17700o = (byte) -1;
        this.f17701p = -1;
        m20324P();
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
                            this.f17696k |= 1;
                            this.f17697l = codedInputStream2.m23999s();
                        } else if (iM23975K == 18) {
                            if ((i9 & 2) != 2) {
                                this.f17698m = new ArrayList();
                                i9 |= 2;
                            }
                            this.f17698m.add((C6547u) codedInputStream2.m24001u(C6547u.f17999u, extensionRegistryLite2));
                        } else if (iM23975K == 248) {
                            if ((i9 & 4) != 4) {
                                this.f17699n = new ArrayList();
                                i9 |= 4;
                            }
                            this.f17699n.add(Integer.valueOf(codedInputStream2.m23999s()));
                        } else if (iM23975K != 250) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                            if ((i9 & 4) != 4 && codedInputStream2.m23987e() > 0) {
                                this.f17699n = new ArrayList();
                                i9 |= 4;
                            }
                            while (codedInputStream2.m23987e() > 0) {
                                this.f17699n.add(Integer.valueOf(codedInputStream2.m23999s()));
                            }
                            codedInputStream2.m23989i(iM23990j);
                        }
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e9) {
                    throw e9.m24162i(this);
                } catch (IOException e10) {
                    throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                }
            } catch (Throwable th) {
                if ((i9 & 2) == 2) {
                    this.f17698m = Collections.unmodifiableList(this.f17698m);
                }
                if ((i9 & 4) == 4) {
                    this.f17699n = Collections.unmodifiableList(this.f17699n);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17695j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if ((i9 & 2) == 2) {
            this.f17698m = Collections.unmodifiableList(this.f17698m);
        }
        if ((i9 & 4) == 4) {
            this.f17699n = Collections.unmodifiableList(this.f17699n);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17695j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.d$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6530d, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17702k;

        /* JADX INFO: renamed from: l */
        public int f17703l = 6;

        /* JADX INFO: renamed from: m */
        public List<C6547u> f17704m = Collections.emptyList();

        /* JADX INFO: renamed from: n */
        public List<Integer> f17705n = Collections.emptyList();

        public b() {
            m20340z();
        }

        /* JADX INFO: renamed from: w */
        public static b m20338w() {
            return new b();
        }

        /* JADX INFO: renamed from: y */
        private void m20339y() {
            if ((this.f17702k & 4) != 4) {
                this.f17705n = new ArrayList(this.f17705n);
                this.f17702k |= 4;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6530d c6530d) {
            if (c6530d == C6530d.m20323H()) {
                return this;
            }
            if (c6530d.m20333O()) {
                m20343C(c6530d.m20328J());
            }
            if (!c6530d.f17698m.isEmpty()) {
                if (this.f17704m.isEmpty()) {
                    this.f17704m = c6530d.f17698m;
                    this.f17702k &= -3;
                } else {
                    m20347x();
                    this.f17704m.addAll(c6530d.f17698m);
                }
            }
            if (!c6530d.f17699n.isEmpty()) {
                if (this.f17705n.isEmpty()) {
                    this.f17705n = c6530d.f17699n;
                    this.f17702k &= -5;
                } else {
                    m20339y();
                    this.f17705n.addAll(c6530d.f17699n);
                }
            }
            m24131r(c6530d);
            m24127m(m24126k().m23943b(c6530d.f17695j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6530d c6530d = null;
            try {
                try {
                    C6530d c6530dMo20071b = C6530d.f17694r.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6530dMo20071b != null) {
                        mo20094l(c6530dMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6530d c6530d2 = (C6530d) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6530d = c6530d2;
                        if (c6530d != null) {
                            mo20094l(c6530d);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6530d != null) {
                    mo20094l(c6530d);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: C */
        public b m20343C(int i9) {
            this.f17702k |= 1;
            this.f17703l = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6530d build() {
            C6530d c6530dM20345u = m20345u();
            if (c6530dM20345u.isInitialized()) {
                return c6530dM20345u;
            }
            throw AbstractMessageLite2.a.m23919i(c6530dM20345u);
        }

        /* JADX INFO: renamed from: u */
        public C6530d m20345u() {
            C6530d c6530d = new C6530d(this);
            int i9 = (this.f17702k & 1) != 1 ? 0 : 1;
            c6530d.f17697l = this.f17703l;
            if ((this.f17702k & 2) == 2) {
                this.f17704m = Collections.unmodifiableList(this.f17704m);
                this.f17702k &= -3;
            }
            c6530d.f17698m = this.f17704m;
            if ((this.f17702k & 4) == 4) {
                this.f17705n = Collections.unmodifiableList(this.f17705n);
                this.f17702k &= -5;
            }
            c6530d.f17699n = this.f17705n;
            c6530d.f17696k = i9;
            return c6530d;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20338w().mo20094l(m20345u());
        }

        /* JADX INFO: renamed from: x */
        public final void m20347x() {
            if ((this.f17702k & 2) != 2) {
                this.f17704m = new ArrayList(this.f17704m);
                this.f17702k |= 2;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m20340z() {
        }
    }
}
