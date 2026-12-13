package p285b9;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import p314d9.Escaping;
import p314d9.LinkScanner;
import p314d9.Parsing;
import p325e9.LinkReferenceDefinition;

/* JADX INFO: renamed from: b9.o, reason: use source file name */
/* JADX INFO: compiled from: LinkReferenceDefinitionParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkReferenceDefinitionParser {

    /* JADX INFO: renamed from: d */
    public StringBuilder f14522d;

    /* JADX INFO: renamed from: e */
    public String f14523e;

    /* JADX INFO: renamed from: f */
    public String f14524f;

    /* JADX INFO: renamed from: g */
    public char f14525g;

    /* JADX INFO: renamed from: h */
    public StringBuilder f14526h;

    /* JADX INFO: renamed from: a */
    public b f14519a = b.START_DEFINITION;

    /* JADX INFO: renamed from: b */
    public final StringBuilder f14520b = new StringBuilder();

    /* JADX INFO: renamed from: c */
    public final List<LinkReferenceDefinition> f14521c = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f14527i = false;

    /* JADX INFO: renamed from: b9.o$a */
    /* JADX INFO: compiled from: LinkReferenceDefinitionParser.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14528a;

        static {
            int[] iArr = new int[b.values().length];
            f14528a = iArr;
            try {
                iArr[b.PARAGRAPH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14528a[b.START_DEFINITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14528a[b.LABEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14528a[b.DESTINATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14528a[b.START_TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14528a[b.TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: b9.o$b */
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
    public final int m15984a(CharSequence charSequence, int i10) {
        int iM27546m = Parsing.m27546m(charSequence, i10, charSequence.length());
        int iM27529a = LinkScanner.m27529a(charSequence, iM27546m);
        if (iM27529a == -1) {
            return -1;
        }
        this.f14524f = charSequence.charAt(iM27546m) == '<' ? charSequence.subSequence(iM27546m + 1, iM27529a - 1).toString() : charSequence.subSequence(iM27546m, iM27529a).toString();
        int iM27546m2 = Parsing.m27546m(charSequence, iM27529a, charSequence.length());
        if (iM27546m2 >= charSequence.length()) {
            this.f14527i = true;
            this.f14520b.setLength(0);
        } else if (iM27546m2 == iM27529a) {
            return -1;
        }
        this.f14519a = b.START_TITLE;
        return iM27546m2;
    }

    /* JADX INFO: renamed from: b */
    public final void m15985b() {
        if (this.f14527i) {
            String strM27525e = Escaping.m27525e(this.f14524f);
            StringBuilder sb = this.f14526h;
            this.f14521c.add(new LinkReferenceDefinition(this.f14523e, strM27525e, sb != null ? Escaping.m27525e(sb.toString()) : null));
            this.f14522d = null;
            this.f14527i = false;
            this.f14523e = null;
            this.f14524f = null;
            this.f14526h = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public List<LinkReferenceDefinition> m15986c() {
        m15985b();
        return this.f14521c;
    }

    /* JADX INFO: renamed from: d */
    public CharSequence m15987d() {
        return this.f14520b;
    }

    /* JADX INFO: renamed from: e */
    public final int m15988e(CharSequence charSequence, int i10) {
        int i11;
        int iM27531c = LinkScanner.m27531c(charSequence, i10);
        if (iM27531c == -1) {
            return -1;
        }
        this.f14522d.append(charSequence, i10, iM27531c);
        if (iM27531c >= charSequence.length()) {
            this.f14522d.append('\n');
            return iM27531c;
        }
        if (charSequence.charAt(iM27531c) != ']' || (i11 = iM27531c + 1) >= charSequence.length() || charSequence.charAt(i11) != ':' || this.f14522d.length() > 999) {
            return -1;
        }
        String strM27522b = Escaping.m27522b(this.f14522d.toString());
        if (strM27522b.isEmpty()) {
            return -1;
        }
        this.f14523e = strM27522b;
        this.f14519a = b.DESTINATION;
        return Parsing.m27546m(charSequence, iM27531c + 2, charSequence.length());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[LOOP:0: B:6:0x0015->B:23:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public void m15989f(CharSequence charSequence) {
        if (this.f14520b.length() != 0) {
            this.f14520b.append('\n');
        }
        this.f14520b.append(charSequence);
        int iM15990g = 0;
        while (iM15990g < charSequence.length()) {
            switch (a.f14528a[this.f14519a.ordinal()]) {
                case 1:
                    return;
                case 2:
                    iM15990g = m15990g(charSequence, iM15990g);
                    if (iM15990g == -1) {
                        this.f14519a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 3:
                    iM15990g = m15988e(charSequence, iM15990g);
                    if (iM15990g == -1) {
                        this.f14519a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 4:
                    iM15990g = m15984a(charSequence, iM15990g);
                    if (iM15990g == -1) {
                        this.f14519a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 5:
                    iM15990g = m15991h(charSequence, iM15990g);
                    if (iM15990g == -1) {
                        this.f14519a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 6:
                    iM15990g = m15992i(charSequence, iM15990g);
                    if (iM15990g == -1) {
                        this.f14519a = b.PARAGRAPH;
                        return;
                    }
                    break;
                default:
                    if (iM15990g == -1) {
                        this.f14519a = b.PARAGRAPH;
                        return;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m15990g(CharSequence charSequence, int i10) {
        int iM27546m = Parsing.m27546m(charSequence, i10, charSequence.length());
        if (iM27546m >= charSequence.length() || charSequence.charAt(iM27546m) != '[') {
            return -1;
        }
        this.f14519a = b.LABEL;
        this.f14522d = new StringBuilder();
        int i11 = iM27546m + 1;
        if (i11 >= charSequence.length()) {
            this.f14522d.append('\n');
        }
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public final int m15991h(CharSequence charSequence, int i10) {
        int iM27546m = Parsing.m27546m(charSequence, i10, charSequence.length());
        if (iM27546m >= charSequence.length()) {
            this.f14519a = b.START_DEFINITION;
            return iM27546m;
        }
        this.f14525g = (char) 0;
        char cCharAt = charSequence.charAt(iM27546m);
        if (cCharAt == '\"' || cCharAt == '\'') {
            this.f14525g = cCharAt;
        } else if (cCharAt == '(') {
            this.f14525g = CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        if (this.f14525g != 0) {
            this.f14519a = b.TITLE;
            this.f14526h = new StringBuilder();
            iM27546m++;
            if (iM27546m == charSequence.length()) {
                this.f14526h.append('\n');
            }
        } else {
            m15985b();
            this.f14519a = b.START_DEFINITION;
        }
        return iM27546m;
    }

    /* JADX INFO: renamed from: i */
    public final int m15992i(CharSequence charSequence, int i10) {
        int iM27533e = LinkScanner.m27533e(charSequence, i10, this.f14525g);
        if (iM27533e == -1) {
            return -1;
        }
        this.f14526h.append(charSequence.subSequence(i10, iM27533e));
        if (iM27533e >= charSequence.length()) {
            this.f14526h.append('\n');
            return iM27533e;
        }
        int iM27546m = Parsing.m27546m(charSequence, iM27533e + 1, charSequence.length());
        if (iM27546m != charSequence.length()) {
            return -1;
        }
        this.f14527i = true;
        m15985b();
        this.f14520b.setLength(0);
        this.f14519a = b.START_DEFINITION;
        return iM27546m;
    }
}
