package p348j8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import p368l8.Escaping;
import p368l8.LinkScanner;
import p368l8.Parsing;
import p378m8.LinkReferenceDefinition;

/* JADX INFO: renamed from: j8.o, reason: use source file name */
/* JADX INFO: compiled from: LinkReferenceDefinitionParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkReferenceDefinitionParser {

    /* JADX INFO: renamed from: d */
    public StringBuilder f16487d;

    /* JADX INFO: renamed from: e */
    public String f16488e;

    /* JADX INFO: renamed from: f */
    public String f16489f;

    /* JADX INFO: renamed from: g */
    public char f16490g;

    /* JADX INFO: renamed from: h */
    public StringBuilder f16491h;

    /* JADX INFO: renamed from: a */
    public b f16484a = b.START_DEFINITION;

    /* JADX INFO: renamed from: b */
    public final StringBuilder f16485b = new StringBuilder();

    /* JADX INFO: renamed from: c */
    public final List<LinkReferenceDefinition> f16486c = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f16492i = false;

    /* JADX INFO: renamed from: j8.o$a */
    /* JADX INFO: compiled from: LinkReferenceDefinitionParser.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16493a;

        static {
            int[] iArr = new int[b.values().length];
            f16493a = iArr;
            try {
                iArr[b.PARAGRAPH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16493a[b.START_DEFINITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16493a[b.LABEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16493a[b.DESTINATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16493a[b.START_TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16493a[b.TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: j8.o$b */
    /* JADX INFO: compiled from: LinkReferenceDefinitionParser.java */
    public enum b {
        START_DEFINITION,
        LABEL,
        DESTINATION,
        START_TITLE,
        TITLE,
        PARAGRAPH
    }

    /* JADX INFO: renamed from: a */
    public final int m19141a(CharSequence charSequence, int i9) {
        int iM21159m = Parsing.m21159m(charSequence, i9, charSequence.length());
        int iM21142a = LinkScanner.m21142a(charSequence, iM21159m);
        if (iM21142a == -1) {
            return -1;
        }
        this.f16489f = charSequence.charAt(iM21159m) == '<' ? charSequence.subSequence(iM21159m + 1, iM21142a - 1).toString() : charSequence.subSequence(iM21159m, iM21142a).toString();
        int iM21159m2 = Parsing.m21159m(charSequence, iM21142a, charSequence.length());
        if (iM21159m2 >= charSequence.length()) {
            this.f16492i = true;
            this.f16485b.setLength(0);
        } else if (iM21159m2 == iM21142a) {
            return -1;
        }
        this.f16484a = b.START_TITLE;
        return iM21159m2;
    }

    /* JADX INFO: renamed from: b */
    public final void m19142b() {
        if (this.f16492i) {
            String strM21138e = Escaping.m21138e(this.f16489f);
            StringBuilder sb = this.f16491h;
            this.f16486c.add(new LinkReferenceDefinition(this.f16488e, strM21138e, sb != null ? Escaping.m21138e(sb.toString()) : null));
            this.f16487d = null;
            this.f16492i = false;
            this.f16488e = null;
            this.f16489f = null;
            this.f16491h = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public List<LinkReferenceDefinition> m19143c() {
        m19142b();
        return this.f16486c;
    }

    /* JADX INFO: renamed from: d */
    public CharSequence m19144d() {
        return this.f16485b;
    }

    /* JADX INFO: renamed from: e */
    public final int m19145e(CharSequence charSequence, int i9) {
        int i10;
        int iM21144c = LinkScanner.m21144c(charSequence, i9);
        if (iM21144c == -1) {
            return -1;
        }
        this.f16487d.append(charSequence, i9, iM21144c);
        if (iM21144c >= charSequence.length()) {
            this.f16487d.append('\n');
            return iM21144c;
        }
        if (charSequence.charAt(iM21144c) != ']' || (i10 = iM21144c + 1) >= charSequence.length() || charSequence.charAt(i10) != ':' || this.f16487d.length() > 999) {
            return -1;
        }
        String strM21135b = Escaping.m21135b(this.f16487d.toString());
        if (strM21135b.isEmpty()) {
            return -1;
        }
        this.f16488e = strM21135b;
        this.f16484a = b.DESTINATION;
        return Parsing.m21159m(charSequence, iM21144c + 2, charSequence.length());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[LOOP:0: B:6:0x0015->B:23:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public void m19146f(CharSequence charSequence) {
        if (this.f16485b.length() != 0) {
            this.f16485b.append('\n');
        }
        this.f16485b.append(charSequence);
        int iM19147g = 0;
        while (iM19147g < charSequence.length()) {
            switch (a.f16493a[this.f16484a.ordinal()]) {
                case 1:
                    return;
                case 2:
                    iM19147g = m19147g(charSequence, iM19147g);
                    if (iM19147g == -1) {
                        this.f16484a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 3:
                    iM19147g = m19145e(charSequence, iM19147g);
                    if (iM19147g == -1) {
                        this.f16484a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 4:
                    iM19147g = m19141a(charSequence, iM19147g);
                    if (iM19147g == -1) {
                        this.f16484a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 5:
                    iM19147g = m19148h(charSequence, iM19147g);
                    if (iM19147g == -1) {
                        this.f16484a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 6:
                    iM19147g = m19149i(charSequence, iM19147g);
                    if (iM19147g == -1) {
                        this.f16484a = b.PARAGRAPH;
                        return;
                    }
                    break;
                default:
                    if (iM19147g == -1) {
                        this.f16484a = b.PARAGRAPH;
                        return;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m19147g(CharSequence charSequence, int i9) {
        int iM21159m = Parsing.m21159m(charSequence, i9, charSequence.length());
        if (iM21159m >= charSequence.length() || charSequence.charAt(iM21159m) != '[') {
            return -1;
        }
        this.f16484a = b.LABEL;
        this.f16487d = new StringBuilder();
        int i10 = iM21159m + 1;
        if (i10 >= charSequence.length()) {
            this.f16487d.append('\n');
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public final int m19148h(CharSequence charSequence, int i9) {
        int iM21159m = Parsing.m21159m(charSequence, i9, charSequence.length());
        if (iM21159m >= charSequence.length()) {
            this.f16484a = b.START_DEFINITION;
            return iM21159m;
        }
        this.f16490g = (char) 0;
        char cCharAt = charSequence.charAt(iM21159m);
        if (cCharAt == '\"' || cCharAt == '\'') {
            this.f16490g = cCharAt;
        } else if (cCharAt == '(') {
            this.f16490g = CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        if (this.f16490g != 0) {
            this.f16484a = b.TITLE;
            this.f16491h = new StringBuilder();
            iM21159m++;
            if (iM21159m == charSequence.length()) {
                this.f16491h.append('\n');
            }
        } else {
            m19142b();
            this.f16484a = b.START_DEFINITION;
        }
        return iM21159m;
    }

    /* JADX INFO: renamed from: i */
    public final int m19149i(CharSequence charSequence, int i9) {
        int iM21146e = LinkScanner.m21146e(charSequence, i9, this.f16490g);
        if (iM21146e == -1) {
            return -1;
        }
        this.f16491h.append(charSequence.subSequence(i9, iM21146e));
        if (iM21146e >= charSequence.length()) {
            this.f16491h.append('\n');
            return iM21146e;
        }
        int iM21159m = Parsing.m21159m(charSequence, iM21146e + 1, charSequence.length());
        if (iM21159m != charSequence.length()) {
            return -1;
        }
        this.f16492i = true;
        m19142b();
        this.f16485b.setLength(0);
        this.f16484a = b.START_DEFINITION;
        return iM21159m;
    }
}
