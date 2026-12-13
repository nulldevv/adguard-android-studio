package p448t8;

/* JADX INFO: renamed from: t8.c, reason: use source file name */
/* JADX INFO: compiled from: FormattingTuple.java */
/* JADX INFO: loaded from: classes3.dex */
public class FormattingTuple {

    /* JADX INFO: renamed from: d */
    public static FormattingTuple f20912d = new FormattingTuple(null);

    /* JADX INFO: renamed from: a */
    public String f20913a;

    /* JADX INFO: renamed from: b */
    public Throwable f20914b;

    /* JADX INFO: renamed from: c */
    public Object[] f20915c;

    public FormattingTuple(String str) {
        this(str, null, null);
    }

    /* JADX INFO: renamed from: a */
    public String m25054a() {
        return this.f20913a;
    }

    /* JADX INFO: renamed from: b */
    public Throwable m25055b() {
        return this.f20914b;
    }

    public FormattingTuple(String str, Object[] objArr, Throwable th) {
        this.f20913a = str;
        this.f20914b = th;
        this.f20915c = objArr;
    }
}
