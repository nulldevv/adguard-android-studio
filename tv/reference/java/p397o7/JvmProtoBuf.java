package p397o7;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p367l7.C6528b;
import p367l7.C6529c;
import p367l7.C6530d;
import p367l7.C6535i;
import p367l7.C6538l;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6545s;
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
import p437s7.WireFormat2;

/* JADX INFO: renamed from: o7.a, reason: use source file name */
/* JADX INFO: compiled from: JvmProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmProtoBuf {

    /* JADX INFO: renamed from: a */
    public static final GeneratedMessageLite2.f<C6530d, c> f19174a;

    /* JADX INFO: renamed from: b */
    public static final GeneratedMessageLite2.f<C6535i, c> f19175b;

    /* JADX INFO: renamed from: c */
    public static final GeneratedMessageLite2.f<C6535i, Integer> f19176c;

    /* JADX INFO: renamed from: d */
    public static final GeneratedMessageLite2.f<C6540n, d> f19177d;

    /* JADX INFO: renamed from: e */
    public static final GeneratedMessageLite2.f<C6540n, Integer> f19178e;

    /* JADX INFO: renamed from: f */
    public static final GeneratedMessageLite2.f<C6543q, List<C6528b>> f19179f;

    /* JADX INFO: renamed from: g */
    public static final GeneratedMessageLite2.f<C6543q, Boolean> f19180g;

    /* JADX INFO: renamed from: h */
    public static final GeneratedMessageLite2.f<C6545s, List<C6528b>> f19181h;

    /* JADX INFO: renamed from: i */
    public static final GeneratedMessageLite2.f<C6529c, Integer> f19182i;

    /* JADX INFO: renamed from: j */
    public static final GeneratedMessageLite2.f<C6529c, List<C6540n>> f19183j;

    /* JADX INFO: renamed from: k */
    public static final GeneratedMessageLite2.f<C6529c, Integer> f19184k;

    /* JADX INFO: renamed from: l */
    public static final GeneratedMessageLite2.f<C6529c, Integer> f19185l;

    /* JADX INFO: renamed from: m */
    public static final GeneratedMessageLite2.f<C6538l, Integer> f19186m;

    /* JADX INFO: renamed from: n */
    public static final GeneratedMessageLite2.f<C6538l, List<C6540n>> f19187n;

    /* JADX INFO: renamed from: o7.a$e */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class e extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final e f19227o;

        /* JADX INFO: renamed from: p */
        public static Parser9<e> f19228p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f19229i;

        /* JADX INFO: renamed from: j */
        public List<c> f19230j;

        /* JADX INFO: renamed from: k */
        public List<Integer> f19231k;

        /* JADX INFO: renamed from: l */
        public int f19232l;

        /* JADX INFO: renamed from: m */
        public byte f19233m;

        /* JADX INFO: renamed from: n */
        public int f19234n;

        /* JADX INFO: renamed from: o7.a$e$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<e> {
            @Override // p437s7.Parser9
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public e mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new e(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            e eVar = new e(true);
            f19227o = eVar;
            eVar.m22830z();
        }

        /* JADX INFO: renamed from: A */
        public static b m22821A() {
            return b.m22837r();
        }

        /* JADX INFO: renamed from: B */
        public static b m22822B(e eVar) {
            return m22821A().mo20094l(eVar);
        }

        /* JADX INFO: renamed from: D */
        public static e m22823D(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
            return f19228p.mo23922d(inputStream, extensionRegistryLite2);
        }

        /* JADX INFO: renamed from: w */
        public static e m22829w() {
            return f19227o;
        }

        /* JADX INFO: renamed from: z */
        private void m22830z() {
            this.f19230j = Collections.emptyList();
            this.f19231k = Collections.emptyList();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo20065d() {
            return m22821A();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo20063b() {
            return m22822B(this);
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo20064c() {
            int i9 = this.f19234n;
            if (i9 != -1) {
                return i9;
            }
            int iM24034s = 0;
            for (int i10 = 0; i10 < this.f19230j.size(); i10++) {
                iM24034s += CodedOutputStream2.m24034s(1, this.f19230j.get(i10));
            }
            int iM24031p = 0;
            for (int i11 = 0; i11 < this.f19231k.size(); i11++) {
                iM24031p += CodedOutputStream2.m24031p(this.f19231k.get(i11).intValue());
            }
            int iM24031p2 = iM24034s + iM24031p;
            if (!m22833x().isEmpty()) {
                iM24031p2 = iM24031p2 + 1 + CodedOutputStream2.m24031p(iM24031p);
            }
            this.f19232l = iM24031p;
            int size = iM24031p2 + this.f19229i.size();
            this.f19234n = size;
            return size;
        }

        @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
        /* JADX INFO: renamed from: e */
        public Parser9<e> mo20066e() {
            return f19228p;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo20064c();
            for (int i9 = 0; i9 < this.f19230j.size(); i9++) {
                codedOutputStream2.m24062d0(1, this.f19230j.get(i9));
            }
            if (m22833x().size() > 0) {
                codedOutputStream2.m24073o0(42);
                codedOutputStream2.m24073o0(this.f19232l);
            }
            for (int i10 = 0; i10 < this.f19231k.size(); i10++) {
                codedOutputStream2.m24060b0(this.f19231k.get(i10).intValue());
            }
            codedOutputStream2.m24067i0(this.f19229i);
        }

        @Override // p437s7.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b9 = this.f19233m;
            if (b9 == 1) {
                return true;
            }
            if (b9 == 0) {
                return false;
            }
            this.f19233m = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: x */
        public List<Integer> m22833x() {
            return this.f19231k;
        }

        /* JADX INFO: renamed from: y */
        public List<c> m22834y() {
            return this.f19230j;
        }

        /* JADX INFO: renamed from: o7.a$e$c */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: u */
            public static final c f19238u;

            /* JADX INFO: renamed from: v */
            public static Parser9<c> f19239v = new a();

            /* JADX INFO: renamed from: i */
            public final ByteString4 f19240i;

            /* JADX INFO: renamed from: j */
            public int f19241j;

            /* JADX INFO: renamed from: k */
            public int f19242k;

            /* JADX INFO: renamed from: l */
            public int f19243l;

            /* JADX INFO: renamed from: m */
            public Object f19244m;

            /* JADX INFO: renamed from: n */
            public EnumC7847c f19245n;

            /* JADX INFO: renamed from: o */
            public List<Integer> f19246o;

            /* JADX INFO: renamed from: p */
            public int f19247p;

            /* JADX INFO: renamed from: q */
            public List<Integer> f19248q;

            /* JADX INFO: renamed from: r */
            public int f19249r;

            /* JADX INFO: renamed from: s */
            public byte f19250s;

            /* JADX INFO: renamed from: t */
            public int f19251t;

            /* JADX INFO: renamed from: o7.a$e$c$a */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public static class a extends AbstractParser2<c> {
                @Override // p437s7.Parser9
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public c mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                    return new c(codedInputStream2, extensionRegistryLite2);
                }
            }

            /* JADX INFO: renamed from: o7.a$e$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public enum EnumC7847c implements Internal3.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);

                private static Internal3.b<EnumC7847c> internalValueMap = new a();
                private final int value;

                /* JADX INFO: renamed from: o7.a$e$c$c$a */
                /* JADX INFO: compiled from: JvmProtoBuf.java */
                public static class a implements Internal3.b<EnumC7847c> {
                    @Override // p437s7.Internal3.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC7847c mo20166a(int i9) {
                        return EnumC7847c.valueOf(i9);
                    }
                }

                EnumC7847c(int i9, int i10) {
                    this.value = i10;
                }

                @Override // p437s7.Internal3.a
                public final int getNumber() {
                    return this.value;
                }

                public static EnumC7847c valueOf(int i9) {
                    if (i9 == 0) {
                        return NONE;
                    }
                    if (i9 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i9 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }
            }

            static {
                c cVar = new c(true);
                f19238u = cVar;
                cVar.m22849Q();
            }

            /* JADX INFO: renamed from: C */
            public static c m22848C() {
                return f19238u;
            }

            /* JADX INFO: renamed from: Q */
            private void m22849Q() {
                this.f19242k = 1;
                this.f19243l = 0;
                this.f19244m = "";
                this.f19245n = EnumC7847c.NONE;
                this.f19246o = Collections.emptyList();
                this.f19248q = Collections.emptyList();
            }

            /* JADX INFO: renamed from: R */
            public static b m22850R() {
                return b.m22878r();
            }

            /* JADX INFO: renamed from: S */
            public static b m22851S(c cVar) {
                return m22850R().mo20094l(cVar);
            }

            /* JADX INFO: renamed from: D */
            public EnumC7847c m22861D() {
                return this.f19245n;
            }

            /* JADX INFO: renamed from: E */
            public int m22862E() {
                return this.f19243l;
            }

            /* JADX INFO: renamed from: F */
            public int m22863F() {
                return this.f19242k;
            }

            /* JADX INFO: renamed from: G */
            public int m22864G() {
                return this.f19248q.size();
            }

            /* JADX INFO: renamed from: H */
            public List<Integer> m22865H() {
                return this.f19248q;
            }

            /* JADX INFO: renamed from: I */
            public String m22866I() {
                Object obj = this.f19244m;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString4 byteString4 = (ByteString4) obj;
                String strM23954y = byteString4.m23954y();
                if (byteString4.mo23947n()) {
                    this.f19244m = strM23954y;
                }
                return strM23954y;
            }

            /* JADX INFO: renamed from: J */
            public ByteString4 m22867J() {
                Object obj = this.f19244m;
                if (!(obj instanceof String)) {
                    return (ByteString4) obj;
                }
                ByteString4 byteString4M23940g = ByteString4.m23940g((String) obj);
                this.f19244m = byteString4M23940g;
                return byteString4M23940g;
            }

            /* JADX INFO: renamed from: K */
            public int m22868K() {
                return this.f19246o.size();
            }

            /* JADX INFO: renamed from: L */
            public List<Integer> m22869L() {
                return this.f19246o;
            }

            /* JADX INFO: renamed from: M */
            public boolean m22870M() {
                return (this.f19241j & 8) == 8;
            }

            /* JADX INFO: renamed from: N */
            public boolean m22871N() {
                return (this.f19241j & 2) == 2;
            }

            /* JADX INFO: renamed from: O */
            public boolean m22872O() {
                return (this.f19241j & 1) == 1;
            }

            /* JADX INFO: renamed from: P */
            public boolean m22873P() {
                return (this.f19241j & 4) == 4;
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public b mo20065d() {
                return m22850R();
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo20063b() {
                return m22851S(this);
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: c */
            public int mo20064c() {
                int i9 = this.f19251t;
                if (i9 != -1) {
                    return i9;
                }
                int iM24030o = (this.f19241j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f19242k) : 0;
                if ((this.f19241j & 2) == 2) {
                    iM24030o += CodedOutputStream2.m24030o(2, this.f19243l);
                }
                if ((this.f19241j & 8) == 8) {
                    iM24030o += CodedOutputStream2.m24023h(3, this.f19245n.getNumber());
                }
                int iM24031p = 0;
                for (int i10 = 0; i10 < this.f19246o.size(); i10++) {
                    iM24031p += CodedOutputStream2.m24031p(this.f19246o.get(i10).intValue());
                }
                int iM24031p2 = iM24030o + iM24031p;
                if (!m22869L().isEmpty()) {
                    iM24031p2 = iM24031p2 + 1 + CodedOutputStream2.m24031p(iM24031p);
                }
                this.f19247p = iM24031p;
                int iM24031p3 = 0;
                for (int i11 = 0; i11 < this.f19248q.size(); i11++) {
                    iM24031p3 += CodedOutputStream2.m24031p(this.f19248q.get(i11).intValue());
                }
                int iM24019d = iM24031p2 + iM24031p3;
                if (!m22865H().isEmpty()) {
                    iM24019d = iM24019d + 1 + CodedOutputStream2.m24031p(iM24031p3);
                }
                this.f19249r = iM24031p3;
                if ((this.f19241j & 4) == 4) {
                    iM24019d += CodedOutputStream2.m24019d(6, m22867J());
                }
                int size = iM24019d + this.f19240i.size();
                this.f19251t = size;
                return size;
            }

            @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
            /* JADX INFO: renamed from: e */
            public Parser9<c> mo20066e() {
                return f19239v;
            }

            @Override // p437s7.MessageLite2
            /* JADX INFO: renamed from: f */
            public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
                mo20064c();
                if ((this.f19241j & 1) == 1) {
                    codedOutputStream2.m24059a0(1, this.f19242k);
                }
                if ((this.f19241j & 2) == 2) {
                    codedOutputStream2.m24059a0(2, this.f19243l);
                }
                if ((this.f19241j & 8) == 8) {
                    codedOutputStream2.m24051S(3, this.f19245n.getNumber());
                }
                if (m22869L().size() > 0) {
                    codedOutputStream2.m24073o0(34);
                    codedOutputStream2.m24073o0(this.f19247p);
                }
                for (int i9 = 0; i9 < this.f19246o.size(); i9++) {
                    codedOutputStream2.m24060b0(this.f19246o.get(i9).intValue());
                }
                if (m22865H().size() > 0) {
                    codedOutputStream2.m24073o0(42);
                    codedOutputStream2.m24073o0(this.f19249r);
                }
                for (int i10 = 0; i10 < this.f19248q.size(); i10++) {
                    codedOutputStream2.m24060b0(this.f19248q.get(i10).intValue());
                }
                if ((this.f19241j & 4) == 4) {
                    codedOutputStream2.m24047O(6, m22867J());
                }
                codedOutputStream2.m24067i0(this.f19240i);
            }

            @Override // p437s7.MessageLiteOrBuilder2
            public final boolean isInitialized() {
                byte b9 = this.f19250s;
                if (b9 == 1) {
                    return true;
                }
                if (b9 == 0) {
                    return false;
                }
                this.f19250s = (byte) 1;
                return true;
            }

            public c(GeneratedMessageLite2.b bVar) {
                super(bVar);
                this.f19247p = -1;
                this.f19249r = -1;
                this.f19250s = (byte) -1;
                this.f19251t = -1;
                this.f19240i = bVar.m24126k();
            }

            public c(boolean z9) {
                this.f19247p = -1;
                this.f19249r = -1;
                this.f19250s = (byte) -1;
                this.f19251t = -1;
                this.f19240i = ByteString4.f20256e;
            }

            public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                this.f19247p = -1;
                this.f19249r = -1;
                this.f19250s = (byte) -1;
                this.f19251t = -1;
                m22849Q();
                ByteString4.b bVarM23941r = ByteString4.m23941r();
                CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
                boolean z9 = false;
                int i9 = 0;
                while (!z9) {
                    try {
                        try {
                            try {
                                int iM23975K = codedInputStream2.m23975K();
                                if (iM23975K != 0) {
                                    if (iM23975K == 8) {
                                        this.f19241j |= 1;
                                        this.f19242k = codedInputStream2.m23999s();
                                    } else if (iM23975K == 16) {
                                        this.f19241j |= 2;
                                        this.f19243l = codedInputStream2.m23999s();
                                    } else if (iM23975K == 24) {
                                        int iM23994n = codedInputStream2.m23994n();
                                        EnumC7847c enumC7847cValueOf = EnumC7847c.valueOf(iM23994n);
                                        if (enumC7847cValueOf == null) {
                                            codedOutputStream2M24015J.m24073o0(iM23975K);
                                            codedOutputStream2M24015J.m24073o0(iM23994n);
                                        } else {
                                            this.f19241j |= 8;
                                            this.f19245n = enumC7847cValueOf;
                                        }
                                    } else if (iM23975K == 32) {
                                        if ((i9 & 16) != 16) {
                                            this.f19246o = new ArrayList();
                                            i9 |= 16;
                                        }
                                        this.f19246o.add(Integer.valueOf(codedInputStream2.m23999s()));
                                    } else if (iM23975K == 34) {
                                        int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                        if ((i9 & 16) != 16 && codedInputStream2.m23987e() > 0) {
                                            this.f19246o = new ArrayList();
                                            i9 |= 16;
                                        }
                                        while (codedInputStream2.m23987e() > 0) {
                                            this.f19246o.add(Integer.valueOf(codedInputStream2.m23999s()));
                                        }
                                        codedInputStream2.m23989i(iM23990j);
                                    } else if (iM23975K == 40) {
                                        if ((i9 & 32) != 32) {
                                            this.f19248q = new ArrayList();
                                            i9 |= 32;
                                        }
                                        this.f19248q.add(Integer.valueOf(codedInputStream2.m23999s()));
                                    } else if (iM23975K == 42) {
                                        int iM23990j2 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                        if ((i9 & 32) != 32 && codedInputStream2.m23987e() > 0) {
                                            this.f19248q = new ArrayList();
                                            i9 |= 32;
                                        }
                                        while (codedInputStream2.m23987e() > 0) {
                                            this.f19248q.add(Integer.valueOf(codedInputStream2.m23999s()));
                                        }
                                        codedInputStream2.m23989i(iM23990j2);
                                    } else if (iM23975K != 50) {
                                        if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                        }
                                    } else {
                                        ByteString4 byteString4M23992l = codedInputStream2.m23992l();
                                        this.f19241j |= 4;
                                        this.f19244m = byteString4M23992l;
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
                        if ((i9 & 16) == 16) {
                            this.f19246o = Collections.unmodifiableList(this.f19246o);
                        }
                        if ((i9 & 32) == 32) {
                            this.f19248q = Collections.unmodifiableList(this.f19248q);
                        }
                        try {
                            codedOutputStream2M24015J.m24042I();
                        } catch (IOException unused) {
                        } finally {
                            this.f19240i = bVarM23941r.m23960u();
                        }
                        mo24124l();
                        throw th;
                    }
                }
                if ((i9 & 16) == 16) {
                    this.f19246o = Collections.unmodifiableList(this.f19246o);
                }
                if ((i9 & 32) == 32) {
                    this.f19248q = Collections.unmodifiableList(this.f19248q);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused2) {
                } finally {
                    this.f19240i = bVarM23941r.m23960u();
                }
                mo24124l();
            }

            /* JADX INFO: renamed from: o7.a$e$c$b */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public static final class b extends GeneratedMessageLite2.b<c, b> implements MessageLiteOrBuilder2 {

                /* JADX INFO: renamed from: i */
                public int f19252i;

                /* JADX INFO: renamed from: k */
                public int f19254k;

                /* JADX INFO: renamed from: j */
                public int f19253j = 1;

                /* JADX INFO: renamed from: l */
                public Object f19255l = "";

                /* JADX INFO: renamed from: m */
                public EnumC7847c f19256m = EnumC7847c.NONE;

                /* JADX INFO: renamed from: n */
                public List<Integer> f19257n = Collections.emptyList();

                /* JADX INFO: renamed from: o */
                public List<Integer> f19258o = Collections.emptyList();

                public b() {
                    m22879u();
                }

                /* JADX INFO: renamed from: r */
                public static b m22878r() {
                    return new b();
                }

                @Override // p437s7.MessageLite2.a
                /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarM22881p = m22881p();
                    if (cVarM22881p.isInitialized()) {
                        return cVarM22881p;
                    }
                    throw AbstractMessageLite2.a.m23919i(cVarM22881p);
                }

                /* JADX INFO: renamed from: p */
                public c m22881p() {
                    c cVar = new c(this);
                    int i9 = this.f19252i;
                    int i10 = (i9 & 1) != 1 ? 0 : 1;
                    cVar.f19242k = this.f19253j;
                    if ((i9 & 2) == 2) {
                        i10 |= 2;
                    }
                    cVar.f19243l = this.f19254k;
                    if ((i9 & 4) == 4) {
                        i10 |= 4;
                    }
                    cVar.f19244m = this.f19255l;
                    if ((i9 & 8) == 8) {
                        i10 |= 8;
                    }
                    cVar.f19245n = this.f19256m;
                    if ((this.f19252i & 16) == 16) {
                        this.f19257n = Collections.unmodifiableList(this.f19257n);
                        this.f19252i &= -17;
                    }
                    cVar.f19246o = this.f19257n;
                    if ((this.f19252i & 32) == 32) {
                        this.f19258o = Collections.unmodifiableList(this.f19258o);
                        this.f19252i &= -33;
                    }
                    cVar.f19248q = this.f19258o;
                    cVar.f19241j = i10;
                    return cVar;
                }

                @Override // p437s7.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
                public b mo20091g() {
                    return m22878r().mo20094l(m22881p());
                }

                /* JADX INFO: renamed from: s */
                public final void m22883s() {
                    if ((this.f19252i & 32) != 32) {
                        this.f19258o = new ArrayList(this.f19258o);
                        this.f19252i |= 32;
                    }
                }

                /* JADX INFO: renamed from: t */
                public final void m22884t() {
                    if ((this.f19252i & 16) != 16) {
                        this.f19257n = new ArrayList(this.f19257n);
                        this.f19252i |= 16;
                    }
                }

                @Override // p437s7.GeneratedMessageLite2.b
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public b mo20094l(c cVar) {
                    if (cVar == c.m22848C()) {
                        return this;
                    }
                    if (cVar.m22872O()) {
                        m22889z(cVar.m22863F());
                    }
                    if (cVar.m22871N()) {
                        m22888y(cVar.m22862E());
                    }
                    if (cVar.m22873P()) {
                        this.f19252i |= 4;
                        this.f19255l = cVar.f19244m;
                    }
                    if (cVar.m22870M()) {
                        m22887x(cVar.m22861D());
                    }
                    if (!cVar.f19246o.isEmpty()) {
                        if (this.f19257n.isEmpty()) {
                            this.f19257n = cVar.f19246o;
                            this.f19252i &= -17;
                        } else {
                            m22884t();
                            this.f19257n.addAll(cVar.f19246o);
                        }
                    }
                    if (!cVar.f19248q.isEmpty()) {
                        if (this.f19258o.isEmpty()) {
                            this.f19258o = cVar.f19248q;
                            this.f19252i &= -33;
                        } else {
                            m22883s();
                            this.f19258o.addAll(cVar.f19248q);
                        }
                    }
                    m24127m(m24126k().m23943b(cVar.f19240i));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p437s7.AbstractMessageLite2.a
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVarMo20071b = c.f19239v.mo20071b(codedInputStream2, extensionRegistryLite2);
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
                public b m22887x(EnumC7847c enumC7847c) {
                    enumC7847c.getClass();
                    this.f19252i |= 8;
                    this.f19256m = enumC7847c;
                    return this;
                }

                /* JADX INFO: renamed from: y */
                public b m22888y(int i9) {
                    this.f19252i |= 2;
                    this.f19254k = i9;
                    return this;
                }

                /* JADX INFO: renamed from: z */
                public b m22889z(int i9) {
                    this.f19252i |= 1;
                    this.f19253j = i9;
                    return this;
                }

                /* JADX INFO: renamed from: u */
                private void m22879u() {
                }
            }
        }

        public e(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f19232l = -1;
            this.f19233m = (byte) -1;
            this.f19234n = -1;
            this.f19229i = bVar.m24126k();
        }

        public e(boolean z9) {
            this.f19232l = -1;
            this.f19233m = (byte) -1;
            this.f19234n = -1;
            this.f19229i = ByteString4.f20256e;
        }

        public e(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f19232l = -1;
            this.f19233m = (byte) -1;
            this.f19234n = -1;
            m22830z();
            ByteString4.b bVarM23941r = ByteString4.m23941r();
            CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
            boolean z9 = false;
            int i9 = 0;
            while (!z9) {
                try {
                    try {
                        int iM23975K = codedInputStream2.m23975K();
                        if (iM23975K != 0) {
                            if (iM23975K == 10) {
                                if ((i9 & 1) != 1) {
                                    this.f19230j = new ArrayList();
                                    i9 |= 1;
                                }
                                this.f19230j.add((c) codedInputStream2.m24001u(c.f19239v, extensionRegistryLite2));
                            } else if (iM23975K == 40) {
                                if ((i9 & 2) != 2) {
                                    this.f19231k = new ArrayList();
                                    i9 |= 2;
                                }
                                this.f19231k.add(Integer.valueOf(codedInputStream2.m23999s()));
                            } else if (iM23975K != 42) {
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                }
                            } else {
                                int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 2) != 2 && codedInputStream2.m23987e() > 0) {
                                    this.f19231k = new ArrayList();
                                    i9 |= 2;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f19231k.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j);
                            }
                        }
                        z9 = true;
                    } catch (InvalidProtocolBufferException2 e9) {
                        throw e9.m24162i(this);
                    } catch (IOException e10) {
                        throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
                    }
                } catch (Throwable th) {
                    if ((i9 & 1) == 1) {
                        this.f19230j = Collections.unmodifiableList(this.f19230j);
                    }
                    if ((i9 & 2) == 2) {
                        this.f19231k = Collections.unmodifiableList(this.f19231k);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f19229i = bVarM23941r.m23960u();
                    }
                    mo24124l();
                    throw th;
                }
            }
            if ((i9 & 1) == 1) {
                this.f19230j = Collections.unmodifiableList(this.f19230j);
            }
            if ((i9 & 2) == 2) {
                this.f19231k = Collections.unmodifiableList(this.f19231k);
            }
            try {
                codedOutputStream2M24015J.m24042I();
            } catch (IOException unused2) {
            } finally {
                this.f19229i = bVarM23941r.m23960u();
            }
            mo24124l();
        }

        /* JADX INFO: renamed from: o7.a$e$b */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<e, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f19235i;

            /* JADX INFO: renamed from: j */
            public List<c> f19236j = Collections.emptyList();

            /* JADX INFO: renamed from: k */
            public List<Integer> f19237k = Collections.emptyList();

            public b() {
                m22838u();
            }

            /* JADX INFO: renamed from: r */
            public static b m22837r() {
                return new b();
            }

            @Override // p437s7.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public e build() {
                e eVarM22840p = m22840p();
                if (eVarM22840p.isInitialized()) {
                    return eVarM22840p;
                }
                throw AbstractMessageLite2.a.m23919i(eVarM22840p);
            }

            /* JADX INFO: renamed from: p */
            public e m22840p() {
                e eVar = new e(this);
                if ((this.f19235i & 1) == 1) {
                    this.f19236j = Collections.unmodifiableList(this.f19236j);
                    this.f19235i &= -2;
                }
                eVar.f19230j = this.f19236j;
                if ((this.f19235i & 2) == 2) {
                    this.f19237k = Collections.unmodifiableList(this.f19237k);
                    this.f19235i &= -3;
                }
                eVar.f19231k = this.f19237k;
                return eVar;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo20091g() {
                return m22837r().mo20094l(m22840p());
            }

            /* JADX INFO: renamed from: s */
            public final void m22842s() {
                if ((this.f19235i & 2) != 2) {
                    this.f19237k = new ArrayList(this.f19237k);
                    this.f19235i |= 2;
                }
            }

            /* JADX INFO: renamed from: t */
            public final void m22843t() {
                if ((this.f19235i & 1) != 1) {
                    this.f19236j = new ArrayList(this.f19236j);
                    this.f19235i |= 1;
                }
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b mo20094l(e eVar) {
                if (eVar == e.m22829w()) {
                    return this;
                }
                if (!eVar.f19230j.isEmpty()) {
                    if (this.f19236j.isEmpty()) {
                        this.f19236j = eVar.f19230j;
                        this.f19235i &= -2;
                    } else {
                        m22843t();
                        this.f19236j.addAll(eVar.f19230j);
                    }
                }
                if (!eVar.f19231k.isEmpty()) {
                    if (this.f19237k.isEmpty()) {
                        this.f19237k = eVar.f19231k;
                        this.f19235i &= -3;
                    } else {
                        m22842s();
                        this.f19237k.addAll(eVar.f19231k);
                    }
                }
                m24127m(m24126k().m23943b(eVar.f19229i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p437s7.AbstractMessageLite2.a
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                e eVar = null;
                try {
                    try {
                        e eVarMo20071b = e.f19228p.mo20071b(codedInputStream2, extensionRegistryLite2);
                        if (eVarMo20071b != null) {
                            mo20094l(eVarMo20071b);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e9) {
                        e eVar2 = (e) e9.m24161a();
                        try {
                            throw e9;
                        } catch (Throwable th) {
                            th = th;
                            eVar = eVar2;
                            if (eVar != null) {
                                mo20094l(eVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (eVar != null) {
                        mo20094l(eVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: u */
            private void m22838u() {
            }
        }
    }

    static {
        C6530d c6530dM20323H = C6530d.m20323H();
        c cVarM22766v = c.m22766v();
        c cVarM22766v2 = c.m22766v();
        WireFormat2.b bVar = WireFormat2.b.MESSAGE;
        f19174a = GeneratedMessageLite2.m24122o(c6530dM20323H, cVarM22766v, cVarM22766v2, null, 100, bVar, c.class);
        f19175b = GeneratedMessageLite2.m24122o(C6535i.m20500b0(), c.m22766v(), c.m22766v(), null, 100, bVar, c.class);
        C6535i c6535iM20500b0 = C6535i.m20500b0();
        WireFormat2.b bVar2 = WireFormat2.b.INT32;
        f19176c = GeneratedMessageLite2.m24122o(c6535iM20500b0, 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f19177d = GeneratedMessageLite2.m24122o(C6540n.m20662Z(), d.m22794y(), d.m22794y(), null, 100, bVar, d.class);
        f19178e = GeneratedMessageLite2.m24122o(C6540n.m20662Z(), 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f19179f = GeneratedMessageLite2.m24121m(C6543q.m20807Y(), C6528b.m20058z(), null, 100, bVar, false, C6528b.class);
        f19180g = GeneratedMessageLite2.m24122o(C6543q.m20807Y(), Boolean.FALSE, null, null, TypedValues.TYPE_TARGET, WireFormat2.b.BOOL, Boolean.class);
        f19181h = GeneratedMessageLite2.m24121m(C6545s.m20965K(), C6528b.m20058z(), null, 100, bVar, false, C6528b.class);
        f19182i = GeneratedMessageLite2.m24122o(C6529c.m20224z0(), 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f19183j = GeneratedMessageLite2.m24121m(C6529c.m20224z0(), C6540n.m20662Z(), null, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, bVar, false, C6540n.class);
        f19184k = GeneratedMessageLite2.m24122o(C6529c.m20224z0(), 0, null, null, 103, bVar2, Integer.class);
        f19185l = GeneratedMessageLite2.m24122o(C6529c.m20224z0(), 0, null, null, 104, bVar2, Integer.class);
        f19186m = GeneratedMessageLite2.m24122o(C6538l.m20568K(), 0, null, null, TypedValues.TYPE_TARGET, bVar2, Integer.class);
        f19187n = GeneratedMessageLite2.m24121m(C6538l.m20568K(), C6540n.m20662Z(), null, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, bVar, false, C6540n.class);
    }

    /* JADX INFO: renamed from: a */
    public static void m22733a(ExtensionRegistryLite2 extensionRegistryLite2) {
        extensionRegistryLite2.m24087a(f19174a);
        extensionRegistryLite2.m24087a(f19175b);
        extensionRegistryLite2.m24087a(f19176c);
        extensionRegistryLite2.m24087a(f19177d);
        extensionRegistryLite2.m24087a(f19178e);
        extensionRegistryLite2.m24087a(f19179f);
        extensionRegistryLite2.m24087a(f19180g);
        extensionRegistryLite2.m24087a(f19181h);
        extensionRegistryLite2.m24087a(f19182i);
        extensionRegistryLite2.m24087a(f19183j);
        extensionRegistryLite2.m24087a(f19184k);
        extensionRegistryLite2.m24087a(f19185l);
        extensionRegistryLite2.m24087a(f19186m);
        extensionRegistryLite2.m24087a(f19187n);
    }

    /* JADX INFO: renamed from: o7.a$b */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class b extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final b f19188o;

        /* JADX INFO: renamed from: p */
        public static Parser9<b> f19189p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f19190i;

        /* JADX INFO: renamed from: j */
        public int f19191j;

        /* JADX INFO: renamed from: k */
        public int f19192k;

        /* JADX INFO: renamed from: l */
        public int f19193l;

        /* JADX INFO: renamed from: m */
        public byte f19194m;

        /* JADX INFO: renamed from: n */
        public int f19195n;

        /* JADX INFO: renamed from: o7.a$b$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<b> {
            @Override // p437s7.Parser9
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new b(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            b bVar = new b(true);
            f19188o = bVar;
            bVar.m22734A();
        }

        /* JADX INFO: renamed from: A */
        private void m22734A() {
            this.f19192k = 0;
            this.f19193l = 0;
        }

        /* JADX INFO: renamed from: B */
        public static C7846b m22735B() {
            return C7846b.m22750r();
        }

        /* JADX INFO: renamed from: C */
        public static C7846b m22736C(b bVar) {
            return m22735B().mo20094l(bVar);
        }

        /* JADX INFO: renamed from: v */
        public static b m22741v() {
            return f19188o;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C7846b mo20065d() {
            return m22735B();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C7846b mo20063b() {
            return m22736C(this);
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo20064c() {
            int i9 = this.f19195n;
            if (i9 != -1) {
                return i9;
            }
            int iM24030o = (this.f19191j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f19192k) : 0;
            if ((this.f19191j & 2) == 2) {
                iM24030o += CodedOutputStream2.m24030o(2, this.f19193l);
            }
            int size = iM24030o + this.f19190i.size();
            this.f19195n = size;
            return size;
        }

        @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
        /* JADX INFO: renamed from: e */
        public Parser9<b> mo20066e() {
            return f19189p;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo20064c();
            if ((this.f19191j & 1) == 1) {
                codedOutputStream2.m24059a0(1, this.f19192k);
            }
            if ((this.f19191j & 2) == 2) {
                codedOutputStream2.m24059a0(2, this.f19193l);
            }
            codedOutputStream2.m24067i0(this.f19190i);
        }

        @Override // p437s7.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b9 = this.f19194m;
            if (b9 == 1) {
                return true;
            }
            if (b9 == 0) {
                return false;
            }
            this.f19194m = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: w */
        public int m22744w() {
            return this.f19193l;
        }

        /* JADX INFO: renamed from: x */
        public int m22745x() {
            return this.f19192k;
        }

        /* JADX INFO: renamed from: y */
        public boolean m22746y() {
            return (this.f19191j & 2) == 2;
        }

        /* JADX INFO: renamed from: z */
        public boolean m22747z() {
            return (this.f19191j & 1) == 1;
        }

        public b(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f19194m = (byte) -1;
            this.f19195n = -1;
            this.f19190i = bVar.m24126k();
        }

        public b(boolean z9) {
            this.f19194m = (byte) -1;
            this.f19195n = -1;
            this.f19190i = ByteString4.f20256e;
        }

        public b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f19194m = (byte) -1;
            this.f19195n = -1;
            m22734A();
            ByteString4.b bVarM23941r = ByteString4.m23941r();
            CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        int iM23975K = codedInputStream2.m23975K();
                        if (iM23975K != 0) {
                            if (iM23975K == 8) {
                                this.f19191j |= 1;
                                this.f19192k = codedInputStream2.m23999s();
                            } else if (iM23975K != 16) {
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                }
                            } else {
                                this.f19191j |= 2;
                                this.f19193l = codedInputStream2.m23999s();
                            }
                        }
                        z9 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStream2M24015J.m24042I();
                        } catch (IOException unused) {
                        } finally {
                            this.f19190i = bVarM23941r.m23960u();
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
                this.f19190i = bVarM23941r.m23960u();
            }
            mo24124l();
        }

        /* JADX INFO: renamed from: o7.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class C7846b extends GeneratedMessageLite2.b<b, C7846b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f19196i;

            /* JADX INFO: renamed from: j */
            public int f19197j;

            /* JADX INFO: renamed from: k */
            public int f19198k;

            public C7846b() {
                m22751s();
            }

            /* JADX INFO: renamed from: r */
            public static C7846b m22750r() {
                return new C7846b();
            }

            @Override // p437s7.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM22753p = m22753p();
                if (bVarM22753p.isInitialized()) {
                    return bVarM22753p;
                }
                throw AbstractMessageLite2.a.m23919i(bVarM22753p);
            }

            /* JADX INFO: renamed from: p */
            public b m22753p() {
                b bVar = new b(this);
                int i9 = this.f19196i;
                int i10 = (i9 & 1) != 1 ? 0 : 1;
                bVar.f19192k = this.f19197j;
                if ((i9 & 2) == 2) {
                    i10 |= 2;
                }
                bVar.f19193l = this.f19198k;
                bVar.f19191j = i10;
                return bVar;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public C7846b mo20091g() {
                return m22750r().mo20094l(m22753p());
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C7846b mo20094l(b bVar) {
                if (bVar == b.m22741v()) {
                    return this;
                }
                if (bVar.m22747z()) {
                    m22758w(bVar.m22745x());
                }
                if (bVar.m22746y()) {
                    m22757v(bVar.m22744w());
                }
                m24127m(m24126k().m23943b(bVar.f19190i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p437s7.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C7846b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVarMo20071b = b.f19189p.mo20071b(codedInputStream2, extensionRegistryLite2);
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
            public C7846b m22757v(int i9) {
                this.f19196i |= 2;
                this.f19198k = i9;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C7846b m22758w(int i9) {
                this.f19196i |= 1;
                this.f19197j = i9;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m22751s() {
            }
        }
    }

    /* JADX INFO: renamed from: o7.a$c */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class c extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: o */
        public static final c f19199o;

        /* JADX INFO: renamed from: p */
        public static Parser9<c> f19200p = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f19201i;

        /* JADX INFO: renamed from: j */
        public int f19202j;

        /* JADX INFO: renamed from: k */
        public int f19203k;

        /* JADX INFO: renamed from: l */
        public int f19204l;

        /* JADX INFO: renamed from: m */
        public byte f19205m;

        /* JADX INFO: renamed from: n */
        public int f19206n;

        /* JADX INFO: renamed from: o7.a$c$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<c> {
            @Override // p437s7.Parser9
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public c mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new c(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            c cVar = new c(true);
            f19199o = cVar;
            cVar.m22759A();
        }

        /* JADX INFO: renamed from: A */
        private void m22759A() {
            this.f19203k = 0;
            this.f19204l = 0;
        }

        /* JADX INFO: renamed from: B */
        public static b m22760B() {
            return b.m22775r();
        }

        /* JADX INFO: renamed from: C */
        public static b m22761C(c cVar) {
            return m22760B().mo20094l(cVar);
        }

        /* JADX INFO: renamed from: v */
        public static c m22766v() {
            return f19199o;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo20065d() {
            return m22760B();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo20063b() {
            return m22761C(this);
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo20064c() {
            int i9 = this.f19206n;
            if (i9 != -1) {
                return i9;
            }
            int iM24030o = (this.f19202j & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f19203k) : 0;
            if ((this.f19202j & 2) == 2) {
                iM24030o += CodedOutputStream2.m24030o(2, this.f19204l);
            }
            int size = iM24030o + this.f19201i.size();
            this.f19206n = size;
            return size;
        }

        @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
        /* JADX INFO: renamed from: e */
        public Parser9<c> mo20066e() {
            return f19200p;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo20064c();
            if ((this.f19202j & 1) == 1) {
                codedOutputStream2.m24059a0(1, this.f19203k);
            }
            if ((this.f19202j & 2) == 2) {
                codedOutputStream2.m24059a0(2, this.f19204l);
            }
            codedOutputStream2.m24067i0(this.f19201i);
        }

        @Override // p437s7.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b9 = this.f19205m;
            if (b9 == 1) {
                return true;
            }
            if (b9 == 0) {
                return false;
            }
            this.f19205m = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: w */
        public int m22769w() {
            return this.f19204l;
        }

        /* JADX INFO: renamed from: x */
        public int m22770x() {
            return this.f19203k;
        }

        /* JADX INFO: renamed from: y */
        public boolean m22771y() {
            return (this.f19202j & 2) == 2;
        }

        /* JADX INFO: renamed from: z */
        public boolean m22772z() {
            return (this.f19202j & 1) == 1;
        }

        public c(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f19205m = (byte) -1;
            this.f19206n = -1;
            this.f19201i = bVar.m24126k();
        }

        public c(boolean z9) {
            this.f19205m = (byte) -1;
            this.f19206n = -1;
            this.f19201i = ByteString4.f20256e;
        }

        public c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f19205m = (byte) -1;
            this.f19206n = -1;
            m22759A();
            ByteString4.b bVarM23941r = ByteString4.m23941r();
            CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        int iM23975K = codedInputStream2.m23975K();
                        if (iM23975K != 0) {
                            if (iM23975K == 8) {
                                this.f19202j |= 1;
                                this.f19203k = codedInputStream2.m23999s();
                            } else if (iM23975K != 16) {
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                }
                            } else {
                                this.f19202j |= 2;
                                this.f19204l = codedInputStream2.m23999s();
                            }
                        }
                        z9 = true;
                    } catch (Throwable th) {
                        try {
                            codedOutputStream2M24015J.m24042I();
                        } catch (IOException unused) {
                        } finally {
                            this.f19201i = bVarM23941r.m23960u();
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
                this.f19201i = bVarM23941r.m23960u();
            }
            mo24124l();
        }

        /* JADX INFO: renamed from: o7.a$c$b */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<c, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f19207i;

            /* JADX INFO: renamed from: j */
            public int f19208j;

            /* JADX INFO: renamed from: k */
            public int f19209k;

            public b() {
                m22776s();
            }

            /* JADX INFO: renamed from: r */
            public static b m22775r() {
                return new b();
            }

            @Override // p437s7.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM22778p = m22778p();
                if (cVarM22778p.isInitialized()) {
                    return cVarM22778p;
                }
                throw AbstractMessageLite2.a.m23919i(cVarM22778p);
            }

            /* JADX INFO: renamed from: p */
            public c m22778p() {
                c cVar = new c(this);
                int i9 = this.f19207i;
                int i10 = (i9 & 1) != 1 ? 0 : 1;
                cVar.f19203k = this.f19208j;
                if ((i9 & 2) == 2) {
                    i10 |= 2;
                }
                cVar.f19204l = this.f19209k;
                cVar.f19202j = i10;
                return cVar;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo20091g() {
                return m22775r().mo20094l(m22778p());
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b mo20094l(c cVar) {
                if (cVar == c.m22766v()) {
                    return this;
                }
                if (cVar.m22772z()) {
                    m22783w(cVar.m22770x());
                }
                if (cVar.m22771y()) {
                    m22782v(cVar.m22769w());
                }
                m24127m(m24126k().m23943b(cVar.f19201i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p437s7.AbstractMessageLite2.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVarMo20071b = c.f19200p.mo20071b(codedInputStream2, extensionRegistryLite2);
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
            public b m22782v(int i9) {
                this.f19207i |= 2;
                this.f19209k = i9;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public b m22783w(int i9) {
                this.f19207i |= 1;
                this.f19208j = i9;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m22776s() {
            }
        }
    }

    /* JADX INFO: renamed from: o7.a$d */
    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class d extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: r */
        public static final d f19210r;

        /* JADX INFO: renamed from: s */
        public static Parser9<d> f19211s = new a();

        /* JADX INFO: renamed from: i */
        public final ByteString4 f19212i;

        /* JADX INFO: renamed from: j */
        public int f19213j;

        /* JADX INFO: renamed from: k */
        public b f19214k;

        /* JADX INFO: renamed from: l */
        public c f19215l;

        /* JADX INFO: renamed from: m */
        public c f19216m;

        /* JADX INFO: renamed from: n */
        public c f19217n;

        /* JADX INFO: renamed from: o */
        public c f19218o;

        /* JADX INFO: renamed from: p */
        public byte f19219p;

        /* JADX INFO: renamed from: q */
        public int f19220q;

        /* JADX INFO: renamed from: o7.a$d$a */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static class a extends AbstractParser2<d> {
            @Override // p437s7.Parser9
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public d mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
                return new d(codedInputStream2, extensionRegistryLite2);
            }
        }

        static {
            d dVar = new d(true);
            f19210r = dVar;
            dVar.m22784J();
        }

        /* JADX INFO: renamed from: J */
        private void m22784J() {
            this.f19214k = b.m22741v();
            this.f19215l = c.m22766v();
            this.f19216m = c.m22766v();
            this.f19217n = c.m22766v();
            this.f19218o = c.m22766v();
        }

        /* JADX INFO: renamed from: K */
        public static b m22785K() {
            return b.m22809r();
        }

        /* JADX INFO: renamed from: L */
        public static b m22786L(d dVar) {
            return m22785K().mo20094l(dVar);
        }

        /* JADX INFO: renamed from: y */
        public static d m22794y() {
            return f19210r;
        }

        /* JADX INFO: renamed from: A */
        public b m22795A() {
            return this.f19214k;
        }

        /* JADX INFO: renamed from: B */
        public c m22796B() {
            return this.f19216m;
        }

        /* JADX INFO: renamed from: C */
        public c m22797C() {
            return this.f19217n;
        }

        /* JADX INFO: renamed from: D */
        public c m22798D() {
            return this.f19215l;
        }

        /* JADX INFO: renamed from: E */
        public boolean m22799E() {
            return (this.f19213j & 16) == 16;
        }

        /* JADX INFO: renamed from: F */
        public boolean m22800F() {
            return (this.f19213j & 1) == 1;
        }

        /* JADX INFO: renamed from: G */
        public boolean m22801G() {
            return (this.f19213j & 4) == 4;
        }

        /* JADX INFO: renamed from: H */
        public boolean m22802H() {
            return (this.f19213j & 8) == 8;
        }

        /* JADX INFO: renamed from: I */
        public boolean m22803I() {
            return (this.f19213j & 2) == 2;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b mo20065d() {
            return m22785K();
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b mo20063b() {
            return m22786L(this);
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: c */
        public int mo20064c() {
            int i9 = this.f19220q;
            if (i9 != -1) {
                return i9;
            }
            int iM24034s = (this.f19213j & 1) == 1 ? CodedOutputStream2.m24034s(1, this.f19214k) : 0;
            if ((this.f19213j & 2) == 2) {
                iM24034s += CodedOutputStream2.m24034s(2, this.f19215l);
            }
            if ((this.f19213j & 4) == 4) {
                iM24034s += CodedOutputStream2.m24034s(3, this.f19216m);
            }
            if ((this.f19213j & 8) == 8) {
                iM24034s += CodedOutputStream2.m24034s(4, this.f19217n);
            }
            if ((this.f19213j & 16) == 16) {
                iM24034s += CodedOutputStream2.m24034s(5, this.f19218o);
            }
            int size = iM24034s + this.f19212i.size();
            this.f19220q = size;
            return size;
        }

        @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
        /* JADX INFO: renamed from: e */
        public Parser9<d> mo20066e() {
            return f19211s;
        }

        @Override // p437s7.MessageLite2
        /* JADX INFO: renamed from: f */
        public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
            mo20064c();
            if ((this.f19213j & 1) == 1) {
                codedOutputStream2.m24062d0(1, this.f19214k);
            }
            if ((this.f19213j & 2) == 2) {
                codedOutputStream2.m24062d0(2, this.f19215l);
            }
            if ((this.f19213j & 4) == 4) {
                codedOutputStream2.m24062d0(3, this.f19216m);
            }
            if ((this.f19213j & 8) == 8) {
                codedOutputStream2.m24062d0(4, this.f19217n);
            }
            if ((this.f19213j & 16) == 16) {
                codedOutputStream2.m24062d0(5, this.f19218o);
            }
            codedOutputStream2.m24067i0(this.f19212i);
        }

        @Override // p437s7.MessageLiteOrBuilder2
        public final boolean isInitialized() {
            byte b9 = this.f19219p;
            if (b9 == 1) {
                return true;
            }
            if (b9 == 0) {
                return false;
            }
            this.f19219p = (byte) 1;
            return true;
        }

        /* JADX INFO: renamed from: z */
        public c m22806z() {
            return this.f19218o;
        }

        public d(GeneratedMessageLite2.b bVar) {
            super(bVar);
            this.f19219p = (byte) -1;
            this.f19220q = -1;
            this.f19212i = bVar.m24126k();
        }

        public d(boolean z9) {
            this.f19219p = (byte) -1;
            this.f19220q = -1;
            this.f19212i = ByteString4.f20256e;
        }

        public d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            this.f19219p = (byte) -1;
            this.f19220q = -1;
            m22784J();
            ByteString4.b bVarM23941r = ByteString4.m23941r();
            CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
            boolean z9 = false;
            while (!z9) {
                try {
                    try {
                        try {
                            int iM23975K = codedInputStream2.m23975K();
                            if (iM23975K != 0) {
                                if (iM23975K == 10) {
                                    b.C7846b c7846bMo20063b = (this.f19213j & 1) == 1 ? this.f19214k.mo20063b() : null;
                                    b bVar = (b) codedInputStream2.m24001u(b.f19189p, extensionRegistryLite2);
                                    this.f19214k = bVar;
                                    if (c7846bMo20063b != null) {
                                        c7846bMo20063b.mo20094l(bVar);
                                        this.f19214k = c7846bMo20063b.m22753p();
                                    }
                                    this.f19213j |= 1;
                                } else if (iM23975K == 18) {
                                    c.b bVarMo20063b = (this.f19213j & 2) == 2 ? this.f19215l.mo20063b() : null;
                                    c cVar = (c) codedInputStream2.m24001u(c.f19200p, extensionRegistryLite2);
                                    this.f19215l = cVar;
                                    if (bVarMo20063b != null) {
                                        bVarMo20063b.mo20094l(cVar);
                                        this.f19215l = bVarMo20063b.m22778p();
                                    }
                                    this.f19213j |= 2;
                                } else if (iM23975K == 26) {
                                    c.b bVarMo20063b2 = (this.f19213j & 4) == 4 ? this.f19216m.mo20063b() : null;
                                    c cVar2 = (c) codedInputStream2.m24001u(c.f19200p, extensionRegistryLite2);
                                    this.f19216m = cVar2;
                                    if (bVarMo20063b2 != null) {
                                        bVarMo20063b2.mo20094l(cVar2);
                                        this.f19216m = bVarMo20063b2.m22778p();
                                    }
                                    this.f19213j |= 4;
                                } else if (iM23975K == 34) {
                                    c.b bVarMo20063b3 = (this.f19213j & 8) == 8 ? this.f19217n.mo20063b() : null;
                                    c cVar3 = (c) codedInputStream2.m24001u(c.f19200p, extensionRegistryLite2);
                                    this.f19217n = cVar3;
                                    if (bVarMo20063b3 != null) {
                                        bVarMo20063b3.mo20094l(cVar3);
                                        this.f19217n = bVarMo20063b3.m22778p();
                                    }
                                    this.f19213j |= 8;
                                } else if (iM23975K != 42) {
                                    if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                    }
                                } else {
                                    c.b bVarMo20063b4 = (this.f19213j & 16) == 16 ? this.f19218o.mo20063b() : null;
                                    c cVar4 = (c) codedInputStream2.m24001u(c.f19200p, extensionRegistryLite2);
                                    this.f19218o = cVar4;
                                    if (bVarMo20063b4 != null) {
                                        bVarMo20063b4.mo20094l(cVar4);
                                        this.f19218o = bVarMo20063b4.m22778p();
                                    }
                                    this.f19213j |= 16;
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
                        this.f19212i = bVarM23941r.m23960u();
                    }
                    mo24124l();
                    throw th;
                }
            }
            try {
                codedOutputStream2M24015J.m24042I();
            } catch (IOException unused2) {
            } finally {
                this.f19212i = bVarM23941r.m23960u();
            }
            mo24124l();
        }

        /* JADX INFO: renamed from: o7.a$d$b */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends GeneratedMessageLite2.b<d, b> implements MessageLiteOrBuilder2 {

            /* JADX INFO: renamed from: i */
            public int f19221i;

            /* JADX INFO: renamed from: j */
            public b f19222j = b.m22741v();

            /* JADX INFO: renamed from: k */
            public c f19223k = c.m22766v();

            /* JADX INFO: renamed from: l */
            public c f19224l = c.m22766v();

            /* JADX INFO: renamed from: m */
            public c f19225m = c.m22766v();

            /* JADX INFO: renamed from: n */
            public c f19226n = c.m22766v();

            public b() {
                m22810s();
            }

            /* JADX INFO: renamed from: r */
            public static b m22809r() {
                return new b();
            }

            @Override // p437s7.MessageLite2.a
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public d build() {
                d dVarM22812p = m22812p();
                if (dVarM22812p.isInitialized()) {
                    return dVarM22812p;
                }
                throw AbstractMessageLite2.a.m23919i(dVarM22812p);
            }

            /* JADX INFO: renamed from: p */
            public d m22812p() {
                d dVar = new d(this);
                int i9 = this.f19221i;
                int i10 = (i9 & 1) != 1 ? 0 : 1;
                dVar.f19214k = this.f19222j;
                if ((i9 & 2) == 2) {
                    i10 |= 2;
                }
                dVar.f19215l = this.f19223k;
                if ((i9 & 4) == 4) {
                    i10 |= 4;
                }
                dVar.f19216m = this.f19224l;
                if ((i9 & 8) == 8) {
                    i10 |= 8;
                }
                dVar.f19217n = this.f19225m;
                if ((i9 & 16) == 16) {
                    i10 |= 16;
                }
                dVar.f19218o = this.f19226n;
                dVar.f19213j = i10;
                return dVar;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public b mo20091g() {
                return m22809r().mo20094l(m22812p());
            }

            /* JADX INFO: renamed from: t */
            public b m22814t(c cVar) {
                if ((this.f19221i & 16) != 16 || this.f19226n == c.m22766v()) {
                    this.f19226n = cVar;
                } else {
                    this.f19226n = c.m22761C(this.f19226n).mo20094l(cVar).m22778p();
                }
                this.f19221i |= 16;
                return this;
            }

            /* JADX INFO: renamed from: u */
            public b m22815u(b bVar) {
                if ((this.f19221i & 1) != 1 || this.f19222j == b.m22741v()) {
                    this.f19222j = bVar;
                } else {
                    this.f19222j = b.m22736C(this.f19222j).mo20094l(bVar).m22753p();
                }
                this.f19221i |= 1;
                return this;
            }

            @Override // p437s7.GeneratedMessageLite2.b
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b mo20094l(d dVar) {
                if (dVar == d.m22794y()) {
                    return this;
                }
                if (dVar.m22800F()) {
                    m22815u(dVar.m22795A());
                }
                if (dVar.m22803I()) {
                    m22820z(dVar.m22798D());
                }
                if (dVar.m22801G()) {
                    m22818x(dVar.m22796B());
                }
                if (dVar.m22802H()) {
                    m22819y(dVar.m22797C());
                }
                if (dVar.m22799E()) {
                    m22814t(dVar.m22806z());
                }
                m24127m(m24126k().m23943b(dVar.f19212i));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p437s7.AbstractMessageLite2.a
            /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
            public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d dVarMo20071b = d.f19211s.mo20071b(codedInputStream2, extensionRegistryLite2);
                        if (dVarMo20071b != null) {
                            mo20094l(dVarMo20071b);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException2 e9) {
                        d dVar2 = (d) e9.m24161a();
                        try {
                            throw e9;
                        } catch (Throwable th) {
                            th = th;
                            dVar = dVar2;
                            if (dVar != null) {
                                mo20094l(dVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dVar != null) {
                        mo20094l(dVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: x */
            public b m22818x(c cVar) {
                if ((this.f19221i & 4) != 4 || this.f19224l == c.m22766v()) {
                    this.f19224l = cVar;
                } else {
                    this.f19224l = c.m22761C(this.f19224l).mo20094l(cVar).m22778p();
                }
                this.f19221i |= 4;
                return this;
            }

            /* JADX INFO: renamed from: y */
            public b m22819y(c cVar) {
                if ((this.f19221i & 8) != 8 || this.f19225m == c.m22766v()) {
                    this.f19225m = cVar;
                } else {
                    this.f19225m = c.m22761C(this.f19225m).mo20094l(cVar).m22778p();
                }
                this.f19221i |= 8;
                return this;
            }

            /* JADX INFO: renamed from: z */
            public b m22820z(c cVar) {
                if ((this.f19221i & 2) != 2 || this.f19223k == c.m22766v()) {
                    this.f19223k = cVar;
                } else {
                    this.f19223k = c.m22761C(this.f19223k).mo20094l(cVar).m22778p();
                }
                this.f19221i |= 2;
                return this;
            }

            /* JADX INFO: renamed from: s */
            private void m22810s() {
            }
        }
    }
}
