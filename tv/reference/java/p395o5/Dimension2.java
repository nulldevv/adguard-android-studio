package p395o5;

/* JADX INFO: renamed from: o5.b, reason: use source file name */
/* JADX INFO: compiled from: Dimension.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Dimension2 {

    /* JADX INFO: renamed from: a */
    public final int f19129a;

    /* JADX INFO: renamed from: b */
    public final int f19130b;

    /* JADX INFO: renamed from: a */
    public int m22639a() {
        return this.f19130b;
    }

    /* JADX INFO: renamed from: b */
    public int m22640b() {
        return this.f19129a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Dimension2)) {
            return false;
        }
        Dimension2 dimension2 = (Dimension2) obj;
        return this.f19129a == dimension2.f19129a && this.f19130b == dimension2.f19130b;
    }

    public int hashCode() {
        return (this.f19129a * 32713) + this.f19130b;
    }

    public String toString() {
        return this.f19129a + "x" + this.f19130b;
    }
}
