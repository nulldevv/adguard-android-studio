package p501u9;

import java.io.PrintStream;

/* JADX INFO: renamed from: u9.n, reason: use source file name */
/* JADX INFO: compiled from: Compression.java */
/* JADX INFO: loaded from: classes3.dex */
public class Compression2 {

    /* JADX INFO: renamed from: b */
    public boolean f40558b = Options2.m38704a("verbosecompression");

    /* JADX INFO: renamed from: a */
    public a[] f40557a = new a[17];

    /* JADX INFO: renamed from: u9.n$a */
    /* JADX INFO: compiled from: Compression.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Name3 f40559a;

        /* JADX INFO: renamed from: b */
        public int f40560b;

        /* JADX INFO: renamed from: c */
        public a f40561c;

        public a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38702a(int i10, Name3 name3) {
        if (i10 > 16383) {
            return;
        }
        int iHashCode = (name3.hashCode() & Integer.MAX_VALUE) % 17;
        a aVar = new a();
        aVar.f40559a = name3;
        aVar.f40560b = i10;
        a[] aVarArr = this.f40557a;
        aVar.f40561c = aVarArr[iHashCode];
        aVarArr[iHashCode] = aVar;
        if (this.f40558b) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Adding ");
            stringBuffer.append(name3);
            stringBuffer.append(" at ");
            stringBuffer.append(i10);
            printStream.println(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m38703b(Name3 name3) {
        int i10 = -1;
        for (a aVar = this.f40557a[(name3.hashCode() & Integer.MAX_VALUE) % 17]; aVar != null; aVar = aVar.f40561c) {
            if (aVar.f40559a.equals(name3)) {
                i10 = aVar.f40560b;
            }
        }
        if (this.f40558b) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Looking for ");
            stringBuffer.append(name3);
            stringBuffer.append(", found ");
            stringBuffer.append(i10);
            printStream.println(stringBuffer.toString());
        }
        return i10;
    }
}
