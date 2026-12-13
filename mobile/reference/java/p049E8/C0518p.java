package p049E8;

import p009A8.Variance;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E8.p */
/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0518p {

    /* JADX INFO: renamed from: E8.p$a */
    /* JADX INFO: compiled from: TypeSystemContext.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1956a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1956a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC0522t m3060a(Variance variance) {
        Intrinsics3.m34267g(variance, "<this>");
        int i10 = a.f1956a[variance.ordinal()];
        if (i10 == 1) {
            return EnumC0522t.INV;
        }
        if (i10 == 2) {
            return EnumC0522t.IN;
        }
        if (i10 == 3) {
            return EnumC0522t.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
