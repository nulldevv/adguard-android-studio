package p488x8;

import java.util.HashMap;

/* JADX INFO: renamed from: x8.Y, reason: use source file name */
/* JADX INFO: compiled from: Mnemonic.java */
/* JADX INFO: loaded from: classes3.dex */
public class Mnemonic {

    /* JADX INFO: renamed from: h */
    public static Integer[] f21539h = new Integer[64];

    /* JADX INFO: renamed from: c */
    public String f21542c;

    /* JADX INFO: renamed from: d */
    public int f21543d;

    /* JADX INFO: renamed from: e */
    public String f21544e;

    /* JADX INFO: renamed from: g */
    public boolean f21546g;

    /* JADX INFO: renamed from: a */
    public HashMap f21540a = new HashMap();

    /* JADX INFO: renamed from: b */
    public HashMap f21541b = new HashMap();

    /* JADX INFO: renamed from: f */
    public int f21545f = Integer.MAX_VALUE;

    static {
        int i9 = 0;
        while (true) {
            Integer[] numArr = f21539h;
            if (i9 >= numArr.length) {
                return;
            }
            numArr[i9] = new Integer(i9);
            i9++;
        }
    }

    public Mnemonic(String str, int i9) {
        this.f21542c = str;
        this.f21543d = i9;
    }

    /* JADX INFO: renamed from: j */
    public static Integer m25905j(int i9) {
        if (i9 >= 0) {
            Integer[] numArr = f21539h;
            if (i9 < numArr.length) {
                return numArr[i9];
            }
        }
        return new Integer(i9);
    }

    /* JADX INFO: renamed from: a */
    public void m25906a(int i9, String str) {
        mo25902d(i9);
        Integer numM25905j = m25905j(i9);
        String strM25910f = m25910f(str);
        this.f21540a.put(strM25910f, numM25905j);
        this.f21541b.put(numM25905j, strM25910f);
    }

    /* JADX INFO: renamed from: b */
    public void m25907b(int i9, String str) {
        mo25902d(i9);
        Integer numM25905j = m25905j(i9);
        this.f21540a.put(m25910f(str), numM25905j);
    }

    /* JADX INFO: renamed from: c */
    public void m25908c(Mnemonic mnemonic) {
        if (this.f21543d == mnemonic.f21543d) {
            this.f21540a.putAll(mnemonic.f21540a);
            this.f21541b.putAll(mnemonic.f21541b);
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(mnemonic.f21542c);
            stringBuffer.append(": wordcases do not match");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo25902d(int i9) {
        if (i9 < 0 || i9 > this.f21545f) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f21542c);
            stringBuffer.append(" ");
            stringBuffer.append(i9);
            stringBuffer.append("is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public String m25909e(int i9) {
        mo25902d(i9);
        String str = (String) this.f21541b.get(m25905j(i9));
        if (str != null) {
            return str;
        }
        String string = Integer.toString(i9);
        if (this.f21544e == null) {
            return string;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21544e);
        stringBuffer.append(string);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m25910f(String str) {
        int i9 = this.f21543d;
        if (i9 == 2) {
            return str.toUpperCase();
        }
        return i9 == 3 ? str.toLowerCase() : str;
    }

    /* JADX INFO: renamed from: g */
    public void m25911g(int i9) {
        this.f21545f = i9;
    }

    /* JADX INFO: renamed from: h */
    public void m25912h(boolean z9) {
        this.f21546g = z9;
    }

    /* JADX INFO: renamed from: i */
    public void m25913i(String str) {
        this.f21544e = m25910f(str);
    }
}
