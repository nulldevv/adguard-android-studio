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
import p390k8.Internal3;
import p390k8.InvalidProtocolBufferException2;
import p390k8.MessageLiteOrBuilder2;

/* JADX INFO: renamed from: d8.o */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7971o extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C7971o f27074m;

    /* JADX INFO: renamed from: n */
    public static InterfaceC9292s<C7971o> f27075n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f27076i;

    /* JADX INFO: renamed from: j */
    public List<c> f27077j;

    /* JADX INFO: renamed from: k */
    public byte f27078k;

    /* JADX INFO: renamed from: l */
    public int f27079l;

    /* JADX INFO: renamed from: d8.o$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7971o> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7971o mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7971o(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7971o c7971o = new C7971o(true);
        f27074m = c7971o;
        c7971o.m27109x();
    }

    /* JADX INFO: renamed from: u */
    public static C7971o m27108u() {
        return f27074m;
    }

    /* JADX INFO: renamed from: x */
    private void m27109x() {
        this.f27077j = Collections.emptyList();
    }

    /* JADX INFO: renamed from: y */
    public static b m27110y() {
        return b.m27118r();
    }

    /* JADX INFO: renamed from: z */
    public static b m27111z(C7971o c7971o) {
        return m27110y().mo26481l(c7971o);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27110y();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27111z(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27079l;
        if (i10 != -1) {
            return i10;
        }
        int iM33974s = 0;
        for (int i11 = 0; i11 < this.f27077j.size(); i11++) {
            iM33974s += CodedOutputStream2.m33974s(1, this.f27077j.get(i11));
        }
        int size = iM33974s + this.f27076i.size();
        this.f27079l = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7971o> mo26453e() {
        return f27075n;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        for (int i10 = 0; i10 < this.f27077j.size(); i10++) {
            codedOutputStream2.m34002d0(1, this.f27077j.get(i10));
        }
        codedOutputStream2.m34007i0(this.f27076i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27078k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m27115w(); i10++) {
            if (!m27114v(i10).isInitialized()) {
                this.f27078k = (byte) 0;
                return false;
            }
        }
        this.f27078k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public c m27114v(int i10) {
        return this.f27077j.get(i10);
    }

    /* JADX INFO: renamed from: w */
    public int m27115w() {
        return this.f27077j.size();
    }

    /* JADX INFO: renamed from: d8.o$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: p */
        public static final c f27082p;

        /* JADX INFO: renamed from: q */
        public static InterfaceC9292s<c> f27083q = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f27084i;

        /* JADX INFO: renamed from: j */
        public int f27085j;

        /* JADX INFO: renamed from: k */
        public int f27086k;

        /* JADX INFO: renamed from: l */
        public int f27087l;

        /* JADX INFO: renamed from: m */
        public EnumC11560c f27088m;

        /* JADX INFO: renamed from: n */
        public byte f27089n;

        /* JADX INFO: renamed from: o */
        public int f27090o;

        /* JADX INFO: renamed from: d8.o$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a extends AbstractParser2<c> {
            @Override // p390k8.InterfaceC9292s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public c mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new c(codedInputStream2, extensionRegistryLite2);
            }
        }

        /* JADX INFO: renamed from: d8.o$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum EnumC11560c implements Internal3.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);

            private static Internal3.b<EnumC11560c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: d8.o$c$c$a */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public static class a implements Internal3.b<EnumC11560c> {
                @Override // p390k8.Internal3.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public EnumC11560c mo26553a(int i10) {
                    return EnumC11560c.valueOf(i10);
                }
            }

            EnumC11560c(int i10, int i11) {
                this.value = i11;
            }

            @Override // p390k8.Internal3.a
            public final int getNumber() {
                return this.value;
            }

            public static EnumC11560c valueOf(int i10) {
                if (i10 == 0) {
                    return CLASS;
                }
                if (i10 == 1) {
                    return PACKAGE;
                }
                if (i10 != 2) {
                    return null;
                }
                return LOCAL;
            }
        }

        static {
            c cVar = new c(true);
            f27082p = cVar;
            cVar.m27126D();
        }

        /* JADX INFO: renamed from: D */
        private void m27126D() {
            this.f27086k = -1;
            this.f27087l = 0;
            this.f27088m = EnumC11560c.PACKAGE;
        }

        /* JADX INFO: renamed from: E */
        public static b m27127E() {
            return b.m27145r();
        }

        /* JADX INFO: renamed from: F */
        public static b m27128F(c cVar) {
            return m27127E().mo26481l(cVar);
        }

        /* JADX INFO: renamed from: w */
        public static c m27134w() {
            return f27082p;
        }

        /* JADX INFO: renamed from: A */
        public boolean m27135A() {
            return (this.f27085j & 4) == 4;
        }

        /* JADX INFO: renamed from: B */
        public boolean m27136B() {
            return (this.f27085j & 1) == 1;
        }

        /* JADX INFO: renamed from: C */
        public boolean m27137C() {
            return (this.f27085j & 2) == 2;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b mo26452d() {
            return m27127E();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b mo26450b() {
            return m27128F(this);
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo26451c() {
            int i10 = this.f27090o;
            if (i10 != -1) {
                return i10;
            }
            int iM33970o = (this.f27085j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f27086k) : 0;
            if ((this.f27085j & 2) == 2) {
                iM33970o += CodedOutputStream2.m33970o(2, this.f27087l);
            }
            if ((this.f27085j & 4) == 4) {
                iM33970o += CodedOutputStream2.m33963h(3, this.f27088m.getNumber());
            }
            int size = iM33970o + this.f27084i.size();
            this.f27090o = size;
            return size;
        }

        @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
        /* JADX INFO: renamed from: e */
        public InterfaceC9292s<c> mo26453e() {
            return f27083q;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo26451c();
            if ((this.f27085j & 1) == 1) {
                codedOutputStream2.m33999a0(1, this.f27086k);
            }
            if ((this.f27085j & 2) == 2) {
                codedOutputStream2.m33999a0(2, this.f27087l);
            }
            if ((this.f27085j & 4) == 4) {
                codedOutputStream2.m33991S(3, this.f27088m.getNumber());
            }
            codedOutputStream2.m34007i0(this.f27084i);
        }

        @Override // p390k8.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b10 = this.f27089n;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (m27137C()) {
                this.f27089n = (byte) 1;
                return true;
            }
            this.f27089n = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: x */
        public EnumC11560c m27140x() {
            return this.f27088m;
        }

        /* JADX INFO: renamed from: y */
        public int m27141y() {
            return this.f27086k;
        }

        /* JADX INFO: renamed from: z */
        public int m27142z() {
            return this.f27087l;
        }

        public c(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f27089n = (byte) -1;
            this.f27090o = -1;
            this.f27084i = bVar.m34066k();
        }

        public c(boolean z9) {
            this.f27089n = (byte) -1;
            this.f27090o = -1;
            this.f27084i = ByteString4.f36577e;
        }

        public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f27089n = (byte) -1;
            this.f27090o = -1;
            m27126D();
            ByteString4.b bVarM33881r = ByteString4.m33881r();
            CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        try {
                            int iM33915K = codedInputStream2.m33915K();
                            if (iM33915K != 0) {
                                if (iM33915K == 8) {
                                    this.f27085j |= 1;
                                    this.f27086k = codedInputStream2.m33939s();
                                } else if (iM33915K == 16) {
                                    this.f27085j |= 2;
                                    this.f27087l = codedInputStream2.m33939s();
                                } else if (iM33915K != 24) {
                                    if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                    }
                                } else {
                                    int iM33934n = codedInputStream2.m33934n();
                                    EnumC11560c enumC11560cValueOf = EnumC11560c.valueOf(iM33934n);
                                    if (enumC11560cValueOf == null) {
                                        codedOutputStream2M33955J.m34013o0(iM33915K);
                                        codedOutputStream2M33955J.m34013o0(iM33934n);
                                    } else {
                                        this.f27085j |= 4;
                                        this.f27088m = enumC11560cValueOf;
                                    }
                                }
                            }
                            z9 = true;
                        } catch (InvalidProtocolBufferException2 e10) {
                            throw e10.m34102i(this);
                        }
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException2(e11.getMessage()).m34102i(this);
                    }
                } catch (Throwable th) {
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27084i = bVarM33881r.m33900v();
                    }
                    mo34064l();
                    throw th;
                }
            }
            try {
                codedOutputStream2M33955J.m33982I();
            } catch (IOException unused2) {
            } finally {
                this.f27084i = bVarM33881r.m33900v();
            }
            mo34064l();
        }

        /* JADX INFO: renamed from: d8.o$c$b */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<c, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f27091i;

            /* JADX INFO: renamed from: k */
            public int f27093k;

            /* JADX INFO: renamed from: j */
            public int f27092j = -1;

            /* JADX INFO: renamed from: l */
            public EnumC11560c f27094l = EnumC11560c.PACKAGE;

            public b() {
                m27146s();
            }

            /* JADX INFO: renamed from: r */
            public static b m27145r() {
                return new b();
            }

            @Override // p390k8.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM27148p = m27148p();
                if (cVarM27148p.isInitialized()) {
                    return cVarM27148p;
                }
                throw AbstractMessageLite2.a.m33859i(cVarM27148p);
            }

            /* JADX INFO: renamed from: p */
            public c m27148p() {
                c cVar = new c(this);
                int i10 = this.f27091i;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f27086k = this.f27092j;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f27087l = this.f27093k;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f27088m = this.f27094l;
                cVar.f27085j = i11;
                return cVar;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo26478g() {
                return m27145r().mo26481l(m27148p());
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b mo26481l(c cVar) {
                if (cVar == c.m27134w()) {
                    return this;
                }
                if (cVar.m27136B()) {
                    m27153w(cVar.m27141y());
                }
                if (cVar.m27137C()) {
                    m27154x(cVar.m27142z());
                }
                if (cVar.m27135A()) {
                    m27152v(cVar.m27140x());
                }
                m34067m(m34066k().m33883b(cVar.f27084i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p390k8.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVarMo26458d = c.f27083q.mo26458d(codedInputStream2, extensionRegistryLite2);
                        if (cVarMo26458d != null) {
                            mo26481l(cVarMo26458d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e10) {
                        c cVar2 = (c) e10.m34101a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            cVar = cVar2;
                            if (cVar != null) {
                                mo26481l(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cVar != null) {
                        mo26481l(cVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public b m27152v(EnumC11560c enumC11560c) {
                enumC11560c.getClass();
                this.f27091i |= 4;
                this.f27094l = enumC11560c;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public b m27153w(int i10) {
                this.f27091i |= 1;
                this.f27092j = i10;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public b m27154x(int i10) {
                this.f27091i |= 2;
                this.f27093k = i10;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m27146s() {
            }
        }
    }

    public C7971o(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f27078k = (byte) -1;
        this.f27079l = -1;
        this.f27076i = bVar.m34066k();
    }

    public C7971o(boolean z9) {
        this.f27078k = (byte) -1;
        this.f27079l = -1;
        this.f27076i = ByteString4.f36577e;
    }

    public C7971o(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27078k = (byte) -1;
        this.f27079l = -1;
        m27109x();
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
                                this.f27077j = new ArrayList();
                                z10 = true;
                            }
                            this.f27077j.add((c) codedInputStream2.m33941u(c.f27083q, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f27077j = Collections.unmodifiableList(this.f27077j);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27076i = bVarM33881r.m33900v();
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
            this.f27077j = Collections.unmodifiableList(this.f27077j);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27076i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.o$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C7971o, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f27080i;

        /* JADX INFO: renamed from: j */
        public List<c> f27081j = Collections.emptyList();

        public b() {
            m27119t();
        }

        /* JADX INFO: renamed from: r */
        public static b m27118r() {
            return new b();
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7971o build() {
            C7971o c7971oM27121p = m27121p();
            if (c7971oM27121p.isInitialized()) {
                return c7971oM27121p;
            }
            throw AbstractMessageLite2.a.m33859i(c7971oM27121p);
        }

        /* JADX INFO: renamed from: p */
        public C7971o m27121p() {
            C7971o c7971o = new C7971o(this);
            if ((this.f27080i & 1) == 1) {
                this.f27081j = Collections.unmodifiableList(this.f27081j);
                this.f27080i &= -2;
            }
            c7971o.f27077j = this.f27081j;
            return c7971o;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27118r().mo26481l(m27121p());
        }

        /* JADX INFO: renamed from: s */
        public final void m27123s() {
            if ((this.f27080i & 1) != 1) {
                this.f27081j = new ArrayList(this.f27081j);
                this.f27080i |= 1;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7971o c7971o) {
            if (c7971o == C7971o.m27108u()) {
                return this;
            }
            if (!c7971o.f27077j.isEmpty()) {
                if (this.f27081j.isEmpty()) {
                    this.f27081j = c7971o.f27077j;
                    this.f27080i &= -2;
                } else {
                    m27123s();
                    this.f27081j.addAll(c7971o.f27077j);
                }
            }
            m34067m(m34066k().m33883b(c7971o.f27076i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7971o c7971o = null;
            try {
                try {
                    C7971o c7971oMo26458d = C7971o.f27075n.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7971oMo26458d != null) {
                        mo26481l(c7971oMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7971o c7971o2 = (C7971o) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7971o = c7971o2;
                        if (c7971o != null) {
                            mo26481l(c7971o);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7971o != null) {
                    mo26481l(c7971o);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m27119t() {
        }
    }
}
