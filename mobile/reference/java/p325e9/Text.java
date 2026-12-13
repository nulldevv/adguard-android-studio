package p325e9;

/* JADX INFO: renamed from: e9.w, reason: use source file name */
/* JADX INFO: compiled from: Text.java */
/* JADX INFO: loaded from: classes3.dex */
public class Text extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f31317f;

    public Text() {
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: a */
    public void mo27742a(Visitor visitor) {
        visitor.mo3252c(this);
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: k */
    public String mo27761k() {
        return "literal=" + this.f31317f;
    }

    /* JADX INFO: renamed from: m */
    public String m27783m() {
        return this.f31317f;
    }

    /* JADX INFO: renamed from: n */
    public void m27784n(String str) {
        this.f31317f = str;
    }

    public Text(String str) {
        this.f31317f = str;
    }
}
