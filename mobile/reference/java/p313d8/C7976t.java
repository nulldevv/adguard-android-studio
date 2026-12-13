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

/* JADX INFO: renamed from: d8.t */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7976t extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: o */
    public static final C7976t f27198o;

    /* JADX INFO: renamed from: p */
    public static InterfaceC9292s<C7976t> f27199p = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f27200i;

    /* JADX INFO: renamed from: j */
    public int f27201j;

    /* JADX INFO: renamed from: k */
    public List<C7973q> f27202k;

    /* JADX INFO: renamed from: l */
    public int f27203l;

    /* JADX INFO: renamed from: m */
    public byte f27204m;

    /* JADX INFO: renamed from: n */
    public int f27205n;

    /* JADX INFO: renamed from: d8.t$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7976t> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7976t mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7976t(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7976t c7976t = new C7976t(true);
        f27198o = c7976t;
        c7976t.m27387C();
    }

    /* JADX INFO: renamed from: C */
    private void m27387C() {
        this.f27202k = Collections.emptyList();
        this.f27203l = -1;
    }

    /* JADX INFO: renamed from: D */
    public static b m27388D() {
        return b.m27405r();
    }

    /* JADX INFO: renamed from: E */
    public static b m27389E(C7976t c7976t) {
        return m27388D().mo26481l(c7976t);
    }

    /* JADX INFO: renamed from: w */
    public static C7976t m27395w() {
        return f27198o;
    }

    /* JADX INFO: renamed from: A */
    public List<C7973q> m27396A() {
        return this.f27202k;
    }

    /* JADX INFO: renamed from: B */
    public boolean m27397B() {
        return (this.f27201j & 1) == 1;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27388D();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27389E(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27205n;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = 0;
        for (int i11 = 0; i11 < this.f27202k.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(1, this.f27202k.get(i11));
        }
        if ((this.f27201j & 1) == 1) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f27203l);
        }
        int size = iM33970o + this.f27200i.size();
        this.f27205n = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7976t> mo26453e() {
        return f27199p;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        for (int i10 = 0; i10 < this.f27202k.size(); i10++) {
            codedOutputStream2.m34002d0(1, this.f27202k.get(i10));
        }
        if ((this.f27201j & 1) == 1) {
            codedOutputStream2.m33999a0(2, this.f27203l);
        }
        codedOutputStream2.m34007i0(this.f27200i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27204m;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m27402z(); i10++) {
            if (!m27401y(i10).isInitialized()) {
                this.f27204m = (byte) 0;
                return false;
            }
        }
        this.f27204m = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: x */
    public int m27400x() {
        return this.f27203l;
    }

    /* JADX INFO: renamed from: y */
    public C7973q m27401y(int i10) {
        return this.f27202k.get(i10);
    }

    /* JADX INFO: renamed from: z */
    public int m27402z() {
        return this.f27202k.size();
    }

    public C7976t(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f27204m = (byte) -1;
        this.f27205n = -1;
        this.f27200i = bVar.m34066k();
    }

    public C7976t(boolean z9) {
        this.f27204m = (byte) -1;
        this.f27205n = -1;
        this.f27200i = ByteString4.f36577e;
    }

    public C7976t(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27204m = (byte) -1;
        this.f27205n = -1;
        m27387C();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K == 10) {
                            if (!(z10 & true)) {
                                this.f27202k = new ArrayList();
                                z10 = true;
                            }
                            this.f27202k.add((C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2));
                        } else if (iM33915K != 16) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            this.f27201j |= 1;
                            this.f27203l = codedInputStream2.m33939s();
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f27202k = Collections.unmodifiableList(this.f27202k);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27200i = bVarM33881r.m33900v();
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
            this.f27202k = Collections.unmodifiableList(this.f27202k);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27200i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.t$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7976t, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f27206i;

        /* JADX INFO: renamed from: j */
        public List<C7973q> f27207j = Collections.emptyList();

        /* JADX INFO: renamed from: k */
        public int f27208k = -1;

        public b() {
            m27406t();
        }

        /* JADX INFO: renamed from: r */
        public static b m27405r() {
            return new b();
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7976t build() {
            C7976t c7976tM27408p = m27408p();
            if (c7976tM27408p.isInitialized()) {
                return c7976tM27408p;
            }
            throw AbstractMessageLite2.a.m33859i(c7976tM27408p);
        }

        /* JADX INFO: renamed from: p */
        public C7976t m27408p() {
            C7976t c7976t = new C7976t(this);
            int i10 = this.f27206i;
            if ((i10 & 1) == 1) {
                this.f27207j = Collections.unmodifiableList(this.f27207j);
                this.f27206i &= -2;
            }
            c7976t.f27202k = this.f27207j;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            c7976t.f27203l = this.f27208k;
            c7976t.f27201j = i11;
            return c7976t;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27405r().mo26481l(m27408p());
        }

        /* JADX INFO: renamed from: s */
        public final void m27410s() {
            if ((this.f27206i & 1) != 1) {
                this.f27207j = new ArrayList(this.f27207j);
                this.f27206i |= 1;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7976t c7976t) {
            if (c7976t == C7976t.m27395w()) {
                return this;
            }
            if (!c7976t.f27202k.isEmpty()) {
                if (this.f27207j.isEmpty()) {
                    this.f27207j = c7976t.f27202k;
                    this.f27206i &= -2;
                } else {
                    m27410s();
                    this.f27207j.addAll(c7976t.f27202k);
                }
            }
            if (c7976t.m27397B()) {
                m27413w(c7976t.m27400x());
            }
            m34067m(m34066k().m33883b(c7976t.f27200i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7976t c7976t = null;
            try {
                try {
                    C7976t c7976tMo26458d = C7976t.f27199p.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7976tMo26458d != null) {
                        mo26481l(c7976tMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7976t c7976t2 = (C7976t) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7976t = c7976t2;
                        if (c7976t != null) {
                            mo26481l(c7976t);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7976t != null) {
                    mo26481l(c7976t);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: w */
        public b m27413w(int i10) {
            this.f27206i |= 2;
            this.f27208k = i10;
            return this;
        }

        /* JADX INFO: renamed from: t */
        private void m27406t() {
        }
    }
}
