package p164Q3;

import ch.qos.logback.classic.spi.CallerData;
import java.util.List;
import p139N8.MatchResult2;
import p139N8.Regex4;
import p139N8.Regex6;
import p139N8.Strings2;
import p139N8._Strings;
import p323e7.Tuples;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Q3.p, reason: use source file name */
/* JADX INFO: compiled from: HttpUrls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, m34209d2 = {"", "baseUrl", "", "Le7/n;", "parameters", "a", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "url", "b", "(Ljava/lang/String;)Ljava/lang/String;", "LN8/k;", "LN8/k;", "SANITIZING_PATTERN", "http_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class HttpUrls {

    /* JADX INFO: renamed from: a */
    public static final Regex4 f8698a = new Regex4("(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+", Regex6.IGNORE_CASE);

    /* JADX INFO: renamed from: Q3.p$a */
    /* JADX INFO: compiled from: HttpUrls.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LN8/i;", "it", "", "a", "(LN8/i;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<MatchResult2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f8699e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(MatchResult2 it) {
            Intrinsics3.m34267g(it, "it");
            return ((Object) it.mo8855b().get(1)) + "=stripped";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m10222a(String baseUrl, List<Tuples<String, String>> parameters) {
        Intrinsics3.m34267g(baseUrl, "baseUrl");
        Intrinsics3.m34267g(parameters, "parameters");
        if (parameters.isEmpty()) {
            return baseUrl;
        }
        StringBuilder sb = new StringBuilder(baseUrl);
        int i10 = 0;
        if (!Strings2.m9016O(baseUrl, '?', false, 2, null)) {
            sb.append(CallerData.f14938NA);
        } else if (_Strings.m8828k1(baseUrl) != '?') {
            sb.append("&");
        }
        for (Object obj : parameters) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            Tuples tuples = (Tuples) obj;
            String str = (String) tuples.m27664a();
            String str2 = (String) tuples.m27665b();
            if (i10 > 0) {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            sb.append(C1832q.m10225a(str2));
            i10 = i11;
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final String m10223b(String url) {
        Intrinsics3.m34267g(url, "url");
        Regex4 regex4 = f8698a;
        return !regex4.m8868a(url) ? url : regex4.m8873g(url, a.f8699e);
    }
}
