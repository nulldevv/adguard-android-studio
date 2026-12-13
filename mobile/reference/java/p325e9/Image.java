package p325e9;

/* JADX INFO: renamed from: e9.l, reason: use source file name */
/* JADX INFO: compiled from: Image.java */
/* JADX INFO: loaded from: classes3.dex */
public class Image extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f31300f;

    /* JADX INFO: renamed from: g */
    public String f31301g;

    public Image() {
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: a */
    public void mo27742a(Visitor visitor) {
        visitor.mo3257j(this);
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: k */
    public String mo27761k() {
        return "destination=" + this.f31300f + ", title=" + this.f31301g;
    }

    /* JADX INFO: renamed from: m */
    public String m27762m() {
        return this.f31300f;
    }

    public Image(String str, String str2) {
        this.f31300f = str;
        this.f31301g = str2;
    }
}
