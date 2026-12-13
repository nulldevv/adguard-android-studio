package p402l9;

import ch.qos.logback.classic.spi.CallerData;
import java.io.IOException;
import org.jsoup.parser.C9907g;
import p369i9.Jsoup;

/* JADX INFO: renamed from: l9.d, reason: use source file name */
/* JADX INFO: compiled from: Comment.java */
/* JADX INFO: loaded from: classes3.dex */
public class Comment extends LeafNode {
    public Comment(String str) {
        this.f37154j = str;
    }

    /* JADX INFO: renamed from: U */
    public XmlDeclaration m34696U() {
        String strM34698W = m34698W();
        Document2 document2M29972b = Jsoup.m29972b("<" + strM34698W.substring(1, strM34698W.length() - 1) + ">", mo34702f(), C9907g.m36989f());
        if (document2M29972b.m34763c0().size() <= 0) {
            return null;
        }
        Element elementM34761a0 = document2M29972b.m34761a0(0);
        XmlDeclaration xmlDeclaration = new XmlDeclaration(NodeUtils.m34827b(document2M29972b).m36993e().m36985c(elementM34761a0.m34753I0()), strM34698W.startsWith("!"));
        xmlDeclaration.mo34764e().m34675e(elementM34761a0.mo34764e());
        return xmlDeclaration;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Comment mo34721d0() {
        return (Comment) super.mo34721d0();
    }

    /* JADX INFO: renamed from: W */
    public String m34698W() {
        return m34802R();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m34699Y() {
        String strM34698W = m34698W();
        return strM34698W.length() > 1 && (strM34698W.startsWith("!") || strM34698W.startsWith(CallerData.f14938NA));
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
        return "#comment";
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // p402l9.Node3
    /* JADX INFO: renamed from: y */
    public void mo34694y(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        if (aVar.m34732j()) {
            if (m34816P() == 0) {
                Node3 node3 = this.f37155e;
                if ((node3 instanceof Element) && ((Element) node3).m34752H0().m36998b()) {
                    m34823s(appendable, i10, aVar);
                } else if (aVar.m34730h()) {
                    m34823s(appendable, i10, aVar);
                }
            } else if (aVar.m34730h()) {
                m34823s(appendable, i10, aVar);
            }
        }
        appendable.append("<!--").append(m34698W()).append("-->");
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: z */
    public void mo34695z(Appendable appendable, int i10, Document2.a aVar) {
    }
}
