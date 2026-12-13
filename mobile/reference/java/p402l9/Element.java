package p402l9;

import ch.qos.logback.core.joran.action.Action;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.jsoup.parser.Tag;
import p380j9.ChangeNotifyingArrayList;
import p380j9.Validate;
import p391k9.Normalizer;
import p391k9.StringUtil2;
import p413m9.Collector;
import p413m9.Elements;
import p413m9.Evaluator;
import p413m9.NodeTraversor;
import p413m9.NodeVisitor;
import p413m9.Selector;

/* JADX INFO: renamed from: l9.h, reason: use source file name */
/* JADX INFO: compiled from: Element.java */
/* JADX INFO: loaded from: classes3.dex */
public class Element extends Node3 {

    /* JADX INFO: renamed from: n */
    public static final List<Node3> f37135n = Collections.emptyList();

    /* JADX INFO: renamed from: o */
    public static final Pattern f37136o = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: p */
    public static final String f37137p = Attributes2.m34668y("baseUri");

    /* JADX INFO: renamed from: j */
    public Tag f37138j;

    /* JADX INFO: renamed from: k */
    public WeakReference<List<Element>> f37139k;

    /* JADX INFO: renamed from: l */
    public List<Node3> f37140l;

    /* JADX INFO: renamed from: m */
    public Attributes2 f37141m;

    /* JADX INFO: renamed from: l9.h$a */
    /* JADX INFO: compiled from: Element.java */
    public class a implements NodeVisitor {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ StringBuilder f37142a;

        public a(StringBuilder sb) {
            this.f37142a = sb;
        }

        @Override // p413m9.NodeVisitor
        /* JADX INFO: renamed from: a */
        public void mo34789a(Node3 node3, int i10) {
            if ((node3 instanceof Element) && ((Element) node3).m34780s0() && (node3.m34824t() instanceof TextNode2) && !TextNode2.m34828Y(this.f37142a)) {
                this.f37142a.append(' ');
            }
        }

        @Override // p413m9.NodeVisitor
        /* JADX INFO: renamed from: b */
        public void mo34790b(Node3 node3, int i10) {
            if (node3 instanceof TextNode2) {
                Element.m34743V(this.f37142a, (TextNode2) node3);
            } else if (node3 instanceof Element) {
                Element element = (Element) node3;
                if (this.f37142a.length() > 0) {
                    if ((element.m34780s0() || element.f37138j.m36999c().equals("br")) && !TextNode2.m34828Y(this.f37142a)) {
                        this.f37142a.append(' ');
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l9.h$b */
    /* JADX INFO: compiled from: Element.java */
    public static final class b extends ChangeNotifyingArrayList<Node3> {

        /* JADX INFO: renamed from: e */
        public final Element f37144e;

        public b(Element element, int i10) {
            super(i10);
            this.f37144e = element;
        }

        @Override // p380j9.ChangeNotifyingArrayList
        /* JADX INFO: renamed from: a */
        public void mo33170a() {
            this.f37144e.mo34783v();
        }
    }

    public Element(Tag tag, String str, Attributes2 attributes2) {
        Validate.m33220j(tag);
        this.f37140l = f37135n;
        this.f37141m = attributes2;
        this.f37138j = tag;
        if (str != null) {
            m34813L(str);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m34739A0(Node3 node3) {
        if (node3 instanceof Element) {
            Element elementMo34746B = (Element) node3;
            int i10 = 0;
            while (!elementMo34746B.f37138j.m37007k()) {
                elementMo34746B = elementMo34746B.mo34746B();
                i10++;
                if (i10 >= 6 || elementMo34746B == null) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: D0 */
    public static String m34740D0(Element element, String str) {
        while (element != null) {
            if (element.mo34778q() && element.f37141m.m34682r(str)) {
                return element.f37141m.m34680o(str);
            }
            element = element.mo34746B();
        }
        return "";
    }

    /* JADX INFO: renamed from: V */
    public static void m34743V(StringBuilder sb, TextNode2 textNode2) {
        String strM34829V = textNode2.m34829V();
        if (m34739A0(textNode2.f37155e) || (textNode2 instanceof CDataNode)) {
            sb.append(strM34829V);
        } else {
            StringUtil2.m34191a(sb, strM34829V, TextNode2.m34828Y(sb));
        }
    }

    /* JADX INFO: renamed from: W */
    public static void m34744W(Element element, StringBuilder sb) {
        if (!element.f37138j.m36999c().equals("br") || TextNode2.m34828Y(sb)) {
            return;
        }
        sb.append(" ");
    }

    /* JADX INFO: renamed from: r0 */
    public static <E extends Element> int m34745r0(Element element, List<E> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10) == element) {
                return i10;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: B0 */
    public Element m34747B0() {
        List<Element> listM34762b0;
        int iM34745r0;
        if (this.f37155e != null && (iM34745r0 = m34745r0(this, (listM34762b0 = mo34746B().m34762b0()))) > 0) {
            return listM34762b0.get(iM34745r0 - 1);
        }
        return null;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public Element mo34755K() {
        return (Element) super.mo34755K();
    }

    /* JADX INFO: renamed from: E0 */
    public Elements m34749E0(String str) {
        return Selector.m35317a(str, this);
    }

    /* JADX INFO: renamed from: F0 */
    public Element m34750F0(String str) {
        return Selector.m35319c(str, this);
    }

    /* JADX INFO: renamed from: G0 */
    public Elements m34751G0() {
        if (this.f37155e == null) {
            return new Elements(0);
        }
        List<Element> listM34762b0 = mo34746B().m34762b0();
        Elements elements = new Elements(listM34762b0.size() - 1);
        for (Element element : listM34762b0) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    /* JADX INFO: renamed from: H0 */
    public Tag m34752H0() {
        return this.f37138j;
    }

    /* JADX INFO: renamed from: I0 */
    public String m34753I0() {
        return this.f37138j.m36999c();
    }

    /* JADX INFO: renamed from: J0 */
    public String m34754J0() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        NodeTraversor.m35296b(new a(sbM34192b), this);
        return StringUtil2.m34204n(sbM34192b).trim();
    }

    /* JADX INFO: renamed from: K0 */
    public List<TextNode2> m34756K0() {
        ArrayList arrayList = new ArrayList();
        for (Node3 node3 : this.f37140l) {
            if (node3 instanceof TextNode2) {
                arrayList.add((TextNode2) node3);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: T */
    public Element m34757T(Node3 node3) {
        Validate.m33220j(node3);
        m34810H(node3);
        mo34776o();
        this.f37140l.add(node3);
        node3.m34815O(this.f37140l.size() - 1);
        return this;
    }

    /* JADX INFO: renamed from: U */
    public Element m34758U(String str) {
        Element element = new Element(Tag.m36996o(str, NodeUtils.m34827b(this).m36993e()), mo34702f());
        m34757T(element);
        return element;
    }

    /* JADX INFO: renamed from: Y */
    public Element m34759Y(String str, String str2) {
        super.mo34738d(str, str2);
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public Element m34760Z(Node3 node3) {
        return (Element) super.m34819g(node3);
    }

    /* JADX INFO: renamed from: a0 */
    public Element m34761a0(int i10) {
        return m34762b0().get(i10);
    }

    /* JADX INFO: renamed from: b0 */
    public final List<Element> m34762b0() {
        List<Element> list;
        WeakReference<List<Element>> weakReference = this.f37139k;
        if (weakReference != null && (list = weakReference.get()) != null) {
            return list;
        }
        int size = this.f37140l.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            Node3 node3 = this.f37140l.get(i10);
            if (node3 instanceof Element) {
                arrayList.add((Element) node3);
            }
        }
        this.f37139k = new WeakReference<>(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    public Elements m34763c0() {
        return new Elements(m34762b0());
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public Element mo34721d0() {
        return (Element) super.mo34721d0();
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: e */
    public Attributes2 mo34764e() {
        if (!mo34778q()) {
            this.f37141m = new Attributes2();
        }
        return this.f37141m;
    }

    /* JADX INFO: renamed from: e0 */
    public String m34765e0() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        for (Node3 node3 : this.f37140l) {
            if (node3 instanceof DataNode) {
                sbM34192b.append(((DataNode) node3).m34707V());
            } else if (node3 instanceof Comment) {
                sbM34192b.append(((Comment) node3).m34698W());
            } else if (node3 instanceof Element) {
                sbM34192b.append(((Element) node3).m34765e0());
            } else if (node3 instanceof CDataNode) {
                sbM34192b.append(((CDataNode) node3).m34829V());
            }
        }
        return StringUtil2.m34204n(sbM34192b);
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: f */
    public String mo34702f() {
        return m34740D0(this, f37137p);
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public Element mo34771l(Node3 node3) {
        Element element = (Element) super.mo34771l(node3);
        Attributes2 attributes2 = this.f37141m;
        element.f37141m = attributes2 != null ? attributes2.clone() : null;
        b bVar = new b(element, this.f37140l.size());
        element.f37140l = bVar;
        bVar.addAll(this.f37140l);
        element.m34813L(mo34702f());
        return element;
    }

    /* JADX INFO: renamed from: h0 */
    public int m34767h0() {
        if (mo34746B() == null) {
            return 0;
        }
        return m34745r0(this, mo34746B().m34762b0());
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: i */
    public int mo34703i() {
        return this.f37140l.size();
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public Element mo34704n() {
        this.f37140l.clear();
        return this;
    }

    /* JADX INFO: renamed from: j0 */
    public Elements m34769j0() {
        return Collector.m35279a(new Evaluator.C11962a(), this);
    }

    /* JADX INFO: renamed from: k0 */
    public Elements m34770k0(String str, String str2) {
        return Collector.m35279a(new Evaluator.C11966e(str, str2), this);
    }

    /* JADX INFO: renamed from: l0 */
    public Elements m34772l0(String str) {
        Validate.m33218h(str);
        return Collector.m35279a(new Evaluator.J(Normalizer.m34189b(str)), this);
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: m */
    public void mo34773m(String str) {
        mo34764e().m34670B(f37137p, str);
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m34774m0(String str) {
        if (!mo34778q()) {
            return false;
        }
        String strM34681q = this.f37141m.m34681q(Action.CLASS_ATTRIBUTE);
        int length = strM34681q.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strM34681q);
            }
            boolean z9 = false;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (Character.isWhitespace(strM34681q.charAt(i11))) {
                    if (!z9) {
                        continue;
                    } else {
                        if (i11 - i10 == length2 && strM34681q.regionMatches(true, i10, str, 0, length2)) {
                            return true;
                        }
                        z9 = false;
                    }
                } else if (!z9) {
                    i10 = i11;
                    z9 = true;
                }
            }
            if (z9 && length - i10 == length2) {
                return strM34681q.regionMatches(true, i10, str, 0, length2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n0 */
    public <T extends Appendable> T m34775n0(T t10) {
        int size = this.f37140l.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37140l.get(i10).m34825x(t10);
        }
        return t10;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: o */
    public List<Node3> mo34776o() {
        if (this.f37140l == f37135n) {
            this.f37140l = new b(this, 4);
        }
        return this.f37140l;
    }

    /* JADX INFO: renamed from: o0 */
    public String m34777o0() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        m34775n0(sbM34192b);
        String strM34204n = StringUtil2.m34204n(sbM34192b);
        return NodeUtils.m34826a(this).m34732j() ? strM34204n.trim() : strM34204n;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: q */
    public boolean mo34778q() {
        return this.f37141m != null;
    }

    /* JADX INFO: renamed from: q0 */
    public String m34779q0() {
        return mo34778q() ? this.f37141m.m34681q("id") : "";
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m34780s0() {
        return this.f37138j.m37000d();
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m34781t0(Document2.a aVar) {
        return this.f37138j.m36998b() || (mo34746B() != null && mo34746B().m34752H0().m36998b()) || aVar.m34730h();
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: u */
    public String mo34693u() {
        return this.f37138j.m36999c();
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m34782u0(Document2.a aVar) {
        return (!m34752H0().m37003g() || m34752H0().m37001e() || !mo34746B().m34780s0() || m34807D() == null || aVar.m34730h()) ? false : true;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: v */
    public void mo34783v() {
        super.mo34783v();
        this.f37139k = null;
    }

    /* JADX INFO: renamed from: v0 */
    public String m34784v0() {
        return this.f37138j.m37006j();
    }

    /* JADX INFO: renamed from: w0 */
    public String m34785w0() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        m34786x0(sbM34192b);
        return StringUtil2.m34204n(sbM34192b).trim();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m34786x0(StringBuilder sb) {
        for (Node3 node3 : this.f37140l) {
            if (node3 instanceof TextNode2) {
                m34743V(sb, (TextNode2) node3);
            } else if (node3 instanceof Element) {
                m34744W((Element) node3, sb);
            }
        }
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: y */
    public void mo34694y(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        if (aVar.m34732j() && m34781t0(aVar) && !m34782u0(aVar) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            m34823s(appendable, i10, aVar);
        }
        appendable.append('<').append(m34753I0());
        Attributes2 attributes2 = this.f37141m;
        if (attributes2 != null) {
            attributes2.m34685u(appendable, aVar);
        }
        if (!this.f37140l.isEmpty() || !this.f37138j.m37005i()) {
            appendable.append('>');
        } else if (aVar.m34733k() == Document2.a.EnumC11613a.html && this.f37138j.m37001e()) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public final Element mo34746B() {
        return (Element) this.f37155e;
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: z */
    public void mo34695z(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        if (this.f37140l.isEmpty() && this.f37138j.m37005i()) {
            return;
        }
        if (aVar.m34732j() && !this.f37140l.isEmpty() && (this.f37138j.m36998b() || (aVar.m34730h() && (this.f37140l.size() > 1 || (this.f37140l.size() == 1 && !(this.f37140l.get(0) instanceof TextNode2)))))) {
            m34823s(appendable, i10, aVar);
        }
        appendable.append("</").append(m34753I0()).append('>');
    }

    /* JADX INFO: renamed from: z0 */
    public Element m34788z0(Node3 node3) {
        Validate.m33220j(node3);
        m34818b(0, node3);
        return this;
    }

    public Element(Tag tag, String str) {
        this(tag, str, null);
    }
}
