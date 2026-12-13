package org.jsoup.parser;

import p380j9.Validate;
import p391k9.Normalizer;
import p402l9.Attributes2;

/* JADX INFO: renamed from: org.jsoup.parser.i, reason: use source file name */
/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Token2 {

    /* JADX INFO: renamed from: a */
    public j f38972a;

    /* JADX INFO: renamed from: org.jsoup.parser.i$b */
    /* JADX INFO: compiled from: Token.java */
    public static final class b extends c {
        public b(String str) {
            m37024p(str);
        }

        @Override // org.jsoup.parser.Token2.c
        public String toString() {
            return "<![CDATA[" + m37025q() + "]]>";
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$c */
    /* JADX INFO: compiled from: Token.java */
    public static class c extends Token2 {

        /* JADX INFO: renamed from: b */
        public String f38973b;

        public c() {
            super();
            this.f38972a = j.Character;
        }

        @Override // org.jsoup.parser.Token2
        /* JADX INFO: renamed from: m */
        public Token2 mo37022m() {
            this.f38973b = null;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public c m37024p(String str) {
            this.f38973b = str;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public String m37025q() {
            return this.f38973b;
        }

        public String toString() {
            return m37025q();
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$d */
    /* JADX INFO: compiled from: Token.java */
    public static final class d extends Token2 {

        /* JADX INFO: renamed from: b */
        public final StringBuilder f38974b;

        /* JADX INFO: renamed from: c */
        public String f38975c;

        /* JADX INFO: renamed from: d */
        public boolean f38976d;

        public d() {
            super();
            this.f38974b = new StringBuilder();
            this.f38976d = false;
            this.f38972a = j.Comment;
        }

        @Override // org.jsoup.parser.Token2
        /* JADX INFO: renamed from: m */
        public Token2 mo37022m() {
            Token2.m37009n(this.f38974b);
            this.f38975c = null;
            this.f38976d = false;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public final d m37026p(char c10) {
            m37028r();
            this.f38974b.append(c10);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public final d m37027q(String str) {
            m37028r();
            if (this.f38974b.length() == 0) {
                this.f38975c = str;
            } else {
                this.f38974b.append(str);
            }
            return this;
        }

        /* JADX INFO: renamed from: r */
        public final void m37028r() {
            String str = this.f38975c;
            if (str != null) {
                this.f38974b.append(str);
                this.f38975c = null;
            }
        }

        /* JADX INFO: renamed from: s */
        public String m37029s() {
            String str = this.f38975c;
            return str != null ? str : this.f38974b.toString();
        }

        public String toString() {
            return "<!--" + m37029s() + "-->";
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$e */
    /* JADX INFO: compiled from: Token.java */
    public static final class e extends Token2 {

        /* JADX INFO: renamed from: b */
        public final StringBuilder f38977b;

        /* JADX INFO: renamed from: c */
        public String f38978c;

        /* JADX INFO: renamed from: d */
        public final StringBuilder f38979d;

        /* JADX INFO: renamed from: e */
        public final StringBuilder f38980e;

        /* JADX INFO: renamed from: f */
        public boolean f38981f;

        public e() {
            super();
            this.f38977b = new StringBuilder();
            this.f38978c = null;
            this.f38979d = new StringBuilder();
            this.f38980e = new StringBuilder();
            this.f38981f = false;
            this.f38972a = j.Doctype;
        }

        @Override // org.jsoup.parser.Token2
        /* JADX INFO: renamed from: m */
        public Token2 mo37022m() {
            Token2.m37009n(this.f38977b);
            this.f38978c = null;
            Token2.m37009n(this.f38979d);
            Token2.m37009n(this.f38980e);
            this.f38981f = false;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public String m37030p() {
            return this.f38977b.toString();
        }

        /* JADX INFO: renamed from: q */
        public String m37031q() {
            return this.f38978c;
        }

        /* JADX INFO: renamed from: r */
        public String m37032r() {
            return this.f38979d.toString();
        }

        /* JADX INFO: renamed from: s */
        public String m37033s() {
            return this.f38980e.toString();
        }

        /* JADX INFO: renamed from: t */
        public boolean m37034t() {
            return this.f38981f;
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$g */
    /* JADX INFO: compiled from: Token.java */
    public static final class g extends i {
        public g() {
            this.f38972a = j.EndTag;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("</");
            String str = this.f38982b;
            if (str == null) {
                str = "(unset)";
            }
            sb.append(str);
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$h */
    /* JADX INFO: compiled from: Token.java */
    public static final class h extends i {
        public h() {
            this.f38972a = j.StartTag;
        }

        @Override // org.jsoup.parser.Token2.i, org.jsoup.parser.Token2
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public i mo37022m() {
            super.mo37022m();
            this.f38990j = null;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public h m37036G(String str, Attributes2 attributes2) {
            this.f38982b = str;
            this.f38990j = attributes2;
            this.f38983c = Normalizer.m34188a(str);
            return this;
        }

        public String toString() {
            Attributes2 attributes2 = this.f38990j;
            if (attributes2 == null || attributes2.size() <= 0) {
                return "<" + m37037A() + ">";
            }
            return "<" + m37037A() + " " + this.f38990j.toString() + ">";
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$i */
    /* JADX INFO: compiled from: Token.java */
    public static abstract class i extends Token2 {

        /* JADX INFO: renamed from: b */
        public String f38982b;

        /* JADX INFO: renamed from: c */
        public String f38983c;

        /* JADX INFO: renamed from: d */
        public String f38984d;

        /* JADX INFO: renamed from: e */
        public StringBuilder f38985e;

        /* JADX INFO: renamed from: f */
        public String f38986f;

        /* JADX INFO: renamed from: g */
        public boolean f38987g;

        /* JADX INFO: renamed from: h */
        public boolean f38988h;

        /* JADX INFO: renamed from: i */
        public boolean f38989i;

        /* JADX INFO: renamed from: j */
        public Attributes2 f38990j;

        public i() {
            super();
            this.f38985e = new StringBuilder();
            this.f38987g = false;
            this.f38988h = false;
            this.f38989i = false;
        }

        /* JADX INFO: renamed from: A */
        public final String m37037A() {
            String str = this.f38982b;
            Validate.m33212b(str == null || str.length() == 0);
            return this.f38982b;
        }

        /* JADX INFO: renamed from: B */
        public final i m37038B(String str) {
            this.f38982b = str;
            this.f38983c = Normalizer.m34188a(str);
            return this;
        }

        /* JADX INFO: renamed from: C */
        public final void m37039C() {
            String string;
            if (this.f38990j == null) {
                this.f38990j = new Attributes2();
            }
            String str = this.f38984d;
            if (str != null) {
                String strTrim = str.trim();
                this.f38984d = strTrim;
                if (strTrim.length() > 0) {
                    if (this.f38988h) {
                        string = this.f38985e.length() > 0 ? this.f38985e.toString() : this.f38986f;
                    } else {
                        string = this.f38987g ? "" : null;
                    }
                    this.f38990j.m34674d(this.f38984d, string);
                }
            }
            this.f38984d = null;
            this.f38987g = false;
            this.f38988h = false;
            Token2.m37009n(this.f38985e);
            this.f38986f = null;
        }

        /* JADX INFO: renamed from: D */
        public final String m37040D() {
            return this.f38983c;
        }

        @Override // org.jsoup.parser.Token2
        /* JADX INFO: renamed from: E */
        public i mo37022m() {
            this.f38982b = null;
            this.f38983c = null;
            this.f38984d = null;
            Token2.m37009n(this.f38985e);
            this.f38986f = null;
            this.f38987g = false;
            this.f38988h = false;
            this.f38989i = false;
            this.f38990j = null;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public final void m37041F() {
            this.f38987g = true;
        }

        /* JADX INFO: renamed from: p */
        public final void m37042p(char c10) {
            m37043q(String.valueOf(c10));
        }

        /* JADX INFO: renamed from: q */
        public final void m37043q(String str) {
            String str2 = this.f38984d;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f38984d = str;
        }

        /* JADX INFO: renamed from: r */
        public final void m37044r(char c10) {
            m37049w();
            this.f38985e.append(c10);
        }

        /* JADX INFO: renamed from: s */
        public final void m37045s(String str) {
            m37049w();
            if (this.f38985e.length() == 0) {
                this.f38986f = str;
            } else {
                this.f38985e.append(str);
            }
        }

        /* JADX INFO: renamed from: t */
        public final void m37046t(int[] iArr) {
            m37049w();
            for (int i10 : iArr) {
                this.f38985e.appendCodePoint(i10);
            }
        }

        /* JADX INFO: renamed from: u */
        public final void m37047u(char c10) {
            m37048v(String.valueOf(c10));
        }

        /* JADX INFO: renamed from: v */
        public final void m37048v(String str) {
            String str2 = this.f38982b;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f38982b = str;
            this.f38983c = Normalizer.m34188a(str);
        }

        /* JADX INFO: renamed from: w */
        public final void m37049w() {
            this.f38988h = true;
            String str = this.f38986f;
            if (str != null) {
                this.f38985e.append(str);
                this.f38986f = null;
            }
        }

        /* JADX INFO: renamed from: x */
        public final void m37050x() {
            if (this.f38984d != null) {
                m37039C();
            }
        }

        /* JADX INFO: renamed from: y */
        public final Attributes2 m37051y() {
            if (this.f38990j == null) {
                this.f38990j = new Attributes2();
            }
            return this.f38990j;
        }

        /* JADX INFO: renamed from: z */
        public final boolean m37052z() {
            return this.f38989i;
        }
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$j */
    /* JADX INFO: compiled from: Token.java */
    public enum j {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    /* JADX INFO: renamed from: n */
    public static void m37009n(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    /* JADX INFO: renamed from: a */
    public final c m37010a() {
        return (c) this;
    }

    /* JADX INFO: renamed from: b */
    public final d m37011b() {
        return (d) this;
    }

    /* JADX INFO: renamed from: c */
    public final e m37012c() {
        return (e) this;
    }

    /* JADX INFO: renamed from: d */
    public final g m37013d() {
        return (g) this;
    }

    /* JADX INFO: renamed from: e */
    public final h m37014e() {
        return (h) this;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m37015f() {
        return this instanceof b;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m37016g() {
        return this.f38972a == j.Character;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m37017h() {
        return this.f38972a == j.Comment;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m37018i() {
        return this.f38972a == j.Doctype;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m37019j() {
        return this.f38972a == j.EOF;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m37020k() {
        return this.f38972a == j.EndTag;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m37021l() {
        return this.f38972a == j.StartTag;
    }

    /* JADX INFO: renamed from: m */
    public abstract Token2 mo37022m();

    /* JADX INFO: renamed from: o */
    public String m37023o() {
        return getClass().getSimpleName();
    }

    public Token2() {
    }

    /* JADX INFO: renamed from: org.jsoup.parser.i$f */
    /* JADX INFO: compiled from: Token.java */
    public static final class f extends Token2 {
        public f() {
            super();
            this.f38972a = j.EOF;
        }

        @Override // org.jsoup.parser.Token2
        /* JADX INFO: renamed from: m */
        public Token2 mo37022m() {
            return this;
        }
    }
}
