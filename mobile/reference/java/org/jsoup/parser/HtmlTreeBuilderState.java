package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import p391k9.StringUtil2;
import p402l9.Attribute2;
import p402l9.Attributes2;
import p402l9.Document2;
import p402l9.DocumentType;
import p402l9.Element;
import p402l9.FormElement;
import p402l9.Node3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: org.jsoup.parser.c, reason: use source file name */
/* JADX INFO: compiled from: HtmlTreeBuilderState.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class HtmlTreeBuilderState {
    private static final /* synthetic */ HtmlTreeBuilderState[] $VALUES;
    public static final HtmlTreeBuilderState AfterAfterBody;
    public static final HtmlTreeBuilderState AfterAfterFrameset;
    public static final HtmlTreeBuilderState AfterBody;
    public static final HtmlTreeBuilderState AfterFrameset;
    public static final HtmlTreeBuilderState AfterHead;
    public static final HtmlTreeBuilderState BeforeHead;
    public static final HtmlTreeBuilderState BeforeHtml;
    public static final HtmlTreeBuilderState ForeignContent;
    public static final HtmlTreeBuilderState InBody;
    public static final HtmlTreeBuilderState InCaption;
    public static final HtmlTreeBuilderState InCell;
    public static final HtmlTreeBuilderState InColumnGroup;
    public static final HtmlTreeBuilderState InFrameset;
    public static final HtmlTreeBuilderState InHead;
    public static final HtmlTreeBuilderState InHeadNoscript;
    public static final HtmlTreeBuilderState InRow;
    public static final HtmlTreeBuilderState InSelect;
    public static final HtmlTreeBuilderState InSelectInTable;
    public static final HtmlTreeBuilderState InTable;
    public static final HtmlTreeBuilderState InTableBody;
    public static final HtmlTreeBuilderState InTableText;
    public static final HtmlTreeBuilderState Initial;
    public static final HtmlTreeBuilderState Text;
    private static final String nullString;

    /* JADX INFO: renamed from: org.jsoup.parser.c$k */
    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    public final enum k extends HtmlTreeBuilderState {
        public k(String str, int i10) {
            super(str, i10, null);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token2)) {
                return true;
            }
            if (token2.m37017h()) {
                htmlTreeBuilder.m36924P(token2.m37011b());
            } else {
                if (!token2.m37018i()) {
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.BeforeHtml);
                    return htmlTreeBuilder.mo36942f(token2);
                }
                Token2.e eVarM37012c = token2.m37012c();
                DocumentType documentType = new DocumentType(htmlTreeBuilder.f39019h.m36985c(eVarM37012c.m37030p()), eVarM37012c.m37032r(), eVarM37012c.m37033s());
                documentType.m34736V(eVarM37012c.m37031q());
                htmlTreeBuilder.m36975x().m34757T(documentType);
                if (eVarM37012c.m37034t()) {
                    htmlTreeBuilder.m36975x().m34718V0(Document2.b.quirks);
                }
                htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.BeforeHtml);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.c$p */
    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    public static /* synthetic */ class p {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38906a;

        static {
            int[] iArr = new int[Token2.j.values().length];
            f38906a = iArr;
            try {
                iArr[Token2.j.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38906a[Token2.j.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38906a[Token2.j.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38906a[Token2.j.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38906a[Token2.j.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38906a[Token2.j.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.c$y */
    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    public static final class y {

        /* JADX INFO: renamed from: a */
        public static final String[] f38919a = {"base", "basefont", "bgsound", "command", "link"};

        /* JADX INFO: renamed from: b */
        public static final String[] f38920b = {"noframes", "style"};

        /* JADX INFO: renamed from: c */
        public static final String[] f38921c = {"body", "br", "html"};

        /* JADX INFO: renamed from: d */
        public static final String[] f38922d = {"body", "html"};

        /* JADX INFO: renamed from: e */
        public static final String[] f38923e = {"body", "br", "head", "html"};

        /* JADX INFO: renamed from: f */
        public static final String[] f38924f = {"basefont", "bgsound", "link", "meta", "noframes", "style"};

        /* JADX INFO: renamed from: g */
        public static final String[] f38925g = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "title"};

        /* JADX INFO: renamed from: h */
        public static final String[] f38926h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};

        /* JADX INFO: renamed from: i */
        public static final String[] f38927i = {"h1", "h2", "h3", "h4", "h5", "h6"};

        /* JADX INFO: renamed from: j */
        public static final String[] f38928j = {"address", "div", "p"};

        /* JADX INFO: renamed from: k */
        public static final String[] f38929k = {"dd", "dt"};

        /* JADX INFO: renamed from: l */
        public static final String[] f38930l = {"b", "big", "code", "em", "font", IntegerTokenConverter.CONVERTER_KEY, "s", "small", "strike", "strong", "tt", "u"};

        /* JADX INFO: renamed from: m */
        public static final String[] f38931m = {"applet", "marquee", "object"};

        /* JADX INFO: renamed from: n */
        public static final String[] f38932n = {"area", "br", "embed", "img", "keygen", "wbr"};

        /* JADX INFO: renamed from: o */
        public static final String[] f38933o = {"param", "source", "track"};

        /* JADX INFO: renamed from: p */
        public static final String[] f38934p = {"action", Action.NAME_ATTRIBUTE, "prompt"};

        /* JADX INFO: renamed from: q */
        public static final String[] f38935q = {"caption", "col", "colgroup", TypedValues.Attributes.S_FRAME, "head", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: r */
        public static final String[] f38936r = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};

        /* JADX INFO: renamed from: s */
        public static final String[] f38937s = {"a", "b", "big", "code", "em", "font", IntegerTokenConverter.CONVERTER_KEY, "nobr", "s", "small", "strike", "strong", "tt", "u"};

        /* JADX INFO: renamed from: t */
        public static final String[] f38938t = {"table", "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: u */
        public static final String[] f38939u = {"tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: v */
        public static final String[] f38940v = {"td", "th", "tr"};

        /* JADX INFO: renamed from: w */
        public static final String[] f38941w = {"script", "style"};

        /* JADX INFO: renamed from: x */
        public static final String[] f38942x = {"td", "th"};

        /* JADX INFO: renamed from: y */
        public static final String[] f38943y = {"body", "caption", "col", "colgroup", "html"};

        /* JADX INFO: renamed from: z */
        public static final String[] f38944z = {"table", "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: A */
        public static final String[] f38907A = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: B */
        public static final String[] f38908B = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: C */
        public static final String[] f38909C = {"table", "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: D */
        public static final String[] f38910D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: E */
        public static final String[] f38911E = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};

        /* JADX INFO: renamed from: F */
        public static final String[] f38912F = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: G */
        public static final String[] f38913G = {"body", "caption", "col", "colgroup", "html", "td", "th"};

        /* JADX INFO: renamed from: H */
        public static final String[] f38914H = {"input", "keygen", "textarea"};

        /* JADX INFO: renamed from: I */
        public static final String[] f38915I = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: J */
        public static final String[] f38916J = {"tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: K */
        public static final String[] f38917K = {"head", "noscript"};

        /* JADX INFO: renamed from: L */
        public static final String[] f38918L = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
    }

    static {
        k kVar = new k("Initial", 0);
        Initial = kVar;
        HtmlTreeBuilderState htmlTreeBuilderState = new HtmlTreeBuilderState("BeforeHtml", 1) { // from class: org.jsoup.parser.c.q
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                htmlTreeBuilder.m36931W("html");
                htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.BeforeHead);
                return htmlTreeBuilder.mo36942f(token2);
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37018i()) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("html")) {
                    htmlTreeBuilder.m36921M(token2.m37014e());
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.BeforeHead);
                    return true;
                }
                if (token2.m37020k() && StringUtil2.m34194d(token2.m37013d().m37040D(), y.f38923e)) {
                    return anythingElse(token2, htmlTreeBuilder);
                }
                if (!token2.m37020k()) {
                    return anythingElse(token2, htmlTreeBuilder);
                }
                htmlTreeBuilder.m36961q(this);
                return false;
            }
        };
        BeforeHtml = htmlTreeBuilderState;
        HtmlTreeBuilderState htmlTreeBuilderState2 = new HtmlTreeBuilderState("BeforeHead", 2) { // from class: org.jsoup.parser.c.r
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (token2.m37018i()) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("html")) {
                    return HtmlTreeBuilderState.InBody.process(token2, htmlTreeBuilder);
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("head")) {
                    htmlTreeBuilder.m36907A0(htmlTreeBuilder.m36921M(token2.m37014e()));
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InHead);
                    return true;
                }
                if (token2.m37020k() && StringUtil2.m34194d(token2.m37013d().m37040D(), y.f38923e)) {
                    htmlTreeBuilder.m37098h("head");
                    return htmlTreeBuilder.mo36942f(token2);
                }
                if (token2.m37020k()) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                htmlTreeBuilder.m37098h("head");
                return htmlTreeBuilder.mo36942f(token2);
            }
        };
        BeforeHead = htmlTreeBuilderState2;
        HtmlTreeBuilderState htmlTreeBuilderState3 = new HtmlTreeBuilderState("InHead", 3) { // from class: org.jsoup.parser.c.s
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, TreeBuilder treeBuilder) {
                treeBuilder.m37097g("head");
                return treeBuilder.mo36942f(token2);
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                int i10 = p.f38906a[token2.f38972a.ordinal()];
                if (i10 == 1) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                } else {
                    if (i10 == 2) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    if (i10 == 3) {
                        Token2.h hVarM37014e = token2.m37014e();
                        String strM37040D = hVarM37014e.m37040D();
                        if (strM37040D.equals("html")) {
                            return HtmlTreeBuilderState.InBody.process(token2, htmlTreeBuilder);
                        }
                        if (StringUtil2.m34194d(strM37040D, y.f38919a)) {
                            Element elementM36925Q = htmlTreeBuilder.m36925Q(hVarM37014e);
                            if (strM37040D.equals("base") && elementM36925Q.mo34705p("href")) {
                                htmlTreeBuilder.m36943f0(elementM36925Q);
                            }
                        } else if (strM37040D.equals("meta")) {
                            htmlTreeBuilder.m36925Q(hVarM37014e);
                        } else if (strM37040D.equals("title")) {
                            HtmlTreeBuilderState.handleRcData(hVarM37014e, htmlTreeBuilder);
                        } else if (StringUtil2.m34194d(strM37040D, y.f38920b)) {
                            HtmlTreeBuilderState.handleRawtext(hVarM37014e, htmlTreeBuilder);
                        } else if (strM37040D.equals("noscript")) {
                            htmlTreeBuilder.m36921M(hVarM37014e);
                            htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InHeadNoscript);
                        } else {
                            if (!strM37040D.equals("script")) {
                                if (!strM37040D.equals("head")) {
                                    return anythingElse(token2, htmlTreeBuilder);
                                }
                                htmlTreeBuilder.m36961q(this);
                                return false;
                            }
                            htmlTreeBuilder.f39014c.m37093v(TokeniserState.ScriptData);
                            htmlTreeBuilder.m36941e0();
                            htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.Text);
                            htmlTreeBuilder.m36921M(hVarM37014e);
                        }
                    } else {
                        if (i10 != 4) {
                            return anythingElse(token2, htmlTreeBuilder);
                        }
                        String strM37040D2 = token2.m37013d().m37040D();
                        if (!strM37040D2.equals("head")) {
                            if (StringUtil2.m34194d(strM37040D2, y.f38921c)) {
                                return anythingElse(token2, htmlTreeBuilder);
                            }
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        htmlTreeBuilder.m36948j0();
                        htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.AfterHead);
                    }
                }
                return true;
            }
        };
        InHead = htmlTreeBuilderState3;
        HtmlTreeBuilderState htmlTreeBuilderState4 = new HtmlTreeBuilderState("InHeadNoscript", 4) { // from class: org.jsoup.parser.c.t
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                htmlTreeBuilder.m36961q(this);
                htmlTreeBuilder.m36923O(new Token2.c().m37024p(token2.toString()));
                return true;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37018i()) {
                    htmlTreeBuilder.m36961q(this);
                    return true;
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("html")) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                if (token2.m37020k() && token2.m37013d().m37040D().equals("noscript")) {
                    htmlTreeBuilder.m36948j0();
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InHead);
                    return true;
                }
                if (HtmlTreeBuilderState.isWhitespace(token2) || token2.m37017h() || (token2.m37021l() && StringUtil2.m34194d(token2.m37014e().m37040D(), y.f38924f))) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InHead);
                }
                if (token2.m37020k() && token2.m37013d().m37040D().equals("br")) {
                    return anythingElse(token2, htmlTreeBuilder);
                }
                if ((!token2.m37021l() || !StringUtil2.m34194d(token2.m37014e().m37040D(), y.f38917K)) && !token2.m37020k()) {
                    return anythingElse(token2, htmlTreeBuilder);
                }
                htmlTreeBuilder.m36961q(this);
                return false;
            }
        };
        InHeadNoscript = htmlTreeBuilderState4;
        HtmlTreeBuilderState htmlTreeBuilderState5 = new HtmlTreeBuilderState("AfterHead", 5) { // from class: org.jsoup.parser.c.u
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                htmlTreeBuilder.m37098h("body");
                htmlTreeBuilder.m36963r(true);
                return htmlTreeBuilder.mo36942f(token2);
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (token2.m37018i()) {
                    htmlTreeBuilder.m36961q(this);
                    return true;
                }
                if (!token2.m37021l()) {
                    if (!token2.m37020k()) {
                        anythingElse(token2, htmlTreeBuilder);
                        return true;
                    }
                    if (StringUtil2.m34194d(token2.m37013d().m37040D(), y.f38922d)) {
                        anythingElse(token2, htmlTreeBuilder);
                        return true;
                    }
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                Token2.h hVarM37014e = token2.m37014e();
                String strM37040D = hVarM37014e.m37040D();
                if (strM37040D.equals("html")) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                if (strM37040D.equals("body")) {
                    htmlTreeBuilder.m36921M(hVarM37014e);
                    htmlTreeBuilder.m36963r(false);
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InBody);
                    return true;
                }
                if (strM37040D.equals("frameset")) {
                    htmlTreeBuilder.m36921M(hVarM37014e);
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InFrameset);
                    return true;
                }
                if (!StringUtil2.m34194d(strM37040D, y.f38925g)) {
                    if (strM37040D.equals("head")) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    anythingElse(token2, htmlTreeBuilder);
                    return true;
                }
                htmlTreeBuilder.m36961q(this);
                Element elementM36906A = htmlTreeBuilder.m36906A();
                htmlTreeBuilder.m36958o0(elementM36906A);
                htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InHead);
                htmlTreeBuilder.m36966s0(elementM36906A);
                return true;
            }
        };
        AfterHead = htmlTreeBuilderState5;
        HtmlTreeBuilderState htmlTreeBuilderState6 = new HtmlTreeBuilderState("InBody", 6) { // from class: org.jsoup.parser.c.v
            {
                k kVar2 = null;
            }

            private boolean inBodyEndTag(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                Token2.g gVarM37013d = token2.m37013d();
                String strM37040D = gVarM37013d.m37040D();
                strM37040D.hashCode();
                switch (strM37040D) {
                    case "p":
                        if (!htmlTreeBuilder.m36912D(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                            htmlTreeBuilder.m37098h(strM37040D);
                            return htmlTreeBuilder.mo36942f(gVarM37013d);
                        }
                        htmlTreeBuilder.m36969u(strM37040D);
                        if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        htmlTreeBuilder.m36952l0(strM37040D);
                        return true;
                    case "br":
                        htmlTreeBuilder.m36961q(this);
                        htmlTreeBuilder.m37098h("br");
                        return false;
                    case "dd":
                    case "dt":
                        if (!htmlTreeBuilder.m36914F(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        htmlTreeBuilder.m36969u(strM37040D);
                        if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        htmlTreeBuilder.m36952l0(strM37040D);
                        return true;
                    case "h1":
                    case "h2":
                    case "h3":
                    case "h4":
                    case "h5":
                    case "h6":
                        String[] strArr = y.f38927i;
                        if (!htmlTreeBuilder.m36916H(strArr)) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        htmlTreeBuilder.m36969u(strM37040D);
                        if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        htmlTreeBuilder.m36954m0(strArr);
                        return true;
                    case "li":
                        if (!htmlTreeBuilder.m36913E(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        htmlTreeBuilder.m36969u(strM37040D);
                        if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        htmlTreeBuilder.m36952l0(strM37040D);
                        return true;
                    case "body":
                        if (htmlTreeBuilder.m36914F("body")) {
                            htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.AfterBody);
                            return true;
                        }
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    case "form":
                        FormElement formElementM36977y = htmlTreeBuilder.m36977y();
                        htmlTreeBuilder.m36978y0(null);
                        if (formElementM36977y == null || !htmlTreeBuilder.m36914F(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        htmlTreeBuilder.m36967t();
                        if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        htmlTreeBuilder.m36966s0(formElementM36977y);
                        return true;
                    case "html":
                        if (htmlTreeBuilder.m37097g("body")) {
                            return htmlTreeBuilder.mo36942f(gVarM37013d);
                        }
                        return true;
                    case "span":
                    case "sarcasm":
                        return anyOtherEndTag(token2, htmlTreeBuilder);
                    default:
                        if (StringUtil2.m34194d(strM37040D, y.f38937s)) {
                            return inBodyEndTagAdoption(token2, htmlTreeBuilder);
                        }
                        if (StringUtil2.m34194d(strM37040D, y.f38936r)) {
                            if (!htmlTreeBuilder.m36914F(strM37040D)) {
                                htmlTreeBuilder.m36961q(this);
                                return false;
                            }
                            htmlTreeBuilder.m36967t();
                            if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                                htmlTreeBuilder.m36961q(this);
                            }
                            htmlTreeBuilder.m36952l0(strM37040D);
                        } else {
                            if (!StringUtil2.m34194d(strM37040D, y.f38931m)) {
                                return anyOtherEndTag(token2, htmlTreeBuilder);
                            }
                            if (!htmlTreeBuilder.m36914F(Action.NAME_ATTRIBUTE)) {
                                if (!htmlTreeBuilder.m36914F(strM37040D)) {
                                    htmlTreeBuilder.m36961q(this);
                                    return false;
                                }
                                htmlTreeBuilder.m36967t();
                                if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                                    htmlTreeBuilder.m36961q(this);
                                }
                                htmlTreeBuilder.m36952l0(strM37040D);
                                htmlTreeBuilder.m36951l();
                            }
                        }
                        return true;
                }
            }

            private boolean inBodyEndTagAdoption(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                String strM37040D = token2.m37013d().m37040D();
                ArrayList<Element> arrayListM36910C = htmlTreeBuilder.m36910C();
                for (int i10 = 0; i10 < 8; i10++) {
                    Element elementM36971v = htmlTreeBuilder.m36971v(strM37040D);
                    if (elementM36971v == null) {
                        return anyOtherEndTag(token2, htmlTreeBuilder);
                    }
                    if (!htmlTreeBuilder.m36945h0(elementM36971v)) {
                        htmlTreeBuilder.m36961q(this);
                        htmlTreeBuilder.m36964r0(elementM36971v);
                        return true;
                    }
                    if (!htmlTreeBuilder.m36914F(elementM36971v.m34784v0())) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    if (htmlTreeBuilder.m37094a() != elementM36971v) {
                        htmlTreeBuilder.m36961q(this);
                    }
                    int size = arrayListM36910C.size();
                    Element element = null;
                    boolean z9 = false;
                    Element element2 = null;
                    for (int i11 = 0; i11 < size && i11 < 64; i11++) {
                        Element element3 = arrayListM36910C.get(i11);
                        if (element3 != elementM36971v) {
                            if (z9 && htmlTreeBuilder.m36938c0(element3)) {
                                element = element3;
                                break;
                            }
                        } else {
                            element2 = arrayListM36910C.get(i11 - 1);
                            z9 = true;
                        }
                    }
                    if (element == null) {
                        htmlTreeBuilder.m36952l0(elementM36971v.m34784v0());
                        htmlTreeBuilder.m36964r0(elementM36971v);
                        return true;
                    }
                    Element elementM36949k = element;
                    Element element4 = elementM36949k;
                    for (int i12 = 0; i12 < 3; i12++) {
                        if (htmlTreeBuilder.m36945h0(elementM36949k)) {
                            elementM36949k = htmlTreeBuilder.m36949k(elementM36949k);
                        }
                        if (!htmlTreeBuilder.m36935a0(elementM36949k)) {
                            htmlTreeBuilder.m36966s0(elementM36949k);
                        } else {
                            if (elementM36949k == elementM36971v) {
                                break;
                            }
                            Element element5 = new Element(Tag.m36996o(elementM36949k.mo34693u(), ParseSettings.f38949d), htmlTreeBuilder.m36973w());
                            htmlTreeBuilder.m36970u0(elementM36949k, element5);
                            htmlTreeBuilder.m36974w0(elementM36949k, element5);
                            if (element4.mo34746B() != null) {
                                element4.m34809F();
                            }
                            element5.m34757T(element4);
                            elementM36949k = element5;
                            element4 = elementM36949k;
                        }
                    }
                    if (StringUtil2.m34194d(element2.m34784v0(), y.f38938t)) {
                        if (element4.mo34746B() != null) {
                            element4.m34809F();
                        }
                        htmlTreeBuilder.m36927S(element4);
                    } else {
                        if (element4.mo34746B() != null) {
                            element4.m34809F();
                        }
                        element2.m34757T(element4);
                    }
                    Element element6 = new Element(elementM36971v.m34752H0(), htmlTreeBuilder.m36973w());
                    element6.mo34764e().m34675e(elementM36971v.mo34764e());
                    for (Node3 node3 : (Node3[]) element.m34821j().toArray(new Node3[0])) {
                        element6.m34757T(node3);
                    }
                    element.m34757T(element6);
                    htmlTreeBuilder.m36964r0(elementM36971v);
                    htmlTreeBuilder.m36966s0(elementM36971v);
                    htmlTreeBuilder.m36930V(element, element6);
                }
                return true;
            }

            /* JADX WARN: Code duplicated, block: B:279:0x050d  */
            /* JADX WARN: Code duplicated, block: B:305:0x0597  */
            private boolean inBodyStartTag(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                boolean z9;
                byte b10;
                Token2.h hVarM37014e = token2.m37014e();
                String strM37040D = hVarM37014e.m37040D();
                strM37040D.hashCode();
                byte b11 = -1;
                switch (strM37040D.hashCode()) {
                    case -1644953643:
                        if (strM37040D.equals("frameset")) {
                            b11 = 0;
                        }
                        break;
                    case -1377687758:
                        if (strM37040D.equals("button")) {
                            b11 = 1;
                        }
                        break;
                    case -1191214428:
                        if (strM37040D.equals("iframe")) {
                            b11 = 2;
                        }
                        break;
                    case -1010136971:
                        if (strM37040D.equals("option")) {
                            b10 = 3;
                            b11 = b10;
                        }
                        break;
                    case -1003243718:
                        if (strM37040D.equals("textarea")) {
                            b10 = 4;
                            b11 = b10;
                        }
                        break;
                    case -906021636:
                        if (strM37040D.equals("select")) {
                            b10 = 5;
                            b11 = b10;
                        }
                        break;
                    case -80773204:
                        if (strM37040D.equals("optgroup")) {
                            b10 = 6;
                            b11 = b10;
                        }
                        break;
                    case 97:
                        if (strM37040D.equals("a")) {
                            b10 = 7;
                            b11 = b10;
                        }
                        break;
                    case 3200:
                        if (strM37040D.equals("dd")) {
                            b10 = 8;
                            b11 = b10;
                        }
                        break;
                    case 3216:
                        if (strM37040D.equals("dt")) {
                            b10 = 9;
                            b11 = b10;
                        }
                        break;
                    case 3273:
                        if (strM37040D.equals("h1")) {
                            b10 = 10;
                            b11 = b10;
                        }
                        break;
                    case 3274:
                        if (strM37040D.equals("h2")) {
                            b10 = 11;
                            b11 = b10;
                        }
                        break;
                    case 3275:
                        if (strM37040D.equals("h3")) {
                            b10 = 12;
                            b11 = b10;
                        }
                        break;
                    case 3276:
                        if (strM37040D.equals("h4")) {
                            b10 = 13;
                            b11 = b10;
                        }
                        break;
                    case 3277:
                        if (strM37040D.equals("h5")) {
                            b10 = 14;
                            b11 = b10;
                        }
                        break;
                    case 3278:
                        if (strM37040D.equals("h6")) {
                            b10 = 15;
                            b11 = b10;
                        }
                        break;
                    case 3338:
                        if (strM37040D.equals("hr")) {
                            b10 = 16;
                            b11 = b10;
                        }
                        break;
                    case 3453:
                        if (strM37040D.equals("li")) {
                            b10 = 17;
                            b11 = b10;
                        }
                        break;
                    case 3646:
                        if (strM37040D.equals("rp")) {
                            b10 = 18;
                            b11 = b10;
                        }
                        break;
                    case 3650:
                        if (strM37040D.equals("rt")) {
                            b10 = 19;
                            b11 = b10;
                        }
                        break;
                    case 111267:
                        if (strM37040D.equals("pre")) {
                            b10 = 20;
                            b11 = b10;
                        }
                        break;
                    case 114276:
                        if (strM37040D.equals("svg")) {
                            b10 = 21;
                            b11 = b10;
                        }
                        break;
                    case 118811:
                        if (strM37040D.equals("xmp")) {
                            b10 = 22;
                            b11 = b10;
                        }
                        break;
                    case 3029410:
                        if (strM37040D.equals("body")) {
                            b10 = 23;
                            b11 = b10;
                        }
                        break;
                    case 3148996:
                        if (strM37040D.equals("form")) {
                            b10 = 24;
                            b11 = b10;
                        }
                        break;
                    case 3213227:
                        if (strM37040D.equals("html")) {
                            b10 = 25;
                            b11 = b10;
                        }
                        break;
                    case 3344136:
                        if (strM37040D.equals("math")) {
                            b10 = 26;
                            b11 = b10;
                        }
                        break;
                    case 3386833:
                        if (strM37040D.equals("nobr")) {
                            b10 = 27;
                            b11 = b10;
                        }
                        break;
                    case 3536714:
                        if (strM37040D.equals("span")) {
                            b10 = 28;
                            b11 = b10;
                        }
                        break;
                    case 100313435:
                        if (strM37040D.equals("image")) {
                            b10 = 29;
                            b11 = b10;
                        }
                        break;
                    case 100358090:
                        if (strM37040D.equals("input")) {
                            b10 = 30;
                            b11 = b10;
                        }
                        break;
                    case 110115790:
                        if (strM37040D.equals("table")) {
                            b10 = 31;
                            b11 = b10;
                        }
                        break;
                    case 181975684:
                        if (strM37040D.equals("listing")) {
                            b10 = 32;
                            b11 = b10;
                        }
                        break;
                    case 1973234167:
                        if (strM37040D.equals("plaintext")) {
                            b10 = 33;
                            b11 = b10;
                        }
                        break;
                    case 2091304424:
                        if (strM37040D.equals("isindex")) {
                            b10 = 34;
                            b11 = b10;
                        }
                        break;
                    case 2115613112:
                        if (strM37040D.equals("noembed")) {
                            b10 = 35;
                            b11 = b10;
                        }
                        break;
                }
                switch (b11) {
                    case 0:
                        htmlTreeBuilder.m36961q(this);
                        ArrayList<Element> arrayListM36910C = htmlTreeBuilder.m36910C();
                        if (arrayListM36910C.size() == 1 || ((arrayListM36910C.size() > 2 && !arrayListM36910C.get(1).m34784v0().equals("body")) || !htmlTreeBuilder.m36965s())) {
                            return false;
                        }
                        Element element = arrayListM36910C.get(1);
                        if (element.mo34746B() != null) {
                            element.m34809F();
                        }
                        while (arrayListM36910C.size() > 1) {
                            arrayListM36910C.remove(arrayListM36910C.size() - 1);
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InFrameset);
                        return true;
                    case 1:
                        if (htmlTreeBuilder.m36912D("button")) {
                            htmlTreeBuilder.m36961q(this);
                            htmlTreeBuilder.m37097g("button");
                            htmlTreeBuilder.mo36942f(hVarM37014e);
                            return true;
                        }
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.m36963r(false);
                        return true;
                    case 2:
                        z9 = true;
                        htmlTreeBuilder.m36963r(false);
                        HtmlTreeBuilderState.handleRawtext(hVarM37014e, htmlTreeBuilder);
                        break;
                    case 3:
                    case 6:
                        z9 = true;
                        if (htmlTreeBuilder.m37094a().m34784v0().equals("option")) {
                            htmlTreeBuilder.m37097g("option");
                        }
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                    case 4:
                        z9 = true;
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        if (!hVarM37014e.m37052z()) {
                            htmlTreeBuilder.f39014c.m37093v(TokeniserState.Rcdata);
                            htmlTreeBuilder.m36941e0();
                            htmlTreeBuilder.m36963r(false);
                            htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.Text);
                        }
                        break;
                    case 5:
                        z9 = true;
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.m36963r(false);
                        HtmlTreeBuilderState htmlTreeBuilderStateM36909B0 = htmlTreeBuilder.m36909B0();
                        if (htmlTreeBuilderStateM36909B0.equals(HtmlTreeBuilderState.InTable) || htmlTreeBuilderStateM36909B0.equals(HtmlTreeBuilderState.InCaption) || htmlTreeBuilderStateM36909B0.equals(HtmlTreeBuilderState.InTableBody) || htmlTreeBuilderStateM36909B0.equals(HtmlTreeBuilderState.InRow) || htmlTreeBuilderStateM36909B0.equals(HtmlTreeBuilderState.InCell)) {
                            htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InSelectInTable);
                        } else {
                            htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InSelect);
                        }
                        break;
                    case 7:
                        z9 = true;
                        if (htmlTreeBuilder.m36971v("a") != null) {
                            htmlTreeBuilder.m36961q(this);
                            htmlTreeBuilder.m37097g("a");
                            Element elementM36979z = htmlTreeBuilder.m36979z("a");
                            if (elementM36979z != null) {
                                htmlTreeBuilder.m36964r0(elementM36979z);
                                htmlTreeBuilder.m36966s0(elementM36979z);
                            }
                        }
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36960p0(htmlTreeBuilder.m36921M(hVarM37014e));
                        break;
                    case 8:
                    case 9:
                        z9 = true;
                        htmlTreeBuilder.m36963r(false);
                        ArrayList<Element> arrayListM36910C2 = htmlTreeBuilder.m36910C();
                        for (int size = arrayListM36910C2.size() - 1; size > 0; size--) {
                            Element element2 = arrayListM36910C2.get(size);
                            if (StringUtil2.m34194d(element2.m34784v0(), y.f38929k)) {
                                htmlTreeBuilder.m37097g(element2.m34784v0());
                            } else if (!htmlTreeBuilder.m36938c0(element2) || StringUtil2.m34194d(element2.m34784v0(), y.f38928j)) {
                            }
                            if (htmlTreeBuilder.m36912D("p")) {
                                htmlTreeBuilder.m37097g("p");
                            }
                            htmlTreeBuilder.m36921M(hVarM37014e);
                            break;
                        }
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        z9 = true;
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        if (StringUtil2.m34194d(htmlTreeBuilder.m37094a().m34784v0(), y.f38927i)) {
                            htmlTreeBuilder.m36961q(this);
                            htmlTreeBuilder.m36948j0();
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                    case 16:
                        z9 = true;
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36925Q(hVarM37014e);
                        htmlTreeBuilder.m36963r(false);
                        break;
                    case 17:
                        z9 = true;
                        htmlTreeBuilder.m36963r(false);
                        ArrayList<Element> arrayListM36910C3 = htmlTreeBuilder.m36910C();
                        for (int size2 = arrayListM36910C3.size() - 1; size2 > 0; size2--) {
                            Element element3 = arrayListM36910C3.get(size2);
                            if (element3.m34784v0().equals("li")) {
                                htmlTreeBuilder.m37097g("li");
                            } else if (!htmlTreeBuilder.m36938c0(element3) || StringUtil2.m34194d(element3.m34784v0(), y.f38928j)) {
                            }
                            if (htmlTreeBuilder.m36912D("p")) {
                                htmlTreeBuilder.m37097g("p");
                            }
                            htmlTreeBuilder.m36921M(hVarM37014e);
                            break;
                        }
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                    case 18:
                    case 19:
                        z9 = true;
                        if (htmlTreeBuilder.m36914F("ruby")) {
                            htmlTreeBuilder.m36967t();
                            if (!htmlTreeBuilder.m37094a().m34784v0().equals("ruby")) {
                                htmlTreeBuilder.m36961q(this);
                                htmlTreeBuilder.m36950k0("ruby");
                            }
                            htmlTreeBuilder.m36921M(hVarM37014e);
                        }
                        break;
                    case 20:
                    case 32:
                        z9 = true;
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.f39013b.m36902w("\n");
                        htmlTreeBuilder.m36963r(false);
                        break;
                    case 21:
                        z9 = true;
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                    case 22:
                        z9 = true;
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36963r(false);
                        HtmlTreeBuilderState.handleRawtext(hVarM37014e, htmlTreeBuilder);
                        break;
                    case 23:
                        z9 = true;
                        htmlTreeBuilder.m36961q(this);
                        ArrayList<Element> arrayListM36910C4 = htmlTreeBuilder.m36910C();
                        if (arrayListM36910C4.size() == 1 || (arrayListM36910C4.size() > 2 && !arrayListM36910C4.get(1).m34784v0().equals("body"))) {
                            return false;
                        }
                        htmlTreeBuilder.m36963r(false);
                        Element element4 = arrayListM36910C4.get(1);
                        for (Attribute2 attribute2 : hVarM37014e.m37051y()) {
                            if (!element4.mo34705p(attribute2.getKey())) {
                                element4.mo34764e().m34671C(attribute2);
                            }
                        }
                        break;
                        break;
                    case 24:
                        z9 = true;
                        if (htmlTreeBuilder.m36977y() != null) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36926R(hVarM37014e, true);
                        break;
                        break;
                    case 25:
                        z9 = true;
                        htmlTreeBuilder.m36961q(this);
                        Element element5 = htmlTreeBuilder.m36910C().get(0);
                        for (Attribute2 attribute3 : hVarM37014e.m37051y()) {
                            if (!element5.mo34705p(attribute3.getKey())) {
                                element5.mo34764e().m34671C(attribute3);
                            }
                        }
                        break;
                    case 26:
                        z9 = true;
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                    case 27:
                        z9 = true;
                        htmlTreeBuilder.m36962q0();
                        if (htmlTreeBuilder.m36914F("nobr")) {
                            htmlTreeBuilder.m36961q(this);
                            htmlTreeBuilder.m37097g("nobr");
                            htmlTreeBuilder.m36962q0();
                        }
                        htmlTreeBuilder.m36960p0(htmlTreeBuilder.m36921M(hVarM37014e));
                        break;
                    case 28:
                        z9 = true;
                        htmlTreeBuilder.m36962q0();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                        z9 = true;
                        if (htmlTreeBuilder.m36979z("svg") == null) {
                            return htmlTreeBuilder.mo36942f(hVarM37014e.m37038B("img"));
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        break;
                        break;
                    case 30:
                        z9 = true;
                        htmlTreeBuilder.m36962q0();
                        if (!htmlTreeBuilder.m36925Q(hVarM37014e).mo34701c("type").equalsIgnoreCase("hidden")) {
                            htmlTreeBuilder.m36963r(false);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                        z9 = true;
                        if (htmlTreeBuilder.m36975x().m34717U0() != Document2.b.quirks && htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.m36963r(false);
                        htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InTable);
                        break;
                    case 33:
                        z9 = true;
                        if (htmlTreeBuilder.m36912D("p")) {
                            htmlTreeBuilder.m37097g("p");
                        }
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.f39014c.m37093v(TokeniserState.PLAINTEXT);
                        break;
                    case 34:
                        z9 = true;
                        htmlTreeBuilder.m36961q(this);
                        if (htmlTreeBuilder.m36977y() != null) {
                            return false;
                        }
                        htmlTreeBuilder.m37098h("form");
                        if (hVarM37014e.f38990j.m34682r("action")) {
                            htmlTreeBuilder.m36977y().m34759Y("action", hVarM37014e.f38990j.m34680o("action"));
                        }
                        htmlTreeBuilder.m37098h("hr");
                        htmlTreeBuilder.m37098h("label");
                        htmlTreeBuilder.mo36942f(new Token2.c().m37024p(hVarM37014e.f38990j.m34682r("prompt") ? hVarM37014e.f38990j.m34680o("prompt") : "This is a searchable index. Enter search keywords: "));
                        Attributes2 attributes2 = new Attributes2();
                        for (Attribute2 attribute4 : hVarM37014e.f38990j) {
                            if (!StringUtil2.m34194d(attribute4.getKey(), y.f38934p)) {
                                attributes2.m34671C(attribute4);
                            }
                        }
                        attributes2.m34670B(Action.NAME_ATTRIBUTE, "isindex");
                        htmlTreeBuilder.mo36946i("input", attributes2);
                        htmlTreeBuilder.m37097g("label");
                        htmlTreeBuilder.m37098h("hr");
                        htmlTreeBuilder.m37097g("form");
                        break;
                        break;
                    case 35:
                        z9 = true;
                        HtmlTreeBuilderState.handleRawtext(hVarM37014e, htmlTreeBuilder);
                        break;
                    default:
                        if (!StringUtil2.m34194d(strM37040D, y.f38932n)) {
                            if (StringUtil2.m34194d(strM37040D, y.f38926h)) {
                                if (htmlTreeBuilder.m36912D("p")) {
                                    htmlTreeBuilder.m37097g("p");
                                }
                                htmlTreeBuilder.m36921M(hVarM37014e);
                            } else {
                                if (StringUtil2.m34194d(strM37040D, y.f38925g)) {
                                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InHead);
                                }
                                if (StringUtil2.m34194d(strM37040D, y.f38930l)) {
                                    htmlTreeBuilder.m36962q0();
                                    htmlTreeBuilder.m36960p0(htmlTreeBuilder.m36921M(hVarM37014e));
                                } else if (StringUtil2.m34194d(strM37040D, y.f38931m)) {
                                    htmlTreeBuilder.m36962q0();
                                    htmlTreeBuilder.m36921M(hVarM37014e);
                                    htmlTreeBuilder.m36928T();
                                    htmlTreeBuilder.m36963r(false);
                                } else if (StringUtil2.m34194d(strM37040D, y.f38933o)) {
                                    htmlTreeBuilder.m36925Q(hVarM37014e);
                                } else {
                                    if (StringUtil2.m34194d(strM37040D, y.f38935q)) {
                                        htmlTreeBuilder.m36961q(this);
                                        return false;
                                    }
                                    z9 = true;
                                    htmlTreeBuilder.m36962q0();
                                    htmlTreeBuilder.m36921M(hVarM37014e);
                                }
                            }
                            break;
                        } else {
                            htmlTreeBuilder.m36962q0();
                            htmlTreeBuilder.m36925Q(hVarM37014e);
                            htmlTreeBuilder.m36963r(false);
                        }
                        return true;
                }
                return z9;
            }

            public boolean anyOtherEndTag(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                String str = token2.m37013d().f38983c;
                ArrayList<Element> arrayListM36910C = htmlTreeBuilder.m36910C();
                for (int size = arrayListM36910C.size() - 1; size >= 0; size--) {
                    Element element = arrayListM36910C.get(size);
                    if (element.m34784v0().equals(str)) {
                        htmlTreeBuilder.m36969u(str);
                        if (!str.equals(htmlTreeBuilder.m37094a().m34784v0())) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        htmlTreeBuilder.m36952l0(str);
                        break;
                    }
                    if (htmlTreeBuilder.m36938c0(element)) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                }
                return true;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                int i10 = p.f38906a[token2.f38972a.ordinal()];
                if (i10 == 1) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                } else {
                    if (i10 == 2) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    if (i10 == 3) {
                        return inBodyStartTag(token2, htmlTreeBuilder);
                    }
                    if (i10 == 4) {
                        return inBodyEndTag(token2, htmlTreeBuilder);
                    }
                    if (i10 == 5) {
                        Token2.c cVarM37010a = token2.m37010a();
                        if (cVarM37010a.m37025q().equals(HtmlTreeBuilderState.nullString)) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        if (htmlTreeBuilder.m36965s() && HtmlTreeBuilderState.isWhitespace(cVarM37010a)) {
                            htmlTreeBuilder.m36962q0();
                            htmlTreeBuilder.m36923O(cVarM37010a);
                        } else {
                            htmlTreeBuilder.m36962q0();
                            htmlTreeBuilder.m36923O(cVarM37010a);
                            htmlTreeBuilder.m36963r(false);
                        }
                    }
                }
                return true;
            }
        };
        InBody = htmlTreeBuilderState6;
        HtmlTreeBuilderState htmlTreeBuilderState7 = new HtmlTreeBuilderState("Text", 7) { // from class: org.jsoup.parser.c.w
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37016g()) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                if (token2.m37019j()) {
                    htmlTreeBuilder.m36961q(this);
                    htmlTreeBuilder.m36948j0();
                    htmlTreeBuilder.m36911C0(htmlTreeBuilder.m36947i0());
                    return htmlTreeBuilder.mo36942f(token2);
                }
                if (!token2.m37020k()) {
                    return true;
                }
                htmlTreeBuilder.m36948j0();
                htmlTreeBuilder.m36911C0(htmlTreeBuilder.m36947i0());
                return true;
            }
        };
        Text = htmlTreeBuilderState7;
        HtmlTreeBuilderState htmlTreeBuilderState8 = new HtmlTreeBuilderState("InTable", 8) { // from class: org.jsoup.parser.c.x
            {
                k kVar2 = null;
            }

            public boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                htmlTreeBuilder.m36961q(this);
                if (!StringUtil2.m34194d(htmlTreeBuilder.m37094a().m34784v0(), y.f38909C)) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                htmlTreeBuilder.m36980z0(true);
                boolean zM36956n0 = htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                htmlTreeBuilder.m36980z0(false);
                return zM36956n0;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37016g()) {
                    htmlTreeBuilder.m36944g0();
                    htmlTreeBuilder.m36941e0();
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InTableText);
                    return htmlTreeBuilder.mo36942f(token2);
                }
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (token2.m37018i()) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (!token2.m37021l()) {
                    if (!token2.m37020k()) {
                        if (!token2.m37019j()) {
                            return anythingElse(token2, htmlTreeBuilder);
                        }
                        if (htmlTreeBuilder.m37094a().m34784v0().equals("html")) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        return true;
                    }
                    String strM37040D = token2.m37013d().m37040D();
                    if (!strM37040D.equals("table")) {
                        if (!StringUtil2.m34194d(strM37040D, y.f38908B)) {
                            return anythingElse(token2, htmlTreeBuilder);
                        }
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    if (!htmlTreeBuilder.m36920L(strM37040D)) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    htmlTreeBuilder.m36952l0("table");
                    htmlTreeBuilder.m36976x0();
                    return true;
                }
                Token2.h hVarM37014e = token2.m37014e();
                String strM37040D2 = hVarM37014e.m37040D();
                if (strM37040D2.equals("caption")) {
                    htmlTreeBuilder.m36957o();
                    htmlTreeBuilder.m36928T();
                    htmlTreeBuilder.m36921M(hVarM37014e);
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InCaption);
                } else if (strM37040D2.equals("colgroup")) {
                    htmlTreeBuilder.m36957o();
                    htmlTreeBuilder.m36921M(hVarM37014e);
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InColumnGroup);
                } else {
                    if (strM37040D2.equals("col")) {
                        htmlTreeBuilder.m37098h("colgroup");
                        return htmlTreeBuilder.mo36942f(token2);
                    }
                    if (StringUtil2.m34194d(strM37040D2, y.f38939u)) {
                        htmlTreeBuilder.m36957o();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InTableBody);
                    } else {
                        if (StringUtil2.m34194d(strM37040D2, y.f38940v)) {
                            htmlTreeBuilder.m37098h("tbody");
                            return htmlTreeBuilder.mo36942f(token2);
                        }
                        if (strM37040D2.equals("table")) {
                            htmlTreeBuilder.m36961q(this);
                            if (htmlTreeBuilder.m37097g("table")) {
                                return htmlTreeBuilder.mo36942f(token2);
                            }
                        } else {
                            if (StringUtil2.m34194d(strM37040D2, y.f38941w)) {
                                return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InHead);
                            }
                            if (strM37040D2.equals("input")) {
                                if (!hVarM37014e.f38990j.m34680o("type").equalsIgnoreCase("hidden")) {
                                    return anythingElse(token2, htmlTreeBuilder);
                                }
                                htmlTreeBuilder.m36925Q(hVarM37014e);
                            } else {
                                if (!strM37040D2.equals("form")) {
                                    return anythingElse(token2, htmlTreeBuilder);
                                }
                                htmlTreeBuilder.m36961q(this);
                                if (htmlTreeBuilder.m36977y() != null) {
                                    return false;
                                }
                                htmlTreeBuilder.m36926R(hVarM37014e, false);
                            }
                        }
                    }
                }
                return true;
            }
        };
        InTable = htmlTreeBuilderState8;
        HtmlTreeBuilderState htmlTreeBuilderState9 = new HtmlTreeBuilderState("InTableText", 9) { // from class: org.jsoup.parser.c.a
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.f38972a == Token2.j.Character) {
                    Token2.c cVarM37010a = token2.m37010a();
                    if (cVarM37010a.m37025q().equals(HtmlTreeBuilderState.nullString)) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    htmlTreeBuilder.m36908B().add(cVarM37010a.m37025q());
                    return true;
                }
                if (htmlTreeBuilder.m36908B().size() > 0) {
                    for (String str : htmlTreeBuilder.m36908B()) {
                        if (HtmlTreeBuilderState.isWhitespace(str)) {
                            htmlTreeBuilder.m36923O(new Token2.c().m37024p(str));
                        } else {
                            htmlTreeBuilder.m36961q(this);
                            if (StringUtil2.m34194d(htmlTreeBuilder.m37094a().m34784v0(), y.f38909C)) {
                                htmlTreeBuilder.m36980z0(true);
                                htmlTreeBuilder.m36956n0(new Token2.c().m37024p(str), HtmlTreeBuilderState.InBody);
                                htmlTreeBuilder.m36980z0(false);
                            } else {
                                htmlTreeBuilder.m36956n0(new Token2.c().m37024p(str), HtmlTreeBuilderState.InBody);
                            }
                        }
                    }
                    htmlTreeBuilder.m36944g0();
                }
                htmlTreeBuilder.m36911C0(htmlTreeBuilder.m36947i0());
                return htmlTreeBuilder.mo36942f(token2);
            }
        };
        InTableText = htmlTreeBuilderState9;
        HtmlTreeBuilderState htmlTreeBuilderState10 = new HtmlTreeBuilderState("InCaption", 10) { // from class: org.jsoup.parser.c.b
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37020k() && token2.m37013d().m37040D().equals("caption")) {
                    if (!htmlTreeBuilder.m36920L(token2.m37013d().m37040D())) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    htmlTreeBuilder.m36967t();
                    if (!htmlTreeBuilder.m37094a().m34784v0().equals("caption")) {
                        htmlTreeBuilder.m36961q(this);
                    }
                    htmlTreeBuilder.m36952l0("caption");
                    htmlTreeBuilder.m36951l();
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InTable);
                    return true;
                }
                if ((token2.m37021l() && StringUtil2.m34194d(token2.m37014e().m37040D(), y.f38907A)) || (token2.m37020k() && token2.m37013d().m37040D().equals("table"))) {
                    htmlTreeBuilder.m36961q(this);
                    if (htmlTreeBuilder.m37097g("caption")) {
                        return htmlTreeBuilder.mo36942f(token2);
                    }
                    return true;
                }
                if (!token2.m37020k() || !StringUtil2.m34194d(token2.m37013d().m37040D(), y.f38918L)) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                htmlTreeBuilder.m36961q(this);
                return false;
            }
        };
        InCaption = htmlTreeBuilderState10;
        HtmlTreeBuilderState htmlTreeBuilderState11 = new HtmlTreeBuilderState("InColumnGroup", 11) { // from class: org.jsoup.parser.c.c
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, TreeBuilder treeBuilder) {
                if (treeBuilder.m37097g("colgroup")) {
                    return treeBuilder.mo36942f(token2);
                }
                return true;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                int i10 = p.f38906a[token2.f38972a.ordinal()];
                if (i10 == 1) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                } else if (i10 == 2) {
                    htmlTreeBuilder.m36961q(this);
                } else if (i10 == 3) {
                    Token2.h hVarM37014e = token2.m37014e();
                    String strM37040D = hVarM37014e.m37040D();
                    strM37040D.hashCode();
                    if (!strM37040D.equals("col")) {
                        return !strM37040D.equals("html") ? anythingElse(token2, htmlTreeBuilder) : htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                    }
                    htmlTreeBuilder.m36925Q(hVarM37014e);
                } else {
                    if (i10 != 4) {
                        if (i10 != 6) {
                            return anythingElse(token2, htmlTreeBuilder);
                        }
                        if (htmlTreeBuilder.m37094a().m34784v0().equals("html")) {
                            return true;
                        }
                        return anythingElse(token2, htmlTreeBuilder);
                    }
                    if (!token2.m37013d().f38983c.equals("colgroup")) {
                        return anythingElse(token2, htmlTreeBuilder);
                    }
                    if (htmlTreeBuilder.m37094a().m34784v0().equals("html")) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    htmlTreeBuilder.m36948j0();
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InTable);
                }
                return true;
            }
        };
        InColumnGroup = htmlTreeBuilderState11;
        HtmlTreeBuilderState htmlTreeBuilderState12 = new HtmlTreeBuilderState("InTableBody", 12) { // from class: org.jsoup.parser.c.d
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InTable);
            }

            private boolean exitTableBody(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (!htmlTreeBuilder.m36920L("tbody") && !htmlTreeBuilder.m36920L("thead") && !htmlTreeBuilder.m36914F("tfoot")) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                htmlTreeBuilder.m36955n();
                htmlTreeBuilder.m37097g(htmlTreeBuilder.m37094a().m34784v0());
                return htmlTreeBuilder.mo36942f(token2);
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                int i10 = p.f38906a[token2.f38972a.ordinal()];
                if (i10 == 3) {
                    Token2.h hVarM37014e = token2.m37014e();
                    String strM37040D = hVarM37014e.m37040D();
                    if (strM37040D.equals("template")) {
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        return true;
                    }
                    if (strM37040D.equals("tr")) {
                        htmlTreeBuilder.m36955n();
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InRow);
                        return true;
                    }
                    if (!StringUtil2.m34194d(strM37040D, y.f38942x)) {
                        return StringUtil2.m34194d(strM37040D, y.f38910D) ? exitTableBody(token2, htmlTreeBuilder) : anythingElse(token2, htmlTreeBuilder);
                    }
                    htmlTreeBuilder.m36961q(this);
                    htmlTreeBuilder.m37098h("tr");
                    return htmlTreeBuilder.mo36942f(hVarM37014e);
                }
                if (i10 != 4) {
                    return anythingElse(token2, htmlTreeBuilder);
                }
                String strM37040D2 = token2.m37013d().m37040D();
                if (!StringUtil2.m34194d(strM37040D2, y.f38916J)) {
                    if (strM37040D2.equals("table")) {
                        return exitTableBody(token2, htmlTreeBuilder);
                    }
                    if (!StringUtil2.m34194d(strM37040D2, y.f38911E)) {
                        return anythingElse(token2, htmlTreeBuilder);
                    }
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (!htmlTreeBuilder.m36920L(strM37040D2)) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                htmlTreeBuilder.m36955n();
                htmlTreeBuilder.m36948j0();
                htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InTable);
                return true;
            }
        };
        InTableBody = htmlTreeBuilderState12;
        HtmlTreeBuilderState htmlTreeBuilderState13 = new HtmlTreeBuilderState("InRow", 13) { // from class: org.jsoup.parser.c.e
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InTable);
            }

            private boolean handleMissingTr(Token2 token2, TreeBuilder treeBuilder) {
                if (treeBuilder.m37097g("tr")) {
                    return treeBuilder.mo36942f(token2);
                }
                return false;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37021l()) {
                    Token2.h hVarM37014e = token2.m37014e();
                    String strM37040D = hVarM37014e.m37040D();
                    if (strM37040D.equals("template")) {
                        htmlTreeBuilder.m36921M(hVarM37014e);
                        return true;
                    }
                    if (!StringUtil2.m34194d(strM37040D, y.f38942x)) {
                        return StringUtil2.m34194d(strM37040D, y.f38912F) ? handleMissingTr(token2, htmlTreeBuilder) : anythingElse(token2, htmlTreeBuilder);
                    }
                    htmlTreeBuilder.m36959p();
                    htmlTreeBuilder.m36921M(hVarM37014e);
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InCell);
                    htmlTreeBuilder.m36928T();
                    return true;
                }
                if (!token2.m37020k()) {
                    return anythingElse(token2, htmlTreeBuilder);
                }
                String strM37040D2 = token2.m37013d().m37040D();
                if (strM37040D2.equals("tr")) {
                    if (!htmlTreeBuilder.m36920L(strM37040D2)) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    htmlTreeBuilder.m36959p();
                    htmlTreeBuilder.m36948j0();
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InTableBody);
                    return true;
                }
                if (strM37040D2.equals("table")) {
                    return handleMissingTr(token2, htmlTreeBuilder);
                }
                if (!StringUtil2.m34194d(strM37040D2, y.f38939u)) {
                    if (!StringUtil2.m34194d(strM37040D2, y.f38913G)) {
                        return anythingElse(token2, htmlTreeBuilder);
                    }
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (htmlTreeBuilder.m36920L(strM37040D2)) {
                    htmlTreeBuilder.m37097g("tr");
                    return htmlTreeBuilder.mo36942f(token2);
                }
                htmlTreeBuilder.m36961q(this);
                return false;
            }
        };
        InRow = htmlTreeBuilderState13;
        HtmlTreeBuilderState htmlTreeBuilderState14 = new HtmlTreeBuilderState("InCell", 14) { // from class: org.jsoup.parser.c.f
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
            }

            private void closeCell(HtmlTreeBuilder htmlTreeBuilder) {
                if (htmlTreeBuilder.m36920L("td")) {
                    htmlTreeBuilder.m37097g("td");
                } else {
                    htmlTreeBuilder.m37097g("th");
                }
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (!token2.m37020k()) {
                    if (!token2.m37021l() || !StringUtil2.m34194d(token2.m37014e().m37040D(), y.f38907A)) {
                        return anythingElse(token2, htmlTreeBuilder);
                    }
                    if (htmlTreeBuilder.m36920L("td") || htmlTreeBuilder.m36920L("th")) {
                        closeCell(htmlTreeBuilder);
                        return htmlTreeBuilder.mo36942f(token2);
                    }
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                String strM37040D = token2.m37013d().m37040D();
                if (!StringUtil2.m34194d(strM37040D, y.f38942x)) {
                    if (StringUtil2.m34194d(strM37040D, y.f38943y)) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    if (!StringUtil2.m34194d(strM37040D, y.f38944z)) {
                        return anythingElse(token2, htmlTreeBuilder);
                    }
                    if (htmlTreeBuilder.m36920L(strM37040D)) {
                        closeCell(htmlTreeBuilder);
                        return htmlTreeBuilder.mo36942f(token2);
                    }
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (!htmlTreeBuilder.m36920L(strM37040D)) {
                    htmlTreeBuilder.m36961q(this);
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InRow);
                    return false;
                }
                htmlTreeBuilder.m36967t();
                if (!htmlTreeBuilder.m37094a().m34784v0().equals(strM37040D)) {
                    htmlTreeBuilder.m36961q(this);
                }
                htmlTreeBuilder.m36952l0(strM37040D);
                htmlTreeBuilder.m36951l();
                htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InRow);
                return true;
            }
        };
        InCell = htmlTreeBuilderState14;
        HtmlTreeBuilderState htmlTreeBuilderState15 = new HtmlTreeBuilderState("InSelect", 15) { // from class: org.jsoup.parser.c.g
            {
                k kVar2 = null;
            }

            private boolean anythingElse(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                htmlTreeBuilder.m36961q(this);
                return false;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                switch (p.f38906a[token2.f38972a.ordinal()]) {
                    case 1:
                        htmlTreeBuilder.m36924P(token2.m37011b());
                        return true;
                    case 2:
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    case 3:
                        Token2.h hVarM37014e = token2.m37014e();
                        String strM37040D = hVarM37014e.m37040D();
                        if (strM37040D.equals("html")) {
                            return htmlTreeBuilder.m36956n0(hVarM37014e, HtmlTreeBuilderState.InBody);
                        }
                        if (strM37040D.equals("option")) {
                            if (htmlTreeBuilder.m37094a().m34784v0().equals("option")) {
                                htmlTreeBuilder.m37097g("option");
                            }
                            htmlTreeBuilder.m36921M(hVarM37014e);
                        } else {
                            if (!strM37040D.equals("optgroup")) {
                                if (strM37040D.equals("select")) {
                                    htmlTreeBuilder.m36961q(this);
                                    return htmlTreeBuilder.m37097g("select");
                                }
                                if (!StringUtil2.m34194d(strM37040D, y.f38914H)) {
                                    return strM37040D.equals("script") ? htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InHead) : anythingElse(token2, htmlTreeBuilder);
                                }
                                htmlTreeBuilder.m36961q(this);
                                if (!htmlTreeBuilder.m36917I("select")) {
                                    return false;
                                }
                                htmlTreeBuilder.m37097g("select");
                                return htmlTreeBuilder.mo36942f(hVarM37014e);
                            }
                            if (htmlTreeBuilder.m37094a().m34784v0().equals("option")) {
                                htmlTreeBuilder.m37097g("option");
                            }
                            if (htmlTreeBuilder.m37094a().m34784v0().equals("optgroup")) {
                                htmlTreeBuilder.m37097g("optgroup");
                            }
                            htmlTreeBuilder.m36921M(hVarM37014e);
                        }
                        return true;
                    case 4:
                        String strM37040D2 = token2.m37013d().m37040D();
                        strM37040D2.hashCode();
                        switch (strM37040D2) {
                            case "option":
                                if (htmlTreeBuilder.m37094a().m34784v0().equals("option")) {
                                    htmlTreeBuilder.m36948j0();
                                } else {
                                    htmlTreeBuilder.m36961q(this);
                                }
                                return true;
                            case "select":
                                if (!htmlTreeBuilder.m36917I(strM37040D2)) {
                                    htmlTreeBuilder.m36961q(this);
                                    return false;
                                }
                                htmlTreeBuilder.m36952l0(strM37040D2);
                                htmlTreeBuilder.m36976x0();
                                return true;
                            case "optgroup":
                                if (htmlTreeBuilder.m37094a().m34784v0().equals("option") && htmlTreeBuilder.m36949k(htmlTreeBuilder.m37094a()) != null && htmlTreeBuilder.m36949k(htmlTreeBuilder.m37094a()).m34784v0().equals("optgroup")) {
                                    htmlTreeBuilder.m37097g("option");
                                }
                                if (htmlTreeBuilder.m37094a().m34784v0().equals("optgroup")) {
                                    htmlTreeBuilder.m36948j0();
                                } else {
                                    htmlTreeBuilder.m36961q(this);
                                }
                                return true;
                            default:
                                return anythingElse(token2, htmlTreeBuilder);
                        }
                    case 5:
                        Token2.c cVarM37010a = token2.m37010a();
                        if (cVarM37010a.m37025q().equals(HtmlTreeBuilderState.nullString)) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        htmlTreeBuilder.m36923O(cVarM37010a);
                        return true;
                    case 6:
                        if (!htmlTreeBuilder.m37094a().m34784v0().equals("html")) {
                            htmlTreeBuilder.m36961q(this);
                        }
                        return true;
                    default:
                        return anythingElse(token2, htmlTreeBuilder);
                }
            }
        };
        InSelect = htmlTreeBuilderState15;
        HtmlTreeBuilderState htmlTreeBuilderState16 = new HtmlTreeBuilderState("InSelectInTable", 16) { // from class: org.jsoup.parser.c.h
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37021l() && StringUtil2.m34194d(token2.m37014e().m37040D(), y.f38915I)) {
                    htmlTreeBuilder.m36961q(this);
                    htmlTreeBuilder.m37097g("select");
                    return htmlTreeBuilder.mo36942f(token2);
                }
                if (!token2.m37020k() || !StringUtil2.m34194d(token2.m37013d().m37040D(), y.f38915I)) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InSelect);
                }
                htmlTreeBuilder.m36961q(this);
                if (!htmlTreeBuilder.m36920L(token2.m37013d().m37040D())) {
                    return false;
                }
                htmlTreeBuilder.m37097g("select");
                return htmlTreeBuilder.mo36942f(token2);
            }
        };
        InSelectInTable = htmlTreeBuilderState16;
        HtmlTreeBuilderState htmlTreeBuilderState17 = new HtmlTreeBuilderState("AfterBody", 17) { // from class: org.jsoup.parser.c.i
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (token2.m37018i()) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("html")) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                if (token2.m37020k() && token2.m37013d().m37040D().equals("html")) {
                    if (htmlTreeBuilder.m36934Z()) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.AfterAfterBody);
                    return true;
                }
                if (token2.m37019j()) {
                    return true;
                }
                htmlTreeBuilder.m36961q(this);
                htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InBody);
                return htmlTreeBuilder.mo36942f(token2);
            }
        };
        AfterBody = htmlTreeBuilderState17;
        HtmlTreeBuilderState htmlTreeBuilderState18 = new HtmlTreeBuilderState("InFrameset", 18) { // from class: org.jsoup.parser.c.j
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                } else if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                } else {
                    if (token2.m37018i()) {
                        htmlTreeBuilder.m36961q(this);
                        return false;
                    }
                    if (token2.m37021l()) {
                        Token2.h hVarM37014e = token2.m37014e();
                        String strM37040D = hVarM37014e.m37040D();
                        strM37040D.hashCode();
                        switch (strM37040D) {
                            case "frameset":
                                htmlTreeBuilder.m36921M(hVarM37014e);
                                break;
                            case "html":
                                return htmlTreeBuilder.m36956n0(hVarM37014e, HtmlTreeBuilderState.InBody);
                            case "frame":
                                htmlTreeBuilder.m36925Q(hVarM37014e);
                                break;
                            case "noframes":
                                return htmlTreeBuilder.m36956n0(hVarM37014e, HtmlTreeBuilderState.InHead);
                            default:
                                htmlTreeBuilder.m36961q(this);
                                return false;
                        }
                    } else if (token2.m37020k() && token2.m37013d().m37040D().equals("frameset")) {
                        if (htmlTreeBuilder.m37094a().m34784v0().equals("html")) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        htmlTreeBuilder.m36948j0();
                        if (!htmlTreeBuilder.m36934Z() && !htmlTreeBuilder.m37094a().m34784v0().equals("frameset")) {
                            htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.AfterFrameset);
                        }
                    } else {
                        if (!token2.m37019j()) {
                            htmlTreeBuilder.m36961q(this);
                            return false;
                        }
                        if (!htmlTreeBuilder.m37094a().m34784v0().equals("html")) {
                            htmlTreeBuilder.m36961q(this);
                        }
                    }
                }
                return true;
            }
        };
        InFrameset = htmlTreeBuilderState18;
        HtmlTreeBuilderState htmlTreeBuilderState19 = new HtmlTreeBuilderState("AfterFrameset", 19) { // from class: org.jsoup.parser.c.l
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    return true;
                }
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (token2.m37018i()) {
                    htmlTreeBuilder.m36961q(this);
                    return false;
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("html")) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                if (token2.m37020k() && token2.m37013d().m37040D().equals("html")) {
                    htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.AfterAfterFrameset);
                    return true;
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("noframes")) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InHead);
                }
                if (token2.m37019j()) {
                    return true;
                }
                htmlTreeBuilder.m36961q(this);
                return false;
            }
        };
        AfterFrameset = htmlTreeBuilderState19;
        HtmlTreeBuilderState htmlTreeBuilderState20 = new HtmlTreeBuilderState("AfterAfterBody", 20) { // from class: org.jsoup.parser.c.m
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (token2.m37018i() || (token2.m37021l() && token2.m37014e().m37040D().equals("html"))) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                if (HtmlTreeBuilderState.isWhitespace(token2)) {
                    Element elementM36952l0 = htmlTreeBuilder.m36952l0("html");
                    htmlTreeBuilder.m36923O(token2.m37010a());
                    htmlTreeBuilder.f39016e.add(elementM36952l0);
                    htmlTreeBuilder.f39016e.add(elementM36952l0.m34750F0("body"));
                    return true;
                }
                if (token2.m37019j()) {
                    return true;
                }
                htmlTreeBuilder.m36961q(this);
                htmlTreeBuilder.m36911C0(HtmlTreeBuilderState.InBody);
                return htmlTreeBuilder.mo36942f(token2);
            }
        };
        AfterAfterBody = htmlTreeBuilderState20;
        HtmlTreeBuilderState htmlTreeBuilderState21 = new HtmlTreeBuilderState("AfterAfterFrameset", 21) { // from class: org.jsoup.parser.c.n
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                if (token2.m37017h()) {
                    htmlTreeBuilder.m36924P(token2.m37011b());
                    return true;
                }
                if (token2.m37018i() || HtmlTreeBuilderState.isWhitespace(token2) || (token2.m37021l() && token2.m37014e().m37040D().equals("html"))) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InBody);
                }
                if (token2.m37019j()) {
                    return true;
                }
                if (token2.m37021l() && token2.m37014e().m37040D().equals("noframes")) {
                    return htmlTreeBuilder.m36956n0(token2, HtmlTreeBuilderState.InHead);
                }
                htmlTreeBuilder.m36961q(this);
                return false;
            }
        };
        AfterAfterFrameset = htmlTreeBuilderState21;
        HtmlTreeBuilderState htmlTreeBuilderState22 = new HtmlTreeBuilderState("ForeignContent", 22) { // from class: org.jsoup.parser.c.o
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.HtmlTreeBuilderState
            public boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder) {
                return true;
            }
        };
        ForeignContent = htmlTreeBuilderState22;
        $VALUES = new HtmlTreeBuilderState[]{kVar, htmlTreeBuilderState, htmlTreeBuilderState2, htmlTreeBuilderState3, htmlTreeBuilderState4, htmlTreeBuilderState5, htmlTreeBuilderState6, htmlTreeBuilderState7, htmlTreeBuilderState8, htmlTreeBuilderState9, htmlTreeBuilderState10, htmlTreeBuilderState11, htmlTreeBuilderState12, htmlTreeBuilderState13, htmlTreeBuilderState14, htmlTreeBuilderState15, htmlTreeBuilderState16, htmlTreeBuilderState17, htmlTreeBuilderState18, htmlTreeBuilderState19, htmlTreeBuilderState20, htmlTreeBuilderState21, htmlTreeBuilderState22};
        nullString = String.valueOf((char) 0);
    }

    private HtmlTreeBuilderState(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRawtext(Token2.h hVar, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.f39014c.m37093v(TokeniserState.Rawtext);
        htmlTreeBuilder.m36941e0();
        htmlTreeBuilder.m36911C0(Text);
        htmlTreeBuilder.m36921M(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRcData(Token2.h hVar, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.f39014c.m37093v(TokeniserState.Rcdata);
        htmlTreeBuilder.m36941e0();
        htmlTreeBuilder.m36911C0(Text);
        htmlTreeBuilder.m36921M(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(Token2 token2) {
        if (token2.m37016g()) {
            return StringUtil2.m34196f(token2.m37010a().m37025q());
        }
        return false;
    }

    public static HtmlTreeBuilderState valueOf(String str) {
        return (HtmlTreeBuilderState) Enum.valueOf(HtmlTreeBuilderState.class, str);
    }

    public static HtmlTreeBuilderState[] values() {
        return (HtmlTreeBuilderState[]) $VALUES.clone();
    }

    public abstract boolean process(Token2 token2, HtmlTreeBuilder htmlTreeBuilder);

    public /* synthetic */ HtmlTreeBuilderState(String str, int i10, k kVar) {
        this(str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(String str) {
        return StringUtil2.m34196f(str);
    }
}
