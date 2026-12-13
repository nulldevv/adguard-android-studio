package p335f8;

import p313d8.C7959c;
import p313d8.EnumC7966j;
import p313d8.EnumC7967k;
import p313d8.EnumC7980x;
import p390k8.Internal3;

/* JADX INFO: renamed from: f8.b, reason: use source file name */
/* JADX INFO: compiled from: Flags.java */
/* JADX INFO: loaded from: classes3.dex */
public class Flags2 {

    /* JADX INFO: renamed from: A */
    public static final b f31946A;

    /* JADX INFO: renamed from: B */
    public static final b f31947B;

    /* JADX INFO: renamed from: C */
    public static final b f31948C;

    /* JADX INFO: renamed from: D */
    public static final b f31949D;

    /* JADX INFO: renamed from: E */
    public static final b f31950E;

    /* JADX INFO: renamed from: F */
    public static final b f31951F;

    /* JADX INFO: renamed from: G */
    public static final b f31952G;

    /* JADX INFO: renamed from: H */
    public static final b f31953H;

    /* JADX INFO: renamed from: I */
    public static final b f31954I;

    /* JADX INFO: renamed from: J */
    public static final b f31955J;

    /* JADX INFO: renamed from: K */
    public static final b f31956K;

    /* JADX INFO: renamed from: L */
    public static final b f31957L;

    /* JADX INFO: renamed from: M */
    public static final b f31958M;

    /* JADX INFO: renamed from: N */
    public static final b f31959N;

    /* JADX INFO: renamed from: O */
    public static final b f31960O;

    /* JADX INFO: renamed from: P */
    public static final b f31961P;

    /* JADX INFO: renamed from: a */
    public static final b f31962a;

    /* JADX INFO: renamed from: b */
    public static final b f31963b;

    /* JADX INFO: renamed from: c */
    public static final b f31964c;

    /* JADX INFO: renamed from: d */
    public static final d<EnumC7980x> f31965d;

    /* JADX INFO: renamed from: e */
    public static final d<EnumC7967k> f31966e;

    /* JADX INFO: renamed from: f */
    public static final d<C7959c.c> f31967f;

    /* JADX INFO: renamed from: g */
    public static final b f31968g;

    /* JADX INFO: renamed from: h */
    public static final b f31969h;

    /* JADX INFO: renamed from: i */
    public static final b f31970i;

    /* JADX INFO: renamed from: j */
    public static final b f31971j;

    /* JADX INFO: renamed from: k */
    public static final b f31972k;

    /* JADX INFO: renamed from: l */
    public static final b f31973l;

    /* JADX INFO: renamed from: m */
    public static final b f31974m;

    /* JADX INFO: renamed from: n */
    public static final b f31975n;

    /* JADX INFO: renamed from: o */
    public static final b f31976o;

    /* JADX INFO: renamed from: p */
    public static final d<EnumC7966j> f31977p;

    /* JADX INFO: renamed from: q */
    public static final b f31978q;

    /* JADX INFO: renamed from: r */
    public static final b f31979r;

    /* JADX INFO: renamed from: s */
    public static final b f31980s;

    /* JADX INFO: renamed from: t */
    public static final b f31981t;

    /* JADX INFO: renamed from: u */
    public static final b f31982u;

    /* JADX INFO: renamed from: v */
    public static final b f31983v;

    /* JADX INFO: renamed from: w */
    public static final b f31984w;

    /* JADX INFO: renamed from: x */
    public static final b f31985x;

    /* JADX INFO: renamed from: y */
    public static final b f31986y;

    /* JADX INFO: renamed from: z */
    public static final b f31987z;

    /* JADX INFO: renamed from: f8.b$b */
    /* JADX INFO: compiled from: Flags.java */
    public static class b extends d<Boolean> {
        public b(int i10) {
            super(i10, 1);
        }

        @Override // p335f8.Flags2.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean mo28671d(int i10) {
            return Boolean.valueOf((i10 & (1 << this.f31989a)) != 0);
        }

        @Override // p335f8.Flags2.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int mo28672e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f31989a;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: f8.b$c */
    /* JADX INFO: compiled from: Flags.java */
    public static class c<E extends Internal3.a> extends d<E> {

        /* JADX INFO: renamed from: c */
        public final E[] f31988c;

        public c(int i10, E[] eArr) {
            super(i10, m28676g(eArr));
            this.f31988c = eArr;
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m28675f(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        /* JADX INFO: renamed from: g */
        public static <E> int m28676g(E[] eArr) {
            if (eArr == null) {
                m28675f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    return i10 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        @Override // p335f8.Flags2.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public E mo28671d(int i10) {
            int i11 = (1 << this.f31990b) - 1;
            int i12 = this.f31989a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (E e10 : this.f31988c) {
                if (e10.getNumber() == i13) {
                    return e10;
                }
            }
            return null;
        }

        @Override // p335f8.Flags2.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int mo28672e(E e10) {
            return e10.getNumber() << this.f31989a;
        }
    }

    /* JADX INFO: renamed from: f8.b$d */
    /* JADX INFO: compiled from: Flags.java */
    public static abstract class d<E> {

        /* JADX INFO: renamed from: a */
        public final int f31989a;

        /* JADX INFO: renamed from: b */
        public final int f31990b;

        /* JADX WARN: Incorrect types in method signature: <E::Lk8/j$a;>(Lf8/b$d<*>;[TE;)Lf8/b$d<TE;>; */
        /* JADX INFO: renamed from: a */
        public static d m28679a(d dVar, Internal3.a[] aVarArr) {
            return new c(dVar.f31989a + dVar.f31990b, aVarArr);
        }

        /* JADX INFO: renamed from: b */
        public static b m28680b(d<?> dVar) {
            return new b(dVar.f31989a + dVar.f31990b);
        }

        /* JADX INFO: renamed from: c */
        public static b m28681c() {
            return new b(0);
        }

        /* JADX INFO: renamed from: d */
        public abstract E mo28671d(int i10);

        /* JADX INFO: renamed from: e */
        public abstract int mo28672e(E e10);

        public d(int i10, int i11) {
            this.f31989a = i10;
            this.f31990b = i11;
        }
    }

    static {
        b bVarM28681c = d.m28681c();
        f31962a = bVarM28681c;
        f31963b = d.m28680b(bVarM28681c);
        b bVarM28681c2 = d.m28681c();
        f31964c = bVarM28681c2;
        d<EnumC7980x> dVarM28679a = d.m28679a(bVarM28681c2, EnumC7980x.values());
        f31965d = dVarM28679a;
        d<EnumC7967k> dVarM28679a2 = d.m28679a(dVarM28679a, EnumC7967k.values());
        f31966e = dVarM28679a2;
        d<C7959c.c> dVarM28679a3 = d.m28679a(dVarM28679a2, C7959c.c.values());
        f31967f = dVarM28679a3;
        b bVarM28680b = d.m28680b(dVarM28679a3);
        f31968g = bVarM28680b;
        b bVarM28680b2 = d.m28680b(bVarM28680b);
        f31969h = bVarM28680b2;
        b bVarM28680b3 = d.m28680b(bVarM28680b2);
        f31970i = bVarM28680b3;
        b bVarM28680b4 = d.m28680b(bVarM28680b3);
        f31971j = bVarM28680b4;
        b bVarM28680b5 = d.m28680b(bVarM28680b4);
        f31972k = bVarM28680b5;
        b bVarM28680b6 = d.m28680b(bVarM28680b5);
        f31973l = bVarM28680b6;
        f31974m = d.m28680b(bVarM28680b6);
        b bVarM28680b7 = d.m28680b(dVarM28679a);
        f31975n = bVarM28680b7;
        f31976o = d.m28680b(bVarM28680b7);
        d<EnumC7966j> dVarM28679a4 = d.m28679a(dVarM28679a2, EnumC7966j.values());
        f31977p = dVarM28679a4;
        b bVarM28680b8 = d.m28680b(dVarM28679a4);
        f31978q = bVarM28680b8;
        b bVarM28680b9 = d.m28680b(bVarM28680b8);
        f31979r = bVarM28680b9;
        b bVarM28680b10 = d.m28680b(bVarM28680b9);
        f31980s = bVarM28680b10;
        b bVarM28680b11 = d.m28680b(bVarM28680b10);
        f31981t = bVarM28680b11;
        b bVarM28680b12 = d.m28680b(bVarM28680b11);
        f31982u = bVarM28680b12;
        b bVarM28680b13 = d.m28680b(bVarM28680b12);
        f31983v = bVarM28680b13;
        b bVarM28680b14 = d.m28680b(bVarM28680b13);
        f31984w = bVarM28680b14;
        f31985x = d.m28680b(bVarM28680b14);
        b bVarM28680b15 = d.m28680b(dVarM28679a4);
        f31986y = bVarM28680b15;
        b bVarM28680b16 = d.m28680b(bVarM28680b15);
        f31987z = bVarM28680b16;
        b bVarM28680b17 = d.m28680b(bVarM28680b16);
        f31946A = bVarM28680b17;
        b bVarM28680b18 = d.m28680b(bVarM28680b17);
        f31947B = bVarM28680b18;
        b bVarM28680b19 = d.m28680b(bVarM28680b18);
        f31948C = bVarM28680b19;
        b bVarM28680b20 = d.m28680b(bVarM28680b19);
        f31949D = bVarM28680b20;
        b bVarM28680b21 = d.m28680b(bVarM28680b20);
        f31950E = bVarM28680b21;
        b bVarM28680b22 = d.m28680b(bVarM28680b21);
        f31951F = bVarM28680b22;
        f31952G = d.m28680b(bVarM28680b22);
        b bVarM28680b23 = d.m28680b(bVarM28681c2);
        f31953H = bVarM28680b23;
        b bVarM28680b24 = d.m28680b(bVarM28680b23);
        f31954I = bVarM28680b24;
        f31955J = d.m28680b(bVarM28680b24);
        b bVarM28680b25 = d.m28680b(dVarM28679a2);
        f31956K = bVarM28680b25;
        b bVarM28680b26 = d.m28680b(bVarM28680b25);
        f31957L = bVarM28680b26;
        f31958M = d.m28680b(bVarM28680b26);
        b bVarM28681c3 = d.m28681c();
        f31959N = bVarM28681c3;
        f31960O = d.m28680b(bVarM28681c3);
        f31961P = d.m28681c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28669a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 == 5) {
            objArr[0] = "modality";
        } else if (i10 == 6) {
            objArr[0] = "memberKind";
        } else if (i10 == 8) {
            objArr[0] = "modality";
        } else if (i10 == 9) {
            objArr[0] = "memberKind";
        } else if (i10 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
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
    public static int m28670b(boolean z9, EnumC7980x enumC7980x, EnumC7967k enumC7967k, boolean z10, boolean z11, boolean z12) {
        if (enumC7980x == null) {
            m28669a(10);
        }
        if (enumC7967k == null) {
            m28669a(11);
        }
        return f31964c.mo28672e(Boolean.valueOf(z9)) | f31966e.mo28672e(enumC7967k) | f31965d.mo28672e(enumC7980x) | f31956K.mo28672e(Boolean.valueOf(z10)) | f31957L.mo28672e(Boolean.valueOf(z11)) | f31958M.mo28672e(Boolean.valueOf(z12));
    }
}
