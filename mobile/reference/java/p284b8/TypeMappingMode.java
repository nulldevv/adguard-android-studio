package p284b8;

import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.PointerIconCompat;
import p009A8.Variance;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.D, reason: use source file name */
/* JADX INFO: compiled from: TypeMappingMode.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeMappingMode {

    /* JADX INFO: renamed from: k */
    public static final a f14325k = new a(null);

    /* JADX INFO: renamed from: l */
    public static final TypeMappingMode f14326l;

    /* JADX INFO: renamed from: m */
    public static final TypeMappingMode f14327m;

    /* JADX INFO: renamed from: n */
    public static final TypeMappingMode f14328n;

    /* JADX INFO: renamed from: o */
    public static final TypeMappingMode f14329o;

    /* JADX INFO: renamed from: p */
    public static final TypeMappingMode f14330p;

    /* JADX INFO: renamed from: q */
    public static final TypeMappingMode f14331q;

    /* JADX INFO: renamed from: r */
    public static final TypeMappingMode f14332r;

    /* JADX INFO: renamed from: s */
    public static final TypeMappingMode f14333s;

    /* JADX INFO: renamed from: t */
    public static final TypeMappingMode f14334t;

    /* JADX INFO: renamed from: a */
    public final boolean f14335a;

    /* JADX INFO: renamed from: b */
    public final boolean f14336b;

    /* JADX INFO: renamed from: c */
    public final boolean f14337c;

    /* JADX INFO: renamed from: d */
    public final boolean f14338d;

    /* JADX INFO: renamed from: e */
    public final boolean f14339e;

    /* JADX INFO: renamed from: f */
    public final TypeMappingMode f14340f;

    /* JADX INFO: renamed from: g */
    public final boolean f14341g;

    /* JADX INFO: renamed from: h */
    public final TypeMappingMode f14342h;

    /* JADX INFO: renamed from: i */
    public final TypeMappingMode f14343i;

    /* JADX INFO: renamed from: j */
    public final boolean f14344j;

    /* JADX INFO: renamed from: b8.D$a */
    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b8.D$b */
    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14345a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14345a = iArr;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        TypeMappingMode typeMappingMode = null;
        boolean z13 = false;
        TypeMappingMode typeMappingMode2 = null;
        TypeMappingMode typeMappingMode3 = null;
        boolean z14 = false;
        TypeMappingMode typeMappingMode4 = new TypeMappingMode(z9, false, z10, z11, z12, typeMappingMode, z13, typeMappingMode2, typeMappingMode3, z14, 1023, defaultConstructorMarker);
        f14326l = typeMappingMode4;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        TypeMappingMode typeMappingMode5 = null;
        TypeMappingMode typeMappingMode6 = null;
        boolean z21 = true;
        TypeMappingMode typeMappingMode7 = new TypeMappingMode(z15, z16, z17, z18, z19, null, z20, typeMappingMode5, typeMappingMode6, z21, FrameMetricsAggregator.EVERY_DURATION, defaultConstructorMarker2);
        f14327m = typeMappingMode7;
        f14328n = new TypeMappingMode(z9, true, z10, z11, z12, typeMappingMode, z13, typeMappingMode2, typeMappingMode3, z14, PointerIconCompat.TYPE_GRABBING, defaultConstructorMarker);
        int i10 = 988;
        f14329o = new TypeMappingMode(z9, false, z10, z11, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, i10, defaultConstructorMarker);
        f14330p = new TypeMappingMode(z15, z16, z17, z18, z19, typeMappingMode7, z20, typeMappingMode5, typeMappingMode6, z21, 476, defaultConstructorMarker2);
        f14331q = new TypeMappingMode(z9, true, z10, z11, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, i10, defaultConstructorMarker);
        boolean z22 = false;
        boolean z23 = true;
        f14332r = new TypeMappingMode(z9, z22, z10, z23, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, 983, defaultConstructorMarker);
        f14333s = new TypeMappingMode(z9, z22, z10, z23, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, 919, defaultConstructorMarker);
        f14334t = new TypeMappingMode(z9, z22, true, false, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, 984, defaultConstructorMarker);
    }

    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m15710a() {
        return this.f14341g;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15711b() {
        return this.f14344j;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m15712c() {
        return this.f14336b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m15713d() {
        return this.f14335a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m15714e() {
        return this.f14337c;
    }

    /* JADX INFO: renamed from: f */
    public final TypeMappingMode m15715f(Variance effectiveVariance, boolean z9) {
        Intrinsics3.m34267g(effectiveVariance, "effectiveVariance");
        if (!z9 || !this.f14337c) {
            int i10 = b.f14345a[effectiveVariance.ordinal()];
            if (i10 == 1) {
                TypeMappingMode typeMappingMode = this.f14342h;
                if (typeMappingMode != null) {
                    return typeMappingMode;
                }
            } else if (i10 != 2) {
                TypeMappingMode typeMappingMode2 = this.f14340f;
                if (typeMappingMode2 != null) {
                    return typeMappingMode2;
                }
            } else {
                TypeMappingMode typeMappingMode3 = this.f14343i;
                if (typeMappingMode3 != null) {
                    return typeMappingMode3;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final TypeMappingMode m15716g() {
        return new TypeMappingMode(this.f14335a, true, this.f14337c, this.f14338d, this.f14339e, this.f14340f, this.f14341g, this.f14342h, this.f14343i, false, 512, null);
    }

    public TypeMappingMode(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, TypeMappingMode typeMappingMode, boolean z14, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z15) {
        this.f14335a = z9;
        this.f14336b = z10;
        this.f14337c = z11;
        this.f14338d = z12;
        this.f14339e = z13;
        this.f14340f = typeMappingMode;
        this.f14341g = z14;
        this.f14342h = typeMappingMode2;
        this.f14343i = typeMappingMode3;
        this.f14344j = z15;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypeMappingMode(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, TypeMappingMode typeMappingMode, boolean z14, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z16 = (i10 & 1) != 0 ? true : z9;
        boolean z17 = (i10 & 2) != 0 ? true : z10;
        boolean z18 = (i10 & 4) != 0 ? false : z11;
        boolean z19 = (i10 & 8) != 0 ? false : z12;
        boolean z20 = (i10 & 16) != 0 ? false : z13;
        TypeMappingMode typeMappingMode4 = (i10 & 32) != 0 ? null : typeMappingMode;
        this(z16, z17, z18, z19, z20, typeMappingMode4, (i10 & 64) == 0 ? z14 : true, (i10 & 128) != 0 ? typeMappingMode4 : typeMappingMode2, (i10 & 256) != 0 ? typeMappingMode4 : typeMappingMode3, (i10 & 512) == 0 ? z15 : false);
    }
}
