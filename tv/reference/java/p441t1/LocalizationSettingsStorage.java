package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p331i1.LocalizationInfo;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.F, reason: use source file name */
/* JADX INFO: compiled from: LocalizationSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002H&¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000b\u001a\u00020\b2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002H&¢\u0006\u0004\b\u000b\u0010\nJ3\u0010\f\u001a\u00020\b2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002H&¢\u0006\u0004\b\f\u0010\nJ/\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002j\u0004\u0018\u0001`\u00060\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002j\u0004\u0018\u0001`\u00060\u0002H&¢\u0006\u0004\b\u000f\u0010\u000eR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m19802d2 = {"Lt1/F;", "", "", "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "newLocalizations", "Lm6/E;", "h", "(Ljava/util/Map;)V", "b", "e", "a", "()Ljava/util/Map;", "c", "g", "()Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Integer;)V", "localizationUpdateCounter", "f", DateTokenConverter.CONVERTER_KEY, "dnsLocalizationUpdateCounter", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface LocalizationSettingsStorage {
    /* JADX INFO: renamed from: a */
    Map<Integer, Map<String, LocalizationInfo>> mo24325a();

    /* JADX INFO: renamed from: b */
    void mo24326b(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: c */
    Map<Integer, Map<String, LocalizationInfo>> mo24327c();

    /* JADX INFO: renamed from: d */
    void mo24328d(Integer num);

    /* JADX INFO: renamed from: e */
    void mo24329e(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: f */
    Integer mo24330f();

    /* JADX INFO: renamed from: g */
    Integer mo24331g();

    /* JADX INFO: renamed from: h */
    void mo24332h(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: i */
    void mo24333i(Integer num);
}
