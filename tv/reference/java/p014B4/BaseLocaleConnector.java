package p014B4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Locale;
import java.util.Map;
import p003A2.StringExtensions;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B4.a, reason: use source file name */
/* JADX INFO: compiled from: BaseLocaleConnector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR,\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"LB4/a;", "LB4/d;", "<init>", "()V", "", "language", "script", "region", "Lm6/n;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lm6/n;", "value", "c", "(Ljava/lang/String;Ljava/lang/String;)Lm6/n;", "", "a", "Ljava/util/Map;", "languageMapping", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class BaseLocaleConnector implements LocaleConnector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<String, Tuples<String, String>> languageMapping = Maps2.m21989k(Tuples3.m21624a("zh-Hans", new Tuples("zh", "CN")), Tuples3.m21624a("zh-Hant", new Tuples("zh", "TW")), Tuples3.m21624a("sr-Latn", new Tuples("sr", "CS")));

    /* JADX INFO: renamed from: c */
    public final Tuples<String, String> m360c(String language, String value) {
        if (value != null) {
            String str = language + "-" + value;
            if (str != null) {
                language = str;
            }
        }
        return this.languageMapping.get(language);
    }

    /* JADX INFO: renamed from: d */
    public final Tuples<String, String> m361d(String language, String script, String region) {
        String strM109d = StringExtensions.m109d(language);
        if (strM109d == null) {
            String lowerCase = "en".toLowerCase(Locale.ROOT);
            Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
            return Tuples3.m21624a(lowerCase, null);
        }
        if (region == null) {
            Tuples<String, String> tuplesM360c = m360c(strM109d, script);
            return tuplesM360c == null ? Tuples3.m21624a(strM109d, null) : tuplesM360c;
        }
        Tuples<String, String> tuplesM360c2 = m360c(strM109d, region);
        return tuplesM360c2 == null ? Tuples3.m21624a(strM109d, region) : tuplesM360c2;
    }
}
