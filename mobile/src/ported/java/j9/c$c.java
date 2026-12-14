package j9;

/** HttpConnection.java */
public class c$c extends j9.c$b implements i9.a$d {
    public java.net.Proxy e;
    public int f;
    public int g;
    public boolean h;
    public java.util.Collection i;
    public String j;
    public boolean k;
    public boolean l;
    public org.jsoup.parser.g m;
    public boolean n;
    public String o;
    public javax.net.ssl.SSLSocketFactory p;

    public c$c() {
        super((j9.c$a) null);
        this.j = null;
        this.k = false;
        this.l = false;
        this.n = false;
        this.o = "UTF-8";
        this.f = 30000;
        this.g = 0x200000;
        this.h = true;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.i = arrayList;
        i9.a$c item = i9.a$c.GET;
        this.b = item;
        this.x("Accept-Encoding", "gzip");
        this.x("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36");
        org.jsoup.parser.g item2 = org.jsoup.parser.g.b();
        this.m = item2;
    }

    public static boolean F(j9.c$c item) {
        return item.n;
    }

    public java.util.List C(String text) {
        return super.C(text);
    }

    public j9.c$c G(org.jsoup.parser.g item) {
        this.m = item;
        this.n = true;
        return this;
    }

    public boolean a() {
        return this.k;
    }

    public String b() {
        return this.o;
    }

    public i9.a$a c(i9.a$c item) {
        return super.c(item);
    }

    public i9.a$a d(String text, String text2) {
        return super.d(text, text2);
    }

    public java.util.Collection data() {
        return this.i;
    }

    public i9.a$d e(String text) {
        this.j = text;
        return this;
    }

    public boolean f(String text) {
        return super.f(text);
    }

    public int g() {
        return this.f;
    }

    public boolean h() {
        return this.l;
    }

    public java.net.URL i() {
        return super.i();
    }

    public i9.a$c j() {
        return super.j();
    }

    public javax.net.ssl.SSLSocketFactory k() {
        return this.p;
    }

    public i9.a$a l(String text, String text2) {
        return super.l(text, text2);
    }

    public java.net.Proxy m() {
        return this.e;
    }

    public java.util.Map n() {
        return super.n();
    }

    public java.util.Map o() {
        return super.o();
    }

    public boolean p() {
        return this.h;
    }

    public org.jsoup.parser.g parser() {
        return this.m;
    }

    public i9.a$a r(String text) {
        return super.r(text);
    }

    public String s(String text) {
        return super.s(text);
    }

    public String t() {
        return this.j;
    }

    public int u() {
        return this.g;
    }

    public i9.a$d v(org.jsoup.parser.g item) {
        j9.c$c item2 = this.G(item);
        return item2;
    }

    public i9.a$a w(java.net.URL uRL) {
        return super.w(uRL);
    }

    public i9.a$a x(String text, String text2) {
        return super.x(text, text2);
    }
}
