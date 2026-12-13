package org.jsoup.parser;

import java.io.Reader;
import p380j9.Validate;
import p402l9.Attributes2;
import p402l9.CDataNode;
import p402l9.Comment;
import p402l9.Document2;
import p402l9.DocumentType;
import p402l9.Element;
import p402l9.Node3;
import p402l9.TextNode2;
import p402l9.XmlDeclaration;

/* JADX INFO: renamed from: org.jsoup.parser.n, reason: use source file name */
/* JADX INFO: compiled from: XmlTreeBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class XmlTreeBuilder extends TreeBuilder {

    /* JADX INFO: renamed from: org.jsoup.parser.n$a */
    /* JADX INFO: compiled from: XmlTreeBuilder.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39022a;

        static {
            int[] iArr = new int[Token2.j.values().length];
            f39022a = iArr;
            try {
                iArr[Token2.j.StartTag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39022a[Token2.j.EndTag.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39022a[Token2.j.Comment.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39022a[Token2.j.Character.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39022a[Token2.j.Doctype.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f39022a[Token2.j.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m37100o(Node3 node3) {
        m37094a().m34757T(node3);
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: b */
    public ParseSettings mo36936b() {
        return ParseSettings.f38949d;
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: d */
    public void mo36939d(Reader reader, String str, C9907g c9907g) {
        super.mo36939d(reader, str, c9907g);
        this.f39016e.add(this.f39015d);
        this.f39015d.m34714R0().m34734l(Document2.a.EnumC11613a.xml);
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: f */
    public boolean mo36942f(Token2 token2) {
        switch (a.f39022a[token2.f38972a.ordinal()]) {
            case 1:
                m37101k(token2.m37014e());
                break;
            case 2:
                m37105p(token2.m37013d());
                break;
            case 3:
                m37103m(token2.m37011b());
                break;
            case 4:
                m37102l(token2.m37010a());
                break;
            case 5:
                m37104n(token2.m37012c());
                break;
            case 6:
                break;
            default:
                Validate.m33211a("Unexpected token type: " + token2.f38972a);
                break;
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public Element m37101k(Token2.h hVar) {
        Tag tagM36996o = Tag.m36996o(hVar.m37037A(), this.f39019h);
        Attributes2 attributes2 = hVar.f38990j;
        if (attributes2 != null) {
            attributes2.m34679m(this.f39019h);
        }
        Element element = new Element(tagM36996o, null, this.f39019h.m36984b(hVar.f38990j));
        m37100o(element);
        if (!hVar.m37052z()) {
            this.f39016e.add(element);
        } else if (!tagM36996o.m37004h()) {
            tagM36996o.m37008m();
        }
        return element;
    }

    /* JADX INFO: renamed from: l */
    public void m37102l(Token2.c cVar) {
        String strM37025q = cVar.m37025q();
        m37100o(cVar.m37015f() ? new CDataNode(strM37025q) : new TextNode2(strM37025q));
    }

    /* JADX INFO: renamed from: m */
    public void m37103m(Token2.d dVar) {
        XmlDeclaration xmlDeclarationM34696U;
        Comment comment = new Comment(dVar.m37029s());
        if (dVar.f38976d && comment.m34699Y() && (xmlDeclarationM34696U = comment.m34696U()) != null) {
            comment = xmlDeclarationM34696U;
        }
        m37100o(comment);
    }

    /* JADX INFO: renamed from: n */
    public void m37104n(Token2.e eVar) {
        DocumentType documentType = new DocumentType(this.f39019h.m36985c(eVar.m37030p()), eVar.m37032r(), eVar.m37033s());
        documentType.m34736V(eVar.m37031q());
        m37100o(documentType);
    }

    /* JADX INFO: renamed from: p */
    public final void m37105p(Token2.g gVar) {
        Element element;
        String strM36985c = this.f39019h.m36985c(gVar.f38982b);
        int size = this.f39016e.size() - 1;
        while (true) {
            if (size < 0) {
                element = null;
                break;
            }
            element = this.f39016e.get(size);
            if (element.mo34693u().equals(strM36985c)) {
                break;
            } else {
                size--;
            }
        }
        if (element == null) {
            return;
        }
        for (int size2 = this.f39016e.size() - 1; size2 >= 0; size2--) {
            Element element2 = this.f39016e.get(size2);
            this.f39016e.remove(size2);
            if (element2 == element) {
                return;
            }
        }
    }
}
