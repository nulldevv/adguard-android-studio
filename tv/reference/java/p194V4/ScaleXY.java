package p194V4;

/* JADX INFO: renamed from: V4.d, reason: use source file name */
/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: classes2.dex */
public class ScaleXY {

    /* JADX INFO: renamed from: a */
    public float f5946a;

    /* JADX INFO: renamed from: b */
    public float f5947b;

    public ScaleXY(float f9, float f10) {
        this.f5946a = f9;
        this.f5947b = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6969a(float f9, float f10) {
        return this.f5946a == f9 && this.f5947b == f10;
    }

    /* JADX INFO: renamed from: b */
    public float m6970b() {
        return this.f5946a;
    }

    /* JADX INFO: renamed from: c */
    public float m6971c() {
        return this.f5947b;
    }

    /* JADX INFO: renamed from: d */
    public void m6972d(float f9, float f10) {
        this.f5946a = f9;
        this.f5947b = f10;
    }

    public String toString() {
        return m6970b() + "x" + m6971c();
    }

    public ScaleXY() {
        this(1.0f, 1.0f);
    }
}
