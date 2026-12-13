package p185U4;

/* JADX INFO: renamed from: U4.f, reason: use source file name */
/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: classes2.dex */
public class MeanCalculator {

    /* JADX INFO: renamed from: a */
    public float f5613a;

    /* JADX INFO: renamed from: b */
    public int f5614b;

    /* JADX INFO: renamed from: a */
    public void m6558a(float f9) {
        float f10 = this.f5613a + f9;
        this.f5613a = f10;
        int i9 = this.f5614b + 1;
        this.f5614b = i9;
        if (i9 == Integer.MAX_VALUE) {
            this.f5613a = f10 / 2.0f;
            this.f5614b = i9 / 2;
        }
    }
}
