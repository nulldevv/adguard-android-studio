package p044E7;

import p080I7.Variance;
import p160R6.ClassKind;
import p160R6.Modality;
import p367l7.C6529c;
import p367l7.C6543q;
import p367l7.C6545s;
import p367l7.EnumC6537k;
import p367l7.EnumC6550x;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.B, reason: use source file name */
/* JADX INFO: compiled from: ProtoEnumFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoEnumFlags {

    /* JADX INFO: renamed from: a */
    public static final ProtoEnumFlags f1003a = new ProtoEnumFlags();

    /* JADX INFO: renamed from: E7.B$a */
    /* JADX INFO: compiled from: ProtoEnumFlags.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1004a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1005b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f1006c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f1007d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f1008e;

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int[] f1009f;

        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ int[] f1010g;

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ int[] f1011h;

        static {
            int[] iArr = new int[EnumC6537k.values().length];
            try {
                iArr[EnumC6537k.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6537k.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6537k.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6537k.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1004a = iArr;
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
            f1005b = iArr2;
            int[] iArr3 = new int[EnumC6550x.values().length];
            try {
                iArr3[EnumC6550x.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC6550x.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC6550x.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC6550x.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC6550x.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC6550x.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f1006c = iArr3;
            int[] iArr4 = new int[C6529c.c.values().length];
            try {
                iArr4[C6529c.c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[C6529c.c.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[C6529c.c.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[C6529c.c.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[C6529c.c.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[C6529c.c.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[C6529c.c.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f1007d = iArr4;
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
            f1008e = iArr5;
            int[] iArr6 = new int[C6545s.c.values().length];
            try {
                iArr6[C6545s.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[C6545s.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[C6545s.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f1009f = iArr6;
            int[] iArr7 = new int[C6543q.b.c.values().length];
            try {
                iArr7[C6543q.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[C6543q.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[C6543q.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[C6543q.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f1010g = iArr7;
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
            f1011h = iArr8;
        }
    }

    /* JADX INFO: renamed from: a */
    public final ClassKind m1202a(C6529c.c cVar) {
        switch (cVar == null ? -1 : a.f1007d[cVar.ordinal()]) {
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
    public final Modality m1203b(EnumC6537k enumC6537k) {
        int i9 = enumC6537k == null ? -1 : a.f1004a[enumC6537k.ordinal()];
        if (i9 == 1) {
            return Modality.FINAL;
        }
        if (i9 == 2) {
            return Modality.OPEN;
        }
        if (i9 != 3) {
            return i9 != 4 ? Modality.FINAL : Modality.SEALED;
        }
        return Modality.ABSTRACT;
    }

    /* JADX INFO: renamed from: c */
    public final Variance m1204c(C6543q.b.c projection) {
        Intrinsics.m19859f(projection, "projection");
        int i9 = a.f1010g[projection.ordinal()];
        if (i9 == 1) {
            return Variance.IN_VARIANCE;
        }
        if (i9 == 2) {
            return Variance.OUT_VARIANCE;
        }
        if (i9 == 3) {
            return Variance.INVARIANT;
        }
        if (i9 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
    }

    /* JADX INFO: renamed from: d */
    public final Variance m1205d(C6545s.c variance) {
        Intrinsics.m19859f(variance, "variance");
        int i9 = a.f1009f[variance.ordinal()];
        if (i9 == 1) {
            return Variance.IN_VARIANCE;
        }
        if (i9 == 2) {
            return Variance.OUT_VARIANCE;
        }
        if (i9 == 3) {
            return Variance.INVARIANT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
