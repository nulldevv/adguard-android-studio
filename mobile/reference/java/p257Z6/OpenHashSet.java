package p257Z6;

/* JADX INFO: renamed from: Z6.c, reason: use source file name */
/* JADX INFO: compiled from: OpenHashSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class OpenHashSet<T> {

    /* JADX INFO: renamed from: a */
    public final float f12739a;

    /* JADX INFO: renamed from: b */
    public int f12740b;

    /* JADX INFO: renamed from: c */
    public int f12741c;

    /* JADX INFO: renamed from: d */
    public int f12742d;

    /* JADX INFO: renamed from: e */
    public T[] f12743e;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    /* JADX INFO: renamed from: c */
    public static int m14089c(int i10) {
        int i11 = i10 * (-1640531527);
        return i11 ^ (i11 >>> 16);
    }

    /* JADX INFO: renamed from: a */
    public boolean m14090a(T t10) {
        T t11;
        T[] tArr = this.f12743e;
        int i10 = this.f12740b;
        int iM14089c = m14089c(t10.hashCode()) & i10;
        T t12 = tArr[iM14089c];
        if (t12 != null) {
            if (t12.equals(t10)) {
                return false;
            }
            do {
                iM14089c = (iM14089c + 1) & i10;
                t11 = tArr[iM14089c];
                if (t11 == null) {
                }
            } while (!t11.equals(t10));
            return false;
        }
        tArr[iM14089c] = t10;
        int i11 = this.f12741c + 1;
        this.f12741c = i11;
        if (i11 >= this.f12742d) {
            m14092d();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public Object[] m14091b() {
        return this.f12743e;
    }

    /* JADX INFO: renamed from: d */
    public void m14092d() {
        T t10;
        T[] tArr = this.f12743e;
        int length = tArr.length;
        int i10 = length << 1;
        int i11 = i10 - 1;
        T[] tArr2 = (T[]) new Object[i10];
        int i12 = this.f12741c;
        while (true) {
            int i13 = i12 - 1;
            if (i12 == 0) {
                this.f12740b = i11;
                this.f12742d = (int) (i10 * this.f12739a);
                this.f12743e = tArr2;
                return;
            }
            do {
                length--;
                t10 = tArr[length];
            } while (t10 == null);
            int iM14089c = m14089c(t10.hashCode()) & i11;
            if (tArr2[iM14089c] != null) {
                do {
                    iM14089c = (iM14089c + 1) & i11;
                } while (tArr2[iM14089c] != null);
            }
            tArr2[iM14089c] = tArr[length];
            i12 = i13;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m14093e(T t10) {
        T t11;
        T[] tArr = this.f12743e;
        int i10 = this.f12740b;
        int iM14089c = m14089c(t10.hashCode()) & i10;
        T t12 = tArr[iM14089c];
        if (t12 == null) {
            return false;
        }
        if (t12.equals(t10)) {
            return m14094f(iM14089c, tArr, i10);
        }
        do {
            iM14089c = (iM14089c + 1) & i10;
            t11 = tArr[iM14089c];
            if (t11 == null) {
                return false;
            }
        } while (!t11.equals(t10));
        return m14094f(iM14089c, tArr, i10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m14094f(int i10, T[] tArr, int i11) {
        int i12;
        T t10;
        this.f12741c--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                t10 = tArr[i12];
                if (t10 != null) {
                    int iM14089c = m14089c(t10.hashCode()) & i11;
                    if (i10 > i12) {
                        if (i10 >= iM14089c && iM14089c > i12) {
                            break;
                        }
                        i13 = i12 + 1;
                    } else {
                        if (i10 >= iM14089c || iM14089c > i12) {
                            break;
                        }
                        i13 = i12 + 1;
                    }
                } else {
                    tArr[i10] = null;
                    return true;
                }
            }
            tArr[i10] = t10;
            i10 = i12;
        }
    }

    public OpenHashSet(int i10, float f10) {
        this.f12739a = f10;
        int iM14095a = Pow2.m14095a(i10);
        this.f12740b = iM14095a - 1;
        this.f12742d = (int) (f10 * iM14095a);
        this.f12743e = (T[]) new Object[iM14095a];
    }
}
