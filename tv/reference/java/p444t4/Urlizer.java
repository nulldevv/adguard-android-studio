package p444t4;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p059G4.StringBuilder;
import p197V7.MatchResult2;
import p197V7.Regex4;
import p197V7.Regex6;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p197V7._Strings;
import p376m6.Tuples;
import p386n6._Maps;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t4.x, reason: use source file name */
/* JADX INFO: compiled from: Urlizer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J)\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\u00142\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00142\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%¨\u0006'"}, m19802d2 = {"Lt4/x;", "", "<init>", "()V", "", "text", "f", "(Ljava/lang/String;)Ljava/lang/String;", "e", "url", IntegerTokenConverter.CONVERTER_KEY, "baseUrl", "", "parameters", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "", "Lm6/n;", "c", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "LG4/b;", "sb", "b", "(Ljava/util/Map;LG4/b;)LG4/b;", "a", "(Ljava/util/List;LG4/b;)LG4/b;", "paramName", "data", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "h", "(Ljava/lang/String;)Z", "LF2/n;", "LF2/n;", "LOG", "LV7/k;", "LV7/k;", "SANITIZING_PATTERN", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Urlizer {

    /* JADX INFO: renamed from: a */
    public static final Urlizer f20800a = new Urlizer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Urlizer.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Regex4 SANITIZING_PATTERN = new Regex4("(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+", Regex6.IGNORE_CASE);

    /* JADX INFO: renamed from: t4.x$a */
    /* JADX INFO: compiled from: Urlizer.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LV7/i;", "it", "", "a", "(LV7/i;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<MatchResult2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f20803e = new a();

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
    public final StringBuilder m24768a(List<Tuples<String, String>> parameters, StringBuilder sb) {
        Intrinsics.m19859f(parameters, "parameters");
        Intrinsics.m19859f(sb, "sb");
        Iterator<T> it = parameters.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            Tuples tuples = (Tuples) it.next();
            i9++;
            String strM24773f = f20800a.m24773f((String) tuples.m21611d());
            if (strM24773f == null) {
                strM24773f = (String) tuples.m21611d();
            }
            sb.m1738e(tuples.m21610c()).m1738e("=").m1738e(strM24773f).m1738e(i9 != parameters.size() ? "&" : "");
        }
        return sb;
    }

    /* JADX INFO: renamed from: b */
    public final StringBuilder m24769b(Map<String, String> parameters, StringBuilder sb) {
        Intrinsics.m19859f(parameters, "parameters");
        Intrinsics.m19859f(sb, "sb");
        return m24768a(_Maps.m22003y(parameters), sb);
    }

    /* JADX INFO: renamed from: c */
    public final String m24770c(String baseUrl, List<Tuples<String, String>> parameters) {
        Intrinsics.m19859f(baseUrl, "baseUrl");
        Intrinsics.m19859f(parameters, "parameters");
        StringBuilder stringBuilder = new StringBuilder(baseUrl);
        if (!(!parameters.isEmpty())) {
            return stringBuilder.m1742c();
        }
        if (!Strings2.m7162O(baseUrl, '?', false, 2, null)) {
            stringBuilder.m1738e(CallerData.f8635NA);
        } else if (_Strings.m6980j1(baseUrl) != '?') {
            stringBuilder.m1738e("&");
        }
        return m24768a(parameters, stringBuilder).toString();
    }

    /* JADX INFO: renamed from: d */
    public final String m24771d(String baseUrl, Map<String, String> parameters) {
        Intrinsics.m19859f(baseUrl, "baseUrl");
        Intrinsics.m19859f(parameters, "parameters");
        return m24770c(baseUrl, _Maps.m22003y(parameters));
    }

    /* JADX INFO: renamed from: e */
    public final String m24772e(String text) {
        Intrinsics.m19859f(text, "text");
        try {
            return C7195y.m24778a(this, text);
        } catch (Exception e9) {
            LOG.error("Error decoding " + text, e9);
            return text;
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m24773f(String text) {
        Intrinsics.m19859f(text, "text");
        try {
            return C7195y.m24779b(this, text);
        } catch (Exception e9) {
            LOG.error("Error encoding " + text, e9);
            return text;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m24774g(String paramName, String data) {
        int iM7190c0;
        String strSubstring;
        if (data == null || paramName == null || (iM7190c0 = Strings2.m7190c0(data, paramName, 0, false, 6, null)) <= 0) {
            return null;
        }
        int iM7190c1 = Strings2.m7190c0(data, "&", iM7190c0 + paramName.length(), false, 4, null);
        if (iM7190c1 > 0) {
            strSubstring = data.substring(iM7190c0 + paramName.length(), iM7190c1);
            Intrinsics.m19858e(strSubstring, "substring(...)");
        } else {
            strSubstring = data.substring(iM7190c0 + paramName.length());
            Intrinsics.m19858e(strSubstring, "substring(...)");
        }
        return m24772e(strSubstring);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m24775h(String url) {
        Intrinsics.m19859f(url, "url");
        return StringsJVM.m7134K(url, "content://", false, 2, null) || StringsJVM.m7134K(url, "file://", false, 2, null) || StringsJVM.m7134K(url, "storage", false, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final String m24776i(String url) {
        Intrinsics.m19859f(url, "url");
        Regex4 regex4 = SANITIZING_PATTERN;
        return !regex4.m7018a(url) ? url : regex4.m7023g(url, a.f20803e);
    }
}
