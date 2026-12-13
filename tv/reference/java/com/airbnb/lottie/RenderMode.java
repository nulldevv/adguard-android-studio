package com.airbnb.lottie;

/* JADX INFO: renamed from: com.airbnb.lottie.P, reason: use source file name */
/* JADX INFO: compiled from: RenderMode.java */
/* JADX INFO: loaded from: classes2.dex */
public enum RenderMode {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* JADX INFO: renamed from: com.airbnb.lottie.P$a */
    /* JADX INFO: compiled from: RenderMode.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11454a;

        static {
            int[] iArr = new int[RenderMode.values().length];
            f11454a = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11454a[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11454a[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean useSoftwareRendering(int i9, boolean z9, int i10) {
        int i11 = a.f11454a[ordinal()];
        if (i11 == 1) {
            return false;
        }
        if (i11 != 2) {
            return (z9 && i9 < 28) || i10 > 4 || i9 <= 25;
        }
        return true;
    }
}
