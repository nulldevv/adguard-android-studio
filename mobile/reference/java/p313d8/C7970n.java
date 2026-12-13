package p313d8;

import androidx.recyclerview.widget.ItemTouchHelper;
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
import p390k8.InvalidProtocolBufferException2;
import p390k8.MessageLiteOrBuilder2;

/* JADX INFO: renamed from: d8.n */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7970n extends GeneratedMessageLite2.d<C7970n> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: C */
    public static final C7970n f27038C;

    /* JADX INFO: renamed from: D */
    public static InterfaceC9292s<C7970n> f27039D = new a();

    /* JADX INFO: renamed from: A */
    public byte f27040A;

    /* JADX INFO: renamed from: B */
    public int f27041B;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f27042j;

    /* JADX INFO: renamed from: k */
    public int f27043k;

    /* JADX INFO: renamed from: l */
    public int f27044l;

    /* JADX INFO: renamed from: m */
    public int f27045m;

    /* JADX INFO: renamed from: n */
    public int f27046n;

    /* JADX INFO: renamed from: o */
    public C7973q f27047o;

    /* JADX INFO: renamed from: p */
    public int f27048p;

    /* JADX INFO: renamed from: q */
    public List<C7975s> f27049q;

    /* JADX INFO: renamed from: r */
    public C7973q f27050r;

    /* JADX INFO: renamed from: s */
    public int f27051s;

    /* JADX INFO: renamed from: t */
    public List<C7973q> f27052t;

    /* JADX INFO: renamed from: u */
    public List<Integer> f27053u;

    /* JADX INFO: renamed from: v */
    public int f27054v;

    /* JADX INFO: renamed from: w */
    public C7977u f27055w;

    /* JADX INFO: renamed from: x */
    public int f27056x;

    /* JADX INFO: renamed from: y */
    public int f27057y;

    /* JADX INFO: renamed from: z */
    public List<Integer> f27058z;

    /* JADX INFO: renamed from: d8.n$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7970n> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7970n mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7970n(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7970n c7970n = new C7970n(true);
        f27038C = c7970n;
        c7970n.m27050z0();
    }

    /* JADX INFO: renamed from: A0 */
    public static b m27028A0() {
        return b.m27086w();
    }

    /* JADX INFO: renamed from: B0 */
    public static b m27030B0(C7970n c7970n) {
        return m27028A0().mo26481l(c7970n);
    }

    /* JADX INFO: renamed from: Z */
    public static C7970n m27049Z() {
        return f27038C;
    }

    /* JADX INFO: renamed from: z0 */
    private void m27050z0() {
        this.f27044l = 518;
        this.f27045m = 2054;
        this.f27046n = 0;
        this.f27047o = C7973q.m27194Y();
        this.f27048p = 0;
        this.f27049q = Collections.emptyList();
        this.f27050r = C7973q.m27194Y();
        this.f27051s = 0;
        this.f27052t = Collections.emptyList();
        this.f27053u = Collections.emptyList();
        this.f27055w = C7977u.m27422I();
        this.f27056x = 0;
        this.f27057y = 0;
        this.f27058z = Collections.emptyList();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m27028A0();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m27030B0(this);
    }

    /* JADX INFO: renamed from: U */
    public C7973q m27053U(int i10) {
        return this.f27052t.get(i10);
    }

    /* JADX INFO: renamed from: V */
    public int m27054V() {
        return this.f27052t.size();
    }

    /* JADX INFO: renamed from: W */
    public List<Integer> m27055W() {
        return this.f27053u;
    }

    /* JADX INFO: renamed from: Y */
    public List<C7973q> m27056Y() {
        return this.f27052t;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public C7970n mo26638a() {
        return f27038C;
    }

    /* JADX INFO: renamed from: b0 */
    public int m27058b0() {
        return this.f27044l;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f27041B;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f27043k & 2) == 2 ? CodedOutputStream2.m33970o(1, this.f27045m) : 0;
        if ((this.f27043k & 4) == 4) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f27046n);
        }
        if ((this.f27043k & 8) == 8) {
            iM33970o += CodedOutputStream2.m33974s(3, this.f27047o);
        }
        for (int i11 = 0; i11 < this.f27049q.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(4, this.f27049q.get(i11));
        }
        if ((this.f27043k & 32) == 32) {
            iM33970o += CodedOutputStream2.m33974s(5, this.f27050r);
        }
        if ((this.f27043k & 128) == 128) {
            iM33970o += CodedOutputStream2.m33974s(6, this.f27055w);
        }
        if ((this.f27043k & 256) == 256) {
            iM33970o += CodedOutputStream2.m33970o(7, this.f27056x);
        }
        if ((this.f27043k & 512) == 512) {
            iM33970o += CodedOutputStream2.m33970o(8, this.f27057y);
        }
        if ((this.f27043k & 16) == 16) {
            iM33970o += CodedOutputStream2.m33970o(9, this.f27048p);
        }
        if ((this.f27043k & 64) == 64) {
            iM33970o += CodedOutputStream2.m33970o(10, this.f27051s);
        }
        if ((this.f27043k & 1) == 1) {
            iM33970o += CodedOutputStream2.m33970o(11, this.f27044l);
        }
        for (int i12 = 0; i12 < this.f27052t.size(); i12++) {
            iM33970o += CodedOutputStream2.m33974s(12, this.f27052t.get(i12));
        }
        int iM33971p = 0;
        for (int i13 = 0; i13 < this.f27053u.size(); i13++) {
            iM33971p += CodedOutputStream2.m33971p(this.f27053u.get(i13).intValue());
        }
        int iM33971p2 = iM33970o + iM33971p;
        if (!m27055W().isEmpty()) {
            iM33971p2 = iM33971p2 + 1 + CodedOutputStream2.m33971p(iM33971p);
        }
        this.f27054v = iM33971p;
        int iM33971p3 = 0;
        for (int i14 = 0; i14 < this.f27058z.size(); i14++) {
            iM33971p3 += CodedOutputStream2.m33971p(this.f27058z.get(i14).intValue());
        }
        int size = iM33971p2 + iM33971p3 + (m27071o0().size() * 2) + m34074t() + this.f27042j.size();
        this.f27041B = size;
        return size;
    }

    /* JADX INFO: renamed from: c0 */
    public int m27059c0() {
        return this.f27056x;
    }

    /* JADX INFO: renamed from: d0 */
    public int m27060d0() {
        return this.f27046n;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7970n> mo26453e() {
        return f27039D;
    }

    /* JADX INFO: renamed from: e0 */
    public int m27061e0() {
        return this.f27045m;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f27043k & 2) == 2) {
            codedOutputStream2.m33999a0(1, this.f27045m);
        }
        if ((this.f27043k & 4) == 4) {
            codedOutputStream2.m33999a0(2, this.f27046n);
        }
        if ((this.f27043k & 8) == 8) {
            codedOutputStream2.m34002d0(3, this.f27047o);
        }
        for (int i10 = 0; i10 < this.f27049q.size(); i10++) {
            codedOutputStream2.m34002d0(4, this.f27049q.get(i10));
        }
        if ((this.f27043k & 32) == 32) {
            codedOutputStream2.m34002d0(5, this.f27050r);
        }
        if ((this.f27043k & 128) == 128) {
            codedOutputStream2.m34002d0(6, this.f27055w);
        }
        if ((this.f27043k & 256) == 256) {
            codedOutputStream2.m33999a0(7, this.f27056x);
        }
        if ((this.f27043k & 512) == 512) {
            codedOutputStream2.m33999a0(8, this.f27057y);
        }
        if ((this.f27043k & 16) == 16) {
            codedOutputStream2.m33999a0(9, this.f27048p);
        }
        if ((this.f27043k & 64) == 64) {
            codedOutputStream2.m33999a0(10, this.f27051s);
        }
        if ((this.f27043k & 1) == 1) {
            codedOutputStream2.m33999a0(11, this.f27044l);
        }
        for (int i11 = 0; i11 < this.f27052t.size(); i11++) {
            codedOutputStream2.m34002d0(12, this.f27052t.get(i11));
        }
        if (m27055W().size() > 0) {
            codedOutputStream2.m34013o0(106);
            codedOutputStream2.m34013o0(this.f27054v);
        }
        for (int i12 = 0; i12 < this.f27053u.size(); i12++) {
            codedOutputStream2.m34000b0(this.f27053u.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f27058z.size(); i13++) {
            codedOutputStream2.m33999a0(31, this.f27058z.get(i13).intValue());
        }
        aVarM34079y.m34081a(19000, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f27042j);
    }

    /* JADX INFO: renamed from: f0 */
    public C7973q m27062f0() {
        return this.f27050r;
    }

    /* JADX INFO: renamed from: g0 */
    public int m27063g0() {
        return this.f27051s;
    }

    /* JADX INFO: renamed from: h0 */
    public C7973q m27064h0() {
        return this.f27047o;
    }

    /* JADX INFO: renamed from: i0 */
    public int m27065i0() {
        return this.f27048p;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f27040A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m27074r0()) {
            this.f27040A = (byte) 0;
            return false;
        }
        if (m27078v0() && !m27064h0().isInitialized()) {
            this.f27040A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m27069m0(); i10++) {
            if (!m27068l0(i10).isInitialized()) {
                this.f27040A = (byte) 0;
                return false;
            }
        }
        if (m27076t0() && !m27062f0().isInitialized()) {
            this.f27040A = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < m27054V(); i11++) {
            if (!m27053U(i11).isInitialized()) {
                this.f27040A = (byte) 0;
                return false;
            }
        }
        if (m27081y0() && !m27067k0().isInitialized()) {
            this.f27040A = (byte) 0;
            return false;
        }
        if (m34073r()) {
            this.f27040A = (byte) 1;
            return true;
        }
        this.f27040A = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public int m27066j0() {
        return this.f27057y;
    }

    /* JADX INFO: renamed from: k0 */
    public C7977u m27067k0() {
        return this.f27055w;
    }

    /* JADX INFO: renamed from: l0 */
    public C7975s m27068l0(int i10) {
        return this.f27049q.get(i10);
    }

    /* JADX INFO: renamed from: m0 */
    public int m27069m0() {
        return this.f27049q.size();
    }

    /* JADX INFO: renamed from: n0 */
    public List<C7975s> m27070n0() {
        return this.f27049q;
    }

    /* JADX INFO: renamed from: o0 */
    public List<Integer> m27071o0() {
        return this.f27058z;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m27072p0() {
        return (this.f27043k & 1) == 1;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m27073q0() {
        return (this.f27043k & 256) == 256;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m27074r0() {
        return (this.f27043k & 4) == 4;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m27075s0() {
        return (this.f27043k & 2) == 2;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m27076t0() {
        return (this.f27043k & 32) == 32;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m27077u0() {
        return (this.f27043k & 64) == 64;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m27078v0() {
        return (this.f27043k & 8) == 8;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m27079w0() {
        return (this.f27043k & 16) == 16;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m27080x0() {
        return (this.f27043k & 512) == 512;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m27081y0() {
        return (this.f27043k & 128) == 128;
    }

    public C7970n(GeneratedMessageLite2.c<C7970n, ?> cVar) {
        super(cVar);
        this.f27054v = -1;
        this.f27040A = (byte) -1;
        this.f27041B = -1;
        this.f27042j = cVar.m34066k();
    }

    public C7970n(boolean z9) {
        this.f27054v = -1;
        this.f27040A = (byte) -1;
        this.f27041B = -1;
        this.f27042j = ByteString4.f36577e;
    }

    public C7970n(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f27054v = -1;
        this.f27040A = (byte) -1;
        this.f27041B = -1;
        m27050z0();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z9 = false;
        int i10 = 0;
        while (!z9) {
            try {
                try {
                    try {
                        int iM33915K = codedInputStream2.m33915K();
                        switch (iM33915K) {
                            case 0:
                                break;
                            case 8:
                                this.f27043k |= 2;
                                this.f27045m = codedInputStream2.m33939s();
                                continue;
                            case 16:
                                this.f27043k |= 4;
                                this.f27046n = codedInputStream2.m33939s();
                                continue;
                            case 26:
                                C7973q.c cVarM27199B0 = (this.f27043k & 8) == 8 ? this.f27047o.mo26450b() : null;
                                C7973q c7973q = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                                this.f27047o = c7973q;
                                if (cVarM27199B0 != null) {
                                    cVarM27199B0.mo26481l(c7973q);
                                    this.f27047o = cVarM27199B0.m27280u();
                                }
                                this.f27043k |= 8;
                                continue;
                            case 34:
                                int i11 = (i10 == true ? 1 : 0) & 32;
                                i10 = i10;
                                if (i11 != 32) {
                                    this.f27049q = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 32;
                                }
                                this.f27049q.add((C7975s) codedInputStream2.m33941u(C7975s.f27178v, extensionRegistryLite2));
                                continue;
                            case 42:
                                C7973q.c cVarM27199B1 = (this.f27043k & 32) == 32 ? this.f27050r.mo26450b() : null;
                                C7973q c7973q2 = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                                this.f27050r = c7973q2;
                                if (cVarM27199B1 != null) {
                                    cVarM27199B1.mo26481l(c7973q2);
                                    this.f27050r = cVarM27199B1.m27280u();
                                }
                                this.f27043k |= 32;
                                continue;
                            case 50:
                                C7977u.b bVarM27440b0 = (this.f27043k & 128) == 128 ? this.f27055w.mo26450b() : null;
                                C7977u c7977u = (C7977u) codedInputStream2.m33941u(C7977u.f27210u, extensionRegistryLite2);
                                this.f27055w = c7977u;
                                if (bVarM27440b0 != null) {
                                    bVarM27440b0.mo26481l(c7977u);
                                    this.f27055w = bVarM27440b0.m27452u();
                                }
                                this.f27043k |= 128;
                                continue;
                            case SyslogConstants.LOG_NEWS /* 56 */:
                                this.f27043k |= 256;
                                this.f27056x = codedInputStream2.m33939s();
                                continue;
                            case 64:
                                this.f27043k |= 512;
                                this.f27057y = codedInputStream2.m33939s();
                                continue;
                            case SyslogConstants.LOG_CRON /* 72 */:
                                this.f27043k |= 16;
                                this.f27048p = codedInputStream2.m33939s();
                                continue;
                            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                this.f27043k |= 64;
                                this.f27051s = codedInputStream2.m33939s();
                                continue;
                            case SyslogConstants.LOG_FTP /* 88 */:
                                this.f27043k |= 1;
                                this.f27044l = codedInputStream2.m33939s();
                                continue;
                            case 98:
                                int i12 = (i10 == true ? 1 : 0) & 256;
                                i10 = i10;
                                if (i12 != 256) {
                                    this.f27052t = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 256;
                                }
                                this.f27052t.add((C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2));
                                continue;
                            case 104:
                                int i13 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i13 != 512) {
                                    this.f27053u = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                this.f27053u.add(Integer.valueOf(codedInputStream2.m33939s()));
                                continue;
                            case 106:
                                int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                                int i14 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i14 != 512) {
                                    i10 = i10;
                                    if (codedInputStream2.m33927e() > 0) {
                                        this.f27053u = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (codedInputStream2.m33927e() > 0) {
                                    this.f27053u.add(Integer.valueOf(codedInputStream2.m33939s()));
                                }
                                codedInputStream2.m33929i(iM33930j);
                                continue;
                            case 248:
                                int i15 = (i10 == true ? 1 : 0) & 8192;
                                i10 = i10;
                                if (i15 != 8192) {
                                    this.f27058z = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 8192;
                                }
                                this.f27058z.add(Integer.valueOf(codedInputStream2.m33939s()));
                                continue;
                            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                int iM33930j2 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                                int i16 = (i10 == true ? 1 : 0) & 8192;
                                i10 = i10;
                                if (i16 != 8192) {
                                    i10 = i10;
                                    if (codedInputStream2.m33927e() > 0) {
                                        this.f27058z = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 8192;
                                    }
                                }
                                while (codedInputStream2.m33927e() > 0) {
                                    this.f27058z.add(Integer.valueOf(codedInputStream2.m33939s()));
                                }
                                codedInputStream2.m33929i(iM33930j2);
                                continue;
                            default:
                                if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                    break;
                                }
                                break;
                        }
                        z9 = true;
                    } catch (IOException e10) {
                        throw new InvalidProtocolBufferException2(e10.getMessage()).m34102i(this);
                    }
                } catch (InvalidProtocolBufferException2 e11) {
                    throw e11.m34102i(this);
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f27049q = Collections.unmodifiableList(this.f27049q);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f27052t = Collections.unmodifiableList(this.f27052t);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f27053u = Collections.unmodifiableList(this.f27053u);
                }
                if (((i10 == true ? 1 : 0) & 8192) == 8192) {
                    this.f27058z = Collections.unmodifiableList(this.f27058z);
                }
                try {
                    codedOutputStream2M33955J.m33982I();
                } catch (IOException unused) {
                } finally {
                    this.f27042j = bVarM33881r.m33900v();
                }
                mo34064l();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f27049q = Collections.unmodifiableList(this.f27049q);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f27052t = Collections.unmodifiableList(this.f27052t);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f27053u = Collections.unmodifiableList(this.f27053u);
        }
        if (((i10 == true ? 1 : 0) & 8192) == 8192) {
            this.f27058z = Collections.unmodifiableList(this.f27058z);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f27042j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.n$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7970n, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f27059k;

        /* JADX INFO: renamed from: n */
        public int f27062n;

        /* JADX INFO: renamed from: p */
        public int f27064p;

        /* JADX INFO: renamed from: s */
        public int f27067s;

        /* JADX INFO: renamed from: w */
        public int f27071w;

        /* JADX INFO: renamed from: x */
        public int f27072x;

        /* JADX INFO: renamed from: l */
        public int f27060l = 518;

        /* JADX INFO: renamed from: m */
        public int f27061m = 2054;

        /* JADX INFO: renamed from: o */
        public C7973q f27063o = C7973q.m27194Y();

        /* JADX INFO: renamed from: q */
        public List<C7975s> f27065q = Collections.emptyList();

        /* JADX INFO: renamed from: r */
        public C7973q f27066r = C7973q.m27194Y();

        /* JADX INFO: renamed from: t */
        public List<C7973q> f27068t = Collections.emptyList();

        /* JADX INFO: renamed from: u */
        public List<Integer> f27069u = Collections.emptyList();

        /* JADX INFO: renamed from: v */
        public C7977u f27070v = C7977u.m27422I();

        /* JADX INFO: renamed from: y */
        public List<Integer> f27073y = Collections.emptyList();

        public b() {
            m27084B();
        }

        /* JADX INFO: renamed from: A */
        private void m27083A() {
            if ((this.f27059k & 8192) != 8192) {
                this.f27073y = new ArrayList(this.f27073y);
                this.f27059k |= 8192;
            }
        }

        /* JADX INFO: renamed from: w */
        public static b m27086w() {
            return new b();
        }

        /* JADX INFO: renamed from: x */
        private void m27087x() {
            if ((this.f27059k & 512) != 512) {
                this.f27069u = new ArrayList(this.f27069u);
                this.f27059k |= 512;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m27088y() {
            if ((this.f27059k & 256) != 256) {
                this.f27068t = new ArrayList(this.f27068t);
                this.f27059k |= 256;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m27089z() {
            if ((this.f27059k & 32) != 32) {
                this.f27065q = new ArrayList(this.f27065q);
                this.f27059k |= 32;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7970n c7970n) {
            if (c7970n == C7970n.m27049Z()) {
                return this;
            }
            if (c7970n.m27072p0()) {
                m27095H(c7970n.m27058b0());
            }
            if (c7970n.m27075s0()) {
                m27098K(c7970n.m27061e0());
            }
            if (c7970n.m27074r0()) {
                m27097J(c7970n.m27060d0());
            }
            if (c7970n.m27078v0()) {
                m27093F(c7970n.m27064h0());
            }
            if (c7970n.m27079w0()) {
                m27100M(c7970n.m27065i0());
            }
            if (!c7970n.f27049q.isEmpty()) {
                if (this.f27065q.isEmpty()) {
                    this.f27065q = c7970n.f27049q;
                    this.f27059k &= -33;
                } else {
                    m27089z();
                    this.f27065q.addAll(c7970n.f27049q);
                }
            }
            if (c7970n.m27076t0()) {
                m27092E(c7970n.m27062f0());
            }
            if (c7970n.m27077u0()) {
                m27099L(c7970n.m27063g0());
            }
            if (!c7970n.f27052t.isEmpty()) {
                if (this.f27068t.isEmpty()) {
                    this.f27068t = c7970n.f27052t;
                    this.f27059k &= -257;
                } else {
                    m27088y();
                    this.f27068t.addAll(c7970n.f27052t);
                }
            }
            if (!c7970n.f27053u.isEmpty()) {
                if (this.f27069u.isEmpty()) {
                    this.f27069u = c7970n.f27053u;
                    this.f27059k &= -513;
                } else {
                    m27087x();
                    this.f27069u.addAll(c7970n.f27053u);
                }
            }
            if (c7970n.m27081y0()) {
                m27094G(c7970n.m27067k0());
            }
            if (c7970n.m27073q0()) {
                m27096I(c7970n.m27059c0());
            }
            if (c7970n.m27080x0()) {
                m27101O(c7970n.m27066j0());
            }
            if (!c7970n.f27058z.isEmpty()) {
                if (this.f27073y.isEmpty()) {
                    this.f27073y = c7970n.f27058z;
                    this.f27059k &= -8193;
                } else {
                    m27083A();
                    this.f27073y.addAll(c7970n.f27058z);
                }
            }
            m34071r(c7970n);
            m34067m(m34066k().m33883b(c7970n.f27042j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7970n c7970n = null;
            try {
                try {
                    C7970n c7970nMo26458d = C7970n.f27039D.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7970nMo26458d != null) {
                        mo26481l(c7970nMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7970n c7970n2 = (C7970n) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7970n = c7970n2;
                        if (c7970n != null) {
                            mo26481l(c7970n);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7970n != null) {
                    mo26481l(c7970n);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: E */
        public b m27092E(C7973q c7973q) {
            if ((this.f27059k & 64) != 64 || this.f27066r == C7973q.m27194Y()) {
                this.f27066r = c7973q;
            } else {
                this.f27066r = C7973q.m27197z0(this.f27066r).mo26481l(c7973q).m27280u();
            }
            this.f27059k |= 64;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m27093F(C7973q c7973q) {
            if ((this.f27059k & 8) != 8 || this.f27063o == C7973q.m27194Y()) {
                this.f27063o = c7973q;
            } else {
                this.f27063o = C7973q.m27197z0(this.f27063o).mo26481l(c7973q).m27280u();
            }
            this.f27059k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m27094G(C7977u c7977u) {
            if ((this.f27059k & 1024) != 1024 || this.f27070v == C7977u.m27422I()) {
                this.f27070v = c7977u;
            } else {
                this.f27070v = C7977u.m27425Z(this.f27070v).mo26481l(c7977u).m27452u();
            }
            this.f27059k |= 1024;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m27095H(int i10) {
            this.f27059k |= 1;
            this.f27060l = i10;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m27096I(int i10) {
            this.f27059k |= 2048;
            this.f27071w = i10;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m27097J(int i10) {
            this.f27059k |= 4;
            this.f27062n = i10;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public b m27098K(int i10) {
            this.f27059k |= 2;
            this.f27061m = i10;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public b m27099L(int i10) {
            this.f27059k |= 128;
            this.f27067s = i10;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public b m27100M(int i10) {
            this.f27059k |= 16;
            this.f27064p = i10;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public b m27101O(int i10) {
            this.f27059k |= 4096;
            this.f27072x = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7970n build() {
            C7970n c7970nM27103u = m27103u();
            if (c7970nM27103u.isInitialized()) {
                return c7970nM27103u;
            }
            throw AbstractMessageLite2.a.m33859i(c7970nM27103u);
        }

        /* JADX INFO: renamed from: u */
        public C7970n m27103u() {
            C7970n c7970n = new C7970n(this);
            int i10 = this.f27059k;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7970n.f27044l = this.f27060l;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7970n.f27045m = this.f27061m;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7970n.f27046n = this.f27062n;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c7970n.f27047o = this.f27063o;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c7970n.f27048p = this.f27064p;
            if ((this.f27059k & 32) == 32) {
                this.f27065q = Collections.unmodifiableList(this.f27065q);
                this.f27059k &= -33;
            }
            c7970n.f27049q = this.f27065q;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c7970n.f27050r = this.f27066r;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c7970n.f27051s = this.f27067s;
            if ((this.f27059k & 256) == 256) {
                this.f27068t = Collections.unmodifiableList(this.f27068t);
                this.f27059k &= -257;
            }
            c7970n.f27052t = this.f27068t;
            if ((this.f27059k & 512) == 512) {
                this.f27069u = Collections.unmodifiableList(this.f27069u);
                this.f27059k &= -513;
            }
            c7970n.f27053u = this.f27069u;
            if ((i10 & 1024) == 1024) {
                i11 |= 128;
            }
            c7970n.f27055w = this.f27070v;
            if ((i10 & 2048) == 2048) {
                i11 |= 256;
            }
            c7970n.f27056x = this.f27071w;
            if ((i10 & 4096) == 4096) {
                i11 |= 512;
            }
            c7970n.f27057y = this.f27072x;
            if ((this.f27059k & 8192) == 8192) {
                this.f27073y = Collections.unmodifiableList(this.f27073y);
                this.f27059k &= -8193;
            }
            c7970n.f27058z = this.f27073y;
            c7970n.f27043k = i11;
            return c7970n;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m27086w().mo26481l(m27103u());
        }

        /* JADX INFO: renamed from: B */
        private void m27084B() {
        }
    }
}
