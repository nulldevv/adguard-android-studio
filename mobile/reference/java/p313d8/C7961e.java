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

/* JADX INFO: renamed from: d8.e */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7961e extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C7961e f26917m;

    /* JADX INFO: renamed from: n */
    public static InterfaceC9292s<C7961e> f26918n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f26919i;

    /* JADX INFO: renamed from: j */
    public List<C7962f> f26920j;

    /* JADX INFO: renamed from: k */
    public byte f26921k;

    /* JADX INFO: renamed from: l */
    public int f26922l;

    /* JADX INFO: renamed from: d8.e$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7961e> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7961e mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7961e(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7961e c7961e = new C7961e(true);
        f26917m = c7961e;
        c7961e.m26739x();
    }

    /* JADX INFO: renamed from: u */
    public static C7961e m26738u() {
        return f26917m;
    }

    /* JADX INFO: renamed from: x */
    private void m26739x() {
        this.f26920j = Collections.emptyList();
    }

    /* JADX INFO: renamed from: y */
    public static b m26740y() {
        return b.m26748r();
    }

    /* JADX INFO: renamed from: z */
    public static b m26741z(C7961e c7961e) {
        return m26740y().mo26481l(c7961e);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26740y();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26741z(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26922l;
        if (i10 != -1) {
            return i10;
        }
        int iM33974s = 0;
        for (int i11 = 0; i11 < this.f26920j.size(); i11++) {
            iM33974s += CodedOutputStream2.m33974s(1, this.f26920j.get(i11));
        }
        int size = iM33974s + this.f26919i.size();
        this.f26922l = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7961e> mo26453e() {
        return f26918n;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        for (int i10 = 0; i10 < this.f26920j.size(); i10++) {
            codedOutputStream2.m34002d0(1, this.f26920j.get(i10));
        }
        codedOutputStream2.m34007i0(this.f26919i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26921k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m26745w(); i10++) {
            if (!m26744v(i10).isInitialized()) {
                this.f26921k = (byte) 0;
                return false;
            }
        }
        this.f26921k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public C7962f m26744v(int i10) {
        return this.f26920j.get(i10);
    }

    /* JADX INFO: renamed from: w */
    public int m26745w() {
        return this.f26920j.size();
    }

    public C7961e(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f26921k = (byte) -1;
        this.f26922l = -1;
        this.f26919i = bVar.m34066k();
    }

    public C7961e(boolean z9) {
        this.f26921k = (byte) -1;
        this.f26922l = -1;
        this.f26919i = ByteString4.f36577e;
    }

    public C7961e(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f26921k = (byte) -1;
        this.f26922l = -1;
        m26739x();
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
                                this.f26920j = new ArrayList();
                                z10 = true;
                            }
                            this.f26920j.add((C7962f) codedInputStream2.m33941u(C7962f.f26926r, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f26920j = Collections.unmodifiableList(this.f26920j);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f26919i = bVarM33881r.m33900v();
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
            this.f26920j = Collections.unmodifiableList(this.f26920j);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26919i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.e$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7961e, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f26923i;

        /* JADX INFO: renamed from: j */
        public List<C7962f> f26924j = Collections.emptyList();

        public b() {
            m26749t();
        }

        /* JADX INFO: renamed from: r */
        public static b m26748r() {
            return new b();
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7961e build() {
            C7961e c7961eM26751p = m26751p();
            if (c7961eM26751p.isInitialized()) {
                return c7961eM26751p;
            }
            throw AbstractMessageLite2.a.m33859i(c7961eM26751p);
        }

        /* JADX INFO: renamed from: p */
        public C7961e m26751p() {
            C7961e c7961e = new C7961e(this);
            if ((this.f26923i & 1) == 1) {
                this.f26924j = Collections.unmodifiableList(this.f26924j);
                this.f26923i &= -2;
            }
            c7961e.f26920j = this.f26924j;
            return c7961e;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26748r().mo26481l(m26751p());
        }

        /* JADX INFO: renamed from: s */
        public final void m26753s() {
            if ((this.f26923i & 1) != 1) {
                this.f26924j = new ArrayList(this.f26924j);
                this.f26923i |= 1;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7961e c7961e) {
            if (c7961e == C7961e.m26738u()) {
                return this;
            }
            if (!c7961e.f26920j.isEmpty()) {
                if (this.f26924j.isEmpty()) {
                    this.f26924j = c7961e.f26920j;
                    this.f26923i &= -2;
                } else {
                    m26753s();
                    this.f26924j.addAll(c7961e.f26920j);
                }
            }
            m34067m(m34066k().m33883b(c7961e.f26919i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7961e c7961e = null;
            try {
                try {
                    C7961e c7961eMo26458d = C7961e.f26918n.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7961eMo26458d != null) {
                        mo26481l(c7961eMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7961e c7961e2 = (C7961e) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7961e = c7961e2;
                        if (c7961e != null) {
                            mo26481l(c7961e);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7961e != null) {
                    mo26481l(c7961e);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m26749t() {
        }
    }
}
