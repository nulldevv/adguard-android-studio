package p387n7;

import p367l7.C6529c;
import p367l7.EnumC6536j;
import p367l7.EnumC6537k;
import p367l7.EnumC6550x;
import p437s7.Internal3;

/* JADX INFO: renamed from: n7.b, reason: use source file name */
/* JADX INFO: compiled from: Flags.java */
/* JADX INFO: loaded from: classes3.dex */
public class Flags2 {

    /* JADX INFO: renamed from: A */
    public static final b f18836A;

    /* JADX INFO: renamed from: B */
    public static final b f18837B;

    /* JADX INFO: renamed from: C */
    public static final b f18838C;

    /* JADX INFO: renamed from: D */
    public static final b f18839D;

    /* JADX INFO: renamed from: E */
    public static final b f18840E;

    /* JADX INFO: renamed from: F */
    public static final b f18841F;

    /* JADX INFO: renamed from: G */
    public static final b f18842G;

    /* JADX INFO: renamed from: H */
    public static final b f18843H;

    /* JADX INFO: renamed from: I */
    public static final b f18844I;

    /* JADX INFO: renamed from: J */
    public static final b f18845J;

    /* JADX INFO: renamed from: K */
    public static final b f18846K;

    /* JADX INFO: renamed from: L */
    public static final b f18847L;

    /* JADX INFO: renamed from: M */
    public static final b f18848M;

    /* JADX INFO: renamed from: N */
    public static final b f18849N;

    /* JADX INFO: renamed from: O */
    public static final b f18850O;

    /* JADX INFO: renamed from: P */
    public static final b f18851P;

    /* JADX INFO: renamed from: a */
    public static final b f18852a;

    /* JADX INFO: renamed from: b */
    public static final b f18853b;

    /* JADX INFO: renamed from: c */
    public static final b f18854c;

    /* JADX INFO: renamed from: d */
    public static final d<EnumC6550x> f18855d;

    /* JADX INFO: renamed from: e */
    public static final d<EnumC6537k> f18856e;

    /* JADX INFO: renamed from: f */
    public static final d<C6529c.c> f18857f;

    /* JADX INFO: renamed from: g */
    public static final b f18858g;

    /* JADX INFO: renamed from: h */
    public static final b f18859h;

    /* JADX INFO: renamed from: i */
    public static final b f18860i;

    /* JADX INFO: renamed from: j */
    public static final b f18861j;

    /* JADX INFO: renamed from: k */
    public static final b f18862k;

    /* JADX INFO: renamed from: l */
    public static final b f18863l;

    /* JADX INFO: renamed from: m */
    public static final b f18864m;

    /* JADX INFO: renamed from: n */
    public static final b f18865n;

    /* JADX INFO: renamed from: o */
    public static final b f18866o;

    /* JADX INFO: renamed from: p */
    public static final d<EnumC6536j> f18867p;

    /* JADX INFO: renamed from: q */
    public static final b f18868q;

    /* JADX INFO: renamed from: r */
    public static final b f18869r;

    /* JADX INFO: renamed from: s */
    public static final b f18870s;

    /* JADX INFO: renamed from: t */
    public static final b f18871t;

    /* JADX INFO: renamed from: u */
    public static final b f18872u;

    /* JADX INFO: renamed from: v */
    public static final b f18873v;

    /* JADX INFO: renamed from: w */
    public static final b f18874w;

    /* JADX INFO: renamed from: x */
    public static final b f18875x;

    /* JADX INFO: renamed from: y */
    public static final b f18876y;

    /* JADX INFO: renamed from: z */
    public static final b f18877z;

    /* JADX INFO: renamed from: n7.b$b */
    /* JADX INFO: compiled from: Flags.java */
    public static class b extends d<Boolean> {
        public b(int i9) {
            super(i9, 1);
        }

        @Override // p387n7.Flags2.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean mo22372d(int i9) {
            return Boolean.valueOf((i9 & (1 << this.f18879a)) != 0);
        }

        @Override // p387n7.Flags2.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int mo22373e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f18879a;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: n7.b$c */
    /* JADX INFO: compiled from: Flags.java */
    public static class c<E extends Internal3.a> extends d<E> {

        /* JADX INFO: renamed from: c */
        public final E[] f18878c;

        public c(int i9, E[] eArr) {
            super(i9, m22377g(eArr));
            this.f18878c = eArr;
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m22376f(int i9) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        /* JADX INFO: renamed from: g */
        public static <E> int m22377g(E[] eArr) {
            if (eArr == null) {
                m22376f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i9 = 31; i9 >= 0; i9--) {
                if (((1 << i9) & length) != 0) {
                    return i9 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        @Override // p387n7.Flags2.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public E mo22372d(int i9) {
            int i10 = (1 << this.f18880b) - 1;
            int i11 = this.f18879a;
            int i12 = (i9 & (i10 << i11)) >> i11;
            for (E e9 : this.f18878c) {
                if (e9.getNumber() == i12) {
                    return e9;
                }
            }
            return null;
        }

        @Override // p387n7.Flags2.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int mo22373e(E e9) {
            return e9.getNumber() << this.f18879a;
        }
    }

    /* JADX INFO: renamed from: n7.b$d */
    /* JADX INFO: compiled from: Flags.java */
    public static abstract class d<E> {

        /* JADX INFO: renamed from: a */
        public final int f18879a;

        /* JADX INFO: renamed from: b */
        public final int f18880b;

        /* JADX WARN: Incorrect types in method signature: <E::Ls7/j$a;>(Ln7/b$d<*>;[TE;)Ln7/b$d<TE;>; */
        /* JADX INFO: renamed from: a */
        public static d m22380a(d dVar, Internal3.a[] aVarArr) {
            return new c(dVar.f18879a + dVar.f18880b, aVarArr);
        }

        /* JADX INFO: renamed from: b */
        public static b m22381b(d<?> dVar) {
            return new b(dVar.f18879a + dVar.f18880b);
        }

        /* JADX INFO: renamed from: c */
        public static b m22382c() {
            return new b(0);
        }

        /* JADX INFO: renamed from: d */
        public abstract E mo22372d(int i9);

        /* JADX INFO: renamed from: e */
        public abstract int mo22373e(E e9);

        public d(int i9, int i10) {
            this.f18879a = i9;
            this.f18880b = i10;
        }
    }

    static {
        b bVarM22382c = d.m22382c();
        f18852a = bVarM22382c;
        f18853b = d.m22381b(bVarM22382c);
        b bVarM22382c2 = d.m22382c();
        f18854c = bVarM22382c2;
        d<EnumC6550x> dVarM22380a = d.m22380a(bVarM22382c2, EnumC6550x.values());
        f18855d = dVarM22380a;
        d<EnumC6537k> dVarM22380a2 = d.m22380a(dVarM22380a, EnumC6537k.values());
        f18856e = dVarM22380a2;
        d<C6529c.c> dVarM22380a3 = d.m22380a(dVarM22380a2, C6529c.c.values());
        f18857f = dVarM22380a3;
        b bVarM22381b = d.m22381b(dVarM22380a3);
        f18858g = bVarM22381b;
        b bVarM22381b2 = d.m22381b(bVarM22381b);
        f18859h = bVarM22381b2;
        b bVarM22381b3 = d.m22381b(bVarM22381b2);
        f18860i = bVarM22381b3;
        b bVarM22381b4 = d.m22381b(bVarM22381b3);
        f18861j = bVarM22381b4;
        b bVarM22381b5 = d.m22381b(bVarM22381b4);
        f18862k = bVarM22381b5;
        b bVarM22381b6 = d.m22381b(bVarM22381b5);
        f18863l = bVarM22381b6;
        f18864m = d.m22381b(bVarM22381b6);
        b bVarM22381b7 = d.m22381b(dVarM22380a);
        f18865n = bVarM22381b7;
        f18866o = d.m22381b(bVarM22381b7);
        d<EnumC6536j> dVarM22380a4 = d.m22380a(dVarM22380a2, EnumC6536j.values());
        f18867p = dVarM22380a4;
        b bVarM22381b8 = d.m22381b(dVarM22380a4);
        f18868q = bVarM22381b8;
        b bVarM22381b9 = d.m22381b(bVarM22381b8);
        f18869r = bVarM22381b9;
        b bVarM22381b10 = d.m22381b(bVarM22381b9);
        f18870s = bVarM22381b10;
        b bVarM22381b11 = d.m22381b(bVarM22381b10);
        f18871t = bVarM22381b11;
        b bVarM22381b12 = d.m22381b(bVarM22381b11);
        f18872u = bVarM22381b12;
        b bVarM22381b13 = d.m22381b(bVarM22381b12);
        f18873v = bVarM22381b13;
        b bVarM22381b14 = d.m22381b(bVarM22381b13);
        f18874w = bVarM22381b14;
        f18875x = d.m22381b(bVarM22381b14);
        b bVarM22381b15 = d.m22381b(dVarM22380a4);
        f18876y = bVarM22381b15;
        b bVarM22381b16 = d.m22381b(bVarM22381b15);
        f18877z = bVarM22381b16;
        b bVarM22381b17 = d.m22381b(bVarM22381b16);
        f18836A = bVarM22381b17;
        b bVarM22381b18 = d.m22381b(bVarM22381b17);
        f18837B = bVarM22381b18;
        b bVarM22381b19 = d.m22381b(bVarM22381b18);
        f18838C = bVarM22381b19;
        b bVarM22381b20 = d.m22381b(bVarM22381b19);
        f18839D = bVarM22381b20;
        b bVarM22381b21 = d.m22381b(bVarM22381b20);
        f18840E = bVarM22381b21;
        b bVarM22381b22 = d.m22381b(bVarM22381b21);
        f18841F = bVarM22381b22;
        f18842G = d.m22381b(bVarM22381b22);
        b bVarM22381b23 = d.m22381b(bVarM22382c2);
        f18843H = bVarM22381b23;
        b bVarM22381b24 = d.m22381b(bVarM22381b23);
        f18844I = bVarM22381b24;
        f18845J = d.m22381b(bVarM22381b24);
        b bVarM22381b25 = d.m22381b(dVarM22380a2);
        f18846K = bVarM22381b25;
        b bVarM22381b26 = d.m22381b(bVarM22381b25);
        f18847L = bVarM22381b26;
        f18848M = d.m22381b(bVarM22381b26);
        b bVarM22382c3 = d.m22382c();
        f18849N = bVarM22382c3;
        f18850O = d.m22381b(bVarM22382c3);
        f18851P = d.m22382c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m22370a(int i9) {
        Object[] objArr = new Object[3];
        if (i9 == 1) {
            objArr[0] = "modality";
        } else if (i9 == 2) {
            objArr[0] = "kind";
        } else if (i9 == 5) {
            objArr[0] = "modality";
        } else if (i9 == 6) {
            objArr[0] = "memberKind";
        } else if (i9 == 8) {
            objArr[0] = "modality";
        } else if (i9 == 9) {
            objArr[0] = "memberKind";
        } else if (i9 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i9) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static int m22371b(boolean z9, EnumC6550x enumC6550x, EnumC6537k enumC6537k, boolean z10, boolean z11, boolean z12) {
        if (enumC6550x == null) {
            m22370a(10);
        }
        if (enumC6537k == null) {
            m22370a(11);
        }
        return f18854c.mo22373e(Boolean.valueOf(z9)) | f18856e.mo22373e(enumC6537k) | f18855d.mo22373e(enumC6550x) | f18846K.mo22373e(Boolean.valueOf(z10)) | f18847L.mo22373e(Boolean.valueOf(z11)) | f18848M.mo22373e(Boolean.valueOf(z12));
    }
}
