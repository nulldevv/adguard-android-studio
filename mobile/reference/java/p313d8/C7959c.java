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
import p390k8.Internal3;
import p390k8.InvalidProtocolBufferException2;
import p390k8.MessageLiteOrBuilder2;

/* JADX INFO: renamed from: d8.c */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C7959c extends GeneratedMessageLite2.d<C7959c> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: R */
    public static final C7959c f26843R;

    /* JADX INFO: renamed from: S */
    public static InterfaceC9292s<C7959c> f26844S = new a();

    /* JADX INFO: renamed from: A */
    public List<C7974r> f26845A;

    /* JADX INFO: renamed from: B */
    public List<C7963g> f26846B;

    /* JADX INFO: renamed from: C */
    public List<Integer> f26847C;

    /* JADX INFO: renamed from: D */
    public int f26848D;

    /* JADX INFO: renamed from: E */
    public int f26849E;

    /* JADX INFO: renamed from: F */
    public C7973q f26850F;

    /* JADX INFO: renamed from: G */
    public int f26851G;

    /* JADX INFO: renamed from: H */
    public List<Integer> f26852H;

    /* JADX INFO: renamed from: I */
    public int f26853I;

    /* JADX INFO: renamed from: J */
    public List<C7973q> f26854J;

    /* JADX INFO: renamed from: K */
    public List<Integer> f26855K;

    /* JADX INFO: renamed from: L */
    public int f26856L;

    /* JADX INFO: renamed from: M */
    public C7976t f26857M;

    /* JADX INFO: renamed from: N */
    public List<Integer> f26858N;

    /* JADX INFO: renamed from: O */
    public C7979w f26859O;

    /* JADX INFO: renamed from: P */
    public byte f26860P;

    /* JADX INFO: renamed from: Q */
    public int f26861Q;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f26862j;

    /* JADX INFO: renamed from: k */
    public int f26863k;

    /* JADX INFO: renamed from: l */
    public int f26864l;

    /* JADX INFO: renamed from: m */
    public int f26865m;

    /* JADX INFO: renamed from: n */
    public int f26866n;

    /* JADX INFO: renamed from: o */
    public List<C7975s> f26867o;

    /* JADX INFO: renamed from: p */
    public List<C7973q> f26868p;

    /* JADX INFO: renamed from: q */
    public List<Integer> f26869q;

    /* JADX INFO: renamed from: r */
    public int f26870r;

    /* JADX INFO: renamed from: s */
    public List<Integer> f26871s;

    /* JADX INFO: renamed from: t */
    public int f26872t;

    /* JADX INFO: renamed from: u */
    public List<C7973q> f26873u;

    /* JADX INFO: renamed from: v */
    public List<Integer> f26874v;

    /* JADX INFO: renamed from: w */
    public int f26875w;

    /* JADX INFO: renamed from: x */
    public List<C7960d> f26876x;

    /* JADX INFO: renamed from: y */
    public List<C7965i> f26877y;

    /* JADX INFO: renamed from: z */
    public List<C7970n> f26878z;

    /* JADX INFO: renamed from: d8.c$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C7959c> {
        @Override // p390k8.InterfaceC9292s
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C7959c mo26458d(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C7959c(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: d8.c$c */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements Internal3.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);

        private static Internal3.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: d8.c$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static class a implements Internal3.b<c> {
            @Override // p390k8.Internal3.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo26553a(int i10) {
                return c.valueOf(i10);
            }
        }

        c(int i10, int i11) {
            this.value = i11;
        }

        @Override // p390k8.Internal3.a
        public final int getNumber() {
            return this.value;
        }

        public static c valueOf(int i10) {
            switch (i10) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }
    }

    static {
        C7959c c7959c = new C7959c(true);
        f26843R = c7959c;
        c7959c.m26607t1();
    }

    /* JADX INFO: renamed from: t1 */
    private void m26607t1() {
        this.f26864l = 6;
        this.f26865m = 0;
        this.f26866n = 0;
        this.f26867o = Collections.emptyList();
        this.f26868p = Collections.emptyList();
        this.f26869q = Collections.emptyList();
        this.f26871s = Collections.emptyList();
        this.f26873u = Collections.emptyList();
        this.f26874v = Collections.emptyList();
        this.f26876x = Collections.emptyList();
        this.f26877y = Collections.emptyList();
        this.f26878z = Collections.emptyList();
        this.f26845A = Collections.emptyList();
        this.f26846B = Collections.emptyList();
        this.f26847C = Collections.emptyList();
        this.f26849E = 0;
        this.f26850F = C7973q.m27194Y();
        this.f26851G = 0;
        this.f26852H = Collections.emptyList();
        this.f26854J = Collections.emptyList();
        this.f26855K = Collections.emptyList();
        this.f26857M = C7976t.m27395w();
        this.f26858N = Collections.emptyList();
        this.f26859O = C7979w.m27502u();
    }

    /* JADX INFO: renamed from: u1 */
    public static b m26608u1() {
        return b.m26671w();
    }

    /* JADX INFO: renamed from: v1 */
    public static b m26609v1(C7959c c7959c) {
        return m26608u1().mo26481l(c7959c);
    }

    /* JADX INFO: renamed from: x1 */
    public static C7959c m26610x1(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f26844S.mo33862c(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: z0 */
    public static C7959c m26611z0() {
        return f26843R;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public C7959c mo26638a() {
        return f26843R;
    }

    /* JADX INFO: renamed from: B0 */
    public C7963g m26613B0(int i10) {
        return this.f26846B.get(i10);
    }

    /* JADX INFO: renamed from: C0 */
    public int m26614C0() {
        return this.f26846B.size();
    }

    /* JADX INFO: renamed from: D0 */
    public List<C7963g> m26615D0() {
        return this.f26846B;
    }

    /* JADX INFO: renamed from: E0 */
    public int m26616E0() {
        return this.f26864l;
    }

    /* JADX INFO: renamed from: F0 */
    public int m26617F0() {
        return this.f26865m;
    }

    /* JADX INFO: renamed from: G0 */
    public C7965i m26618G0(int i10) {
        return this.f26877y.get(i10);
    }

    /* JADX INFO: renamed from: H0 */
    public int m26619H0() {
        return this.f26877y.size();
    }

    /* JADX INFO: renamed from: I0 */
    public List<C7965i> m26620I0() {
        return this.f26877y;
    }

    /* JADX INFO: renamed from: J0 */
    public int m26621J0() {
        return this.f26849E;
    }

    /* JADX INFO: renamed from: K0 */
    public C7973q m26622K0() {
        return this.f26850F;
    }

    /* JADX INFO: renamed from: L0 */
    public int m26623L0() {
        return this.f26851G;
    }

    /* JADX INFO: renamed from: M0 */
    public int m26624M0() {
        return this.f26852H.size();
    }

    /* JADX INFO: renamed from: N0 */
    public List<Integer> m26625N0() {
        return this.f26852H;
    }

    /* JADX INFO: renamed from: O0 */
    public C7973q m26626O0(int i10) {
        return this.f26854J.get(i10);
    }

    /* JADX INFO: renamed from: P0 */
    public int m26627P0() {
        return this.f26854J.size();
    }

    /* JADX INFO: renamed from: Q0 */
    public int m26628Q0() {
        return this.f26855K.size();
    }

    /* JADX INFO: renamed from: R0 */
    public List<Integer> m26629R0() {
        return this.f26855K;
    }

    /* JADX INFO: renamed from: S0 */
    public List<C7973q> m26630S0() {
        return this.f26854J;
    }

    /* JADX INFO: renamed from: T0 */
    public List<Integer> m26631T0() {
        return this.f26871s;
    }

    /* JADX INFO: renamed from: U0 */
    public C7970n m26632U0(int i10) {
        return this.f26878z.get(i10);
    }

    /* JADX INFO: renamed from: V0 */
    public int m26633V0() {
        return this.f26878z.size();
    }

    /* JADX INFO: renamed from: W0 */
    public List<C7970n> m26634W0() {
        return this.f26878z;
    }

    /* JADX INFO: renamed from: X0 */
    public List<Integer> m26635X0() {
        return this.f26847C;
    }

    /* JADX INFO: renamed from: Y0 */
    public C7973q m26636Y0(int i10) {
        return this.f26868p.get(i10);
    }

    /* JADX INFO: renamed from: Z0 */
    public int m26637Z0() {
        return this.f26868p.size();
    }

    /* JADX INFO: renamed from: a1 */
    public List<Integer> m26639a1() {
        return this.f26869q;
    }

    /* JADX INFO: renamed from: b1 */
    public List<C7973q> m26640b1() {
        return this.f26868p;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo26451c() {
        int i10 = this.f26861Q;
        if (i10 != -1) {
            return i10;
        }
        int iM33970o = (this.f26863k & 1) == 1 ? CodedOutputStream2.m33970o(1, this.f26864l) : 0;
        int iM33971p = 0;
        for (int i11 = 0; i11 < this.f26869q.size(); i11++) {
            iM33971p += CodedOutputStream2.m33971p(this.f26869q.get(i11).intValue());
        }
        int iM33974s = iM33970o + iM33971p;
        if (!m26639a1().isEmpty()) {
            iM33974s = iM33974s + 1 + CodedOutputStream2.m33971p(iM33971p);
        }
        this.f26870r = iM33971p;
        if ((this.f26863k & 2) == 2) {
            iM33974s += CodedOutputStream2.m33970o(3, this.f26865m);
        }
        if ((this.f26863k & 4) == 4) {
            iM33974s += CodedOutputStream2.m33970o(4, this.f26866n);
        }
        for (int i12 = 0; i12 < this.f26867o.size(); i12++) {
            iM33974s += CodedOutputStream2.m33974s(5, this.f26867o.get(i12));
        }
        for (int i13 = 0; i13 < this.f26868p.size(); i13++) {
            iM33974s += CodedOutputStream2.m33974s(6, this.f26868p.get(i13));
        }
        int iM33971p2 = 0;
        for (int i14 = 0; i14 < this.f26871s.size(); i14++) {
            iM33971p2 += CodedOutputStream2.m33971p(this.f26871s.get(i14).intValue());
        }
        int iM33974s2 = iM33974s + iM33971p2;
        if (!m26631T0().isEmpty()) {
            iM33974s2 = iM33974s2 + 1 + CodedOutputStream2.m33971p(iM33971p2);
        }
        this.f26872t = iM33971p2;
        for (int i15 = 0; i15 < this.f26876x.size(); i15++) {
            iM33974s2 += CodedOutputStream2.m33974s(8, this.f26876x.get(i15));
        }
        for (int i16 = 0; i16 < this.f26877y.size(); i16++) {
            iM33974s2 += CodedOutputStream2.m33974s(9, this.f26877y.get(i16));
        }
        for (int i17 = 0; i17 < this.f26878z.size(); i17++) {
            iM33974s2 += CodedOutputStream2.m33974s(10, this.f26878z.get(i17));
        }
        for (int i18 = 0; i18 < this.f26845A.size(); i18++) {
            iM33974s2 += CodedOutputStream2.m33974s(11, this.f26845A.get(i18));
        }
        for (int i19 = 0; i19 < this.f26846B.size(); i19++) {
            iM33974s2 += CodedOutputStream2.m33974s(13, this.f26846B.get(i19));
        }
        int iM33971p3 = 0;
        for (int i20 = 0; i20 < this.f26847C.size(); i20++) {
            iM33971p3 += CodedOutputStream2.m33971p(this.f26847C.get(i20).intValue());
        }
        int iM33974s3 = iM33974s2 + iM33971p3;
        if (!m26635X0().isEmpty()) {
            iM33974s3 = iM33974s3 + 2 + CodedOutputStream2.m33971p(iM33971p3);
        }
        this.f26848D = iM33971p3;
        if ((this.f26863k & 8) == 8) {
            iM33974s3 += CodedOutputStream2.m33970o(17, this.f26849E);
        }
        if ((this.f26863k & 16) == 16) {
            iM33974s3 += CodedOutputStream2.m33974s(18, this.f26850F);
        }
        if ((this.f26863k & 32) == 32) {
            iM33974s3 += CodedOutputStream2.m33970o(19, this.f26851G);
        }
        for (int i21 = 0; i21 < this.f26873u.size(); i21++) {
            iM33974s3 += CodedOutputStream2.m33974s(20, this.f26873u.get(i21));
        }
        int iM33971p4 = 0;
        for (int i22 = 0; i22 < this.f26874v.size(); i22++) {
            iM33971p4 += CodedOutputStream2.m33971p(this.f26874v.get(i22).intValue());
        }
        int iM33971p5 = iM33974s3 + iM33971p4;
        if (!m26665x0().isEmpty()) {
            iM33971p5 = iM33971p5 + 2 + CodedOutputStream2.m33971p(iM33971p4);
        }
        this.f26875w = iM33971p4;
        int iM33971p6 = 0;
        for (int i23 = 0; i23 < this.f26852H.size(); i23++) {
            iM33971p6 += CodedOutputStream2.m33971p(this.f26852H.get(i23).intValue());
        }
        int iM33974s4 = iM33971p5 + iM33971p6;
        if (!m26625N0().isEmpty()) {
            iM33974s4 = iM33974s4 + 2 + CodedOutputStream2.m33971p(iM33971p6);
        }
        this.f26853I = iM33971p6;
        for (int i24 = 0; i24 < this.f26854J.size(); i24++) {
            iM33974s4 += CodedOutputStream2.m33974s(23, this.f26854J.get(i24));
        }
        int iM33971p7 = 0;
        for (int i25 = 0; i25 < this.f26855K.size(); i25++) {
            iM33971p7 += CodedOutputStream2.m33971p(this.f26855K.get(i25).intValue());
        }
        int iM33974s5 = iM33974s4 + iM33971p7;
        if (!m26629R0().isEmpty()) {
            iM33974s5 = iM33974s5 + 2 + CodedOutputStream2.m33971p(iM33971p7);
        }
        this.f26856L = iM33971p7;
        if ((this.f26863k & 64) == 64) {
            iM33974s5 += CodedOutputStream2.m33974s(30, this.f26857M);
        }
        int iM33971p8 = 0;
        for (int i26 = 0; i26 < this.f26858N.size(); i26++) {
            iM33971p8 += CodedOutputStream2.m33971p(this.f26858N.get(i26).intValue());
        }
        int size = iM33974s5 + iM33971p8 + (m26648j1().size() * 2);
        if ((this.f26863k & 128) == 128) {
            size += CodedOutputStream2.m33974s(32, this.f26859O);
        }
        int iM34074t = size + m34074t() + this.f26862j.size();
        this.f26861Q = iM34074t;
        return iM34074t;
    }

    /* JADX INFO: renamed from: c1 */
    public C7974r m26641c1(int i10) {
        return this.f26845A.get(i10);
    }

    /* JADX INFO: renamed from: d1 */
    public int m26642d1() {
        return this.f26845A.size();
    }

    @Override // p390k8.GeneratedMessageLite2, p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<C7959c> mo26453e() {
        return f26844S;
    }

    /* JADX INFO: renamed from: e1 */
    public List<C7974r> m26643e1() {
        return this.f26845A;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo26454f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo26451c();
        GeneratedMessageLite2.d<MessageType>.a aVarM34079y = m34079y();
        if ((this.f26863k & 1) == 1) {
            codedOutputStream2.m33999a0(1, this.f26864l);
        }
        if (m26639a1().size() > 0) {
            codedOutputStream2.m34013o0(18);
            codedOutputStream2.m34013o0(this.f26870r);
        }
        for (int i10 = 0; i10 < this.f26869q.size(); i10++) {
            codedOutputStream2.m34000b0(this.f26869q.get(i10).intValue());
        }
        if ((this.f26863k & 2) == 2) {
            codedOutputStream2.m33999a0(3, this.f26865m);
        }
        if ((this.f26863k & 4) == 4) {
            codedOutputStream2.m33999a0(4, this.f26866n);
        }
        for (int i11 = 0; i11 < this.f26867o.size(); i11++) {
            codedOutputStream2.m34002d0(5, this.f26867o.get(i11));
        }
        for (int i12 = 0; i12 < this.f26868p.size(); i12++) {
            codedOutputStream2.m34002d0(6, this.f26868p.get(i12));
        }
        if (m26631T0().size() > 0) {
            codedOutputStream2.m34013o0(58);
            codedOutputStream2.m34013o0(this.f26872t);
        }
        for (int i13 = 0; i13 < this.f26871s.size(); i13++) {
            codedOutputStream2.m34000b0(this.f26871s.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.f26876x.size(); i14++) {
            codedOutputStream2.m34002d0(8, this.f26876x.get(i14));
        }
        for (int i15 = 0; i15 < this.f26877y.size(); i15++) {
            codedOutputStream2.m34002d0(9, this.f26877y.get(i15));
        }
        for (int i16 = 0; i16 < this.f26878z.size(); i16++) {
            codedOutputStream2.m34002d0(10, this.f26878z.get(i16));
        }
        for (int i17 = 0; i17 < this.f26845A.size(); i17++) {
            codedOutputStream2.m34002d0(11, this.f26845A.get(i17));
        }
        for (int i18 = 0; i18 < this.f26846B.size(); i18++) {
            codedOutputStream2.m34002d0(13, this.f26846B.get(i18));
        }
        if (m26635X0().size() > 0) {
            codedOutputStream2.m34013o0(130);
            codedOutputStream2.m34013o0(this.f26848D);
        }
        for (int i19 = 0; i19 < this.f26847C.size(); i19++) {
            codedOutputStream2.m34000b0(this.f26847C.get(i19).intValue());
        }
        if ((this.f26863k & 8) == 8) {
            codedOutputStream2.m33999a0(17, this.f26849E);
        }
        if ((this.f26863k & 16) == 16) {
            codedOutputStream2.m34002d0(18, this.f26850F);
        }
        if ((this.f26863k & 32) == 32) {
            codedOutputStream2.m33999a0(19, this.f26851G);
        }
        for (int i20 = 0; i20 < this.f26873u.size(); i20++) {
            codedOutputStream2.m34002d0(20, this.f26873u.get(i20));
        }
        if (m26665x0().size() > 0) {
            codedOutputStream2.m34013o0(170);
            codedOutputStream2.m34013o0(this.f26875w);
        }
        for (int i21 = 0; i21 < this.f26874v.size(); i21++) {
            codedOutputStream2.m34000b0(this.f26874v.get(i21).intValue());
        }
        if (m26625N0().size() > 0) {
            codedOutputStream2.m34013o0(178);
            codedOutputStream2.m34013o0(this.f26853I);
        }
        for (int i22 = 0; i22 < this.f26852H.size(); i22++) {
            codedOutputStream2.m34000b0(this.f26852H.get(i22).intValue());
        }
        for (int i23 = 0; i23 < this.f26854J.size(); i23++) {
            codedOutputStream2.m34002d0(23, this.f26854J.get(i23));
        }
        if (m26629R0().size() > 0) {
            codedOutputStream2.m34013o0(194);
            codedOutputStream2.m34013o0(this.f26856L);
        }
        for (int i24 = 0; i24 < this.f26855K.size(); i24++) {
            codedOutputStream2.m34000b0(this.f26855K.get(i24).intValue());
        }
        if ((this.f26863k & 64) == 64) {
            codedOutputStream2.m34002d0(30, this.f26857M);
        }
        for (int i25 = 0; i25 < this.f26858N.size(); i25++) {
            codedOutputStream2.m33999a0(31, this.f26858N.get(i25).intValue());
        }
        if ((this.f26863k & 128) == 128) {
            codedOutputStream2.m34002d0(32, this.f26859O);
        }
        aVarM34079y.m34081a(19000, codedOutputStream2);
        codedOutputStream2.m34007i0(this.f26862j);
    }

    /* JADX INFO: renamed from: f1 */
    public C7975s m26644f1(int i10) {
        return this.f26867o.get(i10);
    }

    /* JADX INFO: renamed from: g1 */
    public int m26645g1() {
        return this.f26867o.size();
    }

    /* JADX INFO: renamed from: h1 */
    public List<C7975s> m26646h1() {
        return this.f26867o;
    }

    /* JADX INFO: renamed from: i1 */
    public C7976t m26647i1() {
        return this.f26857M;
    }

    @Override // p390k8.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b10 = this.f26860P;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m26652n1()) {
            this.f26860P = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m26645g1(); i10++) {
            if (!m26644f1(i10).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m26637Z0(); i11++) {
            if (!m26636Y0(i11).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m26663w0(); i12++) {
            if (!m26662v0(i12).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < m26660t0(); i13++) {
            if (!m26658s0(i13).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < m26619H0(); i14++) {
            if (!m26618G0(i14).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < m26633V0(); i15++) {
            if (!m26632U0(i15).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < m26642d1(); i16++) {
            if (!m26641c1(i16).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < m26614C0(); i17++) {
            if (!m26613B0(i17).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        if (m26654p1() && !m26622K0().isInitialized()) {
            this.f26860P = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < m26627P0(); i18++) {
            if (!m26626O0(i18).isInitialized()) {
                this.f26860P = (byte) 0;
                return false;
            }
        }
        if (m26657r1() && !m26647i1().isInitialized()) {
            this.f26860P = (byte) 0;
            return false;
        }
        if (m34073r()) {
            this.f26860P = (byte) 1;
            return true;
        }
        this.f26860P = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j1 */
    public List<Integer> m26648j1() {
        return this.f26858N;
    }

    /* JADX INFO: renamed from: k1 */
    public C7979w m26649k1() {
        return this.f26859O;
    }

    /* JADX INFO: renamed from: l1 */
    public boolean m26650l1() {
        return (this.f26863k & 4) == 4;
    }

    /* JADX INFO: renamed from: m1 */
    public boolean m26651m1() {
        return (this.f26863k & 1) == 1;
    }

    /* JADX INFO: renamed from: n1 */
    public boolean m26652n1() {
        return (this.f26863k & 2) == 2;
    }

    /* JADX INFO: renamed from: o1 */
    public boolean m26653o1() {
        return (this.f26863k & 8) == 8;
    }

    /* JADX INFO: renamed from: p1 */
    public boolean m26654p1() {
        return (this.f26863k & 16) == 16;
    }

    /* JADX INFO: renamed from: q1 */
    public boolean m26655q1() {
        return (this.f26863k & 32) == 32;
    }

    /* JADX INFO: renamed from: r0 */
    public int m26656r0() {
        return this.f26866n;
    }

    /* JADX INFO: renamed from: r1 */
    public boolean m26657r1() {
        return (this.f26863k & 64) == 64;
    }

    /* JADX INFO: renamed from: s0 */
    public C7960d m26658s0(int i10) {
        return this.f26876x.get(i10);
    }

    /* JADX INFO: renamed from: s1 */
    public boolean m26659s1() {
        return (this.f26863k & 128) == 128;
    }

    /* JADX INFO: renamed from: t0 */
    public int m26660t0() {
        return this.f26876x.size();
    }

    /* JADX INFO: renamed from: u0 */
    public List<C7960d> m26661u0() {
        return this.f26876x;
    }

    /* JADX INFO: renamed from: v0 */
    public C7973q m26662v0(int i10) {
        return this.f26873u.get(i10);
    }

    /* JADX INFO: renamed from: w0 */
    public int m26663w0() {
        return this.f26873u.size();
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public b mo26452d() {
        return m26608u1();
    }

    /* JADX INFO: renamed from: x0 */
    public List<Integer> m26665x0() {
        return this.f26874v;
    }

    /* JADX INFO: renamed from: y0 */
    public List<C7973q> m26666y0() {
        return this.f26873u;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public b mo26450b() {
        return m26609v1(this);
    }

    public C7959c(GeneratedMessageLite2.c<C7959c, ?> cVar) {
        super(cVar);
        this.f26870r = -1;
        this.f26872t = -1;
        this.f26875w = -1;
        this.f26848D = -1;
        this.f26853I = -1;
        this.f26856L = -1;
        this.f26860P = (byte) -1;
        this.f26861Q = -1;
        this.f26862j = cVar.m34066k();
    }

    public C7959c(boolean z9) {
        this.f26870r = -1;
        this.f26872t = -1;
        this.f26875w = -1;
        this.f26848D = -1;
        this.f26853I = -1;
        this.f26856L = -1;
        this.f26860P = (byte) -1;
        this.f26861Q = -1;
        this.f26862j = ByteString4.f36577e;
    }

    /* JADX INFO: renamed from: d8.c$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C7959c, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: A */
        public int f26879A;

        /* JADX INFO: renamed from: C */
        public int f26881C;

        /* JADX INFO: renamed from: k */
        public int f26888k;

        /* JADX INFO: renamed from: m */
        public int f26890m;

        /* JADX INFO: renamed from: n */
        public int f26891n;

        /* JADX INFO: renamed from: l */
        public int f26889l = 6;

        /* JADX INFO: renamed from: o */
        public List<C7975s> f26892o = Collections.emptyList();

        /* JADX INFO: renamed from: p */
        public List<C7973q> f26893p = Collections.emptyList();

        /* JADX INFO: renamed from: q */
        public List<Integer> f26894q = Collections.emptyList();

        /* JADX INFO: renamed from: r */
        public List<Integer> f26895r = Collections.emptyList();

        /* JADX INFO: renamed from: s */
        public List<C7973q> f26896s = Collections.emptyList();

        /* JADX INFO: renamed from: t */
        public List<Integer> f26897t = Collections.emptyList();

        /* JADX INFO: renamed from: u */
        public List<C7960d> f26898u = Collections.emptyList();

        /* JADX INFO: renamed from: v */
        public List<C7965i> f26899v = Collections.emptyList();

        /* JADX INFO: renamed from: w */
        public List<C7970n> f26900w = Collections.emptyList();

        /* JADX INFO: renamed from: x */
        public List<C7974r> f26901x = Collections.emptyList();

        /* JADX INFO: renamed from: y */
        public List<C7963g> f26902y = Collections.emptyList();

        /* JADX INFO: renamed from: z */
        public List<Integer> f26903z = Collections.emptyList();

        /* JADX INFO: renamed from: B */
        public C7973q f26880B = C7973q.m27194Y();

        /* JADX INFO: renamed from: D */
        public List<Integer> f26882D = Collections.emptyList();

        /* JADX INFO: renamed from: E */
        public List<C7973q> f26883E = Collections.emptyList();

        /* JADX INFO: renamed from: F */
        public List<Integer> f26884F = Collections.emptyList();

        /* JADX INFO: renamed from: G */
        public C7976t f26885G = C7976t.m27395w();

        /* JADX INFO: renamed from: H */
        public List<Integer> f26886H = Collections.emptyList();

        /* JADX INFO: renamed from: I */
        public C7979w f26887I = C7979w.m27502u();

        public b() {
            m26669O();
        }

        /* JADX INFO: renamed from: w */
        public static b m26671w() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public final void m26672A() {
            if ((this.f26888k & 8192) != 8192) {
                this.f26902y = new ArrayList(this.f26902y);
                this.f26888k |= 8192;
            }
        }

        /* JADX INFO: renamed from: B */
        public final void m26673B() {
            if ((this.f26888k & 1024) != 1024) {
                this.f26899v = new ArrayList(this.f26899v);
                this.f26888k |= 1024;
            }
        }

        /* JADX INFO: renamed from: C */
        public final void m26674C() {
            if ((this.f26888k & 262144) != 262144) {
                this.f26882D = new ArrayList(this.f26882D);
                this.f26888k |= 262144;
            }
        }

        /* JADX INFO: renamed from: D */
        public final void m26675D() {
            if ((this.f26888k & 1048576) != 1048576) {
                this.f26884F = new ArrayList(this.f26884F);
                this.f26888k |= 1048576;
            }
        }

        /* JADX INFO: renamed from: E */
        public final void m26676E() {
            if ((this.f26888k & 524288) != 524288) {
                this.f26883E = new ArrayList(this.f26883E);
                this.f26888k |= 524288;
            }
        }

        /* JADX INFO: renamed from: F */
        public final void m26677F() {
            if ((this.f26888k & 64) != 64) {
                this.f26895r = new ArrayList(this.f26895r);
                this.f26888k |= 64;
            }
        }

        /* JADX INFO: renamed from: G */
        public final void m26678G() {
            if ((this.f26888k & 2048) != 2048) {
                this.f26900w = new ArrayList(this.f26900w);
                this.f26888k |= 2048;
            }
        }

        /* JADX INFO: renamed from: H */
        public final void m26679H() {
            if ((this.f26888k & 16384) != 16384) {
                this.f26903z = new ArrayList(this.f26903z);
                this.f26888k |= 16384;
            }
        }

        /* JADX INFO: renamed from: I */
        public final void m26680I() {
            if ((this.f26888k & 32) != 32) {
                this.f26894q = new ArrayList(this.f26894q);
                this.f26888k |= 32;
            }
        }

        /* JADX INFO: renamed from: J */
        public final void m26681J() {
            if ((this.f26888k & 16) != 16) {
                this.f26893p = new ArrayList(this.f26893p);
                this.f26888k |= 16;
            }
        }

        /* JADX INFO: renamed from: K */
        public final void m26682K() {
            if ((this.f26888k & 4096) != 4096) {
                this.f26901x = new ArrayList(this.f26901x);
                this.f26888k |= 4096;
            }
        }

        /* JADX INFO: renamed from: L */
        public final void m26683L() {
            if ((this.f26888k & 8) != 8) {
                this.f26892o = new ArrayList(this.f26892o);
                this.f26888k |= 8;
            }
        }

        /* JADX INFO: renamed from: M */
        public final void m26684M() {
            if ((this.f26888k & 4194304) != 4194304) {
                this.f26886H = new ArrayList(this.f26886H);
                this.f26888k |= 4194304;
            }
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public b mo26481l(C7959c c7959c) {
            if (c7959c == C7959c.m26611z0()) {
                return this;
            }
            if (c7959c.m26651m1()) {
                m26691V(c7959c.m26616E0());
            }
            if (c7959c.m26652n1()) {
                m26692W(c7959c.m26617F0());
            }
            if (c7959c.m26650l1()) {
                m26690U(c7959c.m26656r0());
            }
            if (!c7959c.f26867o.isEmpty()) {
                if (this.f26892o.isEmpty()) {
                    this.f26892o = c7959c.f26867o;
                    this.f26888k &= -9;
                } else {
                    m26683L();
                    this.f26892o.addAll(c7959c.f26867o);
                }
            }
            if (!c7959c.f26868p.isEmpty()) {
                if (this.f26893p.isEmpty()) {
                    this.f26893p = c7959c.f26868p;
                    this.f26888k &= -17;
                } else {
                    m26681J();
                    this.f26893p.addAll(c7959c.f26868p);
                }
            }
            if (!c7959c.f26869q.isEmpty()) {
                if (this.f26894q.isEmpty()) {
                    this.f26894q = c7959c.f26869q;
                    this.f26888k &= -33;
                } else {
                    m26680I();
                    this.f26894q.addAll(c7959c.f26869q);
                }
            }
            if (!c7959c.f26871s.isEmpty()) {
                if (this.f26895r.isEmpty()) {
                    this.f26895r = c7959c.f26871s;
                    this.f26888k &= -65;
                } else {
                    m26677F();
                    this.f26895r.addAll(c7959c.f26871s);
                }
            }
            if (!c7959c.f26873u.isEmpty()) {
                if (this.f26896s.isEmpty()) {
                    this.f26896s = c7959c.f26873u;
                    this.f26888k &= -129;
                } else {
                    m26701z();
                    this.f26896s.addAll(c7959c.f26873u);
                }
            }
            if (!c7959c.f26874v.isEmpty()) {
                if (this.f26897t.isEmpty()) {
                    this.f26897t = c7959c.f26874v;
                    this.f26888k &= -257;
                } else {
                    m26700y();
                    this.f26897t.addAll(c7959c.f26874v);
                }
            }
            if (!c7959c.f26876x.isEmpty()) {
                if (this.f26898u.isEmpty()) {
                    this.f26898u = c7959c.f26876x;
                    this.f26888k &= -513;
                } else {
                    m26699x();
                    this.f26898u.addAll(c7959c.f26876x);
                }
            }
            if (!c7959c.f26877y.isEmpty()) {
                if (this.f26899v.isEmpty()) {
                    this.f26899v = c7959c.f26877y;
                    this.f26888k &= -1025;
                } else {
                    m26673B();
                    this.f26899v.addAll(c7959c.f26877y);
                }
            }
            if (!c7959c.f26878z.isEmpty()) {
                if (this.f26900w.isEmpty()) {
                    this.f26900w = c7959c.f26878z;
                    this.f26888k &= -2049;
                } else {
                    m26678G();
                    this.f26900w.addAll(c7959c.f26878z);
                }
            }
            if (!c7959c.f26845A.isEmpty()) {
                if (this.f26901x.isEmpty()) {
                    this.f26901x = c7959c.f26845A;
                    this.f26888k &= -4097;
                } else {
                    m26682K();
                    this.f26901x.addAll(c7959c.f26845A);
                }
            }
            if (!c7959c.f26846B.isEmpty()) {
                if (this.f26902y.isEmpty()) {
                    this.f26902y = c7959c.f26846B;
                    this.f26888k &= -8193;
                } else {
                    m26672A();
                    this.f26902y.addAll(c7959c.f26846B);
                }
            }
            if (!c7959c.f26847C.isEmpty()) {
                if (this.f26903z.isEmpty()) {
                    this.f26903z = c7959c.f26847C;
                    this.f26888k &= -16385;
                } else {
                    m26679H();
                    this.f26903z.addAll(c7959c.f26847C);
                }
            }
            if (c7959c.m26653o1()) {
                m26693Y(c7959c.m26621J0());
            }
            if (c7959c.m26654p1()) {
                m26687R(c7959c.m26622K0());
            }
            if (c7959c.m26655q1()) {
                m26694Z(c7959c.m26623L0());
            }
            if (!c7959c.f26852H.isEmpty()) {
                if (this.f26882D.isEmpty()) {
                    this.f26882D = c7959c.f26852H;
                    this.f26888k &= -262145;
                } else {
                    m26674C();
                    this.f26882D.addAll(c7959c.f26852H);
                }
            }
            if (!c7959c.f26854J.isEmpty()) {
                if (this.f26883E.isEmpty()) {
                    this.f26883E = c7959c.f26854J;
                    this.f26888k &= -524289;
                } else {
                    m26676E();
                    this.f26883E.addAll(c7959c.f26854J);
                }
            }
            if (!c7959c.f26855K.isEmpty()) {
                if (this.f26884F.isEmpty()) {
                    this.f26884F = c7959c.f26855K;
                    this.f26888k &= -1048577;
                } else {
                    m26675D();
                    this.f26884F.addAll(c7959c.f26855K);
                }
            }
            if (c7959c.m26657r1()) {
                m26688S(c7959c.m26647i1());
            }
            if (!c7959c.f26858N.isEmpty()) {
                if (this.f26886H.isEmpty()) {
                    this.f26886H = c7959c.f26858N;
                    this.f26888k &= -4194305;
                } else {
                    m26684M();
                    this.f26886H.addAll(c7959c.f26858N);
                }
            }
            if (c7959c.m26659s1()) {
                m26689T(c7959c.m26649k1());
            }
            m34071r(c7959c);
            m34067m(m34066k().m33883b(c7959c.f26862j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C7959c c7959c = null;
            try {
                try {
                    C7959c c7959cMo26458d = C7959c.f26844S.mo26458d(codedInputStream2, extensionRegistryLite2);
                    if (c7959cMo26458d != null) {
                        mo26481l(c7959cMo26458d);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e10) {
                    C7959c c7959c2 = (C7959c) e10.m34101a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c7959c = c7959c2;
                        if (c7959c != null) {
                            mo26481l(c7959c);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c7959c != null) {
                    mo26481l(c7959c);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: R */
        public b m26687R(C7973q c7973q) {
            if ((this.f26888k & 65536) != 65536 || this.f26880B == C7973q.m27194Y()) {
                this.f26880B = c7973q;
            } else {
                this.f26880B = C7973q.m27197z0(this.f26880B).mo26481l(c7973q).m27280u();
            }
            this.f26888k |= 65536;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public b m26688S(C7976t c7976t) {
            if ((this.f26888k & 2097152) != 2097152 || this.f26885G == C7976t.m27395w()) {
                this.f26885G = c7976t;
            } else {
                this.f26885G = C7976t.m27389E(this.f26885G).mo26481l(c7976t).m27408p();
            }
            this.f26888k |= 2097152;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public b m26689T(C7979w c7979w) {
            if ((this.f26888k & 8388608) != 8388608 || this.f26887I == C7979w.m27502u()) {
                this.f26887I = c7979w;
            } else {
                this.f26887I = C7979w.m27505z(this.f26887I).mo26481l(c7979w).m27515p();
            }
            this.f26888k |= 8388608;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public b m26690U(int i10) {
            this.f26888k |= 4;
            this.f26891n = i10;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public b m26691V(int i10) {
            this.f26888k |= 1;
            this.f26889l = i10;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public b m26692W(int i10) {
            this.f26888k |= 2;
            this.f26890m = i10;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public b m26693Y(int i10) {
            this.f26888k |= 32768;
            this.f26879A = i10;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public b m26694Z(int i10) {
            this.f26888k |= 131072;
            this.f26881C = i10;
            return this;
        }

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C7959c build() {
            C7959c c7959cM26697u = m26697u();
            if (c7959cM26697u.isInitialized()) {
                return c7959cM26697u;
            }
            throw AbstractMessageLite2.a.m33859i(c7959cM26697u);
        }

        /* JADX INFO: renamed from: u */
        public C7959c m26697u() {
            C7959c c7959c = new C7959c(this);
            int i10 = this.f26888k;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c7959c.f26864l = this.f26889l;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c7959c.f26865m = this.f26890m;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c7959c.f26866n = this.f26891n;
            if ((this.f26888k & 8) == 8) {
                this.f26892o = Collections.unmodifiableList(this.f26892o);
                this.f26888k &= -9;
            }
            c7959c.f26867o = this.f26892o;
            if ((this.f26888k & 16) == 16) {
                this.f26893p = Collections.unmodifiableList(this.f26893p);
                this.f26888k &= -17;
            }
            c7959c.f26868p = this.f26893p;
            if ((this.f26888k & 32) == 32) {
                this.f26894q = Collections.unmodifiableList(this.f26894q);
                this.f26888k &= -33;
            }
            c7959c.f26869q = this.f26894q;
            if ((this.f26888k & 64) == 64) {
                this.f26895r = Collections.unmodifiableList(this.f26895r);
                this.f26888k &= -65;
            }
            c7959c.f26871s = this.f26895r;
            if ((this.f26888k & 128) == 128) {
                this.f26896s = Collections.unmodifiableList(this.f26896s);
                this.f26888k &= -129;
            }
            c7959c.f26873u = this.f26896s;
            if ((this.f26888k & 256) == 256) {
                this.f26897t = Collections.unmodifiableList(this.f26897t);
                this.f26888k &= -257;
            }
            c7959c.f26874v = this.f26897t;
            if ((this.f26888k & 512) == 512) {
                this.f26898u = Collections.unmodifiableList(this.f26898u);
                this.f26888k &= -513;
            }
            c7959c.f26876x = this.f26898u;
            if ((this.f26888k & 1024) == 1024) {
                this.f26899v = Collections.unmodifiableList(this.f26899v);
                this.f26888k &= -1025;
            }
            c7959c.f26877y = this.f26899v;
            if ((this.f26888k & 2048) == 2048) {
                this.f26900w = Collections.unmodifiableList(this.f26900w);
                this.f26888k &= -2049;
            }
            c7959c.f26878z = this.f26900w;
            if ((this.f26888k & 4096) == 4096) {
                this.f26901x = Collections.unmodifiableList(this.f26901x);
                this.f26888k &= -4097;
            }
            c7959c.f26845A = this.f26901x;
            if ((this.f26888k & 8192) == 8192) {
                this.f26902y = Collections.unmodifiableList(this.f26902y);
                this.f26888k &= -8193;
            }
            c7959c.f26846B = this.f26902y;
            if ((this.f26888k & 16384) == 16384) {
                this.f26903z = Collections.unmodifiableList(this.f26903z);
                this.f26888k &= -16385;
            }
            c7959c.f26847C = this.f26903z;
            if ((i10 & 32768) == 32768) {
                i11 |= 8;
            }
            c7959c.f26849E = this.f26879A;
            if ((i10 & 65536) == 65536) {
                i11 |= 16;
            }
            c7959c.f26850F = this.f26880B;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            c7959c.f26851G = this.f26881C;
            if ((this.f26888k & 262144) == 262144) {
                this.f26882D = Collections.unmodifiableList(this.f26882D);
                this.f26888k &= -262145;
            }
            c7959c.f26852H = this.f26882D;
            if ((this.f26888k & 524288) == 524288) {
                this.f26883E = Collections.unmodifiableList(this.f26883E);
                this.f26888k &= -524289;
            }
            c7959c.f26854J = this.f26883E;
            if ((this.f26888k & 1048576) == 1048576) {
                this.f26884F = Collections.unmodifiableList(this.f26884F);
                this.f26888k &= -1048577;
            }
            c7959c.f26855K = this.f26884F;
            if ((i10 & 2097152) == 2097152) {
                i11 |= 64;
            }
            c7959c.f26857M = this.f26885G;
            if ((this.f26888k & 4194304) == 4194304) {
                this.f26886H = Collections.unmodifiableList(this.f26886H);
                this.f26888k &= -4194305;
            }
            c7959c.f26858N = this.f26886H;
            if ((i10 & 8388608) == 8388608) {
                i11 |= 128;
            }
            c7959c.f26859O = this.f26887I;
            c7959c.f26863k = i11;
            return c7959c;
        }

        @Override // p390k8.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b mo26478g() {
            return m26671w().mo26481l(m26697u());
        }

        /* JADX INFO: renamed from: x */
        public final void m26699x() {
            if ((this.f26888k & 512) != 512) {
                this.f26898u = new ArrayList(this.f26898u);
                this.f26888k |= 512;
            }
        }

        /* JADX INFO: renamed from: y */
        public final void m26700y() {
            if ((this.f26888k & 256) != 256) {
                this.f26897t = new ArrayList(this.f26897t);
                this.f26888k |= 256;
            }
        }

        /* JADX INFO: renamed from: z */
        public final void m26701z() {
            if ((this.f26888k & 128) != 128) {
                this.f26896s = new ArrayList(this.f26896s);
                this.f26888k |= 128;
            }
        }

        /* JADX INFO: renamed from: O */
        private void m26669O() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7959c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        boolean z9;
        this.f26870r = -1;
        this.f26872t = -1;
        this.f26875w = -1;
        this.f26848D = -1;
        this.f26853I = -1;
        this.f26856L = -1;
        this.f26860P = (byte) -1;
        this.f26861Q = -1;
        m26607t1();
        ByteString4.b bVarM33881r = ByteString4.m33881r();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(bVarM33881r, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM33915K = codedInputStream2.m33915K();
                    switch (iM33915K) {
                        case 0:
                            z9 = true;
                            z10 = true;
                            continue;
                        case 8:
                            z9 = true;
                            this.f26863k |= 1;
                            this.f26864l = codedInputStream2.m33939s();
                            continue;
                        case 16:
                            if ((i10 & 32) != 32) {
                                this.f26869q = new ArrayList();
                                i10 |= 32;
                            }
                            this.f26869q.add(Integer.valueOf(codedInputStream2.m33939s()));
                            break;
                        case 18:
                            int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 32) != 32 && codedInputStream2.m33927e() > 0) {
                                this.f26869q = new ArrayList();
                                i10 |= 32;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26869q.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j);
                            break;
                        case 24:
                            this.f26863k |= 2;
                            this.f26865m = codedInputStream2.m33939s();
                            break;
                        case 32:
                            this.f26863k |= 4;
                            this.f26866n = codedInputStream2.m33939s();
                            break;
                        case 42:
                            if ((i10 & 8) != 8) {
                                this.f26867o = new ArrayList();
                                i10 |= 8;
                            }
                            this.f26867o.add((C7975s) codedInputStream2.m33941u(C7975s.f27178v, extensionRegistryLite2));
                            break;
                        case 50:
                            if ((i10 & 16) != 16) {
                                this.f26868p = new ArrayList();
                                i10 |= 16;
                            }
                            this.f26868p.add((C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2));
                            break;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            if ((i10 & 64) != 64) {
                                this.f26871s = new ArrayList();
                                i10 |= 64;
                            }
                            this.f26871s.add(Integer.valueOf(codedInputStream2.m33939s()));
                            break;
                        case 58:
                            int iM33930j2 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 64) != 64 && codedInputStream2.m33927e() > 0) {
                                this.f26871s = new ArrayList();
                                i10 |= 64;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26871s.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j2);
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                            if ((i10 & 512) != 512) {
                                this.f26876x = new ArrayList();
                                i10 |= 512;
                            }
                            this.f26876x.add((C7960d) codedInputStream2.m33941u(C7960d.f26905r, extensionRegistryLite2));
                            break;
                        case 74:
                            if ((i10 & 1024) != 1024) {
                                this.f26877y = new ArrayList();
                                i10 |= 1024;
                            }
                            this.f26877y.add((C7965i) codedInputStream2.m33941u(C7965i.f26971D, extensionRegistryLite2));
                            break;
                        case 82:
                            if ((i10 & 2048) != 2048) {
                                this.f26878z = new ArrayList();
                                i10 |= 2048;
                            }
                            this.f26878z.add((C7970n) codedInputStream2.m33941u(C7970n.f27039D, extensionRegistryLite2));
                            break;
                        case 90:
                            if ((i10 & 4096) != 4096) {
                                this.f26845A = new ArrayList();
                                i10 |= 4096;
                            }
                            this.f26845A.add((C7974r) codedInputStream2.m33941u(C7974r.f27153x, extensionRegistryLite2));
                            break;
                        case 106:
                            if ((i10 & 8192) != 8192) {
                                this.f26846B = new ArrayList();
                                i10 |= 8192;
                            }
                            this.f26846B.add((C7963g) codedInputStream2.m33941u(C7963g.f26941p, extensionRegistryLite2));
                            break;
                        case 128:
                            if ((i10 & 16384) != 16384) {
                                this.f26847C = new ArrayList();
                                i10 |= 16384;
                            }
                            this.f26847C.add(Integer.valueOf(codedInputStream2.m33939s()));
                            break;
                        case 130:
                            int iM33930j3 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 16384) != 16384 && codedInputStream2.m33927e() > 0) {
                                this.f26847C = new ArrayList();
                                i10 |= 16384;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26847C.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j3);
                            break;
                        case SyslogConstants.LOG_LOCAL1 /* 136 */:
                            this.f26863k |= 8;
                            this.f26849E = codedInputStream2.m33939s();
                            break;
                        case 146:
                            C7973q.c cVarM27199B0 = (this.f26863k & 16) == 16 ? this.f26850F.mo26450b() : null;
                            C7973q c7973q = (C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2);
                            this.f26850F = c7973q;
                            if (cVarM27199B0 != 0) {
                                cVarM27199B0.mo26481l(c7973q);
                                this.f26850F = cVarM27199B0.m27280u();
                            }
                            this.f26863k |= 16;
                            break;
                        case SyslogConstants.LOG_LOCAL3 /* 152 */:
                            this.f26863k |= 32;
                            this.f26851G = codedInputStream2.m33939s();
                            break;
                        case 162:
                            if ((i10 & 128) != 128) {
                                this.f26873u = new ArrayList();
                                i10 |= 128;
                            }
                            this.f26873u.add((C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2));
                            break;
                        case SyslogConstants.LOG_LOCAL5 /* 168 */:
                            if ((i10 & 256) != 256) {
                                this.f26874v = new ArrayList();
                                i10 |= 256;
                            }
                            this.f26874v.add(Integer.valueOf(codedInputStream2.m33939s()));
                            break;
                        case 170:
                            int iM33930j4 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 256) != 256 && codedInputStream2.m33927e() > 0) {
                                this.f26874v = new ArrayList();
                                i10 |= 256;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26874v.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j4);
                            break;
                        case SyslogConstants.LOG_LOCAL6 /* 176 */:
                            if ((i10 & 262144) != 262144) {
                                this.f26852H = new ArrayList();
                                i10 |= 262144;
                            }
                            this.f26852H.add(Integer.valueOf(codedInputStream2.m33939s()));
                            break;
                        case 178:
                            int iM33930j5 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 262144) != 262144 && codedInputStream2.m33927e() > 0) {
                                this.f26852H = new ArrayList();
                                i10 |= 262144;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26852H.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j5);
                            break;
                        case 186:
                            if ((i10 & 524288) != 524288) {
                                this.f26854J = new ArrayList();
                                i10 |= 524288;
                            }
                            this.f26854J.add((C7973q) codedInputStream2.m33941u(C7973q.f27104C, extensionRegistryLite2));
                            break;
                        case 192:
                            if ((i10 & 1048576) != 1048576) {
                                this.f26855K = new ArrayList();
                                i10 |= 1048576;
                            }
                            this.f26855K.add(Integer.valueOf(codedInputStream2.m33939s()));
                            break;
                        case 194:
                            int iM33930j6 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 1048576) != 1048576 && codedInputStream2.m33927e() > 0) {
                                this.f26855K = new ArrayList();
                                i10 |= 1048576;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26855K.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j6);
                            break;
                        case 242:
                            C7976t.b bVarM27399G = (this.f26863k & 64) == 64 ? this.f26857M.mo26450b() : null;
                            C7976t c7976t = (C7976t) codedInputStream2.m33941u(C7976t.f27199p, extensionRegistryLite2);
                            this.f26857M = c7976t;
                            if (bVarM27399G != 0) {
                                bVarM27399G.mo26481l(c7976t);
                                this.f26857M = bVarM27399G.m27408p();
                            }
                            this.f26863k |= 64;
                            break;
                        case 248:
                            if ((i10 & 4194304) != 4194304) {
                                this.f26858N = new ArrayList();
                                i10 |= 4194304;
                            }
                            this.f26858N.add(Integer.valueOf(codedInputStream2.m33939s()));
                            break;
                        case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                            int iM33930j7 = codedInputStream2.m33930j(codedInputStream2.m33906A());
                            if ((i10 & 4194304) != 4194304 && codedInputStream2.m33927e() > 0) {
                                this.f26858N = new ArrayList();
                                i10 |= 4194304;
                            }
                            while (codedInputStream2.m33927e() > 0) {
                                this.f26858N.add(Integer.valueOf(codedInputStream2.m33939s()));
                            }
                            codedInputStream2.m33929i(iM33930j7);
                            break;
                        case 258:
                            C7979w.b bVarM27507B = (this.f26863k & 128) == 128 ? this.f26859O.mo26450b() : null;
                            C7979w c7979w = (C7979w) codedInputStream2.m33941u(C7979w.f27248n, extensionRegistryLite2);
                            this.f26859O = c7979w;
                            if (bVarM27507B != 0) {
                                bVarM27507B.mo26481l(c7979w);
                                this.f26859O = bVarM27507B.m27515p();
                            }
                            this.f26863k |= 128;
                            break;
                        default:
                            if (!mo34065o(codedInputStream2, codedOutputStream2M33955J, extensionRegistryLite2, iM33915K)) {
                                z10 = true;
                            }
                            break;
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f26869q = Collections.unmodifiableList(this.f26869q);
                    }
                    if ((i10 & 8) == 8) {
                        this.f26867o = Collections.unmodifiableList(this.f26867o);
                    }
                    if ((i10 & 16) == 16) {
                        this.f26868p = Collections.unmodifiableList(this.f26868p);
                    }
                    if ((i10 & 64) == 64) {
                        this.f26871s = Collections.unmodifiableList(this.f26871s);
                    }
                    if ((i10 & 512) == 512) {
                        this.f26876x = Collections.unmodifiableList(this.f26876x);
                    }
                    if ((i10 & 1024) == 1024) {
                        this.f26877y = Collections.unmodifiableList(this.f26877y);
                    }
                    if ((i10 & 2048) == 2048) {
                        this.f26878z = Collections.unmodifiableList(this.f26878z);
                    }
                    if ((i10 & 4096) == 4096) {
                        this.f26845A = Collections.unmodifiableList(this.f26845A);
                    }
                    if ((i10 & 8192) == 8192) {
                        this.f26846B = Collections.unmodifiableList(this.f26846B);
                    }
                    if ((i10 & 16384) == 16384) {
                        this.f26847C = Collections.unmodifiableList(this.f26847C);
                    }
                    if ((i10 & 128) == 128) {
                        this.f26873u = Collections.unmodifiableList(this.f26873u);
                    }
                    if ((i10 & 256) == 256) {
                        this.f26874v = Collections.unmodifiableList(this.f26874v);
                    }
                    if ((i10 & 262144) == 262144) {
                        this.f26852H = Collections.unmodifiableList(this.f26852H);
                    }
                    if ((i10 & 524288) == 524288) {
                        this.f26854J = Collections.unmodifiableList(this.f26854J);
                    }
                    if ((i10 & 1048576) == 1048576) {
                        this.f26855K = Collections.unmodifiableList(this.f26855K);
                    }
                    if ((i10 & 4194304) == 4194304) {
                        this.f26858N = Collections.unmodifiableList(this.f26858N);
                    }
                    try {
                        codedOutputStream2M33955J.m33982I();
                    } catch (IOException unused) {
                    } finally {
                        this.f26862j = bVarM33881r.m33900v();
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
        if ((i10 & 32) == 32) {
            this.f26869q = Collections.unmodifiableList(this.f26869q);
        }
        if ((i10 & 8) == 8) {
            this.f26867o = Collections.unmodifiableList(this.f26867o);
        }
        if ((i10 & 16) == 16) {
            this.f26868p = Collections.unmodifiableList(this.f26868p);
        }
        if ((i10 & 64) == 64) {
            this.f26871s = Collections.unmodifiableList(this.f26871s);
        }
        if ((i10 & 512) == 512) {
            this.f26876x = Collections.unmodifiableList(this.f26876x);
        }
        if ((i10 & 1024) == 1024) {
            this.f26877y = Collections.unmodifiableList(this.f26877y);
        }
        if ((i10 & 2048) == 2048) {
            this.f26878z = Collections.unmodifiableList(this.f26878z);
        }
        if ((i10 & 4096) == 4096) {
            this.f26845A = Collections.unmodifiableList(this.f26845A);
        }
        if ((i10 & 8192) == 8192) {
            this.f26846B = Collections.unmodifiableList(this.f26846B);
        }
        if ((i10 & 16384) == 16384) {
            this.f26847C = Collections.unmodifiableList(this.f26847C);
        }
        if ((i10 & 128) == 128) {
            this.f26873u = Collections.unmodifiableList(this.f26873u);
        }
        if ((i10 & 256) == 256) {
            this.f26874v = Collections.unmodifiableList(this.f26874v);
        }
        if ((i10 & 262144) == 262144) {
            this.f26852H = Collections.unmodifiableList(this.f26852H);
        }
        if ((i10 & 524288) == 524288) {
            this.f26854J = Collections.unmodifiableList(this.f26854J);
        }
        if ((i10 & 1048576) == 1048576) {
            this.f26855K = Collections.unmodifiableList(this.f26855K);
        }
        if ((i10 & 4194304) == 4194304) {
            this.f26858N = Collections.unmodifiableList(this.f26858N);
        }
        try {
            codedOutputStream2M33955J.m33982I();
        } catch (IOException unused2) {
        } finally {
            this.f26862j = bVarM33881r.m33900v();
        }
        mo34064l();
    }
}
