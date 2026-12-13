package p402l9;

import ch.qos.logback.classic.spi.CallerData;
import java.io.IOException;
import p380j9.Validate;

/* JADX INFO: renamed from: l9.q, reason: use source file name */
/* JADX INFO: compiled from: XmlDeclaration.java */
/* JADX INFO: loaded from: classes3.dex */
public class XmlDeclaration extends LeafNode {

    /* JADX INFO: renamed from: l */
    public final boolean f37159l;

    public XmlDeclaration(String str, boolean z9) {
        Validate.m33220j(str);
        this.f37154j = str;
        this.f37159l = z9;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public XmlDeclaration mo34721d0() {
        return (XmlDeclaration) super.mo34721d0();
    }

    /* JADX INFO: renamed from: V */
    public final void m34832V(Appendable appendable, Document2.a aVar) throws IOException {
        for (Attribute2 attribute2 : mo34764e()) {
            if (!attribute2.getKey().equals(mo34693u())) {
                appendable.append(' ');
                attribute2.m34661e(appendable, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public String m34833W() {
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
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Node3 mo34738d(String str, String str2) {
        return super.mo34738d(str, str2);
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
        return "#declaration";
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: y */
    public void mo34694y(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        Appendable appendableAppend = appendable.append("<");
        boolean z9 = this.f37159l;
        String str = CallerData.f14938NA;
        appendableAppend.append(z9 ? "!" : CallerData.f14938NA).append(m34802R());
        m34832V(appendable, aVar);
        if (this.f37159l) {
            str = "!";
        }
        appendable.append(str).append(">");
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: z */
    public void mo34695z(Appendable appendable, int i10, Document2.a aVar) {
    }
}
