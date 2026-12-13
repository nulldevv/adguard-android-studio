package p488x8;

import java.io.PrintStream;

/* JADX INFO: renamed from: x8.n, reason: use source file name */
/* JADX INFO: compiled from: Compression.java */
/* JADX INFO: loaded from: classes3.dex */
public class Compression2 {

    /* JADX INFO: renamed from: b */
    public boolean f21650b = Options2.m26016a("verbosecompression");

    /* JADX INFO: renamed from: a */
    public a[] f21649a = new a[17];

    /* JADX INFO: renamed from: x8.n$a */
    /* JADX INFO: compiled from: Compression.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Name3 f21651a;

        /* JADX INFO: renamed from: b */
        public int f21652b;

        /* JADX INFO: renamed from: c */
        public a f21653c;

        public a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26014a(int i9, Name3 name3) {
        if (i9 > 16383) {
            return;
        }
        int iHashCode = (name3.hashCode() & Integer.MAX_VALUE) % 17;
        a aVar = new a();
        aVar.f21651a = name3;
        aVar.f21652b = i9;
        a[] aVarArr = this.f21649a;
        aVar.f21653c = aVarArr[iHashCode];
        aVarArr[iHashCode] = aVar;
        if (this.f21650b) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Adding ");
            stringBuffer.append(name3);
            stringBuffer.append(" at ");
            stringBuffer.append(i9);
            printStream.println(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m26015b(Name3 name3) {
        int i9 = -1;
        for (a aVar = this.f21649a[(name3.hashCode() & Integer.MAX_VALUE) % 17]; aVar != null; aVar = aVar.f21653c) {
            if (aVar.f21651a.equals(name3)) {
                i9 = aVar.f21652b;
            }
        }
        if (this.f21650b) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Looking for ");
            stringBuffer.append(name3);
            stringBuffer.append(", found ");
            stringBuffer.append(i9);
            printStream.println(stringBuffer.toString());
        }
        return i9;
    }
}
