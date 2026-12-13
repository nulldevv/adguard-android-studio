package p313d8;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.io.InputStream;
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

/* JADX INFO: renamed from: d8.r */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7974r extends GeneratedMessageLite2.d<C7974r> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: w */
    public static final C7974r f27152w;

    /* JADX INFO: renamed from: x */
    public static InterfaceC9292s<C7974r> f27153x = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f27154j;

    /* JADX INFO: renamed from: k */
    public int f27155k;

    /* JADX INFO: renamed from: l */
    public int f27156l;

    /* JADX INFO: renamed from: m */
    public int f27157m;

    /* JADX INFO: renamed from: n */
    public List<C7975s> f27158n;

    /* JADX INFO: renamed from: o */
    public C7973q f27159o;

    /* JADX INFO: renamed from: p */
    public int f27160p;

    /* JADX INFO: renamed from: q */
    public C7973q f27161q;

    /* JADX INFO: renamed from: r */
    public int f27162r;

    /* JADX INFO: renamed from: s */
    public List<C7958b> f27163s;

    /* JADX INFO: renamed from: t */
    public List<Integer> f27164t;

    /* JADX INFO: renamed from: u */
    public byte f27165u;

    /* JADX INFO: renamed from: v */
    public int f27166v;

    /* JADX INFO: renamed from: d8.r$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7974r> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7974r mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7974r(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7974r c7974r = new C7974r(true);
        f27152w = c7974r;
        c7974r.m27298k0();
    }

    /* JADX INFO: renamed from: R */
    public static C7974r m27297R() {
        return f27152w;
    }

    /* JADX INFO: renamed from: k0 */
    private void m27298k0() {
        this.f27156l = 6;
        this.f27157m = 0;
        this.f27158n = Collections.emptyList();
        this.f27159o = C7973q.m27194Y();
        this.f27160p = 0;
        this.f27161q = C7973q.m27194Y();
        this.f27162r = 0;
        this.f27163s = Collections.emptyList();
        this.f27164t = Collections.emptyList();
    }

    /* JADX INFO: renamed from: l0 */
    public static b m27299l0() {
        return b.m27327w();
    }

    /* JADX INFO: renamed from: m0 */
    public static b m27300m0(C7974r c7974r) {
        return m27299l0().mo26481l(c7974r);
    }

    /* JADX INFO: renamed from: o0 */
    public static C7974r m27301o0(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f27153x.mo33861b(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: O */
    public C7958b m27302O(int i10) {
        return this.f27163s.get(i10);
    }

    /* JADX INFO: renamed from: P */
    public int m27303P() {
        return this.f27163s.size();
    }

    /* JADX INFO: renamed from: Q */
    public List<C7958b> m27304Q() {
        return this.f27163s;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public C7974r mo26638a() {
        return f27152w;
    }

    /* JADX INFO: renamed from: T */
    public C7973q m27306T() {
        return this.f27161q;
    }

    /* JADX INFO: renamed from: U */
    public int m27307U() {
        return this.f27162r;
    }

    /* JADX INFO: renamed from: V */
    public int m27308V() {
        return this.f27156l;
    }

    /* JADX INFO: renamed from: W */
    public int m27309W() {
        return this.f27157m;
    }

    /* JADX INFO: renamed from: Y */
    public C7975s m27310Y(int i10) {
        return this.f27158n.get(i10);
    }

    /* JADX INFO: renamed from: Z */
    public int m27311Z() {
        return this.f27158n.size();
    }

    /* JADX INFO: renamed from: a0 */
    public List<C7975s> m27312a0() {
        return this.f27158n;
    }

    /* JADX INFO: renamed from: b0 */
    public C7973q m27313b0() {
        return this.f27159o;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27166v;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f27155k & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f27156l) : 0;
        if ((this.f27155k & 2) == 2) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f27157m);
        }
        for (int i11 = 0; i11 < this.f27158n.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(3, this.f27158n.get(i11));
        }
        if ((this.f27155k & 4) == 4) {
            iM33970o += CodedOutputStream2.m33974s(4, this.f27159o);
        }
        if ((this.f27155k & 8) == 8) {
            iM33970o += CodedOutputStream2.m33970o(5, this.f27160p);
        }
        if ((this.f27155k & 16) == 16) {
            iM33970o += CodedOutputStream2.m33974s(6, this.f27161q);
        }
        if ((this.f27155k & 32) == 32) {
            iM33970o += CodedOutputStream2.m33970o(7, this.f27162r);
        }
        for (int i12 = 0; i12 < this.f27163s.size(); i12++) {
            iM33970o += CodedOutputStream2.m33974s(8, this.f27163s.get(i12));
        }
        int iM33971p = 0;
        for (int i13 = 0; i13 < this.f27164t.size(); i13++) {
            iM33971p += CodedOutputStream2.m33971p(this.f27164t.get(i13).intValue());
        }
        int size = iM33970o + iM33971p + (m27315d0().size() * 2) + m34074t() + this.f27154j.size();
        this.f27166v = size;
        return size;
    }

    /* JADX INFO: renamed from: c0 */
    public int m27314c0() {
        return this.f27160p;
    }

    /* JADX INFO: renamed from: d0 */
    public List<Integer> m27315d0() {
        return this.f27164t;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7974r> mo26453e() {
        return f27153x;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m27316e0() {
        return (this.f27155k & 16) == 16;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f27155k & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f27156l);
        }
        if ((this.f27155k & 2) == 2) {
            codedOutputStream2.m33999a0(2, this.f27157m);
        }
        for (int i10 = 0; i10 < this.f27158n.size(); i10++) {
            codedOutputStream2.m34002d0(3, this.f27158n.get(i10));
        }
        if ((this.f27155k & 4) == 4) {
            codedOutputStream2.m34002d0(4, this.f27159o);
        }
        if ((this.f27155k & 8) == 8) {
            codedOutputStream2.m33999a0(5, this.f27160p);
        }
        if ((this.f27155k & 16) == 16) {
            codedOutputStream2.m34002d0(6, this.f27161q);
        }
        if ((this.f27155k & 32) == 32) {
            codedOutputStream2.m33999a0(7, this.f27162r);
        }
        for (int i11 = 0; i11 < this.f27163s.size(); i11++) {
            codedOutputStream2.m34002d0(8, this.f27163s.get(i11));
        }
        for (int i12 = 0; i12 < this.f27164t.size(); i12++) {
            codedOutputStream2.m33999a0(31, this.f27164t.get(i12).intValue());
        }
        aVarM34079y.m34081a(200, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f27154j);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m27317f0() {
        return (this.f27155k & 32) == 32;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m27318g0() {
        return (this.f27155k & 1) == 1;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m27319h0() {
        return (this.f27155k & 2) == 2;
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m27320i0() {
        return (this.f27155k & 4) == 4;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27165u;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m27319h0()) {
            this.f27165u = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m27311Z(); i10++) {
            if (!m27310Y(i10).isInitialized()) {
                this.f27165u = (byte) 0;
                return false;
            }
        }
        if (m27320i0() && !m27313b0().isInitialized()) {
            this.f27165u = (byte) 0;
            return false;
        }
        if (m27316e0() && !m27306T().isInitialized()) {
            this.f27165u = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < m27303P(); i11++) {
            if (!m27302O(i11).isInitialized()) {
                this.f27165u = (byte) 0;
                return false;
            }
        }
        if (m34073r()) {
            this.f27165u = (byte) 1;
            return true;
        }
        this.f27165u = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m27321j0() {
        return (this.f27155k & 8) == 8;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27299l0();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27300m0(this);
    }

    public C7974r(GeneratedMessageLite2.c<C7974r, ?> cVar) {
        super(cVar);
        this.f27165u = (byte) -1;
        this.f27166v = -1;
        this.f27154j = cVar.m34066k();
    }

    public C7974r(boolean z9) {
        this.f27165u = (byte) -1;
        this.f27166v = -1;
        this.f27154j = ByteString4.f36577e;
    }

    public C7974r(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        C7973q.c cVarMo26450b;
        this.f27165u = (byte) -1;
        this.f27166v = -1;
        m27298k0();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        int i10 = 0;
        while (!z9) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    switch (iM33915K) {
                        case 0:
                            break;
                        case 8:
                            this.f27155k |= 1;
                            this.f27156l = codedInputStream2.m33939s();
                            continue;
                        case 16:
                            this.f27155k |= 2;
                            this.f27157m = codedInputStream2.m33939s();
                            continue;
                        case 26:
                            if ((i10 & 4) != 4) {
                                this.f27158n = new ArrayList();
                                i10 |= 4;
                            }
                            this.f27158n.add((C7975s) codedInputStream2.m33941u(C7975s.f27178v, extensionRegistryLite2));
                            continue;
                        case 34:
                            cVarMo26450b = (this.f27155k & 4) == 4 ? this.f27159o.mo26450b() : null;
                            C7973q c7973q = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                            this.f27159o = c7973q;
                            if (cVarMo26450b != null) {
                                cVarMo26450b.mo26481l(c7973q);
                                this.f27159o = cVarMo26450b.m27280u();
                            }
                            this.f27155k |= 4;
                            continue;
                        case 40:
                            this.f27155k |= 8;
                            this.f27160p = codedInputStream2.m33939s();
                            continue;
                        case 50:
                            cVarMo26450b = (this.f27155k & 16) == 16 ? this.f27161q.mo26450b() : null;
                            C7973q c7973q2 = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                            this.f27161q = c7973q2;
                            if (cVarMo26450b != null) {
                                cVarMo26450b.mo26481l(c7973q2);
                                this.f27161q = cVarMo26450b.m27280u();
                            }
                            this.f27155k |= 16;
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.f27155k |= 32;
                            this.f27162r = codedInputStream2.m33939s();
                            continue;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            if ((i10 & 128) != 128) {
                                this.f27163s = new ArrayList();
                                i10 |= 128;
                            }
                            this.f27163s.add((C7958b) codedInputStream2.m33941u(C7958b.f26793p, extensionRegistryLite2));
                            continue;
                        case 248:
                            if ((i10 & 256) != 256) {
                                this.f27164t = new ArrayList();
                                i10 |= 256;
                            }
                            this.f27164t.add(Integer.valueOf(codedInputStream2.m33939s()));
                            continue;
                        case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                            int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 256) != 256 && codedInputStream2.m33927e() > 0) {
                                this.f27164t = new ArrayList();
                                i10 |= 256;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f27164t.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j);
                            continue;
                        default:
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((i10 & 4) == 4) {
                        this.f27158n = Collections.unmodifiableList(this.f27158n);
                    }
                    if ((i10 & 128) == 128) {
                        this.f27163s = Collections.unmodifiableList(this.f27163s);
                    }
                    if ((i10 & 256) == 256) {
                        this.f27164t = Collections.unmodifiableList(this.f27164t);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f27154j = bVarM33881r.m33900v();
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
        if ((i10 & 4) == 4) {
            this.f27158n = Collections.unmodifiableList(this.f27158n);
        }
        if ((i10 & 128) == 128) {
            this.f27163s = Collections.unmodifiableList(this.f27163s);
        }
        if ((i10 & 256) == 256) {
            this.f27164t = Collections.unmodifiableList(this.f27164t);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27154j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.r$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7974r, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f27167k;

        /* JADX INFO: renamed from: m */
        public int f27169m;

        /* JADX INFO: renamed from: p */
        public int f27172p;

        /* JADX INFO: renamed from: r */
        public int f27174r;

        /* JADX INFO: renamed from: l */
        public int f27168l = 6;

        /* JADX INFO: renamed from: n */
        public List<C7975s> f27170n = Collections.emptyList();

        /* JADX INFO: renamed from: o */
        public C7973q f27171o = C7973q.m27194Y();

        /* JADX INFO: renamed from: q */
        public C7973q f27173q = C7973q.m27194Y();

        /* JADX INFO: renamed from: s */
        public List<C7958b> f27175s = Collections.emptyList();

        /* JADX INFO: renamed from: t */
        public List<Integer> f27176t = Collections.emptyList();

        public b() {
            m27325A();
        }

        /* JADX INFO: renamed from: w */
        public static b m27327w() {
            return new b();
        }

        /* JADX INFO: renamed from: y */
        private void m27328y() {
            if ((this.f27167k & 4) != 4) {
                this.f27170n = new ArrayList(this.f27170n);
                this.f27167k |= 4;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m27329z() {
            if ((this.f27167k & 256) != 256) {
                this.f27176t = new ArrayList(this.f27176t);
                this.f27167k |= 256;
            }
        }

        /* JADX INFO: renamed from: B */
        public b m27330B(C7973q c7973q) {
            if ((this.f27167k & 32) != 32 || this.f27173q == C7973q.m27194Y()) {
                this.f27173q = c7973q;
            } else {
                this.f27173q = C7973q.m27197z0(this.f27173q).mo26481l(c7973q).m27280u();
            }
            this.f27167k |= 32;
            return this;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7974r c7974r) {
            if (c7974r == C7974r.m27297R()) {
                return this;
            }
            if (c7974r.m27318g0()) {
                m27335G(c7974r.m27308V());
            }
            if (c7974r.m27319h0()) {
                m27336H(c7974r.m27309W());
            }
            if (!c7974r.f27158n.isEmpty()) {
                if (this.f27170n.isEmpty()) {
                    this.f27170n = c7974r.f27158n;
                    this.f27167k &= -5;
                } else {
                    m27328y();
                    this.f27170n.addAll(c7974r.f27158n);
                }
            }
            if (c7974r.m27320i0()) {
                m27333E(c7974r.m27313b0());
            }
            if (c7974r.m27321j0()) {
                m27337I(c7974r.m27314c0());
            }
            if (c7974r.m27316e0()) {
                m27330B(c7974r.m27306T());
            }
            if (c7974r.m27317f0()) {
                m27334F(c7974r.m27307U());
            }
            if (!c7974r.f27163s.isEmpty()) {
                if (this.f27175s.isEmpty()) {
                    this.f27175s = c7974r.f27163s;
                    this.f27167k &= -129;
                } else {
                    m27341x();
                    this.f27175s.addAll(c7974r.f27163s);
                }
            }
            if (!c7974r.f27164t.isEmpty()) {
                if (this.f27176t.isEmpty()) {
                    this.f27176t = c7974r.f27164t;
                    this.f27167k &= -257;
                } else {
                    m27329z();
                    this.f27176t.addAll(c7974r.f27164t);
                }
            }
            m34071r(c7974r);
            m34067m(m34066k().m33883b(c7974r.f27154j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7974r c7974r = null;
            try {
                try {
                    C7974r c7974rMo26458d = C7974r.f27153x.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7974rMo26458d != null) {
                        mo26481l(c7974rMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7974r c7974r2 = (C7974r) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7974r = c7974r2;
                        if (c7974r != null) {
                            mo26481l(c7974r);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7974r != null) {
                    mo26481l(c7974r);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: E */
        public b m27333E(C7973q c7973q) {
            if ((this.f27167k & 8) != 8 || this.f27171o == C7973q.m27194Y()) {
                this.f27171o = c7973q;
            } else {
                this.f27171o = C7973q.m27197z0(this.f27171o).mo26481l(c7973q).m27280u();
            }
            this.f27167k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m27334F(int i10) {
            this.f27167k |= 64;
            this.f27174r = i10;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m27335G(int i10) {
            this.f27167k |= 1;
            this.f27168l = i10;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m27336H(int i10) {
            this.f27167k |= 2;
            this.f27169m = i10;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m27337I(int i10) {
            this.f27167k |= 16;
            this.f27172p = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7974r build() {
            C7974r c7974rM27339u = m27339u();
            if (c7974rM27339u.isInitialized()) {
                return c7974rM27339u;
            }
            throw AbstractMessageLite2.a.m33859i(c7974rM27339u);
        }

        /* JADX INFO: renamed from: u */
        public C7974r m27339u() {
            C7974r c7974r = new C7974r(this);
            int i10 = this.f27167k;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7974r.f27156l = this.f27168l;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7974r.f27157m = this.f27169m;
            if ((this.f27167k & 4) == 4) {
                this.f27170n = Collections.unmodifiableList(this.f27170n);
                this.f27167k &= -5;
            }
            c7974r.f27158n = this.f27170n;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c7974r.f27159o = this.f27171o;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            c7974r.f27160p = this.f27172p;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            c7974r.f27161q = this.f27173q;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c7974r.f27162r = this.f27174r;
            if ((this.f27167k & 128) == 128) {
                this.f27175s = Collections.unmodifiableList(this.f27175s);
                this.f27167k &= -129;
            }
            c7974r.f27163s = this.f27175s;
            if ((this.f27167k & 256) == 256) {
                this.f27176t = Collections.unmodifiableList(this.f27176t);
                this.f27167k &= -257;
            }
            c7974r.f27164t = this.f27176t;
            c7974r.f27155k = i11;
            return c7974r;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27327w().mo26481l(m27339u());
        }

        /* JADX INFO: renamed from: x */
        public final void m27341x() {
            if ((this.f27167k & 128) != 128) {
                this.f27175s = new ArrayList(this.f27175s);
                this.f27167k |= 128;
            }
        }

        /* JADX INFO: renamed from: A */
        private void m27325A() {
        }
    }
}
