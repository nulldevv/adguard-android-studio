package p488x8;

/* JADX INFO: renamed from: x8.I0, reason: use source file name */
/* JADX INFO: compiled from: Section.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Section {

    /* JADX INFO: renamed from: a */
    public static Mnemonic f21447a;

    /* JADX INFO: renamed from: b */
    public static String[] f21448b;

    /* JADX INFO: renamed from: c */
    public static String[] f21449c;

    static {
        Mnemonic mnemonic = new Mnemonic("Message Section", 3);
        f21447a = mnemonic;
        f21448b = new String[4];
        f21449c = new String[4];
        mnemonic.m25911g(3);
        f21447a.m25912h(true);
        f21447a.m25906a(0, "qd");
        f21447a.m25906a(1, "an");
        f21447a.m25906a(2, "au");
        f21447a.m25906a(3, "ad");
        String[] strArr = f21448b;
        strArr[0] = "QUESTIONS";
        strArr[1] = "ANSWERS";
        strArr[2] = "AUTHORITY RECORDS";
        strArr[3] = "ADDITIONAL RECORDS";
        String[] strArr2 = f21449c;
        strArr2[0] = "ZONE";
        strArr2[1] = "PREREQUISITES";
        strArr2[2] = "UPDATE RECORDS";
        strArr2[3] = "ADDITIONAL RECORDS";
    }

    /* JADX INFO: renamed from: a */
    public static String m25827a(int i9) {
        f21447a.mo25902d(i9);
        return f21448b[i9];
    }

    /* JADX INFO: renamed from: b */
    public static String m25828b(int i9) {
        return f21447a.m25909e(i9);
    }

    /* JADX INFO: renamed from: c */
    public static String m25829c(int i9) {
        f21447a.mo25902d(i9);
        return f21449c[i9];
    }
}
