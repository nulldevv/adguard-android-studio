package p174T2;

import ch.qos.logback.classic.spi.CallerData;
import java.util.List;
import p197V7.MatchResult2;
import p197V7.Regex4;
import p197V7.Regex6;
import p197V7.Strings2;
import p197V7._Strings;
import p376m6.Tuples;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T2.p, reason: use source file name */
/* JADX INFO: compiled from: HttpUrls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, m19802d2 = {"", "baseUrl", "", "Lm6/n;", "parameters", "a", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "url", "b", "(Ljava/lang/String;)Ljava/lang/String;", "LV7/k;", "LV7/k;", "SANITIZING_PATTERN", "http_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class HttpUrls {

    /* JADX INFO: renamed from: a */
    public static final Regex4 f5453a = new Regex4("(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+", Regex6.IGNORE_CASE);

    /* JADX INFO: renamed from: T2.p$a */
    /* JADX INFO: compiled from: HttpUrls.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LV7/i;", "it", "", "a", "(LV7/i;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<MatchResult2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f5454e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(MatchResult2 it) {
            Intrinsics.m19859f(it, "it");
            return ((Object) it.mo7005b().get(1)) + "=stripped";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m6285a(String baseUrl, List<Tuples<String, String>> parameters) {
        Intrinsics.m19859f(baseUrl, "baseUrl");
        Intrinsics.m19859f(parameters, "parameters");
        if (parameters.isEmpty()) {
            return baseUrl;
        }
        StringBuilder sb = new StringBuilder(baseUrl);
        int i9 = 0;
        if (!Strings2.m7162O(baseUrl, '?', false, 2, null)) {
            sb.append(CallerData.f8635NA);
        } else if (_Strings.m6980j1(baseUrl) != '?') {
            sb.append("&");
        }
        for (Object obj : parameters) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            Tuples tuples = (Tuples) obj;
            String str = (String) tuples.m21608a();
            String str2 = (String) tuples.m21609b();
            if (i9 > 0) {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            sb.append(C1477q.m6288a(str2));
            i9 = i10;
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final String m6286b(String url) {
        Intrinsics.m19859f(url, "url");
        Regex4 regex4 = f5453a;
        return !regex4.m7018a(url) ? url : regex4.m7023g(url, a.f5454e);
    }
}
