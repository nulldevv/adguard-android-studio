package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import java.util.Map;
import p380j9.Validate;
import p391k9.Normalizer;

/* JADX INFO: renamed from: org.jsoup.parser.h, reason: use source file name */
/* JADX INFO: compiled from: Tag.java */
/* JADX INFO: loaded from: classes3.dex */
public class Tag implements Cloneable {

    /* JADX INFO: renamed from: q */
    public static final Map<String, Tag> f38955q = new HashMap();

    /* JADX INFO: renamed from: r */
    public static final String[] f38956r;

    /* JADX INFO: renamed from: s */
    public static final String[] f38957s;

    /* JADX INFO: renamed from: t */
    public static final String[] f38958t;

    /* JADX INFO: renamed from: u */
    public static final String[] f38959u;

    /* JADX INFO: renamed from: v */
    public static final String[] f38960v;

    /* JADX INFO: renamed from: w */
    public static final String[] f38961w;

    /* JADX INFO: renamed from: x */
    public static final String[] f38962x;

    /* JADX INFO: renamed from: e */
    public String f38963e;

    /* JADX INFO: renamed from: i */
    public String f38964i;

    /* JADX INFO: renamed from: j */
    public boolean f38965j = true;

    /* JADX INFO: renamed from: k */
    public boolean f38966k = true;

    /* JADX INFO: renamed from: l */
    public boolean f38967l = false;

    /* JADX INFO: renamed from: m */
    public boolean f38968m = false;

    /* JADX INFO: renamed from: n */
    public boolean f38969n = false;

    /* JADX INFO: renamed from: o */
    public boolean f38970o = false;

    /* JADX INFO: renamed from: p */
    public boolean f38971p = false;

    static {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", TypedValues.Attributes.S_FRAME, "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center"};
        f38956r = strArr;
        f38957s = new String[]{"object", "base", "font", "tt", IntegerTokenConverter.CONVERTER_KEY, "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s"};
        f38958t = new String[]{"meta", "link", "base", TypedValues.Attributes.S_FRAME, "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        f38959u = new String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
        f38960v = new String[]{"pre", "plaintext", "title", "textarea"};
        f38961w = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        f38962x = new String[]{"input", "keygen", "object", "select", "textarea"};
        for (String str : strArr) {
            m36994l(new Tag(str));
        }
        for (String str2 : f38957s) {
            Tag tag = new Tag(str2);
            tag.f38965j = false;
            tag.f38966k = false;
            m36994l(tag);
        }
        for (String str3 : f38958t) {
            Tag tag2 = f38955q.get(str3);
            Validate.m33220j(tag2);
            tag2.f38967l = true;
        }
        for (String str4 : f38959u) {
            Tag tag3 = f38955q.get(str4);
            Validate.m33220j(tag3);
            tag3.f38966k = false;
        }
        for (String str5 : f38960v) {
            Tag tag4 = f38955q.get(str5);
            Validate.m33220j(tag4);
            tag4.f38969n = true;
        }
        for (String str6 : f38961w) {
            Tag tag5 = f38955q.get(str6);
            Validate.m33220j(tag5);
            tag5.f38970o = true;
        }
        for (String str7 : f38962x) {
            Tag tag6 = f38955q.get(str7);
            Validate.m33220j(tag6);
            tag6.f38971p = true;
        }
    }

    public Tag(String str) {
        this.f38963e = str;
        this.f38964i = Normalizer.m34188a(str);
    }

    /* JADX INFO: renamed from: l */
    public static void m36994l(Tag tag) {
        f38955q.put(tag.f38963e, tag);
    }

    /* JADX INFO: renamed from: n */
    public static Tag m36995n(String str) {
        return m36996o(str, ParseSettings.f38949d);
    }

    /* JADX INFO: renamed from: o */
    public static Tag m36996o(String str, ParseSettings parseSettings) {
        Validate.m33220j(str);
        Map<String, Tag> map = f38955q;
        Tag tag = map.get(str);
        if (tag != null) {
            return tag;
        }
        String strM36985c = parseSettings.m36985c(str);
        Validate.m33218h(strM36985c);
        String strM34188a = Normalizer.m34188a(strM36985c);
        Tag tag2 = map.get(strM34188a);
        if (tag2 == null) {
            Tag tag3 = new Tag(strM36985c);
            tag3.f38965j = false;
            return tag3;
        }
        if (!parseSettings.m36987e() || strM36985c.equals(strM34188a)) {
            return tag2;
        }
        Tag tagClone = tag2.clone();
        tagClone.f38963e = strM36985c;
        return tagClone;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Tag clone() {
        try {
            return (Tag) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m36998b() {
        return this.f38966k;
    }

    /* JADX INFO: renamed from: c */
    public String m36999c() {
        return this.f38963e;
    }

    /* JADX INFO: renamed from: d */
    public boolean m37000d() {
        return this.f38965j;
    }

    /* JADX INFO: renamed from: e */
    public boolean m37001e() {
        return this.f38967l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return this.f38963e.equals(tag.f38963e) && this.f38967l == tag.f38967l && this.f38966k == tag.f38966k && this.f38965j == tag.f38965j && this.f38969n == tag.f38969n && this.f38968m == tag.f38968m && this.f38970o == tag.f38970o && this.f38971p == tag.f38971p;
    }

    /* JADX INFO: renamed from: f */
    public boolean m37002f() {
        return this.f38970o;
    }

    /* JADX INFO: renamed from: g */
    public boolean m37003g() {
        return !this.f38965j;
    }

    /* JADX INFO: renamed from: h */
    public boolean m37004h() {
        return f38955q.containsKey(this.f38963e);
    }

    public int hashCode() {
        return (((((((((((((this.f38963e.hashCode() * 31) + (this.f38965j ? 1 : 0)) * 31) + (this.f38966k ? 1 : 0)) * 31) + (this.f38967l ? 1 : 0)) * 31) + (this.f38968m ? 1 : 0)) * 31) + (this.f38969n ? 1 : 0)) * 31) + (this.f38970o ? 1 : 0)) * 31) + (this.f38971p ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m37005i() {
        return this.f38967l || this.f38968m;
    }

    /* JADX INFO: renamed from: j */
    public String m37006j() {
        return this.f38964i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m37007k() {
        return this.f38969n;
    }

    /* JADX INFO: renamed from: m */
    public Tag m37008m() {
        this.f38968m = true;
        return this;
    }

    public String toString() {
        return this.f38963e;
    }
}
