package A5;

import java.util.Arrays;

/** ByteMatrix.java */
public final class b {
    public final byte[][] a;
    public final int b;
    public final int c;

    public b(int n2, int n3) {
        this.a = new byte[n3][n2];
        this.b = n2;
        this.c = n3;
    }

    public void a(byte by) {
        byte[][] byArray = this.a;
        int n2 = byArray.length;
        for (int i3 = 0; i3 < n2; ++i3) {
            Arrays.fill(byArray[i3], by);
        }
    }

    public byte b(int n2, int n3) {
        return this.a[n3][n2];
    }

    public byte[][] c() {
        return this.a;
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.b;
    }

    public void f(int n2, int n3, int n4) {
        this.a[n3][n2] = (byte)n4;
    }

    public void g(int n2, int n3, boolean bl) {
        this.a[n3][n2] = (byte)(bl ? 1 : 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(this.b * 2 * this.c + 2);
        for (int i3 = 0; i3 < this.c; ++i3) {
            byte[] byArray = this.a[i3];
            for (int i4 = 0; i4 < this.b; ++i4) {
                byte by = byArray[i4];
                if (by != 0) {
                    if (by != 1) {
                        stringBuilder.append("  ");
                        continue;
                    }
                    stringBuilder.append(" 1");
                    continue;
                }
                stringBuilder.append(" 0");
            }
            stringBuilder.append('\n');
        }
        return stringBuilder.toString();
    }
}
