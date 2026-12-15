package r5;

import java.util.Arrays;

/** BitMatrix.java */
public final class b implements Cloneable {
    public int e;
    public int i;
    public int j;
    public int[] k;

    public b(int n3) {
        this(n3, n3);
    }

    public b(int n3, int n4) {
        if (n3 >= 1 && n4 >= 1) {
            this.e = n3;
            this.i = n4;
            this.j = n3 = (n3 + 31) / 32;
            this.k = new int[n3 * n4];
            return;
        }
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    public b(int n3, int n4, int n5, int[] nArray) {
        this.e = n3;
        this.i = n4;
        this.j = n5;
        this.k = nArray;
    }

    public final String a(String string2, String string3, String string4) {
        StringBuilder stringBuilder = new StringBuilder(this.i * (this.e + 1));
        for (int i3 = 0; i3 < this.i; ++i3) {
            for (int i4 = 0; i4 < this.e; ++i4) {
                String string5 = this.d(i4, i3) ? string2 : string3;
                stringBuilder.append(string5);
            }
            stringBuilder.append(string4);
        }
        return stringBuilder.toString();
    }

    public void b() {
        int n3 = this.k.length;
        for (int i3 = 0; i3 < n3; ++i3) {
            this.k[i3] = 0;
        }
    }

    public b c() {
        return new b(this.e, this.i, this.j, (int[])this.k.clone());
    }

    public Object clone() {
        return this.c();
    }

    public boolean d(int n3, int n4) {
        int n5 = this.j;
        int n6 = n3 / 32;
        n4 = this.k[n4 * n5 + n6];
        boolean bl = true;
        if ((n4 >>> (n3 & 0x1F) & 1) == 0) {
            bl = false;
        }
        return bl;
    }

    public int e() {
        return this.i;
    }

    public boolean equals(Object object) {
        boolean bl = object instanceof b;
        boolean bl2 = false;
        if (!bl) {
            return false;
        }
        object = (b)object;
        bl = bl2;
        if (this.e == ((b)object).e) {
            bl = bl2;
            if (this.i == ((b)object).i) {
                bl = bl2;
                if (this.j == ((b)object).j) {
                    bl = bl2;
                    if (Arrays.equals(this.k, ((b)object).k)) {
                        bl = true;
                    }
                }
            }
        }
        return bl;
    }

    public int f() {
        return this.e;
    }

    public void g(int n3, int n4) {
        n4 = n4 * this.j + n3 / 32;
        int[] nArray = this.k;
        nArray[n4] = 1 << (n3 & 0x1F) | nArray[n4];
    }

    public void h(int n3, int n4, int n5, int n6) {
        if (n4 >= 0 && n3 >= 0) {
            if (n6 >= 1 && n5 >= 1) {
                int n7 = n5 + n3;
                if ((n6 += n4) <= this.i && n7 <= this.e) {
                    while (n4 < n6) {
                        int n8 = this.j;
                        for (n5 = n3; n5 < n7; ++n5) {
                            int[] nArray = this.k;
                            int n9 = n5 / 32 + n8 * n4;
                            nArray[n9] = nArray[n9] | 1 << (n5 & 0x1F);
                        }
                        ++n4;
                    }
                    return;
                }
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }

    public int hashCode() {
        int n3 = this.e;
        return (((n3 * 31 + n3) * 31 + this.i) * 31 + this.j) * 31 + Arrays.hashCode(this.k);
    }

    public String i(String string2, String string3) {
        return this.a(string2, string3, "\n");
    }

    public String toString() {
        return this.i("X ", "  ");
    }
}
