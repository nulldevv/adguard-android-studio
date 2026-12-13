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
        public static final /* synthetic */ int[] f25841a;

        static {
            int[] iArr = new int[RenderMode.values().length];
            f25841a = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25841a[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25841a[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean useSoftwareRendering(int i10, boolean z9, int i11) {
        int i12 = a.f25841a[ordinal()];
        if (i12 == 1) {
            return false;
        }
        if (i12 != 2) {
            return (z9 && i10 < 28) || i11 > 4 || i10 <= 25;
        }
        return true;
    }
}
