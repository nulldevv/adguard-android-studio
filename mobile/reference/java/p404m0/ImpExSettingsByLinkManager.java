package p404m0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Map;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: m0.b, reason: use source file name */
/* JADX INFO: compiled from: ImpExSettingsByLinkManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lm0/b;", "", "", "baseLink", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "Le7/E;", "onLink", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "params", "Lm0/a;", "b", "(Ljava/util/Map;)Lm0/a;", "dataToImport", "c", "(Lm0/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ImpExSettingsByLinkManager {
    /* JADX INFO: renamed from: a */
    void mo34857a(String baseLink, Function1<? super String, Unit> onLink);

    /* JADX INFO: renamed from: b */
    DataToImport mo34858b(Map<String, String> params);

    /* JADX INFO: renamed from: c */
    void mo34859c(DataToImport dataToImport);

    /* JADX INFO: renamed from: d */
    String mo34860d(String baseLink);
}
