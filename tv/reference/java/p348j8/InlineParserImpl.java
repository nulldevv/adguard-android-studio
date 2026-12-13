package p348j8;

import androidx.core.net.MailTo;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p358k8.AsteriskDelimiterProcessor;
import p358k8.UnderscoreDelimiterProcessor;
import p368l8.Escaping;
import p368l8.Html5Entities;
import p368l8.LinkScanner;
import p368l8.Parsing;
import p378m8.Code2;
import p378m8.HardLineBreak;
import p378m8.HtmlInline;
import p378m8.Image;
import p378m8.Link;
import p378m8.LinkReferenceDefinition;
import p378m8.Node2;
import p378m8.SoftLineBreak;
import p378m8.Text;
import p388n8.InlineParser;
import p388n8.InlineParserContext;
import p408p8.DelimiterProcessor;

/* JADX INFO: renamed from: j8.n, reason: use source file name */
/* JADX INFO: compiled from: InlineParserImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class InlineParserImpl implements InlineParser {

    /* JADX INFO: renamed from: i */
    public static final Pattern f16461i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");

    /* JADX INFO: renamed from: j */
    public static final Pattern f16462j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    /* JADX INFO: renamed from: k */
    public static final Pattern f16463k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    /* JADX INFO: renamed from: l */
    public static final Pattern f16464l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    /* JADX INFO: renamed from: m */
    public static final Pattern f16465m = Pattern.compile("`+");

    /* JADX INFO: renamed from: n */
    public static final Pattern f16466n = Pattern.compile("^`+");

    /* JADX INFO: renamed from: o */
    public static final Pattern f16467o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");

    /* JADX INFO: renamed from: p */
    public static final Pattern f16468p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");

    /* JADX INFO: renamed from: q */
    public static final Pattern f16469q = Pattern.compile("^ *(?:\n *)?");

    /* JADX INFO: renamed from: r */
    public static final Pattern f16470r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");

    /* JADX INFO: renamed from: s */
    public static final Pattern f16471s = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: t */
    public static final Pattern f16472t = Pattern.compile(" *$");

    /* JADX INFO: renamed from: a */
    public final BitSet f16473a;

    /* JADX INFO: renamed from: b */
    public final BitSet f16474b;

    /* JADX INFO: renamed from: c */
    public final Map<Character, DelimiterProcessor> f16475c;

    /* JADX INFO: renamed from: d */
    public final InlineParserContext f16476d;

    /* JADX INFO: renamed from: e */
    public String f16477e;

    /* JADX INFO: renamed from: f */
    public int f16478f;

    /* JADX INFO: renamed from: g */
    public Delimiter f16479g;

    /* JADX INFO: renamed from: h */
    public Bracket f16480h;

    /* JADX INFO: renamed from: j8.n$a */
    /* JADX INFO: compiled from: InlineParserImpl.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f16481a;

        /* JADX INFO: renamed from: b */
        public final boolean f16482b;

        /* JADX INFO: renamed from: c */
        public final boolean f16483c;

        public a(int i9, boolean z9, boolean z10) {
            this.f16481a = i9;
            this.f16483c = z9;
            this.f16482b = z10;
        }
    }

    public InlineParserImpl(InlineParserContext inlineParserContext) {
        Map<Character, DelimiterProcessor> mapM19105f = m19105f(inlineParserContext.mo19101b());
        this.f16475c = mapM19105f;
        BitSet bitSetM19104e = m19104e(mapM19105f.keySet());
        this.f16474b = bitSetM19104e;
        this.f16473a = m19106g(bitSetM19104e);
        this.f16476d = inlineParserContext;
    }

    /* JADX INFO: renamed from: c */
    public static void m19102c(char c9, DelimiterProcessor delimiterProcessor, Map<Character, DelimiterProcessor> map) {
        if (map.put(Character.valueOf(c9), delimiterProcessor) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c9 + "'");
    }

    /* JADX INFO: renamed from: d */
    public static void m19103d(Iterable<DelimiterProcessor> iterable, Map<Character, DelimiterProcessor> map) {
        StaggeredDelimiterProcessor staggeredDelimiterProcessor;
        for (DelimiterProcessor delimiterProcessor : iterable) {
            char cMo19165e = delimiterProcessor.mo19165e();
            char cMo19162b = delimiterProcessor.mo19162b();
            if (cMo19165e == cMo19162b) {
                DelimiterProcessor delimiterProcessor2 = map.get(Character.valueOf(cMo19165e));
                if (delimiterProcessor2 == null || delimiterProcessor2.mo19165e() != delimiterProcessor2.mo19162b()) {
                    m19102c(cMo19165e, delimiterProcessor, map);
                } else {
                    if (delimiterProcessor2 instanceof StaggeredDelimiterProcessor) {
                        staggeredDelimiterProcessor = (StaggeredDelimiterProcessor) delimiterProcessor2;
                    } else {
                        StaggeredDelimiterProcessor staggeredDelimiterProcessor2 = new StaggeredDelimiterProcessor(cMo19165e);
                        staggeredDelimiterProcessor2.m19166f(delimiterProcessor2);
                        staggeredDelimiterProcessor = staggeredDelimiterProcessor2;
                    }
                    staggeredDelimiterProcessor.m19166f(delimiterProcessor);
                    map.put(Character.valueOf(cMo19165e), staggeredDelimiterProcessor);
                }
            } else {
                m19102c(cMo19165e, delimiterProcessor, map);
                m19102c(cMo19162b, delimiterProcessor, map);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static BitSet m19104e(Set<Character> set) {
        BitSet bitSet = new BitSet();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().charValue());
        }
        return bitSet;
    }

    /* JADX INFO: renamed from: f */
    public static Map<Character, DelimiterProcessor> m19105f(List<DelimiterProcessor> list) {
        HashMap map = new HashMap();
        m19103d(Arrays.asList(new AsteriskDelimiterProcessor(), new UnderscoreDelimiterProcessor()), map);
        m19103d(list, map);
        return map;
    }

    /* JADX INFO: renamed from: g */
    public static BitSet m19106g(BitSet bitSet) {
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        return bitSet2;
    }

    /* JADX INFO: renamed from: A */
    public final Node2 m19107A() {
        int i9 = this.f16478f;
        int length = this.f16477e.length();
        while (true) {
            int i10 = this.f16478f;
            if (i10 == length || this.f16473a.get(this.f16477e.charAt(i10))) {
                break;
            }
            this.f16478f++;
        }
        int i11 = this.f16478f;
        if (i9 != i11) {
            return m19119M(this.f16477e, i9, i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final char m19108B() {
        if (this.f16478f < this.f16477e.length()) {
            return this.f16477e.charAt(this.f16478f);
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: C */
    public final void m19109C(Delimiter delimiter) {
        boolean z9;
        HashMap map = new HashMap();
        Delimiter delimiter2 = this.f16479g;
        while (delimiter2 != null) {
            Delimiter delimiter3 = delimiter2.f16424e;
            if (delimiter3 == delimiter) {
                break;
            } else {
                delimiter2 = delimiter3;
            }
        }
        while (delimiter2 != null) {
            char c9 = delimiter2.f16421b;
            DelimiterProcessor delimiterProcessor = this.f16475c.get(Character.valueOf(c9));
            if (!delimiter2.f16423d || delimiterProcessor == null) {
                delimiter2 = delimiter2.f16425f;
            } else {
                char cMo19165e = delimiterProcessor.mo19165e();
                Delimiter delimiter4 = delimiter2.f16424e;
                int iMo19164d = 0;
                boolean z10 = false;
                while (true) {
                    if (delimiter4 == null || delimiter4 == delimiter || delimiter4 == map.get(Character.valueOf(c9))) {
                        z9 = z10;
                        z10 = false;
                        break;
                    }
                    if (delimiter4.f16422c && delimiter4.f16421b == cMo19165e) {
                        iMo19164d = delimiterProcessor.mo19164d(delimiter4, delimiter2);
                        z10 = true;
                        if (iMo19164d > 0) {
                            z9 = true;
                            break;
                        }
                    }
                    delimiter4 = delimiter4.f16424e;
                }
                if (z10) {
                    Text text = delimiter4.f16420a;
                    Text text2 = delimiter2.f16420a;
                    delimiter4.f16426g -= iMo19164d;
                    delimiter2.f16426g -= iMo19164d;
                    text.m21728n(text.m21727m().substring(0, text.m21727m().length() - iMo19164d));
                    text2.m21728n(text2.m21727m().substring(0, text2.m21727m().length() - iMo19164d));
                    m19113G(delimiter4, delimiter2);
                    m19125k(text, text2);
                    delimiterProcessor.mo19161a(text, text2, iMo19164d);
                    if (delimiter4.f16426g == 0) {
                        m19111E(delimiter4);
                    }
                    if (delimiter2.f16426g == 0) {
                        Delimiter delimiter5 = delimiter2.f16425f;
                        m19111E(delimiter2);
                        delimiter2 = delimiter5;
                    }
                } else {
                    if (!z9) {
                        map.put(Character.valueOf(c9), delimiter2.f16424e);
                        if (!delimiter2.f16422c) {
                            m19112F(delimiter2);
                        }
                    }
                    delimiter2 = delimiter2.f16425f;
                }
            }
        }
        while (true) {
            Delimiter delimiter6 = this.f16479g;
            if (delimiter6 == null || delimiter6 == delimiter) {
                return;
            } else {
                m19112F(delimiter6);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m19110D(Delimiter delimiter) {
        Delimiter delimiter2 = delimiter.f16424e;
        if (delimiter2 != null) {
            delimiter2.f16425f = delimiter.f16425f;
        }
        Delimiter delimiter3 = delimiter.f16425f;
        if (delimiter3 == null) {
            this.f16479g = delimiter2;
        } else {
            delimiter3.f16424e = delimiter2;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m19111E(Delimiter delimiter) {
        delimiter.f16420a.m21722l();
        m19110D(delimiter);
    }

    /* JADX INFO: renamed from: F */
    public final void m19112F(Delimiter delimiter) {
        m19110D(delimiter);
    }

    /* JADX INFO: renamed from: G */
    public final void m19113G(Delimiter delimiter, Delimiter delimiter2) {
        Delimiter delimiter3 = delimiter2.f16424e;
        while (delimiter3 != null && delimiter3 != delimiter) {
            Delimiter delimiter4 = delimiter3.f16424e;
            m19112F(delimiter3);
            delimiter3 = delimiter4;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m19114H() {
        this.f16480h = this.f16480h.f16416d;
    }

    /* JADX INFO: renamed from: I */
    public void m19115I(String str) {
        this.f16477e = str;
        this.f16478f = 0;
        this.f16479g = null;
        this.f16480h = null;
    }

    /* JADX INFO: renamed from: J */
    public final a m19116J(DelimiterProcessor delimiterProcessor, char c9) {
        boolean z9;
        int i9 = this.f16478f;
        boolean z10 = false;
        int i10 = 0;
        while (m19108B() == c9) {
            i10++;
            this.f16478f++;
        }
        if (i10 < delimiterProcessor.mo19163c()) {
            this.f16478f = i9;
            return null;
        }
        String strSubstring = i9 == 0 ? "\n" : this.f16477e.substring(i9 - 1, i9);
        char cM19108B = m19108B();
        String strValueOf = cM19108B != 0 ? String.valueOf(cM19108B) : "\n";
        Pattern pattern = f16461i;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = f16470r;
        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
        boolean zMatches3 = pattern.matcher(strValueOf).matches();
        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
        boolean z11 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
        boolean z12 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
        if (c9 == '_') {
            z9 = z11 && (!z12 || zMatches);
            if (z12 && (!z11 || zMatches3)) {
                z10 = true;
            }
        } else {
            boolean z13 = z11 && c9 == delimiterProcessor.mo19165e();
            if (z12 && c9 == delimiterProcessor.mo19162b()) {
                z10 = true;
            }
            z9 = z13;
        }
        this.f16478f = i9;
        return new a(i10, z9, z10);
    }

    /* JADX INFO: renamed from: K */
    public final void m19117K() {
        m19122h(f16469q);
    }

    /* JADX INFO: renamed from: L */
    public final Text m19118L(String str) {
        return new Text(str);
    }

    /* JADX INFO: renamed from: M */
    public final Text m19119M(String str, int i9, int i10) {
        return new Text(str.substring(i9, i10));
    }

    @Override // p388n8.InlineParser
    /* JADX INFO: renamed from: a */
    public void mo19120a(String str, Node2 node2) {
        m19115I(str.trim());
        Node2 node2M19135u = null;
        while (true) {
            node2M19135u = m19135u(node2M19135u);
            if (node2M19135u == null) {
                m19109C(null);
                m19123i(node2);
                return;
            }
            node2.m21715b(node2M19135u);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19121b(Bracket bracket) {
        Bracket bracket2 = this.f16480h;
        if (bracket2 != null) {
            bracket2.f16419g = true;
        }
        this.f16480h = bracket;
    }

    /* JADX INFO: renamed from: h */
    public final String m19122h(Pattern pattern) {
        if (this.f16478f >= this.f16477e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f16477e);
        matcher.region(this.f16478f, this.f16477e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f16478f = matcher.end();
        return matcher.group();
    }

    /* JADX INFO: renamed from: i */
    public final void m19123i(Node2 node2) {
        if (node2.m21716c() == node2.m21717d()) {
            return;
        }
        m19126l(node2.m21716c(), node2.m21717d());
    }

    /* JADX INFO: renamed from: j */
    public final void m19124j(Text text, Text text2, int i9) {
        if (text == null || text2 == null || text == text2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i9);
        sb.append(text.m21727m());
        Node2 node2M21718e = text.m21718e();
        Node2 node2M21718e2 = text2.m21718e();
        while (node2M21718e != node2M21718e2) {
            sb.append(((Text) node2M21718e).m21727m());
            Node2 node2M21718e3 = node2M21718e.m21718e();
            node2M21718e.m21722l();
            node2M21718e = node2M21718e3;
        }
        text.m21728n(sb.toString());
    }

    /* JADX INFO: renamed from: k */
    public final void m19125k(Node2 node2, Node2 node3) {
        if (node2 == node3 || node2.m21718e() == node3) {
            return;
        }
        m19126l(node2.m21718e(), node3.m21719g());
    }

    /* JADX INFO: renamed from: l */
    public final void m19126l(Node2 node2, Node2 node3) {
        Text text = null;
        Text text2 = null;
        int length = 0;
        while (node2 != null) {
            if (node2 instanceof Text) {
                text2 = (Text) node2;
                if (text == null) {
                    text = text2;
                }
                length += text2.m21727m().length();
            } else {
                m19124j(text, text2, length);
                text = null;
                text2 = null;
                length = 0;
            }
            if (node2 == node3) {
                break;
            } else {
                node2 = node2.m21718e();
            }
        }
        m19124j(text, text2, length);
    }

    /* JADX INFO: renamed from: m */
    public final Node2 m19127m() {
        String strM19122h = m19122h(f16467o);
        if (strM19122h != null) {
            String strSubstring = strM19122h.substring(1, strM19122h.length() - 1);
            Link link = new Link(MailTo.MAILTO_SCHEME + strSubstring, null);
            link.m21715b(new Text(strSubstring));
            return link;
        }
        String strM19122h2 = m19122h(f16468p);
        if (strM19122h2 == null) {
            return null;
        }
        String strSubstring2 = strM19122h2.substring(1, strM19122h2.length() - 1);
        Link link2 = new Link(strSubstring2, null);
        link2.m21715b(new Text(strSubstring2));
        return link2;
    }

    /* JADX INFO: renamed from: n */
    public final Node2 m19128n() {
        this.f16478f++;
        if (m19108B() == '\n') {
            HardLineBreak hardLineBreak = new HardLineBreak();
            this.f16478f++;
            return hardLineBreak;
        }
        if (this.f16478f < this.f16477e.length()) {
            Pattern pattern = f16463k;
            String str = this.f16477e;
            int i9 = this.f16478f;
            if (pattern.matcher(str.substring(i9, i9 + 1)).matches()) {
                String str2 = this.f16477e;
                int i10 = this.f16478f;
                Text textM19119M = m19119M(str2, i10, i10 + 1);
                this.f16478f++;
                return textM19119M;
            }
        }
        return m19118L("\\");
    }

    /* JADX INFO: renamed from: o */
    public final Node2 m19129o() {
        String strM19122h;
        String strM19122h2 = m19122h(f16466n);
        if (strM19122h2 == null) {
            return null;
        }
        int i9 = this.f16478f;
        do {
            strM19122h = m19122h(f16465m);
            if (strM19122h == null) {
                this.f16478f = i9;
                return m19118L(strM19122h2);
            }
        } while (!strM19122h.equals(strM19122h2));
        Code2 code2 = new Code2();
        String strReplace = this.f16477e.substring(i9, this.f16478f - strM19122h2.length()).replace('\n', ' ');
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && Parsing.m21151e(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        code2.m21690n(strReplace);
        return code2;
    }

    /* JADX INFO: renamed from: p */
    public final Node2 m19130p() {
        int i9 = this.f16478f;
        this.f16478f = i9 + 1;
        if (m19108B() != '[') {
            return m19118L("!");
        }
        this.f16478f++;
        Text textM19118L = m19118L("![");
        m19121b(Bracket.m19053a(textM19118L, i9 + 1, this.f16480h, this.f16479g));
        return textM19118L;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX INFO: renamed from: q */
    public final Node2 m19131q() {
        boolean z9;
        String strM21710m;
        String strM21712o;
        boolean z10 = true;
        int i9 = this.f16478f + 1;
        this.f16478f = i9;
        Bracket bracket = this.f16480h;
        if (bracket == null) {
            return m19118L("]");
        }
        if (!bracket.f16418f) {
            m19114H();
            return m19118L("]");
        }
        String strSubstring = null;
        if (m19108B() == '(') {
            this.f16478f++;
            m19117K();
            strM21710m = m19136v();
            if (strM21710m != null) {
                m19117K();
                Pattern pattern = f16471s;
                String str = this.f16477e;
                int i10 = this.f16478f;
                if (pattern.matcher(str.substring(i10 - 1, i10)).matches()) {
                    strM21712o = m19138x();
                    m19117K();
                } else {
                    strM21712o = null;
                }
                if (m19108B() == ')') {
                    this.f16478f++;
                    z9 = true;
                } else {
                    this.f16478f = i9;
                    z9 = false;
                }
            } else {
                z9 = false;
                strM21712o = null;
            }
        } else {
            z9 = false;
            strM21710m = null;
            strM21712o = null;
        }
        if (z9) {
            z10 = z9;
        } else {
            int i11 = this.f16478f;
            m19137w();
            int i12 = this.f16478f - i11;
            if (i12 > 2) {
                strSubstring = this.f16477e.substring(i11, i12 + i11);
            } else if (!bracket.f16419g) {
                strSubstring = this.f16477e.substring(bracket.f16414b, i9);
            }
            if (strSubstring != null) {
                LinkReferenceDefinition linkReferenceDefinitionMo19100a = this.f16476d.mo19100a(Escaping.m21136c(strSubstring));
                if (linkReferenceDefinitionMo19100a != null) {
                    strM21710m = linkReferenceDefinitionMo19100a.m21710m();
                    strM21712o = linkReferenceDefinitionMo19100a.m21712o();
                } else {
                    z10 = z9;
                }
            } else {
                z10 = z9;
            }
        }
        if (!z10) {
            this.f16478f = i9;
            m19114H();
            return m19118L("]");
        }
        Node2 image = bracket.f16415c ? new Image(strM21710m, strM21712o) : new Link(strM21710m, strM21712o);
        Node2 node2M21718e = bracket.f16413a.m21718e();
        while (node2M21718e != null) {
            Node2 node2M21718e2 = node2M21718e.m21718e();
            image.m21715b(node2M21718e);
            node2M21718e = node2M21718e2;
        }
        m19109C(bracket.f16417e);
        m19123i(image);
        bracket.f16413a.m21722l();
        m19114H();
        if (!bracket.f16415c) {
            for (Bracket bracket2 = this.f16480h; bracket2 != null; bracket2 = bracket2.f16416d) {
                if (!bracket2.f16415c) {
                    bracket2.f16418f = false;
                }
            }
        }
        return image;
    }

    /* JADX INFO: renamed from: r */
    public final Node2 m19132r(DelimiterProcessor delimiterProcessor, char c9) {
        a aVarM19116J = m19116J(delimiterProcessor, c9);
        if (aVarM19116J == null) {
            return null;
        }
        int i9 = aVarM19116J.f16481a;
        int i10 = this.f16478f;
        int i11 = i10 + i9;
        this.f16478f = i11;
        Text textM19119M = m19119M(this.f16477e, i10, i11);
        Delimiter delimiter = new Delimiter(textM19119M, c9, aVarM19116J.f16483c, aVarM19116J.f16482b, this.f16479g);
        this.f16479g = delimiter;
        delimiter.f16426g = i9;
        delimiter.f16427h = i9;
        Delimiter delimiter2 = delimiter.f16424e;
        if (delimiter2 != null) {
            delimiter2.f16425f = delimiter;
        }
        return textM19119M;
    }

    /* JADX INFO: renamed from: s */
    public final Node2 m19133s() {
        String strM19122h = m19122h(f16464l);
        if (strM19122h != null) {
            return m19118L(Html5Entities.m21140a(strM19122h));
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final Node2 m19134t() {
        String strM19122h = m19122h(f16462j);
        if (strM19122h == null) {
            return null;
        }
        HtmlInline htmlInline = new HtmlInline();
        htmlInline.m21704m(strM19122h);
        return htmlInline;
    }

    /* JADX INFO: renamed from: u */
    public final Node2 m19135u(Node2 node2) {
        Node2 node2M19139y;
        char cM19108B = m19108B();
        if (cM19108B == 0) {
            return null;
        }
        if (cM19108B == '\n') {
            node2M19139y = m19139y(node2);
        } else if (cM19108B == '!') {
            node2M19139y = m19130p();
        } else if (cM19108B == '&') {
            node2M19139y = m19133s();
        } else if (cM19108B == '<') {
            node2M19139y = m19127m();
            if (node2M19139y == null) {
                node2M19139y = m19134t();
            }
        } else if (cM19108B != '`') {
            switch (cM19108B) {
                case '[':
                    node2M19139y = m19140z();
                    break;
                case '\\':
                    node2M19139y = m19128n();
                    break;
                case ']':
                    node2M19139y = m19131q();
                    break;
                default:
                    node2M19139y = !this.f16474b.get(cM19108B) ? m19107A() : m19132r(this.f16475c.get(Character.valueOf(cM19108B)), cM19108B);
                    break;
            }
        } else {
            node2M19139y = m19129o();
        }
        if (node2M19139y != null) {
            return node2M19139y;
        }
        this.f16478f++;
        return m19118L(String.valueOf(cM19108B));
    }

    /* JADX INFO: renamed from: v */
    public final String m19136v() {
        int iM21142a = LinkScanner.m21142a(this.f16477e, this.f16478f);
        if (iM21142a == -1) {
            return null;
        }
        String strSubstring = m19108B() == '<' ? this.f16477e.substring(this.f16478f + 1, iM21142a - 1) : this.f16477e.substring(this.f16478f, iM21142a);
        this.f16478f = iM21142a;
        return Escaping.m21138e(strSubstring);
    }

    /* JADX INFO: renamed from: w */
    public int m19137w() {
        if (this.f16478f < this.f16477e.length() && this.f16477e.charAt(this.f16478f) == '[') {
            int i9 = this.f16478f + 1;
            int iM21144c = LinkScanner.m21144c(this.f16477e, i9);
            int i10 = iM21144c - i9;
            if (iM21144c != -1 && i10 <= 999 && iM21144c < this.f16477e.length() && this.f16477e.charAt(iM21144c) == ']') {
                this.f16478f = iM21144c + 1;
                return i10 + 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public final String m19138x() {
        int iM21145d = LinkScanner.m21145d(this.f16477e, this.f16478f);
        if (iM21145d == -1) {
            return null;
        }
        String strSubstring = this.f16477e.substring(this.f16478f + 1, iM21145d - 1);
        this.f16478f = iM21145d;
        return Escaping.m21138e(strSubstring);
    }

    /* JADX INFO: renamed from: y */
    public final Node2 m19139y(Node2 node2) {
        this.f16478f++;
        if (node2 instanceof Text) {
            Text text = (Text) node2;
            if (text.m21727m().endsWith(" ")) {
                String strM21727m = text.m21727m();
                Matcher matcher = f16472t.matcher(strM21727m);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    text.m21728n(strM21727m.substring(0, strM21727m.length() - iEnd));
                }
                return iEnd >= 2 ? new HardLineBreak() : new SoftLineBreak();
            }
        }
        return new SoftLineBreak();
    }

    /* JADX INFO: renamed from: z */
    public final Node2 m19140z() {
        int i9 = this.f16478f;
        this.f16478f = i9 + 1;
        Text textM19118L = m19118L("[");
        m19121b(Bracket.m19054b(textM19118L, i9, this.f16480h, this.f16479g));
        return textM19118L;
    }
}
