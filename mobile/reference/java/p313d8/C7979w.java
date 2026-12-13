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
import p390k8.InvalidProtocolBufferException2;
import p390k8.MessageLiteOrBuilder2;

/* JADX INFO: renamed from: d8.w */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7979w extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C7979w f27247m;

    /* JADX INFO: renamed from: n */
    public static InterfaceC9292s<C7979w> f27248n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f27249i;

    /* JADX INFO: renamed from: j */
    public List<C7978v> f27250j;

    /* JADX INFO: renamed from: k */
    public byte f27251k;

    /* JADX INFO: renamed from: l */
    public int f27252l;

    /* JADX INFO: renamed from: d8.w$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7979w> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7979w mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7979w(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7979w c7979w = new C7979w(true);
        f27247m = c7979w;
        c7979w.m27503x();
    }

    /* JADX INFO: renamed from: u */
    public static C7979w m27502u() {
        return f27247m;
    }

    /* JADX INFO: renamed from: x */
    private void m27503x() {
        this.f27250j = Collections.emptyList();
    }

    /* JADX INFO: renamed from: y */
    public static b m27504y() {
        return b.m27512r();
    }

    /* JADX INFO: renamed from: z */
    public static b m27505z(C7979w c7979w) {
        return m27504y().mo26481l(c7979w);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27504y();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27505z(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27252l;
        if (i10 != -1) {
            return i10;
        }
        int iM33974s = 0;
        for (int i11 = 0; i11 < this.f27250j.size(); i11++) {
            iM33974s += CodedOutputStream2.m33974s(1, this.f27250j.get(i11));
        }
        int size = iM33974s + this.f27249i.size();
        this.f27252l = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7979w> mo26453e() {
        return f27248n;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        for (int i10 = 0; i10 < this.f27250j.size(); i10++) {
            codedOutputStream2.m34002d0(1, this.f27250j.get(i10));
        }
        codedOutputStream2.m34007i0(this.f27249i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27251k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27251k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public int m27508v() {
        return this.f27250j.size();
    }

    /* JADX INFO: renamed from: w */
    public List<C7978v> m27509w() {
        return this.f27250j;
    }

    public C7979w(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f27251k = (byte) -1;
        this.f27252l = -1;
        this.f27249i = bVar.m34066k();
    }

    public C7979w(boolean z9) {
        this.f27251k = (byte) -1;
        this.f27252l = -1;
        this.f27249i = ByteString4.f36577e;
    }

    public C7979w(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27251k = (byte) -1;
        this.f27252l = -1;
        m27503x();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K != 10) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            if (!(z10 & true)) {
                                this.f27250j = new ArrayList();
                                z10 = true;
                            }
                            this.f27250j.add((C7978v) codedInputStream2.m33941u(C7978v.f27229t, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f27250j = Collections.unmodifiableList(this.f27250j);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27249i = bVarM33881r.m33900v();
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
        if (z10 & true) {
            this.f27250j = Collections.unmodifiableList(this.f27250j);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27249i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.w$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7979w, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f27253i;

        /* JADX INFO: renamed from: j */
        public List<C7978v> f27254j = Collections.emptyList();

        public b() {
            m27513t();
        }

        /* JADX INFO: renamed from: r */
        public static b m27512r() {
            return new b();
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7979w build() {
            C7979w c7979wM27515p = m27515p();
            if (c7979wM27515p.isInitialized()) {
                return c7979wM27515p;
            }
            throw AbstractMessageLite2.a.m33859i(c7979wM27515p);
        }

        /* JADX INFO: renamed from: p */
        public C7979w m27515p() {
            C7979w c7979w = new C7979w(this);
            if ((this.f27253i & 1) == 1) {
                this.f27254j = Collections.unmodifiableList(this.f27254j);
                this.f27253i &= -2;
            }
            c7979w.f27250j = this.f27254j;
            return c7979w;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27512r().mo26481l(m27515p());
        }

        /* JADX INFO: renamed from: s */
        public final void m27517s() {
            if ((this.f27253i & 1) != 1) {
                this.f27254j = new ArrayList(this.f27254j);
                this.f27253i |= 1;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7979w c7979w) {
            if (c7979w == C7979w.m27502u()) {
                return this;
            }
            if (!c7979w.f27250j.isEmpty()) {
                if (this.f27254j.isEmpty()) {
                    this.f27254j = c7979w.f27250j;
                    this.f27253i &= -2;
                } else {
                    m27517s();
                    this.f27254j.addAll(c7979w.f27250j);
                }
            }
            m34067m(m34066k().m33883b(c7979w.f27249i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7979w c7979w = null;
            try {
                try {
                    C7979w c7979wMo26458d = C7979w.f27248n.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7979wMo26458d != null) {
                        mo26481l(c7979wMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7979w c7979w2 = (C7979w) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7979w = c7979w2;
                        if (c7979w != null) {
                            mo26481l(c7979w);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7979w != null) {
                    mo26481l(c7979w);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m27513t() {
        }
    }
}
