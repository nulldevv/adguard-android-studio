package p313d8;

import java.io.IOException;
import p390k8.AbstractMessageLite2;
import p390k8.AbstractParser2;
import p390k8.ByteString4;
import p390k8.CodedInputStream2;
import p390k8.CodedOutputStream2;
import p390k8.ExtensionRegistryLite2;
import p390k8.GeneratedMessageLite2;
import p390k8.InterfaceC9292s;
import p390k8.InvalidProtocolBufferException2;
import p390k8.LazyStringArrayList2;
import p390k8.LazyStringList2;
import p390k8.MessageLiteOrBuilder2;
import p390k8.ProtocolStringList;

/* JADX INFO: renamed from: d8.p */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7972p extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C7972p f27095m;

    /* JADX INFO: renamed from: n */
    public static InterfaceC9292s<C7972p> f27096n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f27097i;

    /* JADX INFO: renamed from: j */
    public LazyStringList2 f27098j;

    /* JADX INFO: renamed from: k */
    public byte f27099k;

    /* JADX INFO: renamed from: l */
    public int f27100l;

    /* JADX INFO: renamed from: d8.p$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7972p> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7972p mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7972p(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7972p c7972p = new C7972p(true);
        f27095m = c7972p;
        c7972p.m27160x();
    }

    /* JADX INFO: renamed from: u */
    public static C7972p m27159u() {
        return f27095m;
    }

    /* JADX INFO: renamed from: x */
    private void m27160x() {
        this.f27098j = LazyStringArrayList2.f36642i;
    }

    /* JADX INFO: renamed from: y */
    public static b m27161y() {
        return b.m27169r();
    }

    /* JADX INFO: renamed from: z */
    public static b m27162z(C7972p c7972p) {
        return m27161y().mo26481l(c7972p);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27161y();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27162z(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27100l;
        if (i10 != -1) {
            return i10;
        }
        int iM33960e = 0;
        for (int i11 = 0; i11 < this.f27098j.size(); i11++) {
            iM33960e += CodedOutputStream2.m33960e(this.f27098j.mo34118s0(i11));
        }
        int size = iM33960e + m27166w().size() + this.f27097i.size();
        this.f27100l = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7972p> mo26453e() {
        return f27096n;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        for (int i10 = 0; i10 < this.f27098j.size(); i10++) {
            codedOutputStream2.m33987O(1, this.f27098j.mo34118s0(i10));
        }
        codedOutputStream2.m34007i0(this.f27097i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27099k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f27099k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public String m27165v(int i10) {
        return this.f27098j.get(i10);
    }

    /* JADX INFO: renamed from: w */
    public ProtocolStringList m27166w() {
        return this.f27098j;
    }

    public C7972p(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f27099k = (byte) -1;
        this.f27100l = -1;
        this.f27097i = bVar.m34066k();
    }

    public C7972p(boolean z9) {
        this.f27099k = (byte) -1;
        this.f27100l = -1;
        this.f27097i = ByteString4.f36577e;
    }

    public C7972p(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27099k = (byte) -1;
        this.f27100l = -1;
        m27160x();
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
                            ByteString4 byteString4M33932l = codedInputStream2.m33932l();
                            if (!(z10 & true)) {
                                this.f27098j = new LazyStringArrayList2();
                                z10 = true;
                            }
                            this.f27098j.mo34116l0(byteString4M33932l);
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f27098j = this.f27098j.mo34117n();
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27097i = bVarM33881r.m33900v();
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
            this.f27098j = this.f27098j.mo34117n();
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27097i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.p$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7972p, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f27101i;

        /* JADX INFO: renamed from: j */
        public LazyStringList2 f27102j = LazyStringArrayList2.f36642i;

        public b() {
            m27170t();
        }

        /* JADX INFO: renamed from: r */
        public static b m27169r() {
            return new b();
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7972p build() {
            C7972p c7972pM27172p = m27172p();
            if (c7972pM27172p.isInitialized()) {
                return c7972pM27172p;
            }
            throw AbstractMessageLite2.a.m33859i(c7972pM27172p);
        }

        /* JADX INFO: renamed from: p */
        public C7972p m27172p() {
            C7972p c7972p = new C7972p(this);
            if ((this.f27101i & 1) == 1) {
                this.f27102j = this.f27102j.mo34117n();
                this.f27101i &= -2;
            }
            c7972p.f27098j = this.f27102j;
            return c7972p;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27169r().mo26481l(m27172p());
        }

        /* JADX INFO: renamed from: s */
        public final void m27174s() {
            if ((this.f27101i & 1) != 1) {
                this.f27102j = new LazyStringArrayList2(this.f27102j);
                this.f27101i |= 1;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7972p c7972p) {
            if (c7972p == C7972p.m27159u()) {
                return this;
            }
            if (!c7972p.f27098j.isEmpty()) {
                if (this.f27102j.isEmpty()) {
                    this.f27102j = c7972p.f27098j;
                    this.f27101i &= -2;
                } else {
                    m27174s();
                    this.f27102j.addAll(c7972p.f27098j);
                }
            }
            m34067m(m34066k().m33883b(c7972p.f27097i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7972p c7972p = null;
            try {
                try {
                    C7972p c7972pMo26458d = C7972p.f27096n.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7972pMo26458d != null) {
                        mo26481l(c7972pMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7972p c7972p2 = (C7972p) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7972p = c7972p2;
                        if (c7972p != null) {
                            mo26481l(c7972p);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7972p != null) {
                    mo26481l(c7972p);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m27170t() {
        }
    }
}
