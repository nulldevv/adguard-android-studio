package p402l9;

import java.io.IOException;

/* JADX INFO: renamed from: l9.e, reason: use source file name */
/* JADX INFO: compiled from: DataNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class DataNode extends LeafNode {
    public DataNode(String str) {
        this.f37154j = str;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public DataNode mo34721d0() {
        return (DataNode) super.mo34721d0();
    }

    /* JADX INFO: renamed from: V */
    public String m34707V() {
        return m34802R();
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ String mo34700a(String str) {
        return super.mo34700a(str);
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ String mo34701c(String str) {
        return super.mo34701c(str);
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ String mo34702f() {
        return super.mo34702f();
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ int mo34703i() {
        return super.mo34703i();
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ Node3 mo34704n() {
        return super.mo34704n();
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo34705p(String str) {
        return super.mo34705p(str);
    }

    @Override // p402l9.Node3
    public String toString() {
        return mo34722w();
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: u */
    public String mo34693u() {
        return "#data";
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: y */
    public void mo34694y(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        appendable.append(m34707V());
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: z */
    public void mo34695z(Appendable appendable, int i10, Document2.a aVar) {
    }
}
