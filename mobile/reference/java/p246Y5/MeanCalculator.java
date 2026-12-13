package p246Y5;

/* JADX INFO: renamed from: Y5.f, reason: use source file name */
/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: classes2.dex */
public class MeanCalculator {

    /* JADX INFO: renamed from: a */
    public float f12400a;

    /* JADX INFO: renamed from: b */
    public int f12401b;

    /* JADX INFO: renamed from: a */
    public void m13849a(float f10) {
        float f11 = this.f12400a + f10;
        this.f12400a = f11;
        int i10 = this.f12401b + 1;
        this.f12401b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f12400a = f11 / 2.0f;
            this.f12401b = i10 / 2;
        }
    }
}
