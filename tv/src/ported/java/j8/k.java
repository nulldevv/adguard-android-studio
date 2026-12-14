package j8;

/** HtmlBlockParser.java */
public class k extends o8.a {
    public static final java.util.regex.Pattern[][] e;
    public final m8.j a;
    public final java.util.regex.Pattern b;
    public boolean c;
    public j8.a d;

    static {
        java.util.regex.Pattern[] array = new java.util.regex.Pattern[] {null, null};
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2);
        java.util.regex.Pattern pattern2 = java.util.regex.Pattern.compile("</(?:script|pre|style)>", 2);
        java.util.regex.Pattern[] array2 = new java.util.regex.Pattern[] {pattern, pattern2};
        java.util.regex.Pattern pattern3 = java.util.regex.Pattern.compile("^<!--");
        java.util.regex.Pattern pattern4 = java.util.regex.Pattern.compile("-->");
        java.util.regex.Pattern[] array3 = new java.util.regex.Pattern[] {pattern3, pattern4};
        java.util.regex.Pattern pattern5 = java.util.regex.Pattern.compile("^<[?]");
        java.util.regex.Pattern pattern6 = java.util.regex.Pattern.compile("\\?>");
        java.util.regex.Pattern[] array4 = new java.util.regex.Pattern[] {pattern5, pattern6};
        java.util.regex.Pattern pattern7 = java.util.regex.Pattern.compile("^<![A-Z]");
        java.util.regex.Pattern pattern8 = java.util.regex.Pattern.compile(">");
        java.util.regex.Pattern[] array5 = new java.util.regex.Pattern[] {pattern7, pattern8};
        java.util.regex.Pattern pattern9 = java.util.regex.Pattern.compile("^<!\\[CDATA\\[");
        java.util.regex.Pattern pattern10 = java.util.regex.Pattern.compile("\\]\\]>");
        java.util.regex.Pattern[] array6 = new java.util.regex.Pattern[] {pattern9, pattern10};
        java.util.regex.Pattern pattern11 = java.util.regex.Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2);
        java.util.regex.Pattern[] array7 = new java.util.regex.Pattern[] {pattern11, null};
        java.util.regex.Pattern pattern12 = java.util.regex.Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"\'=<>`\\x00-\\x20]+|\'[^\']*\'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2);
        java.util.regex.Pattern[] array8 = new java.util.regex.Pattern[] {pattern12, null};
        java.util.regex.Pattern[][] array9 = new java.util.regex.Pattern[][] {array, array2, array3, array4, array5, array6, array7, array8};
        e = array9;
    }

    public k(java.util.regex.Pattern pattern) {
        super();
        m8.j item = new m8.j();
        this.a = item;
        this.c = false;
        j8.a item2 = new j8.a();
        this.d = item2;
        this.b = pattern;
    }

    public k(java.util.regex.Pattern pattern, j8.k$a item) {
        this(pattern);
    }

    public static java.util.regex.Pattern[][] i() {
        return j8.k.e;
    }

    public void b() {
        m8.j item = this.a;
        j8.a item2 = this.d;
        String text = item2.b();
        item.n(text);
        this.d = null;
    }

    public o8.c d(o8.h item) {
        boolean flag = this.c;
        if (!flag) {
            boolean flag2 = item.a();
            if (!flag2) {
                int value = item.f();
                return o8.c.b(value);
            }
            java.util.regex.Pattern pattern = this.b;
            if (pattern != null) {
                int value2 = item.f();
                return o8.c.b(value2);
            }
            return o8.c.d();
        }
        return o8.c.d();
    }

    public m8.a g() {
        m8.j item = this.a;
        return item;
    }

    public void h(CharSequence charSequence) {
        j8.a item = this.d;
        item.a(charSequence);
        java.util.regex.Pattern pattern = this.b;
        if (pattern == null) {
            return;
        }
        java.util.regex.Matcher matcher = pattern.matcher(charSequence);
        boolean flag = matcher.find();
        if (!flag) {
            return;
        }
        this.c = true;
    }
}
