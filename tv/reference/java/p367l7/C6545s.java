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

/* JADX INFO: renamed from: l7.s */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6545s extends GeneratedMessageLite2.d<C6545s> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: u */
    public static final C6545s f17966u;

    /* JADX INFO: renamed from: v */
    public static Parser9<C6545s> f17967v = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17968j;

    /* JADX INFO: renamed from: k */
    public int f17969k;

    /* JADX INFO: renamed from: l */
    public int f17970l;

    /* JADX INFO: renamed from: m */
    public int f17971m;

    /* JADX INFO: renamed from: n */
    public boolean f17972n;

    /* JADX INFO: renamed from: o */
    public c f17973o;

    /* JADX INFO: renamed from: p */
    public List<C6543q> f17974p;

    /* JADX INFO: renamed from: q */
    public List<Integer> f17975q;

    /* JADX INFO: renamed from: r */
    public int f17976r;

    /* JADX INFO: renamed from: s */
    public byte f17977s;

    /* JADX INFO: renamed from: t */
    public int f17978t;

    /* JADX INFO: renamed from: l7.s$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6545s> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6545s mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6545s(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: l7.s$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: l7.s$c$a */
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
            if (i9 != 2) {
                return null;
            }
            return INV;
        }
    }

    static {
        C6545s c6545s = new C6545s(true);
        f17966u = c6545s;
        c6545s.m20966Z();
    }

    /* JADX INFO: renamed from: K */
    public static C6545s m20965K() {
        return f17966u;
    }

    /* JADX INFO: renamed from: Z */
    private void m20966Z() {
        this.f17970l = 0;
        this.f17971m = 0;
        this.f17972n = false;
        this.f17973o = c.INV;
        this.f17974p = Collections.emptyList();
        this.f17975q = Collections.emptyList();
    }

    /* JADX INFO: renamed from: a0 */
    public static b m20967a0() {
        return b.m20986w();
    }

    /* JADX INFO: renamed from: b0 */
    public static b m20968b0(C6545s c6545s) {
        return m20967a0().mo20094l(c6545s);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C6545s mo20251a() {
        return f17966u;
    }

    /* JADX INFO: renamed from: M */
    public int m20970M() {
        return this.f17970l;
    }

    /* JADX INFO: renamed from: N */
    public int m20971N() {
        return this.f17971m;
    }

    /* JADX INFO: renamed from: O */
    public boolean m20972O() {
        return this.f17972n;
    }

    /* JADX INFO: renamed from: P */
    public C6543q m20973P(int i9) {
        return this.f17974p.get(i9);
    }

    /* JADX INFO: renamed from: Q */
    public int m20974Q() {
        return this.f17974p.size();
    }

    /* JADX INFO: renamed from: R */
    public List<Integer> m20975R() {
        return this.f17975q;
    }

    /* JADX INFO: renamed from: S */
    public List<C6543q> m20976S() {
        return this.f17974p;
    }

    /* JADX INFO: renamed from: T */
    public c m20977T() {
        return this.f17973o;
    }

    /* JADX INFO: renamed from: U */
    public boolean m20978U() {
        return (this.f17969k & 1) == 1;
    }

    /* JADX INFO: renamed from: V */
    public boolean m20979V() {
        return (this.f17969k & 2) == 2;
    }

    /* JADX INFO: renamed from: X */
    public boolean m20980X() {
        return (this.f17969k & 4) == 4;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m20981Y() {
        return (this.f17969k & 8) == 8;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17978t;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17969k & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17970l) : 0;
        if ((this.f17969k & 2) == 2) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f17971m);
        }
        if ((this.f17969k & 4) == 4) {
            iM24030o += CodedOutputStream2.m24016a(3, this.f17972n);
        }
        if ((this.f17969k & 8) == 8) {
            iM24030o += CodedOutputStream2.m24023h(4, this.f17973o.getNumber());
        }
        for (int i10 = 0; i10 < this.f17974p.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(5, this.f17974p.get(i10));
        }
        int iM24031p = 0;
        for (int i11 = 0; i11 < this.f17975q.size(); i11++) {
            iM24031p += CodedOutputStream2.m24031p(this.f17975q.get(i11).intValue());
        }
        int iM24031p2 = iM24030o + iM24031p;
        if (!m20975R().isEmpty()) {
            iM24031p2 = iM24031p2 + 1 + CodedOutputStream2.m24031p(iM24031p);
        }
        this.f17976r = iM24031p;
        int iM24134t = iM24031p2 + m24134t() + this.f17968j.size();
        this.f17978t = iM24134t;
        return iM24134t;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20967a0();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20968b0(this);
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6545s> mo20066e() {
        return f17967v;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17969k & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f17970l);
        }
        if ((this.f17969k & 2) == 2) {
            codedOutputStream2.m24059a0(2, this.f17971m);
        }
        if ((this.f17969k & 4) == 4) {
            codedOutputStream2.m24044L(3, this.f17972n);
        }
        if ((this.f17969k & 8) == 8) {
            codedOutputStream2.m24051S(4, this.f17973o.getNumber());
        }
        for (int i9 = 0; i9 < this.f17974p.size(); i9++) {
            codedOutputStream2.m24062d0(5, this.f17974p.get(i9));
        }
        if (m20975R().size() > 0) {
            codedOutputStream2.m24073o0(50);
            codedOutputStream2.m24073o0(this.f17976r);
        }
        for (int i10 = 0; i10 < this.f17975q.size(); i10++) {
            codedOutputStream2.m24060b0(this.f17975q.get(i10).intValue());
        }
        aVarM24139y.m24141a(1000, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17968j);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17977s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m20978U()) {
            this.f17977s = (byte) 0;
            return false;
        }
        if (!m20979V()) {
            this.f17977s = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20974Q(); i9++) {
            if (!m20973P(i9).isInitialized()) {
                this.f17977s = (byte) 0;
                return false;
            }
        }
        if (m24133s()) {
            this.f17977s = (byte) 1;
            return true;
        }
        this.f17977s = (byte) 0;
        return false;
    }

    public C6545s(GeneratedMessageLite2.c<C6545s, ?> cVar) {
        super(cVar);
        this.f17976r = -1;
        this.f17977s = (byte) -1;
        this.f17978t = -1;
        this.f17968j = cVar.m24126k();
    }

    public C6545s(boolean z9) {
        this.f17976r = -1;
        this.f17977s = (byte) -1;
        this.f17978t = -1;
        this.f17968j = ByteString4.f20256e;
    }

    public C6545s(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17976r = -1;
        this.f17977s = (byte) -1;
        this.f17978t = -1;
        m20966Z();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        int i9 = 0;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 8) {
                            this.f17969k |= 1;
                            this.f17970l = codedInputStream2.m23999s();
                        } else if (iM23975K == 16) {
                            this.f17969k |= 2;
                            this.f17971m = codedInputStream2.m23999s();
                        } else if (iM23975K == 24) {
                            this.f17969k |= 4;
                            this.f17972n = codedInputStream2.m23991k();
                        } else if (iM23975K == 32) {
                            int iM23994n = codedInputStream2.m23994n();
                            c cVarValueOf = c.valueOf(iM23994n);
                            if (cVarValueOf == null) {
                                codedOutputStream2M24015J.m24073o0(iM23975K);
                                codedOutputStream2M24015J.m24073o0(iM23994n);
                            } else {
                                this.f17969k |= 8;
                                this.f17973o = cVarValueOf;
                            }
                        } else if (iM23975K == 42) {
                            if ((i9 & 16) != 16) {
                                this.f17974p = new ArrayList();
                                i9 |= 16;
                            }
                            this.f17974p.add((C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2));
                        } else if (iM23975K == 48) {
                            if ((i9 & 32) != 32) {
                                this.f17975q = new ArrayList();
                                i9 |= 32;
                            }
                            this.f17975q.add(Integer.valueOf(codedInputStream2.m23999s()));
                        } else if (iM23975K != 50) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                            if ((i9 & 32) != 32 && codedInputStream2.m23987e() > 0) {
                                this.f17975q = new ArrayList();
                                i9 |= 32;
                            }
                            while (codedInputStream2.m23987e() > 0) {
                                this.f17975q.add(Integer.valueOf(codedInputStream2.m23999s()));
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
                if ((i9 & 16) == 16) {
                    this.f17974p = Collections.unmodifiableList(this.f17974p);
                }
                if ((i9 & 32) == 32) {
                    this.f17975q = Collections.unmodifiableList(this.f17975q);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17968j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if ((i9 & 16) == 16) {
            this.f17974p = Collections.unmodifiableList(this.f17974p);
        }
        if ((i9 & 32) == 32) {
            this.f17975q = Collections.unmodifiableList(this.f17975q);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17968j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.s$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6545s, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17979k;

        /* JADX INFO: renamed from: l */
        public int f17980l;

        /* JADX INFO: renamed from: m */
        public int f17981m;

        /* JADX INFO: renamed from: n */
        public boolean f17982n;

        /* JADX INFO: renamed from: o */
        public c f17983o = c.INV;

        /* JADX INFO: renamed from: p */
        public List<C6543q> f17984p = Collections.emptyList();

        /* JADX INFO: renamed from: q */
        public List<Integer> f17985q = Collections.emptyList();

        public b() {
            m20987z();
        }

        /* JADX INFO: renamed from: w */
        public static b m20986w() {
            return new b();
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6545s c6545s) {
            if (c6545s == C6545s.m20965K()) {
                return this;
            }
            if (c6545s.m20978U()) {
                m20990C(c6545s.m20970M());
            }
            if (c6545s.m20979V()) {
                m20991D(c6545s.m20971N());
            }
            if (c6545s.m20980X()) {
                m20992E(c6545s.m20972O());
            }
            if (c6545s.m20981Y()) {
                m20993F(c6545s.m20977T());
            }
            if (!c6545s.f17974p.isEmpty()) {
                if (this.f17984p.isEmpty()) {
                    this.f17984p = c6545s.f17974p;
                    this.f17979k &= -17;
                } else {
                    m20998y();
                    this.f17984p.addAll(c6545s.f17974p);
                }
            }
            if (!c6545s.f17975q.isEmpty()) {
                if (this.f17985q.isEmpty()) {
                    this.f17985q = c6545s.f17975q;
                    this.f17979k &= -33;
                } else {
                    m20997x();
                    this.f17985q.addAll(c6545s.f17975q);
                }
            }
            m24131r(c6545s);
            m24127m(m24126k().m23943b(c6545s.f17968j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6545s c6545s = null;
            try {
                try {
                    C6545s c6545sMo20071b = C6545s.f17967v.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6545sMo20071b != null) {
                        mo20094l(c6545sMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6545s c6545s2 = (C6545s) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6545s = c6545s2;
                        if (c6545s != null) {
                            mo20094l(c6545s);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6545s != null) {
                    mo20094l(c6545s);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: C */
        public b m20990C(int i9) {
            this.f17979k |= 1;
            this.f17980l = i9;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m20991D(int i9) {
            this.f17979k |= 2;
            this.f17981m = i9;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m20992E(boolean z9) {
            this.f17979k |= 4;
            this.f17982n = z9;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m20993F(c cVar) {
            cVar.getClass();
            this.f17979k |= 8;
            this.f17983o = cVar;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6545s build() {
            C6545s c6545sM20995u = m20995u();
            if (c6545sM20995u.isInitialized()) {
                return c6545sM20995u;
            }
            throw AbstractMessageLite2.a.m23919i(c6545sM20995u);
        }

        /* JADX INFO: renamed from: u */
        public C6545s m20995u() {
            C6545s c6545s = new C6545s(this);
            int i9 = this.f17979k;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6545s.f17970l = this.f17980l;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6545s.f17971m = this.f17981m;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6545s.f17972n = this.f17982n;
            if ((i9 & 8) == 8) {
                i10 |= 8;
            }
            c6545s.f17973o = this.f17983o;
            if ((this.f17979k & 16) == 16) {
                this.f17984p = Collections.unmodifiableList(this.f17984p);
                this.f17979k &= -17;
            }
            c6545s.f17974p = this.f17984p;
            if ((this.f17979k & 32) == 32) {
                this.f17985q = Collections.unmodifiableList(this.f17985q);
                this.f17979k &= -33;
            }
            c6545s.f17975q = this.f17985q;
            c6545s.f17969k = i10;
            return c6545s;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20986w().mo20094l(m20995u());
        }

        /* JADX INFO: renamed from: x */
        public final void m20997x() {
            if ((this.f17979k & 32) != 32) {
                this.f17985q = new ArrayList(this.f17985q);
                this.f17979k |= 32;
            }
        }

        /* JADX INFO: renamed from: y */
        public final void m20998y() {
            if ((this.f17979k & 16) != 16) {
                this.f17984p = new ArrayList(this.f17984p);
                this.f17979k |= 16;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m20987z() {
        }
    }
}
