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
import p437s7.Internal3;
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.c */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6529c extends GeneratedMessageLite2.d<C6529c> implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: R */
    public static final C6529c f17632R;

    /* JADX INFO: renamed from: S */
    public static Parser9<C6529c> f17633S = new a();

    /* JADX INFO: renamed from: A */
    public List<C6544r> f17634A;

    /* JADX INFO: renamed from: B */
    public List<C6533g> f17635B;

    /* JADX INFO: renamed from: C */
    public List<Integer> f17636C;

    /* JADX INFO: renamed from: D */
    public int f17637D;

    /* JADX INFO: renamed from: E */
    public int f17638E;

    /* JADX INFO: renamed from: F */
    public C6543q f17639F;

    /* JADX INFO: renamed from: G */
    public int f17640G;

    /* JADX INFO: renamed from: H */
    public List<Integer> f17641H;

    /* JADX INFO: renamed from: I */
    public int f17642I;

    /* JADX INFO: renamed from: J */
    public List<C6543q> f17643J;

    /* JADX INFO: renamed from: K */
    public List<Integer> f17644K;

    /* JADX INFO: renamed from: L */
    public int f17645L;

    /* JADX INFO: renamed from: M */
    public C6546t f17646M;

    /* JADX INFO: renamed from: N */
    public List<Integer> f17647N;

    /* JADX INFO: renamed from: O */
    public C6549w f17648O;

    /* JADX INFO: renamed from: P */
    public byte f17649P;

    /* JADX INFO: renamed from: Q */
    public int f17650Q;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f17651j;

    /* JADX INFO: renamed from: k */
    public int f17652k;

    /* JADX INFO: renamed from: l */
    public int f17653l;

    /* JADX INFO: renamed from: m */
    public int f17654m;

    /* JADX INFO: renamed from: n */
    public int f17655n;

    /* JADX INFO: renamed from: o */
    public List<C6545s> f17656o;

    /* JADX INFO: renamed from: p */
    public List<C6543q> f17657p;

    /* JADX INFO: renamed from: q */
    public List<Integer> f17658q;

    /* JADX INFO: renamed from: r */
    public int f17659r;

    /* JADX INFO: renamed from: s */
    public List<Integer> f17660s;

    /* JADX INFO: renamed from: t */
    public int f17661t;

    /* JADX INFO: renamed from: u */
    public List<C6543q> f17662u;

    /* JADX INFO: renamed from: v */
    public List<Integer> f17663v;

    /* JADX INFO: renamed from: w */
    public int f17664w;

    /* JADX INFO: renamed from: x */
    public List<C6530d> f17665x;

    /* JADX INFO: renamed from: y */
    public List<C6535i> f17666y;

    /* JADX INFO: renamed from: z */
    public List<C6540n> f17667z;

    /* JADX INFO: renamed from: l7.c$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6529c> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6529c mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6529c(codedInputStream2, extensionRegistryLite2);
        }
    }

    /* JADX INFO: renamed from: l7.c$c */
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

        /* JADX INFO: renamed from: l7.c$c$a */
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
            switch (i9) {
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
        C6529c c6529c = new C6529c(true);
        f17632R = c6529c;
        c6529c.m20220t1();
    }

    /* JADX INFO: renamed from: t1 */
    private void m20220t1() {
        this.f17653l = 6;
        this.f17654m = 0;
        this.f17655n = 0;
        this.f17656o = Collections.emptyList();
        this.f17657p = Collections.emptyList();
        this.f17658q = Collections.emptyList();
        this.f17660s = Collections.emptyList();
        this.f17662u = Collections.emptyList();
        this.f17663v = Collections.emptyList();
        this.f17665x = Collections.emptyList();
        this.f17666y = Collections.emptyList();
        this.f17667z = Collections.emptyList();
        this.f17634A = Collections.emptyList();
        this.f17635B = Collections.emptyList();
        this.f17636C = Collections.emptyList();
        this.f17638E = 0;
        this.f17639F = C6543q.m20807Y();
        this.f17640G = 0;
        this.f17641H = Collections.emptyList();
        this.f17643J = Collections.emptyList();
        this.f17644K = Collections.emptyList();
        this.f17646M = C6546t.m21008w();
        this.f17647N = Collections.emptyList();
        this.f17648O = C6549w.m21115u();
    }

    /* JADX INFO: renamed from: u1 */
    public static b m20221u1() {
        return b.m20284w();
    }

    /* JADX INFO: renamed from: v1 */
    public static b m20222v1(C6529c c6529c) {
        return m20221u1().mo20094l(c6529c);
    }

    /* JADX INFO: renamed from: x1 */
    public static C6529c m20223x1(InputStream inputStream, ExtensionRegistryLite2 extensionRegistryLite2) {
        return f17633S.mo23920a(inputStream, extensionRegistryLite2);
    }

    /* JADX INFO: renamed from: z0 */
    public static C6529c m20224z0() {
        return f17632R;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public C6529c mo20251a() {
        return f17632R;
    }

    /* JADX INFO: renamed from: B0 */
    public C6533g m20226B0(int i9) {
        return this.f17635B.get(i9);
    }

    /* JADX INFO: renamed from: C0 */
    public int m20227C0() {
        return this.f17635B.size();
    }

    /* JADX INFO: renamed from: D0 */
    public List<C6533g> m20228D0() {
        return this.f17635B;
    }

    /* JADX INFO: renamed from: E0 */
    public int m20229E0() {
        return this.f17653l;
    }

    /* JADX INFO: renamed from: F0 */
    public int m20230F0() {
        return this.f17654m;
    }

    /* JADX INFO: renamed from: G0 */
    public C6535i m20231G0(int i9) {
        return this.f17666y.get(i9);
    }

    /* JADX INFO: renamed from: H0 */
    public int m20232H0() {
        return this.f17666y.size();
    }

    /* JADX INFO: renamed from: I0 */
    public List<C6535i> m20233I0() {
        return this.f17666y;
    }

    /* JADX INFO: renamed from: J0 */
    public int m20234J0() {
        return this.f17638E;
    }

    /* JADX INFO: renamed from: K0 */
    public C6543q m20235K0() {
        return this.f17639F;
    }

    /* JADX INFO: renamed from: L0 */
    public int m20236L0() {
        return this.f17640G;
    }

    /* JADX INFO: renamed from: M0 */
    public int m20237M0() {
        return this.f17641H.size();
    }

    /* JADX INFO: renamed from: N0 */
    public List<Integer> m20238N0() {
        return this.f17641H;
    }

    /* JADX INFO: renamed from: O0 */
    public C6543q m20239O0(int i9) {
        return this.f17643J.get(i9);
    }

    /* JADX INFO: renamed from: P0 */
    public int m20240P0() {
        return this.f17643J.size();
    }

    /* JADX INFO: renamed from: Q0 */
    public int m20241Q0() {
        return this.f17644K.size();
    }

    /* JADX INFO: renamed from: R0 */
    public List<Integer> m20242R0() {
        return this.f17644K;
    }

    /* JADX INFO: renamed from: S0 */
    public List<C6543q> m20243S0() {
        return this.f17643J;
    }

    /* JADX INFO: renamed from: T0 */
    public List<Integer> m20244T0() {
        return this.f17660s;
    }

    /* JADX INFO: renamed from: U0 */
    public C6540n m20245U0(int i9) {
        return this.f17667z.get(i9);
    }

    /* JADX INFO: renamed from: V0 */
    public int m20246V0() {
        return this.f17667z.size();
    }

    /* JADX INFO: renamed from: W0 */
    public List<C6540n> m20247W0() {
        return this.f17667z;
    }

    /* JADX INFO: renamed from: X0 */
    public List<Integer> m20248X0() {
        return this.f17636C;
    }

    /* JADX INFO: renamed from: Y0 */
    public C6543q m20249Y0(int i9) {
        return this.f17657p.get(i9);
    }

    /* JADX INFO: renamed from: Z0 */
    public int m20250Z0() {
        return this.f17657p.size();
    }

    /* JADX INFO: renamed from: a1 */
    public List<Integer> m20252a1() {
        return this.f17658q;
    }

    /* JADX INFO: renamed from: b1 */
    public List<C6543q> m20253b1() {
        return this.f17657p;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17650Q;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = (this.f17652k & 1) == 1 ? CodedOutputStream2.m24030o(1, this.f17653l) : 0;
        int iM24031p = 0;
        for (int i10 = 0; i10 < this.f17658q.size(); i10++) {
            iM24031p += CodedOutputStream2.m24031p(this.f17658q.get(i10).intValue());
        }
        int iM24034s = iM24030o + iM24031p;
        if (!m20252a1().isEmpty()) {
            iM24034s = iM24034s + 1 + CodedOutputStream2.m24031p(iM24031p);
        }
        this.f17659r = iM24031p;
        if ((this.f17652k & 2) == 2) {
            iM24034s += CodedOutputStream2.m24030o(3, this.f17654m);
        }
        if ((this.f17652k & 4) == 4) {
            iM24034s += CodedOutputStream2.m24030o(4, this.f17655n);
        }
        for (int i11 = 0; i11 < this.f17656o.size(); i11++) {
            iM24034s += CodedOutputStream2.m24034s(5, this.f17656o.get(i11));
        }
        for (int i12 = 0; i12 < this.f17657p.size(); i12++) {
            iM24034s += CodedOutputStream2.m24034s(6, this.f17657p.get(i12));
        }
        int iM24031p2 = 0;
        for (int i13 = 0; i13 < this.f17660s.size(); i13++) {
            iM24031p2 += CodedOutputStream2.m24031p(this.f17660s.get(i13).intValue());
        }
        int iM24034s2 = iM24034s + iM24031p2;
        if (!m20244T0().isEmpty()) {
            iM24034s2 = iM24034s2 + 1 + CodedOutputStream2.m24031p(iM24031p2);
        }
        this.f17661t = iM24031p2;
        for (int i14 = 0; i14 < this.f17665x.size(); i14++) {
            iM24034s2 += CodedOutputStream2.m24034s(8, this.f17665x.get(i14));
        }
        for (int i15 = 0; i15 < this.f17666y.size(); i15++) {
            iM24034s2 += CodedOutputStream2.m24034s(9, this.f17666y.get(i15));
        }
        for (int i16 = 0; i16 < this.f17667z.size(); i16++) {
            iM24034s2 += CodedOutputStream2.m24034s(10, this.f17667z.get(i16));
        }
        for (int i17 = 0; i17 < this.f17634A.size(); i17++) {
            iM24034s2 += CodedOutputStream2.m24034s(11, this.f17634A.get(i17));
        }
        for (int i18 = 0; i18 < this.f17635B.size(); i18++) {
            iM24034s2 += CodedOutputStream2.m24034s(13, this.f17635B.get(i18));
        }
        int iM24031p3 = 0;
        for (int i19 = 0; i19 < this.f17636C.size(); i19++) {
            iM24031p3 += CodedOutputStream2.m24031p(this.f17636C.get(i19).intValue());
        }
        int iM24034s3 = iM24034s2 + iM24031p3;
        if (!m20248X0().isEmpty()) {
            iM24034s3 = iM24034s3 + 2 + CodedOutputStream2.m24031p(iM24031p3);
        }
        this.f17637D = iM24031p3;
        if ((this.f17652k & 8) == 8) {
            iM24034s3 += CodedOutputStream2.m24030o(17, this.f17638E);
        }
        if ((this.f17652k & 16) == 16) {
            iM24034s3 += CodedOutputStream2.m24034s(18, this.f17639F);
        }
        if ((this.f17652k & 32) == 32) {
            iM24034s3 += CodedOutputStream2.m24030o(19, this.f17640G);
        }
        for (int i20 = 0; i20 < this.f17662u.size(); i20++) {
            iM24034s3 += CodedOutputStream2.m24034s(20, this.f17662u.get(i20));
        }
        int iM24031p4 = 0;
        for (int i21 = 0; i21 < this.f17663v.size(); i21++) {
            iM24031p4 += CodedOutputStream2.m24031p(this.f17663v.get(i21).intValue());
        }
        int iM24031p5 = iM24034s3 + iM24031p4;
        if (!m20278x0().isEmpty()) {
            iM24031p5 = iM24031p5 + 2 + CodedOutputStream2.m24031p(iM24031p4);
        }
        this.f17664w = iM24031p4;
        int iM24031p6 = 0;
        for (int i22 = 0; i22 < this.f17641H.size(); i22++) {
            iM24031p6 += CodedOutputStream2.m24031p(this.f17641H.get(i22).intValue());
        }
        int iM24034s4 = iM24031p5 + iM24031p6;
        if (!m20238N0().isEmpty()) {
            iM24034s4 = iM24034s4 + 2 + CodedOutputStream2.m24031p(iM24031p6);
        }
        this.f17642I = iM24031p6;
        for (int i23 = 0; i23 < this.f17643J.size(); i23++) {
            iM24034s4 += CodedOutputStream2.m24034s(23, this.f17643J.get(i23));
        }
        int iM24031p7 = 0;
        for (int i24 = 0; i24 < this.f17644K.size(); i24++) {
            iM24031p7 += CodedOutputStream2.m24031p(this.f17644K.get(i24).intValue());
        }
        int iM24034s5 = iM24034s4 + iM24031p7;
        if (!m20242R0().isEmpty()) {
            iM24034s5 = iM24034s5 + 2 + CodedOutputStream2.m24031p(iM24031p7);
        }
        this.f17645L = iM24031p7;
        if ((this.f17652k & 64) == 64) {
            iM24034s5 += CodedOutputStream2.m24034s(30, this.f17646M);
        }
        int iM24031p8 = 0;
        for (int i25 = 0; i25 < this.f17647N.size(); i25++) {
            iM24031p8 += CodedOutputStream2.m24031p(this.f17647N.get(i25).intValue());
        }
        int size = iM24034s5 + iM24031p8 + (m20261j1().size() * 2);
        if ((this.f17652k & 128) == 128) {
            size += CodedOutputStream2.m24034s(32, this.f17648O);
        }
        int iM24134t = size + m24134t() + this.f17651j.size();
        this.f17650Q = iM24134t;
        return iM24134t;
    }

    /* JADX INFO: renamed from: c1 */
    public C6544r m20254c1(int i9) {
        return this.f17634A.get(i9);
    }

    /* JADX INFO: renamed from: d1 */
    public int m20255d1() {
        return this.f17634A.size();
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6529c> mo20066e() {
        return f17633S;
    }

    /* JADX INFO: renamed from: e1 */
    public List<C6544r> m20256e1() {
        return this.f17634A;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        GeneratedMessageLite2.d<MessageType>.a aVarM24139y = m24139y();
        if ((this.f17652k & 1) == 1) {
            codedOutputStream2.m24059a0(1, this.f17653l);
        }
        if (m20252a1().size() > 0) {
            codedOutputStream2.m24073o0(18);
            codedOutputStream2.m24073o0(this.f17659r);
        }
        for (int i9 = 0; i9 < this.f17658q.size(); i9++) {
            codedOutputStream2.m24060b0(this.f17658q.get(i9).intValue());
        }
        if ((this.f17652k & 2) == 2) {
            codedOutputStream2.m24059a0(3, this.f17654m);
        }
        if ((this.f17652k & 4) == 4) {
            codedOutputStream2.m24059a0(4, this.f17655n);
        }
        for (int i10 = 0; i10 < this.f17656o.size(); i10++) {
            codedOutputStream2.m24062d0(5, this.f17656o.get(i10));
        }
        for (int i11 = 0; i11 < this.f17657p.size(); i11++) {
            codedOutputStream2.m24062d0(6, this.f17657p.get(i11));
        }
        if (m20244T0().size() > 0) {
            codedOutputStream2.m24073o0(58);
            codedOutputStream2.m24073o0(this.f17661t);
        }
        for (int i12 = 0; i12 < this.f17660s.size(); i12++) {
            codedOutputStream2.m24060b0(this.f17660s.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f17665x.size(); i13++) {
            codedOutputStream2.m24062d0(8, this.f17665x.get(i13));
        }
        for (int i14 = 0; i14 < this.f17666y.size(); i14++) {
            codedOutputStream2.m24062d0(9, this.f17666y.get(i14));
        }
        for (int i15 = 0; i15 < this.f17667z.size(); i15++) {
            codedOutputStream2.m24062d0(10, this.f17667z.get(i15));
        }
        for (int i16 = 0; i16 < this.f17634A.size(); i16++) {
            codedOutputStream2.m24062d0(11, this.f17634A.get(i16));
        }
        for (int i17 = 0; i17 < this.f17635B.size(); i17++) {
            codedOutputStream2.m24062d0(13, this.f17635B.get(i17));
        }
        if (m20248X0().size() > 0) {
            codedOutputStream2.m24073o0(130);
            codedOutputStream2.m24073o0(this.f17637D);
        }
        for (int i18 = 0; i18 < this.f17636C.size(); i18++) {
            codedOutputStream2.m24060b0(this.f17636C.get(i18).intValue());
        }
        if ((this.f17652k & 8) == 8) {
            codedOutputStream2.m24059a0(17, this.f17638E);
        }
        if ((this.f17652k & 16) == 16) {
            codedOutputStream2.m24062d0(18, this.f17639F);
        }
        if ((this.f17652k & 32) == 32) {
            codedOutputStream2.m24059a0(19, this.f17640G);
        }
        for (int i19 = 0; i19 < this.f17662u.size(); i19++) {
            codedOutputStream2.m24062d0(20, this.f17662u.get(i19));
        }
        if (m20278x0().size() > 0) {
            codedOutputStream2.m24073o0(170);
            codedOutputStream2.m24073o0(this.f17664w);
        }
        for (int i20 = 0; i20 < this.f17663v.size(); i20++) {
            codedOutputStream2.m24060b0(this.f17663v.get(i20).intValue());
        }
        if (m20238N0().size() > 0) {
            codedOutputStream2.m24073o0(178);
            codedOutputStream2.m24073o0(this.f17642I);
        }
        for (int i21 = 0; i21 < this.f17641H.size(); i21++) {
            codedOutputStream2.m24060b0(this.f17641H.get(i21).intValue());
        }
        for (int i22 = 0; i22 < this.f17643J.size(); i22++) {
            codedOutputStream2.m24062d0(23, this.f17643J.get(i22));
        }
        if (m20242R0().size() > 0) {
            codedOutputStream2.m24073o0(194);
            codedOutputStream2.m24073o0(this.f17645L);
        }
        for (int i23 = 0; i23 < this.f17644K.size(); i23++) {
            codedOutputStream2.m24060b0(this.f17644K.get(i23).intValue());
        }
        if ((this.f17652k & 64) == 64) {
            codedOutputStream2.m24062d0(30, this.f17646M);
        }
        for (int i24 = 0; i24 < this.f17647N.size(); i24++) {
            codedOutputStream2.m24059a0(31, this.f17647N.get(i24).intValue());
        }
        if ((this.f17652k & 128) == 128) {
            codedOutputStream2.m24062d0(32, this.f17648O);
        }
        aVarM24139y.m24141a(19000, codedOutputStream2);
        codedOutputStream2.m24067i0(this.f17651j);
    }

    /* JADX INFO: renamed from: f1 */
    public C6545s m20257f1(int i9) {
        return this.f17656o.get(i9);
    }

    /* JADX INFO: renamed from: g1 */
    public int m20258g1() {
        return this.f17656o.size();
    }

    /* JADX INFO: renamed from: h1 */
    public List<C6545s> m20259h1() {
        return this.f17656o;
    }

    /* JADX INFO: renamed from: i1 */
    public C6546t m20260i1() {
        return this.f17646M;
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17649P;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m20265n1()) {
            this.f17649P = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < m20258g1(); i9++) {
            if (!m20257f1(i9).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < m20250Z0(); i10++) {
            if (!m20249Y0(i10).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m20276w0(); i11++) {
            if (!m20275v0(i11).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m20273t0(); i12++) {
            if (!m20271s0(i12).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < m20232H0(); i13++) {
            if (!m20231G0(i13).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < m20246V0(); i14++) {
            if (!m20245U0(i14).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < m20255d1(); i15++) {
            if (!m20254c1(i15).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < m20227C0(); i16++) {
            if (!m20226B0(i16).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        if (m20267p1() && !m20235K0().isInitialized()) {
            this.f17649P = (byte) 0;
            return false;
        }
        for (int i17 = 0; i17 < m20240P0(); i17++) {
            if (!m20239O0(i17).isInitialized()) {
                this.f17649P = (byte) 0;
                return false;
            }
        }
        if (m20270r1() && !m20260i1().isInitialized()) {
            this.f17649P = (byte) 0;
            return false;
        }
        if (m24133s()) {
            this.f17649P = (byte) 1;
            return true;
        }
        this.f17649P = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: j1 */
    public List<Integer> m20261j1() {
        return this.f17647N;
    }

    /* JADX INFO: renamed from: k1 */
    public C6549w m20262k1() {
        return this.f17648O;
    }

    /* JADX INFO: renamed from: l1 */
    public boolean m20263l1() {
        return (this.f17652k & 4) == 4;
    }

    /* JADX INFO: renamed from: m1 */
    public boolean m20264m1() {
        return (this.f17652k & 1) == 1;
    }

    /* JADX INFO: renamed from: n1 */
    public boolean m20265n1() {
        return (this.f17652k & 2) == 2;
    }

    /* JADX INFO: renamed from: o1 */
    public boolean m20266o1() {
        return (this.f17652k & 8) == 8;
    }

    /* JADX INFO: renamed from: p1 */
    public boolean m20267p1() {
        return (this.f17652k & 16) == 16;
    }

    /* JADX INFO: renamed from: q1 */
    public boolean m20268q1() {
        return (this.f17652k & 32) == 32;
    }

    /* JADX INFO: renamed from: r0 */
    public int m20269r0() {
        return this.f17655n;
    }

    /* JADX INFO: renamed from: r1 */
    public boolean m20270r1() {
        return (this.f17652k & 64) == 64;
    }

    /* JADX INFO: renamed from: s0 */
    public C6530d m20271s0(int i9) {
        return this.f17665x.get(i9);
    }

    /* JADX INFO: renamed from: s1 */
    public boolean m20272s1() {
        return (this.f17652k & 128) == 128;
    }

    /* JADX INFO: renamed from: t0 */
    public int m20273t0() {
        return this.f17665x.size();
    }

    /* JADX INFO: renamed from: u0 */
    public List<C6530d> m20274u0() {
        return this.f17665x;
    }

    /* JADX INFO: renamed from: v0 */
    public C6543q m20275v0(int i9) {
        return this.f17662u.get(i9);
    }

    /* JADX INFO: renamed from: w0 */
    public int m20276w0() {
        return this.f17662u.size();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m20221u1();
    }

    /* JADX INFO: renamed from: x0 */
    public List<Integer> m20278x0() {
        return this.f17663v;
    }

    /* JADX INFO: renamed from: y0 */
    public List<C6543q> m20279y0() {
        return this.f17662u;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m20222v1(this);
    }

    public C6529c(GeneratedMessageLite2.c<C6529c, ?> cVar) {
        super(cVar);
        this.f17659r = -1;
        this.f17661t = -1;
        this.f17664w = -1;
        this.f17637D = -1;
        this.f17642I = -1;
        this.f17645L = -1;
        this.f17649P = (byte) -1;
        this.f17650Q = -1;
        this.f17651j = cVar.m24126k();
    }

    public C6529c(boolean z9) {
        this.f17659r = -1;
        this.f17661t = -1;
        this.f17664w = -1;
        this.f17637D = -1;
        this.f17642I = -1;
        this.f17645L = -1;
        this.f17649P = (byte) -1;
        this.f17650Q = -1;
        this.f17651j = ByteString4.f20256e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6529c(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        boolean z9;
        this.f17659r = -1;
        this.f17661t = -1;
        this.f17664w = -1;
        this.f17637D = -1;
        this.f17642I = -1;
        this.f17645L = -1;
        this.f17649P = (byte) -1;
        this.f17650Q = -1;
        m20220t1();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z10 = false;
        int i9 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iM23975K = codedInputStream2.m23975K();
                        switch (iM23975K) {
                            case 0:
                                z9 = true;
                                z10 = true;
                                continue;
                            case 8:
                                z9 = true;
                                this.f17652k |= 1;
                                this.f17653l = codedInputStream2.m23999s();
                                continue;
                            case 16:
                                if ((i9 & 32) != 32) {
                                    this.f17658q = new ArrayList();
                                    i9 |= 32;
                                }
                                this.f17658q.add(Integer.valueOf(codedInputStream2.m23999s()));
                                break;
                            case 18:
                                int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 32) != 32 && codedInputStream2.m23987e() > 0) {
                                    this.f17658q = new ArrayList();
                                    i9 |= 32;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17658q.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j);
                                break;
                            case 24:
                                this.f17652k |= 2;
                                this.f17654m = codedInputStream2.m23999s();
                                break;
                            case 32:
                                this.f17652k |= 4;
                                this.f17655n = codedInputStream2.m23999s();
                                break;
                            case 42:
                                if ((i9 & 8) != 8) {
                                    this.f17656o = new ArrayList();
                                    i9 |= 8;
                                }
                                this.f17656o.add((C6545s) codedInputStream2.m24001u(C6545s.f17967v, extensionRegistryLite2));
                                break;
                            case 50:
                                if ((i9 & 16) != 16) {
                                    this.f17657p = new ArrayList();
                                    i9 |= 16;
                                }
                                this.f17657p.add((C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2));
                                break;
                            case SyslogConstants.LOG_NEWS /* 56 */:
                                if ((i9 & 64) != 64) {
                                    this.f17660s = new ArrayList();
                                    i9 |= 64;
                                }
                                this.f17660s.add(Integer.valueOf(codedInputStream2.m23999s()));
                                break;
                            case 58:
                                int iM23990j2 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 64) != 64 && codedInputStream2.m23987e() > 0) {
                                    this.f17660s = new ArrayList();
                                    i9 |= 64;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17660s.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j2);
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                                if ((i9 & 512) != 512) {
                                    this.f17665x = new ArrayList();
                                    i9 |= 512;
                                }
                                this.f17665x.add((C6530d) codedInputStream2.m24001u(C6530d.f17694r, extensionRegistryLite2));
                                break;
                            case 74:
                                if ((i9 & 1024) != 1024) {
                                    this.f17666y = new ArrayList();
                                    i9 |= 1024;
                                }
                                this.f17666y.add((C6535i) codedInputStream2.m24001u(C6535i.f17760D, extensionRegistryLite2));
                                break;
                            case 82:
                                if ((i9 & 2048) != 2048) {
                                    this.f17667z = new ArrayList();
                                    i9 |= 2048;
                                }
                                this.f17667z.add((C6540n) codedInputStream2.m24001u(C6540n.f17828D, extensionRegistryLite2));
                                break;
                            case 90:
                                if ((i9 & 4096) != 4096) {
                                    this.f17634A = new ArrayList();
                                    i9 |= 4096;
                                }
                                this.f17634A.add((C6544r) codedInputStream2.m24001u(C6544r.f17942x, extensionRegistryLite2));
                                break;
                            case 106:
                                if ((i9 & 8192) != 8192) {
                                    this.f17635B = new ArrayList();
                                    i9 |= 8192;
                                }
                                this.f17635B.add((C6533g) codedInputStream2.m24001u(C6533g.f17730p, extensionRegistryLite2));
                                break;
                            case 128:
                                if ((i9 & 16384) != 16384) {
                                    this.f17636C = new ArrayList();
                                    i9 |= 16384;
                                }
                                this.f17636C.add(Integer.valueOf(codedInputStream2.m23999s()));
                                break;
                            case 130:
                                int iM23990j3 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 16384) != 16384 && codedInputStream2.m23987e() > 0) {
                                    this.f17636C = new ArrayList();
                                    i9 |= 16384;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17636C.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j3);
                                break;
                            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                                this.f17652k |= 8;
                                this.f17638E = codedInputStream2.m23999s();
                                break;
                            case 146:
                                C6543q.c cVarM20812B0 = (this.f17652k & 16) == 16 ? this.f17639F.mo20063b() : null;
                                C6543q c6543q = (C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2);
                                this.f17639F = c6543q;
                                if (cVarM20812B0 != 0) {
                                    cVarM20812B0.mo20094l(c6543q);
                                    this.f17639F = cVarM20812B0.m20893u();
                                }
                                this.f17652k |= 16;
                                break;
                            case SyslogConstants.LOG_LOCAL3 /* 152 */:
                                this.f17652k |= 32;
                                this.f17640G = codedInputStream2.m23999s();
                                break;
                            case 162:
                                if ((i9 & 128) != 128) {
                                    this.f17662u = new ArrayList();
                                    i9 |= 128;
                                }
                                this.f17662u.add((C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2));
                                break;
                            case SyslogConstants.LOG_LOCAL5 /* 168 */:
                                if ((i9 & 256) != 256) {
                                    this.f17663v = new ArrayList();
                                    i9 |= 256;
                                }
                                this.f17663v.add(Integer.valueOf(codedInputStream2.m23999s()));
                                break;
                            case 170:
                                int iM23990j4 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 256) != 256 && codedInputStream2.m23987e() > 0) {
                                    this.f17663v = new ArrayList();
                                    i9 |= 256;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17663v.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j4);
                                break;
                            case SyslogConstants.LOG_LOCAL6 /* 176 */:
                                if ((i9 & 262144) != 262144) {
                                    this.f17641H = new ArrayList();
                                    i9 |= 262144;
                                }
                                this.f17641H.add(Integer.valueOf(codedInputStream2.m23999s()));
                                break;
                            case 178:
                                int iM23990j5 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 262144) != 262144 && codedInputStream2.m23987e() > 0) {
                                    this.f17641H = new ArrayList();
                                    i9 |= 262144;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17641H.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j5);
                                break;
                            case 186:
                                if ((i9 & 524288) != 524288) {
                                    this.f17643J = new ArrayList();
                                    i9 |= 524288;
                                }
                                this.f17643J.add((C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2));
                                break;
                            case 192:
                                if ((i9 & 1048576) != 1048576) {
                                    this.f17644K = new ArrayList();
                                    i9 |= 1048576;
                                }
                                this.f17644K.add(Integer.valueOf(codedInputStream2.m23999s()));
                                break;
                            case 194:
                                int iM23990j6 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 1048576) != 1048576 && codedInputStream2.m23987e() > 0) {
                                    this.f17644K = new ArrayList();
                                    i9 |= 1048576;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17644K.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j6);
                                break;
                            case 242:
                                C6546t.b bVarM21012G = (this.f17652k & 64) == 64 ? this.f17646M.mo20063b() : null;
                                C6546t c6546t = (C6546t) codedInputStream2.m24001u(C6546t.f17988p, extensionRegistryLite2);
                                this.f17646M = c6546t;
                                if (bVarM21012G != 0) {
                                    bVarM21012G.mo20094l(c6546t);
                                    this.f17646M = bVarM21012G.m21021p();
                                }
                                this.f17652k |= 64;
                                break;
                            case 248:
                                if ((i9 & 4194304) != 4194304) {
                                    this.f17647N = new ArrayList();
                                    i9 |= 4194304;
                                }
                                this.f17647N.add(Integer.valueOf(codedInputStream2.m23999s()));
                                break;
                            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                int iM23990j7 = codedInputStream2.m23990j(codedInputStream2.m23966A());
                                if ((i9 & 4194304) != 4194304 && codedInputStream2.m23987e() > 0) {
                                    this.f17647N = new ArrayList();
                                    i9 |= 4194304;
                                }
                                while (codedInputStream2.m23987e() > 0) {
                                    this.f17647N.add(Integer.valueOf(codedInputStream2.m23999s()));
                                }
                                codedInputStream2.m23989i(iM23990j7);
                                break;
                            case 258:
                                C6549w.b bVarM21120B = (this.f17652k & 128) == 128 ? this.f17648O.mo20063b() : null;
                                C6549w c6549w = (C6549w) codedInputStream2.m24001u(C6549w.f18037n, extensionRegistryLite2);
                                this.f17648O = c6549w;
                                if (bVarM21120B != 0) {
                                    bVarM21120B.mo20094l(c6549w);
                                    this.f17648O = bVarM21120B.m21128p();
                                }
                                this.f17652k |= 128;
                                break;
                            default:
                                if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                                    z10 = true;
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
                if ((i9 & 32) == 32) {
                    this.f17658q = Collections.unmodifiableList(this.f17658q);
                }
                if ((i9 & 8) == 8) {
                    this.f17656o = Collections.unmodifiableList(this.f17656o);
                }
                if ((i9 & 16) == 16) {
                    this.f17657p = Collections.unmodifiableList(this.f17657p);
                }
                if ((i9 & 64) == 64) {
                    this.f17660s = Collections.unmodifiableList(this.f17660s);
                }
                if ((i9 & 512) == 512) {
                    this.f17665x = Collections.unmodifiableList(this.f17665x);
                }
                if ((i9 & 1024) == 1024) {
                    this.f17666y = Collections.unmodifiableList(this.f17666y);
                }
                if ((i9 & 2048) == 2048) {
                    this.f17667z = Collections.unmodifiableList(this.f17667z);
                }
                if ((i9 & 4096) == 4096) {
                    this.f17634A = Collections.unmodifiableList(this.f17634A);
                }
                if ((i9 & 8192) == 8192) {
                    this.f17635B = Collections.unmodifiableList(this.f17635B);
                }
                if ((i9 & 16384) == 16384) {
                    this.f17636C = Collections.unmodifiableList(this.f17636C);
                }
                if ((i9 & 128) == 128) {
                    this.f17662u = Collections.unmodifiableList(this.f17662u);
                }
                if ((i9 & 256) == 256) {
                    this.f17663v = Collections.unmodifiableList(this.f17663v);
                }
                if ((i9 & 262144) == 262144) {
                    this.f17641H = Collections.unmodifiableList(this.f17641H);
                }
                if ((i9 & 524288) == 524288) {
                    this.f17643J = Collections.unmodifiableList(this.f17643J);
                }
                if ((i9 & 1048576) == 1048576) {
                    this.f17644K = Collections.unmodifiableList(this.f17644K);
                }
                if ((i9 & 4194304) == 4194304) {
                    this.f17647N = Collections.unmodifiableList(this.f17647N);
                }
                try {
                    codedOutputStream2M24015J.m24042I();
                } catch (IOException unused) {
                } finally {
                    this.f17651j = bVarM23941r.m23960u();
                }
                mo24124l();
                throw th;
            }
        }
        if ((i9 & 32) == 32) {
            this.f17658q = Collections.unmodifiableList(this.f17658q);
        }
        if ((i9 & 8) == 8) {
            this.f17656o = Collections.unmodifiableList(this.f17656o);
        }
        if ((i9 & 16) == 16) {
            this.f17657p = Collections.unmodifiableList(this.f17657p);
        }
        if ((i9 & 64) == 64) {
            this.f17660s = Collections.unmodifiableList(this.f17660s);
        }
        if ((i9 & 512) == 512) {
            this.f17665x = Collections.unmodifiableList(this.f17665x);
        }
        if ((i9 & 1024) == 1024) {
            this.f17666y = Collections.unmodifiableList(this.f17666y);
        }
        if ((i9 & 2048) == 2048) {
            this.f17667z = Collections.unmodifiableList(this.f17667z);
        }
        if ((i9 & 4096) == 4096) {
            this.f17634A = Collections.unmodifiableList(this.f17634A);
        }
        if ((i9 & 8192) == 8192) {
            this.f17635B = Collections.unmodifiableList(this.f17635B);
        }
        if ((i9 & 16384) == 16384) {
            this.f17636C = Collections.unmodifiableList(this.f17636C);
        }
        if ((i9 & 128) == 128) {
            this.f17662u = Collections.unmodifiableList(this.f17662u);
        }
        if ((i9 & 256) == 256) {
            this.f17663v = Collections.unmodifiableList(this.f17663v);
        }
        if ((i9 & 262144) == 262144) {
            this.f17641H = Collections.unmodifiableList(this.f17641H);
        }
        if ((i9 & 524288) == 524288) {
            this.f17643J = Collections.unmodifiableList(this.f17643J);
        }
        if ((i9 & 1048576) == 1048576) {
            this.f17644K = Collections.unmodifiableList(this.f17644K);
        }
        if ((i9 & 4194304) == 4194304) {
            this.f17647N = Collections.unmodifiableList(this.f17647N);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17651j = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.c$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.c<C6529c, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: A */
        public int f17668A;

        /* JADX INFO: renamed from: C */
        public int f17670C;

        /* JADX INFO: renamed from: k */
        public int f17677k;

        /* JADX INFO: renamed from: m */
        public int f17679m;

        /* JADX INFO: renamed from: n */
        public int f17680n;

        /* JADX INFO: renamed from: l */
        public int f17678l = 6;

        /* JADX INFO: renamed from: o */
        public List<C6545s> f17681o = Collections.emptyList();

        /* JADX INFO: renamed from: p */
        public List<C6543q> f17682p = Collections.emptyList();

        /* JADX INFO: renamed from: q */
        public List<Integer> f17683q = Collections.emptyList();

        /* JADX INFO: renamed from: r */
        public List<Integer> f17684r = Collections.emptyList();

        /* JADX INFO: renamed from: s */
        public List<C6543q> f17685s = Collections.emptyList();

        /* JADX INFO: renamed from: t */
        public List<Integer> f17686t = Collections.emptyList();

        /* JADX INFO: renamed from: u */
        public List<C6530d> f17687u = Collections.emptyList();

        /* JADX INFO: renamed from: v */
        public List<C6535i> f17688v = Collections.emptyList();

        /* JADX INFO: renamed from: w */
        public List<C6540n> f17689w = Collections.emptyList();

        /* JADX INFO: renamed from: x */
        public List<C6544r> f17690x = Collections.emptyList();

        /* JADX INFO: renamed from: y */
        public List<C6533g> f17691y = Collections.emptyList();

        /* JADX INFO: renamed from: z */
        public List<Integer> f17692z = Collections.emptyList();

        /* JADX INFO: renamed from: B */
        public C6543q f17669B = C6543q.m20807Y();

        /* JADX INFO: renamed from: D */
        public List<Integer> f17671D = Collections.emptyList();

        /* JADX INFO: renamed from: E */
        public List<C6543q> f17672E = Collections.emptyList();

        /* JADX INFO: renamed from: F */
        public List<Integer> f17673F = Collections.emptyList();

        /* JADX INFO: renamed from: G */
        public C6546t f17674G = C6546t.m21008w();

        /* JADX INFO: renamed from: H */
        public List<Integer> f17675H = Collections.emptyList();

        /* JADX INFO: renamed from: I */
        public C6549w f17676I = C6549w.m21115u();

        public b() {
            m20282O();
        }

        /* JADX INFO: renamed from: w */
        public static b m20284w() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public final void m20285A() {
            if ((this.f17677k & 8192) != 8192) {
                this.f17691y = new ArrayList(this.f17691y);
                this.f17677k |= 8192;
            }
        }

        /* JADX INFO: renamed from: B */
        public final void m20286B() {
            if ((this.f17677k & 1024) != 1024) {
                this.f17688v = new ArrayList(this.f17688v);
                this.f17677k |= 1024;
            }
        }

        /* JADX INFO: renamed from: C */
        public final void m20287C() {
            if ((this.f17677k & 262144) != 262144) {
                this.f17671D = new ArrayList(this.f17671D);
                this.f17677k |= 262144;
            }
        }

        /* JADX INFO: renamed from: D */
        public final void m20288D() {
            if ((this.f17677k & 1048576) != 1048576) {
                this.f17673F = new ArrayList(this.f17673F);
                this.f17677k |= 1048576;
            }
        }

        /* JADX INFO: renamed from: E */
        public final void m20289E() {
            if ((this.f17677k & 524288) != 524288) {
                this.f17672E = new ArrayList(this.f17672E);
                this.f17677k |= 524288;
            }
        }

        /* JADX INFO: renamed from: F */
        public final void m20290F() {
            if ((this.f17677k & 64) != 64) {
                this.f17684r = new ArrayList(this.f17684r);
                this.f17677k |= 64;
            }
        }

        /* JADX INFO: renamed from: G */
        public final void m20291G() {
            if ((this.f17677k & 2048) != 2048) {
                this.f17689w = new ArrayList(this.f17689w);
                this.f17677k |= 2048;
            }
        }

        /* JADX INFO: renamed from: H */
        public final void m20292H() {
            if ((this.f17677k & 16384) != 16384) {
                this.f17692z = new ArrayList(this.f17692z);
                this.f17677k |= 16384;
            }
        }

        /* JADX INFO: renamed from: I */
        public final void m20293I() {
            if ((this.f17677k & 32) != 32) {
                this.f17683q = new ArrayList(this.f17683q);
                this.f17677k |= 32;
            }
        }

        /* JADX INFO: renamed from: J */
        public final void m20294J() {
            if ((this.f17677k & 16) != 16) {
                this.f17682p = new ArrayList(this.f17682p);
                this.f17677k |= 16;
            }
        }

        /* JADX INFO: renamed from: K */
        public final void m20295K() {
            if ((this.f17677k & 4096) != 4096) {
                this.f17690x = new ArrayList(this.f17690x);
                this.f17677k |= 4096;
            }
        }

        /* JADX INFO: renamed from: L */
        public final void m20296L() {
            if ((this.f17677k & 8) != 8) {
                this.f17681o = new ArrayList(this.f17681o);
                this.f17677k |= 8;
            }
        }

        /* JADX INFO: renamed from: M */
        public final void m20297M() {
            if ((this.f17677k & 4194304) != 4194304) {
                this.f17675H = new ArrayList(this.f17675H);
                this.f17677k |= 4194304;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6529c c6529c) {
            if (c6529c == C6529c.m20224z0()) {
                return this;
            }
            if (c6529c.m20264m1()) {
                m20304V(c6529c.m20229E0());
            }
            if (c6529c.m20265n1()) {
                m20305X(c6529c.m20230F0());
            }
            if (c6529c.m20263l1()) {
                m20303U(c6529c.m20269r0());
            }
            if (!c6529c.f17656o.isEmpty()) {
                if (this.f17681o.isEmpty()) {
                    this.f17681o = c6529c.f17656o;
                    this.f17677k &= -9;
                } else {
                    m20296L();
                    this.f17681o.addAll(c6529c.f17656o);
                }
            }
            if (!c6529c.f17657p.isEmpty()) {
                if (this.f17682p.isEmpty()) {
                    this.f17682p = c6529c.f17657p;
                    this.f17677k &= -17;
                } else {
                    m20294J();
                    this.f17682p.addAll(c6529c.f17657p);
                }
            }
            if (!c6529c.f17658q.isEmpty()) {
                if (this.f17683q.isEmpty()) {
                    this.f17683q = c6529c.f17658q;
                    this.f17677k &= -33;
                } else {
                    m20293I();
                    this.f17683q.addAll(c6529c.f17658q);
                }
            }
            if (!c6529c.f17660s.isEmpty()) {
                if (this.f17684r.isEmpty()) {
                    this.f17684r = c6529c.f17660s;
                    this.f17677k &= -65;
                } else {
                    m20290F();
                    this.f17684r.addAll(c6529c.f17660s);
                }
            }
            if (!c6529c.f17662u.isEmpty()) {
                if (this.f17685s.isEmpty()) {
                    this.f17685s = c6529c.f17662u;
                    this.f17677k &= -129;
                } else {
                    m20314z();
                    this.f17685s.addAll(c6529c.f17662u);
                }
            }
            if (!c6529c.f17663v.isEmpty()) {
                if (this.f17686t.isEmpty()) {
                    this.f17686t = c6529c.f17663v;
                    this.f17677k &= -257;
                } else {
                    m20313y();
                    this.f17686t.addAll(c6529c.f17663v);
                }
            }
            if (!c6529c.f17665x.isEmpty()) {
                if (this.f17687u.isEmpty()) {
                    this.f17687u = c6529c.f17665x;
                    this.f17677k &= -513;
                } else {
                    m20312x();
                    this.f17687u.addAll(c6529c.f17665x);
                }
            }
            if (!c6529c.f17666y.isEmpty()) {
                if (this.f17688v.isEmpty()) {
                    this.f17688v = c6529c.f17666y;
                    this.f17677k &= -1025;
                } else {
                    m20286B();
                    this.f17688v.addAll(c6529c.f17666y);
                }
            }
            if (!c6529c.f17667z.isEmpty()) {
                if (this.f17689w.isEmpty()) {
                    this.f17689w = c6529c.f17667z;
                    this.f17677k &= -2049;
                } else {
                    m20291G();
                    this.f17689w.addAll(c6529c.f17667z);
                }
            }
            if (!c6529c.f17634A.isEmpty()) {
                if (this.f17690x.isEmpty()) {
                    this.f17690x = c6529c.f17634A;
                    this.f17677k &= -4097;
                } else {
                    m20295K();
                    this.f17690x.addAll(c6529c.f17634A);
                }
            }
            if (!c6529c.f17635B.isEmpty()) {
                if (this.f17691y.isEmpty()) {
                    this.f17691y = c6529c.f17635B;
                    this.f17677k &= -8193;
                } else {
                    m20285A();
                    this.f17691y.addAll(c6529c.f17635B);
                }
            }
            if (!c6529c.f17636C.isEmpty()) {
                if (this.f17692z.isEmpty()) {
                    this.f17692z = c6529c.f17636C;
                    this.f17677k &= -16385;
                } else {
                    m20292H();
                    this.f17692z.addAll(c6529c.f17636C);
                }
            }
            if (c6529c.m20266o1()) {
                m20306Y(c6529c.m20234J0());
            }
            if (c6529c.m20267p1()) {
                m20300R(c6529c.m20235K0());
            }
            if (c6529c.m20268q1()) {
                m20307Z(c6529c.m20236L0());
            }
            if (!c6529c.f17641H.isEmpty()) {
                if (this.f17671D.isEmpty()) {
                    this.f17671D = c6529c.f17641H;
                    this.f17677k &= -262145;
                } else {
                    m20287C();
                    this.f17671D.addAll(c6529c.f17641H);
                }
            }
            if (!c6529c.f17643J.isEmpty()) {
                if (this.f17672E.isEmpty()) {
                    this.f17672E = c6529c.f17643J;
                    this.f17677k &= -524289;
                } else {
                    m20289E();
                    this.f17672E.addAll(c6529c.f17643J);
                }
            }
            if (!c6529c.f17644K.isEmpty()) {
                if (this.f17673F.isEmpty()) {
                    this.f17673F = c6529c.f17644K;
                    this.f17677k &= -1048577;
                } else {
                    m20288D();
                    this.f17673F.addAll(c6529c.f17644K);
                }
            }
            if (c6529c.m20270r1()) {
                m20301S(c6529c.m20260i1());
            }
            if (!c6529c.f17647N.isEmpty()) {
                if (this.f17675H.isEmpty()) {
                    this.f17675H = c6529c.f17647N;
                    this.f17677k &= -4194305;
                } else {
                    m20297M();
                    this.f17675H.addAll(c6529c.f17647N);
                }
            }
            if (c6529c.m20272s1()) {
                m20302T(c6529c.m20262k1());
            }
            m24131r(c6529c);
            m24127m(m24126k().m23943b(c6529c.f17651j));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6529c c6529c = null;
            try {
                try {
                    C6529c c6529cMo20071b = C6529c.f17633S.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6529cMo20071b != null) {
                        mo20094l(c6529cMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6529c c6529c2 = (C6529c) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6529c = c6529c2;
                        if (c6529c != null) {
                            mo20094l(c6529c);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6529c != null) {
                    mo20094l(c6529c);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: R */
        public b m20300R(C6543q c6543q) {
            if ((this.f17677k & 65536) != 65536 || this.f17669B == C6543q.m20807Y()) {
                this.f17669B = c6543q;
            } else {
                this.f17669B = C6543q.m20810z0(this.f17669B).mo20094l(c6543q).m20893u();
            }
            this.f17677k |= 65536;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public b m20301S(C6546t c6546t) {
            if ((this.f17677k & 2097152) != 2097152 || this.f17674G == C6546t.m21008w()) {
                this.f17674G = c6546t;
            } else {
                this.f17674G = C6546t.m21002E(this.f17674G).mo20094l(c6546t).m21021p();
            }
            this.f17677k |= 2097152;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public b m20302T(C6549w c6549w) {
            if ((this.f17677k & 8388608) != 8388608 || this.f17676I == C6549w.m21115u()) {
                this.f17676I = c6549w;
            } else {
                this.f17676I = C6549w.m21118z(this.f17676I).mo20094l(c6549w).m21128p();
            }
            this.f17677k |= 8388608;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public b m20303U(int i9) {
            this.f17677k |= 4;
            this.f17680n = i9;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public b m20304V(int i9) {
            this.f17677k |= 1;
            this.f17678l = i9;
            return this;
        }

        /* JADX INFO: renamed from: X */
        public b m20305X(int i9) {
            this.f17677k |= 2;
            this.f17679m = i9;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public b m20306Y(int i9) {
            this.f17677k |= 32768;
            this.f17668A = i9;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public b m20307Z(int i9) {
            this.f17677k |= 131072;
            this.f17670C = i9;
            return this;
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public C6529c build() {
            C6529c c6529cM20310u = m20310u();
            if (c6529cM20310u.isInitialized()) {
                return c6529cM20310u;
            }
            throw AbstractMessageLite2.a.m23919i(c6529cM20310u);
        }

        /* JADX INFO: renamed from: u */
        public C6529c m20310u() {
            C6529c c6529c = new C6529c(this);
            int i9 = this.f17677k;
            int i10 = (i9 & 1) != 1 ? 0 : 1;
            c6529c.f17653l = this.f17678l;
            if ((i9 & 2) == 2) {
                i10 |= 2;
            }
            c6529c.f17654m = this.f17679m;
            if ((i9 & 4) == 4) {
                i10 |= 4;
            }
            c6529c.f17655n = this.f17680n;
            if ((this.f17677k & 8) == 8) {
                this.f17681o = Collections.unmodifiableList(this.f17681o);
                this.f17677k &= -9;
            }
            c6529c.f17656o = this.f17681o;
            if ((this.f17677k & 16) == 16) {
                this.f17682p = Collections.unmodifiableList(this.f17682p);
                this.f17677k &= -17;
            }
            c6529c.f17657p = this.f17682p;
            if ((this.f17677k & 32) == 32) {
                this.f17683q = Collections.unmodifiableList(this.f17683q);
                this.f17677k &= -33;
            }
            c6529c.f17658q = this.f17683q;
            if ((this.f17677k & 64) == 64) {
                this.f17684r = Collections.unmodifiableList(this.f17684r);
                this.f17677k &= -65;
            }
            c6529c.f17660s = this.f17684r;
            if ((this.f17677k & 128) == 128) {
                this.f17685s = Collections.unmodifiableList(this.f17685s);
                this.f17677k &= -129;
            }
            c6529c.f17662u = this.f17685s;
            if ((this.f17677k & 256) == 256) {
                this.f17686t = Collections.unmodifiableList(this.f17686t);
                this.f17677k &= -257;
            }
            c6529c.f17663v = this.f17686t;
            if ((this.f17677k & 512) == 512) {
                this.f17687u = Collections.unmodifiableList(this.f17687u);
                this.f17677k &= -513;
            }
            c6529c.f17665x = this.f17687u;
            if ((this.f17677k & 1024) == 1024) {
                this.f17688v = Collections.unmodifiableList(this.f17688v);
                this.f17677k &= -1025;
            }
            c6529c.f17666y = this.f17688v;
            if ((this.f17677k & 2048) == 2048) {
                this.f17689w = Collections.unmodifiableList(this.f17689w);
                this.f17677k &= -2049;
            }
            c6529c.f17667z = this.f17689w;
            if ((this.f17677k & 4096) == 4096) {
                this.f17690x = Collections.unmodifiableList(this.f17690x);
                this.f17677k &= -4097;
            }
            c6529c.f17634A = this.f17690x;
            if ((this.f17677k & 8192) == 8192) {
                this.f17691y = Collections.unmodifiableList(this.f17691y);
                this.f17677k &= -8193;
            }
            c6529c.f17635B = this.f17691y;
            if ((this.f17677k & 16384) == 16384) {
                this.f17692z = Collections.unmodifiableList(this.f17692z);
                this.f17677k &= -16385;
            }
            c6529c.f17636C = this.f17692z;
            if ((i9 & 32768) == 32768) {
                i10 |= 8;
            }
            c6529c.f17638E = this.f17668A;
            if ((i9 & 65536) == 65536) {
                i10 |= 16;
            }
            c6529c.f17639F = this.f17669B;
            if ((i9 & 131072) == 131072) {
                i10 |= 32;
            }
            c6529c.f17640G = this.f17670C;
            if ((this.f17677k & 262144) == 262144) {
                this.f17671D = Collections.unmodifiableList(this.f17671D);
                this.f17677k &= -262145;
            }
            c6529c.f17641H = this.f17671D;
            if ((this.f17677k & 524288) == 524288) {
                this.f17672E = Collections.unmodifiableList(this.f17672E);
                this.f17677k &= -524289;
            }
            c6529c.f17643J = this.f17672E;
            if ((this.f17677k & 1048576) == 1048576) {
                this.f17673F = Collections.unmodifiableList(this.f17673F);
                this.f17677k &= -1048577;
            }
            c6529c.f17644K = this.f17673F;
            if ((i9 & 2097152) == 2097152) {
                i10 |= 64;
            }
            c6529c.f17646M = this.f17674G;
            if ((this.f17677k & 4194304) == 4194304) {
                this.f17675H = Collections.unmodifiableList(this.f17675H);
                this.f17677k &= -4194305;
            }
            c6529c.f17647N = this.f17675H;
            if ((i9 & 8388608) == 8388608) {
                i10 |= 128;
            }
            c6529c.f17648O = this.f17676I;
            c6529c.f17652k = i10;
            return c6529c;
        }

        @Override // p437s7.GeneratedMessageLite2.c
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m20284w().mo20094l(m20310u());
        }

        /* JADX INFO: renamed from: x */
        public final void m20312x() {
            if ((this.f17677k & 512) != 512) {
                this.f17687u = new ArrayList(this.f17687u);
                this.f17677k |= 512;
            }
        }

        /* JADX INFO: renamed from: y */
        public final void m20313y() {
            if ((this.f17677k & 256) != 256) {
                this.f17686t = new ArrayList(this.f17686t);
                this.f17677k |= 256;
            }
        }

        /* JADX INFO: renamed from: z */
        public final void m20314z() {
            if ((this.f17677k & 128) != 128) {
                this.f17685s = new ArrayList(this.f17685s);
                this.f17677k |= 128;
            }
        }

        /* JADX INFO: renamed from: O */
        private void m20282O() {
        }
    }
}
