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

/* JADX INFO: renamed from: l7.e */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6531e extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C6531e f17706m;

    /* JADX INFO: renamed from: n */
    public static Parser9<C6531e> f17707n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f17708i;

    /* JADX INFO: renamed from: j */
    public List<C6532f> f17709j;

    /* JADX INFO: renamed from: k */
    public byte f17710k;

    /* JADX INFO: renamed from: l */
    public int f17711l;

    /* JADX INFO: renamed from: l7.e$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6531e> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6531e mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6531e(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6531e c6531e = new C6531e(true);
        f17706m = c6531e;
        c6531e.m20352x();
    }

    /* JADX INFO: renamed from: u */
    public static C6531e m20351u() {
        return f17706m;
    }

    /* JADX INFO: renamed from: x */
    private void m20352x() {
        this.f17709j = Collections.emptyList();
    }

    /* JADX INFO: renamed from: y */
    public static b m20353y() {
        return b.m20361r();
    }

    /* JADX INFO: renamed from: z */
    public static b m20354z(C6531e c6531e) {
        return m20353y().mo20094l(c6531e);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20353y();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20354z(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17711l;
        if (i9 != -1) {
            return i9;
        }
        int iM24034s = 0;
        for (int i10 = 0; i10 < this.f17709j.size(); i10++) {
            iM24034s += CodedOutputStream2.m24034s(1, this.f17709j.get(i10));
        }
        int size = iM24034s + this.f17708i.size();
        this.f17711l = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6531e> mo20066e() {
        return f17707n;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        for (int i9 = 0; i9 < this.f17709j.size(); i9++) {
            codedOutputStream2.m24062d0(1, this.f17709j.get(i9));
        }
        codedOutputStream2.m24067i0(this.f17708i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17710k;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i9 = 0; i9 < m20358w(); i9++) {
            if (!m20357v(i9).isInitialized()) {
                this.f17710k = (byte) 0;
                return false;
            }
        }
        this.f17710k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public C6532f m20357v(int i9) {
        return this.f17709j.get(i9);
    }

    /* JADX INFO: renamed from: w */
    public int m20358w() {
        return this.f17709j.size();
    }

    public C6531e(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f17710k = (byte) -1;
        this.f17711l = -1;
        this.f17708i = bVar.m24126k();
    }

    public C6531e(boolean z9) {
        this.f17710k = (byte) -1;
        this.f17711l = -1;
        this.f17708i = ByteString4.f20256e;
    }

    public C6531e(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17710k = (byte) -1;
        this.f17711l = -1;
        m20352x();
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
                            if (!(z10 & true)) {
                                this.f17709j = new ArrayList();
                                z10 = true;
                            }
                            this.f17709j.add((C6532f) codedInputStream2.m24001u(C6532f.f17715r, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f17709j = Collections.unmodifiableList(this.f17709j);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17708i = bVarM23941r.m23960u();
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
            this.f17709j = Collections.unmodifiableList(this.f17709j);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17708i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.e$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6531e, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f17712i;

        /* JADX INFO: renamed from: j */
        public List<C6532f> f17713j = Collections.emptyList();

        public b() {
            m20362t();
        }

        /* JADX INFO: renamed from: r */
        public static b m20361r() {
            return new b();
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6531e build() {
            C6531e c6531eM20364p = m20364p();
            if (c6531eM20364p.isInitialized()) {
                return c6531eM20364p;
            }
            throw AbstractMessageLite2.a.m23919i(c6531eM20364p);
        }

        /* JADX INFO: renamed from: p */
        public C6531e m20364p() {
            C6531e c6531e = new C6531e(this);
            if ((this.f17712i & 1) == 1) {
                this.f17713j = Collections.unmodifiableList(this.f17713j);
                this.f17712i &= -2;
            }
            c6531e.f17709j = this.f17713j;
            return c6531e;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20361r().mo20094l(m20364p());
        }

        /* JADX INFO: renamed from: s */
        public final void m20366s() {
            if ((this.f17712i & 1) != 1) {
                this.f17713j = new ArrayList(this.f17713j);
                this.f17712i |= 1;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6531e c6531e) {
            if (c6531e == C6531e.m20351u()) {
                return this;
            }
            if (!c6531e.f17709j.isEmpty()) {
                if (this.f17713j.isEmpty()) {
                    this.f17713j = c6531e.f17709j;
                    this.f17712i &= -2;
                } else {
                    m20366s();
                    this.f17713j.addAll(c6531e.f17709j);
                }
            }
            m24127m(m24126k().m23943b(c6531e.f17708i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6531e c6531e = null;
            try {
                try {
                    C6531e c6531eMo20071b = C6531e.f17707n.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6531eMo20071b != null) {
                        mo20094l(c6531eMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6531e c6531e2 = (C6531e) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6531e = c6531e2;
                        if (c6531e != null) {
                            mo20094l(c6531e);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6531e != null) {
                    mo20094l(c6531e);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m20362t() {
        }
    }
}
