package p530x5;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p106K5.StringBuilder;
import p139N8.MatchResult2;
import p139N8.Regex4;
import p139N8.Regex6;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p323e7.Tuples;
import p334f7._Maps;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x5.y, reason: use source file name */
/* JADX INFO: compiled from: Urlizer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J)\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\u00142\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u00142\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%¨\u0006'"}, m34209d2 = {"Lx5/y;", "", "<init>", "()V", "", "text", "f", "(Ljava/lang/String;)Ljava/lang/String;", "e", "url", IntegerTokenConverter.CONVERTER_KEY, "baseUrl", "", "parameters", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "", "Le7/n;", "c", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "LK5/b;", "sb", "b", "(Ljava/util/Map;LK5/b;)LK5/b;", "a", "(Ljava/util/List;LK5/b;)LK5/b;", "paramName", "data", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "h", "(Ljava/lang/String;)Z", "LC3/n;", "LC3/n;", "LOG", "LN8/k;", "LN8/k;", "SANITIZING_PATTERN", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Urlizer {

    /* JADX INFO: renamed from: a */
    public static final Urlizer f41809a = new Urlizer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(Urlizer.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Regex4 SANITIZING_PATTERN = new Regex4("(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+", Regex6.IGNORE_CASE);

    /* JADX INFO: renamed from: x5.y$a */
    /* JADX INFO: compiled from: Urlizer.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LN8/i;", "it", "", "a", "(LN8/i;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<MatchResult2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f41812e = new a();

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
    public final StringBuilder m39963a(List<Tuples<String, String>> parameters, StringBuilder sb) {
        Intrinsics3.m34267g(parameters, "parameters");
        Intrinsics3.m34267g(sb, "sb");
        Iterator<T> it = parameters.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Tuples tuples = (Tuples) it.next();
            i10++;
            String strM39968f = f41809a.m39968f((String) tuples.m27667d());
            if (strM39968f == null) {
                strM39968f = (String) tuples.m27667d();
            }
            sb.m7199e(tuples.m27666c()).m7199e("=").m7199e(strM39968f).m7199e(i10 != parameters.size() ? "&" : "");
        }
        return sb;
    }

    /* JADX INFO: renamed from: b */
    public final StringBuilder m39964b(Map<String, String> parameters, StringBuilder sb) {
        Intrinsics3.m34267g(parameters, "parameters");
        Intrinsics3.m34267g(sb, "sb");
        return m39963a(_Maps.m28295y(parameters), sb);
    }

    /* JADX INFO: renamed from: c */
    public final String m39965c(String baseUrl, List<Tuples<String, String>> parameters) {
        Intrinsics3.m34267g(baseUrl, "baseUrl");
        Intrinsics3.m34267g(parameters, "parameters");
        StringBuilder stringBuilder = new StringBuilder(baseUrl);
        if (!(!parameters.isEmpty())) {
            return stringBuilder.m7203c();
        }
        if (!Strings2.m9016O(baseUrl, '?', false, 2, null)) {
            stringBuilder.m7199e(CallerData.f14938NA);
        } else if (_Strings.m8828k1(baseUrl) != '?') {
            stringBuilder.m7199e("&");
        }
        return m39963a(parameters, stringBuilder).toString();
    }

    /* JADX INFO: renamed from: d */
    public final String m39966d(String baseUrl, Map<String, String> parameters) {
        Intrinsics3.m34267g(baseUrl, "baseUrl");
        Intrinsics3.m34267g(parameters, "parameters");
        return m39965c(baseUrl, _Maps.m28295y(parameters));
    }

    /* JADX INFO: renamed from: e */
    public final String m39967e(String text) {
        Intrinsics3.m34267g(text, "text");
        try {
            return C10625z.m39973a(this, text);
        } catch (Exception e10) {
            LOG.error("Error decoding " + text, e10);
            return text;
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m39968f(String text) {
        Intrinsics3.m34267g(text, "text");
        try {
            return C10625z.m39974b(this, text);
        } catch (Exception e10) {
            LOG.error("Error encoding " + text, e10);
            return text;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m39969g(String paramName, String data) {
        int iM9044c0;
        String strSubstring;
        if (data == null || paramName == null || (iM9044c0 = Strings2.m9044c0(data, paramName, 0, false, 6, null)) <= 0) {
            return null;
        }
        int iM9044c1 = Strings2.m9044c0(data, "&", iM9044c0 + paramName.length(), false, 4, null);
        if (iM9044c1 > 0) {
            strSubstring = data.substring(iM9044c0 + paramName.length(), iM9044c1);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
        } else {
            strSubstring = data.substring(iM9044c0 + paramName.length());
            Intrinsics3.m34266f(strSubstring, "substring(...)");
        }
        return m39967e(strSubstring);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m39970h(String url) {
        Intrinsics3.m34267g(url, "url");
        return StringsJVM.m8988K(url, "content://", false, 2, null) || StringsJVM.m8988K(url, "file://", false, 2, null) || StringsJVM.m8988K(url, "storage", false, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final String m39971i(String url) {
        Intrinsics3.m34267g(url, "url");
        Regex4 regex4 = SANITIZING_PATTERN;
        return !regex4.m8868a(url) ? url : regex4.m8873g(url, a.f41812e);
    }
}
