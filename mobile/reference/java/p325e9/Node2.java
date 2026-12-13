package p325e9;

/* JADX INFO: renamed from: e9.r, reason: use source file name */
/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Node2 {

    /* JADX INFO: renamed from: a */
    public Node2 f31309a = null;

    /* JADX INFO: renamed from: b */
    public Node2 f31310b = null;

    /* JADX INFO: renamed from: c */
    public Node2 f31311c = null;

    /* JADX INFO: renamed from: d */
    public Node2 f31312d = null;

    /* JADX INFO: renamed from: e */
    public Node2 f31313e = null;

    /* JADX INFO: renamed from: a */
    public abstract void mo27742a(Visitor visitor);

    /* JADX INFO: renamed from: b */
    public void m27771b(Node2 node2) {
        node2.m27778l();
        node2.mo27740j(this);
        Node2 node3 = this.f31311c;
        if (node3 == null) {
            this.f31310b = node2;
            this.f31311c = node2;
        } else {
            node3.f31313e = node2;
            node2.f31312d = node3;
            this.f31311c = node2;
        }
    }

    /* JADX INFO: renamed from: c */
    public Node2 m27772c() {
        return this.f31310b;
    }

    /* JADX INFO: renamed from: d */
    public Node2 m27773d() {
        return this.f31311c;
    }

    /* JADX INFO: renamed from: e */
    public Node2 m27774e() {
        return this.f31313e;
    }

    /* JADX INFO: renamed from: f */
    public Node2 mo27739f() {
        return this.f31309a;
    }

    /* JADX INFO: renamed from: g */
    public Node2 m27775g() {
        return this.f31312d;
    }

    /* JADX INFO: renamed from: h */
    public void m27776h(Node2 node2) {
        node2.m27778l();
        Node2 node3 = this.f31313e;
        node2.f31313e = node3;
        if (node3 != null) {
            node3.f31312d = node2;
        }
        node2.f31312d = this;
        this.f31313e = node2;
        Node2 node4 = this.f31309a;
        node2.f31309a = node4;
        if (node2.f31313e == null) {
            node4.f31311c = node2;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m27777i(Node2 node2) {
        node2.m27778l();
        Node2 node3 = this.f31312d;
        node2.f31312d = node3;
        if (node3 != null) {
            node3.f31313e = node2;
        }
        node2.f31313e = this;
        this.f31312d = node2;
        Node2 node4 = this.f31309a;
        node2.f31309a = node4;
        if (node2.f31312d == null) {
            node4.f31310b = node2;
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo27740j(Node2 node2) {
        this.f31309a = node2;
    }

    /* JADX INFO: renamed from: k */
    public String mo27761k() {
        return "";
    }

    /* JADX INFO: renamed from: l */
    public void m27778l() {
        Node2 node2 = this.f31312d;
        if (node2 != null) {
            node2.f31313e = this.f31313e;
        } else {
            Node2 node3 = this.f31309a;
            if (node3 != null) {
                node3.f31310b = this.f31313e;
            }
        }
        Node2 node4 = this.f31313e;
        if (node4 != null) {
            node4.f31312d = node2;
        } else {
            Node2 node5 = this.f31309a;
            if (node5 != null) {
                node5.f31311c = node2;
            }
        }
        this.f31309a = null;
        this.f31313e = null;
        this.f31312d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + mo27761k() + "}";
    }
}
