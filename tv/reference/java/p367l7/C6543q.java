package p367l7;

import ch.qos.logback.core.net.SyslogConstants;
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

/* JADX INFO: renamed from: l7.q */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6543q extends GeneratedMessageLite2.d<C6543q> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: B */
    public static final C6543q f17892B;

    /* JADX INFO: renamed from: C */
    public static Parser9<C6543q> f17893C = new a();

    /* JADX INFO: renamed from: A */
    public int f17894A;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17895j;

    /* JADX INFO: renamed from: k */
    public int f17896k;

    /* JADX INFO: renamed from: l */
    public List<b> f17897l;

    /* JADX INFO: renamed from: m */
    public boolean f17898m;

    /* JADX INFO: renamed from: n */
    public int f17899n;

    /* JADX INFO: renamed from: o */
    public C6543q f17900o;

    /* JADX INFO: renamed from: p */
    public int f17901p;

    /* JADX INFO: renamed from: q */
    public int f17902q;

    /* JADX INFO: renamed from: r */
    public int f17903r;

    /* JADX INFO: renamed from: s */
    public int f17904s;

    /* JADX INFO: renamed from: t */
    public int f17905t;

    /* JADX INFO: renamed from: u */
    public C6543q f17906u;

    /* JADX INFO: renamed from: v */
    public int f17907v;

    /* JADX INFO: renamed from: w */
    public C6543q f17908w;

    /* JADX INFO: renamed from: x */
    public int f17909x;

    /* JADX INFO: renamed from: y */
    public int f17910y;

    /* JADX INFO: renamed from: z */
    public byte f17911z;

    /* JADX INFO: renamed from: l7.q$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6543q> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6543q mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6543q(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6543q c6543q = new C6543q(true);
        f17892B = c6543q;
        c6543q.m20808x0();
    }

    /* JADX INFO: renamed from: Y */
    public static C6543q m20807Y() {
        return f17892B;
    }

    /* JADX INFO: renamed from: x0 */
    private void m20808x0() {
        this.f17897l = Collections.emptyList();
        this.f17898m = false;
        this.f17899n = 0;
        this.f17900o = m20807Y();
        this.f17901p = 0;
        this.f17902q = 0;
        this.f17903r = 0;
        this.f17904s = 0;
        this.f17905t = 0;
        this.f17906u = m20807Y();
        this.f17907v = 0;
        this.f17908w = m20807Y();
        this.f17909x = 0;
        this.f17910y = 0;
    }

    /* JADX INFO: renamed from: y0 */
    public static c m20809y0() {
        return c.m20875w();
    }

    /* JADX INFO: renamed from: z0 */
    public static c m20810z0(C6543q c6543q) {
        return m20809y0().mo20094l(c6543q);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public c mo20065d() {
        return m20809y0();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public c mo20063b() {
        return m20810z0(this);
    }

    /* JADX INFO: renamed from: R */
    public C6543q m20813R() {
        return this.f17908w;
    }

    /* JADX INFO: renamed from: S */
    public int m20814S() {
        return this.f17909x;
    }

    /* JADX INFO: renamed from: T */
    public b m20815T(int i9) {
        return this.f17897l.get(i9);
    }

    /* JADX INFO: renamed from: U */
    public int m20816U() {
        return this.f17897l.size();
    }

    /* JADX INFO: renamed from: V */
    public List<b> m20817V() {
        return this.f17897l;
    }

    /* JADX INFO: renamed from: X */
    public int m20818X() {
        return this.f17902q;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public C6543q mo20251a() {
        return f17892B;
    }

    /* JADX INFO: renamed from: a0 */
    public int m20820a0() {
        return this.f17910y;
    }

    /* JADX INFO: renamed from: b0 */
    public int m20821b0() {
        return this.f17899n;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17894A;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17896k & 4096) == 4096 ? CodedOutputStream2.m24030o(1, this.f17910y) : 0;
        for (int i10 = 0; i10 < this.f17897l.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(2, this.f17897l.get(i10));
        }
        if ((this.f17896k & 1) == 1) {
            iM24030o += CodedOutputStream2.m24016a(3, this.f17898m);
        }
        if ((this.f17896k & 2) == 2) {
            iM24030o += CodedOutputStream2.m24030o(4, this.f17899n);
        }
        if ((this.f17896k & 4) == 4) {
            iM24030o += CodedOutputStream2.m24034s(5, this.f17900o);
        }
        if ((this.f17896k & 16) == 16) {
            iM24030o += CodedOutputStream2.m24030o(6, this.f17902q);
        }
        if ((this.f17896k & 32) == 32) {
            iM24030o += CodedOutputStream2.m24030o(7, this.f17903r);
        }
        if ((this.f17896k & 8) == 8) {
            iM24030o += CodedOutputStream2.m24030o(8, this.f17901p);
        }
        if ((this.f17896k & 64) == 64) {
            iM24030o += CodedOutputStream2.m24030o(9, this.f17904s);
        }
        if ((this.f17896k & 256) == 256) {
            iM24030o += CodedOutputStream2.m24034s(10, this.f17906u);
        }
        if ((this.f17896k & 512) == 512) {
            iM24030o += CodedOutputStream2.m24030o(11, this.f17907v);
        }
        if ((this.f17896k & 128) == 128) {
            iM24030o += CodedOutputStream2.m24030o(12, this.f17905t);
        }
        if ((this.f17896k & 1024) == 1024) {
            iM24030o += CodedOutputStream2.m24034s(13, this.f17908w);
        }
        if ((this.f17896k & 2048) == 2048) {
            iM24030o += CodedOutputStream2.m24030o(14, this.f17909x);
        }
        int iM24134t = iM24030o + m24134t() + this.f17895j.size();
        this.f17894A = iM24134t;
        return iM24134t;
    }

    /* JADX INFO: renamed from: c0 */
    public C6543q m20822c0() {
        return this.f17900o;
    }

    /* JADX INFO: renamed from: d0 */
    public int m20823d0() {
        return this.f17901p;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6543q> mo20066e() {
        return f17893C;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m20824e0() {
        return this.f17898m;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17896k & 4096) == 4096) {
            codedOutputStream2.m24059a0(1, this.f17910y);
        }
        for (int i9 = 0; i9 < this.f17897l.size(); i9++) {
            codedOutputStream2.m24062d0(2, this.f17897l.get(i9));
        }
        if ((this.f17896k & 1) == 1) {
            codedOutputStream2.m24044L(3, this.f17898m);
        }
        if ((this.f17896k & 2) == 2) {
            codedOutputStream2.m24059a0(4, this.f17899n);
        }
        if ((this.f17896k & 4) == 4) {
            codedOutputStream2.m24062d0(5, this.f17900o);
        }
        if ((this.f17896k & 16) == 16) {
            codedOutputStream2.m24059a0(6, this.f17902q);
        }
        if ((this.f17896k & 32) == 32) {
            codedOutputStream2.m24059a0(7, this.f17903r);
        }
        if ((this.f17896k & 8) == 8) {
            codedOutputStream2.m24059a0(8, this.f17901p);
        }
        if ((this.f17896k & 64) == 64) {
            codedOutputStream2.m24059a0(9, this.f17904s);
        }
        if ((this.f17896k & 256) == 256) {
            codedOutputStream2.m24062d0(10, this.f17906u);
        }
        if ((this.f17896k & 512) == 512) {
            codedOutputStream2.m24059a0(11, this.f17907v);
        }
        if ((this.f17896k & 128) == 128) {
            codedOutputStream2.m24059a0(12, this.f17905t);
        }
        if ((this.f17896k & 1024) == 1024) {
            codedOutputStream2.m24062d0(13, this.f17908w);
        }
        if ((this.f17896k & 2048) == 2048) {
            codedOutputStream2.m24059a0(14, this.f17909x);
        }
        aVarM24139y.m24141a(200, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17895j);
    }

    /* JADX INFO: renamed from: f0 */
    public C6543q m20825f0() {
        return this.f17906u;
    }

    /* JADX INFO: renamed from: g0 */
    public int m20826g0() {
        return this.f17907v;
    }

    /* JADX INFO: renamed from: h0 */
    public int m20827h0() {
        return this.f17905t;
    }

    /* JADX INFO: renamed from: i0 */
    public int m20828i0() {
        return this.f17903r;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17911z;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i9 = 0; i9 < m20816U(); i9++) {
            if (!m20815T(i9).isInitialized()) {
                this.f17911z = (byte) 0;
                return false;
            }
        }
        if (m20835p0() && !m20822c0().isInitialized()) {
            this.f17911z = (byte) 0;
            return false;
        }
        if (m20838s0() && !m20825f0().isInitialized()) {
            this.f17911z = (byte) 0;
            return false;
        }
        if (m20830k0() && !m20813R().isInitialized()) {
            this.f17911z = (byte) 0;
            return false;
        }
        if (m24133s()) {
            this.f17911z = (byte) 1;
            return true;
        }
        this.f17911z = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public int m20829j0() {
        return this.f17904s;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m20830k0() {
        return (this.f17896k & 1024) == 1024;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m20831l0() {
        return (this.f17896k & 2048) == 2048;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m20832m0() {
        return (this.f17896k & 16) == 16;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m20833n0() {
        return (this.f17896k & 4096) == 4096;
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m20834o0() {
        return (this.f17896k & 2) == 2;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m20835p0() {
        return (this.f17896k & 4) == 4;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m20836q0() {
        return (this.f17896k & 8) == 8;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m20837r0() {
        return (this.f17896k & 1) == 1;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m20838s0() {
        return (this.f17896k & 256) == 256;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m20839t0() {
        return (this.f17896k & 512) == 512;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m20840u0() {
        return (this.f17896k & 128) == 128;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m20841v0() {
        return (this.f17896k & 32) == 32;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m20842w0() {
        return (this.f17896k & 64) == 64;
    }

    /* JADX INFO: renamed from: l7.q$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: p */
        public static final b f17912p;

        /* JADX INFO: renamed from: q */
        public static Parser9<b> f17913q = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f17914i;

        /* JADX INFO: renamed from: j */
        public int f17915j;

        /* JADX INFO: renamed from: k */
        public c f17916k;

        /* JADX INFO: renamed from: l */
        public C6543q f17917l;

        /* JADX INFO: renamed from: m */
        public int f17918m;

        /* JADX INFO: renamed from: n */
        public byte f17919n;

        /* JADX INFO: renamed from: o */
        public int f17920o;

        /* JADX INFO: renamed from: l7.q$b$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a extends AbstractParser2<b> {
            @Override // p437s7.Parser9
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new b(codedInputStream2, extensionRegistryLite2);
            }
        }

        /* JADX INFO: renamed from: l7.q$b$c */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum c implements Internal3.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);

            private static Internal3.b<c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: l7.q$b$c$a */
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
                    return IN;
                }
                if (i9 == 1) {
                    return OUT;
                }
                if (i9 == 2) {
                    return INV;
                }
                if (i9 != 3) {
                    return null;
                }
                return STAR;
            }
        }

        static {
            b bVar = new b(true);
            f17912p = bVar;
            bVar.m20844D();
        }

        /* JADX INFO: renamed from: D */
        private void m20844D() {
            this.f17916k = c.INV;
            this.f17917l = C6543q.m20807Y();
            this.f17918m = 0;
        }

        /* JADX INFO: renamed from: E */
        public static C7827b m20845E() {
            return C7827b.m20863r();
        }

        /* JADX INFO: renamed from: F */
        public static C7827b m20846F(b bVar) {
            return m20845E().mo20094l(bVar);
        }

        /* JADX INFO: renamed from: w */
        public static b m20852w() {
            return f17912p;
        }

        /* JADX INFO: renamed from: A */
        public boolean m20853A() {
            return (this.f17915j & 1) == 1;
        }

        /* JADX INFO: renamed from: B */
        public boolean m20854B() {
            return (this.f17915j & 2) == 2;
        }

        /* JADX INFO: renamed from: C */
        public boolean m20855C() {
            return (this.f17915j & 4) == 4;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public C7827b mo20065d() {
            return m20845E();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public C7827b mo20063b() {
            return m20846F(this);
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo20064c() {
            int i9 = this.f17920o;
            if (i9 != -1) {
                return i9;
            }
            int iM24023h = (this.f17915j & 1) == 1 ? CodedOutputStream2.m24023h(1, this.f17916k.getNumber()) : 0;
            if ((this.f17915j & 2) == 2) {
                iM24023h += CodedOutputStream2.m24034s(2, this.f17917l);
            }
            if ((this.f17915j & 4) == 4) {
                iM24023h += CodedOutputStream2.m24030o(3, this.f17918m);
            }
            int size = iM24023h + this.f17914i.size();
            this.f17920o = size;
            return size;
        }

        @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
        /* JADX INFO: renamed from: e */
        public Parser9<b> mo20066e() {
            return f17913q;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo20064c();
            if ((this.f17915j & 1) == 1) {
                codedOutputStream2.m24051S(1, this.f17916k.getNumber());
            }
            if ((this.f17915j & 2) == 2) {
                codedOutputStream2.m24062d0(2, this.f17917l);
            }
            if ((this.f17915j & 4) == 4) {
                codedOutputStream2.m24059a0(3, this.f17918m);
            }
            codedOutputStream2.m24067i0(this.f17914i);
        }

        @Override // p437s7.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b9 = this.f17919n;
            if (b9 == 1) {
                return true;
            }
            if (b9 == 0) {
                return false;
            }
            if (!m20854B() || m20859y().isInitialized()) {
                this.f17919n = (byte) 1;
                return true;
            }
            this.f17919n = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: x */
        public c m20858x() {
            return this.f17916k;
        }

        /* JADX INFO: renamed from: y */
        public C6543q m20859y() {
            return this.f17917l;
        }

        /* JADX INFO: renamed from: z */
        public int m20860z() {
            return this.f17918m;
        }

        public b(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f17919n = (byte) -1;
            this.f17920o = -1;
            this.f17914i = bVar.m24126k();
        }

        public b(boolean z9) {
            this.f17919n = (byte) -1;
            this.f17920o = -1;
            this.f17914i = ByteString4.f20256e;
        }

        public b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f17919n = (byte) -1;
            this.f17920o = -1;
            m20844D();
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
                                    int iM23994n = codedInputStream2.m23994n();
                                    c cVarValueOf = c.valueOf(iM23994n);
                                    if (cVarValueOf == null) {
                                        codedOutputStream2M24015J.m24073o0(iM23975K);
                                        codedOutputStream2M24015J.m24073o0(iM23994n);
                                    } else {
                                        this.f17915j |= 1;
                                        this.f17916k = cVarValueOf;
                                    }
                                } else if (iM23975K == 18) {
                                    c cVarMo20063b = (this.f17915j & 2) == 2 ? this.f17917l.mo20063b() : null;
                                    C6543q c6543q = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                                    this.f17917l = c6543q;
                                    if (cVarMo20063b != null) {
                                        cVarMo20063b.mo20094l(c6543q);
                                        this.f17917l = cVarMo20063b.m20893u();
                                    }
                                    this.f17915j |= 2;
                                } else if (iM23975K != 24) {
                                    if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                    }
                                } else {
                                    this.f17915j |= 4;
                                    this.f17918m = codedInputStream2.m23999s();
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
                        this.f17914i = bVarM23941r.m23960u();
                    }
                    mo24124l();
                    throw th;
                }
            }
            try {
                codedOutputStream2M24015J.m24042I();
            } catch (IOException unused2) {
            } finally {
                this.f17914i = bVarM23941r.m23960u();
            }
            mo24124l();
        }

        /* JADX INFO: renamed from: l7.q$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class C7827b extends GeneratedMessageLite2.b<b, C7827b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f17921i;

            /* JADX INFO: renamed from: j */
            public c f17922j = c.INV;

            /* JADX INFO: renamed from: k */
            public C6543q f17923k = C6543q.m20807Y();

            /* JADX INFO: renamed from: l */
            public int f17924l;

            public C7827b() {
                m20864s();
            }

            /* JADX INFO: renamed from: r */
            public static C7827b m20863r() {
                return new C7827b();
            }

            @Override // p437s7.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM20866p = m20866p();
                if (bVarM20866p.isInitialized()) {
                    return bVarM20866p;
                }
                throw AbstractMessageLite2.a.m23919i(bVarM20866p);
            }

            /* JADX INFO: renamed from: p */
            public b m20866p() {
                b bVar = new b(this);
                int i9 = this.f17921i;
                int i10 = (i9 & 1) != 1 ? 0 : 1;
                bVar.f17916k = this.f17922j;
                if ((i9 & 2) == 2) {
                    i10 |= 2;
                }
                bVar.f17917l = this.f17923k;
                if ((i9 & 4) == 4) {
                    i10 |= 4;
                }
                bVar.f17918m = this.f17924l;
                bVar.f17915j = i10;
                return bVar;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public C7827b mo20091g() {
                return m20863r().mo20094l(m20866p());
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C7827b mo20094l(b bVar) {
                if (bVar == b.m20852w()) {
                    return this;
                }
                if (bVar.m20853A()) {
                    m20871w(bVar.m20858x());
                }
                if (bVar.m20854B()) {
                    m20870v(bVar.m20859y());
                }
                if (bVar.m20855C()) {
                    m20872x(bVar.m20860z());
                }
                m24127m(m24126k().m23943b(bVar.f17914i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p437s7.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C7827b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarMo20071b = b.f17913q.mo20071b(codedInputStream2, extensionRegistryLite2);
                        if (bVarMo20071b != null) {
                            mo20094l(bVarMo20071b);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e9) {
                        b bVar2 = (b) e9.m24161a();
                        try {
                            throw e9;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar2;
                            if (bVar != null) {
                                mo20094l(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        mo20094l(bVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public C7827b m20870v(C6543q c6543q) {
                if ((this.f17921i & 2) != 2 || this.f17923k == C6543q.m20807Y()) {
                    this.f17923k = c6543q;
                } else {
                    this.f17923k = C6543q.m20810z0(this.f17923k).mo20094l(c6543q).m20893u();
                }
                this.f17921i |= 2;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C7827b m20871w(c cVar) {
                cVar.getClass();
                this.f17921i |= 1;
                this.f17922j = cVar;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public C7827b m20872x(int i9) {
                this.f17921i |= 4;
                this.f17924l = i9;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m20864s() {
            }
        }
    }

    public C6543q(GeneratedMessageLite2.c<C6543q, ?> cVar) {
        super(cVar);
        this.f17911z = (byte) -1;
        this.f17894A = -1;
        this.f17895j = cVar.m24126k();
    }

    public C6543q(boolean z9) {
        this.f17911z = (byte) -1;
        this.f17894A = -1;
        this.f17895j = ByteString4.f20256e;
    }

    public C6543q(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        c cVarMo20063b;
        this.f17911z = (byte) -1;
        this.f17894A = -1;
        m20808x0();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    switch (iM23975K) {
                        case 0:
                            break;
                        case 8:
                            this.f17896k |= 4096;
                            this.f17910y = codedInputStream2.m23999s();
                            continue;
                        case 18:
                            if (!(z10 & true)) {
                                this.f17897l = new ArrayList();
                                z10 = true;
                            }
                            this.f17897l.add((b) codedInputStream2.m24001u(b.f17913q, extensionRegistryLite2));
                            continue;
                        case 24:
                            this.f17896k |= 1;
                            this.f17898m = codedInputStream2.m23991k();
                            continue;
                        case 32:
                            this.f17896k |= 2;
                            this.f17899n = codedInputStream2.m23999s();
                            continue;
                        case 42:
                            cVarMo20063b = (this.f17896k & 4) == 4 ? this.f17900o.mo20063b() : null;
                            C6543q c6543q = (C6543q) codedInputStream2.m24001u(f17893C, extensionRegistryLite2);
                            this.f17900o = c6543q;
                            if (cVarMo20063b != null) {
                                cVarMo20063b.mo20094l(c6543q);
                                this.f17900o = cVarMo20063b.m20893u();
                            }
                            this.f17896k |= 4;
                            continue;
                        case 48:
                            this.f17896k |= 16;
                            this.f17902q = codedInputStream2.m23999s();
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.f17896k |= 32;
                            this.f17903r = codedInputStream2.m23999s();
                            continue;
                        case 64:
                            this.f17896k |= 8;
                            this.f17901p = codedInputStream2.m23999s();
                            continue;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            this.f17896k |= 64;
                            this.f17904s = codedInputStream2.m23999s();
                            continue;
                        case 82:
                            cVarMo20063b = (this.f17896k & 256) == 256 ? this.f17906u.mo20063b() : null;
                            C6543q c6543q2 = (C6543q) codedInputStream2.m24001u(f17893C, extensionRegistryLite2);
                            this.f17906u = c6543q2;
                            if (cVarMo20063b != null) {
                                cVarMo20063b.mo20094l(c6543q2);
                                this.f17906u = cVarMo20063b.m20893u();
                            }
                            this.f17896k |= 256;
                            continue;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            this.f17896k |= 512;
                            this.f17907v = codedInputStream2.m23999s();
                            continue;
                        case SyslogConstants.LOG_NTP /* 96 */:
                            this.f17896k |= 128;
                            this.f17905t = codedInputStream2.m23999s();
                            continue;
                        case 106:
                            cVarMo20063b = (this.f17896k & 1024) == 1024 ? this.f17908w.mo20063b() : null;
                            C6543q c6543q3 = (C6543q) codedInputStream2.m24001u(f17893C, extensionRegistryLite2);
                            this.f17908w = c6543q3;
                            if (cVarMo20063b != null) {
                                cVarMo20063b.mo20094l(c6543q3);
                                this.f17908w = cVarMo20063b.m20893u();
                            }
                            this.f17896k |= 1024;
                            continue;
                        case SyslogConstants.LOG_ALERT /* 112 */:
                            this.f17896k |= 2048;
                            this.f17909x = codedInputStream2.m23999s();
                            continue;
                        default:
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e9) {
                    throw e9.m24162i(this);
                } catch (IOException e10) {
                    throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                }
            } catch (Throwable th) {
                if (z10 & true) {
                    this.f17897l = Collections.unmodifiableList(this.f17897l);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17895j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if (z10 & true) {
            this.f17897l = Collections.unmodifiableList(this.f17897l);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17895j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.q$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends GeneratedMessageLite2.c<C6543q, c> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17926k;

        /* JADX INFO: renamed from: m */
        public boolean f17928m;

        /* JADX INFO: renamed from: n */
        public int f17929n;

        /* JADX INFO: renamed from: p */
        public int f17931p;

        /* JADX INFO: renamed from: q */
        public int f17932q;

        /* JADX INFO: renamed from: r */
        public int f17933r;

        /* JADX INFO: renamed from: s */
        public int f17934s;

        /* JADX INFO: renamed from: t */
        public int f17935t;

        /* JADX INFO: renamed from: v */
        public int f17937v;

        /* JADX INFO: renamed from: x */
        public int f17939x;

        /* JADX INFO: renamed from: y */
        public int f17940y;

        /* JADX INFO: renamed from: l */
        public List<b> f17927l = Collections.emptyList();

        /* JADX INFO: renamed from: o */
        public C6543q f17930o = C6543q.m20807Y();

        /* JADX INFO: renamed from: u */
        public C6543q f17936u = C6543q.m20807Y();

        /* JADX INFO: renamed from: w */
        public C6543q f17938w = C6543q.m20807Y();

        public c() {
            m20877y();
        }

        /* JADX INFO: renamed from: w */
        public static c m20875w() {
            return new c();
        }

        /* JADX INFO: renamed from: x */
        private void m20876x() {
            if ((this.f17926k & 1) != 1) {
                this.f17927l = new ArrayList(this.f17927l);
                this.f17926k |= 1;
            }
        }

        /* JADX INFO: renamed from: A */
        public c m20878A(C6543q c6543q) {
            if ((this.f17926k & 8) != 8 || this.f17930o == C6543q.m20807Y()) {
                this.f17930o = c6543q;
            } else {
                this.f17930o = C6543q.m20810z0(this.f17930o).mo20094l(c6543q).m20893u();
            }
            this.f17926k |= 8;
            return this;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public c mo20094l(C6543q c6543q) {
            if (c6543q == C6543q.m20807Y()) {
                return this;
            }
            if (!c6543q.f17897l.isEmpty()) {
                if (this.f17927l.isEmpty()) {
                    this.f17927l = c6543q.f17897l;
                    this.f17926k &= -2;
                } else {
                    m20876x();
                    this.f17927l.addAll(c6543q.f17897l);
                }
            }
            if (c6543q.m20837r0()) {
                m20887J(c6543q.m20824e0());
            }
            if (c6543q.m20834o0()) {
                m20885H(c6543q.m20821b0());
            }
            if (c6543q.m20835p0()) {
                m20878A(c6543q.m20822c0());
            }
            if (c6543q.m20836q0()) {
                m20886I(c6543q.m20823d0());
            }
            if (c6543q.m20832m0()) {
                m20883F(c6543q.m20818X());
            }
            if (c6543q.m20841v0()) {
                m20890M(c6543q.m20828i0());
            }
            if (c6543q.m20842w0()) {
                m20891O(c6543q.m20829j0());
            }
            if (c6543q.m20840u0()) {
                m20889L(c6543q.m20827h0());
            }
            if (c6543q.m20838s0()) {
                m20881D(c6543q.m20825f0());
            }
            if (c6543q.m20839t0()) {
                m20888K(c6543q.m20826g0());
            }
            if (c6543q.m20830k0()) {
                m20895z(c6543q.m20813R());
            }
            if (c6543q.m20831l0()) {
                m20882E(c6543q.m20814S());
            }
            if (c6543q.m20833n0()) {
                m20884G(c6543q.m20820a0());
            }
            m24131r(c6543q);
            m24127m(m24126k().m23943b(c6543q.f17895j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6543q c6543q = null;
            try {
                try {
                    C6543q c6543qMo20071b = C6543q.f17893C.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6543qMo20071b != null) {
                        mo20094l(c6543qMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6543q c6543q2 = (C6543q) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6543q = c6543q2;
                        if (c6543q != null) {
                            mo20094l(c6543q);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6543q != null) {
                    mo20094l(c6543q);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: D */
        public c m20881D(C6543q c6543q) {
            if ((this.f17926k & 512) != 512 || this.f17936u == C6543q.m20807Y()) {
                this.f17936u = c6543q;
            } else {
                this.f17936u = C6543q.m20810z0(this.f17936u).mo20094l(c6543q).m20893u();
            }
            this.f17926k |= 512;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public c m20882E(int i9) {
            this.f17926k |= 4096;
            this.f17939x = i9;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public c m20883F(int i9) {
            this.f17926k |= 32;
            this.f17932q = i9;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public c m20884G(int i9) {
            this.f17926k |= 8192;
            this.f17940y = i9;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public c m20885H(int i9) {
            this.f17926k |= 4;
            this.f17929n = i9;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public c m20886I(int i9) {
            this.f17926k |= 16;
            this.f17931p = i9;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public c m20887J(boolean z9) {
            this.f17926k |= 2;
            this.f17928m = z9;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public c m20888K(int i9) {
            this.f17926k |= 1024;
            this.f17937v = i9;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public c m20889L(int i9) {
            this.f17926k |= 256;
            this.f17935t = i9;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public c m20890M(int i9) {
            this.f17926k |= 64;
            this.f17933r = i9;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public c m20891O(int i9) {
            this.f17926k |= 128;
            this.f17934s = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6543q build() {
            C6543q c6543qM20893u = m20893u();
            if (c6543qM20893u.isInitialized()) {
                return c6543qM20893u;
            }
            throw AbstractMessageLite2.a.m23919i(c6543qM20893u);
        }

        /* JADX INFO: renamed from: u */
        public C6543q m20893u() {
            C6543q c6543q = new C6543q(this);
            int i9 = this.f17926k;
            if ((i9 & 1) == 1) {
                this.f17927l = Collections.unmodifiableList(this.f17927l);
                this.f17926k &= -2;
            }
            c6543q.f17897l = this.f17927l;
            int i10 = (i9 & 2) != 2 ? 0 : 1;
            c6543q.f17898m = this.f17928m;
            if ((i9 & 4) == 4) {
                i10 |= 2;
            }
            c6543q.f17899n = this.f17929n;
            if ((i9 & 8) == 8) {
                i10 |= 4;
            }
            c6543q.f17900o = this.f17930o;
            if ((i9 & 16) == 16) {
                i10 |= 8;
            }
            c6543q.f17901p = this.f17931p;
            if ((i9 & 32) == 32) {
                i10 |= 16;
            }
            c6543q.f17902q = this.f17932q;
            if ((i9 & 64) == 64) {
                i10 |= 32;
            }
            c6543q.f17903r = this.f17933r;
            if ((i9 & 128) == 128) {
                i10 |= 64;
            }
            c6543q.f17904s = this.f17934s;
            if ((i9 & 256) == 256) {
                i10 |= 128;
            }
            c6543q.f17905t = this.f17935t;
            if ((i9 & 512) == 512) {
                i10 |= 256;
            }
            c6543q.f17906u = this.f17936u;
            if ((i9 & 1024) == 1024) {
                i10 |= 512;
            }
            c6543q.f17907v = this.f17937v;
            if ((i9 & 2048) == 2048) {
                i10 |= 1024;
            }
            c6543q.f17908w = this.f17938w;
            if ((i9 & 4096) == 4096) {
                i10 |= 2048;
            }
            c6543q.f17909x = this.f17939x;
            if ((i9 & 8192) == 8192) {
                i10 |= 4096;
            }
            c6543q.f17910y = this.f17940y;
            c6543q.f17896k = i10;
            return c6543q;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public c mo20091g() {
            return m20875w().mo20094l(m20893u());
        }

        /* JADX INFO: renamed from: z */
        public c m20895z(C6543q c6543q) {
            if ((this.f17926k & 2048) != 2048 || this.f17938w == C6543q.m20807Y()) {
                this.f17938w = c6543q;
            } else {
                this.f17938w = C6543q.m20810z0(this.f17938w).mo20094l(c6543q).m20893u();
            }
            this.f17926k |= 2048;
            return this;
        }

        /* JADX INFO: renamed from: y */
        private void m20877y() {
        }
    }
}
