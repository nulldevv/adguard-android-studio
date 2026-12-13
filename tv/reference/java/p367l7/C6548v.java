package p367l7;

import java.io.IOException;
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

/* JADX INFO: renamed from: l7.v */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6548v extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: s */
    public static final C6548v f18017s;

    /* JADX INFO: renamed from: t */
    public static Parser9<C6548v> f18018t = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f18019i;

    /* JADX INFO: renamed from: j */
    public int f18020j;

    /* JADX INFO: renamed from: k */
    public int f18021k;

    /* JADX INFO: renamed from: l */
    public int f18022l;

    /* JADX INFO: renamed from: m */
    public c f18023m;

    /* JADX INFO: renamed from: n */
    public int f18024n;

    /* JADX INFO: renamed from: o */
    public int f18025o;

    /* JADX INFO: renamed from: p */
    public d f18026p;

    /* JADX INFO: renamed from: q */
    public byte f18027q;

    /* JADX INFO: renamed from: r */
    public int f18028r;

    /* JADX INFO: renamed from: l7.v$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6548v> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6548v mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6548v(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: l7.v$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: l7.v$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a implements Internal3.b<c> {
            @Override // p437s7.Internal3.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo20166a(int i9) {
                return c.valueOf(i9);
            }
        }

        c(int i9, int i10) {
            this.value = i10;
        }

        @Override // p437s7.Internal3.a
        public final int getNumber() {
            return this.value;
        }

        public static c valueOf(int i9) {
            if (i9 == 0) {
                return WARNING;
            }
            if (i9 == 1) {
                return ERROR;
            }
            if (i9 != 2) {
                return null;
            }
            return HIDDEN;
        }
    }

    /* JADX INFO: renamed from: l7.v$d */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements Internal3.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);

        private static Internal3.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: l7.v$d$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a implements Internal3.b<d> {
            @Override // p437s7.Internal3.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d mo20166a(int i9) {
                return d.valueOf(i9);
            }
        }

        d(int i9, int i10) {
            this.value = i10;
        }

        @Override // p437s7.Internal3.a
        public final int getNumber() {
            return this.value;
        }

        public static d valueOf(int i9) {
            if (i9 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i9 == 1) {
                return COMPILER_VERSION;
            }
            if (i9 != 2) {
                return null;
            }
            return API_VERSION;
        }
    }

    static {
        C6548v c6548v = new C6548v(true);
        f18017s = c6548v;
        c6548v.m21069M();
    }

    /* JADX INFO: renamed from: M */
    private void m21069M() {
        this.f18021k = 0;
        this.f18022l = 0;
        this.f18023m = c.ERROR;
        this.f18024n = 0;
        this.f18025o = 0;
        this.f18026p = d.LANGUAGE_VERSION;
    }

    /* JADX INFO: renamed from: N */
    public static b m21070N() {
        return b.m21097r();
    }

    /* JADX INFO: renamed from: O */
    public static b m21071O(C6548v c6548v) {
        return m21070N().mo20094l(c6548v);
    }

    /* JADX INFO: renamed from: z */
    public static C6548v m21080z() {
        return f18017s;
    }

    /* JADX INFO: renamed from: A */
    public int m21081A() {
        return this.f18024n;
    }

    /* JADX INFO: renamed from: B */
    public c m21082B() {
        return this.f18023m;
    }

    /* JADX INFO: renamed from: C */
    public int m21083C() {
        return this.f18025o;
    }

    /* JADX INFO: renamed from: D */
    public int m21084D() {
        return this.f18021k;
    }

    /* JADX INFO: renamed from: E */
    public int m21085E() {
        return this.f18022l;
    }

    /* JADX INFO: renamed from: F */
    public d m21086F() {
        return this.f18026p;
    }

    /* JADX INFO: renamed from: G */
    public boolean m21087G() {
        return (this.f18020j & 8) == 8;
    }

    /* JADX INFO: renamed from: H */
    public boolean m21088H() {
        return (this.f18020j & 4) == 4;
    }

    /* JADX INFO: renamed from: I */
    public boolean m21089I() {
        return (this.f18020j & 16) == 16;
    }

    /* JADX INFO: renamed from: J */
    public boolean m21090J() {
        return (this.f18020j & 1) == 1;
    }

    /* JADX INFO: renamed from: K */
    public boolean m21091K() {
        return (this.f18020j & 2) == 2;
    }

    /* JADX INFO: renamed from: L */
    public boolean m21092L() {
        return (this.f18020j & 32) == 32;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m21070N();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m21071O(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f18028r;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f18020j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f18021k) : 0;
        if ((this.f18020j & 2) == 2) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f18022l);
        }
        if ((this.f18020j & 4) == 4) {
            iM24030o += CodedOutputStream2.m24023h(3, this.f18023m.getNumber());
        }
        if ((this.f18020j & 8) == 8) {
            iM24030o += CodedOutputStream2.m24030o(4, this.f18024n);
        }
        if ((this.f18020j & 16) == 16) {
            iM24030o += CodedOutputStream2.m24030o(5, this.f18025o);
        }
        if ((this.f18020j & 32) == 32) {
            iM24030o += CodedOutputStream2.m24023h(6, this.f18026p.getNumber());
        }
        int size = iM24030o + this.f18019i.size();
        this.f18028r = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6548v> mo20066e() {
        return f18018t;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        if ((this.f18020j & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f18021k);
        }
        if ((this.f18020j & 2) == 2) {
            codedOutputStream2.m24059a0(2, this.f18022l);
        }
        if ((this.f18020j & 4) == 4) {
            codedOutputStream2.m24051S(3, this.f18023m.getNumber());
        }
        if ((this.f18020j & 8) == 8) {
            codedOutputStream2.m24059a0(4, this.f18024n);
        }
        if ((this.f18020j & 16) == 16) {
            codedOutputStream2.m24059a0(5, this.f18025o);
        }
        if ((this.f18020j & 32) == 32) {
            codedOutputStream2.m24051S(6, this.f18026p.getNumber());
        }
        codedOutputStream2.m24067i0(this.f18019i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f18027q;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f18027q = (byte) 1;
        return true;
    }

    public C6548v(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f18027q = (byte) -1;
        this.f18028r = -1;
        this.f18019i = bVar.m24126k();
    }

    public C6548v(boolean z9) {
        this.f18027q = (byte) -1;
        this.f18028r = -1;
        this.f18019i = ByteString4.f20256e;
    }

    public C6548v(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f18027q = (byte) -1;
        this.f18028r = -1;
        m21069M();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 8) {
                            this.f18020j |= 1;
                            this.f18021k = codedInputStream2.m23999s();
                        } else if (iM23975K == 16) {
                            this.f18020j |= 2;
                            this.f18022l = codedInputStream2.m23999s();
                        } else if (iM23975K == 24) {
                            int iM23994n = codedInputStream2.m23994n();
                            c cVarValueOf = c.valueOf(iM23994n);
                            if (cVarValueOf == null) {
                                codedOutputStream2M24015J.m24073o0(iM23975K);
                                codedOutputStream2M24015J.m24073o0(iM23994n);
                            } else {
                                this.f18020j |= 4;
                                this.f18023m = cVarValueOf;
                            }
                        } else if (iM23975K == 32) {
                            this.f18020j |= 8;
                            this.f18024n = codedInputStream2.m23999s();
                        } else if (iM23975K == 40) {
                            this.f18020j |= 16;
                            this.f18025o = codedInputStream2.m23999s();
                        } else if (iM23975K != 48) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            int iM23994n2 = codedInputStream2.m23994n();
                            d dVarValueOf = d.valueOf(iM23994n2);
                            if (dVarValueOf == null) {
                                codedOutputStream2M24015J.m24073o0(iM23975K);
                                codedOutputStream2M24015J.m24073o0(iM23994n2);
                            } else {
                                this.f18020j |= 32;
                                this.f18026p = dVarValueOf;
                            }
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f18019i = bVarM23941r.m23960u();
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
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f18019i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.v$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6548v, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f18029i;

        /* JADX INFO: renamed from: j */
        public int f18030j;

        /* JADX INFO: renamed from: k */
        public int f18031k;

        /* JADX INFO: renamed from: m */
        public int f18033m;

        /* JADX INFO: renamed from: n */
        public int f18034n;

        /* JADX INFO: renamed from: l */
        public c f18032l = c.ERROR;

        /* JADX INFO: renamed from: o */
        public d f18035o = d.LANGUAGE_VERSION;

        public b() {
            m21098s();
        }

        /* JADX INFO: renamed from: r */
        public static b m21097r() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m21099A(d dVar) {
            dVar.getClass();
            this.f18029i |= 32;
            this.f18035o = dVar;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6548v build() {
            C6548v c6548vM21101p = m21101p();
            if (c6548vM21101p.isInitialized()) {
                return c6548vM21101p;
            }
            throw AbstractMessageLite2.a.m23919i(c6548vM21101p);
        }

        /* JADX INFO: renamed from: p */
        public C6548v m21101p() {
            C6548v c6548v = new C6548v(this);
            int i9 = this.f18029i;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6548v.f18021k = this.f18030j;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6548v.f18022l = this.f18031k;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6548v.f18023m = this.f18032l;
            if ((i9 & 8) == 8) {
                i10 |= 8;
            }
            c6548v.f18024n = this.f18033m;
            if ((i9 & 16) == 16) {
                i10 |= 16;
            }
            c6548v.f18025o = this.f18034n;
            if ((i9 & 32) == 32) {
                i10 |= 32;
            }
            c6548v.f18026p = this.f18035o;
            c6548v.f18020j = i10;
            return c6548v;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m21097r().mo20094l(m21101p());
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6548v c6548v) {
            if (c6548v == C6548v.m21080z()) {
                return this;
            }
            if (c6548v.m21090J()) {
                m21108y(c6548v.m21084D());
            }
            if (c6548v.m21091K()) {
                m21109z(c6548v.m21085E());
            }
            if (c6548v.m21088H()) {
                m21106w(c6548v.m21082B());
            }
            if (c6548v.m21087G()) {
                m21105v(c6548v.m21081A());
            }
            if (c6548v.m21089I()) {
                m21107x(c6548v.m21083C());
            }
            if (c6548v.m21092L()) {
                m21099A(c6548v.m21086F());
            }
            m24127m(m24126k().m23943b(c6548v.f18019i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6548v c6548v = null;
            try {
                try {
                    C6548v c6548vMo20071b = C6548v.f18018t.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6548vMo20071b != null) {
                        mo20094l(c6548vMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6548v c6548v2 = (C6548v) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6548v = c6548v2;
                        if (c6548v != null) {
                            mo20094l(c6548v);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6548v != null) {
                    mo20094l(c6548v);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: v */
        public b m21105v(int i9) {
            this.f18029i |= 8;
            this.f18033m = i9;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m21106w(c cVar) {
            cVar.getClass();
            this.f18029i |= 4;
            this.f18032l = cVar;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m21107x(int i9) {
            this.f18029i |= 16;
            this.f18034n = i9;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m21108y(int i9) {
            this.f18029i |= 1;
            this.f18030j = i9;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m21109z(int i9) {
            this.f18029i |= 2;
            this.f18031k = i9;
            return this;
        }

        /* JADX INFO: renamed from: s */
        private void m21098s() {
        }
    }
}
