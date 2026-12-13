package p369i9;

import java.io.InputStream;
import java.net.Proxy;
import java.net.URL;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.parser.C9907g;
import p402l9.Document2;

/* JADX INFO: renamed from: i9.a, reason: use source file name */
/* JADX INFO: compiled from: Connection.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Connection {

    /* JADX INFO: renamed from: i9.a$a */
    /* JADX INFO: compiled from: Connection.java */
    public interface a<T extends a> {
        /* JADX INFO: renamed from: c */
        T mo29944c(c cVar);

        /* JADX INFO: renamed from: d */
        T mo29945d(String str, String str2);

        /* JADX INFO: renamed from: f */
        boolean mo29946f(String str);

        /* JADX INFO: renamed from: i */
        URL mo29947i();

        /* JADX INFO: renamed from: j */
        c mo29948j();

        /* JADX INFO: renamed from: l */
        T mo29949l(String str, String str2);

        /* JADX INFO: renamed from: n */
        Map<String, List<String>> mo29950n();

        /* JADX INFO: renamed from: o */
        Map<String, String> mo29951o();

        /* JADX INFO: renamed from: r */
        T mo29952r(String str);

        /* JADX INFO: renamed from: s */
        String mo29953s(String str);

        /* JADX INFO: renamed from: w */
        T mo29954w(URL url);
    }

    /* JADX INFO: renamed from: i9.a$b */
    /* JADX INFO: compiled from: Connection.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        String m29955a();

        /* JADX INFO: renamed from: b */
        boolean m29956b();

        /* JADX INFO: renamed from: j */
        String m29957j();

        /* JADX INFO: renamed from: o */
        InputStream m29958o();

        String value();
    }

    /* JADX INFO: renamed from: i9.a$c */
    /* JADX INFO: compiled from: Connection.java */
    public enum c {
        GET(false),
        POST(true),
        PUT(true),
        DELETE(false),
        PATCH(true),
        HEAD(false),
        OPTIONS(false),
        TRACE(false);

        private final boolean hasBody;

        c(boolean z9) {
            this.hasBody = z9;
        }

        public final boolean hasBody() {
            return this.hasBody;
        }
    }

    /* JADX INFO: renamed from: i9.a$d */
    /* JADX INFO: compiled from: Connection.java */
    public interface d extends a<d> {
        /* JADX INFO: renamed from: a */
        boolean mo29959a();

        /* JADX INFO: renamed from: b */
        String mo29960b();

        Collection<b> data();

        /* JADX INFO: renamed from: e */
        d mo29961e(String str);

        /* JADX INFO: renamed from: g */
        int mo29962g();

        /* JADX INFO: renamed from: h */
        boolean mo29963h();

        /* JADX INFO: renamed from: k */
        SSLSocketFactory mo29964k();

        /* JADX INFO: renamed from: m */
        Proxy mo29965m();

        /* JADX INFO: renamed from: p */
        boolean mo29966p();

        C9907g parser();

        /* JADX INFO: renamed from: t */
        String mo29967t();

        /* JADX INFO: renamed from: u */
        int mo29968u();

        /* JADX INFO: renamed from: v */
        d mo29969v(C9907g c9907g);
    }

    /* JADX INFO: renamed from: i9.a$e */
    /* JADX INFO: compiled from: Connection.java */
    public interface e extends a<e> {
        /* JADX INFO: renamed from: q */
        Document2 mo29970q();
    }

    /* JADX INFO: renamed from: a */
    Connection mo29942a(String str);

    /* JADX INFO: renamed from: b */
    Connection mo29943b(String str);

    Document2 get();
}
