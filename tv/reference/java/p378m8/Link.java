package p378m8;

/* JADX INFO: renamed from: m8.n, reason: use source file name */
/* JADX INFO: compiled from: Link.java */
/* JADX INFO: loaded from: classes3.dex */
public class Link extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f18622f;

    /* JADX INFO: renamed from: g */
    public String f18623g;

    public Link() {
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: a */
    public void mo21686a(Visitor visitor) {
        visitor.mo4638z(this);
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: k */
    public String mo21705k() {
        return "destination=" + this.f18622f + ", title=" + this.f18623g;
    }

    /* JADX INFO: renamed from: m */
    public String m21709m() {
        return this.f18622f;
    }

    public Link(String str, String str2) {
        this.f18622f = str;
        this.f18623g = str2;
    }
}
