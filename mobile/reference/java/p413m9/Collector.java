package p413m9;

import p402l9.Element;
import p402l9.Node3;

/* JADX INFO: renamed from: m9.a, reason: use source file name */
/* JADX INFO: compiled from: Collector.java */
/* JADX INFO: loaded from: classes3.dex */
public class Collector {

    /* JADX INFO: renamed from: m9.a$b */
    /* JADX INFO: compiled from: Collector.java */
    public static class b implements NodeFilter {

        /* JADX INFO: renamed from: a */
        public final Element f37478a;

        /* JADX INFO: renamed from: b */
        public Element f37479b = null;

        /* JADX INFO: renamed from: c */
        public final Evaluator f37480c;

        public b(Element element, Evaluator evaluator) {
            this.f37478a = element;
            this.f37480c = evaluator;
        }

        @Override // p413m9.NodeFilter
        /* JADX INFO: renamed from: a */
        public NodeFilter.a mo35282a(Node3 node3, int i10) {
            return NodeFilter.a.CONTINUE;
        }

        @Override // p413m9.NodeFilter
        /* JADX INFO: renamed from: b */
        public NodeFilter.a mo35283b(Node3 node3, int i10) {
            if (node3 instanceof Element) {
                Element element = (Element) node3;
                if (this.f37480c.mo35287a(this.f37478a, element)) {
                    this.f37479b = element;
                    return NodeFilter.a.STOP;
                }
            }
            return NodeFilter.a.CONTINUE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Elements m35279a(Evaluator evaluator, Element element) {
        Elements elements = new Elements();
        NodeTraversor.m35296b(new a(element, elements, evaluator), element);
        return elements;
    }

    /* JADX INFO: renamed from: b */
    public static Element m35280b(Evaluator evaluator, Element element) {
        b bVar = new b(element, evaluator);
        NodeTraversor.m35295a(bVar, element);
        return bVar.f37479b;
    }

    /* JADX INFO: renamed from: m9.a$a */
    /* JADX INFO: compiled from: Collector.java */
    public static class a implements NodeVisitor {

        /* JADX INFO: renamed from: a */
        public final Element f37475a;

        /* JADX INFO: renamed from: b */
        public final Elements f37476b;

        /* JADX INFO: renamed from: c */
        public final Evaluator f37477c;

        public a(Element element, Elements elements, Evaluator evaluator) {
            this.f37475a = element;
            this.f37476b = elements;
            this.f37477c = evaluator;
        }

        @Override // p413m9.NodeVisitor
        /* JADX INFO: renamed from: b */
        public void mo34790b(Node3 node3, int i10) {
            if (node3 instanceof Element) {
                Element element = (Element) node3;
                if (this.f37477c.mo35287a(this.f37475a, element)) {
                    this.f37476b.add(element);
                }
            }
        }

        @Override // p413m9.NodeVisitor
        /* JADX INFO: renamed from: a */
        public void mo34789a(Node3 node3, int i10) {
        }
    }
}
