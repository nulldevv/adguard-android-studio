package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import p380j9.Validate;
import p391k9.StringUtil2;
import p402l9.Attributes2;
import p402l9.CDataNode;
import p402l9.Comment;
import p402l9.DataNode;
import p402l9.Document2;
import p402l9.Element;
import p402l9.FormElement;
import p402l9.Node3;
import p402l9.TextNode2;

/* JADX INFO: renamed from: org.jsoup.parser.b, reason: use source file name */
/* JADX INFO: compiled from: HtmlTreeBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class HtmlTreeBuilder extends TreeBuilder {

    /* JADX INFO: renamed from: k */
    public HtmlTreeBuilderState f38893k;

    /* JADX INFO: renamed from: l */
    public HtmlTreeBuilderState f38894l;

    /* JADX INFO: renamed from: m */
    public boolean f38895m;

    /* JADX INFO: renamed from: n */
    public Element f38896n;

    /* JADX INFO: renamed from: o */
    public FormElement f38897o;

    /* JADX INFO: renamed from: p */
    public Element f38898p;

    /* JADX INFO: renamed from: q */
    public ArrayList<Element> f38899q;

    /* JADX INFO: renamed from: r */
    public List<String> f38900r;

    /* JADX INFO: renamed from: s */
    public Token2.g f38901s;

    /* JADX INFO: renamed from: t */
    public boolean f38902t;

    /* JADX INFO: renamed from: u */
    public boolean f38903u;

    /* JADX INFO: renamed from: v */
    public boolean f38904v;

    /* JADX INFO: renamed from: w */
    public String[] f38905w = {null};

    /* JADX INFO: renamed from: x */
    public static final String[] f38890x = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};

    /* JADX INFO: renamed from: y */
    public static final String[] f38891y = {"ol", "ul"};

    /* JADX INFO: renamed from: z */
    public static final String[] f38892z = {"button"};

    /* JADX INFO: renamed from: A */
    public static final String[] f38886A = {"html", "table"};

    /* JADX INFO: renamed from: B */
    public static final String[] f38887B = {"optgroup", "option"};

    /* JADX INFO: renamed from: C */
    public static final String[] f38888C = {"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};

    /* JADX INFO: renamed from: D */
    public static final String[] f38889D = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", TypedValues.Attributes.S_FRAME, "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};

    /* JADX INFO: renamed from: A */
    public Element m36906A() {
        return this.f38896n;
    }

    /* JADX INFO: renamed from: A0 */
    public void m36907A0(Element element) {
        this.f38896n = element;
    }

    /* JADX INFO: renamed from: B */
    public List<String> m36908B() {
        return this.f38900r;
    }

    /* JADX INFO: renamed from: B0 */
    public HtmlTreeBuilderState m36909B0() {
        return this.f38893k;
    }

    /* JADX INFO: renamed from: C */
    public ArrayList<Element> m36910C() {
        return this.f39016e;
    }

    /* JADX INFO: renamed from: C0 */
    public void m36911C0(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f38893k = htmlTreeBuilderState;
    }

    /* JADX INFO: renamed from: D */
    public boolean m36912D(String str) {
        return m36915G(str, f38892z);
    }

    /* JADX INFO: renamed from: E */
    public boolean m36913E(String str) {
        return m36915G(str, f38891y);
    }

    /* JADX INFO: renamed from: F */
    public boolean m36914F(String str) {
        return m36915G(str, null);
    }

    /* JADX INFO: renamed from: G */
    public boolean m36915G(String str, String[] strArr) {
        return m36918J(str, f38890x, strArr);
    }

    /* JADX INFO: renamed from: H */
    public boolean m36916H(String[] strArr) {
        return m36919K(strArr, f38890x, null);
    }

    /* JADX INFO: renamed from: I */
    public boolean m36917I(String str) {
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            String strM34784v0 = this.f39016e.get(size).m34784v0();
            if (strM34784v0.equals(str)) {
                return true;
            }
            if (!StringUtil2.m34194d(strM34784v0, f38887B)) {
                return false;
            }
        }
        Validate.m33211a("Should not be reachable");
        return false;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m36918J(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.f38905w;
        strArr3[0] = str;
        return m36919K(strArr3, strArr, strArr2);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m36919K(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.f39016e.size();
        int i10 = size - 1;
        int i11 = i10 > 100 ? size - 101 : 0;
        while (i10 >= i11) {
            String strM34784v0 = this.f39016e.get(i10).m34784v0();
            if (StringUtil2.m34194d(strM34784v0, strArr)) {
                return true;
            }
            if (StringUtil2.m34194d(strM34784v0, strArr2)) {
                return false;
            }
            if (strArr3 != null && StringUtil2.m34194d(strM34784v0, strArr3)) {
                return false;
            }
            i10--;
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    public boolean m36920L(String str) {
        return m36918J(str, f38886A, null);
    }

    /* JADX INFO: renamed from: M */
    public Element m36921M(Token2.h hVar) {
        Attributes2 attributes2 = hVar.f38990j;
        if (attributes2 != null && !attributes2.isEmpty() && hVar.f38990j.m34679m(this.f39019h) > 0) {
            m37095c("Duplicate attribute");
        }
        if (!hVar.m37052z()) {
            Element element = new Element(Tag.m36996o(hVar.m37037A(), this.f39019h), null, this.f39019h.m36984b(hVar.f38990j));
            m36922N(element);
            return element;
        }
        Element elementM36925Q = m36925Q(hVar);
        this.f39016e.add(elementM36925Q);
        this.f39014c.m37093v(TokeniserState.Data);
        this.f39014c.m37083l(this.f38901s.mo37022m().m37038B(elementM36925Q.m34753I0()));
        return elementM36925Q;
    }

    /* JADX INFO: renamed from: N */
    public void m36922N(Element element) {
        m36929U(element);
        this.f39016e.add(element);
    }

    /* JADX INFO: renamed from: O */
    public void m36923O(Token2.c cVar) {
        Node3 dataNode;
        Element elementM37094a = m37094a();
        if (elementM37094a == null) {
            elementM37094a = this.f39015d;
        }
        String strM34784v0 = elementM37094a.m34784v0();
        String strM37025q = cVar.m37025q();
        if (cVar.m37015f()) {
            dataNode = new CDataNode(strM37025q);
        } else {
            dataNode = (strM34784v0.equals("script") || strM34784v0.equals("style")) ? new DataNode(strM37025q) : new TextNode2(strM37025q);
        }
        elementM37094a.m34757T(dataNode);
    }

    /* JADX INFO: renamed from: P */
    public void m36924P(Token2.d dVar) {
        m36929U(new Comment(dVar.m37029s()));
    }

    /* JADX INFO: renamed from: Q */
    public Element m36925Q(Token2.h hVar) {
        Tag tagM36996o = Tag.m36996o(hVar.m37037A(), this.f39019h);
        Element element = new Element(tagM36996o, null, this.f39019h.m36984b(hVar.f38990j));
        m36929U(element);
        if (hVar.m37052z()) {
            if (!tagM36996o.m37004h()) {
                tagM36996o.m37008m();
            } else if (!tagM36996o.m37001e()) {
                this.f39014c.m37089r("Tag cannot be self closing; not a void tag");
            }
        }
        return element;
    }

    /* JADX INFO: renamed from: R */
    public FormElement m36926R(Token2.h hVar, boolean z9) {
        FormElement formElement = new FormElement(Tag.m36996o(hVar.m37037A(), this.f39019h), null, this.f39019h.m36984b(hVar.f38990j));
        m36978y0(formElement);
        m36929U(formElement);
        if (z9) {
            this.f39016e.add(formElement);
        }
        return formElement;
    }

    /* JADX INFO: renamed from: S */
    public void m36927S(Node3 node3) {
        Element elementM36949k;
        Element elementM36979z = m36979z("table");
        boolean z9 = false;
        if (elementM36979z == null) {
            elementM36949k = this.f39016e.get(0);
        } else if (elementM36979z.mo34746B() != null) {
            elementM36949k = elementM36979z.mo34746B();
            z9 = true;
        } else {
            elementM36949k = m36949k(elementM36979z);
        }
        if (!z9) {
            elementM36949k.m34757T(node3);
        } else {
            Validate.m33220j(elementM36979z);
            elementM36979z.m34760Z(node3);
        }
    }

    /* JADX INFO: renamed from: T */
    public void m36928T() {
        this.f38899q.add(null);
    }

    /* JADX INFO: renamed from: U */
    public final void m36929U(Node3 node3) {
        FormElement formElement;
        if (this.f39016e.isEmpty()) {
            this.f39015d.m34757T(node3);
        } else if (m36933Y()) {
            m36927S(node3);
        } else {
            m37094a().m34757T(node3);
        }
        if (node3 instanceof Element) {
            Element element = (Element) node3;
            if (!element.m34752H0().m37002f() || (formElement = this.f38897o) == null) {
                return;
            }
            formElement.m34800L0(element);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m36930V(Element element, Element element2) {
        int iLastIndexOf = this.f39016e.lastIndexOf(element);
        Validate.m33214d(iLastIndexOf != -1);
        this.f39016e.add(iLastIndexOf + 1, element2);
    }

    /* JADX INFO: renamed from: W */
    public Element m36931W(String str) {
        Element element = new Element(Tag.m36996o(str, this.f39019h), null);
        m36922N(element);
        return element;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m36932X(ArrayList<Element> arrayList, Element element) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == element) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m36933Y() {
        return this.f38903u;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m36934Z() {
        return this.f38904v;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m36935a0(Element element) {
        return m36932X(this.f38899q, element);
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: b */
    public ParseSettings mo36936b() {
        return ParseSettings.f38948c;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m36937b0(Element element, Element element2) {
        return element.m34784v0().equals(element2.m34784v0()) && element.mo34764e().equals(element2.mo34764e());
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m36938c0(Element element) {
        return StringUtil2.m34194d(element.m34784v0(), f38889D);
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: d */
    public void mo36939d(Reader reader, String str, C9907g c9907g) {
        super.mo36939d(reader, str, c9907g);
        this.f38893k = HtmlTreeBuilderState.Initial;
        this.f38894l = null;
        this.f38895m = false;
        this.f38896n = null;
        this.f38897o = null;
        this.f38898p = null;
        this.f38899q = new ArrayList<>();
        this.f38900r = new ArrayList();
        this.f38901s = new Token2.g();
        this.f38902t = true;
        this.f38903u = false;
        this.f38904v = false;
    }

    /* JADX INFO: renamed from: d0 */
    public Element m36940d0() {
        if (this.f38899q.size() <= 0) {
            return null;
        }
        ArrayList<Element> arrayList = this.f38899q;
        return arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: e0 */
    public void m36941e0() {
        this.f38894l = this.f38893k;
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: f */
    public boolean mo36942f(Token2 token2) {
        this.f39018g = token2;
        return this.f38893k.process(token2, this);
    }

    /* JADX INFO: renamed from: f0 */
    public void m36943f0(Element element) {
        if (this.f38895m) {
            return;
        }
        String strMo34700a = element.mo34700a("href");
        if (strMo34700a.length() != 0) {
            this.f39017f = strMo34700a;
            this.f38895m = true;
            this.f39015d.m34813L(strMo34700a);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m36944g0() {
        this.f38900r = new ArrayList();
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m36945h0(Element element) {
        return m36932X(this.f39016e, element);
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo36946i(String str, Attributes2 attributes2) {
        return super.mo36946i(str, attributes2);
    }

    /* JADX INFO: renamed from: i0 */
    public HtmlTreeBuilderState m36947i0() {
        return this.f38894l;
    }

    /* JADX INFO: renamed from: j0 */
    public Element m36948j0() {
        return this.f39016e.remove(this.f39016e.size() - 1);
    }

    /* JADX INFO: renamed from: k */
    public Element m36949k(Element element) {
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            if (this.f39016e.get(size) == element) {
                return this.f39016e.get(size - 1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public void m36950k0(String str) {
        for (int size = this.f39016e.size() - 1; size >= 0 && !this.f39016e.get(size).m34784v0().equals(str); size--) {
            this.f39016e.remove(size);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m36951l() {
        while (!this.f38899q.isEmpty() && m36968t0() != null) {
        }
    }

    /* JADX INFO: renamed from: l0 */
    public Element m36952l0(String str) {
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            Element element = this.f39016e.get(size);
            this.f39016e.remove(size);
            if (element.m34784v0().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m36953m(String... strArr) {
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            Element element = this.f39016e.get(size);
            if (StringUtil2.m34193c(element.m34784v0(), strArr) || element.m34784v0().equals("html")) {
                return;
            }
            this.f39016e.remove(size);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m36954m0(String... strArr) {
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            Element element = this.f39016e.get(size);
            this.f39016e.remove(size);
            if (StringUtil2.m34194d(element.m34784v0(), strArr)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m36955n() {
        m36953m("tbody", "tfoot", "thead", "template");
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m36956n0(Token2 token2, HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f39018g = token2;
        return htmlTreeBuilderState.process(token2, this);
    }

    /* JADX INFO: renamed from: o */
    public void m36957o() {
        m36953m("table");
    }

    /* JADX INFO: renamed from: o0 */
    public void m36958o0(Element element) {
        this.f39016e.add(element);
    }

    /* JADX INFO: renamed from: p */
    public void m36959p() {
        m36953m("tr", "template");
    }

    /* JADX INFO: renamed from: p0 */
    public void m36960p0(Element element) {
        int i10 = 0;
        for (int size = this.f38899q.size() - 1; size >= 0; size--) {
            Element element2 = this.f38899q.get(size);
            if (element2 == null) {
                break;
            }
            if (m36937b0(element, element2)) {
                i10++;
            }
            if (i10 == 3) {
                this.f38899q.remove(size);
                break;
            }
        }
        this.f38899q.add(element);
    }

    /* JADX INFO: renamed from: q */
    public void m36961q(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.f39012a.m36990a().m36982a()) {
            this.f39012a.m36990a().add(new ParseError2(this.f39013b.m36877H(), "Unexpected token [%s] when in state [%s]", this.f39018g.m37023o(), htmlTreeBuilderState));
        }
    }

    /* JADX INFO: renamed from: q0 */
    public void m36962q0() {
        Element elementM36940d0 = m36940d0();
        if (elementM36940d0 == null || m36945h0(elementM36940d0)) {
            return;
        }
        boolean z9 = true;
        int size = this.f38899q.size() - 1;
        int i10 = size;
        while (i10 != 0) {
            i10--;
            elementM36940d0 = this.f38899q.get(i10);
            if (elementM36940d0 == null || m36945h0(elementM36940d0)) {
                z9 = false;
                break;
            }
        }
        while (true) {
            if (!z9) {
                i10++;
                elementM36940d0 = this.f38899q.get(i10);
            }
            Validate.m33220j(elementM36940d0);
            Element elementM36931W = m36931W(elementM36940d0.m34784v0());
            elementM36931W.mo34764e().m34675e(elementM36940d0.mo34764e());
            this.f38899q.set(i10, elementM36931W);
            if (i10 == size) {
                return;
            } else {
                z9 = false;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m36963r(boolean z9) {
        this.f38902t = z9;
    }

    /* JADX INFO: renamed from: r0 */
    public void m36964r0(Element element) {
        for (int size = this.f38899q.size() - 1; size >= 0; size--) {
            if (this.f38899q.get(size) == element) {
                this.f38899q.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m36965s() {
        return this.f38902t;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m36966s0(Element element) {
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            if (this.f39016e.get(size) == element) {
                this.f39016e.remove(size);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public void m36967t() {
        m36969u(null);
    }

    /* JADX INFO: renamed from: t0 */
    public Element m36968t0() {
        int size = this.f38899q.size();
        if (size > 0) {
            return this.f38899q.remove(size - 1);
        }
        return null;
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f39018g + ", state=" + this.f38893k + ", currentElement=" + m37094a() + CoreConstants.CURLY_RIGHT;
    }

    /* JADX INFO: renamed from: u */
    public void m36969u(String str) {
        while (str != null && !m37094a().m34784v0().equals(str) && StringUtil2.m34194d(m37094a().m34784v0(), f38888C)) {
            m36948j0();
        }
    }

    /* JADX INFO: renamed from: u0 */
    public void m36970u0(Element element, Element element2) {
        m36972v0(this.f38899q, element, element2);
    }

    /* JADX INFO: renamed from: v */
    public Element m36971v(String str) {
        for (int size = this.f38899q.size() - 1; size >= 0; size--) {
            Element element = this.f38899q.get(size);
            if (element == null) {
                return null;
            }
            if (element.m34784v0().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m36972v0(ArrayList<Element> arrayList, Element element, Element element2) {
        int iLastIndexOf = arrayList.lastIndexOf(element);
        Validate.m33214d(iLastIndexOf != -1);
        arrayList.set(iLastIndexOf, element2);
    }

    /* JADX INFO: renamed from: w */
    public String m36973w() {
        return this.f39017f;
    }

    /* JADX INFO: renamed from: w0 */
    public void m36974w0(Element element, Element element2) {
        m36972v0(this.f39016e, element, element2);
    }

    /* JADX INFO: renamed from: x */
    public Document2 m36975x() {
        return this.f39015d;
    }

    /* JADX INFO: renamed from: x0 */
    public void m36976x0() {
        boolean z9 = false;
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            Element element = this.f39016e.get(size);
            if (size == 0) {
                element = this.f38898p;
                z9 = true;
            }
            String strM34784v0 = element.m34784v0();
            if ("select".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InSelect);
                return;
            }
            if ("td".equals(strM34784v0) || ("th".equals(strM34784v0) && !z9)) {
                m36911C0(HtmlTreeBuilderState.InCell);
                return;
            }
            if ("tr".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InRow);
                return;
            }
            if ("tbody".equals(strM34784v0) || "thead".equals(strM34784v0) || "tfoot".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InTableBody);
                return;
            }
            if ("caption".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InCaption);
                return;
            }
            if ("colgroup".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InColumnGroup);
                return;
            }
            if ("table".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InTable);
                return;
            }
            if ("head".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InBody);
                return;
            }
            if ("body".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InBody);
                return;
            }
            if ("frameset".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.InFrameset);
                return;
            } else if ("html".equals(strM34784v0)) {
                m36911C0(HtmlTreeBuilderState.BeforeHead);
                return;
            } else {
                if (z9) {
                    m36911C0(HtmlTreeBuilderState.InBody);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public FormElement m36977y() {
        return this.f38897o;
    }

    /* JADX INFO: renamed from: y0 */
    public void m36978y0(FormElement formElement) {
        this.f38897o = formElement;
    }

    /* JADX INFO: renamed from: z */
    public Element m36979z(String str) {
        for (int size = this.f39016e.size() - 1; size >= 0; size--) {
            Element element = this.f39016e.get(size);
            if (element.m34784v0().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public void m36980z0(boolean z9) {
        this.f38903u = z9;
    }
}
