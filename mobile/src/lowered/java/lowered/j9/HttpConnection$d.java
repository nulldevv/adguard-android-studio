package lowered.j9;

/** HttpConnection.java (j9.c$d) */
public final class HttpConnection$d {
    /** Ljava/util/regex/Pattern; */
    public static Object p;
    public int e;
    public String f;
    /** Ljava/nio/ByteBuffer; */
    public Object g;
    /** Ljava/io/InputStream; */
    public Object h;
    /** Ljava/net/HttpURLConnection; */
    public Object i;
    public String j;
    public String k;
    public boolean l;
    public boolean m;
    public int n;
    /** Li9/a$d; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "(application|text)/\\w*\\+?xml.*";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.j9.HttpConnection$d.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.j9.HttpConnection$b) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.j9.HttpConnection$d) self).l = i0;
        ((api.j9.HttpConnection$d) self).m = i0;
        ((api.j9.HttpConnection$d) self).n = i0;
        return;
    }

    /** <init>(Lj9/c$d;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.j9.HttpConnection$b) self).$init(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.j9.HttpConnection$d) self).l = i0;
                    ((api.j9.HttpConnection$d) self).m = i0;
                    ((api.j9.HttpConnection$d) self).n = i0;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.j9.HttpConnection$d) arg1).n;
                    i0 = i0 + 1;
                    ((api.j9.HttpConnection$d) self).n = i0;
                    i1 = 20;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.io.IOException.$allocate();
                    arg1 = ((api.j9.HttpConnection$d) arg1).i();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Too many redirects occurred trying to load URL %s";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.io.IOException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** G(Li9/a$d;)Ljava/net/HttpURLConnection; */
    public static Object G(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i9.Connection$d) arg1).m();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.i9.Connection$a) arg1).i();
                    o0 = ((api.java.net.URL) o0).openConnection();
                    block = 3; continue;
                case 2:
                    o0 = ((api.i9.Connection$a) arg1).i();
                    o1 = ((api.i9.Connection$d) arg1).m();
                    o0 = ((api.java.net.URL) o0).openConnection(o1);
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.net.HttpURLConnection.class);
                    o1 = ((api.i9.Connection$a) arg1).j();
                    o1 = ((api.java.lang.Enum) o1).name();
                    ((api.java.net.HttpURLConnection) o0).setRequestMethod(o1);
                    i1 = 0;
                    o1 = null;
                    ((api.java.net.HttpURLConnection) o0).setInstanceFollowRedirects(i1);
                    i1 = ((api.i9.Connection$d) arg1).g();
                    ((api.java.net.URLConnection) o0).setConnectTimeout(i1);
                    i1 = ((api.i9.Connection$d) arg1).g();
                    i1 = i1 / 2;
                    ((api.java.net.URLConnection) o0).setReadTimeout(i1);
                    o1 = ((api.i9.Connection$d) arg1).k();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = (o0 instanceof api.javax.net.ssl.HttpsURLConnection ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.javax.net.ssl.HttpsURLConnection.class);
                    o2 = ((api.i9.Connection$d) arg1).k();
                    ((api.javax.net.ssl.HttpsURLConnection) o1).setSSLSocketFactory(o2);
                case 6:
                    o1 = ((api.i9.Connection$a) arg1).j();
                    i1 = ((api.i9.Connection$c) o1).hasBody();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                    ((api.java.net.URLConnection) o0).setDoOutput(i1);
                case 8:
                    o1 = ((api.i9.Connection$a) arg1).o();
                    i1 = ((api.java.util.Map) o1).size();
                    if (i1 <= 0) { block = 10; continue; }
                case 9:
                    o1 = "Cookie";
                    o2 = api.j9.HttpConnection$d.K(arg1);
                    ((api.java.net.URLConnection) o0).addRequestProperty(o1, o2);
                case 10:
                    arg1 = ((api.i9.Connection$a) arg1).n();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.java.util.List) o2).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.Map$Entry) o1).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.java.net.URLConnection) o0).addRequestProperty(o4, o3);
                    block = 13; continue;
                case 15:
                    return o0;
            }
        }
    }

    /** H(Ljava/net/HttpURLConnection;)Ljava/util/LinkedHashMap; */
    public static Object H(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.java.net.HttpURLConnection) arg1).getHeaderFieldKey(i1);
                    o3 = ((api.java.net.HttpURLConnection) arg1).getHeaderField(i1);
                    if (o2 != null) { block = 4; continue; }
                case 2:
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    i1 = i1 + 1;
                    if (o2 == null) { block = 1; continue; }
                case 5:
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i4 = ((api.java.util.AbstractMap) o0).containsKey(o2);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.LinkedHashMap) o0).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    ((api.java.util.List) o2).add(o3);
                    block = 1; continue;
                case 9:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.java.util.ArrayList) o4).add(o3);
                    ((api.java.util.AbstractMap) o0).put(o2, o4);
                    block = 1; continue;
            }
        }
    }

    /** I(Li9/a$d;)Lj9/c$d; */
    public static Object I(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.j9.HttpConnection$d.J(arg1, o0);
        return arg1;
    }

    /** J(Li9/a$d;Lj9/c$d;)Lj9/c$d; */
    public static Object J(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Content-Encoding";
                    o1 = "Location";
                    o2 = "Request must not be null";
                    api.j9.Validate.k(arg1, o2);
                    o2 = ((api.i9.Connection$a) arg1).i();
                    o3 = "URL must be specified to connect";
                    api.j9.Validate.k(o2, o3);
                    o2 = ((api.i9.Connection$a) arg1).i();
                    o2 = ((api.java.net.URL) o2).getProtocol();
                    o3 = "http";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 4; continue; }
                case 1:
                    o3 = "https";
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.net.MalformedURLException.$allocate();
                    arg2 = "Only http & https protocols supported";
                    ((api.java.net.MalformedURLException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    o2 = ((api.i9.Connection$a) arg1).j();
                    i2 = ((api.i9.Connection$c) o2).hasBody();
                    o3 = ((api.i9.Connection$d) arg1).t();
                    i4 = 1;
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i3 = i4;
                    block = 7; continue;
                case 6:
                    i3 = 0;
                    o3 = null;
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Cannot set a request body for HTTP method ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = ((api.i9.Connection$a) arg1).j();
                    ((api.java.lang.StringBuilder) o5).append$2(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.j9.Validate.c(i3, o5);
                case 9:
                    o5 = ((api.i9.Connection$d) arg1).data();
                    i5 = ((api.java.util.Collection) o5).size();
                    i6 = 0;
                    o6 = null;
                    if (i5 <= 0) { block = 13; continue; }
                case 10:
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    api.j9.HttpConnection$d.N(arg1);
                    block = 15; continue;
                case 13:
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = api.j9.HttpConnection$d.O(arg1);
                    block = 16; continue;
                case 15:
                    o2 = o6;
                case 16:
                    l7 = api.java.lang.System.nanoTime();
                    o3 = api.j9.HttpConnection$d.G(arg1);
                case 17:
                    try {
                        ((api.java.net.URLConnection) o3).connect();
                        i5 = ((api.java.net.URLConnection) o3).getDoOutput();
                        if (i5 == 0) { block = 20; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    try {
                        o5 = ((api.java.net.URLConnection) o3).getOutputStream();
                        api.j9.HttpConnection$d.Q(arg1, o5, o2);
                        block = 20; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        arg1 = caughtError;
                        block = 60; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 20:
                    try {
                        i2 = ((api.java.net.HttpURLConnection) o3).getResponseCode();
                        o5 = api.j9.HttpConnection$d.$allocate();
                        ((api.j9.HttpConnection$d) o5).$init(arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 21:
                    try {
                        ((api.j9.HttpConnection$d) o5).P(o3, arg2);
                        ((api.j9.HttpConnection$d) o5).o = arg1;
                        iA1 = ((api.j9.HttpConnection$d) o5).f(o1);
                        if (iA1 == 0) { block = 33; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 22:
                    try {
                        iA1 = ((api.i9.Connection$d) arg1).p();
                        if (iA1 == 0) { block = 33; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 23:
                    try {
                        iA1 = 307;
                        if (i2 == iA1) { block = 26; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    try {
                        arg2 = api.i9.Connection$c.GET;
                        ((api.i9.Connection$a) arg1).c(arg2);
                        arg2 = ((api.i9.Connection$d) arg1).data();
                        ((api.java.util.Collection) arg2).clear();
                        ((api.i9.Connection$d) arg1).e(o6);
                        arg2 = "Content-Type";
                        ((api.i9.Connection$a) arg1).r(arg2);
                        block = 26; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        arg1 = caughtError;
                        o6 = o5;
                        block = 60; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 26:
                    try {
                        arg2 = ((api.j9.HttpConnection$d) o5).s(o1);
                        o0 = "http:/";
                        i0 = ((api.java.lang.String) arg2).startsWith(o0);
                        if (i0 == 0) { block = 29; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 27:
                    try {
                        i0 = 6;
                        i1 = ((api.java.lang.String) arg2).charAt(i0);
                        i2 = 47;
                        if (i1 == i2) { block = 29; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 28:
                    try {
                        arg2 = ((api.java.lang.String) arg2).substring(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 29:
                    try {
                        o0 = ((api.i9.Connection$a) arg1).i();
                        arg2 = api.k9.StringUtil.p(o0, arg2);
                        arg2 = api.j9.HttpConnection.h(arg2);
                        ((api.i9.Connection$a) arg1).w(arg2);
                        arg2 = ((api.j9.HttpConnection$b) o5).d;
                        arg2 = ((api.java.util.Map) arg2).entrySet();
                        arg2 = ((api.java.util.Set) arg2).iterator();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 30:
                    try {
                        i0 = ((api.java.util.Iterator) arg2).hasNext();
                        if (i0 == 0) { block = 32; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 31:
                    try {
                        o0 = ((api.java.util.Iterator) arg2).next();
                        o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                        o1 = ((api.java.util.Map$Entry) o0).getKey();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        o0 = ((api.java.util.Map$Entry) o0).getValue();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        ((api.i9.Connection$a) arg1).l(o1, o0);
                        block = 30; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 32:
                    try {
                        arg1 = api.j9.HttpConnection$d.J(arg1, o5);
                        return arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 33:
                    try {
                        iA1 = 200;
                        if (i2 < iA1) { block = 35; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 34:
                    try {
                        iA1 = 400;
                        if (i2 < iA1) { block = 36; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 35:
                    try {
                        iA1 = ((api.i9.Connection$d) arg1).a();
                        if (iA1 == 0) { block = 59; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 36:
                    try {
                        arg2 = ((api.j9.HttpConnection$d) o5).F();
                        if (arg2 == null) { block = 42; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 37:
                    try {
                        i1 = ((api.i9.Connection$d) arg1).h();
                        if (i1 != 0) { block = 42; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 38:
                    try {
                        o1 = "text/";
                        i1 = ((api.java.lang.String) arg2).startsWith(o1);
                        if (i1 != 0) { block = 42; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 39:
                    try {
                        o1 = api.j9.HttpConnection$d.p;
                        o1 = ((api.java.util.regex.Pattern) o1).matcher(arg2);
                        i1 = ((api.java.util.regex.Matcher) o1).matches();
                        if (i1 == 0) { block = 41; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 40:
                    try {
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 41:
                    try {
                        o0 = api.i9.UnsupportedMimeTypeException.$allocate();
                        o1 = "Unhandled content type. Must be text/*, application/xml, or application/*+xml";
                        arg1 = ((api.i9.Connection$a) arg1).i();
                        arg1 = ((api.java.net.URL) arg1).$toString();
                        ((api.i9.UnsupportedMimeTypeException) o0).$init(o1, arg2, arg1);
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 42:
                    try {
                        if (arg2 == null) { block = 47; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 43:
                    try {
                        o1 = api.j9.HttpConnection$d.p;
                        arg2 = ((api.java.util.regex.Pattern) o1).matcher(arg2);
                        iA1 = ((api.java.util.regex.Matcher) arg2).matches();
                        if (iA1 == 0) { block = 47; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 44:
                    try {
                        iA1 = (arg1 instanceof api.j9.HttpConnection$c ? 1 : 0);
                        if (iA1 == 0) { block = 47; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 45:
                    try {
                        arg2 = arg1;
                        arg2 = bridge.Runtime.cast(arg2, api.j9.HttpConnection$c.class);
                        iA1 = api.j9.HttpConnection$c.F(arg2);
                        if (iA1 != 0) { block = 47; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 46:
                    try {
                        arg2 = api.org.jsoup.parser.Parser.f();
                        ((api.i9.Connection$d) arg1).v(arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 47:
                    try {
                        arg2 = ((api.j9.HttpConnection$d) o5).k;
                        arg2 = api.j9.DataUtil.d(arg2);
                        ((api.j9.HttpConnection$d) o5).j = arg2;
                        iA1 = ((api.java.net.URLConnection) o3).getContentLength();
                        if (iA1 == 0) { block = 57; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 48:
                    try {
                        arg2 = ((api.i9.Connection$a) arg1).j();
                        o1 = api.i9.Connection$c.HEAD;
                        if (arg2 == o1) { block = 57; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 49:
                    try {
                        ((api.j9.HttpConnection$d) o5).h = o6;
                        arg2 = ((api.java.net.HttpURLConnection) o3).getErrorStream();
                        if (arg2 == null) { block = 51; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 50:
                    try {
                        arg2 = ((api.java.net.HttpURLConnection) o3).getErrorStream();
                        block = 52; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 51:
                    try {
                        arg2 = ((api.java.net.URLConnection) o3).getInputStream();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 52:
                    try {
                        ((api.j9.HttpConnection$d) o5).h = arg2;
                        arg2 = "gzip";
                        iA1 = ((api.j9.HttpConnection$d) o5).B(o0, arg2);
                        if (iA1 == 0) { block = 54; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 53:
                    try {
                        arg2 = api.java.util.zip.GZIPInputStream.$allocate();
                        o0 = ((api.j9.HttpConnection$d) o5).h;
                        ((api.java.util.zip.GZIPInputStream) arg2).$init(o0);
                        ((api.j9.HttpConnection$d) o5).h = arg2;
                        block = 56; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 54:
                    try {
                        arg2 = "deflate";
                        iA1 = ((api.j9.HttpConnection$d) o5).B(o0, arg2);
                        if (iA1 == 0) { block = 56; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 55:
                    try {
                        arg2 = api.java.util.zip.InflaterInputStream.$allocate();
                        o0 = ((api.j9.HttpConnection$d) o5).h;
                        o1 = api.java.util.zip.Inflater.$allocate();
                        ((api.java.util.zip.Inflater) o1).$init(i4);
                        ((api.java.util.zip.InflaterInputStream) arg2).$init(o0, o1);
                        ((api.j9.HttpConnection$d) o5).h = arg2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 56:
                    try {
                        arg2 = ((api.j9.HttpConnection$d) o5).h;
                        i0 = ((api.i9.Connection$d) arg1).u();
                        i1 = 32768;
                        arg2 = api.k9.ConstrainableInputStream.p(arg2, i1, i0);
                        iA0 = ((api.i9.Connection$d) arg1).g();
                        l0 = (long) iA0;
                        arg1 = ((api.k9.ConstrainableInputStream) arg2).n(l7, l0);
                        ((api.j9.HttpConnection$d) o5).h = arg1;
                        block = 58; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 57:
                    try {
                        arg1 = api.j9.DataUtil.c();
                        ((api.j9.HttpConnection$d) o5).g = arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 58:
                    ((api.j9.HttpConnection$d) o5).l = i4;
                    return o5;
                case 59:
                    try {
                        arg2 = api.i9.HttpStatusException.$allocate();
                        o0 = "HTTP error fetching URL";
                        arg1 = ((api.i9.Connection$a) arg1).i();
                        arg1 = ((api.java.net.URL) arg1).$toString();
                        ((api.i9.HttpStatusException) arg2).$init(o0, i2, arg1);
                        throw (Throwable) arg2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 60:
                    if (o6 == null) { block = 62; continue; }
                case 61:
                    ((api.j9.HttpConnection$d) o6).M();
                case 62:
                    throw (Throwable) arg1;
            }
        }
    }

    /** K(Li9/a$d;)Ljava/lang/String; */
    public static Object K(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b();
                    arg1 = ((api.i9.Connection$a) arg1).o();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i1 = 1;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o3 = "; ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i3 = 61;
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 6:
                    arg1 = api.k9.StringUtil.n(o0);
                    return arg1;
            }
        }
    }

    /** N(Li9/a$d;)V */
    public static void N(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i9.Connection$a) arg1).i();
                    o1 = api.k9.StringUtil.b();
                    o2 = ((api.java.net.URL) o0).getProtocol();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "://";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.net.URL) o0).getAuthority();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.net.URL) o0).getPath();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "?";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.net.URL) o0).getQuery();
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.net.URL) o0).getQuery();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = i3;
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    o2 = ((api.i9.Connection$d) arg1).data();
                    o2 = ((api.java.util.Collection) o2).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.i9.Connection$b.class);
                    i5 = ((api.i9.Connection$b) o4).b();
                    o6 = "InputStream data not supported in URL query string.";
                    api.j9.Validate.c(i5, o6);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i5 = 38;
                    ((api.java.lang.StringBuilder) o1).append$3(i5);
                    block = 8; continue;
                case 7:
                    i0 = i3;
                case 8:
                    o5 = ((api.i9.Connection$b) o4).a();
                    o6 = "UTF-8";
                    o5 = api.java.net.URLEncoder.encode(o5, o6);
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    i5 = 61;
                    ((api.java.lang.StringBuilder) o1).append$3(i5);
                    o4 = ((api.i9.Connection$b) o4).value();
                    o4 = api.java.net.URLEncoder.encode(o4, o6);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    block = 4; continue;
                case 9:
                    o0 = api.java.net.URL.$allocate();
                    o1 = api.k9.StringUtil.n(o1);
                    ((api.java.net.URL) o0).$init(o1);
                    ((api.i9.Connection$a) arg1).w(o0);
                    arg1 = ((api.i9.Connection$d) arg1).data();
                    ((api.java.util.Collection) arg1).clear();
                    return;
            }
        }
    }

    /** O(Li9/a$d;)Ljava/lang/String; */
    public static Object O(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Content-Type";
                    i1 = ((api.i9.Connection$a) arg1).f(o0);
                    o2 = "multipart/form-data; boundary=";
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.i9.Connection$a) arg1).s(o0);
                    o3 = "multipart/form-data";
                    i1 = ((api.java.lang.String) o1).contains(o3);
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.i9.Connection$a) arg1).s(o0);
                    o3 = "boundary";
                    i1 = ((api.java.lang.String) o1).contains(o3);
                    if (i1 != 0) { block = 7; continue; }
                case 3:
                    o1 = api.j9.DataUtil.e();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.i9.Connection$a) arg1).d(o0, o2);
                    block = 8; continue;
                case 4:
                    i1 = api.j9.HttpConnection.c(arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.j9.DataUtil.e();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.i9.Connection$a) arg1).d(o0, o2);
                    block = 8; continue;
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "application/x-www-form-urlencoded; charset=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.i9.Connection$d) arg1).b();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.i9.Connection$a) arg1).d(o0, o1);
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    return o1;
            }
        }
    }

    /** Q(Li9/a$d;Ljava/io/OutputStream;Ljava/lang/String;)V */
    public static void Q(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i9.Connection$d) arg1).data();
                    o1 = api.java.io.BufferedWriter.$allocate();
                    o2 = api.java.io.OutputStreamWriter.$allocate();
                    o3 = ((api.i9.Connection$d) arg1).b();
                    ((api.java.io.OutputStreamWriter) o2).$init(arg2, o3);
                    ((api.java.io.BufferedWriter) o1).$init(o2);
                    if (arg3 == null) { block = 11; continue; }
                case 1:
                    arg1 = ((api.java.util.Collection) o0).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    o2 = "--";
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.i9.Connection$b.class);
                    ((api.java.io.Writer) o1).write(o2);
                    ((api.java.io.Writer) o1).write(arg3);
                    o2 = "\r\n";
                    ((api.java.io.Writer) o1).write(o2);
                    o3 = "Content-Disposition: form-data; name=\"";
                    ((api.java.io.Writer) o1).write(o3);
                    o3 = ((api.i9.Connection$b) o0).a();
                    o3 = api.j9.HttpConnection.d(o3);
                    ((api.java.io.Writer) o1).write(o3);
                    o3 = "\"";
                    ((api.java.io.Writer) o1).write(o3);
                    i3 = ((api.i9.Connection$b) o0).b();
                    o4 = "\r\n\r\n";
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    o3 = "; filename=\"";
                    ((api.java.io.Writer) o1).write(o3);
                    o3 = ((api.i9.Connection$b) o0).value();
                    o3 = api.j9.HttpConnection.d(o3);
                    ((api.java.io.Writer) o1).write(o3);
                    o3 = "\"\r\nContent-Type: ";
                    ((api.java.io.Writer) o1).write(o3);
                    o3 = ((api.i9.Connection$b) o0).j();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o3 = ((api.i9.Connection$b) o0).j();
                    block = 7; continue;
                case 6:
                    o3 = "application/octet-stream";
                case 7:
                    ((api.java.io.Writer) o1).write(o3);
                    ((api.java.io.Writer) o1).write(o4);
                    ((api.java.io.BufferedWriter) o1).flush();
                    o0 = ((api.i9.Connection$b) o0).o();
                    api.j9.DataUtil.a(o0, arg2);
                    ((api.java.io.OutputStream) arg2).flush();
                    block = 9; continue;
                case 8:
                    ((api.java.io.Writer) o1).write(o4);
                    o0 = ((api.i9.Connection$b) o0).value();
                    ((api.java.io.Writer) o1).write(o0);
                case 9:
                    ((api.java.io.Writer) o1).write(o2);
                    block = 2; continue;
                case 10:
                    ((api.java.io.Writer) o1).write(o2);
                    ((api.java.io.Writer) o1).write(arg3);
                    ((api.java.io.Writer) o1).write(o2);
                    block = 19; continue;
                case 11:
                    arg2 = ((api.i9.Connection$d) arg1).t();
                    if (arg2 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.i9.Connection$d) arg1).t();
                    ((api.java.io.Writer) o1).write(arg1);
                    block = 19; continue;
                case 13:
                    arg2 = ((api.java.util.Collection) o0).iterator();
                    iA2 = 1;
                case 14:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 19; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.i9.Connection$b.class);
                    if (iA2 != 0) { block = 17; continue; }
                case 16:
                    i2 = 38;
                    ((api.java.io.Writer) o1).append(i2);
                    block = 18; continue;
                case 17:
                    iA2 = 0;
                    arg3 = null;
                case 18:
                    o2 = ((api.i9.Connection$b) o0).a();
                    o3 = ((api.i9.Connection$d) arg1).b();
                    o2 = api.java.net.URLEncoder.encode(o2, o3);
                    ((api.java.io.Writer) o1).write(o2);
                    i2 = 61;
                    ((api.java.io.BufferedWriter) o1).write(i2);
                    o0 = ((api.i9.Connection$b) o0).value();
                    o2 = ((api.i9.Connection$d) arg1).b();
                    o0 = api.java.net.URLEncoder.encode(o0, o2);
                    ((api.java.io.Writer) o1).write(o0);
                    block = 14; continue;
                case 19:
                    ((api.java.io.BufferedWriter) o1).close();
                    return;
            }
        }
    }

    /** A(Ljava/lang/String;)Z */
    public static int A(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.j9.HttpConnection$b) self).$parent$A(arg1);
        return iA1;
    }

    /** B(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int B(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.j9.HttpConnection$b) self).$parent$B(arg1, arg2);
        return iA1;
    }

    /** C(Ljava/lang/String;)Ljava/util/List; */
    public static Object C(Object self, Object arg1) throws Throwable {
        arg1 = ((api.j9.HttpConnection$b) self).$parent$C(arg1);
        return arg1;
    }

    /** F()Ljava/lang/String; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection$d) self).k;
        return o0;
    }

    /** L(Ljava/util/Map;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o2 = "Set-Cookie";
                    i2 = ((api.java.lang.String) o1).equalsIgnoreCase(o2);
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    o2 = ((api.java.util.List) o0).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    o4 = api.org.jsoup.parser.TokenQueue.$allocate();
                    ((api.org.jsoup.parser.TokenQueue) o4).$init(o3);
                    o3 = "=";
                    o3 = ((api.org.jsoup.parser.TokenQueue) o4).b(o3);
                    o3 = ((api.java.lang.String) o3).trim();
                    o5 = ";";
                    o4 = ((api.org.jsoup.parser.TokenQueue) o4).g(o5);
                    o4 = ((api.java.lang.String) o4).trim();
                    i5 = ((api.java.lang.String) o3).length();
                    if (i5 <= 0) { block = 6; continue; }
                case 10:
                    ((api.j9.HttpConnection$d) self).l(o3, o4);
                    block = 6; continue;
                case 11:
                    o0 = ((api.java.util.List) o0).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.j9.HttpConnection$d) self).x(o1, o2);
                    block = 12; continue;
                case 14:
                    return;
            }
        }
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j9.HttpConnection$d) self).h;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        ((api.java.io.InputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.j9.HttpConnection$d) self).h = o1;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    ((api.j9.HttpConnection$d) self).h = o1;
                    throw (Throwable) o0;
                case 4:
                    o0 = ((api.j9.HttpConnection$d) self).i;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.java.net.HttpURLConnection) o0).disconnect();
                    ((api.j9.HttpConnection$d) self).i = o1;
                case 6:
                    return;
            }
        }
    }

    /** P(Ljava/net/HttpURLConnection;Lj9/c$d;)V */
    public static void P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.j9.HttpConnection$d) self).i = arg1;
                    o0 = ((api.java.net.HttpURLConnection) arg1).getRequestMethod();
                    o0 = api.i9.Connection$c.valueOf(o0);
                    ((api.j9.HttpConnection$b) self).b = o0;
                    o0 = ((api.java.net.URLConnection) arg1).getURL();
                    ((api.j9.HttpConnection$b) self).a = o0;
                    i0 = ((api.java.net.HttpURLConnection) arg1).getResponseCode();
                    ((api.j9.HttpConnection$d) self).e = i0;
                    o0 = ((api.java.net.HttpURLConnection) arg1).getResponseMessage();
                    ((api.j9.HttpConnection$d) self).f = o0;
                    o0 = ((api.java.net.URLConnection) arg1).getContentType();
                    ((api.j9.HttpConnection$d) self).k = o0;
                    arg1 = api.j9.HttpConnection$d.H(arg1);
                    ((api.j9.HttpConnection$d) self).L(arg1);
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.j9.HttpConnection$d) arg2).o();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i1 = ((api.j9.HttpConnection$d) self).A(o1);
                    if (i1 != 0) { block = 2; continue; }
                case 4:
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.j9.HttpConnection$d) self).l(o1, o0);
                    block = 2; continue;
                case 5:
                    ((api.j9.HttpConnection$d) arg2).M();
                case 6:
                    return;
            }
        }
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.j9.HttpConnection$b) self).$parent$f(arg1);
        return iA1;
    }

    /** i()Ljava/net/URL; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection$b) self).$parent$i();
        return o0;
    }

    /** l(Ljava/lang/String;Ljava/lang/String;)Li9/a$a; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.j9.HttpConnection$b) self).$parent$l(arg1, arg2);
        return arg1;
    }

    /** o()Ljava/util/Map; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j9.HttpConnection$b) self).$parent$o();
        return o0;
    }

    /** q()Ll9/f; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j9.HttpConnection$d) self).l;
                    o1 = "Request must be executed (with .execute(), .get(), or .post() before parsing response";
                    api.j9.Validate.e(i0, o1);
                    o0 = ((api.j9.HttpConnection$d) self).g;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.io.ByteArrayInputStream.$allocate();
                    o1 = ((api.j9.HttpConnection$d) self).g;
                    o1 = ((api.java.nio.ByteBuffer) o1).array();
                    ((api.java.io.ByteArrayInputStream) o0).$init(o1);
                    ((api.j9.HttpConnection$d) self).h = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.j9.HttpConnection$d) self).m = i0;
                case 2:
                    i0 = ((api.j9.HttpConnection$d) self).m;
                    o1 = "Input stream already read and parsed, cannot re-read.";
                    api.j9.Validate.c(i0, o1);
                    o0 = ((api.j9.HttpConnection$d) self).h;
                    o1 = ((api.j9.HttpConnection$d) self).j;
                    o2 = ((api.j9.HttpConnection$b) self).a;
                    o2 = ((api.java.net.URL) o2).toExternalForm();
                    o3 = ((api.j9.HttpConnection$d) self).o;
                    o3 = ((api.i9.Connection$d) o3).parser();
                    o0 = api.j9.DataUtil.f(o0, o1, o2, o3);
                    o1 = ((api.l9.Document) o0).R0();
                    o1 = ((api.l9.Document$a) o1).a();
                    o1 = ((api.java.nio.charset.Charset) o1).name();
                    ((api.j9.HttpConnection$d) self).j = o1;
                    i1 = 1;
                    ((api.j9.HttpConnection$d) self).m = i1;
                    ((api.j9.HttpConnection$d) self).M();
                    return o0;
            }
        }
    }

    /** r(Ljava/lang/String;)Li9/a$a; */
    public static Object r(Object self, Object arg1) throws Throwable {
        arg1 = ((api.j9.HttpConnection$b) self).$parent$r(arg1);
        return arg1;
    }

    /** s(Ljava/lang/String;)Ljava/lang/String; */
    public static Object s(Object self, Object arg1) throws Throwable {
        arg1 = ((api.j9.HttpConnection$b) self).$parent$s(arg1);
        return arg1;
    }

    /** x(Ljava/lang/String;Ljava/lang/String;)Li9/a$a; */
    public static Object x(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.j9.HttpConnection$b) self).$parent$x(arg1, arg2);
        return arg1;
    }
}
