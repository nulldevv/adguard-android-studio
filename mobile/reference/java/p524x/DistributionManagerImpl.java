package p524x;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p042E1.DistributionSettingsStorage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x.b, reason: use source file name */
/* JADX INFO: compiled from: DistributionManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R$\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0012\"\u0004\b\u0019\u0010\u0014R$\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R$\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014¨\u0006!"}, m34209d2 = {"Lx/b;", "Lx/a;", "LE1/g;", "storage", "<init>", "(LE1/g;)V", "Lx/c;", "distributionSettings", "Le7/E;", "h", "(Lx/c;)V", "f", "()V", "a", "LE1/g;", "", "value", "e", "()Z", "l", "(Z)V", "disableYoutubePlayer", "c", IntegerTokenConverter.CONVERTER_KEY, "disableIntegration", "k", "disableSecurityRelatedFeatures", DateTokenConverter.CONVERTER_KEY, "j", "disablePauseProtection", "b", "g", "simplifiedUiMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DistributionManagerImpl implements DistributionManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DistributionSettingsStorage storage;

    /* JADX INFO: renamed from: x.b$a */
    /* JADX INFO: compiled from: DistributionManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0010"}, m34209d2 = {"Lx/b$a;", "", "<init>", "()V", "", DateTokenConverter.CONVERTER_KEY, "()Z", "defaultDisableYoutubePlayer", "a", "defaultDisableIntegration", "c", "defaultDisableSecurityRelatedFeatures", "b", "defaultDisablePauseProtection", "e", "defaultSimplifiedUiMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f41690a = new a();

        /* JADX INFO: renamed from: a */
        public final boolean m39737a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m39738b() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m39739c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m39740d() {
            return false;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m39741e() {
            return false;
        }
    }

    public DistributionManagerImpl(DistributionSettingsStorage storage) {
        Intrinsics3.m34267g(storage, "storage");
        this.storage = storage;
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: a */
    public boolean mo39725a() {
        Boolean boolMo2539a = this.storage.mo2539a();
        return boolMo2539a != null ? boolMo2539a.booleanValue() : a.f41690a.m39739c();
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: b */
    public boolean mo39726b() {
        Boolean boolMo2540b = this.storage.mo2540b();
        return boolMo2540b != null ? boolMo2540b.booleanValue() : a.f41690a.m39741e();
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: c */
    public boolean mo39727c() {
        Boolean boolMo2541c = this.storage.mo2541c();
        return boolMo2541c != null ? boolMo2541c.booleanValue() : a.f41690a.m39737a();
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: d */
    public boolean mo39728d() {
        Boolean boolMo2542d = this.storage.mo2542d();
        return boolMo2542d != null ? boolMo2542d.booleanValue() : a.f41690a.m39738b();
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: e */
    public boolean mo39729e() {
        Boolean boolMo2543e = this.storage.mo2543e();
        return boolMo2543e != null ? boolMo2543e.booleanValue() : a.f41690a.m39740d();
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: f */
    public void mo39730f() {
        this.storage.mo2546h(null);
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: g */
    public void mo39731g(boolean z9) {
        this.storage.mo2546h(Boolean.valueOf(z9));
    }

    @Override // p524x.DistributionManager
    /* JADX INFO: renamed from: h */
    public void mo39732h(DistributionSettings distributionSettings) {
        Intrinsics3.m34267g(distributionSettings, "distributionSettings");
        Boolean disableYoutubePlayer = distributionSettings.getDisableYoutubePlayer();
        if (disableYoutubePlayer != null) {
            m39736l(disableYoutubePlayer.booleanValue());
        }
        Boolean disableIntegration = distributionSettings.getDisableIntegration();
        if (disableIntegration != null) {
            m39733i(disableIntegration.booleanValue());
        }
        Boolean disableSecurityRelatedFeatures = distributionSettings.getDisableSecurityRelatedFeatures();
        if (disableSecurityRelatedFeatures != null) {
            m39735k(disableSecurityRelatedFeatures.booleanValue());
        }
        Boolean disablePauseProtection = distributionSettings.getDisablePauseProtection();
        if (disablePauseProtection != null) {
            m39734j(disablePauseProtection.booleanValue());
        }
        Boolean simplifiedUiMode = distributionSettings.getSimplifiedUiMode();
        if (simplifiedUiMode != null) {
            mo39731g(simplifiedUiMode.booleanValue());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m39733i(boolean z9) {
        this.storage.mo2547i(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: j */
    public final void m39734j(boolean z9) {
        this.storage.mo2545g(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: k */
    public final void m39735k(boolean z9) {
        this.storage.mo2548j(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: l */
    public void m39736l(boolean z9) {
        this.storage.mo2544f(Boolean.valueOf(z9));
    }
}
