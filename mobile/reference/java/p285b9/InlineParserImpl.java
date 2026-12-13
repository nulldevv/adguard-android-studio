package p285b9;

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
import p296c9.AsteriskDelimiterProcessor;
import p296c9.UnderscoreDelimiterProcessor;
import p314d9.Escaping;
import p314d9.Html5Entities;
import p314d9.LinkScanner;
import p314d9.Parsing;
import p325e9.Code2;
import p325e9.HardLineBreak;
import p325e9.HtmlInline;
import p325e9.Image;
import p325e9.Link;
import p325e9.LinkReferenceDefinition;
import p325e9.Node2;
import p325e9.SoftLineBreak;
import p325e9.Text;
import p336f9.InlineParser;
import p336f9.InlineParserContext;
import p358h9.DelimiterProcessor;

/* JADX INFO: renamed from: b9.n, reason: use source file name */
/* JADX INFO: compiled from: InlineParserImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class InlineParserImpl implements InlineParser {

    /* JADX INFO: renamed from: i */
    public static final Pattern f14496i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");

    /* JADX INFO: renamed from: j */
    public static final Pattern f14497j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    /* JADX INFO: renamed from: k */
    public static final Pattern f14498k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    /* JADX INFO: renamed from: l */
    public static final Pattern f14499l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    /* JADX INFO: renamed from: m */
    public static final Pattern f14500m = Pattern.compile("`+");

    /* JADX INFO: renamed from: n */
    public static final Pattern f14501n = Pattern.compile("^`+");

    /* JADX INFO: renamed from: o */
    public static final Pattern f14502o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");

    /* JADX INFO: renamed from: p */
    public static final Pattern f14503p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");

    /* JADX INFO: renamed from: q */
    public static final Pattern f14504q = Pattern.compile("^ *(?:\n *)?");

    /* JADX INFO: renamed from: r */
    public static final Pattern f14505r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");

    /* JADX INFO: renamed from: s */
    public static final Pattern f14506s = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: t */
    public static final Pattern f14507t = Pattern.compile(" *$");

    /* JADX INFO: renamed from: a */
    public final BitSet f14508a;

    /* JADX INFO: renamed from: b */
    public final BitSet f14509b;

    /* JADX INFO: renamed from: c */
    public final Map<Character, DelimiterProcessor> f14510c;

    /* JADX INFO: renamed from: d */
    public final InlineParserContext f14511d;

    /* JADX INFO: renamed from: e */
    public String f14512e;

    /* JADX INFO: renamed from: f */
    public int f14513f;

    /* JADX INFO: renamed from: g */
    public Delimiter f14514g;

    /* JADX INFO: renamed from: h */
    public Bracket f14515h;

    /* JADX INFO: renamed from: b9.n$a */
    /* JADX INFO: compiled from: InlineParserImpl.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f14516a;

        /* JADX INFO: renamed from: b */
        public final boolean f14517b;

        /* JADX INFO: renamed from: c */
        public final boolean f14518c;

        public a(int i10, boolean z9, boolean z10) {
            this.f14516a = i10;
            this.f14518c = z9;
            this.f14517b = z10;
        }
    }

    public InlineParserImpl(InlineParserContext inlineParserContext) {
        Map<Character, DelimiterProcessor> mapM15948f = m15948f(inlineParserContext.mo15944b());
        this.f14510c = mapM15948f;
        BitSet bitSetM15947e = m15947e(mapM15948f.keySet());
        this.f14509b = bitSetM15947e;
        this.f14508a = m15949g(bitSetM15947e);
        this.f14511d = inlineParserContext;
    }

    /* JADX INFO: renamed from: c */
    public static void m15945c(char c10, DelimiterProcessor delimiterProcessor, Map<Character, DelimiterProcessor> map) {
        if (map.put(Character.valueOf(c10), delimiterProcessor) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c10 + "'");
    }

    /* JADX INFO: renamed from: d */
    public static void m15946d(Iterable<DelimiterProcessor> iterable, Map<Character, DelimiterProcessor> map) {
        StaggeredDelimiterProcessor staggeredDelimiterProcessor;
        for (DelimiterProcessor delimiterProcessor : iterable) {
            char cMo16008e = delimiterProcessor.mo16008e();
            char cMo16005b = delimiterProcessor.mo16005b();
            if (cMo16008e == cMo16005b) {
                DelimiterProcessor delimiterProcessor2 = map.get(Character.valueOf(cMo16008e));
                if (delimiterProcessor2 == null || delimiterProcessor2.mo16008e() != delimiterProcessor2.mo16005b()) {
                    m15945c(cMo16008e, delimiterProcessor, map);
                } else {
                    if (delimiterProcessor2 instanceof StaggeredDelimiterProcessor) {
                        staggeredDelimiterProcessor = (StaggeredDelimiterProcessor) delimiterProcessor2;
                    } else {
                        StaggeredDelimiterProcessor staggeredDelimiterProcessor2 = new StaggeredDelimiterProcessor(cMo16008e);
                        staggeredDelimiterProcessor2.m16009f(delimiterProcessor2);
                        staggeredDelimiterProcessor = staggeredDelimiterProcessor2;
                    }
                    staggeredDelimiterProcessor.m16009f(delimiterProcessor);
                    map.put(Character.valueOf(cMo16008e), staggeredDelimiterProcessor);
                }
            } else {
                m15945c(cMo16008e, delimiterProcessor, map);
                m15945c(cMo16005b, delimiterProcessor, map);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static BitSet m15947e(Set<Character> set) {
        BitSet bitSet = new BitSet();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().charValue());
        }
        return bitSet;
    }

    /* JADX INFO: renamed from: f */
    public static Map<Character, DelimiterProcessor> m15948f(List<DelimiterProcessor> list) {
        HashMap map = new HashMap();
        m15946d(Arrays.asList(new AsteriskDelimiterProcessor(), new UnderscoreDelimiterProcessor()), map);
        m15946d(list, map);
        return map;
    }

    /* JADX INFO: renamed from: g */
    public static BitSet m15949g(BitSet bitSet) {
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
    public final Node2 m15950A() {
        int i10 = this.f14513f;
        int length = this.f14512e.length();
        while (true) {
            int i11 = this.f14513f;
            if (i11 == length || this.f14508a.get(this.f14512e.charAt(i11))) {
                break;
            }
            this.f14513f++;
        }
        int i12 = this.f14513f;
        if (i10 != i12) {
            return m15962M(this.f14512e, i10, i12);
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final char m15951B() {
        if (this.f14513f < this.f14512e.length()) {
            return this.f14512e.charAt(this.f14513f);
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: C */
    public final void m15952C(Delimiter delimiter) {
        boolean z9;
        HashMap map = new HashMap();
        Delimiter delimiter2 = this.f14514g;
        while (delimiter2 != null) {
            Delimiter delimiter3 = delimiter2.f14459e;
            if (delimiter3 == delimiter) {
                break;
            } else {
                delimiter2 = delimiter3;
            }
        }
        while (delimiter2 != null) {
            char c10 = delimiter2.f14456b;
            DelimiterProcessor delimiterProcessor = this.f14510c.get(Character.valueOf(c10));
            if (!delimiter2.f14458d || delimiterProcessor == null) {
                delimiter2 = delimiter2.f14460f;
            } else {
                char cMo16008e = delimiterProcessor.mo16008e();
                Delimiter delimiter4 = delimiter2.f14459e;
                int iMo16007d = 0;
                boolean z10 = false;
                while (true) {
                    if (delimiter4 == null || delimiter4 == delimiter || delimiter4 == map.get(Character.valueOf(c10))) {
                        z9 = z10;
                        z10 = false;
                        break;
                    }
                    if (delimiter4.f14457c && delimiter4.f14456b == cMo16008e) {
                        iMo16007d = delimiterProcessor.mo16007d(delimiter4, delimiter2);
                        z10 = true;
                        if (iMo16007d > 0) {
                            z9 = true;
                            break;
                        }
                    }
                    delimiter4 = delimiter4.f14459e;
                }
                if (z10) {
                    Text text = delimiter4.f14455a;
                    Text text2 = delimiter2.f14455a;
                    delimiter4.f14461g -= iMo16007d;
                    delimiter2.f14461g -= iMo16007d;
                    text.m27784n(text.m27783m().substring(0, text.m27783m().length() - iMo16007d));
                    text2.m27784n(text2.m27783m().substring(0, text2.m27783m().length() - iMo16007d));
                    m15956G(delimiter4, delimiter2);
                    m15968k(text, text2);
                    delimiterProcessor.mo16004a(text, text2, iMo16007d);
                    if (delimiter4.f14461g == 0) {
                        m15954E(delimiter4);
                    }
                    if (delimiter2.f14461g == 0) {
                        Delimiter delimiter5 = delimiter2.f14460f;
                        m15954E(delimiter2);
                        delimiter2 = delimiter5;
                    }
                } else {
                    if (!z9) {
                        map.put(Character.valueOf(c10), delimiter2.f14459e);
                        if (!delimiter2.f14457c) {
                            m15955F(delimiter2);
                        }
                    }
                    delimiter2 = delimiter2.f14460f;
                }
            }
        }
        while (true) {
            Delimiter delimiter6 = this.f14514g;
            if (delimiter6 == null || delimiter6 == delimiter) {
                return;
            } else {
                m15955F(delimiter6);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m15953D(Delimiter delimiter) {
        Delimiter delimiter2 = delimiter.f14459e;
        if (delimiter2 != null) {
            delimiter2.f14460f = delimiter.f14460f;
        }
        Delimiter delimiter3 = delimiter.f14460f;
        if (delimiter3 == null) {
            this.f14514g = delimiter2;
        } else {
            delimiter3.f14459e = delimiter2;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m15954E(Delimiter delimiter) {
        delimiter.f14455a.m27778l();
        m15953D(delimiter);
    }

    /* JADX INFO: renamed from: F */
    public final void m15955F(Delimiter delimiter) {
        m15953D(delimiter);
    }

    /* JADX INFO: renamed from: G */
    public final void m15956G(Delimiter delimiter, Delimiter delimiter2) {
        Delimiter delimiter3 = delimiter2.f14459e;
        while (delimiter3 != null && delimiter3 != delimiter) {
            Delimiter delimiter4 = delimiter3.f14459e;
            m15955F(delimiter3);
            delimiter3 = delimiter4;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m15957H() {
        this.f14515h = this.f14515h.f14451d;
    }

    /* JADX INFO: renamed from: I */
    public void m15958I(String str) {
        this.f14512e = str;
        this.f14513f = 0;
        this.f14514g = null;
        this.f14515h = null;
    }

    /* JADX INFO: renamed from: J */
    public final a m15959J(DelimiterProcessor delimiterProcessor, char c10) {
        boolean z9;
        int i10 = this.f14513f;
        boolean z10 = false;
        int i11 = 0;
        while (m15951B() == c10) {
            i11++;
            this.f14513f++;
        }
        if (i11 < delimiterProcessor.mo16006c()) {
            this.f14513f = i10;
            return null;
        }
        String strSubstring = i10 == 0 ? "\n" : this.f14512e.substring(i10 - 1, i10);
        char cM15951B = m15951B();
        String strValueOf = cM15951B != 0 ? String.valueOf(cM15951B) : "\n";
        Pattern pattern = f14496i;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = f14505r;
        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
        boolean zMatches3 = pattern.matcher(strValueOf).matches();
        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
        boolean z11 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
        boolean z12 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
        if (c10 == '_') {
            z9 = z11 && (!z12 || zMatches);
            if (z12 && (!z11 || zMatches3)) {
                z10 = true;
            }
        } else {
            boolean z13 = z11 && c10 == delimiterProcessor.mo16008e();
            if (z12 && c10 == delimiterProcessor.mo16005b()) {
                z10 = true;
            }
            z9 = z13;
        }
        this.f14513f = i10;
        return new a(i11, z9, z10);
    }

    /* JADX INFO: renamed from: K */
    public final void m15960K() {
        m15965h(f14504q);
    }

    /* JADX INFO: renamed from: L */
    public final Text m15961L(String str) {
        return new Text(str);
    }

    /* JADX INFO: renamed from: M */
    public final Text m15962M(String str, int i10, int i11) {
        return new Text(str.substring(i10, i11));
    }

    @Override // p336f9.InlineParser
    /* JADX INFO: renamed from: a */
    public void mo15963a(String str, Node2 node2) {
        m15958I(str.trim());
        Node2 node2M15978u = null;
        while (true) {
            node2M15978u = m15978u(node2M15978u);
            if (node2M15978u == null) {
                m15952C(null);
                m15966i(node2);
                return;
            }
            node2.m27771b(node2M15978u);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m15964b(Bracket bracket) {
        Bracket bracket2 = this.f14515h;
        if (bracket2 != null) {
            bracket2.f14454g = true;
        }
        this.f14515h = bracket;
    }

    /* JADX INFO: renamed from: h */
    public final String m15965h(Pattern pattern) {
        if (this.f14513f >= this.f14512e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f14512e);
        matcher.region(this.f14513f, this.f14512e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f14513f = matcher.end();
        return matcher.group();
    }

    /* JADX INFO: renamed from: i */
    public final void m15966i(Node2 node2) {
        if (node2.m27772c() == node2.m27773d()) {
            return;
        }
        m15969l(node2.m27772c(), node2.m27773d());
    }

    /* JADX INFO: renamed from: j */
    public final void m15967j(Text text, Text text2, int i10) {
        if (text == null || text2 == null || text == text2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i10);
        sb.append(text.m27783m());
        Node2 node2M27774e = text.m27774e();
        Node2 node2M27774e2 = text2.m27774e();
        while (node2M27774e != node2M27774e2) {
            sb.append(((Text) node2M27774e).m27783m());
            Node2 node2M27774e3 = node2M27774e.m27774e();
            node2M27774e.m27778l();
            node2M27774e = node2M27774e3;
        }
        text.m27784n(sb.toString());
    }

    /* JADX INFO: renamed from: k */
    public final void m15968k(Node2 node2, Node2 node3) {
        if (node2 == node3 || node2.m27774e() == node3) {
            return;
        }
        m15969l(node2.m27774e(), node3.m27775g());
    }

    /* JADX INFO: renamed from: l */
    public final void m15969l(Node2 node2, Node2 node3) {
        Text text = null;
        Text text2 = null;
        int length = 0;
        while (node2 != null) {
            if (node2 instanceof Text) {
                text2 = (Text) node2;
                if (text == null) {
                    text = text2;
                }
                length += text2.m27783m().length();
            } else {
                m15967j(text, text2, length);
                text = null;
                text2 = null;
                length = 0;
            }
            if (node2 == node3) {
                break;
            } else {
                node2 = node2.m27774e();
            }
        }
        m15967j(text, text2, length);
    }

    /* JADX INFO: renamed from: m */
    public final Node2 m15970m() {
        String strM15965h = m15965h(f14502o);
        if (strM15965h != null) {
            String strSubstring = strM15965h.substring(1, strM15965h.length() - 1);
            Link link = new Link(MailTo.MAILTO_SCHEME + strSubstring, null);
            link.m27771b(new Text(strSubstring));
            return link;
        }
        String strM15965h2 = m15965h(f14503p);
        if (strM15965h2 == null) {
            return null;
        }
        String strSubstring2 = strM15965h2.substring(1, strM15965h2.length() - 1);
        Link link2 = new Link(strSubstring2, null);
        link2.m27771b(new Text(strSubstring2));
        return link2;
    }

    /* JADX INFO: renamed from: n */
    public final Node2 m15971n() {
        this.f14513f++;
        if (m15951B() == '\n') {
            HardLineBreak hardLineBreak = new HardLineBreak();
            this.f14513f++;
            return hardLineBreak;
        }
        if (this.f14513f < this.f14512e.length()) {
            Pattern pattern = f14498k;
            String str = this.f14512e;
            int i10 = this.f14513f;
            if (pattern.matcher(str.substring(i10, i10 + 1)).matches()) {
                String str2 = this.f14512e;
                int i11 = this.f14513f;
                Text textM15962M = m15962M(str2, i11, i11 + 1);
                this.f14513f++;
                return textM15962M;
            }
        }
        return m15961L("\\");
    }

    /* JADX INFO: renamed from: o */
    public final Node2 m15972o() {
        String strM15965h;
        String strM15965h2 = m15965h(f14501n);
        if (strM15965h2 == null) {
            return null;
        }
        int i10 = this.f14513f;
        do {
            strM15965h = m15965h(f14500m);
            if (strM15965h == null) {
                this.f14513f = i10;
                return m15961L(strM15965h2);
            }
        } while (!strM15965h.equals(strM15965h2));
        Code2 code2 = new Code2();
        String strReplace = this.f14512e.substring(i10, this.f14513f - strM15965h2.length()).replace('\n', ' ');
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && Parsing.m27538e(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        code2.m27746n(strReplace);
        return code2;
    }

    /* JADX INFO: renamed from: p */
    public final Node2 m15973p() {
        int i10 = this.f14513f;
        this.f14513f = i10 + 1;
        if (m15951B() != '[') {
            return m15961L("!");
        }
        this.f14513f++;
        Text textM15961L = m15961L("![");
        m15964b(Bracket.m15896a(textM15961L, i10 + 1, this.f14515h, this.f14514g));
        return textM15961L;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX INFO: renamed from: q */
    public final Node2 m15974q() {
        boolean z9;
        String strM27766m;
        String strM27768o;
        boolean z10 = true;
        int i10 = this.f14513f + 1;
        this.f14513f = i10;
        Bracket bracket = this.f14515h;
        if (bracket == null) {
            return m15961L("]");
        }
        if (!bracket.f14453f) {
            m15957H();
            return m15961L("]");
        }
        String strSubstring = null;
        if (m15951B() == '(') {
            this.f14513f++;
            m15960K();
            strM27766m = m15979v();
            if (strM27766m != null) {
                m15960K();
                Pattern pattern = f14506s;
                String str = this.f14512e;
                int i11 = this.f14513f;
                if (pattern.matcher(str.substring(i11 - 1, i11)).matches()) {
                    strM27768o = m15981x();
                    m15960K();
                } else {
                    strM27768o = null;
                }
                if (m15951B() == ')') {
                    this.f14513f++;
                    z9 = true;
                } else {
                    this.f14513f = i10;
                    z9 = false;
                }
            } else {
                z9 = false;
                strM27768o = null;
            }
        } else {
            z9 = false;
            strM27766m = null;
            strM27768o = null;
        }
        if (z9) {
            z10 = z9;
        } else {
            int i12 = this.f14513f;
            m15980w();
            int i13 = this.f14513f - i12;
            if (i13 > 2) {
                strSubstring = this.f14512e.substring(i12, i13 + i12);
            } else if (!bracket.f14454g) {
                strSubstring = this.f14512e.substring(bracket.f14449b, i10);
            }
            if (strSubstring != null) {
                LinkReferenceDefinition linkReferenceDefinitionMo15943a = this.f14511d.mo15943a(Escaping.m27523c(strSubstring));
                if (linkReferenceDefinitionMo15943a != null) {
                    strM27766m = linkReferenceDefinitionMo15943a.m27766m();
                    strM27768o = linkReferenceDefinitionMo15943a.m27768o();
                } else {
                    z10 = z9;
                }
            } else {
                z10 = z9;
            }
        }
        if (!z10) {
            this.f14513f = i10;
            m15957H();
            return m15961L("]");
        }
        Node2 image = bracket.f14450c ? new Image(strM27766m, strM27768o) : new Link(strM27766m, strM27768o);
        Node2 node2M27774e = bracket.f14448a.m27774e();
        while (node2M27774e != null) {
            Node2 node2M27774e2 = node2M27774e.m27774e();
            image.m27771b(node2M27774e);
            node2M27774e = node2M27774e2;
        }
        m15952C(bracket.f14452e);
        m15966i(image);
        bracket.f14448a.m27778l();
        m15957H();
        if (!bracket.f14450c) {
            for (Bracket bracket2 = this.f14515h; bracket2 != null; bracket2 = bracket2.f14451d) {
                if (!bracket2.f14450c) {
                    bracket2.f14453f = false;
                }
            }
        }
        return image;
    }

    /* JADX INFO: renamed from: r */
    public final Node2 m15975r(DelimiterProcessor delimiterProcessor, char c10) {
        a aVarM15959J = m15959J(delimiterProcessor, c10);
        if (aVarM15959J == null) {
            return null;
        }
        int i10 = aVarM15959J.f14516a;
        int i11 = this.f14513f;
        int i12 = i11 + i10;
        this.f14513f = i12;
        Text textM15962M = m15962M(this.f14512e, i11, i12);
        Delimiter delimiter = new Delimiter(textM15962M, c10, aVarM15959J.f14518c, aVarM15959J.f14517b, this.f14514g);
        this.f14514g = delimiter;
        delimiter.f14461g = i10;
        delimiter.f14462h = i10;
        Delimiter delimiter2 = delimiter.f14459e;
        if (delimiter2 != null) {
            delimiter2.f14460f = delimiter;
        }
        return textM15962M;
    }

    /* JADX INFO: renamed from: s */
    public final Node2 m15976s() {
        String strM15965h = m15965h(f14499l);
        if (strM15965h != null) {
            return m15961L(Html5Entities.m27527a(strM15965h));
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final Node2 m15977t() {
        String strM15965h = m15965h(f14497j);
        if (strM15965h == null) {
            return null;
        }
        HtmlInline htmlInline = new HtmlInline();
        htmlInline.m27760m(strM15965h);
        return htmlInline;
    }

    /* JADX INFO: renamed from: u */
    public final Node2 m15978u(Node2 node2) {
        Node2 node2M15982y;
        char cM15951B = m15951B();
        if (cM15951B == 0) {
            return null;
        }
        if (cM15951B == '\n') {
            node2M15982y = m15982y(node2);
        } else if (cM15951B == '!') {
            node2M15982y = m15973p();
        } else if (cM15951B == '&') {
            node2M15982y = m15976s();
        } else if (cM15951B == '<') {
            node2M15982y = m15970m();
            if (node2M15982y == null) {
                node2M15982y = m15977t();
            }
        } else if (cM15951B != '`') {
            switch (cM15951B) {
                case '[':
                    node2M15982y = m15983z();
                    break;
                case '\\':
                    node2M15982y = m15971n();
                    break;
                case ']':
                    node2M15982y = m15974q();
                    break;
                default:
                    node2M15982y = !this.f14509b.get(cM15951B) ? m15950A() : m15975r(this.f14510c.get(Character.valueOf(cM15951B)), cM15951B);
                    break;
            }
        } else {
            node2M15982y = m15972o();
        }
        if (node2M15982y != null) {
            return node2M15982y;
        }
        this.f14513f++;
        return m15961L(String.valueOf(cM15951B));
    }

    /* JADX INFO: renamed from: v */
    public final String m15979v() {
        int iM27529a = LinkScanner.m27529a(this.f14512e, this.f14513f);
        if (iM27529a == -1) {
            return null;
        }
        String strSubstring = m15951B() == '<' ? this.f14512e.substring(this.f14513f + 1, iM27529a - 1) : this.f14512e.substring(this.f14513f, iM27529a);
        this.f14513f = iM27529a;
        return Escaping.m27525e(strSubstring);
    }

    /* JADX INFO: renamed from: w */
    public int m15980w() {
        if (this.f14513f < this.f14512e.length() && this.f14512e.charAt(this.f14513f) == '[') {
            int i10 = this.f14513f + 1;
            int iM27531c = LinkScanner.m27531c(this.f14512e, i10);
            int i11 = iM27531c - i10;
            if (iM27531c != -1 && i11 <= 999 && iM27531c < this.f14512e.length() && this.f14512e.charAt(iM27531c) == ']') {
                this.f14513f = iM27531c + 1;
                return i11 + 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public final String m15981x() {
        int iM27532d = LinkScanner.m27532d(this.f14512e, this.f14513f);
        if (iM27532d == -1) {
            return null;
        }
        String strSubstring = this.f14512e.substring(this.f14513f + 1, iM27532d - 1);
        this.f14513f = iM27532d;
        return Escaping.m27525e(strSubstring);
    }

    /* JADX INFO: renamed from: y */
    public final Node2 m15982y(Node2 node2) {
        this.f14513f++;
        if (node2 instanceof Text) {
            Text text = (Text) node2;
            if (text.m27783m().endsWith(" ")) {
                String strM27783m = text.m27783m();
                Matcher matcher = f14507t.matcher(strM27783m);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    text.m27784n(strM27783m.substring(0, strM27783m.length() - iEnd));
                }
                return iEnd >= 2 ? new HardLineBreak() : new SoftLineBreak();
            }
        }
        return new SoftLineBreak();
    }

    /* JADX INFO: renamed from: z */
    public final Node2 m15983z() {
        int i10 = this.f14513f;
        this.f14513f = i10 + 1;
        Text textM15961L = m15961L("[");
        m15964b(Bracket.m15897b(textM15961L, i10, this.f14515h, this.f14514g));
        return textM15961L;
    }
}
