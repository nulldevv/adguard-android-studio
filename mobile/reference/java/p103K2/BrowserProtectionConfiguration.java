package p103K2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import p020C.ExtensionsManager;
import p081I0.OutboundProxyManager;
import p415n0.ProtectionFunctionalityState;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K2.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: BrowserProtectionConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m34209d2 = {"LK2/b;", "", "", "fullFunctionalityAvailable", "Lcom/adguard/android/management/filtering/a$c;", "paramsFromFiltering", "LC/d$d;", "paramsFromExtensions", "LI0/d$b$a;", "paramsFromOutboundProxy", "Ln0/d;", "protectionFunctionalityState", "<init>", "(ZLcom/adguard/android/management/filtering/a$c;LC/d$d;LI0/d$b$a;Ln0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Lcom/adguard/android/management/filtering/a$c;", "c", "()Lcom/adguard/android/management/filtering/a$c;", "LC/d$d;", "()LC/d$d;", DateTokenConverter.CONVERTER_KEY, "LI0/d$b$a;", "()LI0/d$b$a;", "e", "Ln0/d;", "()Ln0/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class BrowserProtectionConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean fullFunctionalityAvailable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final FilteringManager.ParamsForProtection paramsFromFiltering;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final ExtensionsManager.ParamsForProtection paramsFromExtensions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final OutboundProxyManager.ParamsForProtection.OutboundProxyParams paramsFromOutboundProxy;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final ProtectionFunctionalityState protectionFunctionalityState;

    public BrowserProtectionConfiguration(boolean z9, FilteringManager.ParamsForProtection paramsFromFiltering, ExtensionsManager.ParamsForProtection paramsForProtection, OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams, ProtectionFunctionalityState protectionFunctionalityState) {
        Intrinsics3.m34267g(paramsFromFiltering, "paramsFromFiltering");
        this.fullFunctionalityAvailable = z9;
        this.paramsFromFiltering = paramsFromFiltering;
        this.paramsFromExtensions = paramsForProtection;
        this.paramsFromOutboundProxy = outboundProxyParams;
        this.protectionFunctionalityState = protectionFunctionalityState;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFullFunctionalityAvailable() {
        return this.fullFunctionalityAvailable;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ExtensionsManager.ParamsForProtection getParamsFromExtensions() {
        return this.paramsFromExtensions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FilteringManager.ParamsForProtection getParamsFromFiltering() {
        return this.paramsFromFiltering;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final OutboundProxyManager.ParamsForProtection.OutboundProxyParams getParamsFromOutboundProxy() {
        return this.paramsFromOutboundProxy;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ProtectionFunctionalityState getProtectionFunctionalityState() {
        return this.protectionFunctionalityState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserProtectionConfiguration)) {
            return false;
        }
        BrowserProtectionConfiguration browserProtectionConfiguration = (BrowserProtectionConfiguration) other;
        return this.fullFunctionalityAvailable == browserProtectionConfiguration.fullFunctionalityAvailable && Intrinsics3.m34262b(this.paramsFromFiltering, browserProtectionConfiguration.paramsFromFiltering) && Intrinsics3.m34262b(this.paramsFromExtensions, browserProtectionConfiguration.paramsFromExtensions) && Intrinsics3.m34262b(this.paramsFromOutboundProxy, browserProtectionConfiguration.paramsFromOutboundProxy) && Intrinsics3.m34262b(this.protectionFunctionalityState, browserProtectionConfiguration.protectionFunctionalityState);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.fullFunctionalityAvailable) * 31) + this.paramsFromFiltering.hashCode()) * 31;
        ExtensionsManager.ParamsForProtection paramsForProtection = this.paramsFromExtensions;
        int iHashCode2 = (iHashCode + (paramsForProtection == null ? 0 : paramsForProtection.hashCode())) * 31;
        OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = this.paramsFromOutboundProxy;
        int iHashCode3 = (iHashCode2 + (outboundProxyParams == null ? 0 : outboundProxyParams.hashCode())) * 31;
        ProtectionFunctionalityState protectionFunctionalityState = this.protectionFunctionalityState;
        return iHashCode3 + (protectionFunctionalityState != null ? protectionFunctionalityState.hashCode() : 0);
    }

    public String toString() {
        return "BrowserProtectionConfiguration(fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", paramsFromFiltering=" + this.paramsFromFiltering + ", paramsFromExtensions=" + this.paramsFromExtensions + ", paramsFromOutboundProxy=" + this.paramsFromOutboundProxy + ", protectionFunctionalityState=" + this.protectionFunctionalityState + ")";
    }
}
