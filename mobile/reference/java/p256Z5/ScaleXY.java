package p256Z5;

/* JADX INFO: renamed from: Z5.d, reason: use source file name */
/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: classes2.dex */
public class ScaleXY {

    /* JADX INFO: renamed from: a */
    public float f12733a;

    /* JADX INFO: renamed from: b */
    public float f12734b;

    public ScaleXY(float f10, float f11) {
        this.f12733a = f10;
        this.f12734b = f11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m14081a(float f10, float f11) {
        return this.f12733a == f10 && this.f12734b == f11;
    }

    /* JADX INFO: renamed from: b */
    public float m14082b() {
        return this.f12733a;
    }

    /* JADX INFO: renamed from: c */
    public float m14083c() {
        return this.f12734b;
    }

    /* JADX INFO: renamed from: d */
    public void m14084d(float f10, float f11) {
        this.f12733a = f10;
        this.f12734b = f11;
    }

    public String toString() {
        return m14082b() + "x" + m14083c();
    }

    public ScaleXY() {
        this(1.0f, 1.0f);
    }
}
