package p285b9;

/* JADX INFO: renamed from: b9.a, reason: use source file name */
/* JADX INFO: compiled from: BlockContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockContent {

    /* JADX INFO: renamed from: b */
    public int f14439b = 0;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f14438a = new StringBuilder();

    /* JADX INFO: renamed from: a */
    public void m15876a(CharSequence charSequence) {
        if (this.f14439b != 0) {
            this.f14438a.append('\n');
        }
        this.f14438a.append(charSequence);
        this.f14439b++;
    }

    /* JADX INFO: renamed from: b */
    public String m15877b() {
        return this.f14438a.toString();
    }
}
