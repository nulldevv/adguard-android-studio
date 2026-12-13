package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.h, reason: use source file name */
/* JADX INFO: compiled from: DistributionSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR.\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0015\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0017\u0010\u000fR.\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u001a\u0010\u000f¨\u0006\u001c"}, m19802d2 = {"Lt1/h;", "Lt1/g;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "value", "b", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "setDisableYoutubePlayer", "(Ljava/lang/Boolean;)V", "disableYoutubePlayer", "c", DateTokenConverter.CONVERTER_KEY, "setDisableIntegration", "disableIntegration", "setDisableSecurityRelatedFeatures", "disableSecurityRelatedFeatures", "setDisablePauseProtection", "disablePauseProtection", "f", "setSimplifiedUiMode", "simplifiedUiMode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p441t1.DistributionSettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo24472a() {
        return this.prefsAdapter.mo18780a(StorageKey2.SimplifiedUiMode, this.simplifiedUiMode);
    }

    @Override // p441t1.DistributionSettingsStorage
    /* JADX INFO: renamed from: b */
    public Boolean mo24473b() {
        return this.prefsAdapter.mo18780a(StorageKey2.DisablePauseProtection, this.disablePauseProtection);
    }

    @Override // p441t1.DistributionSettingsStorage
    /* JADX INFO: renamed from: c */
    public Boolean mo24474c() {
        return this.prefsAdapter.mo18780a(StorageKey2.DisableSecurityRelatedFeatures, this.disableSecurityRelatedFeatures);
    }

    @Override // p441t1.DistributionSettingsStorage
    /* JADX INFO: renamed from: d */
    public Boolean mo24475d() {
        return this.prefsAdapter.mo18780a(StorageKey2.DisableIntegration, this.disableIntegration);
    }

    @Override // p441t1.DistributionSettingsStorage
    /* JADX INFO: renamed from: e */
    public Boolean mo24476e() {
        return this.prefsAdapter.mo18780a(StorageKey2.DisableYoutubePlayer, this.disableYoutubePlayer);
    }
}
