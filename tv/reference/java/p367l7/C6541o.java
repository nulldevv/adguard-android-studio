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
import p437s7.Internal3;
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.o */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6541o extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: m */
    public static final C6541o f17863m;

    /* JADX INFO: renamed from: n */
    public static Parser9<C6541o> f17864n = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f17865i;

    /* JADX INFO: renamed from: j */
    public List<c> f17866j;

    /* JADX INFO: renamed from: k */
    public byte f17867k;

    /* JADX INFO: renamed from: l */
    public int f17868l;

    /* JADX INFO: renamed from: l7.o$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6541o> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6541o mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6541o(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6541o c6541o = new C6541o(true);
        f17863m = c6541o;
        c6541o.m20722x();
    }

    /* JADX INFO: renamed from: u */
    public static C6541o m20721u() {
        return f17863m;
    }

    /* JADX INFO: renamed from: x */
    private void m20722x() {
        this.f17866j = Collections.emptyList();
    }

    /* JADX INFO: renamed from: y */
    public static b m20723y() {
        return b.m20731r();
    }

    /* JADX INFO: renamed from: z */
    public static b m20724z(C6541o c6541o) {
        return m20723y().mo20094l(c6541o);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20723y();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20724z(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17868l;
        if (i9 != -1) {
            return i9;
        }
        int iM24034s = 0;
        for (int i10 = 0; i10 < this.f17866j.size(); i10++) {
            iM24034s += CodedOutputStream2.m24034s(1, this.f17866j.get(i10));
        }
        int size = iM24034s + this.f17865i.size();
        this.f17868l = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6541o> mo20066e() {
        return f17864n;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        for (int i9 = 0; i9 < this.f17866j.size(); i9++) {
            codedOutputStream2.m24062d0(1, this.f17866j.get(i9));
        }
        codedOutputStream2.m24067i0(this.f17865i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17867k;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i9 = 0; i9 < m20728w(); i9++) {
            if (!m20727v(i9).isInitialized()) {
                this.f17867k = (byte) 0;
                return false;
            }
        }
        this.f17867k = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public c m20727v(int i9) {
        return this.f17866j.get(i9);
    }

    /* JADX INFO: renamed from: w */
    public int m20728w() {
        return this.f17866j.size();
    }

    /* JADX INFO: renamed from: l7.o$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: p */
        public static final c f17871p;

        /* JADX INFO: renamed from: q */
        public static Parser9<c> f17872q = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f17873i;

        /* JADX INFO: renamed from: j */
        public int f17874j;

        /* JADX INFO: renamed from: k */
        public int f17875k;

        /* JADX INFO: renamed from: l */
        public int f17876l;

        /* JADX INFO: renamed from: m */
        public EnumC7826c f17877m;

        /* JADX INFO: renamed from: n */
        public byte f17878n;

        /* JADX INFO: renamed from: o */
        public int f17879o;

        /* JADX INFO: renamed from: l7.o$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a extends AbstractParser2<c> {
            @Override // p437s7.Parser9
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public c mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new c(codedInputStream2, extensionRegistryLite2);
            }
        }

        /* JADX INFO: renamed from: l7.o$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum EnumC7826c implements Internal3.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);

            private static Internal3.b<EnumC7826c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: l7.o$c$c$a */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public static class a implements Internal3.b<EnumC7826c> {
                @Override // p437s7.Internal3.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public EnumC7826c mo20166a(int i9) {
                    return EnumC7826c.valueOf(i9);
                }
            }

            EnumC7826c(int i9, int i10) {
                this.value = i10;
            }

            @Override // p437s7.Internal3.a
            public final int getNumber() {
                return this.value;
            }

            public static EnumC7826c valueOf(int i9) {
                if (i9 == 0) {
                    return CLASS;
                }
                if (i9 == 1) {
                    return PACKAGE;
                }
                if (i9 != 2) {
                    return null;
                }
                return LOCAL;
            }
        }

        static {
            c cVar = new c(true);
            f17871p = cVar;
            cVar.m20739D();
        }

        /* JADX INFO: renamed from: D */
        private void m20739D() {
            this.f17875k = -1;
            this.f17876l = 0;
            this.f17877m = EnumC7826c.PACKAGE;
        }

        /* JADX INFO: renamed from: E */
        public static b m20740E() {
            return b.m20758r();
        }

        /* JADX INFO: renamed from: F */
        public static b m20741F(c cVar) {
            return m20740E().mo20094l(cVar);
        }

        /* JADX INFO: renamed from: w */
        public static c m20747w() {
            return f17871p;
        }

        /* JADX INFO: renamed from: A */
        public boolean m20748A() {
            return (this.f17874j & 4) == 4;
        }

        /* JADX INFO: renamed from: B */
        public boolean m20749B() {
            return (this.f17874j & 1) == 1;
        }

        /* JADX INFO: renamed from: C */
        public boolean m20750C() {
            return (this.f17874j & 2) == 2;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b mo20065d() {
            return m20740E();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b mo20063b() {
            return m20741F(this);
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo20064c() {
            int i9 = this.f17879o;
            if (i9 != -1) {
                return i9;
            }
            int iM24030o = (this.f17874j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17875k) : 0;
            if ((this.f17874j & 2) == 2) {
                iM24030o += CodedOutputStream2.m24030o(2, this.f17876l);
            }
            if ((this.f17874j & 4) == 4) {
                iM24030o += CodedOutputStream2.m24023h(3, this.f17877m.getNumber());
            }
            int size = iM24030o + this.f17873i.size();
            this.f17879o = size;
            return size;
        }

        @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
        /* JADX INFO: renamed from: e */
        public Parser9<c> mo20066e() {
            return f17872q;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo20064c();
            if ((this.f17874j & 1) == 1) {
                codedOutputStream2.m24059a0(1, this.f17875k);
            }
            if ((this.f17874j & 2) == 2) {
                codedOutputStream2.m24059a0(2, this.f17876l);
            }
            if ((this.f17874j & 4) == 4) {
                codedOutputStream2.m24051S(3, this.f17877m.getNumber());
            }
            codedOutputStream2.m24067i0(this.f17873i);
        }

        @Override // p437s7.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b9 = this.f17878n;
            if (b9 == 1) {
                return true;
            }
            if (b9 == 0) {
                return false;
            }
            if (m20750C()) {
                this.f17878n = (byte) 1;
                return true;
            }
            this.f17878n = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: x */
        public EnumC7826c m20753x() {
            return this.f17877m;
        }

        /* JADX INFO: renamed from: y */
        public int m20754y() {
            return this.f17875k;
        }

        /* JADX INFO: renamed from: z */
        public int m20755z() {
            return this.f17876l;
        }

        public c(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f17878n = (byte) -1;
            this.f17879o = -1;
            this.f17873i = bVar.m24126k();
        }

        public c(boolean z9) {
            this.f17878n = (byte) -1;
            this.f17879o = -1;
            this.f17873i = ByteString4.f20256e;
        }

        public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f17878n = (byte) -1;
            this.f17879o = -1;
            m20739D();
            ByteString4.b bVarM23941r = ByteString4.m23941r();
            CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        try {
                            int iM23975K = codedInputStream2.m23975K();
                            if (iM23975K != 0) {
                                if (iM23975K == 8) {
                                    this.f17874j |= 1;
                                    this.f17875k = codedInputStream2.m23999s();
                                } else if (iM23975K == 16) {
                                    this.f17874j |= 2;
                                    this.f17876l = codedInputStream2.m23999s();
                                } else if (iM23975K != 24) {
                                    if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                    }
                                } else {
                                    int iM23994n = codedInputStream2.m23994n();
                                    EnumC7826c enumC7826cValueOf = EnumC7826c.valueOf(iM23994n);
                                    if (enumC7826cValueOf == null) {
                                        codedOutputStream2M24015J.m24073o0(iM23975K);
                                        codedOutputStream2M24015J.m24073o0(iM23994n);
                                    } else {
                                        this.f17874j |= 4;
                                        this.f17877m = enumC7826cValueOf;
                                    }
                                }
                            }
                            z9 = true;
                        } catch (IOException e9) {
                            throw new InvalidProtocolBufferException2(e9.getMessage()).m24162i(this);
                        }
                    } catch (InvalidProtocolBufferException2 e10) {
                        throw e10.m24162i(this);
                    }
                } catch (Throwable th) {
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17873i = bVarM23941r.m23960u();
                    }
                    mo24124l();
                    throw th;
                }
            }
            try {
                codedOutputStream2M24015J.m24042I();
            } catch (IOException unused2) {
            } finally {
                this.f17873i = bVarM23941r.m23960u();
            }
            mo24124l();
        }

        /* JADX INFO: renamed from: l7.o$c$b */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<c, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f17880i;

            /* JADX INFO: renamed from: k */
            public int f17882k;

            /* JADX INFO: renamed from: j */
            public int f17881j = -1;

            /* JADX INFO: renamed from: l */
            public EnumC7826c f17883l = EnumC7826c.PACKAGE;

            public b() {
                m20759s();
            }

            /* JADX INFO: renamed from: r */
            public static b m20758r() {
                return new b();
            }

            @Override // p437s7.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM20761p = m20761p();
                if (cVarM20761p.isInitialized()) {
                    return cVarM20761p;
                }
                throw AbstractMessageLite2.a.m23919i(cVarM20761p);
            }

            /* JADX INFO: renamed from: p */
            public c m20761p() {
                c cVar = new c(this);
                int i9 = this.f17880i;
                int i10 = (i9 & 1) != 1 ? 0 : 1;
                cVar.f17875k = this.f17881j;
                if ((i9 & 2) == 2) {
                    i10 |= 2;
                }
                cVar.f17876l = this.f17882k;
                if ((i9 & 4) == 4) {
                    i10 |= 4;
                }
                cVar.f17877m = this.f17883l;
                cVar.f17874j = i10;
                return cVar;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo20091g() {
                return m20758r().mo20094l(m20761p());
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b mo20094l(c cVar) {
                if (cVar == c.m20747w()) {
                    return this;
                }
                if (cVar.m20749B()) {
                    m20766w(cVar.m20754y());
                }
                if (cVar.m20750C()) {
                    m20767x(cVar.m20755z());
                }
                if (cVar.m20748A()) {
                    m20765v(cVar.m20753x());
                }
                m24127m(m24126k().m23943b(cVar.f17873i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p437s7.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVarMo20071b = c.f17872q.mo20071b(codedInputStream2, extensionRegistryLite2);
                        if (cVarMo20071b != null) {
                            mo20094l(cVarMo20071b);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e9) {
                        c cVar2 = (c) e9.m24161a();
                        try {
                            throw e9;
                        } catch (Throwable th) {
                            th = th;
                            cVar = cVar2;
                            if (cVar != null) {
                                mo20094l(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cVar != null) {
                        mo20094l(cVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public b m20765v(EnumC7826c enumC7826c) {
                enumC7826c.getClass();
                this.f17880i |= 4;
                this.f17883l = enumC7826c;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public b m20766w(int i9) {
                this.f17880i |= 1;
                this.f17881j = i9;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public b m20767x(int i9) {
                this.f17880i |= 2;
                this.f17882k = i9;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m20759s() {
            }
        }
    }

    public C6541o(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f17867k = (byte) -1;
        this.f17868l = -1;
        this.f17865i = bVar.m24126k();
    }

    public C6541o(boolean z9) {
        this.f17867k = (byte) -1;
        this.f17868l = -1;
        this.f17865i = ByteString4.f20256e;
    }

    public C6541o(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17867k = (byte) -1;
        this.f17868l = -1;
        m20722x();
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
                                this.f17866j = new ArrayList();
                                z10 = true;
                            }
                            this.f17866j.add((c) codedInputStream2.m24001u(c.f17872q, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f17866j = Collections.unmodifiableList(this.f17866j);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17865i = bVarM23941r.m23960u();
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
            this.f17866j = Collections.unmodifiableList(this.f17866j);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17865i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.o$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6541o, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f17869i;

        /* JADX INFO: renamed from: j */
        public List<c> f17870j = Collections.emptyList();

        public b() {
            m20732t();
        }

        /* JADX INFO: renamed from: r */
        public static b m20731r() {
            return new b();
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6541o build() {
            C6541o c6541oM20734p = m20734p();
            if (c6541oM20734p.isInitialized()) {
                return c6541oM20734p;
            }
            throw AbstractMessageLite2.a.m23919i(c6541oM20734p);
        }

        /* JADX INFO: renamed from: p */
        public C6541o m20734p() {
            C6541o c6541o = new C6541o(this);
            if ((this.f17869i & 1) == 1) {
                this.f17870j = Collections.unmodifiableList(this.f17870j);
                this.f17869i &= -2;
            }
            c6541o.f17866j = this.f17870j;
            return c6541o;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20731r().mo20094l(m20734p());
        }

        /* JADX INFO: renamed from: s */
        public final void m20736s() {
            if ((this.f17869i & 1) != 1) {
                this.f17870j = new ArrayList(this.f17870j);
                this.f17869i |= 1;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6541o c6541o) {
            if (c6541o == C6541o.m20721u()) {
                return this;
            }
            if (!c6541o.f17866j.isEmpty()) {
                if (this.f17870j.isEmpty()) {
                    this.f17870j = c6541o.f17866j;
                    this.f17869i &= -2;
                } else {
                    m20736s();
                    this.f17870j.addAll(c6541o.f17866j);
                }
            }
            m24127m(m24126k().m23943b(c6541o.f17865i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6541o c6541o = null;
            try {
                try {
                    C6541o c6541oMo20071b = C6541o.f17864n.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6541oMo20071b != null) {
                        mo20094l(c6541oMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6541o c6541o2 = (C6541o) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6541o = c6541o2;
                        if (c6541o != null) {
                            mo20094l(c6541o);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6541o != null) {
                    mo20094l(c6541o);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        private void m20732t() {
        }
    }
}
