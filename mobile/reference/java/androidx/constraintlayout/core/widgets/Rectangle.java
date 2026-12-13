package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x */
    public int f13281x;

    /* JADX INFO: renamed from: y */
    public int f13282y;

    public boolean contains(int i10, int i11) {
        int i12;
        int i13 = this.f13281x;
        return i10 >= i13 && i10 < i13 + this.width && i11 >= (i12 = this.f13282y) && i11 < i12 + this.height;
    }

    public int getCenterX() {
        return (this.f13281x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f13282y + this.height) / 2;
    }

    public void grow(int i10, int i11) {
        this.f13281x -= i10;
        this.f13282y -= i11;
        this.width += i10 * 2;
        this.height += i11 * 2;
    }

    public boolean intersects(Rectangle rectangle) {
        int i10;
        int i11;
        int i12 = this.f13281x;
        int i13 = rectangle.f13281x;
        return i12 >= i13 && i12 < i13 + rectangle.width && (i10 = this.f13282y) >= (i11 = rectangle.f13282y) && i10 < i11 + rectangle.height;
    }

    public void setBounds(int i10, int i11, int i12, int i13) {
        this.f13281x = i10;
        this.f13282y = i11;
        this.width = i12;
        this.height = i13;
    }
}
