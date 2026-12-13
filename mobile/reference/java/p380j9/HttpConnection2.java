package p380j9;

import androidx.browser.trusted.sharing.ShareTarget;
import ch.qos.logback.classic.spi.CallerData;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.parser.C9907g;
import org.jsoup.parser.TokenQueue;
import p369i9.Connection;
import p369i9.HttpStatusException;
import p369i9.UnsupportedMimeTypeException;
import p391k9.ConstrainableInputStream;
import p391k9.Normalizer;
import p391k9.StringUtil2;
import p402l9.Document2;

/* JADX INFO: renamed from: j9.c, reason: use source file name */
/* JADX INFO: compiled from: HttpConnection.java */
/* JADX INFO: loaded from: classes3.dex */
public class HttpConnection2 implements Connection {

    /* JADX INFO: renamed from: a */
    public Connection.d f36112a = new c();

    /* JADX INFO: renamed from: b */
    public Connection.e f36113b = new d();

    /* JADX INFO: renamed from: j9.c$b */
    /* JADX INFO: compiled from: HttpConnection.java */
    public static abstract class b<T extends Connection.a> implements Connection.a<T> {

        /* JADX INFO: renamed from: a */
        public URL f36114a;

        /* JADX INFO: renamed from: b */
        public Connection.c f36115b;

        /* JADX INFO: renamed from: c */
        public Map<String, List<String>> f36116c;

        /* JADX INFO: renamed from: d */
        public Map<String, String> f36117d;

        /* JADX WARN: Code duplicated, block: B:17:0x0029  */
        /* JADX INFO: renamed from: D */
        public static boolean m33189D(byte[] bArr) {
            int i10;
            int i11;
            if (bArr.length >= 3 && (bArr[0] & 255) == 239) {
                i10 = (((bArr[1] & 255) == 187) && ((bArr[2] & 255) == 191)) ? 3 : 0;
            }
            int length = bArr.length;
            while (i10 < length) {
                byte b10 = bArr[i10];
                if ((b10 & 128) != 0) {
                    if ((b10 & 224) == 192) {
                        i11 = i10 + 1;
                    } else if ((b10 & 240) == 224) {
                        i11 = i10 + 2;
                    } else {
                        if ((b10 & 248) != 240) {
                            return false;
                        }
                        i11 = i10 + 3;
                    }
                    if (i11 >= bArr.length) {
                        return false;
                    }
                    while (i10 < i11) {
                        i10++;
                        if ((bArr[i10] & 192) != 128) {
                            return false;
                        }
                    }
                }
                i10++;
            }
            return true;
        }

        /* JADX INFO: renamed from: y */
        public static String m33190y(String str) {
            try {
                byte[] bytes = str.getBytes("ISO-8859-1");
                return !m33189D(bytes) ? str : new String(bytes, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return str;
            }
        }

        /* JADX INFO: renamed from: A */
        public boolean mo33191A(String str) {
            Validate.m33219i(str, "Cookie name must not be empty");
            return this.f36117d.containsKey(str);
        }

        /* JADX INFO: renamed from: B */
        public boolean mo33192B(String str, String str2) {
            Validate.m33218h(str);
            Validate.m33218h(str2);
            Iterator<String> it = mo33193C(str).iterator();
            while (it.hasNext()) {
                if (str2.equalsIgnoreCase(it.next())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: C */
        public List<String> mo33193C(String str) {
            Validate.m33218h(str);
            return m33196z(str);
        }

        /* JADX INFO: renamed from: E */
        public final Map.Entry<String, List<String>> m33194E(String str) {
            String strM34188a = Normalizer.m34188a(str);
            for (Map.Entry<String, List<String>> entry : this.f36116c.entrySet()) {
                if (Normalizer.m34188a(entry.getKey()).equals(strM34188a)) {
                    return entry;
                }
            }
            return null;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: c */
        public T mo29944c(Connection.c cVar) {
            Validate.m33221k(cVar, "Method must not be null");
            this.f36115b = cVar;
            return this;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: d */
        public T mo29945d(String str, String str2) {
            Validate.m33219i(str, "Header name must not be empty");
            mo29952r(str);
            mo33195x(str, str2);
            return this;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: f */
        public boolean mo29946f(String str) {
            Validate.m33219i(str, "Header name must not be empty");
            return !m33196z(str).isEmpty();
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: i */
        public URL mo29947i() {
            return this.f36114a;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: j */
        public Connection.c mo29948j() {
            return this.f36115b;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: l */
        public T mo29949l(String str, String str2) {
            Validate.m33219i(str, "Cookie name must not be empty");
            Validate.m33221k(str2, "Cookie value must not be null");
            this.f36117d.put(str, str2);
            return this;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: n */
        public Map<String, List<String>> mo29950n() {
            return this.f36116c;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: o */
        public Map<String, String> mo29951o() {
            return this.f36117d;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: r */
        public T mo29952r(String str) {
            Validate.m33219i(str, "Header name must not be empty");
            Map.Entry<String, List<String>> entryM33194E = m33194E(str);
            if (entryM33194E != null) {
                this.f36116c.remove(entryM33194E.getKey());
            }
            return this;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: s */
        public String mo29953s(String str) {
            Validate.m33221k(str, "Header name must not be null");
            List<String> listM33196z = m33196z(str);
            if (listM33196z.size() > 0) {
                return StringUtil2.m34200j(listM33196z, ", ");
            }
            return null;
        }

        @Override // p369i9.Connection.a
        /* JADX INFO: renamed from: w */
        public T mo29954w(URL url) {
            Validate.m33221k(url, "URL must not be null");
            this.f36114a = url;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public T mo33195x(String str, String str2) {
            Validate.m33218h(str);
            if (str2 == null) {
                str2 = "";
            }
            List<String> listMo33193C = mo33193C(str);
            if (listMo33193C.isEmpty()) {
                listMo33193C = new ArrayList<>();
                this.f36116c.put(str, listMo33193C);
            }
            listMo33193C.add(m33190y(str2));
            return this;
        }

        /* JADX INFO: renamed from: z */
        public final List<String> m33196z(String str) {
            Validate.m33220j(str);
            for (Map.Entry<String, List<String>> entry : this.f36116c.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
            return Collections.emptyList();
        }

        public b() {
            this.f36116c = new LinkedHashMap();
            this.f36117d = new LinkedHashMap();
        }
    }

    /* JADX INFO: renamed from: j9.c$c */
    /* JADX INFO: compiled from: HttpConnection.java */
    public static class c extends b<Connection.d> implements Connection.d {

        /* JADX INFO: renamed from: e */
        public Proxy f36118e;

        /* JADX INFO: renamed from: f */
        public int f36119f;

        /* JADX INFO: renamed from: g */
        public int f36120g;

        /* JADX INFO: renamed from: h */
        public boolean f36121h;

        /* JADX INFO: renamed from: i */
        public Collection<Connection.b> f36122i;

        /* JADX INFO: renamed from: j */
        public String f36123j;

        /* JADX INFO: renamed from: k */
        public boolean f36124k;

        /* JADX INFO: renamed from: l */
        public boolean f36125l;

        /* JADX INFO: renamed from: m */
        public C9907g f36126m;

        /* JADX INFO: renamed from: n */
        public boolean f36127n;

        /* JADX INFO: renamed from: o */
        public String f36128o;

        /* JADX INFO: renamed from: p */
        public SSLSocketFactory f36129p;

        public c() {
            super();
            this.f36123j = null;
            this.f36124k = false;
            this.f36125l = false;
            this.f36127n = false;
            this.f36128o = "UTF-8";
            this.f36119f = 30000;
            this.f36120g = 2097152;
            this.f36121h = true;
            this.f36122i = new ArrayList();
            this.f36115b = Connection.c.GET;
            mo33195x("Accept-Encoding", "gzip");
            mo33195x("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36");
            this.f36126m = C9907g.m36988b();
        }

        @Override // p380j9.HttpConnection2.b
        /* JADX INFO: renamed from: C */
        public /* bridge */ /* synthetic */ List mo33193C(String str) {
            return super.mo33193C(str);
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public c mo29969v(C9907g c9907g) {
            this.f36126m = c9907g;
            this.f36127n = true;
            return this;
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: a */
        public boolean mo29959a() {
            return this.f36124k;
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: b */
        public String mo29960b() {
            return this.f36128o;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Connection.a mo29944c(Connection.c cVar) {
            return super.mo29944c(cVar);
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ Connection.a mo29945d(String str, String str2) {
            return super.mo29945d(str, str2);
        }

        @Override // p369i9.Connection.d
        public Collection<Connection.b> data() {
            return this.f36122i;
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: e */
        public Connection.d mo29961e(String str) {
            this.f36123j = str;
            return this;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ boolean mo29946f(String str) {
            return super.mo29946f(str);
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: g */
        public int mo29962g() {
            return this.f36119f;
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: h */
        public boolean mo29963h() {
            return this.f36125l;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ URL mo29947i() {
            return super.mo29947i();
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: j */
        public /* bridge */ /* synthetic */ Connection.c mo29948j() {
            return super.mo29948j();
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: k */
        public SSLSocketFactory mo29964k() {
            return this.f36129p;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ Connection.a mo29949l(String str, String str2) {
            return super.mo29949l(str, str2);
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: m */
        public Proxy mo29965m() {
            return this.f36118e;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: n */
        public /* bridge */ /* synthetic */ Map mo29950n() {
            return super.mo29950n();
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: o */
        public /* bridge */ /* synthetic */ Map mo29951o() {
            return super.mo29951o();
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: p */
        public boolean mo29966p() {
            return this.f36121h;
        }

        @Override // p369i9.Connection.d
        public C9907g parser() {
            return this.f36126m;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: r */
        public /* bridge */ /* synthetic */ Connection.a mo29952r(String str) {
            return super.mo29952r(str);
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: s */
        public /* bridge */ /* synthetic */ String mo29953s(String str) {
            return super.mo29953s(str);
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: t */
        public String mo29967t() {
            return this.f36123j;
        }

        @Override // p369i9.Connection.d
        /* JADX INFO: renamed from: u */
        public int mo29968u() {
            return this.f36120g;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: w */
        public /* bridge */ /* synthetic */ Connection.a mo29954w(URL url) {
            return super.mo29954w(url);
        }

        @Override // p380j9.HttpConnection2.b
        /* JADX INFO: renamed from: x */
        public /* bridge */ /* synthetic */ Connection.a mo33195x(String str, String str2) {
            return super.mo33195x(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Connection m33183e(String str) {
        HttpConnection2 httpConnection2 = new HttpConnection2();
        httpConnection2.mo29943b(str);
        return httpConnection2;
    }

    /* JADX INFO: renamed from: f */
    public static String m33184f(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\"", "%22");
    }

    /* JADX INFO: renamed from: g */
    public static String m33185g(String str) {
        try {
            return m33186h(new URL(str)).toExternalForm();
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: h */
    public static URL m33186h(URL url) {
        try {
            return new URL(new URI(url.toExternalForm().replace(" ", "%20")).toASCIIString());
        } catch (MalformedURLException | URISyntaxException unused) {
            return url;
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m33187j(Connection.d dVar) {
        Iterator<Connection.b> it = dVar.data().iterator();
        while (it.hasNext()) {
            if (it.next().m29956b()) {
                return true;
            }
        }
        return false;
    }

    @Override // p369i9.Connection
    /* JADX INFO: renamed from: a */
    public Connection mo29942a(String str) {
        Validate.m33221k(str, "User agent must not be null");
        this.f36112a.mo29945d("User-Agent", str);
        return this;
    }

    @Override // p369i9.Connection
    /* JADX INFO: renamed from: b */
    public Connection mo29943b(String str) {
        Validate.m33219i(str, "Must supply a valid URL");
        try {
            this.f36112a.mo29954w(new URL(m33185g(str)));
            return this;
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Malformed URL: " + str, e10);
        }
    }

    @Override // p369i9.Connection
    public Document2 get() {
        this.f36112a.mo29944c(Connection.c.GET);
        m33188i();
        return this.f36113b.mo29970q();
    }

    /* JADX INFO: renamed from: i */
    public Connection.e m33188i() {
        d dVarM33201I = d.m33201I(this.f36112a);
        this.f36113b = dVarM33201I;
        return dVarM33201I;
    }

    /* JADX INFO: renamed from: j9.c$d */
    /* JADX INFO: compiled from: HttpConnection.java */
    public static class d extends b<Connection.e> implements Connection.e {

        /* JADX INFO: renamed from: p */
        public static final Pattern f36130p = Pattern.compile("(application|text)/\\w*\\+?xml.*");

        /* JADX INFO: renamed from: e */
        public int f36131e;

        /* JADX INFO: renamed from: f */
        public String f36132f;

        /* JADX INFO: renamed from: g */
        public ByteBuffer f36133g;

        /* JADX INFO: renamed from: h */
        public InputStream f36134h;

        /* JADX INFO: renamed from: i */
        public HttpURLConnection f36135i;

        /* JADX INFO: renamed from: j */
        public String f36136j;

        /* JADX INFO: renamed from: k */
        public String f36137k;

        /* JADX INFO: renamed from: l */
        public boolean f36138l;

        /* JADX INFO: renamed from: m */
        public boolean f36139m;

        /* JADX INFO: renamed from: n */
        public int f36140n;

        /* JADX INFO: renamed from: o */
        public Connection.d f36141o;

        public d() {
            super();
            this.f36138l = false;
            this.f36139m = false;
            this.f36140n = 0;
        }

        /* JADX INFO: renamed from: G */
        public static HttpURLConnection m33199G(Connection.d dVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) (dVar.mo29965m() == null ? dVar.mo29947i().openConnection() : dVar.mo29947i().openConnection(dVar.mo29965m()));
            httpURLConnection.setRequestMethod(dVar.mo29948j().name());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(dVar.mo29962g());
            httpURLConnection.setReadTimeout(dVar.mo29962g() / 2);
            if (dVar.mo29964k() != null && (httpURLConnection instanceof HttpsURLConnection)) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(dVar.mo29964k());
            }
            if (dVar.mo29948j().hasBody()) {
                httpURLConnection.setDoOutput(true);
            }
            if (dVar.mo29951o().size() > 0) {
                httpURLConnection.addRequestProperty("Cookie", m33203K(dVar));
            }
            for (Map.Entry<String, List<String>> entry : dVar.mo29950n().entrySet()) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), it.next());
                }
            }
            return httpURLConnection;
        }

        /* JADX INFO: renamed from: H */
        public static LinkedHashMap<String, List<String>> m33200H(HttpURLConnection httpURLConnection) {
            LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap<>();
            int i10 = 0;
            while (true) {
                String headerFieldKey = httpURLConnection.getHeaderFieldKey(i10);
                String headerField = httpURLConnection.getHeaderField(i10);
                if (headerFieldKey == null && headerField == null) {
                    return linkedHashMap;
                }
                i10++;
                if (headerFieldKey != null && headerField != null) {
                    if (linkedHashMap.containsKey(headerFieldKey)) {
                        linkedHashMap.get(headerFieldKey).add(headerField);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(headerField);
                        linkedHashMap.put(headerFieldKey, arrayList);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: I */
        public static d m33201I(Connection.d dVar) {
            return m33202J(dVar, null);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x008b A[Catch: IOException -> 0x0093, TryCatch #1 {IOException -> 0x0093, blocks: (B:24:0x0082, B:26:0x008b, B:29:0x0096), top: B:99:0x0082 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x01eb A[Catch: IOException -> 0x00c9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00c9, blocks: (B:30:0x009f, B:32:0x00aa, B:36:0x00b4, B:39:0x00cd, B:41:0x00d9, B:43:0x00e2, B:44:0x00e6, B:45:0x00ff, B:47:0x0105, B:48:0x011b, B:56:0x012e, B:58:0x0134, B:60:0x013a, B:62:0x0142, B:65:0x014f, B:66:0x015e, B:68:0x0161, B:70:0x016d, B:72:0x0171, B:74:0x017a, B:75:0x0181, B:77:0x018f, B:79:0x0197, B:81:0x019f, B:83:0x01a8, B:85:0x01b2, B:89:0x01d2, B:86:0x01bc, B:88:0x01c4, B:82:0x01a4, B:90:0x01eb, B:54:0x0128, B:93:0x01f4, B:94:0x0203), top: B:98:0x009f }] */
        /* JADX INFO: renamed from: J */
        public static d m33202J(Connection.d dVar, d dVar2) throws IOException {
            String strM33205O;
            HttpURLConnection httpURLConnectionM33199G;
            int responseCode;
            d dVar3;
            String strM33207F;
            Validate.m33221k(dVar, "Request must not be null");
            Validate.m33221k(dVar.mo29947i(), "URL must be specified to connect");
            String protocol = dVar.mo29947i().getProtocol();
            if (!protocol.equals("http") && !protocol.equals("https")) {
                throw new MalformedURLException("Only http & https protocols supported");
            }
            boolean zHasBody = dVar.mo29948j().hasBody();
            boolean z9 = dVar.mo29967t() != null;
            if (!zHasBody) {
                Validate.m33213c(z9, "Cannot set a request body for HTTP method " + dVar.mo29948j());
            }
            d dVar4 = null;
            try {
                try {
                    if (dVar.data().size() <= 0 || (zHasBody && !z9)) {
                        strM33205O = zHasBody ? m33205O(dVar) : null;
                        long jNanoTime = System.nanoTime();
                        httpURLConnectionM33199G = m33199G(dVar);
                        httpURLConnectionM33199G.connect();
                        if (httpURLConnectionM33199G.getDoOutput()) {
                            m33206Q(dVar, httpURLConnectionM33199G.getOutputStream(), strM33205O);
                        }
                        responseCode = httpURLConnectionM33199G.getResponseCode();
                        dVar3 = new d(dVar2);
                        dVar3.m33210P(httpURLConnectionM33199G, dVar2);
                        dVar3.f36141o = dVar;
                        if (!dVar3.mo29946f("Location") && dVar.mo29966p()) {
                            if (responseCode != 307) {
                                dVar.mo29944c(Connection.c.GET);
                                dVar.data().clear();
                                dVar.mo29961e(null);
                                dVar.mo29952r("Content-Type");
                            }
                            String strMo29953s = dVar3.mo29953s("Location");
                            if (strMo29953s.startsWith("http:/") && strMo29953s.charAt(6) != '/') {
                                strMo29953s = strMo29953s.substring(6);
                            }
                            dVar.mo29954w(HttpConnection2.m33186h(StringUtil2.m34206p(dVar.mo29947i(), strMo29953s)));
                            for (Map.Entry<String, String> entry : dVar3.f36117d.entrySet()) {
                                dVar.mo29949l(entry.getKey(), entry.getValue());
                            }
                            return m33202J(dVar, dVar3);
                        }
                        if ((responseCode >= 200 || responseCode >= 400) && !dVar.mo29959a()) {
                            throw new HttpStatusException("HTTP error fetching URL", responseCode, dVar.mo29947i().toString());
                        }
                        strM33207F = dVar3.m33207F();
                        if (strM33207F != null && !dVar.mo29963h() && !strM33207F.startsWith("text/") && !f36130p.matcher(strM33207F).matches()) {
                            throw new UnsupportedMimeTypeException("Unhandled content type. Must be text/*, application/xml, or application/*+xml", strM33207F, dVar.mo29947i().toString());
                        }
                        if (strM33207F != null && f36130p.matcher(strM33207F).matches() && (dVar instanceof c) && !((c) dVar).f36127n) {
                            dVar.mo29969v(C9907g.m36989f());
                        }
                        dVar3.f36136j = DataUtil.m33174d(dVar3.f36137k);
                        if (httpURLConnectionM33199G.getContentLength() != 0 || dVar.mo29948j() == Connection.c.HEAD) {
                            dVar3.f36133g = DataUtil.m33173c();
                        } else {
                            dVar3.f36134h = null;
                            dVar3.f36134h = httpURLConnectionM33199G.getErrorStream() != null ? httpURLConnectionM33199G.getErrorStream() : httpURLConnectionM33199G.getInputStream();
                            if (dVar3.mo33192B("Content-Encoding", "gzip")) {
                                dVar3.f36134h = new GZIPInputStream(dVar3.f36134h);
                            } else if (dVar3.mo33192B("Content-Encoding", "deflate")) {
                                dVar3.f36134h = new InflaterInputStream(dVar3.f36134h, new Inflater(true));
                            }
                            dVar3.f36134h = ConstrainableInputStream.m34184p(dVar3.f36134h, 32768, dVar.mo29968u()).m34187n(jNanoTime, dVar.mo29962g());
                        }
                        dVar3.f36138l = true;
                        return dVar3;
                    }
                    m33204N(dVar);
                    dVar3.m33210P(httpURLConnectionM33199G, dVar2);
                    dVar3.f36141o = dVar;
                    if (!dVar3.mo29946f("Location")) {
                    }
                    if (responseCode >= 200) {
                        throw new HttpStatusException("HTTP error fetching URL", responseCode, dVar.mo29947i().toString());
                    }
                    throw new HttpStatusException("HTTP error fetching URL", responseCode, dVar.mo29947i().toString());
                    strM33207F = dVar3.m33207F();
                    if (strM33207F != null) {
                        throw new UnsupportedMimeTypeException("Unhandled content type. Must be text/*, application/xml, or application/*+xml", strM33207F, dVar.mo29947i().toString());
                    }
                    if (strM33207F != null) {
                        dVar.mo29969v(C9907g.m36989f());
                    }
                    dVar3.f36136j = DataUtil.m33174d(dVar3.f36137k);
                    if (httpURLConnectionM33199G.getContentLength() != 0) {
                        dVar3.f36133g = DataUtil.m33173c();
                    } else {
                        dVar3.f36133g = DataUtil.m33173c();
                    }
                    dVar3.f36138l = true;
                    return dVar3;
                } catch (IOException e10) {
                    e = e10;
                    dVar4 = dVar3;
                    if (dVar4 != null) {
                        dVar4.m33209M();
                    }
                    throw e;
                }
                httpURLConnectionM33199G.connect();
                if (httpURLConnectionM33199G.getDoOutput()) {
                    m33206Q(dVar, httpURLConnectionM33199G.getOutputStream(), strM33205O);
                }
                responseCode = httpURLConnectionM33199G.getResponseCode();
                dVar3 = new d(dVar2);
            } catch (IOException e11) {
                e = e11;
            }
            long jNanoTime2 = System.nanoTime();
            httpURLConnectionM33199G = m33199G(dVar);
        }

        /* JADX INFO: renamed from: K */
        public static String m33203K(Connection.d dVar) {
            StringBuilder sbM34192b = StringUtil2.m34192b();
            boolean z9 = true;
            for (Map.Entry<String, String> entry : dVar.mo29951o().entrySet()) {
                if (z9) {
                    z9 = false;
                } else {
                    sbM34192b.append("; ");
                }
                sbM34192b.append(entry.getKey());
                sbM34192b.append('=');
                sbM34192b.append(entry.getValue());
            }
            return StringUtil2.m34204n(sbM34192b);
        }

        /* JADX INFO: renamed from: N */
        public static void m33204N(Connection.d dVar) {
            boolean z9;
            URL urlMo29947i = dVar.mo29947i();
            StringBuilder sbM34192b = StringUtil2.m34192b();
            sbM34192b.append(urlMo29947i.getProtocol());
            sbM34192b.append("://");
            sbM34192b.append(urlMo29947i.getAuthority());
            sbM34192b.append(urlMo29947i.getPath());
            sbM34192b.append(CallerData.f14938NA);
            if (urlMo29947i.getQuery() != null) {
                sbM34192b.append(urlMo29947i.getQuery());
                z9 = false;
            } else {
                z9 = true;
            }
            for (Connection.b bVar : dVar.data()) {
                Validate.m33213c(bVar.m29956b(), "InputStream data not supported in URL query string.");
                if (z9) {
                    z9 = false;
                } else {
                    sbM34192b.append('&');
                }
                sbM34192b.append(URLEncoder.encode(bVar.m29955a(), "UTF-8"));
                sbM34192b.append('=');
                sbM34192b.append(URLEncoder.encode(bVar.value(), "UTF-8"));
            }
            dVar.mo29954w(new URL(StringUtil2.m34204n(sbM34192b)));
            dVar.data().clear();
        }

        /* JADX INFO: renamed from: O */
        public static String m33205O(Connection.d dVar) {
            if (dVar.mo29946f("Content-Type")) {
                if (dVar.mo29953s("Content-Type").contains(ShareTarget.ENCODING_TYPE_MULTIPART) && !dVar.mo29953s("Content-Type").contains("boundary")) {
                    String strM33175e = DataUtil.m33175e();
                    dVar.mo29945d("Content-Type", "multipart/form-data; boundary=" + strM33175e);
                    return strM33175e;
                }
            } else {
                if (HttpConnection2.m33187j(dVar)) {
                    String strM33175e2 = DataUtil.m33175e();
                    dVar.mo29945d("Content-Type", "multipart/form-data; boundary=" + strM33175e2);
                    return strM33175e2;
                }
                dVar.mo29945d("Content-Type", "application/x-www-form-urlencoded; charset=" + dVar.mo29960b());
            }
            return null;
        }

        /* JADX INFO: renamed from: Q */
        public static void m33206Q(Connection.d dVar, OutputStream outputStream, String str) throws IOException {
            Collection<Connection.b> collectionData = dVar.data();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, dVar.mo29960b()));
            if (str != null) {
                for (Connection.b bVar : collectionData) {
                    bufferedWriter.write("--");
                    bufferedWriter.write(str);
                    bufferedWriter.write("\r\n");
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    bufferedWriter.write(HttpConnection2.m33184f(bVar.m29955a()));
                    bufferedWriter.write("\"");
                    if (bVar.m29956b()) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(HttpConnection2.m33184f(bVar.value()));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        bufferedWriter.write(bVar.m29957j() != null ? bVar.m29957j() : "application/octet-stream");
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.flush();
                        DataUtil.m33171a(bVar.m29958o(), outputStream);
                        outputStream.flush();
                    } else {
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.write(bVar.value());
                    }
                    bufferedWriter.write("\r\n");
                }
                bufferedWriter.write("--");
                bufferedWriter.write(str);
                bufferedWriter.write("--");
            } else if (dVar.mo29967t() != null) {
                bufferedWriter.write(dVar.mo29967t());
            } else {
                boolean z9 = true;
                for (Connection.b bVar2 : collectionData) {
                    if (z9) {
                        z9 = false;
                    } else {
                        bufferedWriter.append('&');
                    }
                    bufferedWriter.write(URLEncoder.encode(bVar2.m29955a(), dVar.mo29960b()));
                    bufferedWriter.write(61);
                    bufferedWriter.write(URLEncoder.encode(bVar2.value(), dVar.mo29960b()));
                }
            }
            bufferedWriter.close();
        }

        @Override // p380j9.HttpConnection2.b
        /* JADX INFO: renamed from: A */
        public /* bridge */ /* synthetic */ boolean mo33191A(String str) {
            return super.mo33191A(str);
        }

        @Override // p380j9.HttpConnection2.b
        /* JADX INFO: renamed from: B */
        public /* bridge */ /* synthetic */ boolean mo33192B(String str, String str2) {
            return super.mo33192B(str, str2);
        }

        @Override // p380j9.HttpConnection2.b
        /* JADX INFO: renamed from: C */
        public /* bridge */ /* synthetic */ List mo33193C(String str) {
            return super.mo33193C(str);
        }

        /* JADX INFO: renamed from: F */
        public String m33207F() {
            return this.f36137k;
        }

        /* JADX INFO: renamed from: L */
        public void m33208L(Map<String, List<String>> map) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    List<String> value = entry.getValue();
                    if (key.equalsIgnoreCase("Set-Cookie")) {
                        for (String str : value) {
                            if (str != null) {
                                TokenQueue tokenQueue = new TokenQueue(str);
                                String strTrim = tokenQueue.m37055b("=").trim();
                                String strTrim2 = tokenQueue.m37060g(";").trim();
                                if (strTrim.length() > 0) {
                                    mo29949l(strTrim, strTrim2);
                                }
                            }
                        }
                    }
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        mo33195x(key, it.next());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: M */
        public final void m33209M() {
            InputStream inputStream = this.f36134h;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                } finally {
                    this.f36134h = null;
                }
            }
            HttpURLConnection httpURLConnection = this.f36135i;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.f36135i = null;
            }
        }

        /* JADX INFO: renamed from: P */
        public final void m33210P(HttpURLConnection httpURLConnection, d dVar) {
            this.f36135i = httpURLConnection;
            this.f36115b = Connection.c.valueOf(httpURLConnection.getRequestMethod());
            this.f36114a = httpURLConnection.getURL();
            this.f36131e = httpURLConnection.getResponseCode();
            this.f36132f = httpURLConnection.getResponseMessage();
            this.f36137k = httpURLConnection.getContentType();
            m33208L(m33200H(httpURLConnection));
            if (dVar != null) {
                for (Map.Entry entry : dVar.mo29951o().entrySet()) {
                    if (!mo33191A((String) entry.getKey())) {
                        mo29949l((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                dVar.m33209M();
            }
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ boolean mo29946f(String str) {
            return super.mo29946f(str);
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ URL mo29947i() {
            return super.mo29947i();
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ Connection.a mo29949l(String str, String str2) {
            return super.mo29949l(str, str2);
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: o */
        public /* bridge */ /* synthetic */ Map mo29951o() {
            return super.mo29951o();
        }

        @Override // p369i9.Connection.e
        /* JADX INFO: renamed from: q */
        public Document2 mo29970q() throws IOException {
            Validate.m33215e(this.f36138l, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            if (this.f36133g != null) {
                this.f36134h = new ByteArrayInputStream(this.f36133g.array());
                this.f36139m = false;
            }
            Validate.m33213c(this.f36139m, "Input stream already read and parsed, cannot re-read.");
            Document2 document2M33176f = DataUtil.m33176f(this.f36134h, this.f36136j, this.f36114a.toExternalForm(), this.f36141o.parser());
            this.f36136j = document2M33176f.m34714R0().m34723a().name();
            this.f36139m = true;
            m33209M();
            return document2M33176f;
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: r */
        public /* bridge */ /* synthetic */ Connection.a mo29952r(String str) {
            return super.mo29952r(str);
        }

        @Override // p380j9.HttpConnection2.b, p369i9.Connection.a
        /* JADX INFO: renamed from: s */
        public /* bridge */ /* synthetic */ String mo29953s(String str) {
            return super.mo29953s(str);
        }

        @Override // p380j9.HttpConnection2.b
        /* JADX INFO: renamed from: x */
        public /* bridge */ /* synthetic */ Connection.a mo33195x(String str, String str2) {
            return super.mo33195x(str, str2);
        }

        public d(d dVar) throws IOException {
            super();
            this.f36138l = false;
            this.f36139m = false;
            this.f36140n = 0;
            if (dVar != null) {
                int i10 = dVar.f36140n + 1;
                this.f36140n = i10;
                if (i10 >= 20) {
                    throw new IOException(String.format("Too many redirects occurred trying to load URL %s", dVar.mo29947i()));
                }
            }
        }
    }
}
