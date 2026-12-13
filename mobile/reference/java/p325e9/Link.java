package p325e9;

/* JADX INFO: renamed from: e9.n, reason: use source file name */
/* JADX INFO: compiled from: Link.java */
/* JADX INFO: loaded from: classes3.dex */
public class Link extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f31303f;

    /* JADX INFO: renamed from: g */
    public String f31304g;

    public Link() {
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: a */
    public void mo27742a(Visitor visitor) {
        visitor.mo3258k(this);
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: k */
    public String mo27761k() {
        return "destination=" + this.f31303f + ", title=" + this.f31304g;
    }

    /* JADX INFO: renamed from: m */
    public String m27765m() {
        return this.f31303f;
    }

    public Link(String str, String str2) {
        this.f31303f = str;
        this.f31304g = str2;
    }
}
