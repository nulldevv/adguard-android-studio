package p347j7;

import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.PointerIconCompat;
import p080I7.Variance;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.D, reason: use source file name */
/* JADX INFO: compiled from: TypeMappingMode.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeMappingMode {

    /* JADX INFO: renamed from: k */
    public static final a f16290k = new a(null);

    /* JADX INFO: renamed from: l */
    public static final TypeMappingMode f16291l;

    /* JADX INFO: renamed from: m */
    public static final TypeMappingMode f16292m;

    /* JADX INFO: renamed from: n */
    public static final TypeMappingMode f16293n;

    /* JADX INFO: renamed from: o */
    public static final TypeMappingMode f16294o;

    /* JADX INFO: renamed from: p */
    public static final TypeMappingMode f16295p;

    /* JADX INFO: renamed from: q */
    public static final TypeMappingMode f16296q;

    /* JADX INFO: renamed from: r */
    public static final TypeMappingMode f16297r;

    /* JADX INFO: renamed from: s */
    public static final TypeMappingMode f16298s;

    /* JADX INFO: renamed from: t */
    public static final TypeMappingMode f16299t;

    /* JADX INFO: renamed from: a */
    public final boolean f16300a;

    /* JADX INFO: renamed from: b */
    public final boolean f16301b;

    /* JADX INFO: renamed from: c */
    public final boolean f16302c;

    /* JADX INFO: renamed from: d */
    public final boolean f16303d;

    /* JADX INFO: renamed from: e */
    public final boolean f16304e;

    /* JADX INFO: renamed from: f */
    public final TypeMappingMode f16305f;

    /* JADX INFO: renamed from: g */
    public final boolean f16306g;

    /* JADX INFO: renamed from: h */
    public final TypeMappingMode f16307h;

    /* JADX INFO: renamed from: i */
    public final TypeMappingMode f16308i;

    /* JADX INFO: renamed from: j */
    public final boolean f16309j;

    /* JADX INFO: renamed from: j7.D$a */
    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: j7.D$b */
    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16310a;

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
            f16310a = iArr;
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
        f16291l = typeMappingMode4;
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
        f16292m = typeMappingMode7;
        f16293n = new TypeMappingMode(z9, true, z10, z11, z12, typeMappingMode, z13, typeMappingMode2, typeMappingMode3, z14, PointerIconCompat.TYPE_GRABBING, defaultConstructorMarker);
        int i9 = 988;
        f16294o = new TypeMappingMode(z9, false, z10, z11, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, i9, defaultConstructorMarker);
        f16295p = new TypeMappingMode(z15, z16, z17, z18, z19, typeMappingMode7, z20, typeMappingMode5, typeMappingMode6, z21, 476, defaultConstructorMarker2);
        f16296q = new TypeMappingMode(z9, true, z10, z11, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, i9, defaultConstructorMarker);
        boolean z22 = false;
        boolean z23 = true;
        f16297r = new TypeMappingMode(z9, z22, z10, z23, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, 983, defaultConstructorMarker);
        f16298s = new TypeMappingMode(z9, z22, z10, z23, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, 919, defaultConstructorMarker);
        f16299t = new TypeMappingMode(z9, z22, true, false, z12, typeMappingMode4, z13, typeMappingMode2, typeMappingMode3, z14, 984, defaultConstructorMarker);
    }

    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18881a() {
        return this.f16306g;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m18882b() {
        return this.f16309j;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m18883c() {
        return this.f16301b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18884d() {
        return this.f16300a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m18885e() {
        return this.f16302c;
    }

    /* JADX INFO: renamed from: f */
    public final TypeMappingMode m18886f(Variance effectiveVariance, boolean z9) {
        Intrinsics.m19859f(effectiveVariance, "effectiveVariance");
        if (!z9 || !this.f16302c) {
            int i9 = b.f16310a[effectiveVariance.ordinal()];
            if (i9 == 1) {
                TypeMappingMode typeMappingMode = this.f16307h;
                if (typeMappingMode != null) {
                    return typeMappingMode;
                }
            } else if (i9 != 2) {
                TypeMappingMode typeMappingMode2 = this.f16305f;
                if (typeMappingMode2 != null) {
                    return typeMappingMode2;
                }
            } else {
                TypeMappingMode typeMappingMode3 = this.f16308i;
                if (typeMappingMode3 != null) {
                    return typeMappingMode3;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final TypeMappingMode m18887g() {
        return new TypeMappingMode(this.f16300a, true, this.f16302c, this.f16303d, this.f16304e, this.f16305f, this.f16306g, this.f16307h, this.f16308i, false, 512, null);
    }

    public TypeMappingMode(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, TypeMappingMode typeMappingMode, boolean z14, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z15) {
        this.f16300a = z9;
        this.f16301b = z10;
        this.f16302c = z11;
        this.f16303d = z12;
        this.f16304e = z13;
        this.f16305f = typeMappingMode;
        this.f16306g = z14;
        this.f16307h = typeMappingMode2;
        this.f16308i = typeMappingMode3;
        this.f16309j = z15;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypeMappingMode(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, TypeMappingMode typeMappingMode, boolean z14, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z15, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z16 = (i9 & 1) != 0 ? true : z9;
        boolean z17 = (i9 & 2) != 0 ? true : z10;
        boolean z18 = (i9 & 4) != 0 ? false : z11;
        boolean z19 = (i9 & 8) != 0 ? false : z12;
        boolean z20 = (i9 & 16) != 0 ? false : z13;
        TypeMappingMode typeMappingMode4 = (i9 & 32) != 0 ? null : typeMappingMode;
        this(z16, z17, z18, z19, z20, typeMappingMode4, (i9 & 64) == 0 ? z14 : true, (i9 & 128) != 0 ? typeMappingMode4 : typeMappingMode2, (i9 & 256) != 0 ? typeMappingMode4 : typeMappingMode3, (i9 & 512) == 0 ? z15 : false);
    }
}
