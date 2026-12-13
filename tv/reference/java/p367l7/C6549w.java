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

/* JADX INFO: renamed from: l7.w */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6549w extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C6549w f18036m;

    /* JADX INFO: renamed from: n */
    public static Parser9<C6549w> f18037n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f18038i;

    /* JADX INFO: renamed from: j */
    public List<C6548v> f18039j;

    /* JADX INFO: renamed from: k */
    public byte f18040k;

    /* JADX INFO: renamed from: l */
    public int f18041l;

    /* JADX INFO: renamed from: l7.w$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6549w> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6549w mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6549w(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6549w c6549w = new C6549w(true);
        f18036m = c6549w;
        c6549w.m21116x();
    }

    /* JADX INFO: renamed from: u */
    public static C6549w m21115u() {
        return f18036m;
    }

    /* JADX INFO: renamed from: x */
    private void m21116x() {
        this.f18039j = Collections.emptyList();
    }

    /* JADX INFO: renamed from: y */
    public static b m21117y() {
        return b.m21125r();
    }

    /* JADX INFO: renamed from: z */
    public static b m21118z(C6549w c6549w) {
        return m21117y().mo20094l(c6549w);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m21117y();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m21118z(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f18041l;
        if (i9 != -1) {
            return i9;
        }
        int iM24034s = 0;
        for (int i10 = 0; i10 < this.f18039j.size(); i10++) {
            iM24034s += CodedOutputStream2.m24034s(1, this.f18039j.get(i10));
        }
        int size = iM24034s + this.f18038i.size();
        this.f18041l = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6549w> mo20066e() {
        return f18037n;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        for (int i9 = 0; i9 < this.f18039j.size(); i9++) {
            codedOutputStream2.m24062d0(1, this.f18039j.get(i9));
        }
        codedOutputStream2.m24067i0(this.f18038i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f18040k;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f18040k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public int m21121v() {
        return this.f18039j.size();
    }

    /* JADX INFO: renamed from: w */
    public List<C6548v> m21122w() {
        return this.f18039j;
    }

    public C6549w(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f18040k = (byte) -1;
        this.f18041l = -1;
        this.f18038i = bVar.m24126k();
    }

    public C6549w(boolean z9) {
        this.f18040k = (byte) -1;
        this.f18041l = -1;
        this.f18038i = ByteString4.f20256e;
    }

    public C6549w(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f18040k = (byte) -1;
        this.f18041l = -1;
        m21116x();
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
                                this.f18039j = new ArrayList();
                                z10 = true;
                            }
                            this.f18039j.add((C6548v) codedInputStream2.m24001u(C6548v.f18018t, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f18039j = Collections.unmodifiableList(this.f18039j);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f18038i = bVarM23941r.m23960u();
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
            this.f18039j = Collections.unmodifiableList(this.f18039j);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f18038i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.w$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6549w, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f18042i;

        /* JADX INFO: renamed from: j */
        public List<C6548v> f18043j = Collections.emptyList();

        public b() {
            m21126t();
        }

        /* JADX INFO: renamed from: r */
        public static b m21125r() {
            return new b();
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6549w build() {
            C6549w c6549wM21128p = m21128p();
            if (c6549wM21128p.isInitialized()) {
                return c6549wM21128p;
            }
            throw AbstractMessageLite2.a.m23919i(c6549wM21128p);
        }

        /* JADX INFO: renamed from: p */
        public C6549w m21128p() {
            C6549w c6549w = new C6549w(this);
            if ((this.f18042i & 1) == 1) {
                this.f18043j = Collections.unmodifiableList(this.f18043j);
                this.f18042i &= -2;
            }
            c6549w.f18039j = this.f18043j;
            return c6549w;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m21125r().mo20094l(m21128p());
        }

        /* JADX INFO: renamed from: s */
        public final void m21130s() {
            if ((this.f18042i & 1) != 1) {
                this.f18043j = new ArrayList(this.f18043j);
                this.f18042i |= 1;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6549w c6549w) {
            if (c6549w == C6549w.m21115u()) {
                return this;
            }
            if (!c6549w.f18039j.isEmpty()) {
                if (this.f18043j.isEmpty()) {
                    this.f18043j = c6549w.f18039j;
                    this.f18042i &= -2;
                } else {
                    m21130s();
                    this.f18043j.addAll(c6549w.f18039j);
                }
            }
            m24127m(m24126k().m23943b(c6549w.f18038i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6549w c6549w = null;
            try {
                try {
                    C6549w c6549wMo20071b = C6549w.f18037n.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6549wMo20071b != null) {
                        mo20094l(c6549wMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6549w c6549w2 = (C6549w) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6549w = c6549w2;
                        if (c6549w != null) {
                            mo20094l(c6549w);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6549w != null) {
                    mo20094l(c6549w);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m21126t() {
        }
    }
}
