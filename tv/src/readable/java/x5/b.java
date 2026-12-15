package x5;

/** BarcodeRow.java */
public final class b {
    public final byte[] a;
    public int b;

    public b(int n3) {
        this.a = new byte[n3];
        this.b = 0;
    }

    public void a(boolean bl, int n3) {
        for (int i3 = 0; i3 < n3; ++i3) {
            int n4 = this.b;
            this.b = n4 + 1;
            this.c(n4, bl);
        }
    }

    public byte[] b(int n3) {
        int n4 = this.a.length * n3;
        byte[] byArray = new byte[n4];
        for (int i3 = 0; i3 < n4; ++i3) {
            byArray[i3] = this.a[i3 / n3];
        }
        return byArray;
    }

    public final void c(int n3, boolean bl) {
        this.a[n3] = (byte)(bl ? 1 : 0);
    }
}
