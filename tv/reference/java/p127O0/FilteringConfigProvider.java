package p127O0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.storage.FilteringQuality;
import com.adguard.corelibs.proxy.FilteringConfig;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import p000A.Extension;
import p000A.ExtensionsManager3;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p197V7.Strings2;
import p282d2.FilterUtils;
import p309g.TablePrinterPackagerExtensions;
import p321h1.FilterWithMeta;
import p360l0.LogDataManager;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p393o3.InterfaceC6792c;
import p443t3.InterfaceC7168a;
import p513X2.TablePrinterPackager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: O0.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringConfigProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u0013*\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J-\u00100\u001a\b\u0012\u0004\u0012\u00020/0.*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001a0,2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101J%\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a0.*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001a0,H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0.*\b\u0012\u0004\u0012\u0002040.H\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00108¨\u00069"}, m19802d2 = {"LO0/a;", "", "LB4/f;", "localization", "Lt3/a;", "fsAdapter", "<init>", "(LB4/f;Lt3/a;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/adguard/android/management/filtering/a$c;", "paramsFromFiltering", "LA/f$a;", "paramsFromExtensions", "Lcom/adguard/corelibs/proxy/FilteringConfig;", "h", "(Landroid/content/Context;Lcom/adguard/android/management/filtering/a$c;LA/f$a;)Lcom/adguard/corelibs/proxy/FilteringConfig;", "LX2/e;", "packager", "Lm6/E;", "g", "(LX2/e;Lcom/adguard/android/management/filtering/a$c;)V", "e", "(LX2/e;LA/f$a;)V", "Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "", "rules", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/storage/FilteringQuality;Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;", "a", "(LA/f$a;)[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;", "Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;", "c", "(Lcom/adguard/android/management/filtering/a$c;)Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;", "Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;", "b", "()Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;", "Lcom/adguard/android/management/filtering/a$c$f;", "stealthModeParams", "f", "(LX2/e;Lcom/adguard/android/management/filtering/a$c$f;)V", "", "Lh1/d;", "", "Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;Lcom/adguard/android/storage/FilteringQuality;)Ljava/util/List;", "k", "(Ljava/util/Map;)Ljava/util/List;", "LA/a;", "j", "(Ljava/util/List;)Ljava/util/List;", "LB4/f;", "Lt3/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringConfigProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: O0.a$A */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class A extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3895e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3895e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("First-party cookies TTL", String.valueOf(this.f3895e.getFirstPartyCookieParams().getFirstPartyCookieValue()));
        }
    }

    /* JADX INFO: renamed from: O0.a$B */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class B extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3896e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3896e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Self destructing third-party cookies", String.valueOf(this.f3896e.getThirdPartyCookieParams().getSelfDestructingThirdPartyCookie()));
        }
    }

    /* JADX INFO: renamed from: O0.a$C */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3897e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3897e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Third-party cookies TTL", String.valueOf(this.f3897e.getThirdPartyCookieParams().getThirdPartyCookieValue()));
        }
    }

    /* JADX INFO: renamed from: O0.a$D */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class D extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3898e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3898e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Hide User-Agent", String.valueOf(this.f3898e.getCustomUserAgentParams().getHideUserAgent()));
        }
    }

    /* JADX INFO: renamed from: O0.a$E */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class E extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3899e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3899e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Custom User-Agent", this.f3899e.getCustomUserAgentParams().getCustomUserAgent());
        }
    }

    /* JADX INFO: renamed from: O0.a$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7978a extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C7978a f3900e = new C7978a();

        public C7978a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Filtering settings", "");
        }
    }

    /* JADX INFO: renamed from: O0.a$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7979b extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection f3901e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7979b(FilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3901e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Filtering quality", String.valueOf(this.f3901e.getFilteringQuality()));
        }
    }

    /* JADX INFO: renamed from: O0.a$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7980c extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection f3902e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7980c(FilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3902e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Browsing security enabled", String.valueOf(this.f3902e.getBrowsingSecurityEnabled()));
        }
    }

    /* JADX INFO: renamed from: O0.a$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7981d extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3903e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7981d(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3903e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Hide IP address", String.valueOf(this.f3903e.getCustomIPAddressParams().getHideIpAddress()));
        }
    }

    /* JADX INFO: renamed from: O0.a$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7982e extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3904e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7982e(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3904e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Custom IP address", this.f3904e.getCustomIPAddressParams().getCustomIpAddress());
        }
    }

    /* JADX INFO: renamed from: O0.a$f */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3905e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3905e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Hide Referer from third-parties", String.valueOf(this.f3905e.getCustomRefererParams().getHideRefererFromThirdParties()));
        }
    }

    /* JADX INFO: renamed from: O0.a$g */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class g extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3906e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3906e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Custom Referer", this.f3906e.getCustomRefererParams().getCustomReferer());
        }
    }

    /* JADX INFO: renamed from: O0.a$h */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class h extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3907e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3907e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Block location", String.valueOf(this.f3907e.getBlockLocation()));
        }
    }

    /* JADX INFO: renamed from: O0.a$i */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class i extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3908e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3908e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Block push API", String.valueOf(this.f3908e.getBlockPushApi()));
        }
    }

    /* JADX INFO: renamed from: O0.a$j */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class j extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3909e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3909e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Block WebRTC", String.valueOf(this.f3909e.getBlockWebRtc()));
        }
    }

    /* JADX INFO: renamed from: O0.a$k */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class k extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3910e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3910e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Disable third-party requests authorization", String.valueOf(this.f3910e.getDisableThirdPartyRequestsAuthorization()));
        }
    }

    /* JADX INFO: renamed from: O0.a$l */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class l extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3911e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3911e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Disable cache for third-party requests", String.valueOf(this.f3911e.getDisableCacheForThirdPartyRequests()));
        }
    }

    /* JADX INFO: renamed from: O0.a$m */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class m extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3912e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3912e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Remove X-Client data header", String.valueOf(this.f3912e.getRemoveXClientDataHeader()));
        }
    }

    /* JADX INFO: renamed from: O0.a$n */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class n extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final n f3913e = new n();

        public n() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Extensions", "");
        }
    }

    /* JADX INFO: renamed from: O0.a$o */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class o extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExtensionsManager3.ParamsForProtection f3914e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ExtensionsManager3.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3914e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Extensions enabled", String.valueOf(this.f3914e != null));
        }
    }

    /* JADX INFO: renamed from: O0.a$p */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class p extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3915e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3915e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Protect from DPI", String.valueOf(this.f3915e.getProtectFromDpiParams().getProtectFromDpi()));
        }
    }

    /* JADX INFO: renamed from: O0.a$q */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class q extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3916e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3916e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Send Do-Not-Track signals", String.valueOf(this.f3916e.getSendDoNotTrackSignals()));
        }
    }

    /* JADX INFO: renamed from: O0.a$r */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class r extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3917e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3917e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Hide search query", String.valueOf(this.f3917e.getHideSearchQuery()));
        }
    }

    /* JADX INFO: renamed from: O0.a$s */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class s extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3918e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3918e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("HTTP space juggling", String.valueOf(this.f3918e.getProtectFromDpiParams().getHttpSpaceJuggling()));
        }
    }

    /* JADX INFO: renamed from: O0.a$t */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class t extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3919e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3919e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Increase first packet size", String.valueOf(this.f3919e.getProtectFromDpiParams().getIncreaseFirstPacketSize()));
        }
    }

    /* JADX INFO: renamed from: O0.a$u */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class u extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3920e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3920e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Client hello split fragment size", String.valueOf(this.f3920e.getProtectFromDpiParams().getClientHelloSplitFragmentSize()));
        }
    }

    /* JADX INFO: renamed from: O0.a$v */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class v extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3921e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3921e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Client hello split strategy", String.valueOf(this.f3921e.getProtectFromDpiParams().getClientHelloSplitStrategy()));
        }
    }

    /* JADX INFO: renamed from: O0.a$w */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class w extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3922e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3922e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Split delay ms", String.valueOf(this.f3922e.getSplitDelayMs()));
        }
    }

    /* JADX INFO: renamed from: O0.a$x */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class x extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3923e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3923e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("HTTP split fragment size", String.valueOf(this.f3923e.getProtectFromDpiParams().getHttpSplitFragmentSize()));
        }
    }

    /* JADX INFO: renamed from: O0.a$y */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class y extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3924e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3924e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Stealth mode enabled", String.valueOf(this.f3924e != null));
        }
    }

    /* JADX INFO: renamed from: O0.a$z */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class z extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f3925e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f3925e = stealthModeParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Self destructing first-party cookies", String.valueOf(this.f3925e.getFirstPartyCookieParams().getSelfDestructingFirstPartyCookie()));
        }
    }

    public FilteringConfigProvider(Localization localization, InterfaceC7168a fsAdapter) {
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.localization = localization;
        this.fsAdapter = fsAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final FilteringConfig.UserscriptConfig[] m4700a(ExtensionsManager3.ParamsForProtection paramsFromExtensions) {
        if (paramsFromExtensions == null) {
            return null;
        }
        List<Extension> listM37a = paramsFromExtensions.m37a();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM37a, 10));
        for (Extension extension : listM37a) {
            arrayList.add(new FilteringConfig.UserscriptConfig(extension.getMetaInJson(), extension.getSource()));
        }
        return (FilteringConfig.UserscriptConfig[]) arrayList.toArray(new FilteringConfig.UserscriptConfig[0]);
    }

    /* JADX INFO: renamed from: b */
    public final FilteringConfig.ClickedLinksInterceptionConfig m4701b() {
        FilteringConfig.ClickedLinksInterceptionConfig clickedLinksInterceptionConfig = new FilteringConfig.ClickedLinksInterceptionConfig();
        clickedLinksInterceptionConfig.setSubscriptionEnabled(true);
        clickedLinksInterceptionConfig.setUserscriptEnabled(true);
        return clickedLinksInterceptionConfig;
    }

    /* JADX INFO: renamed from: c */
    public final FilteringConfig.Stealthmode m4702c(FilteringManager.ParamsForProtection paramsFromFiltering) {
        FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams = paramsFromFiltering.getStealthModeParams();
        if (stealthModeParams == null) {
            return null;
        }
        FilteringConfig.Stealthmode stealthmode = new FilteringConfig.Stealthmode();
        stealthmode.setBlockFirstPartyCookies(stealthModeParams.getFirstPartyCookieParams().getSelfDestructingFirstPartyCookie());
        stealthmode.setBlockFirstPartyCookiesMin(stealthModeParams.getFirstPartyCookieParams().getFirstPartyCookieValue());
        stealthmode.setBlockThirdPartyCookies(stealthModeParams.getThirdPartyCookieParams().getSelfDestructingThirdPartyCookie());
        stealthmode.setBlockThirdPartyCookiesMin(stealthModeParams.getThirdPartyCookieParams().getThirdPartyCookieValue());
        stealthmode.setHideUserAgent(stealthModeParams.getCustomUserAgentParams().getHideUserAgent());
        stealthmode.setCustomUserAgent(stealthModeParams.getCustomUserAgentParams().getCustomUserAgent());
        stealthmode.setHideIp(stealthModeParams.getCustomIPAddressParams().getHideIpAddress());
        stealthmode.setCustomIp(stealthModeParams.getCustomIPAddressParams().getCustomIpAddress());
        stealthmode.setRemoveReferrerFromThirdPartyRequests(stealthModeParams.getCustomRefererParams().getHideRefererFromThirdParties());
        stealthmode.setCustomReferrer(stealthModeParams.getCustomRefererParams().getCustomReferer());
        stealthmode.setBlockBrowserLocationApi(stealthModeParams.getBlockLocation());
        stealthmode.setBlockBrowserPushApi(stealthModeParams.getBlockPushApi());
        stealthmode.setPreventWebRtcIpLeak(stealthModeParams.getBlockWebRtc());
        stealthmode.setBlockBrowserFlash(false);
        stealthmode.setBlockBrowserJava(false);
        stealthmode.setBlockThirdPartyAuthorization(stealthModeParams.getDisableThirdPartyRequestsAuthorization());
        stealthmode.setDisableThirdPartyCache(stealthModeParams.getDisableCacheForThirdPartyRequests());
        stealthmode.setRemoveXClientDataHeader(stealthModeParams.getRemoveXClientDataHeader());
        stealthmode.setSendDoNotTrackSignals(stealthModeParams.getSendDoNotTrackSignals());
        stealthmode.setHideSearchQueries(stealthModeParams.getHideSearchQuery());
        FilteringConfig.Stealthmode.AntiDpiConfig antiDpiConfig = new FilteringConfig.Stealthmode.AntiDpiConfig();
        antiDpiConfig.setClientHelloSplitFragmentSize(stealthModeParams.getProtectFromDpiParams().getClientHelloSplitFragmentSize());
        antiDpiConfig.setClientHelloSplitStrategy(ClientHelloSplitStrategy.INSTANCE.toSplitStrategy(stealthModeParams.getProtectFromDpiParams().getClientHelloSplitStrategy()));
        antiDpiConfig.setHttpSplitFragmentSize(stealthModeParams.getProtectFromDpiParams().getHttpSplitFragmentSize());
        antiDpiConfig.setSplitDelayMs(stealthModeParams.getSplitDelayMs());
        antiDpiConfig.setHttpSpaceJuggling(stealthModeParams.getProtectFromDpiParams().getHttpSpaceJuggling());
        antiDpiConfig.setIncreaseFirstPacketSize(stealthModeParams.getProtectFromDpiParams().getIncreaseFirstPacketSize());
        stealthmode.setAntiDpiConfig(stealthModeParams.getProtectFromDpiParams().getProtectFromDpi() ? antiDpiConfig : null);
        return stealthmode;
    }

    /* JADX INFO: renamed from: d */
    public final String m4703d(FilteringQuality filteringQuality, String rules) {
        if (filteringQuality != FilteringQuality.Simple) {
            return rules;
        }
        List listM7148D0 = Strings2.m7148D0(rules, new String[]{"\n"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM7148D0) {
            String str = (String) obj;
            if (str.length() > 0 && (!FilterUtils.f12111a.m14324a(str))) {
                arrayList.add(obj);
            }
        }
        return _Collections.m21932v0(arrayList, "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m4704e(TablePrinterPackager packager, ExtensionsManager3.ParamsForProtection paramsFromExtensions) {
        Intrinsics.m19859f(packager, "packager");
        packager.m7508i(n.f3913e);
        packager.m7508i(new o(paramsFromExtensions));
        if (paramsFromExtensions != null) {
            TablePrinterPackagerExtensions.m15002a(packager, "Enabled extensions", m4709j(paramsFromExtensions.m37a()));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4705f(TablePrinterPackager tablePrinterPackager, FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
        tablePrinterPackager.m7508i(new y(stealthModeParams));
        if (stealthModeParams == null) {
            return;
        }
        tablePrinterPackager.m7508i(new z(stealthModeParams));
        tablePrinterPackager.m7508i(new A(stealthModeParams));
        tablePrinterPackager.m7508i(new B(stealthModeParams));
        tablePrinterPackager.m7508i(new C(stealthModeParams));
        tablePrinterPackager.m7508i(new D(stealthModeParams));
        tablePrinterPackager.m7508i(new E(stealthModeParams));
        tablePrinterPackager.m7508i(new C7981d(stealthModeParams));
        tablePrinterPackager.m7508i(new C7982e(stealthModeParams));
        tablePrinterPackager.m7508i(new f(stealthModeParams));
        tablePrinterPackager.m7508i(new g(stealthModeParams));
        tablePrinterPackager.m7508i(new h(stealthModeParams));
        tablePrinterPackager.m7508i(new i(stealthModeParams));
        tablePrinterPackager.m7508i(new j(stealthModeParams));
        tablePrinterPackager.m7508i(new k(stealthModeParams));
        tablePrinterPackager.m7508i(new l(stealthModeParams));
        tablePrinterPackager.m7508i(new m(stealthModeParams));
        tablePrinterPackager.m7508i(new p(stealthModeParams));
        tablePrinterPackager.m7508i(new q(stealthModeParams));
        tablePrinterPackager.m7508i(new r(stealthModeParams));
        tablePrinterPackager.m7508i(new s(stealthModeParams));
        tablePrinterPackager.m7508i(new t(stealthModeParams));
        tablePrinterPackager.m7508i(new u(stealthModeParams));
        tablePrinterPackager.m7508i(new v(stealthModeParams));
        tablePrinterPackager.m7508i(new w(stealthModeParams));
        tablePrinterPackager.m7508i(new x(stealthModeParams));
    }

    /* JADX INFO: renamed from: g */
    public final void m4706g(TablePrinterPackager packager, FilteringManager.ParamsForProtection paramsFromFiltering) {
        Intrinsics.m19859f(packager, "packager");
        Intrinsics.m19859f(paramsFromFiltering, "paramsFromFiltering");
        packager.m7508i(C7978a.f3900e);
        packager.m7508i(new C7979b(paramsFromFiltering));
        packager.m7508i(new C7980c(paramsFromFiltering));
        m4705f(packager, paramsFromFiltering.getStealthModeParams());
        TablePrinterPackagerExtensions.m15002a(packager, "Filters", m4710k(paramsFromFiltering.m10507a()));
    }

    /* JADX INFO: renamed from: h */
    public final FilteringConfig m4707h(Context context, FilteringManager.ParamsForProtection paramsFromFiltering, ExtensionsManager3.ParamsForProtection paramsFromExtensions) {
        InterfaceC6792c interfaceC6792cM19895c;
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(paramsFromFiltering, "paramsFromFiltering");
        FilteringConfig filteringConfig = new FilteringConfig();
        filteringConfig.setAdguardHeadersEnabled(false);
        filteringConfig.setLocale(this.localization.m369a().m368c());
        filteringConfig.setAdBlockingEnabled(!paramsFromFiltering.m10507a().isEmpty());
        if (paramsFromFiltering.getBrowsingSecurityEnabled()) {
            filteringConfig.setSafebrowsingConfig(new FilteringConfig.Safebrowsing());
        }
        filteringConfig.setFilters(m4708i(paramsFromFiltering.m10507a(), paramsFromFiltering.getFilteringQuality()));
        filteringConfig.setUserscripts(m4700a(paramsFromExtensions));
        filteringConfig.setStealthmodeConfig(m4702c(paramsFromFiltering));
        filteringConfig.setUserFilterListId(-1);
        filteringConfig.setClickedLinksInterceptionConfig(m4701b());
        if (paramsFromFiltering.getWriteHar() && (interfaceC6792cM19895c = LogDataManager.INSTANCE.m19895c(this.fsAdapter)) != null) {
            FilteringConfig.HarWriter harWriter = new FilteringConfig.HarWriter();
            harWriter.setLocation(interfaceC6792cM19895c.mo22545a());
            filteringConfig.setHarWriterConfig(harWriter);
        }
        return filteringConfig;
    }

    /* JADX INFO: renamed from: i */
    public final List<FilteringConfig.FilterConfig> m4708i(Map<FilterWithMeta, String> map, FilteringQuality filteringQuality) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<FilterWithMeta, String> entry : map.entrySet()) {
            FilterWithMeta key = entry.getKey();
            String value = entry.getValue();
            FilteringConfig.FilterConfig filterConfig = new FilteringConfig.FilterConfig();
            filterConfig.setName(key.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
            filterConfig.setListId(key.m15353b());
            filterConfig.setContent(m4703d(filteringQuality, value));
            filterConfig.setTrusted(key.getMeta().getTrusted());
            filterConfig.setStrictBlocked(false);
            arrayList.add(filterConfig);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final List<String> m4709j(List<Extension> list) {
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        for (Extension extension : list) {
            arrayList.add("name=[" + extension.getMeta().getName() + "], version=[" + extension.getMeta().getVersion() + "], url=[" + extension.getMeta().m21e() + "]");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m4710k(Map<FilterWithMeta, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<FilterWithMeta, String> entry : map.entrySet()) {
            FilterWithMeta key = entry.getKey();
            String value = entry.getValue();
            int iM15353b = key.m15353b();
            int i9 = 0;
            for (int i10 = 0; i10 < value.length(); i10++) {
                if (value.charAt(i10) == '\n') {
                    i9++;
                }
            }
            int iHashCode = value.hashCode();
            Date lastTimeDownloaded = key.getFilter().getLastTimeDownloaded();
            Long lValueOf = lastTimeDownloaded != null ? Long.valueOf(lastTimeDownloaded.getTime()) : null;
            arrayList.add("id=[" + iM15353b + "], rules count=[" + i9 + "], hash=[" + iHashCode + "], update time=[" + lValueOf + "], trusted=[" + key.getMeta().getTrusted() + "]");
        }
        return arrayList;
    }
}
