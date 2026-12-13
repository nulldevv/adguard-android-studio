package p325e9;

/* JADX INFO: renamed from: e9.o, reason: use source file name */
/* JADX INFO: compiled from: LinkReferenceDefinition.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkReferenceDefinition extends Node2 {

    /* JADX INFO: renamed from: f */
    public String f31305f;

    /* JADX INFO: renamed from: g */
    public String f31306g;

    /* JADX INFO: renamed from: h */
    public String f31307h;

    public LinkReferenceDefinition() {
    }

    @Override // p325e9.Node2
    /* JADX INFO: renamed from: a */
    public void mo27742a(Visitor visitor) {
        visitor.mo3251b(this);
    }

    /* JADX INFO: renamed from: m */
    public String m27766m() {
        return this.f31306g;
    }

    /* JADX INFO: renamed from: n */
    public String m27767n() {
        return this.f31305f;
    }

    /* JADX INFO: renamed from: o */
    public String m27768o() {
        return this.f31307h;
    }

    public LinkReferenceDefinition(String str, String str2, String str3) {
        this.f31305f = str;
        this.f31306g = str2;
        this.f31307h = str3;
    }
}
