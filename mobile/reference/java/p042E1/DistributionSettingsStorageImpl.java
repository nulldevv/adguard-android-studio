package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.h, reason: use source file name */
/* JADX INFO: compiled from: DistributionSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR.\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u0015\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0017\u0010\u000fR.\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, m34209d2 = {"LE1/h;", "LE1/g;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "f", "(Ljava/lang/Boolean;)V", "disableYoutubePlayer", "c", IntegerTokenConverter.CONVERTER_KEY, "disableIntegration", DateTokenConverter.CONVERTER_KEY, "j", "disableSecurityRelatedFeatures", "g", "disablePauseProtection", "h", "simplifiedUiMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DistributionSettingsStorageImpl implements DistributionSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean disableYoutubePlayer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean disableIntegration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean disableSecurityRelatedFeatures;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean disablePauseProtection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean simplifiedUiMode;

    public DistributionSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo2539a() {
        return this.prefsAdapter.mo9397s(StorageKey2.DisableSecurityRelatedFeatures, this.disableSecurityRelatedFeatures);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: b */
    public Boolean mo2540b() {
        return this.prefsAdapter.mo9397s(StorageKey2.SimplifiedUiMode, this.simplifiedUiMode);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: c */
    public Boolean mo2541c() {
        return this.prefsAdapter.mo9397s(StorageKey2.DisableIntegration, this.disableIntegration);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: d */
    public Boolean mo2542d() {
        return this.prefsAdapter.mo9397s(StorageKey2.DisablePauseProtection, this.disablePauseProtection);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: e */
    public Boolean mo2543e() {
        return this.prefsAdapter.mo9397s(StorageKey2.DisableYoutubePlayer, this.disableYoutubePlayer);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: f */
    public void mo2544f(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DisableYoutubePlayer, bool);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: g */
    public void mo2545g(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DisablePauseProtection, bool);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: h */
    public void mo2546h(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.SimplifiedUiMode, bool);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: i */
    public void mo2547i(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DisableIntegration, bool);
    }

    @Override // p042E1.DistributionSettingsStorage
    /* JADX INFO: renamed from: j */
    public void mo2548j(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DisableSecurityRelatedFeatures, bool);
    }
}
