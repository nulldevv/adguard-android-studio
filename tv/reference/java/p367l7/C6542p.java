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
import p437s7.LazyStringArrayList2;
import p437s7.LazyStringList2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;
import p437s7.ProtocolStringList;

/* JADX INFO: renamed from: l7.p */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6542p extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C6542p f17884m;

    /* JADX INFO: renamed from: n */
    public static Parser9<C6542p> f17885n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f17886i;

    /* JADX INFO: renamed from: j */
    public LazyStringList2 f17887j;

    /* JADX INFO: renamed from: k */
    public byte f17888k;

    /* JADX INFO: renamed from: l */
    public int f17889l;

    /* JADX INFO: renamed from: l7.p$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6542p> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6542p mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6542p(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6542p c6542p = new C6542p(true);
        f17884m = c6542p;
        c6542p.m20773x();
    }

    /* JADX INFO: renamed from: u */
    public static C6542p m20772u() {
        return f17884m;
    }

    /* JADX INFO: renamed from: x */
    private void m20773x() {
        this.f17887j = LazyStringArrayList2.f20321i;
    }

    /* JADX INFO: renamed from: y */
    public static b m20774y() {
        return b.m20782r();
    }

    /* JADX INFO: renamed from: z */
    public static b m20775z(C6542p c6542p) {
        return m20774y().mo20094l(c6542p);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20774y();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20775z(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17889l;
        if (i9 != -1) {
            return i9;
        }
        int iM24020e = 0;
        for (int i10 = 0; i10 < this.f17887j.size(); i10++) {
            iM24020e += CodedOutputStream2.m24020e(this.f17887j.mo24178s0(i10));
        }
        int size = iM24020e + m20779w().size() + this.f17886i.size();
        this.f17889l = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6542p> mo20066e() {
        return f17885n;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        for (int i9 = 0; i9 < this.f17887j.size(); i9++) {
            codedOutputStream2.m24047O(1, this.f17887j.mo24178s0(i9));
        }
        codedOutputStream2.m24067i0(this.f17886i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17888k;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f17888k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public String m20778v(int i9) {
        return this.f17887j.get(i9);
    }

    /* JADX INFO: renamed from: w */
    public ProtocolStringList m20779w() {
        return this.f17887j;
    }

    public C6542p(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f17888k = (byte) -1;
        this.f17889l = -1;
        this.f17886i = bVar.m24126k();
    }

    public C6542p(boolean z9) {
        this.f17888k = (byte) -1;
        this.f17889l = -1;
        this.f17886i = ByteString4.f20256e;
    }

    public C6542p(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17888k = (byte) -1;
        this.f17889l = -1;
        m20773x();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K != 10) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            ByteString4 byteString4M23992l = codedInputStream2.m23992l();
                            if (!(z10 & true)) {
                                this.f17887j = new LazyStringArrayList2();
                                z10 = true;
                            }
                            this.f17887j.mo24171A0(byteString4M23992l);
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f17887j = this.f17887j.mo24177m();
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17886i = bVarM23941r.m23960u();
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
        if (z10 & true) {
            this.f17887j = this.f17887j.mo24177m();
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17886i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.p$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6542p, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f17890i;

        /* JADX INFO: renamed from: j */
        public LazyStringList2 f17891j = LazyStringArrayList2.f20321i;

        public b() {
            m20783t();
        }

        /* JADX INFO: renamed from: r */
        public static b m20782r() {
            return new b();
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6542p build() {
            C6542p c6542pM20785p = m20785p();
            if (c6542pM20785p.isInitialized()) {
                return c6542pM20785p;
            }
            throw AbstractMessageLite2.a.m23919i(c6542pM20785p);
        }

        /* JADX INFO: renamed from: p */
        public C6542p m20785p() {
            C6542p c6542p = new C6542p(this);
            if ((this.f17890i & 1) == 1) {
                this.f17891j = this.f17891j.mo24177m();
                this.f17890i &= -2;
            }
            c6542p.f17887j = this.f17891j;
            return c6542p;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20782r().mo20094l(m20785p());
        }

        /* JADX INFO: renamed from: s */
        public final void m20787s() {
            if ((this.f17890i & 1) != 1) {
                this.f17891j = new LazyStringArrayList2(this.f17891j);
                this.f17890i |= 1;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6542p c6542p) {
            if (c6542p == C6542p.m20772u()) {
                return this;
            }
            if (!c6542p.f17887j.isEmpty()) {
                if (this.f17891j.isEmpty()) {
                    this.f17891j = c6542p.f17887j;
                    this.f17890i &= -2;
                } else {
                    m20787s();
                    this.f17891j.addAll(c6542p.f17887j);
                }
            }
            m24127m(m24126k().m23943b(c6542p.f17886i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6542p c6542p = null;
            try {
                try {
                    C6542p c6542pMo20071b = C6542p.f17885n.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6542pMo20071b != null) {
                        mo20094l(c6542pMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6542p c6542p2 = (C6542p) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6542p = c6542p2;
                        if (c6542p != null) {
                            mo20094l(c6542p);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6542p != null) {
                    mo20094l(c6542p);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m20783t() {
        }
    }
}
