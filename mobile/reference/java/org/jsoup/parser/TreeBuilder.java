package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import p380j9.Validate;
import p402l9.Attributes2;
import p402l9.Document2;
import p402l9.Element;

/* JADX INFO: renamed from: org.jsoup.parser.m, reason: use source file name */
/* JADX INFO: compiled from: TreeBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TreeBuilder {

    /* JADX INFO: renamed from: a */
    public C9907g f39012a;

    /* JADX INFO: renamed from: b */
    public CharacterReader f39013b;

    /* JADX INFO: renamed from: c */
    public Tokeniser f39014c;

    /* JADX INFO: renamed from: d */
    public Document2 f39015d;

    /* JADX INFO: renamed from: e */
    public ArrayList<Element> f39016e;

    /* JADX INFO: renamed from: f */
    public String f39017f;

    /* JADX INFO: renamed from: g */
    public Token2 f39018g;

    /* JADX INFO: renamed from: h */
    public ParseSettings f39019h;

    /* JADX INFO: renamed from: i */
    public Token2.h f39020i = new Token2.h();

    /* JADX INFO: renamed from: j */
    public Token2.g f39021j = new Token2.g();

    /* JADX INFO: renamed from: a */
    public Element m37094a() {
        int size = this.f39016e.size();
        if (size > 0) {
            return this.f39016e.get(size - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public abstract ParseSettings mo36936b();

    /* JADX INFO: renamed from: c */
    public void m37095c(String str) {
        ParseErrorList parseErrorListM36990a = this.f39012a.m36990a();
        if (parseErrorListM36990a.m36982a()) {
            parseErrorListM36990a.add(new ParseError2(this.f39013b.m36877H(), str));
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo36939d(Reader reader, String str, C9907g c9907g) {
        Validate.m33221k(reader, "String input must not be null");
        Validate.m33221k(str, "BaseURI must not be null");
        Document2 document2 = new Document2(str);
        this.f39015d = document2;
        document2.m34715S0(c9907g);
        this.f39012a = c9907g;
        this.f39019h = c9907g.m36993e();
        this.f39013b = new CharacterReader(reader);
        this.f39018g = null;
        this.f39014c = new Tokeniser(this.f39013b, c9907g.m36990a());
        this.f39016e = new ArrayList<>(32);
        this.f39017f = str;
    }

    /* JADX INFO: renamed from: e */
    public Document2 m37096e(Reader reader, String str, C9907g c9907g) {
        mo36939d(reader, str, c9907g);
        m37099j();
        this.f39013b.m36883d();
        this.f39013b = null;
        this.f39014c = null;
        this.f39016e = null;
        return this.f39015d;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo36942f(Token2 token2);

    /* JADX INFO: renamed from: g */
    public boolean m37097g(String str) {
        Token2 token2 = this.f39018g;
        Token2.g gVar = this.f39021j;
        return token2 == gVar ? mo36942f(new Token2.g().m37038B(str)) : mo36942f(gVar.mo37022m().m37038B(str));
    }

    /* JADX INFO: renamed from: h */
    public boolean m37098h(String str) {
        Token2.h hVar = this.f39020i;
        return this.f39018g == hVar ? mo36942f(new Token2.h().m37038B(str)) : mo36942f(hVar.mo37022m().m37038B(str));
    }

    /* JADX INFO: renamed from: i */
    public boolean mo36946i(String str, Attributes2 attributes2) {
        Token2.h hVar = this.f39020i;
        if (this.f39018g == hVar) {
            return mo36942f(new Token2.h().m37036G(str, attributes2));
        }
        hVar.mo37022m();
        hVar.m37036G(str, attributes2);
        return mo36942f(hVar);
    }

    /* JADX INFO: renamed from: j */
    public void m37099j() {
        Token2 token2M37092u;
        Tokeniser tokeniser = this.f39014c;
        Token2.j jVar = Token2.j.EOF;
        do {
            token2M37092u = tokeniser.m37092u();
            mo36942f(token2M37092u);
            token2M37092u.mo37022m();
        } while (token2M37092u.f38972a != jVar);
    }
}
