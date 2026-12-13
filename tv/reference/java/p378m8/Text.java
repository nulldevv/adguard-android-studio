package p378m8;

/* JADX INFO: renamed from: m8.w, reason: use source file name */
/* JADX INFO: compiled from: Text.java */
/* JADX INFO: loaded from: classes3.dex */
public class Text extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f18636f;

    public Text() {
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: a */
    public void mo21686a(Visitor visitor) {
        visitor.mo4635u(this);
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: k */
    public String mo21705k() {
        return "literal=" + this.f18636f;
    }

    /* JADX INFO: renamed from: m */
    public String m21727m() {
        return this.f18636f;
    }

    /* JADX INFO: renamed from: n */
    public void m21728n(String str) {
        this.f18636f = str;
    }

    public Text(String str) {
        this.f18636f = str;
    }
}
