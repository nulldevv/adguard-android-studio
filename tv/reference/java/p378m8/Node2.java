package p378m8;

/* JADX INFO: renamed from: m8.r, reason: use source file name */
/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Node2 {

    /* JADX INFO: renamed from: a */
    public Node2 f18628a = null;

    /* JADX INFO: renamed from: b */
    public Node2 f18629b = null;

    /* JADX INFO: renamed from: c */
    public Node2 f18630c = null;

    /* JADX INFO: renamed from: d */
    public Node2 f18631d = null;

    /* JADX INFO: renamed from: e */
    public Node2 f18632e = null;

    /* JADX INFO: renamed from: a */
    public abstract void mo21686a(Visitor visitor);

    /* JADX INFO: renamed from: b */
    public void m21715b(Node2 node2) {
        node2.m21722l();
        node2.mo21684j(this);
        Node2 node3 = this.f18630c;
        if (node3 == null) {
            this.f18629b = node2;
            this.f18630c = node2;
        } else {
            node3.f18632e = node2;
            node2.f18631d = node3;
            this.f18630c = node2;
        }
    }

    /* JADX INFO: renamed from: c */
    public Node2 m21716c() {
        return this.f18629b;
    }

    /* JADX INFO: renamed from: d */
    public Node2 m21717d() {
        return this.f18630c;
    }

    /* JADX INFO: renamed from: e */
    public Node2 m21718e() {
        return this.f18632e;
    }

    /* JADX INFO: renamed from: f */
    public Node2 mo21683f() {
        return this.f18628a;
    }

    /* JADX INFO: renamed from: g */
    public Node2 m21719g() {
        return this.f18631d;
    }

    /* JADX INFO: renamed from: h */
    public void m21720h(Node2 node2) {
        node2.m21722l();
        Node2 node3 = this.f18632e;
        node2.f18632e = node3;
        if (node3 != null) {
            node3.f18631d = node2;
        }
        node2.f18631d = this;
        this.f18632e = node2;
        Node2 node4 = this.f18628a;
        node2.f18628a = node4;
        if (node2.f18632e == null) {
            node4.f18630c = node2;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m21721i(Node2 node2) {
        node2.m21722l();
        Node2 node3 = this.f18631d;
        node2.f18631d = node3;
        if (node3 != null) {
            node3.f18632e = node2;
        }
        node2.f18632e = this;
        this.f18631d = node2;
        Node2 node4 = this.f18628a;
        node2.f18628a = node4;
        if (node2.f18631d == null) {
            node4.f18629b = node2;
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo21684j(Node2 node2) {
        this.f18628a = node2;
    }

    /* JADX INFO: renamed from: k */
    public String mo21705k() {
        return "";
    }

    /* JADX INFO: renamed from: l */
    public void m21722l() {
        Node2 node2 = this.f18631d;
        if (node2 != null) {
            node2.f18632e = this.f18632e;
        } else {
            Node2 node3 = this.f18628a;
            if (node3 != null) {
                node3.f18629b = this.f18632e;
            }
        }
        Node2 node4 = this.f18632e;
        if (node4 != null) {
            node4.f18631d = node2;
        } else {
            Node2 node5 = this.f18628a;
            if (node5 != null) {
                node5.f18630c = node2;
            }
        }
        this.f18628a = null;
        this.f18632e = null;
        this.f18631d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + mo21705k() + "}";
    }
}
