package p367l7;

import androidx.constraintlayout.widget.ConstraintLayout;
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

/* JADX INFO: renamed from: l7.b */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6528b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: o */
    public static final C6528b f17581o;

    /* JADX INFO: renamed from: p */
    public static Parser9<C6528b> f17582p = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f17583i;

    /* JADX INFO: renamed from: j */
    public int f17584j;

    /* JADX INFO: renamed from: k */
    public int f17585k;

    /* JADX INFO: renamed from: l */
    public List<b> f17586l;

    /* JADX INFO: renamed from: m */
    public byte f17587m;

    /* JADX INFO: renamed from: n */
    public int f17588n;

    /* JADX INFO: renamed from: l7.b$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6528b> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6528b mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6528b(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: l7.b$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final b f17589o;

        /* JADX INFO: renamed from: p */
        public static Parser9<b> f17590p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f17591i;

        /* JADX INFO: renamed from: j */
        public int f17592j;

        /* JADX INFO: renamed from: k */
        public int f17593k;

        /* JADX INFO: renamed from: l */
        public c f17594l;

        /* JADX INFO: renamed from: m */
        public byte f17595m;

        /* JADX INFO: renamed from: n */
        public int f17596n;

        /* JADX INFO: renamed from: l7.b$b$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a extends AbstractParser2<b> {
            @Override // p437s7.Parser9
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new b(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            b bVar = new b(true);
            f17589o = bVar;
            bVar.m20073A();
        }

        /* JADX INFO: renamed from: A */
        private void m20073A() {
            this.f17593k = 0;
            this.f17594l = c.m20108L();
        }

        /* JADX INFO: renamed from: B */
        public static C7823b m20074B() {
            return C7823b.m20089r();
        }

        /* JADX INFO: renamed from: C */
        public static C7823b m20075C(b bVar) {
            return m20074B().mo20094l(bVar);
        }

        /* JADX INFO: renamed from: v */
        public static b m20080v() {
            return f17589o;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C7823b mo20065d() {
            return m20074B();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C7823b mo20063b() {
            return m20075C(this);
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo20064c() {
            int i9 = this.f17596n;
            if (i9 != -1) {
                return i9;
            }
            int iM24030o = (this.f17592j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17593k) : 0;
            if ((this.f17592j & 2) == 2) {
                iM24030o += CodedOutputStream2.m24034s(2, this.f17594l);
            }
            int size = iM24030o + this.f17591i.size();
            this.f17596n = size;
            return size;
        }

        @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
        /* JADX INFO: renamed from: e */
        public Parser9<b> mo20066e() {
            return f17590p;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo20064c();
            if ((this.f17592j & 1) == 1) {
                codedOutputStream2.m24059a0(1, this.f17593k);
            }
            if ((this.f17592j & 2) == 2) {
                codedOutputStream2.m24062d0(2, this.f17594l);
            }
            codedOutputStream2.m24067i0(this.f17591i);
        }

        @Override // p437s7.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b9 = this.f17595m;
            if (b9 == 1) {
                return true;
            }
            if (b9 == 0) {
                return false;
            }
            if (!m20085y()) {
                this.f17595m = (byte) 0;
                return false;
            }
            if (!m20086z()) {
                this.f17595m = (byte) 0;
                return false;
            }
            if (m20084x().isInitialized()) {
                this.f17595m = (byte) 1;
                return true;
            }
            this.f17595m = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: w */
        public int m20083w() {
            return this.f17593k;
        }

        /* JADX INFO: renamed from: x */
        public c m20084x() {
            return this.f17594l;
        }

        /* JADX INFO: renamed from: y */
        public boolean m20085y() {
            return (this.f17592j & 1) == 1;
        }

        /* JADX INFO: renamed from: z */
        public boolean m20086z() {
            return (this.f17592j & 2) == 2;
        }

        /* JADX INFO: renamed from: l7.b$b$c */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: x */
            public static final c f17600x;

            /* JADX INFO: renamed from: y */
            public static Parser9<c> f17601y = new a();

            /* JADX INFO: renamed from: i */
            public final ByteString4 f17602i;

            /* JADX INFO: renamed from: j */
            public int f17603j;

            /* JADX INFO: renamed from: k */
            public EnumC7825c f17604k;

            /* JADX INFO: renamed from: l */
            public long f17605l;

            /* JADX INFO: renamed from: m */
            public float f17606m;

            /* JADX INFO: renamed from: n */
            public double f17607n;

            /* JADX INFO: renamed from: o */
            public int f17608o;

            /* JADX INFO: renamed from: p */
            public int f17609p;

            /* JADX INFO: renamed from: q */
            public int f17610q;

            /* JADX INFO: renamed from: r */
            public C6528b f17611r;

            /* JADX INFO: renamed from: s */
            public List<c> f17612s;

            /* JADX INFO: renamed from: t */
            public int f17613t;

            /* JADX INFO: renamed from: u */
            public int f17614u;

            /* JADX INFO: renamed from: v */
            public byte f17615v;

            /* JADX INFO: renamed from: w */
            public int f17616w;

            /* JADX INFO: renamed from: l7.b$b$c$a */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public static class a extends AbstractParser2<c> {
                @Override // p437s7.Parser9
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public c mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                    return new c(codedInputStream2, extensionRegistryLite2);
                }
            }

            /* JADX INFO: renamed from: l7.b$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public enum EnumC7825c implements Internal3.a {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);

                private static Internal3.b<EnumC7825c> internalValueMap = new a();
                private final int value;

                /* JADX INFO: renamed from: l7.b$b$c$c$a */
                /* JADX INFO: compiled from: ProtoBuf.java */
                public static class a implements Internal3.b<EnumC7825c> {
                    @Override // p437s7.Internal3.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC7825c mo20166a(int i9) {
                        return EnumC7825c.valueOf(i9);
                    }
                }

                EnumC7825c(int i9, int i10) {
                    this.value = i10;
                }

                @Override // p437s7.Internal3.a
                public final int getNumber() {
                    return this.value;
                }

                public static EnumC7825c valueOf(int i9) {
                    switch (i9) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }
            }

            static {
                c cVar = new c(true);
                f17600x = cVar;
                cVar.m20143e0();
            }

            /* JADX INFO: renamed from: L */
            public static c m20108L() {
                return f17600x;
            }

            /* JADX INFO: renamed from: f0 */
            public static C7824b m20109f0() {
                return C7824b.m20148r();
            }

            /* JADX INFO: renamed from: g0 */
            public static C7824b m20110g0(c cVar) {
                return m20109f0().mo20094l(cVar);
            }

            /* JADX INFO: renamed from: F */
            public C6528b m20120F() {
                return this.f17611r;
            }

            /* JADX INFO: renamed from: G */
            public int m20121G() {
                return this.f17613t;
            }

            /* JADX INFO: renamed from: H */
            public c m20122H(int i9) {
                return this.f17612s.get(i9);
            }

            /* JADX INFO: renamed from: I */
            public int m20123I() {
                return this.f17612s.size();
            }

            /* JADX INFO: renamed from: J */
            public List<c> m20124J() {
                return this.f17612s;
            }

            /* JADX INFO: renamed from: K */
            public int m20125K() {
                return this.f17609p;
            }

            /* JADX INFO: renamed from: M */
            public double m20126M() {
                return this.f17607n;
            }

            /* JADX INFO: renamed from: N */
            public int m20127N() {
                return this.f17610q;
            }

            /* JADX INFO: renamed from: O */
            public int m20128O() {
                return this.f17614u;
            }

            /* JADX INFO: renamed from: P */
            public float m20129P() {
                return this.f17606m;
            }

            /* JADX INFO: renamed from: Q */
            public long m20130Q() {
                return this.f17605l;
            }

            /* JADX INFO: renamed from: R */
            public int m20131R() {
                return this.f17608o;
            }

            /* JADX INFO: renamed from: S */
            public EnumC7825c m20132S() {
                return this.f17604k;
            }

            /* JADX INFO: renamed from: T */
            public boolean m20133T() {
                return (this.f17603j & 128) == 128;
            }

            /* JADX INFO: renamed from: U */
            public boolean m20134U() {
                return (this.f17603j & 256) == 256;
            }

            /* JADX INFO: renamed from: V */
            public boolean m20135V() {
                return (this.f17603j & 32) == 32;
            }

            /* JADX INFO: renamed from: X */
            public boolean m20136X() {
                return (this.f17603j & 8) == 8;
            }

            /* JADX INFO: renamed from: Y */
            public boolean m20137Y() {
                return (this.f17603j & 64) == 64;
            }

            /* JADX INFO: renamed from: Z */
            public boolean m20138Z() {
                return (this.f17603j & 512) == 512;
            }

            /* JADX INFO: renamed from: a0 */
            public boolean m20139a0() {
                return (this.f17603j & 4) == 4;
            }

            /* JADX INFO: renamed from: b0 */
            public boolean m20140b0() {
                return (this.f17603j & 2) == 2;
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: c */
            public int mo20064c() {
                int i9 = this.f17616w;
                if (i9 != -1) {
                    return i9;
                }
                int iM24023h = (this.f17603j & 1) == 1 ? CodedOutputStream2.m24023h(1, this.f17604k.getNumber()) : 0;
                if ((this.f17603j & 2) == 2) {
                    iM24023h += CodedOutputStream2.m24007A(2, this.f17605l);
                }
                if ((this.f17603j & 4) == 4) {
                    iM24023h += CodedOutputStream2.m24027l(3, this.f17606m);
                }
                if ((this.f17603j & 8) == 8) {
                    iM24023h += CodedOutputStream2.m24021f(4, this.f17607n);
                }
                if ((this.f17603j & 16) == 16) {
                    iM24023h += CodedOutputStream2.m24030o(5, this.f17608o);
                }
                if ((this.f17603j & 32) == 32) {
                    iM24023h += CodedOutputStream2.m24030o(6, this.f17609p);
                }
                if ((this.f17603j & 64) == 64) {
                    iM24023h += CodedOutputStream2.m24030o(7, this.f17610q);
                }
                if ((this.f17603j & 128) == 128) {
                    iM24023h += CodedOutputStream2.m24034s(8, this.f17611r);
                }
                for (int i10 = 0; i10 < this.f17612s.size(); i10++) {
                    iM24023h += CodedOutputStream2.m24034s(9, this.f17612s.get(i10));
                }
                if ((this.f17603j & 512) == 512) {
                    iM24023h += CodedOutputStream2.m24030o(10, this.f17614u);
                }
                if ((this.f17603j & 256) == 256) {
                    iM24023h += CodedOutputStream2.m24030o(11, this.f17613t);
                }
                int size = iM24023h + this.f17602i.size();
                this.f17616w = size;
                return size;
            }

            /* JADX INFO: renamed from: c0 */
            public boolean m20141c0() {
                return (this.f17603j & 16) == 16;
            }

            /* JADX INFO: renamed from: d0 */
            public boolean m20142d0() {
                return (this.f17603j & 1) == 1;
            }

            @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
            /* JADX INFO: renamed from: e */
            public Parser9<c> mo20066e() {
                return f17601y;
            }

            /* JADX INFO: renamed from: e0 */
            public final void m20143e0() {
                this.f17604k = EnumC7825c.BYTE;
                this.f17605l = 0L;
                this.f17606m = 0.0f;
                this.f17607n = 0.0d;
                this.f17608o = 0;
                this.f17609p = 0;
                this.f17610q = 0;
                this.f17611r = C6528b.m20058z();
                this.f17612s = Collections.emptyList();
                this.f17613t = 0;
                this.f17614u = 0;
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: f */
            public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
                mo20064c();
                if ((this.f17603j & 1) == 1) {
                    codedOutputStream2.m24051S(1, this.f17604k.getNumber());
                }
                if ((this.f17603j & 2) == 2) {
                    codedOutputStream2.m24078t0(2, this.f17605l);
                }
                if ((this.f17603j & 4) == 4) {
                    codedOutputStream2.m24055W(3, this.f17606m);
                }
                if ((this.f17603j & 8) == 8) {
                    codedOutputStream2.m24049Q(4, this.f17607n);
                }
                if ((this.f17603j & 16) == 16) {
                    codedOutputStream2.m24059a0(5, this.f17608o);
                }
                if ((this.f17603j & 32) == 32) {
                    codedOutputStream2.m24059a0(6, this.f17609p);
                }
                if ((this.f17603j & 64) == 64) {
                    codedOutputStream2.m24059a0(7, this.f17610q);
                }
                if ((this.f17603j & 128) == 128) {
                    codedOutputStream2.m24062d0(8, this.f17611r);
                }
                for (int i9 = 0; i9 < this.f17612s.size(); i9++) {
                    codedOutputStream2.m24062d0(9, this.f17612s.get(i9));
                }
                if ((this.f17603j & 512) == 512) {
                    codedOutputStream2.m24059a0(10, this.f17614u);
                }
                if ((this.f17603j & 256) == 256) {
                    codedOutputStream2.m24059a0(11, this.f17613t);
                }
                codedOutputStream2.m24067i0(this.f17602i);
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public C7824b mo20065d() {
                return m20109f0();
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public C7824b mo20063b() {
                return m20110g0(this);
            }

            @Override // p437s7.MessageLiteOrBuilder2
            public final boolean isInitialized() {
                byte b9 = this.f17615v;
                if (b9 == 1) {
                    return true;
                }
                if (b9 == 0) {
                    return false;
                }
                if (m20133T() && !m20120F().isInitialized()) {
                    this.f17615v = (byte) 0;
                    return false;
                }
                for (int i9 = 0; i9 < m20123I(); i9++) {
                    if (!m20122H(i9).isInitialized()) {
                        this.f17615v = (byte) 0;
                        return false;
                    }
                }
                this.f17615v = (byte) 1;
                return true;
            }

            public c(GeneratedMessageLite2.b bVar) {
                super(bVar);
                this.f17615v = (byte) -1;
                this.f17616w = -1;
                this.f17602i = bVar.m24126k();
            }

            public c(boolean z9) {
                this.f17615v = (byte) -1;
                this.f17616w = -1;
                this.f17602i = ByteString4.f20256e;
            }

            public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                this.f17615v = (byte) -1;
                this.f17616w = -1;
                m20143e0();
                ByteString4.b bVarM23941r = ByteString4.m23941r();
                CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
                boolean z9 = false;
                char c9 = 0;
                while (!z9) {
                    try {
                        try {
                            try {
                                int iM23975K = codedInputStream2.m23975K();
                                switch (iM23975K) {
                                    case 0:
                                        break;
                                    case 8:
                                        int iM23994n = codedInputStream2.m23994n();
                                        EnumC7825c enumC7825cValueOf = EnumC7825c.valueOf(iM23994n);
                                        if (enumC7825cValueOf == null) {
                                            codedOutputStream2M24015J.m24073o0(iM23975K);
                                            codedOutputStream2M24015J.m24073o0(iM23994n);
                                        } else {
                                            this.f17603j |= 1;
                                            this.f17604k = enumC7825cValueOf;
                                            continue;
                                        }
                                        break;
                                    case 16:
                                        this.f17603j |= 2;
                                        this.f17605l = codedInputStream2.m23972H();
                                        continue;
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                        this.f17603j |= 4;
                                        this.f17606m = codedInputStream2.m23997q();
                                        continue;
                                    case 33:
                                        this.f17603j |= 8;
                                        this.f17607n = codedInputStream2.m23993m();
                                        continue;
                                    case 40:
                                        this.f17603j |= 16;
                                        this.f17608o = codedInputStream2.m23999s();
                                        continue;
                                    case 48:
                                        this.f17603j |= 32;
                                        this.f17609p = codedInputStream2.m23999s();
                                        continue;
                                    case SyslogConstants.LOG_NEWS /* 56 */:
                                        this.f17603j |= 64;
                                        this.f17610q = codedInputStream2.m23999s();
                                        continue;
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                        c cVarMo20063b = (this.f17603j & 128) == 128 ? this.f17611r.mo20063b() : null;
                                        C6528b c6528b = (C6528b) codedInputStream2.m24001u(C6528b.f17582p, extensionRegistryLite2);
                                        this.f17611r = c6528b;
                                        if (cVarMo20063b != null) {
                                            cVarMo20063b.mo20094l(c6528b);
                                            this.f17611r = cVarMo20063b.m20172p();
                                        }
                                        this.f17603j |= 128;
                                        continue;
                                    case 74:
                                        if ((c9 & 256) != 256) {
                                            this.f17612s = new ArrayList();
                                            c9 = 256;
                                        }
                                        this.f17612s.add((c) codedInputStream2.m24001u(f17601y, extensionRegistryLite2));
                                        continue;
                                    case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                        this.f17603j |= 512;
                                        this.f17614u = codedInputStream2.m23999s();
                                        continue;
                                    case SyslogConstants.LOG_FTP /* 88 */:
                                        this.f17603j |= 256;
                                        this.f17613t = codedInputStream2.m23999s();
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
                            }
                        } catch (IOException e10) {
                            throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                        }
                    } catch (Throwable th) {
                        if ((c9 & 256) == 256) {
                            this.f17612s = Collections.unmodifiableList(this.f17612s);
                        }
                        try {
                            codedOutputStream2M24015J.m24042I();
                        } catch (IOException unused) {
                        } finally {
                            this.f17602i = bVarM23941r.m23960u();
                        }
                        mo24124l();
                        throw th;
                    }
                }
                if ((c9 & 256) == 256) {
                    this.f17612s = Collections.unmodifiableList(this.f17612s);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused2) {
                } finally {
                    this.f17602i = bVarM23941r.m23960u();
                }
                mo24124l();
            }

            /* JADX INFO: renamed from: l7.b$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public static final class C7824b extends GeneratedMessageLite2.b<c, C7824b> implements MessageLiteOrBuilder2 {

                /* JADX INFO: renamed from: i */
                public int f17617i;

                /* JADX INFO: renamed from: k */
                public long f17619k;

                /* JADX INFO: renamed from: l */
                public float f17620l;

                /* JADX INFO: renamed from: m */
                public double f17621m;

                /* JADX INFO: renamed from: n */
                public int f17622n;

                /* JADX INFO: renamed from: o */
                public int f17623o;

                /* JADX INFO: renamed from: p */
                public int f17624p;

                /* JADX INFO: renamed from: s */
                public int f17627s;

                /* JADX INFO: renamed from: t */
                public int f17628t;

                /* JADX INFO: renamed from: j */
                public EnumC7825c f17618j = EnumC7825c.BYTE;

                /* JADX INFO: renamed from: q */
                public C6528b f17625q = C6528b.m20058z();

                /* JADX INFO: renamed from: r */
                public List<c> f17626r = Collections.emptyList();

                public C7824b() {
                    m20149t();
                }

                /* JADX INFO: renamed from: r */
                public static C7824b m20148r() {
                    return new C7824b();
                }

                /* JADX INFO: renamed from: A */
                public C7824b m20150A(int i9) {
                    this.f17617i |= 64;
                    this.f17624p = i9;
                    return this;
                }

                /* JADX INFO: renamed from: B */
                public C7824b m20151B(int i9) {
                    this.f17617i |= 1024;
                    this.f17628t = i9;
                    return this;
                }

                /* JADX INFO: renamed from: C */
                public C7824b m20152C(float f9) {
                    this.f17617i |= 4;
                    this.f17620l = f9;
                    return this;
                }

                /* JADX INFO: renamed from: D */
                public C7824b m20153D(long j9) {
                    this.f17617i |= 2;
                    this.f17619k = j9;
                    return this;
                }

                /* JADX INFO: renamed from: E */
                public C7824b m20154E(int i9) {
                    this.f17617i |= 16;
                    this.f17622n = i9;
                    return this;
                }

                /* JADX INFO: renamed from: F */
                public C7824b m20155F(EnumC7825c enumC7825c) {
                    enumC7825c.getClass();
                    this.f17617i |= 1;
                    this.f17618j = enumC7825c;
                    return this;
                }

                @Override // p437s7.MessageLite2.a
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarM20157p = m20157p();
                    if (cVarM20157p.isInitialized()) {
                        return cVarM20157p;
                    }
                    throw AbstractMessageLite2.a.m23919i(cVarM20157p);
                }

                /* JADX INFO: renamed from: p */
                public c m20157p() {
                    c cVar = new c(this);
                    int i9 = this.f17617i;
                    int i10 = (i9 & 1) != 1 ? 0 : 1;
                    cVar.f17604k = this.f17618j;
                    if ((i9 & 2) == 2) {
                        i10 |= 2;
                    }
                    cVar.f17605l = this.f17619k;
                    if ((i9 & 4) == 4) {
                        i10 |= 4;
                    }
                    cVar.f17606m = this.f17620l;
                    if ((i9 & 8) == 8) {
                        i10 |= 8;
                    }
                    cVar.f17607n = this.f17621m;
                    if ((i9 & 16) == 16) {
                        i10 |= 16;
                    }
                    cVar.f17608o = this.f17622n;
                    if ((i9 & 32) == 32) {
                        i10 |= 32;
                    }
                    cVar.f17609p = this.f17623o;
                    if ((i9 & 64) == 64) {
                        i10 |= 64;
                    }
                    cVar.f17610q = this.f17624p;
                    if ((i9 & 128) == 128) {
                        i10 |= 128;
                    }
                    cVar.f17611r = this.f17625q;
                    if ((this.f17617i & 256) == 256) {
                        this.f17626r = Collections.unmodifiableList(this.f17626r);
                        this.f17617i &= -257;
                    }
                    cVar.f17612s = this.f17626r;
                    if ((i9 & 512) == 512) {
                        i10 |= 256;
                    }
                    cVar.f17613t = this.f17627s;
                    if ((i9 & 1024) == 1024) {
                        i10 |= 512;
                    }
                    cVar.f17614u = this.f17628t;
                    cVar.f17603j = i10;
                    return cVar;
                }

                @Override // p437s7.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
                public C7824b mo20091g() {
                    return m20148r().mo20094l(m20157p());
                }

                /* JADX INFO: renamed from: s */
                public final void m20159s() {
                    if ((this.f17617i & 256) != 256) {
                        this.f17626r = new ArrayList(this.f17626r);
                        this.f17617i |= 256;
                    }
                }

                /* JADX INFO: renamed from: u */
                public C7824b m20160u(C6528b c6528b) {
                    if ((this.f17617i & 128) != 128 || this.f17625q == C6528b.m20058z()) {
                        this.f17625q = c6528b;
                    } else {
                        this.f17625q = C6528b.m20052E(this.f17625q).mo20094l(c6528b).m20172p();
                    }
                    this.f17617i |= 128;
                    return this;
                }

                @Override // p437s7.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public C7824b mo20094l(c cVar) {
                    if (cVar == c.m20108L()) {
                        return this;
                    }
                    if (cVar.m20142d0()) {
                        m20155F(cVar.m20132S());
                    }
                    if (cVar.m20140b0()) {
                        m20153D(cVar.m20130Q());
                    }
                    if (cVar.m20139a0()) {
                        m20152C(cVar.m20129P());
                    }
                    if (cVar.m20136X()) {
                        m20165z(cVar.m20126M());
                    }
                    if (cVar.m20141c0()) {
                        m20154E(cVar.m20131R());
                    }
                    if (cVar.m20135V()) {
                        m20164y(cVar.m20125K());
                    }
                    if (cVar.m20137Y()) {
                        m20150A(cVar.m20127N());
                    }
                    if (cVar.m20133T()) {
                        m20160u(cVar.m20120F());
                    }
                    if (!cVar.f17612s.isEmpty()) {
                        if (this.f17626r.isEmpty()) {
                            this.f17626r = cVar.f17612s;
                            this.f17617i &= -257;
                        } else {
                            m20159s();
                            this.f17626r.addAll(cVar.f17612s);
                        }
                    }
                    if (cVar.m20134U()) {
                        m20163x(cVar.m20121G());
                    }
                    if (cVar.m20138Z()) {
                        m20151B(cVar.m20128O());
                    }
                    m24127m(m24126k().m23943b(cVar.f17602i));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p437s7.AbstractMessageLite2.a
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public C7824b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVarMo20071b = c.f17601y.mo20071b(codedInputStream2, extensionRegistryLite2);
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

                /* JADX INFO: renamed from: x */
                public C7824b m20163x(int i9) {
                    this.f17617i |= 512;
                    this.f17627s = i9;
                    return this;
                }

                /* JADX INFO: renamed from: y */
                public C7824b m20164y(int i9) {
                    this.f17617i |= 32;
                    this.f17623o = i9;
                    return this;
                }

                /* JADX INFO: renamed from: z */
                public C7824b m20165z(double d9) {
                    this.f17617i |= 8;
                    this.f17621m = d9;
                    return this;
                }

                /* JADX INFO: renamed from: t */
                private void m20149t() {
                }
            }
        }

        public b(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f17595m = (byte) -1;
            this.f17596n = -1;
            this.f17591i = bVar.m24126k();
        }

        public b(boolean z9) {
            this.f17595m = (byte) -1;
            this.f17596n = -1;
            this.f17591i = ByteString4.f20256e;
        }

        public b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f17595m = (byte) -1;
            this.f17596n = -1;
            m20073A();
            ByteString4.b bVarM23941r = ByteString4.m23941r();
            CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        int iM23975K = codedInputStream2.m23975K();
                        if (iM23975K != 0) {
                            if (iM23975K == 8) {
                                this.f17592j |= 1;
                                this.f17593k = codedInputStream2.m23999s();
                            } else if (iM23975K != 18) {
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                }
                            } else {
                                c.C7824b c7824bMo20063b = (this.f17592j & 2) == 2 ? this.f17594l.mo20063b() : null;
                                c cVar = (c) codedInputStream2.m24001u(c.f17601y, extensionRegistryLite2);
                                this.f17594l = cVar;
                                if (c7824bMo20063b != null) {
                                    c7824bMo20063b.mo20094l(cVar);
                                    this.f17594l = c7824bMo20063b.m20157p();
                                }
                                this.f17592j |= 2;
                            }
                        }
                        z9 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStream2M24015J.m24042I();
                        } catch (IOException unused) {
                        } finally {
                            this.f17591i = bVarM23941r.m23960u();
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
                this.f17591i = bVarM23941r.m23960u();
            }
            mo24124l();
        }

        /* JADX INFO: renamed from: l7.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class C7823b extends GeneratedMessageLite2.b<b, C7823b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f17597i;

            /* JADX INFO: renamed from: j */
            public int f17598j;

            /* JADX INFO: renamed from: k */
            public c f17599k = c.m20108L();

            public C7823b() {
                m20098s();
            }

            /* JADX INFO: renamed from: r */
            public static C7823b m20089r() {
                return new C7823b();
            }

            @Override // p437s7.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM20096p = m20096p();
                if (bVarM20096p.isInitialized()) {
                    return bVarM20096p;
                }
                throw AbstractMessageLite2.a.m23919i(bVarM20096p);
            }

            /* JADX INFO: renamed from: p */
            public b m20096p() {
                b bVar = new b(this);
                int i9 = this.f17597i;
                int i10 = (i9 & 1) != 1 ? 0 : 1;
                bVar.f17593k = this.f17598j;
                if ((i9 & 2) == 2) {
                    i10 |= 2;
                }
                bVar.f17594l = this.f17599k;
                bVar.f17592j = i10;
                return bVar;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public C7823b mo20091g() {
                return m20089r().mo20094l(m20096p());
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C7823b mo20094l(b bVar) {
                if (bVar == b.m20080v()) {
                    return this;
                }
                if (bVar.m20085y()) {
                    m20102w(bVar.m20083w());
                }
                if (bVar.m20086z()) {
                    m20101v(bVar.m20084x());
                }
                m24127m(m24126k().m23943b(bVar.f17591i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p437s7.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C7823b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarMo20071b = b.f17590p.mo20071b(codedInputStream2, extensionRegistryLite2);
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
            public C7823b m20101v(c cVar) {
                if ((this.f17597i & 2) != 2 || this.f17599k == c.m20108L()) {
                    this.f17599k = cVar;
                } else {
                    this.f17599k = c.m20110g0(this.f17599k).mo20094l(cVar).m20157p();
                }
                this.f17597i |= 2;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C7823b m20102w(int i9) {
                this.f17597i |= 1;
                this.f17598j = i9;
                return this;
            }

            /* JADX INFO: renamed from: s */
            public final void m20098s() {
            }
        }
    }

    static {
        C6528b c6528b = new C6528b(true);
        f17581o = c6528b;
        c6528b.m20050C();
    }

    /* JADX INFO: renamed from: C */
    private void m20050C() {
        this.f17585k = 0;
        this.f17586l = Collections.emptyList();
    }

    /* JADX INFO: renamed from: D */
    public static c m20051D() {
        return c.m20169r();
    }

    /* JADX INFO: renamed from: E */
    public static c m20052E(C6528b c6528b) {
        return m20051D().mo20094l(c6528b);
    }

    /* JADX INFO: renamed from: z */
    public static C6528b m20058z() {
        return f17581o;
    }

    /* JADX INFO: renamed from: A */
    public int m20059A() {
        return this.f17585k;
    }

    /* JADX INFO: renamed from: B */
    public boolean m20060B() {
        return (this.f17584j & 1) == 1;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public c mo20065d() {
        return m20051D();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public c mo20063b() {
        return m20052E(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17588n;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17584j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17585k) : 0;
        for (int i10 = 0; i10 < this.f17586l.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(2, this.f17586l.get(i10));
        }
        int size = iM24030o + this.f17583i.size();
        this.f17588n = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6528b> mo20066e() {
        return f17582p;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        if ((this.f17584j & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f17585k);
        }
        for (int i9 = 0; i9 < this.f17586l.size(); i9++) {
            codedOutputStream2.m24062d0(2, this.f17586l.get(i9));
        }
        codedOutputStream2.m24067i0(this.f17583i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17587m;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m20060B()) {
            this.f17587m = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20069x(); i9++) {
            if (!m20068w(i9).isInitialized()) {
                this.f17587m = (byte) 0;
                return false;
            }
        }
        this.f17587m = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: w */
    public b m20068w(int i9) {
        return this.f17586l.get(i9);
    }

    /* JADX INFO: renamed from: x */
    public int m20069x() {
        return this.f17586l.size();
    }

    /* JADX INFO: renamed from: y */
    public List<b> m20070y() {
        return this.f17586l;
    }

    public C6528b(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f17587m = (byte) -1;
        this.f17588n = -1;
        this.f17583i = bVar.m24126k();
    }

    public C6528b(boolean z9) {
        this.f17587m = (byte) -1;
        this.f17588n = -1;
        this.f17583i = ByteString4.f20256e;
    }

    public C6528b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17587m = (byte) -1;
        this.f17588n = -1;
        m20050C();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        char c9 = 0;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 8) {
                            this.f17584j |= 1;
                            this.f17585k = codedInputStream2.m23999s();
                        } else if (iM23975K != 18) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            if ((c9 & 2) != 2) {
                                this.f17586l = new ArrayList();
                                c9 = 2;
                            }
                            this.f17586l.add((b) codedInputStream2.m24001u(b.f17590p, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((c9 & 2) == 2) {
                        this.f17586l = Collections.unmodifiableList(this.f17586l);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17583i = bVarM23941r.m23960u();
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
        if ((c9 & 2) == 2) {
            this.f17586l = Collections.unmodifiableList(this.f17586l);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17583i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.b$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends GeneratedMessageLite2.b<C6528b, c> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f17629i;

        /* JADX INFO: renamed from: j */
        public int f17630j;

        /* JADX INFO: renamed from: k */
        public List<b> f17631k = Collections.emptyList();

        public c() {
            m20170t();
        }

        /* JADX INFO: renamed from: r */
        public static c m20169r() {
            return new c();
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6528b build() {
            C6528b c6528bM20172p = m20172p();
            if (c6528bM20172p.isInitialized()) {
                return c6528bM20172p;
            }
            throw AbstractMessageLite2.a.m23919i(c6528bM20172p);
        }

        /* JADX INFO: renamed from: p */
        public C6528b m20172p() {
            C6528b c6528b = new C6528b(this);
            int i9 = (this.f17629i & 1) != 1 ? 0 : 1;
            c6528b.f17585k = this.f17630j;
            if ((this.f17629i & 2) == 2) {
                this.f17631k = Collections.unmodifiableList(this.f17631k);
                this.f17629i &= -3;
            }
            c6528b.f17586l = this.f17631k;
            c6528b.f17584j = i9;
            return c6528b;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public c mo20091g() {
            return m20169r().mo20094l(m20172p());
        }

        /* JADX INFO: renamed from: s */
        public final void m20174s() {
            if ((this.f17629i & 2) != 2) {
                this.f17631k = new ArrayList(this.f17631k);
                this.f17629i |= 2;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c mo20094l(C6528b c6528b) {
            if (c6528b == C6528b.m20058z()) {
                return this;
            }
            if (c6528b.m20060B()) {
                m20177w(c6528b.m20059A());
            }
            if (!c6528b.f17586l.isEmpty()) {
                if (this.f17631k.isEmpty()) {
                    this.f17631k = c6528b.f17586l;
                    this.f17629i &= -3;
                } else {
                    m20174s();
                    this.f17631k.addAll(c6528b.f17586l);
                }
            }
            m24127m(m24126k().m23943b(c6528b.f17583i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public c mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6528b c6528b = null;
            try {
                try {
                    C6528b c6528bMo20071b = C6528b.f17582p.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6528bMo20071b != null) {
                        mo20094l(c6528bMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6528b c6528b2 = (C6528b) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6528b = c6528b2;
                        if (c6528b != null) {
                            mo20094l(c6528b);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6528b != null) {
                    mo20094l(c6528b);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: w */
        public c m20177w(int i9) {
            this.f17629i |= 1;
            this.f17630j = i9;
            return this;
        }

        /* JADX INFO: renamed from: t */
        private void m20170t() {
        }
    }
}
