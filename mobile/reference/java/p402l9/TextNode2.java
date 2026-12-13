package p402l9;

import java.io.IOException;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: l9.p, reason: use source file name */
/* JADX INFO: compiled from: TextNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class TextNode2 extends LeafNode {
    public TextNode2(String str) {
        this.f37154j = str;
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m34828Y(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public TextNode2 mo34721d0() {
        return (TextNode2) super.mo34721d0();
    }

    /* JADX INFO: renamed from: V */
    public String m34829V() {
        return m34802R();
    }

    /* JADX INFO: renamed from: W */
    public boolean m34830W() {
        return StringUtil2.m34196f(m34802R());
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
        return "#text";
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    @Override // p402l9.Node3
    /* JADX INFO: renamed from: y */
    public void mo34694y(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        boolean zM34732j = aVar.m34732j();
        if (zM34732j) {
            if (m34816P() == 0) {
                Node3 node3 = this.f37155e;
                if ((node3 instanceof Element) && ((Element) node3).m34752H0().m36998b() && !m34830W()) {
                    m34823s(appendable, i10, aVar);
                } else if (aVar.m34730h() && m34817Q().size() > 0 && !m34830W()) {
                    m34823s(appendable, i10, aVar);
                }
            } else if (aVar.m34730h()) {
                m34823s(appendable, i10, aVar);
            }
        }
        Entities.m34795e(appendable, m34802R(), aVar, false, zM34732j && !Element.m34739A0(this.f37155e), zM34732j && (this.f37155e instanceof Document2));
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: z */
    public void mo34695z(Appendable appendable, int i10, Document2.a aVar) {
    }
}
