package p378m8;

/* JADX INFO: renamed from: m8.l, reason: use source file name */
/* JADX INFO: compiled from: Image.java */
/* JADX INFO: loaded from: classes3.dex */
public class Image extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f18619f;

    /* JADX INFO: renamed from: g */
    public String f18620g;

    public Image() {
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: a */
    public void mo21686a(Visitor visitor) {
        visitor.mo4624d(this);
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: k */
    public String mo21705k() {
        return "destination=" + this.f18619f + ", title=" + this.f18620g;
    }

    /* JADX INFO: renamed from: m */
    public String m21706m() {
        return this.f18619f;
    }

    public Image(String str, String str2) {
        this.f18619f = str;
        this.f18620g = str2;
    }
}
