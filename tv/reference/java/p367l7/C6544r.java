package p367l7;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.io.InputStream;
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
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.r */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6544r extends GeneratedMessageLite2.d<C6544r> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: w */
    public static final C6544r f17941w;

    /* JADX INFO: renamed from: x */
    public static Parser9<C6544r> f17942x = new a();

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17943j;

    /* JADX INFO: renamed from: k */
    public int f17944k;

    /* JADX INFO: renamed from: l */
    public int f17945l;

    /* JADX INFO: renamed from: m */
    public int f17946m;

    /* JADX INFO: renamed from: n */
    public List<C6545s> f17947n;

    /* JADX INFO: renamed from: o */
    public C6543q f17948o;

    /* JADX INFO: renamed from: p */
    public int f17949p;

    /* JADX INFO: renamed from: q */
    public C6543q f17950q;

    /* JADX INFO: renamed from: r */
    public int f17951r;

    /* JADX INFO: renamed from: s */
    public List<C6528b> f17952s;

    /* JADX INFO: renamed from: t */
    public List<Integer> f17953t;

    /* JADX INFO: renamed from: u */
    public byte f17954u;

    /* JADX INFO: renamed from: v */
    public int f17955v;

    /* JADX INFO: renamed from: l7.r$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6544r> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6544r mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6544r(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6544r c6544r = new C6544r(true);
        f17941w = c6544r;
        c6544r.m20911k0();
    }

    /* JADX INFO: renamed from: R */
    public static C6544r m20910R() {
        return f17941w;
    }

    /* JADX INFO: renamed from: k0 */
    private void m20911k0() {
        this.f17945l = 6;
        this.f17946m = 0;
        this.f17947n = Collections.emptyList();
        this.f17948o = C6543q.m20807Y();
        this.f17949p = 0;
        this.f17950q = C6543q.m20807Y();
        this.f17951r = 0;
        this.f17952s = Collections.emptyList();
        this.f17953t = Collections.emptyList();
    }

    /* JADX INFO: renamed from: l0 */
    public static b m20912l0() {
        return b.m20940w();
    }

    /* JADX INFO: renamed from: m0 */
    public static b m20913m0(C6544r c6544r) {
        return m20912l0().mo20094l(c6544r);
    }

    /* JADX INFO: renamed from: o0 */
    public static C6544r m20914o0(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f17942x.mo23922d(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: O */
    public C6528b m20915O(int i9) {
        return this.f17952s.get(i9);
    }

    /* JADX INFO: renamed from: P */
    public int m20916P() {
        return this.f17952s.size();
    }

    /* JADX INFO: renamed from: Q */
    public List<C6528b> m20917Q() {
        return this.f17952s;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public C6544r mo20251a() {
        return f17941w;
    }

    /* JADX INFO: renamed from: T */
    public C6543q m20919T() {
        return this.f17950q;
    }

    /* JADX INFO: renamed from: U */
    public int m20920U() {
        return this.f17951r;
    }

    /* JADX INFO: renamed from: V */
    public int m20921V() {
        return this.f17945l;
    }

    /* JADX INFO: renamed from: X */
    public int m20922X() {
        return this.f17946m;
    }

    /* JADX INFO: renamed from: Y */
    public C6545s m20923Y(int i9) {
        return this.f17947n.get(i9);
    }

    /* JADX INFO: renamed from: Z */
    public int m20924Z() {
        return this.f17947n.size();
    }

    /* JADX INFO: renamed from: a0 */
    public List<C6545s> m20925a0() {
        return this.f17947n;
    }

    /* JADX INFO: renamed from: b0 */
    public C6543q m20926b0() {
        return this.f17948o;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17955v;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17944k & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17945l) : 0;
        if ((this.f17944k & 2) == 2) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f17946m);
        }
        for (int i10 = 0; i10 < this.f17947n.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(3, this.f17947n.get(i10));
        }
        if ((this.f17944k & 4) == 4) {
            iM24030o += CodedOutputStream2.m24034s(4, this.f17948o);
        }
        if ((this.f17944k & 8) == 8) {
            iM24030o += CodedOutputStream2.m24030o(5, this.f17949p);
        }
        if ((this.f17944k & 16) == 16) {
            iM24030o += CodedOutputStream2.m24034s(6, this.f17950q);
        }
        if ((this.f17944k & 32) == 32) {
            iM24030o += CodedOutputStream2.m24030o(7, this.f17951r);
        }
        for (int i11 = 0; i11 < this.f17952s.size(); i11++) {
            iM24030o += CodedOutputStream2.m24034s(8, this.f17952s.get(i11));
        }
        int iM24031p = 0;
        for (int i12 = 0; i12 < this.f17953t.size(); i12++) {
            iM24031p += CodedOutputStream2.m24031p(this.f17953t.get(i12).intValue());
        }
        int size = iM24030o + iM24031p + (m20928d0().size() * 2) + m24134t() + this.f17943j.size();
        this.f17955v = size;
        return size;
    }

    /* JADX INFO: renamed from: c0 */
    public int m20927c0() {
        return this.f17949p;
    }

    /* JADX INFO: renamed from: d0 */
    public List<Integer> m20928d0() {
        return this.f17953t;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6544r> mo20066e() {
        return f17942x;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m20929e0() {
        return (this.f17944k & 16) == 16;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17944k & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f17945l);
        }
        if ((this.f17944k & 2) == 2) {
            codedOutputStream2.m24059a0(2, this.f17946m);
        }
        for (int i9 = 0; i9 < this.f17947n.size(); i9++) {
            codedOutputStream2.m24062d0(3, this.f17947n.get(i9));
        }
        if ((this.f17944k & 4) == 4) {
            codedOutputStream2.m24062d0(4, this.f17948o);
        }
        if ((this.f17944k & 8) == 8) {
            codedOutputStream2.m24059a0(5, this.f17949p);
        }
        if ((this.f17944k & 16) == 16) {
            codedOutputStream2.m24062d0(6, this.f17950q);
        }
        if ((this.f17944k & 32) == 32) {
            codedOutputStream2.m24059a0(7, this.f17951r);
        }
        for (int i10 = 0; i10 < this.f17952s.size(); i10++) {
            codedOutputStream2.m24062d0(8, this.f17952s.get(i10));
        }
        for (int i11 = 0; i11 < this.f17953t.size(); i11++) {
            codedOutputStream2.m24059a0(31, this.f17953t.get(i11).intValue());
        }
        aVarM24139y.m24141a(200, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17943j);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m20930f0() {
        return (this.f17944k & 32) == 32;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m20931g0() {
        return (this.f17944k & 1) == 1;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m20932h0() {
        return (this.f17944k & 2) == 2;
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m20933i0() {
        return (this.f17944k & 4) == 4;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17954u;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m20932h0()) {
            this.f17954u = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20924Z(); i9++) {
            if (!m20923Y(i9).isInitialized()) {
                this.f17954u = (byte) 0;
                return false;
            }
        }
        if (m20933i0() && !m20926b0().isInitialized()) {
            this.f17954u = (byte) 0;
            return false;
        }
        if (m20929e0() && !m20919T().isInitialized()) {
            this.f17954u = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m20916P(); i10++) {
            if (!m20915O(i10).isInitialized()) {
                this.f17954u = (byte) 0;
                return false;
            }
        }
        if (m24133s()) {
            this.f17954u = (byte) 1;
            return true;
        }
        this.f17954u = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m20934j0() {
        return (this.f17944k & 8) == 8;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20912l0();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20913m0(this);
    }

    public C6544r(GeneratedMessageLite2.c<C6544r, ?> cVar) {
        super(cVar);
        this.f17954u = (byte) -1;
        this.f17955v = -1;
        this.f17943j = cVar.m24126k();
    }

    public C6544r(boolean z9) {
        this.f17954u = (byte) -1;
        this.f17955v = -1;
        this.f17943j = ByteString4.f20256e;
    }

    public C6544r(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        C6543q.c cVarMo20063b;
        this.f17954u = (byte) -1;
        this.f17955v = -1;
        m20911k0();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        int i9 = 0;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    switch (iM23975K) {
                        case 0:
                            break;
                        case 8:
                            this.f17944k |= 1;
                            this.f17945l = codedInputStream2.m23999s();
                            continue;
                        case 16:
                            this.f17944k |= 2;
                            this.f17946m = codedInputStream2.m23999s();
                            continue;
                        case 26:
                            if ((i9 & 4) != 4) {
                                this.f17947n = new ArrayList();
                                i9 |= 4;
                            }
                            this.f17947n.add((C6545s) codedInputStream2.m24001u(C6545s.f17967v, extensionRegistryLite2));
                            continue;
                        case 34:
                            cVarMo20063b = (this.f17944k & 4) == 4 ? this.f17948o.mo20063b() : null;
                            C6543q c6543q = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                            this.f17948o = c6543q;
                            if (cVarMo20063b != null) {
                                cVarMo20063b.mo20094l(c6543q);
                                this.f17948o = cVarMo20063b.m20893u();
                            }
                            this.f17944k |= 4;
                            continue;
                        case 40:
                            this.f17944k |= 8;
                            this.f17949p = codedInputStream2.m23999s();
                            continue;
                        case 50:
                            cVarMo20063b = (this.f17944k & 16) == 16 ? this.f17950q.mo20063b() : null;
                            C6543q c6543q2 = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                            this.f17950q = c6543q2;
                            if (cVarMo20063b != null) {
                                cVarMo20063b.mo20094l(c6543q2);
                                this.f17950q = cVarMo20063b.m20893u();
                            }
                            this.f17944k |= 16;
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.f17944k |= 32;
                            this.f17951r = codedInputStream2.m23999s();
                            continue;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            if ((i9 & 128) != 128) {
                                this.f17952s = new ArrayList();
                                i9 |= 128;
                            }
                            this.f17952s.add((C6528b) codedInputStream2.m24001u(C6528b.f17582p, extensionRegistryLite2));
                            continue;
                        case 248:
                            if ((i9 & 256) != 256) {
                                this.f17953t = new ArrayList();
                                i9 |= 256;
                            }
                            this.f17953t.add(Integer.valueOf(codedInputStream2.m23999s()));
                            continue;
                        case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                            int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                            if ((i9 & 256) != 256 && codedInputStream2.m23987e() > 0) {
                                this.f17953t = new ArrayList();
                                i9 |= 256;
                            }
                            while (codedInputStream2.m23987e() > 0) {
                                this.f17953t.add(Integer.valueOf(codedInputStream2.m23999s()));
                            }
                            codedInputStream2.m23989i(iM23990j);
                            continue;
                        default:
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((i9 & 4) == 4) {
                        this.f17947n = Collections.unmodifiableList(this.f17947n);
                    }
                    if ((i9 & 128) == 128) {
                        this.f17952s = Collections.unmodifiableList(this.f17952s);
                    }
                    if ((i9 & 256) == 256) {
                        this.f17953t = Collections.unmodifiableList(this.f17953t);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17943j = bVarM23941r.m23960u();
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
        if ((i9 & 4) == 4) {
            this.f17947n = Collections.unmodifiableList(this.f17947n);
        }
        if ((i9 & 128) == 128) {
            this.f17952s = Collections.unmodifiableList(this.f17952s);
        }
        if ((i9 & 256) == 256) {
            this.f17953t = Collections.unmodifiableList(this.f17953t);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17943j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.r$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6544r, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f17956k;

        /* JADX INFO: renamed from: m */
        public int f17958m;

        /* JADX INFO: renamed from: p */
        public int f17961p;

        /* JADX INFO: renamed from: r */
        public int f17963r;

        /* JADX INFO: renamed from: l */
        public int f17957l = 6;

        /* JADX INFO: renamed from: n */
        public List<C6545s> f17959n = Collections.emptyList();

        /* JADX INFO: renamed from: o */
        public C6543q f17960o = C6543q.m20807Y();

        /* JADX INFO: renamed from: q */
        public C6543q f17962q = C6543q.m20807Y();

        /* JADX INFO: renamed from: s */
        public List<C6528b> f17964s = Collections.emptyList();

        /* JADX INFO: renamed from: t */
        public List<Integer> f17965t = Collections.emptyList();

        public b() {
            m20938A();
        }

        /* JADX INFO: renamed from: w */
        public static b m20940w() {
            return new b();
        }

        /* JADX INFO: renamed from: y */
        private void m20941y() {
            if ((this.f17956k & 4) != 4) {
                this.f17959n = new ArrayList(this.f17959n);
                this.f17956k |= 4;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m20942z() {
            if ((this.f17956k & 256) != 256) {
                this.f17965t = new ArrayList(this.f17965t);
                this.f17956k |= 256;
            }
        }

        /* JADX INFO: renamed from: B */
        public b m20943B(C6543q c6543q) {
            if ((this.f17956k & 32) != 32 || this.f17962q == C6543q.m20807Y()) {
                this.f17962q = c6543q;
            } else {
                this.f17962q = C6543q.m20810z0(this.f17962q).mo20094l(c6543q).m20893u();
            }
            this.f17956k |= 32;
            return this;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6544r c6544r) {
            if (c6544r == C6544r.m20910R()) {
                return this;
            }
            if (c6544r.m20931g0()) {
                m20948G(c6544r.m20921V());
            }
            if (c6544r.m20932h0()) {
                m20949H(c6544r.m20922X());
            }
            if (!c6544r.f17947n.isEmpty()) {
                if (this.f17959n.isEmpty()) {
                    this.f17959n = c6544r.f17947n;
                    this.f17956k &= -5;
                } else {
                    m20941y();
                    this.f17959n.addAll(c6544r.f17947n);
                }
            }
            if (c6544r.m20933i0()) {
                m20946E(c6544r.m20926b0());
            }
            if (c6544r.m20934j0()) {
                m20950I(c6544r.m20927c0());
            }
            if (c6544r.m20929e0()) {
                m20943B(c6544r.m20919T());
            }
            if (c6544r.m20930f0()) {
                m20947F(c6544r.m20920U());
            }
            if (!c6544r.f17952s.isEmpty()) {
                if (this.f17964s.isEmpty()) {
                    this.f17964s = c6544r.f17952s;
                    this.f17956k &= -129;
                } else {
                    m20954x();
                    this.f17964s.addAll(c6544r.f17952s);
                }
            }
            if (!c6544r.f17953t.isEmpty()) {
                if (this.f17965t.isEmpty()) {
                    this.f17965t = c6544r.f17953t;
                    this.f17956k &= -257;
                } else {
                    m20942z();
                    this.f17965t.addAll(c6544r.f17953t);
                }
            }
            m24131r(c6544r);
            m24127m(m24126k().m23943b(c6544r.f17943j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6544r c6544r = null;
            try {
                try {
                    C6544r c6544rMo20071b = C6544r.f17942x.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6544rMo20071b != null) {
                        mo20094l(c6544rMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6544r c6544r2 = (C6544r) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6544r = c6544r2;
                        if (c6544r != null) {
                            mo20094l(c6544r);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6544r != null) {
                    mo20094l(c6544r);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: E */
        public b m20946E(C6543q c6543q) {
            if ((this.f17956k & 8) != 8 || this.f17960o == C6543q.m20807Y()) {
                this.f17960o = c6543q;
            } else {
                this.f17960o = C6543q.m20810z0(this.f17960o).mo20094l(c6543q).m20893u();
            }
            this.f17956k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m20947F(int i9) {
            this.f17956k |= 64;
            this.f17963r = i9;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m20948G(int i9) {
            this.f17956k |= 1;
            this.f17957l = i9;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m20949H(int i9) {
            this.f17956k |= 2;
            this.f17958m = i9;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m20950I(int i9) {
            this.f17956k |= 16;
            this.f17961p = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6544r build() {
            C6544r c6544rM20952u = m20952u();
            if (c6544rM20952u.isInitialized()) {
                return c6544rM20952u;
            }
            throw AbstractMessageLite2.a.m23919i(c6544rM20952u);
        }

        /* JADX INFO: renamed from: u */
        public C6544r m20952u() {
            C6544r c6544r = new C6544r(this);
            int i9 = this.f17956k;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6544r.f17945l = this.f17957l;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6544r.f17946m = this.f17958m;
            if ((this.f17956k & 4) == 4) {
                this.f17959n = Collections.unmodifiableList(this.f17959n);
                this.f17956k &= -5;
            }
            c6544r.f17947n = this.f17959n;
            if ((i9 & 8) == 8) {
                i10 |= 4;
            }
            c6544r.f17948o = this.f17960o;
            if ((i9 & 16) == 16) {
                i10 |= 8;
            }
            c6544r.f17949p = this.f17961p;
            if ((i9 & 32) == 32) {
                i10 |= 16;
            }
            c6544r.f17950q = this.f17962q;
            if ((i9 & 64) == 64) {
                i10 |= 32;
            }
            c6544r.f17951r = this.f17963r;
            if ((this.f17956k & 128) == 128) {
                this.f17964s = Collections.unmodifiableList(this.f17964s);
                this.f17956k &= -129;
            }
            c6544r.f17952s = this.f17964s;
            if ((this.f17956k & 256) == 256) {
                this.f17965t = Collections.unmodifiableList(this.f17965t);
                this.f17956k &= -257;
            }
            c6544r.f17953t = this.f17965t;
            c6544r.f17944k = i10;
            return c6544r;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20940w().mo20094l(m20952u());
        }

        /* JADX INFO: renamed from: x */
        public final void m20954x() {
            if ((this.f17956k & 128) != 128) {
                this.f17964s = new ArrayList(this.f17964s);
                this.f17956k |= 128;
            }
        }

        /* JADX INFO: renamed from: A */
        private void m20938A() {
        }
    }
}
