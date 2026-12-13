package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.f, reason: use source file name */
/* JADX INFO: compiled from: DevSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0019\u0010\u000eR.\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\t\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d\"\u0004\b\n\u0010\u001e¨\u0006 "}, m34209d2 = {"LE1/f;", "LE1/e;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "developerName", "", "c", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "g", "(Ljava/lang/Boolean;)V", "showToastAfterProtectionRestart", DateTokenConverter.CONVERTER_KEY, "h", "customTelemetryUrl", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "crLiteRecommendedUpdateTime", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DevSettingsStorageImpl implements DevSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String developerName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean showToastAfterProtectionRestart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String customTelemetryUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Long crLiteRecommendedUpdateTime;

    public DevSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: a */
    public String mo2531a() {
        return this.prefsAdapter.mo9392n(StorageKey2.DeveloperName, this.developerName);
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo2532b(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.CRLiteRecommendedUpdateTime, l10);
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: c */
    public String mo2533c() {
        return this.prefsAdapter.mo9392n(StorageKey2.CustomTelemetryUrl, this.customTelemetryUrl);
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: d */
    public Long mo2534d() {
        return this.prefsAdapter.mo9385g(StorageKey2.CRLiteRecommendedUpdateTime, this.crLiteRecommendedUpdateTime);
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: e */
    public Boolean mo2535e() {
        return this.prefsAdapter.mo9397s(StorageKey2.ShowToastAfterProtectionRestart, this.showToastAfterProtectionRestart);
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: f */
    public void mo2536f(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.DeveloperName, str);
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: g */
    public void mo2537g(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ShowToastAfterProtectionRestart, bool);
    }

    @Override // p042E1.DevSettingsStorage
    /* JADX INFO: renamed from: h */
    public void mo2538h(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.CustomTelemetryUrl, str);
    }
}
