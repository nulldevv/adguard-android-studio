package p348j8;

/* JADX INFO: renamed from: j8.a, reason: use source file name */
/* JADX INFO: compiled from: BlockContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockContent {

    /* JADX INFO: renamed from: b */
    public int f16404b = 0;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f16403a = new StringBuilder();

    /* JADX INFO: renamed from: a */
    public void m19033a(CharSequence charSequence) {
        if (this.f16404b != 0) {
            this.f16403a.append('\n');
        }
        this.f16403a.append(charSequence);
        this.f16404b++;
    }

    /* JADX INFO: renamed from: b */
    public String m19034b() {
        return this.f16403a.toString();
    }
}
