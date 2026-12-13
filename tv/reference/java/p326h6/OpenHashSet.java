package p326h6;

/* JADX INFO: renamed from: h6.c, reason: use source file name */
/* JADX INFO: compiled from: OpenHashSet.java */
/* JADX INFO: loaded from: classes2.dex */
public final class OpenHashSet<T> {

    /* JADX INFO: renamed from: a */
    public final float f13752a;

    /* JADX INFO: renamed from: b */
    public int f13753b;

    /* JADX INFO: renamed from: c */
    public int f13754c;

    /* JADX INFO: renamed from: d */
    public int f13755d;

    /* JADX INFO: renamed from: e */
    public T[] f13756e;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    /* JADX INFO: renamed from: c */
    public static int m15369c(int i9) {
        int i10 = i9 * (-1640531527);
        return i10 ^ (i10 >>> 16);
    }

    /* JADX INFO: renamed from: a */
    public boolean m15370a(T t9) {
        T t10;
        T[] tArr = this.f13756e;
        int i9 = this.f13753b;
        int iM15369c = m15369c(t9.hashCode()) & i9;
        T t11 = tArr[iM15369c];
        if (t11 != null) {
            if (t11.equals(t9)) {
                return false;
            }
            do {
                iM15369c = (iM15369c + 1) & i9;
                t10 = tArr[iM15369c];
                if (t10 == null) {
                }
            } while (!t10.equals(t9));
            return false;
        }
        tArr[iM15369c] = t9;
        int i10 = this.f13754c + 1;
        this.f13754c = i10;
        if (i10 >= this.f13755d) {
            m15372d();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public Object[] m15371b() {
        return this.f13756e;
    }

    /* JADX INFO: renamed from: d */
    public void m15372d() {
        T t9;
        T[] tArr = this.f13756e;
        int length = tArr.length;
        int i9 = length << 1;
        int i10 = i9 - 1;
        T[] tArr2 = (T[]) new Object[i9];
        int i11 = this.f13754c;
        while (true) {
            int i12 = i11 - 1;
            if (i11 == 0) {
                this.f13753b = i10;
                this.f13755d = (int) (i9 * this.f13752a);
                this.f13756e = tArr2;
                return;
            }
            do {
                length--;
                t9 = tArr[length];
            } while (t9 == null);
            int iM15369c = m15369c(t9.hashCode()) & i10;
            if (tArr2[iM15369c] != null) {
                do {
                    iM15369c = (iM15369c + 1) & i10;
                } while (tArr2[iM15369c] != null);
            }
            tArr2[iM15369c] = tArr[length];
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m15373e(T t9) {
        T t10;
        T[] tArr = this.f13756e;
        int i9 = this.f13753b;
        int iM15369c = m15369c(t9.hashCode()) & i9;
        T t11 = tArr[iM15369c];
        if (t11 == null) {
            return false;
        }
        if (t11.equals(t9)) {
            return m15374f(iM15369c, tArr, i9);
        }
        do {
            iM15369c = (iM15369c + 1) & i9;
            t10 = tArr[iM15369c];
            if (t10 == null) {
                return false;
            }
        } while (!t10.equals(t9));
        return m15374f(iM15369c, tArr, i9);
    }

    /* JADX INFO: renamed from: f */
    public boolean m15374f(int i9, T[] tArr, int i10) {
        int i11;
        T t9;
        this.f13754c--;
        while (true) {
            int i12 = i9 + 1;
            while (true) {
                i11 = i12 & i10;
                t9 = tArr[i11];
                if (t9 != null) {
                    int iM15369c = m15369c(t9.hashCode()) & i10;
                    if (i9 > i11) {
                        if (i9 >= iM15369c && iM15369c > i11) {
                            break;
                        }
                        i12 = i11 + 1;
                    } else {
                        if (i9 >= iM15369c || iM15369c > i11) {
                            break;
                        }
                        i12 = i11 + 1;
                    }
                } else {
                    tArr[i9] = null;
                    return true;
                }
            }
            tArr[i9] = t9;
            i9 = i11;
        }
    }

    public OpenHashSet(int i9, float f9) {
        this.f13752a = f9;
        int iM15375a = Pow2.m15375a(i9);
        this.f13753b = iM15375a - 1;
        this.f13755d = (int) (f9 * iM15375a);
        this.f13756e = (T[]) new Object[iM15375a];
    }
}
