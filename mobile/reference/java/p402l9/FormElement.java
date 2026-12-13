package p402l9;

import org.jsoup.parser.Tag;
import p413m9.Elements;

/* JADX INFO: renamed from: l9.k, reason: use source file name */
/* JADX INFO: compiled from: FormElement.java */
/* JADX INFO: loaded from: classes3.dex */
public class FormElement extends Element {

    /* JADX INFO: renamed from: q */
    public final Elements f37152q;

    public FormElement(Tag tag, String str, Attributes2 attributes2) {
        super(tag, str, attributes2);
        this.f37152q = new Elements();
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: G */
    public void mo34799G(Node3 node3) {
        super.mo34799G(node3);
        this.f37152q.remove(node3);
    }

    /* JADX INFO: renamed from: L0 */
    public FormElement m34800L0(Element element) {
        this.f37152q.add(element);
        return this;
    }

    @Override // p402l9.Element, p402l9.Node3
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public FormElement mo34721d0() {
        return (FormElement) super.mo34721d0();
    }
}
