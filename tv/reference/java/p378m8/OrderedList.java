package p378m8;

/* JADX INFO: renamed from: m8.s, reason: use source file name */
/* JADX INFO: compiled from: OrderedList.java */
/* JADX INFO: loaded from: classes3.dex */
public class OrderedList extends ListBlock {

    /* JADX INFO: renamed from: g */
    public int f18633g;

    /* JADX INFO: renamed from: h */
    public char f18634h;

    @Override // p378m8.Node2
    /* JADX INFO: renamed from: a */
    public void mo21686a(Visitor visitor) {
        visitor.mo4616A(this);
    }

    /* JADX INFO: renamed from: p */
    public char m21723p() {
        return this.f18634h;
    }

    /* JADX INFO: renamed from: q */
    public int m21724q() {
        return this.f18633g;
    }

    /* JADX INFO: renamed from: r */
    public void m21725r(char c9) {
        this.f18634h = c9;
    }

    /* JADX INFO: renamed from: s */
    public void m21726s(int i9) {
        this.f18633g = i9;
    }
}
