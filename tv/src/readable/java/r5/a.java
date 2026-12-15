package r5;

import java.util.Arrays;

/** BitArray.java */
public final class a implements Cloneable {
    public static final int[] j = new int[0];
    public int[] e;
    public int i;

    public a() {
        this.i = 0;
        this.e = j;
    }

    public a(int[] nArray, int n3) {
        this.e = nArray;
        this.i = n3;
    }

    public static int[] i(int n3) {
        return new int[(n3 + 31) / 32];
    }

    public void a(boolean bl) {
        this.e(this.i + 1);
        if (bl) {
            int[] nArray = this.e;
            int n3 = this.i;
            int n4 = n3 / 32;
            nArray[n4] = 1 << (n3 & 0x1F) | nArray[n4];
        }
        ++this.i;
    }

    public void b(a a4) {
        int n3 = a4.i;
        this.e(this.i + n3);
        for (int i3 = 0; i3 < n3; ++i3) {
            this.a(a4.f(i3));
        }
    }

    public void c(int n3, int n4) {
        if (n4 >= 0 && n4 <= 32) {
            int n5 = this.i;
            this.e(n5 + n4);
            --n4;
            while (n4 >= 0) {
                if ((1 << n4 & n3) != 0) {
                    int[] nArray = this.e;
                    int n6 = n5 / 32;
                    nArray[n6] = nArray[n6] | 1 << (n5 & 0x1F);
                }
                ++n5;
                --n4;
            }
            this.i = n5;
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public Object clone() {
        return this.d();
    }

    public a d() {
        return new a((int[])this.e.clone(), this.i);
    }

    public final void e(int n3) {
        if (n3 > this.e.length * 32) {
            int[] nArray = a.i((int)Math.ceil((float)n3 / 0.75f));
            int[] nArray2 = this.e;
            System.arraycopy(nArray2, 0, nArray, 0, nArray2.length);
            this.e = nArray;
        }
    }

    public boolean equals(Object object) {
        boolean bl = object instanceof a;
        boolean bl2 = false;
        if (!bl) {
            return false;
        }
        object = (a)object;
        bl = bl2;
        if (this.i == ((a)object).i) {
            bl = bl2;
            if (Arrays.equals(this.e, ((a)object).e)) {
                bl = true;
            }
        }
        return bl;
    }

    public boolean f(int n3) {
        int n4 = this.e[n3 / 32];
        boolean bl = true;
        if ((1 << (n3 & 0x1F) & n4) == 0) {
            bl = false;
        }
        return bl;
    }

    public int g() {
        return this.i;
    }

    public int h() {
        return (this.i + 7) / 8;
    }

    public int hashCode() {
        return this.i * 31 + Arrays.hashCode(this.e);
    }

    public void j(int n3, byte[] byArray, int n4, int n5) {
        int n6 = 0;
        int n7 = n3;
        for (n3 = n6; n3 < n5; ++n3) {
            n6 = 0;
            for (int i3 = 0; i3 < 8; ++i3) {
                int n8 = n6;
                if (this.f(n7)) {
                    n8 = n6 | 1 << 7 - i3;
                }
                ++n7;
                n6 = n8;
            }
            byArray[n4 + n3] = (byte)n6;
        }
    }

    public void k(a a4) {
        if (this.i == a4.i) {
            int[] nArray;
            for (int i3 = 0; i3 < (nArray = this.e).length; ++i3) {
                nArray[i3] = nArray[i3] ^ a4.e[i3];
            }
            return;
        }
        throw new IllegalArgumentException("Sizes don't match");
    }

    public String toString() {
        int n3 = this.i;
        StringBuilder stringBuilder = new StringBuilder(n3 + n3 / 8 + 1);
        for (n3 = 0; n3 < this.i; ++n3) {
            if ((n3 & 7) == 0) {
                stringBuilder.append(' ');
            }
            char c4 = this.f(n3) ? (char)'X' : '.';
            stringBuilder.append(c4);
        }
        return stringBuilder.toString();
    }
}
