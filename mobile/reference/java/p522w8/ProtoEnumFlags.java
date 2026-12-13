package p522w8;

import p009A8.Variance;
import p098J7.ClassKind;
import p098J7.Modality;
import p313d8.C7959c;
import p313d8.C7973q;
import p313d8.C7975s;
import p313d8.EnumC7967k;
import p313d8.EnumC7980x;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.B, reason: use source file name */
/* JADX INFO: compiled from: ProtoEnumFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoEnumFlags {

    /* JADX INFO: renamed from: a */
    public static final ProtoEnumFlags f41545a = new ProtoEnumFlags();

    /* JADX INFO: renamed from: w8.B$a */
    /* JADX INFO: compiled from: ProtoEnumFlags.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41546a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f41547b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f41548c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f41549d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f41550e;

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int[] f41551f;

        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ int[] f41552g;

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ int[] f41553h;

        static {
            int[] iArr = new int[EnumC7967k.values().length];
            try {
                iArr[EnumC7967k.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7967k.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7967k.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7967k.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f41546a = iArr;
            int[] iArr2 = new int[Modality.values().length];
            try {
                iArr2[Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Modality.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Modality.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Modality.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f41547b = iArr2;
            int[] iArr3 = new int[EnumC7980x.values().length];
            try {
                iArr3[EnumC7980x.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC7980x.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC7980x.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC7980x.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC7980x.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC7980x.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f41548c = iArr3;
            int[] iArr4 = new int[C7959c.c.values().length];
            try {
                iArr4[C7959c.c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[C7959c.c.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[C7959c.c.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[C7959c.c.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[C7959c.c.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[C7959c.c.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[C7959c.c.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f41549d = iArr4;
            int[] iArr5 = new int[ClassKind.values().length];
            try {
                iArr5[ClassKind.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[ClassKind.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[ClassKind.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[ClassKind.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[ClassKind.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            f41550e = iArr5;
            int[] iArr6 = new int[C7975s.c.values().length];
            try {
                iArr6[C7975s.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[C7975s.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[C7975s.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f41551f = iArr6;
            int[] iArr7 = new int[C7973q.b.c.values().length];
            try {
                iArr7[C7973q.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[C7973q.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[C7973q.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[C7973q.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f41552g = iArr7;
            int[] iArr8 = new int[Variance.values().length];
            try {
                iArr8[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[Variance.OUT_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[Variance.INVARIANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            f41553h = iArr8;
        }
    }

    /* JADX INFO: renamed from: a */
    public final ClassKind m39583a(C7959c.c cVar) {
        switch (cVar == null ? -1 : a.f41549d[cVar.ordinal()]) {
            case 1:
                return ClassKind.CLASS;
            case 2:
                return ClassKind.INTERFACE;
            case 3:
                return ClassKind.ENUM_CLASS;
            case 4:
                return ClassKind.ENUM_ENTRY;
            case 5:
                return ClassKind.ANNOTATION_CLASS;
            case 6:
            case 7:
                return ClassKind.OBJECT;
            default:
                return ClassKind.CLASS;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Modality m39584b(EnumC7967k enumC7967k) {
        int i10 = enumC7967k == null ? -1 : a.f41546a[enumC7967k.ordinal()];
        if (i10 == 1) {
            return Modality.FINAL;
        }
        if (i10 == 2) {
            return Modality.OPEN;
        }
        if (i10 != 3) {
            return i10 != 4 ? Modality.FINAL : Modality.SEALED;
        }
        return Modality.ABSTRACT;
    }

    /* JADX INFO: renamed from: c */
    public final Variance m39585c(C7973q.b.c projection) {
        Intrinsics3.m34267g(projection, "projection");
        int i10 = a.f41552g[projection.ordinal()];
        if (i10 == 1) {
            return Variance.IN_VARIANCE;
        }
        if (i10 == 2) {
            return Variance.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return Variance.INVARIANT;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
    }

    /* JADX INFO: renamed from: d */
    public final Variance m39586d(C7975s.c variance) {
        Intrinsics3.m34267g(variance, "variance");
        int i10 = a.f41551f[variance.ordinal()];
        if (i10 == 1) {
            return Variance.IN_VARIANCE;
        }
        if (i10 == 2) {
            return Variance.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return Variance.INVARIANT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
