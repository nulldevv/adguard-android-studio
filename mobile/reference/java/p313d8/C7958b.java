package p313d8;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.net.SyslogConstants;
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

/* JADX INFO: renamed from: d8.b */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7958b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: o */
    public static final C7958b f26792o;

    /* JADX INFO: renamed from: p */
    public static InterfaceC9292s<C7958b> f26793p = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f26794i;

    /* JADX INFO: renamed from: j */
    public int f26795j;

    /* JADX INFO: renamed from: k */
    public int f26796k;

    /* JADX INFO: renamed from: l */
    public List<b> f26797l;

    /* JADX INFO: renamed from: m */
    public byte f26798m;

    /* JADX INFO: renamed from: n */
    public int f26799n;

    /* JADX INFO: renamed from: d8.b$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7958b> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7958b mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7958b(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: d8.b$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final b f26800o;

        /* JADX INFO: renamed from: p */
        public static InterfaceC9292s<b> f26801p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f26802i;

        /* JADX INFO: renamed from: j */
        public int f26803j;

        /* JADX INFO: renamed from: k */
        public int f26804k;

        /* JADX INFO: renamed from: l */
        public c f26805l;

        /* JADX INFO: renamed from: m */
        public byte f26806m;

        /* JADX INFO: renamed from: n */
        public int f26807n;

        /* JADX INFO: renamed from: d8.b$b$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a extends AbstractParser2<b> {
            @Override // p390k8.InterfaceC9292s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new b(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            b bVar = new b(true);
            f26800o = bVar;
            bVar.m26460A();
        }

        /* JADX INFO: renamed from: A */
        private void m26460A() {
            this.f26804k = 0;
            this.f26805l = c.m26495L();
        }

        /* JADX INFO: renamed from: B */
        public static C11557b m26461B() {
            return C11557b.m26476r();
        }

        /* JADX INFO: renamed from: C */
        public static C11557b m26462C(b bVar) {
            return m26461B().mo26481l(bVar);
        }

        /* JADX INFO: renamed from: v */
        public static b m26467v() {
            return f26800o;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C11557b mo26452d() {
            return m26461B();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C11557b mo26450b() {
            return m26462C(this);
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo26451c() {
            int i10 = this.f26807n;
            if (i10 != -1) {
                return i10;
            }
            int iM33970o = (this.f26803j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f26804k) : 0;
            if ((this.f26803j & 2) == 2) {
                iM33970o += CodedOutputStream2.m33974s(2, this.f26805l);
            }
            int size = iM33970o + this.f26802i.size();
            this.f26807n = size;
            return size;
        }

        @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
        /* JADX INFO: renamed from: e */
        public InterfaceC9292s<b> mo26453e() {
            return f26801p;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo26451c();
            if ((this.f26803j & 1) == 1) {
                codedOutputStream2.m33999a0(1, this.f26804k);
            }
            if ((this.f26803j & 2) == 2) {
                codedOutputStream2.m34002d0(2, this.f26805l);
            }
            codedOutputStream2.m34007i0(this.f26802i);
        }

        @Override // p390k8.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b10 = this.f26806m;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!m26472y()) {
                this.f26806m = (byte) 0;
                return false;
            }
            if (!m26473z()) {
                this.f26806m = (byte) 0;
                return false;
            }
            if (m26471x().isInitialized()) {
                this.f26806m = (byte) 1;
                return true;
            }
            this.f26806m = (byte) 0;
            return false;
        }

        /* JADX INFO: renamed from: w */
        public int m26470w() {
            return this.f26804k;
        }

        /* JADX INFO: renamed from: x */
        public c m26471x() {
            return this.f26805l;
        }

        /* JADX INFO: renamed from: y */
        public boolean m26472y() {
            return (this.f26803j & 1) == 1;
        }

        /* JADX INFO: renamed from: z */
        public boolean m26473z() {
            return (this.f26803j & 2) == 2;
        }

        /* JADX INFO: renamed from: d8.b$b$c */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: x */
            public static final c f26811x;

            /* JADX INFO: renamed from: y */
            public static InterfaceC9292s<c> f26812y = new a();

            /* JADX INFO: renamed from: i */
            public final ByteString4 f26813i;

            /* JADX INFO: renamed from: j */
            public int f26814j;

            /* JADX INFO: renamed from: k */
            public EnumC11559c f26815k;

            /* JADX INFO: renamed from: l */
            public long f26816l;

            /* JADX INFO: renamed from: m */
            public float f26817m;

            /* JADX INFO: renamed from: n */
            public double f26818n;

            /* JADX INFO: renamed from: o */
            public int f26819o;

            /* JADX INFO: renamed from: p */
            public int f26820p;

            /* JADX INFO: renamed from: q */
            public int f26821q;

            /* JADX INFO: renamed from: r */
            public C7958b f26822r;

            /* JADX INFO: renamed from: s */
            public List<c> f26823s;

            /* JADX INFO: renamed from: t */
            public int f26824t;

            /* JADX INFO: renamed from: u */
            public int f26825u;

            /* JADX INFO: renamed from: v */
            public byte f26826v;

            /* JADX INFO: renamed from: w */
            public int f26827w;

            /* JADX INFO: renamed from: d8.b$b$c$a */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public static class a extends AbstractParser2<c> {
                @Override // p390k8.InterfaceC9292s
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public c mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                    return new c(codedInputStream2, extensionRegistryLite2);
                }
            }

            /* JADX INFO: renamed from: d8.b$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public enum EnumC11559c implements Internal3.a {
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

                private static Internal3.b<EnumC11559c> internalValueMap = new a();
                private final int value;

                /* JADX INFO: renamed from: d8.b$b$c$c$a */
                /* JADX INFO: compiled from: ProtoBuf.java */
                public static class a implements Internal3.b<EnumC11559c> {
                    @Override // p390k8.Internal3.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC11559c mo26553a(int i10) {
                        return EnumC11559c.valueOf(i10);
                    }
                }

                EnumC11559c(int i10, int i11) {
                    this.value = i11;
                }

                @Override // p390k8.Internal3.a
                public final int getNumber() {
                    return this.value;
                }

                public static EnumC11559c valueOf(int i10) {
                    switch (i10) {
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
                f26811x = cVar;
                cVar.m26530e0();
            }

            /* JADX INFO: renamed from: L */
            public static c m26495L() {
                return f26811x;
            }

            /* JADX INFO: renamed from: f0 */
            public static C11558b m26496f0() {
                return C11558b.m26535r();
            }

            /* JADX INFO: renamed from: g0 */
            public static C11558b m26497g0(c cVar) {
                return m26496f0().mo26481l(cVar);
            }

            /* JADX INFO: renamed from: F */
            public C7958b m26507F() {
                return this.f26822r;
            }

            /* JADX INFO: renamed from: G */
            public int m26508G() {
                return this.f26824t;
            }

            /* JADX INFO: renamed from: H */
            public c m26509H(int i10) {
                return this.f26823s.get(i10);
            }

            /* JADX INFO: renamed from: I */
            public int m26510I() {
                return this.f26823s.size();
            }

            /* JADX INFO: renamed from: J */
            public List<c> m26511J() {
                return this.f26823s;
            }

            /* JADX INFO: renamed from: K */
            public int m26512K() {
                return this.f26820p;
            }

            /* JADX INFO: renamed from: M */
            public double m26513M() {
                return this.f26818n;
            }

            /* JADX INFO: renamed from: N */
            public int m26514N() {
                return this.f26821q;
            }

            /* JADX INFO: renamed from: O */
            public int m26515O() {
                return this.f26825u;
            }

            /* JADX INFO: renamed from: P */
            public float m26516P() {
                return this.f26817m;
            }

            /* JADX INFO: renamed from: Q */
            public long m26517Q() {
                return this.f26816l;
            }

            /* JADX INFO: renamed from: R */
            public int m26518R() {
                return this.f26819o;
            }

            /* JADX INFO: renamed from: S */
            public EnumC11559c m26519S() {
                return this.f26815k;
            }

            /* JADX INFO: renamed from: T */
            public boolean m26520T() {
                return (this.f26814j & 128) == 128;
            }

            /* JADX INFO: renamed from: U */
            public boolean m26521U() {
                return (this.f26814j & 256) == 256;
            }

            /* JADX INFO: renamed from: V */
            public boolean m26522V() {
                return (this.f26814j & 32) == 32;
            }

            /* JADX INFO: renamed from: W */
            public boolean m26523W() {
                return (this.f26814j & 8) == 8;
            }

            /* JADX INFO: renamed from: Y */
            public boolean m26524Y() {
                return (this.f26814j & 64) == 64;
            }

            /* JADX INFO: renamed from: Z */
            public boolean m26525Z() {
                return (this.f26814j & 512) == 512;
            }

            /* JADX INFO: renamed from: a0 */
            public boolean m26526a0() {
                return (this.f26814j & 4) == 4;
            }

            /* JADX INFO: renamed from: b0 */
            public boolean m26527b0() {
                return (this.f26814j & 2) == 2;
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: c */
            public int mo26451c() {
                int i10 = this.f26827w;
                if (i10 != -1) {
                    return i10;
                }
                int iM33963h = (this.f26814j & 1) == 1 ? CodedOutputStream2.m33963h(1, this.f26815k.getNumber()) : 0;
                if ((this.f26814j & 2) == 2) {
                    iM33963h += CodedOutputStream2.m33947A(2, this.f26816l);
                }
                if ((this.f26814j & 4) == 4) {
                    iM33963h += CodedOutputStream2.m33967l(3, this.f26817m);
                }
                if ((this.f26814j & 8) == 8) {
                    iM33963h += CodedOutputStream2.m33961f(4, this.f26818n);
                }
                if ((this.f26814j & 16) == 16) {
                    iM33963h += CodedOutputStream2.m33970o(5, this.f26819o);
                }
                if ((this.f26814j & 32) == 32) {
                    iM33963h += CodedOutputStream2.m33970o(6, this.f26820p);
                }
                if ((this.f26814j & 64) == 64) {
                    iM33963h += CodedOutputStream2.m33970o(7, this.f26821q);
                }
                if ((this.f26814j & 128) == 128) {
                    iM33963h += CodedOutputStream2.m33974s(8, this.f26822r);
                }
                for (int i11 = 0; i11 < this.f26823s.size(); i11++) {
                    iM33963h += CodedOutputStream2.m33974s(9, this.f26823s.get(i11));
                }
                if ((this.f26814j & 512) == 512) {
                    iM33963h += CodedOutputStream2.m33970o(10, this.f26825u);
                }
                if ((this.f26814j & 256) == 256) {
                    iM33963h += CodedOutputStream2.m33970o(11, this.f26824t);
                }
                int size = iM33963h + this.f26813i.size();
                this.f26827w = size;
                return size;
            }

            /* JADX INFO: renamed from: c0 */
            public boolean m26528c0() {
                return (this.f26814j & 16) == 16;
            }

            /* JADX INFO: renamed from: d0 */
            public boolean m26529d0() {
                return (this.f26814j & 1) == 1;
            }

            @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
            /* JADX INFO: renamed from: e */
            public InterfaceC9292s<c> mo26453e() {
                return f26812y;
            }

            /* JADX INFO: renamed from: e0 */
            public final void m26530e0() {
                this.f26815k = EnumC11559c.BYTE;
                this.f26816l = 0L;
                this.f26817m = 0.0f;
                this.f26818n = 0.0d;
                this.f26819o = 0;
                this.f26820p = 0;
                this.f26821q = 0;
                this.f26822r = C7958b.m26445z();
                this.f26823s = Collections.emptyList();
                this.f26824t = 0;
                this.f26825u = 0;
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: f */
            public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
                mo26451c();
                if ((this.f26814j & 1) == 1) {
                    codedOutputStream2.m33991S(1, this.f26815k.getNumber());
                }
                if ((this.f26814j & 2) == 2) {
                    codedOutputStream2.m34018t0(2, this.f26816l);
                }
                if ((this.f26814j & 4) == 4) {
                    codedOutputStream2.m33995W(3, this.f26817m);
                }
                if ((this.f26814j & 8) == 8) {
                    codedOutputStream2.m33989Q(4, this.f26818n);
                }
                if ((this.f26814j & 16) == 16) {
                    codedOutputStream2.m33999a0(5, this.f26819o);
                }
                if ((this.f26814j & 32) == 32) {
                    codedOutputStream2.m33999a0(6, this.f26820p);
                }
                if ((this.f26814j & 64) == 64) {
                    codedOutputStream2.m33999a0(7, this.f26821q);
                }
                if ((this.f26814j & 128) == 128) {
                    codedOutputStream2.m34002d0(8, this.f26822r);
                }
                for (int i10 = 0; i10 < this.f26823s.size(); i10++) {
                    codedOutputStream2.m34002d0(9, this.f26823s.get(i10));
                }
                if ((this.f26814j & 512) == 512) {
                    codedOutputStream2.m33999a0(10, this.f26825u);
                }
                if ((this.f26814j & 256) == 256) {
                    codedOutputStream2.m33999a0(11, this.f26824t);
                }
                codedOutputStream2.m34007i0(this.f26813i);
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public C11558b mo26452d() {
                return m26496f0();
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public C11558b mo26450b() {
                return m26497g0(this);
            }

            @Override // p390k8.MessageLiteOrBuilder2
            public final boolean isInitialized() {
                byte b10 = this.f26826v;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (m26520T() && !m26507F().isInitialized()) {
                    this.f26826v = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < m26510I(); i10++) {
                    if (!m26509H(i10).isInitialized()) {
                        this.f26826v = (byte) 0;
                        return false;
                    }
                }
                this.f26826v = (byte) 1;
                return true;
            }

            public c(GeneratedMessageLite2.b bVar) {
                super(bVar);
                this.f26826v = (byte) -1;
                this.f26827w = -1;
                this.f26813i = bVar.m34066k();
            }

            public c(boolean z9) {
                this.f26826v = (byte) -1;
                this.f26827w = -1;
                this.f26813i = ByteString4.f36577e;
            }

            public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                this.f26826v = (byte) -1;
                this.f26827w = -1;
                m26530e0();
                ByteString4.b bVarM33881r = ByteString4.m33881r();
                CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
                boolean z9 = false;
                char c10 = 0;
                while (!z9) {
                    try {
                        try {
                            int iM33915K = codedInputStream2.m33915K();
                            switch (iM33915K) {
                                case 0:
                                    break;
                                case 8:
                                    int iM33934n = codedInputStream2.m33934n();
                                    EnumC11559c enumC11559cValueOf = EnumC11559c.valueOf(iM33934n);
                                    if (enumC11559cValueOf == null) {
                                        codedOutputStream2M33955J.m34013o0(iM33915K);
                                        codedOutputStream2M33955J.m34013o0(iM33934n);
                                    } else {
                                        this.f26814j |= 1;
                                        this.f26815k = enumC11559cValueOf;
                                        continue;
                                    }
                                    break;
                                case 16:
                                    this.f26814j |= 2;
                                    this.f26816l = codedInputStream2.m33912H();
                                    continue;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                    this.f26814j |= 4;
                                    this.f26817m = codedInputStream2.m33937q();
                                    continue;
                                case 33:
                                    this.f26814j |= 8;
                                    this.f26818n = codedInputStream2.m33933m();
                                    continue;
                                case 40:
                                    this.f26814j |= 16;
                                    this.f26819o = codedInputStream2.m33939s();
                                    continue;
                                case 48:
                                    this.f26814j |= 32;
                                    this.f26820p = codedInputStream2.m33939s();
                                    continue;
                                case SyslogConstants.LOG_NEWS /* 56 */:
                                    this.f26814j |= 64;
                                    this.f26821q = codedInputStream2.m33939s();
                                    continue;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                    c cVarMo26450b = (this.f26814j & 128) == 128 ? this.f26822r.mo26450b() : null;
                                    C7958b c7958b = (C7958b) codedInputStream2.m33941u(C7958b.f26793p, extensionRegistryLite2);
                                    this.f26822r = c7958b;
                                    if (cVarMo26450b != null) {
                                        cVarMo26450b.mo26481l(c7958b);
                                        this.f26822r = cVarMo26450b.m26559p();
                                    }
                                    this.f26814j |= 128;
                                    continue;
                                case 74:
                                    if ((c10 & 256) != 256) {
                                        this.f26823s = new ArrayList();
                                        c10 = 256;
                                    }
                                    this.f26823s.add((c) codedInputStream2.m33941u(f26812y, extensionRegistryLite2));
                                    continue;
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                    this.f26814j |= 512;
                                    this.f26825u = codedInputStream2.m33939s();
                                    continue;
                                case SyslogConstants.LOG_FTP /* 88 */:
                                    this.f26814j |= 256;
                                    this.f26824t = codedInputStream2.m33939s();
                                    continue;
                                default:
                                    if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                        break;
                                    }
                                    break;
                            }
                            z9 = true;
                        } catch (Throwable th) {
                            if ((c10 & 256) == 256) {
                                this.f26823s = Collections.unmodifiableList(this.f26823s);
                            }
                            try {
                                codedOutputStream2M33955J.m33982I();
                            } catch (IOException unused) {
                            } finally {
                                this.f26813i = bVarM33881r.m33900v();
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
                if ((c10 & 256) == 256) {
                    this.f26823s = Collections.unmodifiableList(this.f26823s);
                }
                try {
                    codedOutputStream2M33955J.m33982I();
                } catch (IOException unused2) {
                } finally {
                    this.f26813i = bVarM33881r.m33900v();
                }
                mo34064l();
            }

            /* JADX INFO: renamed from: d8.b$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProtoBuf.java */
            public static final class C11558b extends GeneratedMessageLite2.b<c, C11558b> implements MessageLiteOrBuilder2 {

                /* JADX INFO: renamed from: i */
                public int f26828i;

                /* JADX INFO: renamed from: k */
                public long f26830k;

                /* JADX INFO: renamed from: l */
                public float f26831l;

                /* JADX INFO: renamed from: m */
                public double f26832m;

                /* JADX INFO: renamed from: n */
                public int f26833n;

                /* JADX INFO: renamed from: o */
                public int f26834o;

                /* JADX INFO: renamed from: p */
                public int f26835p;

                /* JADX INFO: renamed from: s */
                public int f26838s;

                /* JADX INFO: renamed from: t */
                public int f26839t;

                /* JADX INFO: renamed from: j */
                public EnumC11559c f26829j = EnumC11559c.BYTE;

                /* JADX INFO: renamed from: q */
                public C7958b f26836q = C7958b.m26445z();

                /* JADX INFO: renamed from: r */
                public List<c> f26837r = Collections.emptyList();

                public C11558b() {
                    m26536t();
                }

                /* JADX INFO: renamed from: r */
                public static C11558b m26535r() {
                    return new C11558b();
                }

                /* JADX INFO: renamed from: A */
                public C11558b m26537A(int i10) {
                    this.f26828i |= 64;
                    this.f26835p = i10;
                    return this;
                }

                /* JADX INFO: renamed from: B */
                public C11558b m26538B(int i10) {
                    this.f26828i |= 1024;
                    this.f26839t = i10;
                    return this;
                }

                /* JADX INFO: renamed from: C */
                public C11558b m26539C(float f10) {
                    this.f26828i |= 4;
                    this.f26831l = f10;
                    return this;
                }

                /* JADX INFO: renamed from: D */
                public C11558b m26540D(long j10) {
                    this.f26828i |= 2;
                    this.f26830k = j10;
                    return this;
                }

                /* JADX INFO: renamed from: E */
                public C11558b m26541E(int i10) {
                    this.f26828i |= 16;
                    this.f26833n = i10;
                    return this;
                }

                /* JADX INFO: renamed from: F */
                public C11558b m26542F(EnumC11559c enumC11559c) {
                    enumC11559c.getClass();
                    this.f26828i |= 1;
                    this.f26829j = enumC11559c;
                    return this;
                }

                @Override // p390k8.MessageLite2.a
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarM26544p = m26544p();
                    if (cVarM26544p.isInitialized()) {
                        return cVarM26544p;
                    }
                    throw AbstractMessageLite2.a.m33859i(cVarM26544p);
                }

                /* JADX INFO: renamed from: p */
                public c m26544p() {
                    c cVar = new c(this);
                    int i10 = this.f26828i;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f26815k = this.f26829j;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f26816l = this.f26830k;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f26817m = this.f26831l;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f26818n = this.f26832m;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f26819o = this.f26833n;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f26820p = this.f26834o;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f26821q = this.f26835p;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    cVar.f26822r = this.f26836q;
                    if ((this.f26828i & 256) == 256) {
                        this.f26837r = Collections.unmodifiableList(this.f26837r);
                        this.f26828i &= -257;
                    }
                    cVar.f26823s = this.f26837r;
                    if ((i10 & 512) == 512) {
                        i11 |= 256;
                    }
                    cVar.f26824t = this.f26838s;
                    if ((i10 & 1024) == 1024) {
                        i11 |= 512;
                    }
                    cVar.f26825u = this.f26839t;
                    cVar.f26814j = i11;
                    return cVar;
                }

                @Override // p390k8.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
                public C11558b mo26478g() {
                    return m26535r().mo26481l(m26544p());
                }

                /* JADX INFO: renamed from: s */
                public final void m26546s() {
                    if ((this.f26828i & 256) != 256) {
                        this.f26837r = new ArrayList(this.f26837r);
                        this.f26828i |= 256;
                    }
                }

                /* JADX INFO: renamed from: u */
                public C11558b m26547u(C7958b c7958b) {
                    if ((this.f26828i & 128) != 128 || this.f26836q == C7958b.m26445z()) {
                        this.f26836q = c7958b;
                    } else {
                        this.f26836q = C7958b.m26439E(this.f26836q).mo26481l(c7958b).m26559p();
                    }
                    this.f26828i |= 128;
                    return this;
                }

                @Override // p390k8.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public C11558b mo26481l(c cVar) {
                    if (cVar == c.m26495L()) {
                        return this;
                    }
                    if (cVar.m26529d0()) {
                        m26542F(cVar.m26519S());
                    }
                    if (cVar.m26527b0()) {
                        m26540D(cVar.m26517Q());
                    }
                    if (cVar.m26526a0()) {
                        m26539C(cVar.m26516P());
                    }
                    if (cVar.m26523W()) {
                        m26552z(cVar.m26513M());
                    }
                    if (cVar.m26528c0()) {
                        m26541E(cVar.m26518R());
                    }
                    if (cVar.m26522V()) {
                        m26551y(cVar.m26512K());
                    }
                    if (cVar.m26524Y()) {
                        m26537A(cVar.m26514N());
                    }
                    if (cVar.m26520T()) {
                        m26547u(cVar.m26507F());
                    }
                    if (!cVar.f26823s.isEmpty()) {
                        if (this.f26837r.isEmpty()) {
                            this.f26837r = cVar.f26823s;
                            this.f26828i &= -257;
                        } else {
                            m26546s();
                            this.f26837r.addAll(cVar.f26823s);
                        }
                    }
                    if (cVar.m26521U()) {
                        m26550x(cVar.m26508G());
                    }
                    if (cVar.m26525Z()) {
                        m26538B(cVar.m26515O());
                    }
                    m34067m(m34066k().m33883b(cVar.f26813i));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p390k8.AbstractMessageLite2.a
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public C11558b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVarMo26458d = c.f26812y.mo26458d(codedInputStream2, extensionRegistryLite2);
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

                /* JADX INFO: renamed from: x */
                public C11558b m26550x(int i10) {
                    this.f26828i |= 512;
                    this.f26838s = i10;
                    return this;
                }

                /* JADX INFO: renamed from: y */
                public C11558b m26551y(int i10) {
                    this.f26828i |= 32;
                    this.f26834o = i10;
                    return this;
                }

                /* JADX INFO: renamed from: z */
                public C11558b m26552z(double d10) {
                    this.f26828i |= 8;
                    this.f26832m = d10;
                    return this;
                }

                /* JADX INFO: renamed from: t */
                private void m26536t() {
                }
            }
        }

        public b(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f26806m = (byte) -1;
            this.f26807n = -1;
            this.f26802i = bVar.m34066k();
        }

        public b(boolean z9) {
            this.f26806m = (byte) -1;
            this.f26807n = -1;
            this.f26802i = ByteString4.f36577e;
        }

        public b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f26806m = (byte) -1;
            this.f26807n = -1;
            m26460A();
            ByteString4.b bVarM33881r = ByteString4.m33881r();
            CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        int iM33915K = codedInputStream2.m33915K();
                        if (iM33915K != 0) {
                            if (iM33915K == 8) {
                                this.f26803j |= 1;
                                this.f26804k = codedInputStream2.m33939s();
                            } else if (iM33915K != 18) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                c.C11558b c11558bMo26450b = (this.f26803j & 2) == 2 ? this.f26805l.mo26450b() : null;
                                c cVar = (c) codedInputStream2.m33941u(c.f26812y, extensionRegistryLite2);
                                this.f26805l = cVar;
                                if (c11558bMo26450b != null) {
                                    c11558bMo26450b.mo26481l(cVar);
                                    this.f26805l = c11558bMo26450b.m26544p();
                                }
                                this.f26803j |= 2;
                            }
                        }
                        z9 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStream2M33955J.m33982I();
                        } catch (IOException unused) {
                        } finally {
                            this.f26802i = bVarM33881r.m33900v();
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
            try {
                codedOutputStream2M33955J.m33982I();
            } catch (IOException unused2) {
            } finally {
                this.f26802i = bVarM33881r.m33900v();
            }
            mo34064l();
        }

        /* JADX INFO: renamed from: d8.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class C11557b extends GeneratedMessageLite2.b<b, C11557b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f26808i;

            /* JADX INFO: renamed from: j */
            public int f26809j;

            /* JADX INFO: renamed from: k */
            public c f26810k = c.m26495L();

            public C11557b() {
                m26485s();
            }

            /* JADX INFO: renamed from: r */
            public static C11557b m26476r() {
                return new C11557b();
            }

            @Override // p390k8.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM26483p = m26483p();
                if (bVarM26483p.isInitialized()) {
                    return bVarM26483p;
                }
                throw AbstractMessageLite2.a.m33859i(bVarM26483p);
            }

            /* JADX INFO: renamed from: p */
            public b m26483p() {
                b bVar = new b(this);
                int i10 = this.f26808i;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f26804k = this.f26809j;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f26805l = this.f26810k;
                bVar.f26803j = i11;
                return bVar;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public C11557b mo26478g() {
                return m26476r().mo26481l(m26483p());
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C11557b mo26481l(b bVar) {
                if (bVar == b.m26467v()) {
                    return this;
                }
                if (bVar.m26472y()) {
                    m26489w(bVar.m26470w());
                }
                if (bVar.m26473z()) {
                    m26488v(bVar.m26471x());
                }
                m34067m(m34066k().m33883b(bVar.f26802i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p390k8.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C11557b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarMo26458d = b.f26801p.mo26458d(codedInputStream2, extensionRegistryLite2);
                        if (bVarMo26458d != null) {
                            mo26481l(bVarMo26458d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e10) {
                        b bVar2 = (b) e10.m34101a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar2;
                            if (bVar != null) {
                                mo26481l(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        mo26481l(bVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: v */
            public C11557b m26488v(c cVar) {
                if ((this.f26808i & 2) != 2 || this.f26810k == c.m26495L()) {
                    this.f26810k = cVar;
                } else {
                    this.f26810k = c.m26497g0(this.f26810k).mo26481l(cVar).m26544p();
                }
                this.f26808i |= 2;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C11557b m26489w(int i10) {
                this.f26808i |= 1;
                this.f26809j = i10;
                return this;
            }

            /* JADX INFO: renamed from: s */
            public final void m26485s() {
            }
        }
    }

    static {
        C7958b c7958b = new C7958b(true);
        f26792o = c7958b;
        c7958b.m26437C();
    }

    /* JADX INFO: renamed from: C */
    private void m26437C() {
        this.f26796k = 0;
        this.f26797l = Collections.emptyList();
    }

    /* JADX INFO: renamed from: D */
    public static c m26438D() {
        return c.m26556r();
    }

    /* JADX INFO: renamed from: E */
    public static c m26439E(C7958b c7958b) {
        return m26438D().mo26481l(c7958b);
    }

    /* JADX INFO: renamed from: z */
    public static C7958b m26445z() {
        return f26792o;
    }

    /* JADX INFO: renamed from: A */
    public int m26446A() {
        return this.f26796k;
    }

    /* JADX INFO: renamed from: B */
    public boolean m26447B() {
        return (this.f26795j & 1) == 1;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public c mo26452d() {
        return m26438D();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public c mo26450b() {
        return m26439E(this);
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26799n;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f26795j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f26796k) : 0;
        for (int i11 = 0; i11 < this.f26797l.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(2, this.f26797l.get(i11));
        }
        int size = iM33970o + this.f26794i.size();
        this.f26799n = size;
        return size;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7958b> mo26453e() {
        return f26793p;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        if ((this.f26795j & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f26796k);
        }
        for (int i10 = 0; i10 < this.f26797l.size(); i10++) {
            codedOutputStream2.m34002d0(2, this.f26797l.get(i10));
        }
        codedOutputStream2.m34007i0(this.f26794i);
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26798m;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m26447B()) {
            this.f26798m = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m26456x(); i10++) {
            if (!m26455w(i10).isInitialized()) {
                this.f26798m = (byte) 0;
                return false;
            }
        }
        this.f26798m = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: w */
    public b m26455w(int i10) {
        return this.f26797l.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public int m26456x() {
        return this.f26797l.size();
    }

    /* JADX INFO: renamed from: y */
    public List<b> m26457y() {
        return this.f26797l;
    }

    public C7958b(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f26798m = (byte) -1;
        this.f26799n = -1;
        this.f26794i = bVar.m34066k();
    }

    public C7958b(boolean z9) {
        this.f26798m = (byte) -1;
        this.f26799n = -1;
        this.f26794i = ByteString4.f36577e;
    }

    public C7958b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f26798m = (byte) -1;
        this.f26799n = -1;
        m26437C();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        char c10 = 0;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    if (iM33915K != 0) {
                        if (iM33915K == 8) {
                            this.f26795j |= 1;
                            this.f26796k = codedInputStream2.m33939s();
                        } else if (iM33915K != 18) {
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                            }
                        } else {
                            if ((c10 & 2) != 2) {
                                this.f26797l = new ArrayList();
                                c10 = 2;
                            }
                            this.f26797l.add((b) codedInputStream2.m33941u(b.f26801p, extensionRegistryLite2));
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f26797l = Collections.unmodifiableList(this.f26797l);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f26794i = bVarM33881r.m33900v();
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
        if ((c10 & 2) == 2) {
            this.f26797l = Collections.unmodifiableList(this.f26797l);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26794i = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.b$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends GeneratedMessageLite2.b<C7958b, c> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f26840i;

        /* JADX INFO: renamed from: j */
        public int f26841j;

        /* JADX INFO: renamed from: k */
        public List<b> f26842k = Collections.emptyList();

        public c() {
            m26557t();
        }

        /* JADX INFO: renamed from: r */
        public static c m26556r() {
            return new c();
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C7958b build() {
            C7958b c7958bM26559p = m26559p();
            if (c7958bM26559p.isInitialized()) {
                return c7958bM26559p;
            }
            throw AbstractMessageLite2.a.m33859i(c7958bM26559p);
        }

        /* JADX INFO: renamed from: p */
        public C7958b m26559p() {
            C7958b c7958b = new C7958b(this);
            int i10 = (this.f26840i & 1) != 1 ? 0 : 1;
            c7958b.f26796k = this.f26841j;
            if ((this.f26840i & 2) == 2) {
                this.f26842k = Collections.unmodifiableList(this.f26842k);
                this.f26840i &= -3;
            }
            c7958b.f26797l = this.f26842k;
            c7958b.f26795j = i10;
            return c7958b;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public c mo26478g() {
            return m26556r().mo26481l(m26559p());
        }

        /* JADX INFO: renamed from: s */
        public final void m26561s() {
            if ((this.f26840i & 2) != 2) {
                this.f26842k = new ArrayList(this.f26842k);
                this.f26840i |= 2;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c mo26481l(C7958b c7958b) {
            if (c7958b == C7958b.m26445z()) {
                return this;
            }
            if (c7958b.m26447B()) {
                m26564w(c7958b.m26446A());
            }
            if (!c7958b.f26797l.isEmpty()) {
                if (this.f26842k.isEmpty()) {
                    this.f26842k = c7958b.f26797l;
                    this.f26840i &= -3;
                } else {
                    m26561s();
                    this.f26842k.addAll(c7958b.f26797l);
                }
            }
            m34067m(m34066k().m33883b(c7958b.f26794i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public c mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7958b c7958b = null;
            try {
                try {
                    C7958b c7958bMo26458d = C7958b.f26793p.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7958bMo26458d != null) {
                        mo26481l(c7958bMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7958b c7958b2 = (C7958b) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7958b = c7958b2;
                        if (c7958b != null) {
                            mo26481l(c7958b);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7958b != null) {
                    mo26481l(c7958b);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: w */
        public c m26564w(int i10) {
            this.f26840i |= 1;
            this.f26841j = i10;
            return this;
        }

        /* JADX INFO: renamed from: t */
        private void m26557t() {
        }
    }
}
