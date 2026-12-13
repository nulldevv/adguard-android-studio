package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x */
    public int f7400x;

    /* JADX INFO: renamed from: y */
    public int f7401y;

    public boolean contains(int i9, int i10) {
        int i11;
        int i12 = this.f7400x;
        return i9 >= i12 && i9 < i12 + this.width && i10 >= (i11 = this.f7401y) && i10 < i11 + this.height;
    }

    public int getCenterX() {
        return (this.f7400x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f7401y + this.height) / 2;
    }

    public void grow(int i9, int i10) {
        this.f7400x -= i9;
        this.f7401y -= i10;
        this.width += i9 * 2;
        this.height += i10 * 2;
    }

    public boolean intersects(Rectangle rectangle) {
        int i9;
        int i10;
        int i11 = this.f7400x;
        int i12 = rectangle.f7400x;
        return i11 >= i12 && i11 < i12 + rectangle.width && (i9 = this.f7401y) >= (i10 = rectangle.f7401y) && i9 < i10 + rectangle.height;
    }

    public void setBounds(int i9, int i10, int i11, int i12) {
        this.f7400x = i9;
        this.f7401y = i10;
        this.width = i11;
        this.height = i12;
    }
}
