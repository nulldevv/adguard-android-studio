package p524x;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: x.c, reason: use source file name */
/* JADX INFO: compiled from: DistributionSettings.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\u0012\u0010\nR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m34209d2 = {"Lx/c;", "", "<init>", "()V", "", "a", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "disableYoutubePlayer", "b", "f", "disableIntegration", "c", "h", "disableSecurityRelatedFeatures", "g", "disablePauseProtection", "e", "j", "simplifiedUiMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DistributionSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Boolean disableYoutubePlayer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean disableIntegration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean disableSecurityRelatedFeatures;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean disablePauseProtection;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean simplifiedUiMode;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getDisableIntegration() {
        return this.disableIntegration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getDisablePauseProtection() {
        return this.disablePauseProtection;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getDisableSecurityRelatedFeatures() {
        return this.disableSecurityRelatedFeatures;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getDisableYoutubePlayer() {
        return this.disableYoutubePlayer;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getSimplifiedUiMode() {
        return this.simplifiedUiMode;
    }

    /* JADX INFO: renamed from: f */
    public final void m39747f(Boolean bool) {
        this.disableIntegration = bool;
    }

    /* JADX INFO: renamed from: g */
    public final void m39748g(Boolean bool) {
        this.disablePauseProtection = bool;
    }

    /* JADX INFO: renamed from: h */
    public final void m39749h(Boolean bool) {
        this.disableSecurityRelatedFeatures = bool;
    }

    /* JADX INFO: renamed from: i */
    public final void m39750i(Boolean bool) {
        this.disableYoutubePlayer = bool;
    }

    /* JADX INFO: renamed from: j */
    public final void m39751j(Boolean bool) {
        this.simplifiedUiMode = bool;
    }
}
