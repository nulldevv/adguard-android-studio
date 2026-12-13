package p346g8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p313d8.C7958b;
import p313d8.C7959c;
import p313d8.C7960d;
import p313d8.C7965i;
import p313d8.C7968l;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7975s;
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
import p390k8.WireFormat2;

/* JADX INFO: renamed from: g8.a, reason: use source file name */
/* JADX INFO: compiled from: JvmProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmProtoBuf {

    /* JADX INFO: renamed from: a */
    public static final GeneratedMessageLite2.f<C7960d, c> f32432a;

    /* JADX INFO: renamed from: b */
    public static final GeneratedMessageLite2.f<C7965i, c> f32433b;

    /* JADX INFO: renamed from: c */
    public static final GeneratedMessageLite2.f<C7965i, Integer> f32434c;

    /* JADX INFO: renamed from: d */
    public static final GeneratedMessageLite2.f<C7970n, d> f32435d;

    /* JADX INFO: renamed from: e */
    public static final GeneratedMessageLite2.f<C7970n, Integer> f32436e;

    /* JADX INFO: renamed from: f */
    public static final GeneratedMessageLite2.f<C7973q, List<C7958b>> f32437f;

    /* JADX INFO: renamed from: g */
    public static final GeneratedMessageLite2.f<C7973q, Boolean> f32438g;

    /* JADX INFO: renamed from: h */
    public static final GeneratedMessageLite2.f<C7975s, List<C7958b>> f32439h;

    /* JADX INFO: renamed from: i */
    public static final GeneratedMessageLite2.f<C7959c, Integer> f32440i;

    /* JADX INFO: renamed from: j */
    public static final GeneratedMessageLite2.f<C7959c, List<C7970n>> f32441j;

    /* JADX INFO: renamed from: k */
    public static final GeneratedMessageLite2.f<C7959c, Integer> f32442k;

    /* JADX INFO: renamed from: l */
    public static final GeneratedMessageLite2.f<C7959c, Integer> f32443l;

    /* JADX INFO: renamed from: m */
    public static final GeneratedMessageLite2.f<C7968l, Integer> f32444m;

    /* JADX INFO: renamed from: n */
    public static final GeneratedMessageLite2.f<C7968l, List<C7970n>> f32445n;

    /* JADX INFO: renamed from: g8.a$e */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class e extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final e f32485o;

        /* JADX INFO: renamed from: p */
        public static InterfaceC9292s<e> f32486p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f32487i;

        /* JADX INFO: renamed from: j */
        public List<c> f32488j;

        /* JADX INFO: renamed from: k */
        public List<Integer> f32489k;

        /* JADX INFO: renamed from: l */
        public int f32490l;

        /* JADX INFO: renamed from: m */
        public byte f32491m;

        /* JADX INFO: renamed from: n */
        public int f32492n;

        /* JADX INFO: renamed from: g8.a$e$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<e> {
            @Override // p390k8.InterfaceC9292s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public e mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new e(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            e eVar = new e(true);
            f32485o = eVar;
            eVar.m29286z();
        }

        /* JADX INFO: renamed from: A */
        public static b m29277A() {
            return b.m29293r();
        }

        /* JADX INFO: renamed from: B */
        public static b m29278B(e eVar) {
            return m29277A().mo26481l(eVar);
        }

        /* JADX INFO: renamed from: D */
        public static e m29279D(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
            return f32486p.mo33861b(inputStream, extensionRegistryLite2);
        }

        /* JADX INFO: renamed from: w */
        public static e m29285w() {
            return f32485o;
        }

        /* JADX INFO: renamed from: z */
        private void m29286z() {
            this.f32488j = Collections.emptyList();
            this.f32489k = Collections.emptyList();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo26452d() {
            return m29277A();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo26450b() {
            return m29278B(this);
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo26451c() {
            int i10 = this.f32492n;
            if (i10 != -1) {
                return i10;
            }
            int iM33974s = 0;
            for (int i11 = 0; i11 < this.f32488j.size(); i11++) {
                iM33974s += CodedOutputStream2.m33974s(1, this.f32488j.get(i11));
            }
            int iM33971p = 0;
            for (int i12 = 0; i12 < this.f32489k.size(); i12++) {
                iM33971p += CodedOutputStream2.m33971p(this.f32489k.get(i12).intValue());
            }
            int iM33971p2 = iM33974s + iM33971p;
            if (!m29289x().isEmpty()) {
                iM33971p2 = iM33971p2 + 1 + CodedOutputStream2.m33971p(iM33971p);
            }
            this.f32490l = iM33971p;
            int size = iM33971p2 + this.f32487i.size();
            this.f32492n = size;
            return size;
        }

        @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
        /* JADX INFO: renamed from: e */
        public InterfaceC9292s<e> mo26453e() {
            return f32486p;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo26451c();
            for (int i10 = 0; i10 < this.f32488j.size(); i10++) {
                codedOutputStream2.m34002d0(1, this.f32488j.get(i10));
            }
            if (m29289x().size() > 0) {
                codedOutputStream2.m34013o0(42);
                codedOutputStream2.m34013o0(this.f32490l);
            }
            for (int i11 = 0; i11 < this.f32489k.size(); i11++) {
                codedOutputStream2.m34000b0(this.f32489k.get(i11).intValue());
            }
            codedOutputStream2.m34007i0(this.f32487i);
        }

        @Override // p390k8.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b10 = this.f32491m;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32491m = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: x */
        public List<Integer> m29289x() {
            return this.f32489k;
        }

        /* JADX INFO: renamed from: y */
        public List<c> m29290y() {
            return this.f32488j;
        }

        /* JADX INFO: renamed from: g8.a$e$c */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: u */
            public static final c f32496u;

            /* JADX INFO: renamed from: v */
            public static InterfaceC9292s<c> f32497v = new a();

            /* JADX INFO: renamed from: i */
            public final ByteString4 f32498i;

            /* JADX INFO: renamed from: j */
            public int f32499j;

            /* JADX INFO: renamed from: k */
            public int f32500k;

            /* JADX INFO: renamed from: l */
            public int f32501l;

            /* JADX INFO: renamed from: m */
            public Object f32502m;

            /* JADX INFO: renamed from: n */
            public EnumC11591c f32503n;

            /* JADX INFO: renamed from: o */
            public List<Integer> f32504o;

            /* JADX INFO: renamed from: p */
            public int f32505p;

            /* JADX INFO: renamed from: q */
            public List<Integer> f32506q;

            /* JADX INFO: renamed from: r */
            public int f32507r;

            /* JADX INFO: renamed from: s */
            public byte f32508s;

            /* JADX INFO: renamed from: t */
            public int f32509t;

            /* JADX INFO: renamed from: g8.a$e$c$a */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public static class a extends AbstractParser2<c> {
                @Override // p390k8.InterfaceC9292s
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public c mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                    return new c(codedInputStream2, extensionRegistryLite2);
                }
            }

            /* JADX INFO: renamed from: g8.a$e$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public enum EnumC11591c implements Internal3.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);

                private static Internal3.b<EnumC11591c> internalValueMap = new a();
                private final int value;

                /* JADX INFO: renamed from: g8.a$e$c$c$a */
                /* JADX INFO: compiled from: JvmProtoBuf.java */
                public static class a implements Internal3.b<EnumC11591c> {
                    @Override // p390k8.Internal3.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC11591c mo26553a(int i10) {
                        return EnumC11591c.valueOf(i10);
                    }
                }

                EnumC11591c(int i10, int i11) {
                    this.value = i11;
                }

                @Override // p390k8.Internal3.a
                public final int getNumber() {
                    return this.value;
                }

                public static EnumC11591c valueOf(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }
            }

            static {
                c cVar = new c(true);
                f32496u = cVar;
                cVar.m29305Q();
            }

            /* JADX INFO: renamed from: C */
            public static c m29304C() {
                return f32496u;
            }

            /* JADX INFO: renamed from: Q */
            private void m29305Q() {
                this.f32500k = 1;
                this.f32501l = 0;
                this.f32502m = "";
                this.f32503n = EnumC11591c.NONE;
                this.f32504o = Collections.emptyList();
                this.f32506q = Collections.emptyList();
            }

            /* JADX INFO: renamed from: R */
            public static b m29306R() {
                return b.m29334r();
            }

            /* JADX INFO: renamed from: S */
            public static b m29307S(c cVar) {
                return m29306R().mo26481l(cVar);
            }

            /* JADX INFO: renamed from: D */
            public EnumC11591c m29317D() {
                return this.f32503n;
            }

            /* JADX INFO: renamed from: E */
            public int m29318E() {
                return this.f32501l;
            }

            /* JADX INFO: renamed from: F */
            public int m29319F() {
                return this.f32500k;
            }

            /* JADX INFO: renamed from: G */
            public int m29320G() {
                return this.f32506q.size();
            }

            /* JADX INFO: renamed from: H */
            public List<Integer> m29321H() {
                return this.f32506q;
            }

            /* JADX INFO: renamed from: I */
            public String m29322I() {
                Object obj = this.f32502m;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString4 byteString4 = (ByteString4) obj;
                String strM33894y = byteString4.m33894y();
                if (byteString4.mo33887m()) {
                    this.f32502m = strM33894y;
                }
                return strM33894y;
            }

            /* JADX INFO: renamed from: J */
            public ByteString4 m29323J() {
                Object obj = this.f32502m;
                if (!(obj instanceof String)) {
                    return (ByteString4) obj;
                }
                ByteString4 byteString4M33880g = ByteString4.m33880g((String) obj);
                this.f32502m = byteString4M33880g;
                return byteString4M33880g;
            }

            /* JADX INFO: renamed from: K */
            public int m29324K() {
                return this.f32504o.size();
            }

            /* JADX INFO: renamed from: L */
            public List<Integer> m29325L() {
                return this.f32504o;
            }

            /* JADX INFO: renamed from: M */
            public boolean m29326M() {
                return (this.f32499j & 8) == 8;
            }

            /* JADX INFO: renamed from: N */
            public boolean m29327N() {
                return (this.f32499j & 2) == 2;
            }

            /* JADX INFO: renamed from: O */
            public boolean m29328O() {
                return (this.f32499j & 1) == 1;
            }

            /* JADX INFO: renamed from: P */
            public boolean m29329P() {
                return (this.f32499j & 4) == 4;
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public b mo26452d() {
                return m29306R();
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo26450b() {
                return m29307S(this);
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: c */
            public int mo26451c() {
                int i10 = this.f32509t;
                if (i10 != -1) {
                    return i10;
                }
                int iM33970o = (this.f32499j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f32500k) : 0;
                if ((this.f32499j & 2) == 2) {
                    iM33970o += CodedOutputStream2.m33970o(2, this.f32501l);
                }
                if ((this.f32499j & 8) == 8) {
                    iM33970o += CodedOutputStream2.m33963h(3, this.f32503n.getNumber());
                }
                int iM33971p = 0;
                for (int i11 = 0; i11 < this.f32504o.size(); i11++) {
                    iM33971p += CodedOutputStream2.m33971p(this.f32504o.get(i11).intValue());
                }
                int iM33971p2 = iM33970o + iM33971p;
                if (!m29325L().isEmpty()) {
                    iM33971p2 = iM33971p2 + 1 + CodedOutputStream2.m33971p(iM33971p);
                }
                this.f32505p = iM33971p;
                int iM33971p3 = 0;
                for (int i12 = 0; i12 < this.f32506q.size(); i12++) {
                    iM33971p3 += CodedOutputStream2.m33971p(this.f32506q.get(i12).intValue());
                }
                int iM33959d = iM33971p2 + iM33971p3;
                if (!m29321H().isEmpty()) {
                    iM33959d = iM33959d + 1 + CodedOutputStream2.m33971p(iM33971p3);
                }
                this.f32507r = iM33971p3;
                if ((this.f32499j & 4) == 4) {
                    iM33959d += CodedOutputStream2.m33959d(6, m29323J());
                }
                int size = iM33959d + this.f32498i.size();
                this.f32509t = size;
                return size;
            }

            @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
            /* JADX INFO: renamed from: e */
            public InterfaceC9292s<c> mo26453e() {
                return f32497v;
            }

            @Override // p390k8.MessageLite2
            /* JADX INFO: renamed from: f */
            public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
                mo26451c();
                if ((this.f32499j & 1) == 1) {
                    codedOutputStream2.m33999a0(1, this.f32500k);
                }
                if ((this.f32499j & 2) == 2) {
                    codedOutputStream2.m33999a0(2, this.f32501l);
                }
                if ((this.f32499j & 8) == 8) {
                    codedOutputStream2.m33991S(3, this.f32503n.getNumber());
                }
                if (m29325L().size() > 0) {
                    codedOutputStream2.m34013o0(34);
                    codedOutputStream2.m34013o0(this.f32505p);
                }
                for (int i10 = 0; i10 < this.f32504o.size(); i10++) {
                    codedOutputStream2.m34000b0(this.f32504o.get(i10).intValue());
                }
                if (m29321H().size() > 0) {
                    codedOutputStream2.m34013o0(42);
                    codedOutputStream2.m34013o0(this.f32507r);
                }
                for (int i11 = 0; i11 < this.f32506q.size(); i11++) {
                    codedOutputStream2.m34000b0(this.f32506q.get(i11).intValue());
                }
                if ((this.f32499j & 4) == 4) {
                    codedOutputStream2.m33987O(6, m29323J());
                }
                codedOutputStream2.m34007i0(this.f32498i);
            }

            @Override // p390k8.MessageLiteOrBuilder2
            public final boolean isInitialized() {
                byte b10 = this.f32508s;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f32508s = (byte) 1;
                return true;
            }

            public c(GeneratedMessageLite2.b bVar) {
                super(bVar);
                this.f32505p = -1;
                this.f32507r = -1;
                this.f32508s = (byte) -1;
                this.f32509t = -1;
                this.f32498i = bVar.m34066k();
            }

            public c(boolean z9) {
                this.f32505p = -1;
                this.f32507r = -1;
                this.f32508s = (byte) -1;
                this.f32509t = -1;
                this.f32498i = ByteString4.f36577e;
            }

            public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                this.f32505p = -1;
                this.f32507r = -1;
                this.f32508s = (byte) -1;
                this.f32509t = -1;
                m29305Q();
                ByteString4.b bVarM33881r = ByteString4.m33881r();
                CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
                boolean z9 = false;
                int i10 = 0;
                while (!z9) {
                    try {
                        try {
                            int iM33915K = codedInputStream2.m33915K();
                            if (iM33915K != 0) {
                                if (iM33915K == 8) {
                                    this.f32499j |= 1;
                                    this.f32500k = codedInputStream2.m33939s();
                                } else if (iM33915K == 16) {
                                    this.f32499j |= 2;
                                    this.f32501l = codedInputStream2.m33939s();
                                } else if (iM33915K == 24) {
                                    int iM33934n = codedInputStream2.m33934n();
                                    EnumC11591c enumC11591cValueOf = EnumC11591c.valueOf(iM33934n);
                                    if (enumC11591cValueOf == null) {
                                        codedOutputStream2M33955J.m34013o0(iM33915K);
                                        codedOutputStream2M33955J.m34013o0(iM33934n);
                                    } else {
                                        this.f32499j |= 8;
                                        this.f32503n = enumC11591cValueOf;
                                    }
                                } else if (iM33915K == 32) {
                                    if ((i10 & 16) != 16) {
                                        this.f32504o = new ArrayList();
                                        i10 |= 16;
                                    }
                                    this.f32504o.add(Integer.valueOf(codedInputStream2.m33939s()));
                                } else if (iM33915K == 34) {
                                    int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                                    if ((i10 & 16) != 16 && codedInputStream2.m33927e() > 0) {
                                        this.f32504o = new ArrayList();
                                        i10 |= 16;
                                    }
                                    while (codedInputStream2.m33927e() > 0) {
                                        this.f32504o.add(Integer.valueOf(codedInputStream2.m33939s()));
                                    }
                                    codedInputStream2.m33929i(iM33930j);
                                } else if (iM33915K == 40) {
                                    if ((i10 & 32) != 32) {
                                        this.f32506q = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f32506q.add(Integer.valueOf(codedInputStream2.m33939s()));
                                } else if (iM33915K == 42) {
                                    int iM33930j2 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                                    if ((i10 & 32) != 32 && codedInputStream2.m33927e() > 0) {
                                        this.f32506q = new ArrayList();
                                        i10 |= 32;
                                    }
                                    while (codedInputStream2.m33927e() > 0) {
                                        this.f32506q.add(Integer.valueOf(codedInputStream2.m33939s()));
                                    }
                                    codedInputStream2.m33929i(iM33930j2);
                                } else if (iM33915K != 50) {
                                    if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                    }
                                } else {
                                    ByteString4 byteString4M33932l = codedInputStream2.m33932l();
                                    this.f32499j |= 4;
                                    this.f32502m = byteString4M33932l;
                                }
                            }
                            z9 = true;
                        } catch (Throwable th) {
                            if ((i10 & 16) == 16) {
                                this.f32504o = Collections.unmodifiableList(this.f32504o);
                            }
                            if ((i10 & 32) == 32) {
                                this.f32506q = Collections.unmodifiableList(this.f32506q);
                            }
                            try {
                                codedOutputStream2M33955J.m33982I();
                            } catch (IOException unused) {
                            } finally {
                                this.f32498i = bVarM33881r.m33900v();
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
                if ((i10 & 16) == 16) {
                    this.f32504o = Collections.unmodifiableList(this.f32504o);
                }
                if ((i10 & 32) == 32) {
                    this.f32506q = Collections.unmodifiableList(this.f32506q);
                }
                try {
                    codedOutputStream2M33955J.m33982I();
                } catch (IOException unused2) {
                } finally {
                    this.f32498i = bVarM33881r.m33900v();
                }
                mo34064l();
            }

            /* JADX INFO: renamed from: g8.a$e$c$b */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public static final class b extends GeneratedMessageLite2.b<c, b> implements MessageLiteOrBuilder2 {

                /* JADX INFO: renamed from: i */
                public int f32510i;

                /* JADX INFO: renamed from: k */
                public int f32512k;

                /* JADX INFO: renamed from: j */
                public int f32511j = 1;

                /* JADX INFO: renamed from: l */
                public Object f32513l = "";

                /* JADX INFO: renamed from: m */
                public EnumC11591c f32514m = EnumC11591c.NONE;

                /* JADX INFO: renamed from: n */
                public List<Integer> f32515n = Collections.emptyList();

                /* JADX INFO: renamed from: o */
                public List<Integer> f32516o = Collections.emptyList();

                public b() {
                    m29335u();
                }

                /* JADX INFO: renamed from: r */
                public static b m29334r() {
                    return new b();
                }

                @Override // p390k8.MessageLite2.a
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarM29337p = m29337p();
                    if (cVarM29337p.isInitialized()) {
                        return cVarM29337p;
                    }
                    throw AbstractMessageLite2.a.m33859i(cVarM29337p);
                }

                /* JADX INFO: renamed from: p */
                public c m29337p() {
                    c cVar = new c(this);
                    int i10 = this.f32510i;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f32500k = this.f32511j;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f32501l = this.f32512k;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f32502m = this.f32513l;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f32503n = this.f32514m;
                    if ((this.f32510i & 16) == 16) {
                        this.f32515n = Collections.unmodifiableList(this.f32515n);
                        this.f32510i &= -17;
                    }
                    cVar.f32504o = this.f32515n;
                    if ((this.f32510i & 32) == 32) {
                        this.f32516o = Collections.unmodifiableList(this.f32516o);
                        this.f32510i &= -33;
                    }
                    cVar.f32506q = this.f32516o;
                    cVar.f32499j = i11;
                    return cVar;
                }

                @Override // p390k8.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
                public b mo26478g() {
                    return m29334r().mo26481l(m29337p());
                }

                /* JADX INFO: renamed from: s */
                public final void m29339s() {
                    if ((this.f32510i & 32) != 32) {
                        this.f32516o = new ArrayList(this.f32516o);
                        this.f32510i |= 32;
                    }
                }

                /* JADX INFO: renamed from: t */
                public final void m29340t() {
                    if ((this.f32510i & 16) != 16) {
                        this.f32515n = new ArrayList(this.f32515n);
                        this.f32510i |= 16;
                    }
                }

                @Override // p390k8.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public b mo26481l(c cVar) {
                    if (cVar == c.m29304C()) {
                        return this;
                    }
                    if (cVar.m29328O()) {
                        m29345z(cVar.m29319F());
                    }
                    if (cVar.m29327N()) {
                        m29344y(cVar.m29318E());
                    }
                    if (cVar.m29329P()) {
                        this.f32510i |= 4;
                        this.f32513l = cVar.f32502m;
                    }
                    if (cVar.m29326M()) {
                        m29343x(cVar.m29317D());
                    }
                    if (!cVar.f32504o.isEmpty()) {
                        if (this.f32515n.isEmpty()) {
                            this.f32515n = cVar.f32504o;
                            this.f32510i &= -17;
                        } else {
                            m29340t();
                            this.f32515n.addAll(cVar.f32504o);
                        }
                    }
                    if (!cVar.f32506q.isEmpty()) {
                        if (this.f32516o.isEmpty()) {
                            this.f32516o = cVar.f32506q;
                            this.f32510i &= -33;
                        } else {
                            m29339s();
                            this.f32516o.addAll(cVar.f32506q);
                        }
                    }
                    m34067m(m34066k().m33883b(cVar.f32498i));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p390k8.AbstractMessageLite2.a
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVarMo26458d = c.f32497v.mo26458d(codedInputStream2, extensionRegistryLite2);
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
                public b m29343x(EnumC11591c enumC11591c) {
                    enumC11591c.getClass();
                    this.f32510i |= 8;
                    this.f32514m = enumC11591c;
                    return this;
                }

                /* JADX INFO: renamed from: y */
                public b m29344y(int i10) {
                    this.f32510i |= 2;
                    this.f32512k = i10;
                    return this;
                }

                /* JADX INFO: renamed from: z */
                public b m29345z(int i10) {
                    this.f32510i |= 1;
                    this.f32511j = i10;
                    return this;
                }

                /* JADX INFO: renamed from: u */
                private void m29335u() {
                }
            }
        }

        public e(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f32490l = -1;
            this.f32491m = (byte) -1;
            this.f32492n = -1;
            this.f32487i = bVar.m34066k();
        }

        public e(boolean z9) {
            this.f32490l = -1;
            this.f32491m = (byte) -1;
            this.f32492n = -1;
            this.f32487i = ByteString4.f36577e;
        }

        public e(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f32490l = -1;
            this.f32491m = (byte) -1;
            this.f32492n = -1;
            m29286z();
            ByteString4.b bVarM33881r = ByteString4.m33881r();
            CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
            boolean z9 = false;
            int i10 = 0;
            while (!z9) {
                try {
                    try {
                        int iM33915K = codedInputStream2.m33915K();
                        if (iM33915K != 0) {
                            if (iM33915K == 10) {
                                if ((i10 & 1) != 1) {
                                    this.f32488j = new ArrayList();
                                    i10 |= 1;
                                }
                                this.f32488j.add((c) codedInputStream2.m33941u(c.f32497v, extensionRegistryLite2));
                            } else if (iM33915K == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f32489k = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f32489k.add(Integer.valueOf(codedInputStream2.m33939s()));
                            } else if (iM33915K != 42) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                                if ((i10 & 2) != 2 && codedInputStream2.m33927e() > 0) {
                                    this.f32489k = new ArrayList();
                                    i10 |= 2;
                                }
                                while (codedInputStream2.m33927e() > 0) {
                                    this.f32489k.add(Integer.valueOf(codedInputStream2.m33939s()));
                                }
                                codedInputStream2.m33929i(iM33930j);
                            }
                        }
                        z9 = true;
                    } catch (InvalidProtocolBufferException2 e10) {
                        throw e10.m34102i(this);
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException2(e11.getMessage()).m34102i(this);
                    }
                } catch (Throwable th) {
                    if ((i10 & 1) == 1) {
                        this.f32488j = Collections.unmodifiableList(this.f32488j);
                    }
                    if ((i10 & 2) == 2) {
                        this.f32489k = Collections.unmodifiableList(this.f32489k);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f32487i = bVarM33881r.m33900v();
                    }
                    mo34064l();
                    throw th;
                }
            }
            if ((i10 & 1) == 1) {
                this.f32488j = Collections.unmodifiableList(this.f32488j);
            }
            if ((i10 & 2) == 2) {
                this.f32489k = Collections.unmodifiableList(this.f32489k);
            }
            try {
                codedOutputStream2M33955J.m33982I();
            } catch (IOException unused2) {
            } finally {
                this.f32487i = bVarM33881r.m33900v();
            }
            mo34064l();
        }

        /* JADX INFO: renamed from: g8.a$e$b */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<e, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f32493i;

            /* JADX INFO: renamed from: j */
            public List<c> f32494j = Collections.emptyList();

            /* JADX INFO: renamed from: k */
            public List<Integer> f32495k = Collections.emptyList();

            public b() {
                m29294u();
            }

            /* JADX INFO: renamed from: r */
            public static b m29293r() {
                return new b();
            }

            @Override // p390k8.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public e build() {
                e eVarM29296p = m29296p();
                if (eVarM29296p.isInitialized()) {
                    return eVarM29296p;
                }
                throw AbstractMessageLite2.a.m33859i(eVarM29296p);
            }

            /* JADX INFO: renamed from: p */
            public e m29296p() {
                e eVar = new e(this);
                if ((this.f32493i & 1) == 1) {
                    this.f32494j = Collections.unmodifiableList(this.f32494j);
                    this.f32493i &= -2;
                }
                eVar.f32488j = this.f32494j;
                if ((this.f32493i & 2) == 2) {
                    this.f32495k = Collections.unmodifiableList(this.f32495k);
                    this.f32493i &= -3;
                }
                eVar.f32489k = this.f32495k;
                return eVar;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo26478g() {
                return m29293r().mo26481l(m29296p());
            }

            /* JADX INFO: renamed from: s */
            public final void m29298s() {
                if ((this.f32493i & 2) != 2) {
                    this.f32495k = new ArrayList(this.f32495k);
                    this.f32493i |= 2;
                }
            }

            /* JADX INFO: renamed from: t */
            public final void m29299t() {
                if ((this.f32493i & 1) != 1) {
                    this.f32494j = new ArrayList(this.f32494j);
                    this.f32493i |= 1;
                }
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b mo26481l(e eVar) {
                if (eVar == e.m29285w()) {
                    return this;
                }
                if (!eVar.f32488j.isEmpty()) {
                    if (this.f32494j.isEmpty()) {
                        this.f32494j = eVar.f32488j;
                        this.f32493i &= -2;
                    } else {
                        m29299t();
                        this.f32494j.addAll(eVar.f32488j);
                    }
                }
                if (!eVar.f32489k.isEmpty()) {
                    if (this.f32495k.isEmpty()) {
                        this.f32495k = eVar.f32489k;
                        this.f32493i &= -3;
                    } else {
                        m29298s();
                        this.f32495k.addAll(eVar.f32489k);
                    }
                }
                m34067m(m34066k().m33883b(eVar.f32487i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p390k8.AbstractMessageLite2.a
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                e eVar = null;
                try {
                    try {
                        e eVarMo26458d = e.f32486p.mo26458d(codedInputStream2, extensionRegistryLite2);
                        if (eVarMo26458d != null) {
                            mo26481l(eVarMo26458d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e10) {
                        e eVar2 = (e) e10.m34101a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            eVar = eVar2;
                            if (eVar != null) {
                                mo26481l(eVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (eVar != null) {
                        mo26481l(eVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: u */
            private void m29294u() {
            }
        }
    }

    static {
        C7960d c7960dM26710H = C7960d.m26710H();
        c cVarM29222v = c.m29222v();
        c cVarM29222v2 = c.m29222v();
        WireFormat2.b bVar = WireFormat2.b.MESSAGE;
        f32432a = GeneratedMessageLite2.m34062n(c7960dM26710H, cVarM29222v, cVarM29222v2, null, 100, bVar, c.class);
        f32433b = GeneratedMessageLite2.m34062n(C7965i.m26887b0(), c.m29222v(), c.m29222v(), null, 100, bVar, c.class);
        C7965i c7965iM26887b0 = C7965i.m26887b0();
        WireFormat2.b bVar2 = WireFormat2.b.INT32;
        f32434c = GeneratedMessageLite2.m34062n(c7965iM26887b0, 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f32435d = GeneratedMessageLite2.m34062n(C7970n.m27049Z(), d.m29250y(), d.m29250y(), null, 100, bVar, d.class);
        f32436e = GeneratedMessageLite2.m34062n(C7970n.m27049Z(), 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f32437f = GeneratedMessageLite2.m34061m(C7973q.m27194Y(), C7958b.m26445z(), null, 100, bVar, false, C7958b.class);
        f32438g = GeneratedMessageLite2.m34062n(C7973q.m27194Y(), Boolean.FALSE, null, null, TypedValues.TYPE_TARGET, WireFormat2.b.BOOL, Boolean.class);
        f32439h = GeneratedMessageLite2.m34061m(C7975s.m27352K(), C7958b.m26445z(), null, 100, bVar, false, C7958b.class);
        f32440i = GeneratedMessageLite2.m34062n(C7959c.m26611z0(), 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f32441j = GeneratedMessageLite2.m34061m(C7959c.m26611z0(), C7970n.m27049Z(), null, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, bVar, false, C7970n.class);
        f32442k = GeneratedMessageLite2.m34062n(C7959c.m26611z0(), 0, null, null, 103, bVar2, Integer.class);
        f32443l = GeneratedMessageLite2.m34062n(C7959c.m26611z0(), 0, null, null, 104, bVar2, Integer.class);
        f32444m = GeneratedMessageLite2.m34062n(C7968l.m26955K(), 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f32445n = GeneratedMessageLite2.m34061m(C7968l.m26955K(), C7970n.m27049Z(), null, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, bVar, false, C7970n.class);
    }

    /* JADX INFO: renamed from: a */
    public static void m29189a(ExtensionRegistryLite2 extensionRegistryLite2) {
        extensionRegistryLite2.m34027a(f32432a);
        extensionRegistryLite2.m34027a(f32433b);
        extensionRegistryLite2.m34027a(f32434c);
        extensionRegistryLite2.m34027a(f32435d);
        extensionRegistryLite2.m34027a(f32436e);
        extensionRegistryLite2.m34027a(f32437f);
        extensionRegistryLite2.m34027a(f32438g);
        extensionRegistryLite2.m34027a(f32439h);
        extensionRegistryLite2.m34027a(f32440i);
        extensionRegistryLite2.m34027a(f32441j);
        extensionRegistryLite2.m34027a(f32442k);
        extensionRegistryLite2.m34027a(f32443l);
        extensionRegistryLite2.m34027a(f32444m);
        extensionRegistryLite2.m34027a(f32445n);
    }

    /* JADX INFO: renamed from: g8.a$b */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final b f32446o;

        /* JADX INFO: renamed from: p */
        public static InterfaceC9292s<b> f32447p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f32448i;

        /* JADX INFO: renamed from: j */
        public int f32449j;

        /* JADX INFO: renamed from: k */
        public int f32450k;

        /* JADX INFO: renamed from: l */
        public int f32451l;

        /* JADX INFO: renamed from: m */
        public byte f32452m;

        /* JADX INFO: renamed from: n */
        public int f32453n;

        /* JADX INFO: renamed from: g8.a$b$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<b> {
            @Override // p390k8.InterfaceC9292s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new b(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            b bVar = new b(true);
            f32446o = bVar;
            bVar.m29190A();
        }

        /* JADX INFO: renamed from: A */
        private void m29190A() {
            this.f32450k = 0;
            this.f32451l = 0;
        }

        /* JADX INFO: renamed from: B */
        public static C11590b m29191B() {
            return C11590b.m29206r();
        }

        /* JADX INFO: renamed from: C */
        public static C11590b m29192C(b bVar) {
            return m29191B().mo26481l(bVar);
        }

        /* JADX INFO: renamed from: v */
        public static b m29197v() {
            return f32446o;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C11590b mo26452d() {
            return m29191B();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C11590b mo26450b() {
            return m29192C(this);
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo26451c() {
            int i10 = this.f32453n;
            if (i10 != -1) {
                return i10;
            }
            int iM33970o = (this.f32449j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f32450k) : 0;
            if ((this.f32449j & 2) == 2) {
                iM33970o += CodedOutputStream2.m33970o(2, this.f32451l);
            }
            int size = iM33970o + this.f32448i.size();
            this.f32453n = size;
            return size;
        }

        @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
        /* JADX INFO: renamed from: e */
        public InterfaceC9292s<b> mo26453e() {
            return f32447p;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo26451c();
            if ((this.f32449j & 1) == 1) {
                codedOutputStream2.m33999a0(1, this.f32450k);
            }
            if ((this.f32449j & 2) == 2) {
                codedOutputStream2.m33999a0(2, this.f32451l);
            }
            codedOutputStream2.m34007i0(this.f32448i);
        }

        @Override // p390k8.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b10 = this.f32452m;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32452m = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: w */
        public int m29200w() {
            return this.f32451l;
        }

        /* JADX INFO: renamed from: x */
        public int m29201x() {
            return this.f32450k;
        }

        /* JADX INFO: renamed from: y */
        public boolean m29202y() {
            return (this.f32449j & 2) == 2;
        }

        /* JADX INFO: renamed from: z */
        public boolean m29203z() {
            return (this.f32449j & 1) == 1;
        }

        public b(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f32452m = (byte) -1;
            this.f32453n = -1;
            this.f32448i = bVar.m34066k();
        }

        public b(boolean z9) {
            this.f32452m = (byte) -1;
            this.f32453n = -1;
            this.f32448i = ByteString4.f36577e;
        }

        public b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f32452m = (byte) -1;
            this.f32453n = -1;
            m29190A();
            ByteString4.b bVarM33881r = ByteString4.m33881r();
            CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        int iM33915K = codedInputStream2.m33915K();
                        if (iM33915K != 0) {
                            if (iM33915K == 8) {
                                this.f32449j |= 1;
                                this.f32450k = codedInputStream2.m33939s();
                            } else if (iM33915K != 16) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                this.f32449j |= 2;
                                this.f32451l = codedInputStream2.m33939s();
                            }
                        }
                        z9 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStream2M33955J.m33982I();
                        } catch (IOException unused) {
                        } finally {
                            this.f32448i = bVarM33881r.m33900v();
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
                this.f32448i = bVarM33881r.m33900v();
            }
            mo34064l();
        }

        /* JADX INFO: renamed from: g8.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class C11590b extends GeneratedMessageLite2.b<b, C11590b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f32454i;

            /* JADX INFO: renamed from: j */
            public int f32455j;

            /* JADX INFO: renamed from: k */
            public int f32456k;

            public C11590b() {
                m29207s();
            }

            /* JADX INFO: renamed from: r */
            public static C11590b m29206r() {
                return new C11590b();
            }

            @Override // p390k8.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM29209p = m29209p();
                if (bVarM29209p.isInitialized()) {
                    return bVarM29209p;
                }
                throw AbstractMessageLite2.a.m33859i(bVarM29209p);
            }

            /* JADX INFO: renamed from: p */
            public b m29209p() {
                b bVar = new b(this);
                int i10 = this.f32454i;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f32450k = this.f32455j;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f32451l = this.f32456k;
                bVar.f32449j = i11;
                return bVar;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public C11590b mo26478g() {
                return m29206r().mo26481l(m29209p());
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C11590b mo26481l(b bVar) {
                if (bVar == b.m29197v()) {
                    return this;
                }
                if (bVar.m29203z()) {
                    m29214w(bVar.m29201x());
                }
                if (bVar.m29202y()) {
                    m29213v(bVar.m29200w());
                }
                m34067m(m34066k().m33883b(bVar.f32448i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p390k8.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C11590b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarMo26458d = b.f32447p.mo26458d(codedInputStream2, extensionRegistryLite2);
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
            public C11590b m29213v(int i10) {
                this.f32454i |= 2;
                this.f32456k = i10;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C11590b m29214w(int i10) {
                this.f32454i |= 1;
                this.f32455j = i10;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m29207s() {
            }
        }
    }

    /* JADX INFO: renamed from: g8.a$c */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final c f32457o;

        /* JADX INFO: renamed from: p */
        public static InterfaceC9292s<c> f32458p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f32459i;

        /* JADX INFO: renamed from: j */
        public int f32460j;

        /* JADX INFO: renamed from: k */
        public int f32461k;

        /* JADX INFO: renamed from: l */
        public int f32462l;

        /* JADX INFO: renamed from: m */
        public byte f32463m;

        /* JADX INFO: renamed from: n */
        public int f32464n;

        /* JADX INFO: renamed from: g8.a$c$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<c> {
            @Override // p390k8.InterfaceC9292s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public c mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new c(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            c cVar = new c(true);
            f32457o = cVar;
            cVar.m29215A();
        }

        /* JADX INFO: renamed from: A */
        private void m29215A() {
            this.f32461k = 0;
            this.f32462l = 0;
        }

        /* JADX INFO: renamed from: B */
        public static b m29216B() {
            return b.m29231r();
        }

        /* JADX INFO: renamed from: C */
        public static b m29217C(c cVar) {
            return m29216B().mo26481l(cVar);
        }

        /* JADX INFO: renamed from: v */
        public static c m29222v() {
            return f32457o;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo26452d() {
            return m29216B();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo26450b() {
            return m29217C(this);
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo26451c() {
            int i10 = this.f32464n;
            if (i10 != -1) {
                return i10;
            }
            int iM33970o = (this.f32460j & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f32461k) : 0;
            if ((this.f32460j & 2) == 2) {
                iM33970o += CodedOutputStream2.m33970o(2, this.f32462l);
            }
            int size = iM33970o + this.f32459i.size();
            this.f32464n = size;
            return size;
        }

        @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
        /* JADX INFO: renamed from: e */
        public InterfaceC9292s<c> mo26453e() {
            return f32458p;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo26451c();
            if ((this.f32460j & 1) == 1) {
                codedOutputStream2.m33999a0(1, this.f32461k);
            }
            if ((this.f32460j & 2) == 2) {
                codedOutputStream2.m33999a0(2, this.f32462l);
            }
            codedOutputStream2.m34007i0(this.f32459i);
        }

        @Override // p390k8.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b10 = this.f32463m;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32463m = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: w */
        public int m29225w() {
            return this.f32462l;
        }

        /* JADX INFO: renamed from: x */
        public int m29226x() {
            return this.f32461k;
        }

        /* JADX INFO: renamed from: y */
        public boolean m29227y() {
            return (this.f32460j & 2) == 2;
        }

        /* JADX INFO: renamed from: z */
        public boolean m29228z() {
            return (this.f32460j & 1) == 1;
        }

        public c(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f32463m = (byte) -1;
            this.f32464n = -1;
            this.f32459i = bVar.m34066k();
        }

        public c(boolean z9) {
            this.f32463m = (byte) -1;
            this.f32464n = -1;
            this.f32459i = ByteString4.f36577e;
        }

        public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f32463m = (byte) -1;
            this.f32464n = -1;
            m29215A();
            ByteString4.b bVarM33881r = ByteString4.m33881r();
            CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        int iM33915K = codedInputStream2.m33915K();
                        if (iM33915K != 0) {
                            if (iM33915K == 8) {
                                this.f32460j |= 1;
                                this.f32461k = codedInputStream2.m33939s();
                            } else if (iM33915K != 16) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                this.f32460j |= 2;
                                this.f32462l = codedInputStream2.m33939s();
                            }
                        }
                        z9 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStream2M33955J.m33982I();
                        } catch (IOException unused) {
                        } finally {
                            this.f32459i = bVarM33881r.m33900v();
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
                this.f32459i = bVarM33881r.m33900v();
            }
            mo34064l();
        }

        /* JADX INFO: renamed from: g8.a$c$b */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<c, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f32465i;

            /* JADX INFO: renamed from: j */
            public int f32466j;

            /* JADX INFO: renamed from: k */
            public int f32467k;

            public b() {
                m29232s();
            }

            /* JADX INFO: renamed from: r */
            public static b m29231r() {
                return new b();
            }

            @Override // p390k8.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM29234p = m29234p();
                if (cVarM29234p.isInitialized()) {
                    return cVarM29234p;
                }
                throw AbstractMessageLite2.a.m33859i(cVarM29234p);
            }

            /* JADX INFO: renamed from: p */
            public c m29234p() {
                c cVar = new c(this);
                int i10 = this.f32465i;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f32461k = this.f32466j;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f32462l = this.f32467k;
                cVar.f32460j = i11;
                return cVar;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo26478g() {
                return m29231r().mo26481l(m29234p());
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b mo26481l(c cVar) {
                if (cVar == c.m29222v()) {
                    return this;
                }
                if (cVar.m29228z()) {
                    m29239w(cVar.m29226x());
                }
                if (cVar.m29227y()) {
                    m29238v(cVar.m29225w());
                }
                m34067m(m34066k().m33883b(cVar.f32459i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p390k8.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVarMo26458d = c.f32458p.mo26458d(codedInputStream2, extensionRegistryLite2);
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
            public b m29238v(int i10) {
                this.f32465i |= 2;
                this.f32467k = i10;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public b m29239w(int i10) {
                this.f32465i |= 1;
                this.f32466j = i10;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m29232s() {
            }
        }
    }

    /* JADX INFO: renamed from: g8.a$d */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class d extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: r */
        public static final d f32468r;

        /* JADX INFO: renamed from: s */
        public static InterfaceC9292s<d> f32469s = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f32470i;

        /* JADX INFO: renamed from: j */
        public int f32471j;

        /* JADX INFO: renamed from: k */
        public b f32472k;

        /* JADX INFO: renamed from: l */
        public c f32473l;

        /* JADX INFO: renamed from: m */
        public c f32474m;

        /* JADX INFO: renamed from: n */
        public c f32475n;

        /* JADX INFO: renamed from: o */
        public c f32476o;

        /* JADX INFO: renamed from: p */
        public byte f32477p;

        /* JADX INFO: renamed from: q */
        public int f32478q;

        /* JADX INFO: renamed from: g8.a$d$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<d> {
            @Override // p390k8.InterfaceC9292s
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public d mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new d(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            d dVar = new d(true);
            f32468r = dVar;
            dVar.m29240J();
        }

        /* JADX INFO: renamed from: J */
        private void m29240J() {
            this.f32472k = b.m29197v();
            this.f32473l = c.m29222v();
            this.f32474m = c.m29222v();
            this.f32475n = c.m29222v();
            this.f32476o = c.m29222v();
        }

        /* JADX INFO: renamed from: K */
        public static b m29241K() {
            return b.m29265r();
        }

        /* JADX INFO: renamed from: L */
        public static b m29242L(d dVar) {
            return m29241K().mo26481l(dVar);
        }

        /* JADX INFO: renamed from: y */
        public static d m29250y() {
            return f32468r;
        }

        /* JADX INFO: renamed from: A */
        public b m29251A() {
            return this.f32472k;
        }

        /* JADX INFO: renamed from: B */
        public c m29252B() {
            return this.f32474m;
        }

        /* JADX INFO: renamed from: C */
        public c m29253C() {
            return this.f32475n;
        }

        /* JADX INFO: renamed from: D */
        public c m29254D() {
            return this.f32473l;
        }

        /* JADX INFO: renamed from: E */
        public boolean m29255E() {
            return (this.f32471j & 16) == 16;
        }

        /* JADX INFO: renamed from: F */
        public boolean m29256F() {
            return (this.f32471j & 1) == 1;
        }

        /* JADX INFO: renamed from: G */
        public boolean m29257G() {
            return (this.f32471j & 4) == 4;
        }

        /* JADX INFO: renamed from: H */
        public boolean m29258H() {
            return (this.f32471j & 8) == 8;
        }

        /* JADX INFO: renamed from: I */
        public boolean m29259I() {
            return (this.f32471j & 2) == 2;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b mo26452d() {
            return m29241K();
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b mo26450b() {
            return m29242L(this);
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo26451c() {
            int i10 = this.f32478q;
            if (i10 != -1) {
                return i10;
            }
            int iM33974s = (this.f32471j & 1) == 1 ? CodedOutputStream2.m33974s(1, this.f32472k) : 0;
            if ((this.f32471j & 2) == 2) {
                iM33974s += CodedOutputStream2.m33974s(2, this.f32473l);
            }
            if ((this.f32471j & 4) == 4) {
                iM33974s += CodedOutputStream2.m33974s(3, this.f32474m);
            }
            if ((this.f32471j & 8) == 8) {
                iM33974s += CodedOutputStream2.m33974s(4, this.f32475n);
            }
            if ((this.f32471j & 16) == 16) {
                iM33974s += CodedOutputStream2.m33974s(5, this.f32476o);
            }
            int size = iM33974s + this.f32470i.size();
            this.f32478q = size;
            return size;
        }

        @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
        /* JADX INFO: renamed from: e */
        public InterfaceC9292s<d> mo26453e() {
            return f32469s;
        }

        @Override // p390k8.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo26451c();
            if ((this.f32471j & 1) == 1) {
                codedOutputStream2.m34002d0(1, this.f32472k);
            }
            if ((this.f32471j & 2) == 2) {
                codedOutputStream2.m34002d0(2, this.f32473l);
            }
            if ((this.f32471j & 4) == 4) {
                codedOutputStream2.m34002d0(3, this.f32474m);
            }
            if ((this.f32471j & 8) == 8) {
                codedOutputStream2.m34002d0(4, this.f32475n);
            }
            if ((this.f32471j & 16) == 16) {
                codedOutputStream2.m34002d0(5, this.f32476o);
            }
            codedOutputStream2.m34007i0(this.f32470i);
        }

        @Override // p390k8.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b10 = this.f32477p;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32477p = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: z */
        public c m29262z() {
            return this.f32476o;
        }

        public d(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f32477p = (byte) -1;
            this.f32478q = -1;
            this.f32470i = bVar.m34066k();
        }

        public d(boolean z9) {
            this.f32477p = (byte) -1;
            this.f32478q = -1;
            this.f32470i = ByteString4.f36577e;
        }

        public d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f32477p = (byte) -1;
            this.f32478q = -1;
            m29240J();
            ByteString4.b bVarM33881r = ByteString4.m33881r();
            CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        int iM33915K = codedInputStream2.m33915K();
                        if (iM33915K != 0) {
                            if (iM33915K == 10) {
                                b.C11590b c11590bMo26450b = (this.f32471j & 1) == 1 ? this.f32472k.mo26450b() : null;
                                b bVar = (b) codedInputStream2.m33941u(b.f32447p, extensionRegistryLite2);
                                this.f32472k = bVar;
                                if (c11590bMo26450b != null) {
                                    c11590bMo26450b.mo26481l(bVar);
                                    this.f32472k = c11590bMo26450b.m29209p();
                                }
                                this.f32471j |= 1;
                            } else if (iM33915K == 18) {
                                c.b bVarMo26450b = (this.f32471j & 2) == 2 ? this.f32473l.mo26450b() : null;
                                c cVar = (c) codedInputStream2.m33941u(c.f32458p, extensionRegistryLite2);
                                this.f32473l = cVar;
                                if (bVarMo26450b != null) {
                                    bVarMo26450b.mo26481l(cVar);
                                    this.f32473l = bVarMo26450b.m29234p();
                                }
                                this.f32471j |= 2;
                            } else if (iM33915K == 26) {
                                c.b bVarMo26450b2 = (this.f32471j & 4) == 4 ? this.f32474m.mo26450b() : null;
                                c cVar2 = (c) codedInputStream2.m33941u(c.f32458p, extensionRegistryLite2);
                                this.f32474m = cVar2;
                                if (bVarMo26450b2 != null) {
                                    bVarMo26450b2.mo26481l(cVar2);
                                    this.f32474m = bVarMo26450b2.m29234p();
                                }
                                this.f32471j |= 4;
                            } else if (iM33915K == 34) {
                                c.b bVarMo26450b3 = (this.f32471j & 8) == 8 ? this.f32475n.mo26450b() : null;
                                c cVar3 = (c) codedInputStream2.m33941u(c.f32458p, extensionRegistryLite2);
                                this.f32475n = cVar3;
                                if (bVarMo26450b3 != null) {
                                    bVarMo26450b3.mo26481l(cVar3);
                                    this.f32475n = bVarMo26450b3.m29234p();
                                }
                                this.f32471j |= 8;
                            } else if (iM33915K != 42) {
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                }
                            } else {
                                c.b bVarMo26450b4 = (this.f32471j & 16) == 16 ? this.f32476o.mo26450b() : null;
                                c cVar4 = (c) codedInputStream2.m33941u(c.f32458p, extensionRegistryLite2);
                                this.f32476o = cVar4;
                                if (bVarMo26450b4 != null) {
                                    bVarMo26450b4.mo26481l(cVar4);
                                    this.f32476o = bVarMo26450b4.m29234p();
                                }
                                this.f32471j |= 16;
                            }
                        }
                        z9 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStream2M33955J.m33982I();
                        } catch (IOException unused) {
                        } finally {
                            this.f32470i = bVarM33881r.m33900v();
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
                this.f32470i = bVarM33881r.m33900v();
            }
            mo34064l();
        }

        /* JADX INFO: renamed from: g8.a$d$b */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<d, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f32479i;

            /* JADX INFO: renamed from: j */
            public b f32480j = b.m29197v();

            /* JADX INFO: renamed from: k */
            public c f32481k = c.m29222v();

            /* JADX INFO: renamed from: l */
            public c f32482l = c.m29222v();

            /* JADX INFO: renamed from: m */
            public c f32483m = c.m29222v();

            /* JADX INFO: renamed from: n */
            public c f32484n = c.m29222v();

            public b() {
                m29266s();
            }

            /* JADX INFO: renamed from: r */
            public static b m29265r() {
                return new b();
            }

            @Override // p390k8.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public d build() {
                d dVarM29268p = m29268p();
                if (dVarM29268p.isInitialized()) {
                    return dVarM29268p;
                }
                throw AbstractMessageLite2.a.m33859i(dVarM29268p);
            }

            /* JADX INFO: renamed from: p */
            public d m29268p() {
                d dVar = new d(this);
                int i10 = this.f32479i;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                dVar.f32472k = this.f32480j;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                dVar.f32473l = this.f32481k;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                dVar.f32474m = this.f32482l;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                dVar.f32475n = this.f32483m;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                dVar.f32476o = this.f32484n;
                dVar.f32471j = i11;
                return dVar;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo26478g() {
                return m29265r().mo26481l(m29268p());
            }

            /* JADX INFO: renamed from: t */
            public b m29270t(c cVar) {
                if ((this.f32479i & 16) != 16 || this.f32484n == c.m29222v()) {
                    this.f32484n = cVar;
                } else {
                    this.f32484n = c.m29217C(this.f32484n).mo26481l(cVar).m29234p();
                }
                this.f32479i |= 16;
                return this;
            }

            /* JADX INFO: renamed from: u */
            public b m29271u(b bVar) {
                if ((this.f32479i & 1) != 1 || this.f32480j == b.m29197v()) {
                    this.f32480j = bVar;
                } else {
                    this.f32480j = b.m29192C(this.f32480j).mo26481l(bVar).m29209p();
                }
                this.f32479i |= 1;
                return this;
            }

            @Override // p390k8.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b mo26481l(d dVar) {
                if (dVar == d.m29250y()) {
                    return this;
                }
                if (dVar.m29256F()) {
                    m29271u(dVar.m29251A());
                }
                if (dVar.m29259I()) {
                    m29276z(dVar.m29254D());
                }
                if (dVar.m29257G()) {
                    m29274x(dVar.m29252B());
                }
                if (dVar.m29258H()) {
                    m29275y(dVar.m29253C());
                }
                if (dVar.m29255E()) {
                    m29270t(dVar.m29262z());
                }
                m34067m(m34066k().m33883b(dVar.f32470i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p390k8.AbstractMessageLite2.a
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d dVarMo26458d = d.f32469s.mo26458d(codedInputStream2, extensionRegistryLite2);
                        if (dVarMo26458d != null) {
                            mo26481l(dVarMo26458d);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e10) {
                        d dVar2 = (d) e10.m34101a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            dVar = dVar2;
                            if (dVar != null) {
                                mo26481l(dVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dVar != null) {
                        mo26481l(dVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: x */
            public b m29274x(c cVar) {
                if ((this.f32479i & 4) != 4 || this.f32482l == c.m29222v()) {
                    this.f32482l = cVar;
                } else {
                    this.f32482l = c.m29217C(this.f32482l).mo26481l(cVar).m29234p();
                }
                this.f32479i |= 4;
                return this;
            }

            /* JADX INFO: renamed from: y */
            public b m29275y(c cVar) {
                if ((this.f32479i & 8) != 8 || this.f32483m == c.m29222v()) {
                    this.f32483m = cVar;
                } else {
                    this.f32483m = c.m29217C(this.f32483m).mo26481l(cVar).m29234p();
                }
                this.f32479i |= 8;
                return this;
            }

            /* JADX INFO: renamed from: z */
            public b m29276z(c cVar) {
                if ((this.f32479i & 2) != 2 || this.f32481k == c.m29222v()) {
                    this.f32481k = cVar;
                } else {
                    this.f32481k = c.m29217C(this.f32481k).mo26481l(cVar).m29234p();
                }
                this.f32479i |= 2;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m29266s() {
            }
        }
    }
}
