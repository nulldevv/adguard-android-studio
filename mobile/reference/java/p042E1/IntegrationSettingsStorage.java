package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.D, reason: use source file name */
/* JADX INFO: compiled from: IntegrationSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LE1/D;", "", "", "b", "()Ljava/lang/Boolean;", "a", "(Ljava/lang/Boolean;)V", "integrationEnabled", "", "c", "()Ljava/lang/Long;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Long;)V", "synchronizationLastTime", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface IntegrationSettingsStorage {
    /* JADX INFO: renamed from: a */
    void mo2279a(Boolean bool);

    /* JADX INFO: renamed from: b */
    Boolean mo2280b();

    /* JADX INFO: renamed from: c */
    Long mo2281c();

    /* JADX INFO: renamed from: d */
    void mo2282d(Long l10);
}
