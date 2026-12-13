package p457q9;

/* JADX INFO: renamed from: q9.c, reason: use source file name */
/* JADX INFO: compiled from: FormattingTuple.java */
/* JADX INFO: loaded from: classes3.dex */
public class FormattingTuple {

    /* JADX INFO: renamed from: d */
    public static FormattingTuple f39484d = new FormattingTuple(null);

    /* JADX INFO: renamed from: a */
    public String f39485a;

    /* JADX INFO: renamed from: b */
    public Throwable f39486b;

    /* JADX INFO: renamed from: c */
    public Object[] f39487c;

    public FormattingTuple(String str) {
        this(str, null, null);
    }

    /* JADX INFO: renamed from: a */
    public String m37658a() {
        return this.f39485a;
    }

    /* JADX INFO: renamed from: b */
    public Throwable m37659b() {
        return this.f39486b;
    }

    public FormattingTuple(String str, Object[] objArr, Throwable th) {
        this.f39485a = str;
        this.f39486b = th;
        this.f39487c = objArr;
    }
}
