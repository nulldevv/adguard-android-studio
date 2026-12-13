package p116M7;

import p080I7.Variance;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M7.p */
/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1007p {

    /* JADX INFO: renamed from: M7.p$a */
    /* JADX INFO: compiled from: TypeSystemContext.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3516a;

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
            f3516a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC1011t m4261a(Variance variance) {
        Intrinsics.m19859f(variance, "<this>");
        int i9 = a.f3516a[variance.ordinal()];
        if (i9 == 1) {
            return EnumC1011t.INV;
        }
        if (i9 == 2) {
            return EnumC1011t.IN;
        }
        if (i9 == 3) {
            return EnumC1011t.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
