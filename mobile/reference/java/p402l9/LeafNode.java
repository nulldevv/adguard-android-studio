package p402l9;

import java.util.Collections;
import java.util.List;
import p380j9.Validate;

/* JADX INFO: renamed from: l9.l, reason: use source file name */
/* JADX INFO: compiled from: LeafNode.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LeafNode extends Node3 {

    /* JADX INFO: renamed from: k */
    public static final List<Node3> f37153k = Collections.emptyList();

    /* JADX INFO: renamed from: j */
    public Object f37154j;

    /* JADX INFO: renamed from: R */
    public String m34802R() {
        return mo34701c(mo34693u());
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public LeafNode mo34771l(Node3 node3) {
        LeafNode leafNode = (LeafNode) super.mo34771l(node3);
        if (mo34778q()) {
            leafNode.f37154j = ((Attributes2) this.f37154j).clone();
        }
        return leafNode;
    }

    /* JADX INFO: renamed from: T */
    public final void m34804T() {
        if (mo34778q()) {
            return;
        }
        Object obj = this.f37154j;
        Attributes2 attributes2 = new Attributes2();
        this.f37154j = attributes2;
        if (obj != null) {
            attributes2.m34670B(mo34693u(), (String) obj);
        }
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: a */
    public String mo34700a(String str) {
        m34804T();
        return super.mo34700a(str);
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: c */
    public String mo34701c(String str) {
        Validate.m33220j(str);
        if (mo34778q()) {
            return super.mo34701c(str);
        }
        return str.equals(mo34693u()) ? (String) this.f37154j : "";
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: d */
    public Node3 mo34738d(String str, String str2) {
        if (mo34778q() || !str.equals(mo34693u())) {
            m34804T();
            super.mo34738d(str, str2);
        } else {
            this.f37154j = str2;
        }
        return this;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: e */
    public final Attributes2 mo34764e() {
        m34804T();
        return (Attributes2) this.f37154j;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: f */
    public String mo34702f() {
        return m34822r() ? mo34746B().mo34702f() : "";
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: i */
    public int mo34703i() {
        return 0;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: o */
    public List<Node3> mo34776o() {
        return f37153k;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: p */
    public boolean mo34705p(String str) {
        m34804T();
        return super.mo34705p(str);
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: q */
    public final boolean mo34778q() {
        return this.f37154j instanceof Attributes2;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: n */
    public Node3 mo34704n() {
        return this;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: m */
    public void mo34773m(String str) {
    }
}
