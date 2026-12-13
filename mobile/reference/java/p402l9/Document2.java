package p402l9;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.jsoup.parser.C9907g;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Tag;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: l9.f, reason: use source file name */
/* JADX INFO: compiled from: Document.java */
/* JADX INFO: loaded from: classes3.dex */
public class Document2 extends Element {

    /* JADX INFO: renamed from: q */
    public a f37122q;

    /* JADX INFO: renamed from: r */
    public C9907g f37123r;

    /* JADX INFO: renamed from: s */
    public b f37124s;

    /* JADX INFO: renamed from: t */
    public String f37125t;

    /* JADX INFO: renamed from: u */
    public boolean f37126u;

    /* JADX INFO: renamed from: l9.f$a */
    /* JADX INFO: compiled from: Document.java */
    public static class a implements Cloneable {

        /* JADX INFO: renamed from: i */
        public Charset f37128i;

        /* JADX INFO: renamed from: k */
        public Entities.b f37130k;

        /* JADX INFO: renamed from: e */
        public Entities.c f37127e = Entities.c.base;

        /* JADX INFO: renamed from: j */
        public ThreadLocal<CharsetEncoder> f37129j = new ThreadLocal<>();

        /* JADX INFO: renamed from: l */
        public boolean f37131l = true;

        /* JADX INFO: renamed from: m */
        public boolean f37132m = false;

        /* JADX INFO: renamed from: n */
        public int f37133n = 1;

        /* JADX INFO: renamed from: o */
        public EnumC11613a f37134o = EnumC11613a.html;

        /* JADX INFO: renamed from: l9.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Document.java */
        public enum EnumC11613a {
            html,
            xml
        }

        public a() {
            m34725c(Charset.forName("UTF8"));
        }

        /* JADX INFO: renamed from: a */
        public Charset m34723a() {
            return this.f37128i;
        }

        /* JADX INFO: renamed from: b */
        public a m34724b(String str) {
            m34725c(Charset.forName(str));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m34725c(Charset charset) {
            this.f37128i = charset;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a clone() {
            try {
                a aVar = (a) super.clone();
                aVar.m34724b(this.f37128i.name());
                aVar.f37127e = Entities.c.valueOf(this.f37127e.name());
                return aVar;
            } catch (CloneNotSupportedException e10) {
                throw new RuntimeException(e10);
            }
        }

        /* JADX INFO: renamed from: e */
        public CharsetEncoder m34727e() {
            CharsetEncoder charsetEncoder = this.f37129j.get();
            return charsetEncoder != null ? charsetEncoder : m34731i();
        }

        /* JADX INFO: renamed from: f */
        public Entities.c m34728f() {
            return this.f37127e;
        }

        /* JADX INFO: renamed from: g */
        public int m34729g() {
            return this.f37133n;
        }

        /* JADX INFO: renamed from: h */
        public boolean m34730h() {
            return this.f37132m;
        }

        /* JADX INFO: renamed from: i */
        public CharsetEncoder m34731i() {
            CharsetEncoder charsetEncoderNewEncoder = this.f37128i.newEncoder();
            this.f37129j.set(charsetEncoderNewEncoder);
            this.f37130k = Entities.b.byName(charsetEncoderNewEncoder.charset().name());
            return charsetEncoderNewEncoder;
        }

        /* JADX INFO: renamed from: j */
        public boolean m34732j() {
            return this.f37131l;
        }

        /* JADX INFO: renamed from: k */
        public EnumC11613a m34733k() {
            return this.f37134o;
        }

        /* JADX INFO: renamed from: l */
        public a m34734l(EnumC11613a enumC11613a) {
            this.f37134o = enumC11613a;
            return this;
        }
    }

    /* JADX INFO: renamed from: l9.f$b */
    /* JADX INFO: compiled from: Document.java */
    public enum b {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public Document2(String str) {
        super(Tag.m36996o("#root", ParseSettings.f38948c), str);
        this.f37122q = new a();
        this.f37124s = b.noQuirks;
        this.f37126u = false;
        this.f37125t = str;
    }

    /* JADX INFO: renamed from: L0 */
    public Charset m34708L0() {
        return this.f37122q.m34723a();
    }

    /* JADX INFO: renamed from: M0 */
    public void m34709M0(Charset charset) {
        m34720X0(true);
        this.f37122q.m34725c(charset);
        m34711O0();
    }

    @Override // p402l9.Element, p402l9.Node3
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Document2 mo34721d0() {
        Document2 document2 = (Document2) super.mo34721d0();
        document2.f37122q = this.f37122q.clone();
        return document2;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m34711O0() {
        if (this.f37126u) {
            a.EnumC11613a enumC11613aM34733k = m34714R0().m34733k();
            if (enumC11613aM34733k == a.EnumC11613a.html) {
                Element elementM35290b = m34749E0("meta[charset]").m35290b();
                if (elementM35290b != null) {
                    elementM35290b.m34759Y("charset", m34708L0().displayName());
                } else {
                    Element elementM34713Q0 = m34713Q0();
                    if (elementM34713Q0 != null) {
                        elementM34713Q0.m34758U("meta").m34759Y("charset", m34708L0().displayName());
                    }
                }
                m34749E0("meta[name=charset]").m35292d();
                return;
            }
            if (enumC11613aM34733k == a.EnumC11613a.xml) {
                Node3 node3 = m34821j().get(0);
                if (!(node3 instanceof XmlDeclaration)) {
                    XmlDeclaration xmlDeclaration = new XmlDeclaration("xml", false);
                    xmlDeclaration.mo34738d("version", "1.0");
                    xmlDeclaration.mo34738d("encoding", m34708L0().displayName());
                    m34788z0(xmlDeclaration);
                    return;
                }
                XmlDeclaration xmlDeclaration2 = (XmlDeclaration) node3;
                if (xmlDeclaration2.m34833W().equals("xml")) {
                    xmlDeclaration2.mo34738d("encoding", m34708L0().displayName());
                    if (xmlDeclaration2.mo34701c("version") != null) {
                        xmlDeclaration2.mo34738d("version", "1.0");
                        return;
                    }
                    return;
                }
                XmlDeclaration xmlDeclaration3 = new XmlDeclaration("xml", false);
                xmlDeclaration3.mo34738d("version", "1.0");
                xmlDeclaration3.mo34738d("encoding", m34708L0().displayName());
                m34788z0(xmlDeclaration3);
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final Element m34712P0(String str, Node3 node3) {
        if (node3.mo34693u().equals(str)) {
            return (Element) node3;
        }
        int iMo34703i = node3.mo34703i();
        for (int i10 = 0; i10 < iMo34703i; i10++) {
            Element elementM34712P0 = m34712P0(str, node3.m34820h(i10));
            if (elementM34712P0 != null) {
                return elementM34712P0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public Element m34713Q0() {
        return m34712P0("head", this);
    }

    /* JADX INFO: renamed from: R0 */
    public a m34714R0() {
        return this.f37122q;
    }

    /* JADX INFO: renamed from: S0 */
    public Document2 m34715S0(C9907g c9907g) {
        this.f37123r = c9907g;
        return this;
    }

    /* JADX INFO: renamed from: T0 */
    public C9907g m34716T0() {
        return this.f37123r;
    }

    /* JADX INFO: renamed from: U0 */
    public b m34717U0() {
        return this.f37124s;
    }

    /* JADX INFO: renamed from: V0 */
    public Document2 m34718V0(b bVar) {
        this.f37124s = bVar;
        return this;
    }

    /* JADX INFO: renamed from: W0 */
    public String m34719W0() {
        Element elementM35290b = m34772l0("title").m35290b();
        return elementM35290b != null ? StringUtil2.m34202l(elementM35290b.m34754J0()).trim() : "";
    }

    /* JADX INFO: renamed from: X0 */
    public void m34720X0(boolean z9) {
        this.f37126u = z9;
    }

    @Override // p402l9.Element, p402l9.Node3
    /* JADX INFO: renamed from: u */
    public String mo34693u() {
        return "#document";
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: w */
    public String mo34722w() {
        return super.m34777o0();
    }
}
