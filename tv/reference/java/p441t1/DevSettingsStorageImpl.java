package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.f, reason: use source file name */
/* JADX INFO: compiled from: DevSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0019\u0010\u000eR.\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\t\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d\"\u0004\b\n\u0010\u001e¨\u0006 "}, m19802d2 = {"Lt1/f;", "Lt1/e;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "value", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "developerName", "", "c", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "g", "(Ljava/lang/Boolean;)V", "showToastAfterProtectionRestart", DateTokenConverter.CONVERTER_KEY, "h", "customTelemetryUrl", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "crLiteRecommendedUpdateTime", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: a */
    public String mo24464a() {
        return this.prefsAdapter.mo18782c(StorageKey2.DeveloperName, this.developerName);
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo24465b(Long l9) {
        this.prefsAdapter.mo18786g(StorageKey2.CRLiteRecommendedUpdateTime, l9);
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: c */
    public String mo24466c() {
        return this.prefsAdapter.mo18782c(StorageKey2.CustomTelemetryUrl, this.customTelemetryUrl);
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: d */
    public Long mo24467d() {
        return this.prefsAdapter.mo18784e(StorageKey2.CRLiteRecommendedUpdateTime, this.crLiteRecommendedUpdateTime);
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: e */
    public Boolean mo24468e() {
        return this.prefsAdapter.mo18780a(StorageKey2.ShowToastAfterProtectionRestart, this.showToastAfterProtectionRestart);
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: f */
    public void mo24469f(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.DeveloperName, str);
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: g */
    public void mo24470g(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.ShowToastAfterProtectionRestart, bool);
    }

    @Override // p441t1.DevSettingsStorage
    /* JADX INFO: renamed from: h */
    public void mo24471h(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.CustomTelemetryUrl, str);
    }
}
