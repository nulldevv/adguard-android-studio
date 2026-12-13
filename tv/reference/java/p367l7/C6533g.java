package p367l7;

import java.io.IOException;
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

/* JADX INFO: renamed from: l7.g */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6533g extends GeneratedMessageLite2.d<C6533g> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: o */
    public static final C6533g f17729o;

    /* JADX INFO: renamed from: p */
    public static Parser9<C6533g> f17730p = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17731j;

    /* JADX INFO: renamed from: k */
    public int f17732k;

    /* JADX INFO: renamed from: l */
    public int f17733l;

    /* JADX INFO: renamed from: m */
    public byte f17734m;

    /* JADX INFO: renamed from: n */
    public int f17735n;

    /* JADX INFO: renamed from: l7.g$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6533g> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6533g mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6533g(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6533g c6533g = new C6533g(true);
        f17729o = c6533g;
        c6533g.m20409H();
    }

    /* JADX INFO: renamed from: D */
    public static C6533g m20408D() {
        return f17729o;
    }

    /* JADX INFO: renamed from: H */
    private void m20409H() {
        this.f17733l = 0;
    }

    /* JADX INFO: renamed from: I */
    public static b m20410I() {
        return b.m20419w();
    }

    /* JADX INFO: renamed from: J */
    public static b m20411J(C6533g c6533g) {
        return m20410I().mo20094l(c6533g);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C6533g mo20251a() {
        return f17729o;
    }

    /* JADX INFO: renamed from: F */
    public int m20413F() {
        return this.f17733l;
    }

    /* JADX INFO: renamed from: G */
    public boolean m20414G() {
        return (this.f17732k & 1) == 1;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20410I();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20411J(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17735n;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = ((this.f17732k & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17733l) : 0) + m24134t() + this.f17731j.size();
        this.f17735n = iM24030o;
        return iM24030o;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6533g> mo20066e() {
        return f17730p;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17732k & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f17733l);
        }
        aVarM24139y.m24141a(200, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17731j);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17734m;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m24133s()) {
            this.f17734m = (byte) 1;
            return true;
        }
        this.f17734m = (byte) 0;
        return false;
    }

    public C6533g(GeneratedMessageLite2.c<C6533g, ?> cVar) {
        super(cVar);
        this.f17734m = (byte) -1;
        this.f17735n = -1;
        this.f17731j = cVar.m24126k();
    }

    public C6533g(boolean z9) {
        this.f17734m = (byte) -1;
        this.f17735n = -1;
        this.f17731j = ByteString4.f20256e;
    }

    public C6533g(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17734m = (byte) -1;
        this.f17735n = -1;
        m20409H();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K != 8) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            this.f17732k |= 1;
                            this.f17733l = codedInputStream2.m23999s();
                        }
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e9) {
                    throw e9.m24162i(this);
                } catch (IOException e10) {
                    throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                }
            } catch (Throwable th) {
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17731j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17731j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.g$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6533g, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17736k;

        /* JADX INFO: renamed from: l */
        public int f17737l;

        public b() {
            m20420x();
        }

        /* JADX INFO: renamed from: w */
        public static b m20419w() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m20421A(int i9) {
            this.f17736k |= 1;
            this.f17737l = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6533g build() {
            C6533g c6533gM20423u = m20423u();
            if (c6533gM20423u.isInitialized()) {
                return c6533gM20423u;
            }
            throw AbstractMessageLite2.a.m23919i(c6533gM20423u);
        }

        /* JADX INFO: renamed from: u */
        public C6533g m20423u() {
            C6533g c6533g = new C6533g(this);
            int i9 = (this.f17736k & 1) != 1 ? 0 : 1;
            c6533g.f17733l = this.f17737l;
            c6533g.f17732k = i9;
            return c6533g;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20419w().mo20094l(m20423u());
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6533g c6533g) {
            if (c6533g == C6533g.m20408D()) {
                return this;
            }
            if (c6533g.m20414G()) {
                m20421A(c6533g.m20413F());
            }
            m24131r(c6533g);
            m24127m(m24126k().m23943b(c6533g.f17731j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6533g c6533g = null;
            try {
                try {
                    C6533g c6533gMo20071b = C6533g.f17730p.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6533gMo20071b != null) {
                        mo20094l(c6533gMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6533g c6533g2 = (C6533g) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6533g = c6533g2;
                        if (c6533g != null) {
                            mo20094l(c6533g);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6533g != null) {
                    mo20094l(c6533g);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m20420x() {
        }
    }
}
