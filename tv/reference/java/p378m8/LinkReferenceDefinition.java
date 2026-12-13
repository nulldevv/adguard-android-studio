package p378m8;

/* JADX INFO: renamed from: m8.o, reason: use source file name */
/* JADX INFO: compiled from: LinkReferenceDefinition.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkReferenceDefinition extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f18624f;

    /* JADX INFO: renamed from: g */
    public String f18625g;

    /* JADX INFO: renamed from: h */
    public String f18626h;

    public LinkReferenceDefinition() {
    }

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: a */
    public void mo21686a(Visitor visitor) {
        visitor.mo4623c(this);
    }

    /* JADX INFO: renamed from: m */
    public String m21710m() {
        return this.f18625g;
    }

    /* JADX INFO: renamed from: n */
    public String m21711n() {
        return this.f18624f;
    }

    /* JADX INFO: renamed from: o */
    public String m21712o() {
        return this.f18626h;
    }

    public LinkReferenceDefinition(String str, String str2, String str3) {
        this.f18624f = str;
        this.f18625g = str2;
        this.f18626h = str3;
    }
}
