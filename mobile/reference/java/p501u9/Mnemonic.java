package p501u9;

import java.util.HashMap;

/* JADX INFO: renamed from: u9.Y, reason: use source file name */
/* JADX INFO: compiled from: Mnemonic.java */
/* JADX INFO: loaded from: classes3.dex */
public class Mnemonic {

    /* JADX INFO: renamed from: h */
    public static Integer[] f40447h = new Integer[64];

    /* JADX INFO: renamed from: c */
    public String f40450c;

    /* JADX INFO: renamed from: d */
    public int f40451d;

    /* JADX INFO: renamed from: e */
    public String f40452e;

    /* JADX INFO: renamed from: g */
    public boolean f40454g;

    /* JADX INFO: renamed from: a */
    public HashMap f40448a = new HashMap();

    /* JADX INFO: renamed from: b */
    public HashMap f40449b = new HashMap();

    /* JADX INFO: renamed from: f */
    public int f40453f = Integer.MAX_VALUE;

    static {
        int i10 = 0;
        while (true) {
            Integer[] numArr = f40447h;
            if (i10 >= numArr.length) {
                return;
            }
            numArr[i10] = new Integer(i10);
            i10++;
        }
    }

    public Mnemonic(String str, int i10) {
        this.f40450c = str;
        this.f40451d = i10;
    }

    /* JADX INFO: renamed from: j */
    public static Integer m38593j(int i10) {
        if (i10 >= 0) {
            Integer[] numArr = f40447h;
            if (i10 < numArr.length) {
                return numArr[i10];
            }
        }
        return new Integer(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m38594a(int i10, String str) {
        mo38590d(i10);
        Integer numM38593j = m38593j(i10);
        String strM38598f = m38598f(str);
        this.f40448a.put(strM38598f, numM38593j);
        this.f40449b.put(numM38593j, strM38598f);
    }

    /* JADX INFO: renamed from: b */
    public void m38595b(int i10, String str) {
        mo38590d(i10);
        Integer numM38593j = m38593j(i10);
        this.f40448a.put(m38598f(str), numM38593j);
    }

    /* JADX INFO: renamed from: c */
    public void m38596c(Mnemonic mnemonic) {
        if (this.f40451d == mnemonic.f40451d) {
            this.f40448a.putAll(mnemonic.f40448a);
            this.f40449b.putAll(mnemonic.f40449b);
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(mnemonic.f40450c);
            stringBuffer.append(": wordcases do not match");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo38590d(int i10) {
        if (i10 < 0 || i10 > this.f40453f) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f40450c);
            stringBuffer.append(" ");
            stringBuffer.append(i10);
            stringBuffer.append("is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public String m38597e(int i10) {
        mo38590d(i10);
        String str = (String) this.f40449b.get(m38593j(i10));
        if (str != null) {
            return str;
        }
        String string = Integer.toString(i10);
        if (this.f40452e == null) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40452e);
        stringBuffer.append(string);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m38598f(String str) {
        int i10 = this.f40451d;
        if (i10 == 2) {
            return str.toUpperCase();
        }
        return i10 == 3 ? str.toLowerCase() : str;
    }

    /* JADX INFO: renamed from: g */
    public void m38599g(int i10) {
        this.f40453f = i10;
    }

    /* JADX INFO: renamed from: h */
    public void m38600h(boolean z9) {
        this.f40454g = z9;
    }

    /* JADX INFO: renamed from: i */
    public void m38601i(String str) {
        this.f40452e = m38598f(str);
    }
}
