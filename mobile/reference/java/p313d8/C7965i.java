package p313d8;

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

/* JADX INFO: renamed from: d8.i */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7965i extends GeneratedMessageLite2.d<C7965i> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: C */
    public static final C7965i f26970C;

    /* JADX INFO: renamed from: D */
    public static InterfaceC9292s<C7965i> f26971D = new a();

    /* JADX INFO: renamed from: A */
    public byte f26972A;

    /* JADX INFO: renamed from: B */
    public int f26973B;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f26974j;

    /* JADX INFO: renamed from: k */
    public int f26975k;

    /* JADX INFO: renamed from: l */
    public int f26976l;

    /* JADX INFO: renamed from: m */
    public int f26977m;

    /* JADX INFO: renamed from: n */
    public int f26978n;

    /* JADX INFO: renamed from: o */
    public C7973q f26979o;

    /* JADX INFO: renamed from: p */
    public int f26980p;

    /* JADX INFO: renamed from: q */
    public List<C7975s> f26981q;

    /* JADX INFO: renamed from: r */
    public C7973q f26982r;

    /* JADX INFO: renamed from: s */
    public int f26983s;

    /* JADX INFO: renamed from: t */
    public List<C7973q> f26984t;

    /* JADX INFO: renamed from: u */
    public List<Integer> f26985u;

    /* JADX INFO: renamed from: v */
    public int f26986v;

    /* JADX INFO: renamed from: w */
    public List<C7977u> f26987w;

    /* JADX INFO: renamed from: x */
    public C7976t f26988x;

    /* JADX INFO: renamed from: y */
    public List<Integer> f26989y;

    /* JADX INFO: renamed from: z */
    public C7961e f26990z;

    /* JADX INFO: renamed from: d8.i$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7965i> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7965i mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7965i(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C7965i c7965i = new C7965i(true);
        f26970C = c7965i;
        c7965i.m26864B0();
    }

    /* JADX INFO: renamed from: B0 */
    private void m26864B0() {
        this.f26976l = 6;
        this.f26977m = 6;
        this.f26978n = 0;
        this.f26979o = C7973q.m27194Y();
        this.f26980p = 0;
        this.f26981q = Collections.emptyList();
        this.f26982r = C7973q.m27194Y();
        this.f26983s = 0;
        this.f26984t = Collections.emptyList();
        this.f26985u = Collections.emptyList();
        this.f26987w = Collections.emptyList();
        this.f26988x = C7976t.m27395w();
        this.f26989y = Collections.emptyList();
        this.f26990z = C7961e.m26738u();
    }

    /* JADX INFO: renamed from: C0 */
    public static b m26866C0() {
        return b.m26925w();
    }

    /* JADX INFO: renamed from: D0 */
    public static b m26868D0(C7965i c7965i) {
        return m26866C0().mo26481l(c7965i);
    }

    /* JADX INFO: renamed from: F0 */
    public static C7965i m26871F0(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f26971D.mo33862c(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: b0 */
    public static C7965i m26887b0() {
        return f26970C;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m26888A0() {
        return (this.f26975k & 128) == 128;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26866C0();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26868D0(this);
    }

    /* JADX INFO: renamed from: V */
    public C7973q m26891V(int i10) {
        return this.f26984t.get(i10);
    }

    /* JADX INFO: renamed from: W */
    public int m26892W() {
        return this.f26984t.size();
    }

    /* JADX INFO: renamed from: Y */
    public List<Integer> m26893Y() {
        return this.f26985u;
    }

    /* JADX INFO: renamed from: Z */
    public List<C7973q> m26894Z() {
        return this.f26984t;
    }

    /* JADX INFO: renamed from: a0 */
    public C7961e m26895a0() {
        return this.f26990z;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26973B;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f26975k & 2) == 2 ? CodedOutputStream2.m33970o(1, this.f26977m) : 0;
        if ((this.f26975k & 4) == 4) {
            iM33970o += CodedOutputStream2.m33970o(2, this.f26978n);
        }
        if ((this.f26975k & 8) == 8) {
            iM33970o += CodedOutputStream2.m33974s(3, this.f26979o);
        }
        for (int i11 = 0; i11 < this.f26981q.size(); i11++) {
            iM33970o += CodedOutputStream2.m33974s(4, this.f26981q.get(i11));
        }
        if ((this.f26975k & 32) == 32) {
            iM33970o += CodedOutputStream2.m33974s(5, this.f26982r);
        }
        for (int i12 = 0; i12 < this.f26987w.size(); i12++) {
            iM33970o += CodedOutputStream2.m33974s(6, this.f26987w.get(i12));
        }
        if ((this.f26975k & 16) == 16) {
            iM33970o += CodedOutputStream2.m33970o(7, this.f26980p);
        }
        if ((this.f26975k & 64) == 64) {
            iM33970o += CodedOutputStream2.m33970o(8, this.f26983s);
        }
        if ((this.f26975k & 1) == 1) {
            iM33970o += CodedOutputStream2.m33970o(9, this.f26976l);
        }
        for (int i13 = 0; i13 < this.f26984t.size(); i13++) {
            iM33970o += CodedOutputStream2.m33974s(10, this.f26984t.get(i13));
        }
        int iM33971p = 0;
        for (int i14 = 0; i14 < this.f26985u.size(); i14++) {
            iM33971p += CodedOutputStream2.m33971p(this.f26985u.get(i14).intValue());
        }
        int iM33974s = iM33970o + iM33971p;
        if (!m26893Y().isEmpty()) {
            iM33974s = iM33974s + 1 + CodedOutputStream2.m33971p(iM33971p);
        }
        this.f26986v = iM33971p;
        if ((this.f26975k & 128) == 128) {
            iM33974s += CodedOutputStream2.m33974s(30, this.f26988x);
        }
        int iM33971p2 = 0;
        for (int i15 = 0; i15 < this.f26989y.size(); i15++) {
            iM33971p2 += CodedOutputStream2.m33971p(this.f26989y.get(i15).intValue());
        }
        int size = iM33974s + iM33971p2 + (m26911r0().size() * 2);
        if ((this.f26975k & 256) == 256) {
            size += CodedOutputStream2.m33974s(32, this.f26990z);
        }
        int iM34074t = size + m34074t() + this.f26974j.size();
        this.f26973B = iM34074t;
        return iM34074t;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public C7965i mo26638a() {
        return f26970C;
    }

    /* JADX INFO: renamed from: d0 */
    public int m26897d0() {
        return this.f26976l;
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7965i> mo26453e() {
        return f26971D;
    }

    /* JADX INFO: renamed from: e0 */
    public int m26898e0() {
        return this.f26978n;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f26975k & 2) == 2) {
            codedOutputStream2.m33999a0(1, this.f26977m);
        }
        if ((this.f26975k & 4) == 4) {
            codedOutputStream2.m33999a0(2, this.f26978n);
        }
        if ((this.f26975k & 8) == 8) {
            codedOutputStream2.m34002d0(3, this.f26979o);
        }
        for (int i10 = 0; i10 < this.f26981q.size(); i10++) {
            codedOutputStream2.m34002d0(4, this.f26981q.get(i10));
        }
        if ((this.f26975k & 32) == 32) {
            codedOutputStream2.m34002d0(5, this.f26982r);
        }
        for (int i11 = 0; i11 < this.f26987w.size(); i11++) {
            codedOutputStream2.m34002d0(6, this.f26987w.get(i11));
        }
        if ((this.f26975k & 16) == 16) {
            codedOutputStream2.m33999a0(7, this.f26980p);
        }
        if ((this.f26975k & 64) == 64) {
            codedOutputStream2.m33999a0(8, this.f26983s);
        }
        if ((this.f26975k & 1) == 1) {
            codedOutputStream2.m33999a0(9, this.f26976l);
        }
        for (int i12 = 0; i12 < this.f26984t.size(); i12++) {
            codedOutputStream2.m34002d0(10, this.f26984t.get(i12));
        }
        if (m26893Y().size() > 0) {
            codedOutputStream2.m34013o0(90);
            codedOutputStream2.m34013o0(this.f26986v);
        }
        for (int i13 = 0; i13 < this.f26985u.size(); i13++) {
            codedOutputStream2.m34000b0(this.f26985u.get(i13).intValue());
        }
        if ((this.f26975k & 128) == 128) {
            codedOutputStream2.m34002d0(30, this.f26988x);
        }
        for (int i14 = 0; i14 < this.f26989y.size(); i14++) {
            codedOutputStream2.m33999a0(31, this.f26989y.get(i14).intValue());
        }
        if ((this.f26975k & 256) == 256) {
            codedOutputStream2.m34002d0(32, this.f26990z);
        }
        aVarM34079y.m34081a(19000, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f26974j);
    }

    /* JADX INFO: renamed from: f0 */
    public int m26899f0() {
        return this.f26977m;
    }

    /* JADX INFO: renamed from: g0 */
    public C7973q m26900g0() {
        return this.f26982r;
    }

    /* JADX INFO: renamed from: h0 */
    public int m26901h0() {
        return this.f26983s;
    }

    /* JADX INFO: renamed from: i0 */
    public C7973q m26902i0() {
        return this.f26979o;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26972A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m26914u0()) {
            this.f26972A = (byte) 0;
            return false;
        }
        if (m26918y0() && !m26902i0().isInitialized()) {
            this.f26972A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m26905l0(); i10++) {
            if (!m26904k0(i10).isInitialized()) {
                this.f26972A = (byte) 0;
                return false;
            }
        }
        if (m26916w0() && !m26900g0().isInitialized()) {
            this.f26972A = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < m26892W(); i11++) {
            if (!m26891V(i11).isInitialized()) {
                this.f26972A = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m26909p0(); i12++) {
            if (!m26908o0(i12).isInitialized()) {
                this.f26972A = (byte) 0;
                return false;
            }
        }
        if (m26888A0() && !m26907n0().isInitialized()) {
            this.f26972A = (byte) 0;
            return false;
        }
        if (m26912s0() && !m26895a0().isInitialized()) {
            this.f26972A = (byte) 0;
            return false;
        }
        if (m34073r()) {
            this.f26972A = (byte) 1;
            return true;
        }
        this.f26972A = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public int m26903j0() {
        return this.f26980p;
    }

    /* JADX INFO: renamed from: k0 */
    public C7975s m26904k0(int i10) {
        return this.f26981q.get(i10);
    }

    /* JADX INFO: renamed from: l0 */
    public int m26905l0() {
        return this.f26981q.size();
    }

    /* JADX INFO: renamed from: m0 */
    public List<C7975s> m26906m0() {
        return this.f26981q;
    }

    /* JADX INFO: renamed from: n0 */
    public C7976t m26907n0() {
        return this.f26988x;
    }

    /* JADX INFO: renamed from: o0 */
    public C7977u m26908o0(int i10) {
        return this.f26987w.get(i10);
    }

    /* JADX INFO: renamed from: p0 */
    public int m26909p0() {
        return this.f26987w.size();
    }

    /* JADX INFO: renamed from: q0 */
    public List<C7977u> m26910q0() {
        return this.f26987w;
    }

    /* JADX INFO: renamed from: r0 */
    public List<Integer> m26911r0() {
        return this.f26989y;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m26912s0() {
        return (this.f26975k & 256) == 256;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m26913t0() {
        return (this.f26975k & 1) == 1;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m26914u0() {
        return (this.f26975k & 4) == 4;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m26915v0() {
        return (this.f26975k & 2) == 2;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m26916w0() {
        return (this.f26975k & 32) == 32;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m26917x0() {
        return (this.f26975k & 64) == 64;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m26918y0() {
        return (this.f26975k & 8) == 8;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m26919z0() {
        return (this.f26975k & 16) == 16;
    }

    public C7965i(GeneratedMessageLite2.c<C7965i, ?> cVar) {
        super(cVar);
        this.f26986v = -1;
        this.f26972A = (byte) -1;
        this.f26973B = -1;
        this.f26974j = cVar.m34066k();
    }

    public C7965i(boolean z9) {
        this.f26986v = -1;
        this.f26972A = (byte) -1;
        this.f26973B = -1;
        this.f26974j = ByteString4.f36577e;
    }

    public C7965i(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f26986v = -1;
        this.f26972A = (byte) -1;
        this.f26973B = -1;
        m26864B0();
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
                            this.f26975k |= 2;
                            this.f26977m = codedInputStream2.m33939s();
                            continue;
                        case 16:
                            this.f26975k |= 4;
                            this.f26978n = codedInputStream2.m33939s();
                            continue;
                        case 26:
                            C7973q.c cVarM27199B0 = (this.f26975k & 8) == 8 ? this.f26979o.mo26450b() : null;
                            C7973q c7973q = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                            this.f26979o = c7973q;
                            if (cVarM27199B0 != null) {
                                cVarM27199B0.mo26481l(c7973q);
                                this.f26979o = cVarM27199B0.m27280u();
                            }
                            this.f26975k |= 8;
                            continue;
                        case 34:
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f26981q = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f26981q.add((C7975s) codedInputStream2.m33941u(C7975s.f27178v, extensionRegistryLite2));
                            continue;
                        case 42:
                            C7973q.c cVarM27199B1 = (this.f26975k & 32) == 32 ? this.f26982r.mo26450b() : null;
                            C7973q c7973q2 = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                            this.f26982r = c7973q2;
                            if (cVarM27199B1 != null) {
                                cVarM27199B1.mo26481l(c7973q2);
                                this.f26982r = cVarM27199B1.m27280u();
                            }
                            this.f26975k |= 32;
                            continue;
                        case 50:
                            int i12 = (i10 == true ? 1 : 0) & 1024;
                            i10 = i10;
                            if (i12 != 1024) {
                                this.f26987w = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1024;
                            }
                            this.f26987w.add((C7977u) codedInputStream2.m33941u(C7977u.f27210u, extensionRegistryLite2));
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.f26975k |= 16;
                            this.f26980p = codedInputStream2.m33939s();
                            continue;
                        case 64:
                            this.f26975k |= 64;
                            this.f26983s = codedInputStream2.m33939s();
                            continue;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            this.f26975k |= 1;
                            this.f26976l = codedInputStream2.m33939s();
                            continue;
                        case 82:
                            int i13 = (i10 == true ? 1 : 0) & 256;
                            i10 = i10;
                            if (i13 != 256) {
                                this.f26984t = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 256;
                            }
                            this.f26984t.add((C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2));
                            continue;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            int i14 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i14 != 512) {
                                this.f26985u = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 512;
                            }
                            this.f26985u.add(Integer.valueOf(codedInputStream2.m33939s()));
                            continue;
                        case 90:
                            int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            int i15 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i15 != 512) {
                                i10 = i10;
                                if (codedInputStream2.m33927e() > 0) {
                                    this.f26985u = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26985u.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j);
                            continue;
                        case 242:
                            C7976t.b bVarM27399G = (this.f26975k & 128) == 128 ? this.f26988x.mo26450b() : null;
                            C7976t c7976t = (C7976t) codedInputStream2.m33941u(C7976t.f27199p, extensionRegistryLite2);
                            this.f26988x = c7976t;
                            if (bVarM27399G != null) {
                                bVarM27399G.mo26481l(c7976t);
                                this.f26988x = bVarM27399G.m27408p();
                            }
                            this.f26975k |= 128;
                            continue;
                        case 248:
                            int i16 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i16 != 4096) {
                                this.f26989y = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            this.f26989y.add(Integer.valueOf(codedInputStream2.m33939s()));
                            continue;
                        case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                            int iM33930j2 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            int i17 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i17 != 4096) {
                                i10 = i10;
                                if (codedInputStream2.m33927e() > 0) {
                                    this.f26989y = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 4096;
                                }
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26989y.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j2);
                            continue;
                        case 258:
                            C7961e.b bVarM26743B = (this.f26975k & 256) == 256 ? this.f26990z.mo26450b() : null;
                            C7961e c7961e = (C7961e) codedInputStream2.m33941u(C7961e.f26918n, extensionRegistryLite2);
                            this.f26990z = c7961e;
                            if (bVarM26743B != null) {
                                bVarM26743B.mo26481l(c7961e);
                                this.f26990z = bVarM26743B.m26751p();
                            }
                            this.f26975k |= 256;
                            continue;
                        default:
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                break;
                            }
                            break;
                    }
                    z9 = true;
                } catch (InvalidProtocolBufferException2 e10) {
                    throw e10.m34102i(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException2(e11.getMessage()).m34102i(this);
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f26981q = Collections.unmodifiableList(this.f26981q);
                }
                if (((i10 == true ? 1 : 0) & 1024) == 1024) {
                    this.f26987w = Collections.unmodifiableList(this.f26987w);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f26984t = Collections.unmodifiableList(this.f26984t);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f26985u = Collections.unmodifiableList(this.f26985u);
                }
                if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                    this.f26989y = Collections.unmodifiableList(this.f26989y);
                }
                try {
                    codedOutputStream2M33955J.m33982I();
                } catch (IOException unused) {
                } finally {
                    this.f26974j = bVarM33881r.m33900v();
                }
                mo34064l();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f26981q = Collections.unmodifiableList(this.f26981q);
        }
        if (((i10 == true ? 1 : 0) & 1024) == 1024) {
            this.f26987w = Collections.unmodifiableList(this.f26987w);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f26984t = Collections.unmodifiableList(this.f26984t);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f26985u = Collections.unmodifiableList(this.f26985u);
        }
        if (((i10 == true ? 1 : 0) & 4096) == 4096) {
            this.f26989y = Collections.unmodifiableList(this.f26989y);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26974j = bVarM33881r.m33900v();
        }
        mo34064l();
    }

    /* JADX INFO: renamed from: d8.i$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7965i, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: k */
        public int f26991k;

        /* JADX INFO: renamed from: n */
        public int f26994n;

        /* JADX INFO: renamed from: p */
        public int f26996p;

        /* JADX INFO: renamed from: s */
        public int f26999s;

        /* JADX INFO: renamed from: l */
        public int f26992l = 6;

        /* JADX INFO: renamed from: m */
        public int f26993m = 6;

        /* JADX INFO: renamed from: o */
        public C7973q f26995o = C7973q.m27194Y();

        /* JADX INFO: renamed from: q */
        public List<C7975s> f26997q = Collections.emptyList();

        /* JADX INFO: renamed from: r */
        public C7973q f26998r = C7973q.m27194Y();

        /* JADX INFO: renamed from: t */
        public List<C7973q> f27000t = Collections.emptyList();

        /* JADX INFO: renamed from: u */
        public List<Integer> f27001u = Collections.emptyList();

        /* JADX INFO: renamed from: v */
        public List<C7977u> f27002v = Collections.emptyList();

        /* JADX INFO: renamed from: w */
        public C7976t f27003w = C7976t.m27395w();

        /* JADX INFO: renamed from: x */
        public List<Integer> f27004x = Collections.emptyList();

        /* JADX INFO: renamed from: y */
        public C7961e f27005y = C7961e.m26738u();

        public b() {
            m26923C();
        }

        /* JADX INFO: renamed from: A */
        private void m26921A() {
            if ((this.f26991k & 1024) != 1024) {
                this.f27002v = new ArrayList(this.f27002v);
                this.f26991k |= 1024;
            }
        }

        /* JADX INFO: renamed from: B */
        private void m26922B() {
            if ((this.f26991k & 4096) != 4096) {
                this.f27004x = new ArrayList(this.f27004x);
                this.f26991k |= 4096;
            }
        }

        /* JADX INFO: renamed from: w */
        public static b m26925w() {
            return new b();
        }

        /* JADX INFO: renamed from: x */
        private void m26926x() {
            if ((this.f26991k & 512) != 512) {
                this.f27001u = new ArrayList(this.f27001u);
                this.f26991k |= 512;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m26927y() {
            if ((this.f26991k & 256) != 256) {
                this.f27000t = new ArrayList(this.f27000t);
                this.f26991k |= 256;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m26928z() {
            if ((this.f26991k & 32) != 32) {
                this.f26997q = new ArrayList(this.f26997q);
                this.f26991k |= 32;
            }
        }

        /* JADX INFO: renamed from: D */
        public b m26929D(C7961e c7961e) {
            if ((this.f26991k & 8192) != 8192 || this.f27005y == C7961e.m26738u()) {
                this.f27005y = c7961e;
            } else {
                this.f27005y = C7961e.m26741z(this.f27005y).mo26481l(c7961e).m26751p();
            }
            this.f26991k |= 8192;
            return this;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7965i c7965i) {
            if (c7965i == C7965i.m26887b0()) {
                return this;
            }
            if (c7965i.m26913t0()) {
                m26935J(c7965i.m26897d0());
            }
            if (c7965i.m26915v0()) {
                m26937L(c7965i.m26899f0());
            }
            if (c7965i.m26914u0()) {
                m26936K(c7965i.m26898e0());
            }
            if (c7965i.m26918y0()) {
                m26933H(c7965i.m26902i0());
            }
            if (c7965i.m26919z0()) {
                m26939O(c7965i.m26903j0());
            }
            if (!c7965i.f26981q.isEmpty()) {
                if (this.f26997q.isEmpty()) {
                    this.f26997q = c7965i.f26981q;
                    this.f26991k &= -33;
                } else {
                    m26928z();
                    this.f26997q.addAll(c7965i.f26981q);
                }
            }
            if (c7965i.m26916w0()) {
                m26932G(c7965i.m26900g0());
            }
            if (c7965i.m26917x0()) {
                m26938M(c7965i.m26901h0());
            }
            if (!c7965i.f26984t.isEmpty()) {
                if (this.f27000t.isEmpty()) {
                    this.f27000t = c7965i.f26984t;
                    this.f26991k &= -257;
                } else {
                    m26927y();
                    this.f27000t.addAll(c7965i.f26984t);
                }
            }
            if (!c7965i.f26985u.isEmpty()) {
                if (this.f27001u.isEmpty()) {
                    this.f27001u = c7965i.f26985u;
                    this.f26991k &= -513;
                } else {
                    m26926x();
                    this.f27001u.addAll(c7965i.f26985u);
                }
            }
            if (!c7965i.f26987w.isEmpty()) {
                if (this.f27002v.isEmpty()) {
                    this.f27002v = c7965i.f26987w;
                    this.f26991k &= -1025;
                } else {
                    m26921A();
                    this.f27002v.addAll(c7965i.f26987w);
                }
            }
            if (c7965i.m26888A0()) {
                m26934I(c7965i.m26907n0());
            }
            if (!c7965i.f26989y.isEmpty()) {
                if (this.f27004x.isEmpty()) {
                    this.f27004x = c7965i.f26989y;
                    this.f26991k &= -4097;
                } else {
                    m26922B();
                    this.f27004x.addAll(c7965i.f26989y);
                }
            }
            if (c7965i.m26912s0()) {
                m26929D(c7965i.m26895a0());
            }
            m34071r(c7965i);
            m34067m(m34066k().m33883b(c7965i.f26974j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7965i c7965i = null;
            try {
                try {
                    C7965i c7965iMo26458d = C7965i.f26971D.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7965iMo26458d != null) {
                        mo26481l(c7965iMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7965i c7965i2 = (C7965i) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7965i = c7965i2;
                        if (c7965i != null) {
                            mo26481l(c7965i);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7965i != null) {
                    mo26481l(c7965i);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: G */
        public b m26932G(C7973q c7973q) {
            if ((this.f26991k & 64) != 64 || this.f26998r == C7973q.m27194Y()) {
                this.f26998r = c7973q;
            } else {
                this.f26998r = C7973q.m27197z0(this.f26998r).mo26481l(c7973q).m27280u();
            }
            this.f26991k |= 64;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m26933H(C7973q c7973q) {
            if ((this.f26991k & 8) != 8 || this.f26995o == C7973q.m27194Y()) {
                this.f26995o = c7973q;
            } else {
                this.f26995o = C7973q.m27197z0(this.f26995o).mo26481l(c7973q).m27280u();
            }
            this.f26991k |= 8;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m26934I(C7976t c7976t) {
            if ((this.f26991k & 2048) != 2048 || this.f27003w == C7976t.m27395w()) {
                this.f27003w = c7976t;
            } else {
                this.f27003w = C7976t.m27389E(this.f27003w).mo26481l(c7976t).m27408p();
            }
            this.f26991k |= 2048;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m26935J(int i10) {
            this.f26991k |= 1;
            this.f26992l = i10;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public b m26936K(int i10) {
            this.f26991k |= 4;
            this.f26994n = i10;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public b m26937L(int i10) {
            this.f26991k |= 2;
            this.f26993m = i10;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public b m26938M(int i10) {
            this.f26991k |= 128;
            this.f26999s = i10;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public b m26939O(int i10) {
            this.f26991k |= 16;
            this.f26996p = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7965i build() {
            C7965i c7965iM26941u = m26941u();
            if (c7965iM26941u.isInitialized()) {
                return c7965iM26941u;
            }
            throw AbstractMessageLite2.a.m33859i(c7965iM26941u);
        }

        /* JADX INFO: renamed from: u */
        public C7965i m26941u() {
            C7965i c7965i = new C7965i(this);
            int i10 = this.f26991k;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7965i.f26976l = this.f26992l;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7965i.f26977m = this.f26993m;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7965i.f26978n = this.f26994n;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c7965i.f26979o = this.f26995o;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c7965i.f26980p = this.f26996p;
            if ((this.f26991k & 32) == 32) {
                this.f26997q = Collections.unmodifiableList(this.f26997q);
                this.f26991k &= -33;
            }
            c7965i.f26981q = this.f26997q;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c7965i.f26982r = this.f26998r;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c7965i.f26983s = this.f26999s;
            if ((this.f26991k & 256) == 256) {
                this.f27000t = Collections.unmodifiableList(this.f27000t);
                this.f26991k &= -257;
            }
            c7965i.f26984t = this.f27000t;
            if ((this.f26991k & 512) == 512) {
                this.f27001u = Collections.unmodifiableList(this.f27001u);
                this.f26991k &= -513;
            }
            c7965i.f26985u = this.f27001u;
            if ((this.f26991k & 1024) == 1024) {
                this.f27002v = Collections.unmodifiableList(this.f27002v);
                this.f26991k &= -1025;
            }
            c7965i.f26987w = this.f27002v;
            if ((i10 & 2048) == 2048) {
                i11 |= 128;
            }
            c7965i.f26988x = this.f27003w;
            if ((this.f26991k & 4096) == 4096) {
                this.f27004x = Collections.unmodifiableList(this.f27004x);
                this.f26991k &= -4097;
            }
            c7965i.f26989y = this.f27004x;
            if ((i10 & 8192) == 8192) {
                i11 |= 256;
            }
            c7965i.f26990z = this.f27005y;
            c7965i.f26975k = i11;
            return c7965i;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26925w().mo26481l(m26941u());
        }

        /* JADX INFO: renamed from: C */
        private void m26923C() {
        }
    }
}
