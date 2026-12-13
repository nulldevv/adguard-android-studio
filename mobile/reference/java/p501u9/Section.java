package p501u9;

/* JADX INFO: renamed from: u9.I0, reason: use source file name */
/* JADX INFO: compiled from: Section.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Section {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f40355a;

    /* JADX INFO: renamed from: b */
    public static String[] f40356b;

    /* JADX INFO: renamed from: c */
    public static String[] f40357c;

    static {
        Mnemonic mnemonic = new Mnemonic("Message Section", 3);
        f40355a = mnemonic;
        f40356b = new String[4];
        f40357c = new String[4];
        mnemonic.m38599g(3);
        f40355a.m38600h(true);
        f40355a.m38594a(0, "qd");
        f40355a.m38594a(1, "an");
        f40355a.m38594a(2, "au");
        f40355a.m38594a(3, "ad");
        String[] strArr = f40356b;
        strArr[0] = "QUESTIONS";
        strArr[1] = "ANSWERS";
        strArr[2] = "AUTHORITY RECORDS";
        strArr[3] = "ADDITIONAL RECORDS";
        String[] strArr2 = f40357c;
        strArr2[0] = "ZONE";
        strArr2[1] = "PREREQUISITES";
        strArr2[2] = "UPDATE RECORDS";
        strArr2[3] = "ADDITIONAL RECORDS";
    }

    /* JADX INFO: renamed from: a */
    public static String m38515a(int i10) {
        f40355a.mo38590d(i10);
        return f40356b[i10];
    }

    /* JADX INFO: renamed from: b */
    public static String m38516b(int i10) {
        return f40355a.m38597e(i10);
    }

    /* JADX INFO: renamed from: c */
    public static String m38517c(int i10) {
        f40355a.mo38590d(i10);
        return f40357c[i10];
    }
}
