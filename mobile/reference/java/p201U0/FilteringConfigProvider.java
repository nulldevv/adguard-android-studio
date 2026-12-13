package p201U0;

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
import p020C.Extension;
import p020C.ExtensionsManager;
import p056F5.Localization;
import p139N8.Strings2;
import p243Y2.FilterUtils;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p337g.TablePrinterPackagerExtensions;
import p397l4.InterfaceC9496e;
import p438p1.FilterWithMeta;
import p448q0.LogDataManager;
import p452q4.InterfaceC9980a;
import p488t7.InterfaceC10177a;
import p560U3.TablePrinterPackager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U0.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringConfigProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u0013*\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J-\u00100\u001a\b\u0012\u0004\u0012\u00020/0.*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001a0,2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101J%\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a0.*\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001a0,H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0.*\b\u0012\u0004\u0012\u0002040.H\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00108¨\u00069"}, m34209d2 = {"LU0/a;", "", "LF5/f;", "localization", "Lq4/a;", "fsAdapter", "<init>", "(LF5/f;Lq4/a;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/adguard/android/management/filtering/a$c;", "paramsFromFiltering", "LC/d$d;", "paramsFromExtensions", "Lcom/adguard/corelibs/proxy/FilteringConfig;", "h", "(Landroid/content/Context;Lcom/adguard/android/management/filtering/a$c;LC/d$d;)Lcom/adguard/corelibs/proxy/FilteringConfig;", "LU3/e;", "packager", "Le7/E;", "g", "(LU3/e;Lcom/adguard/android/management/filtering/a$c;)V", "e", "(LU3/e;LC/d$d;)V", "Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "", "rules", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/storage/FilteringQuality;Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;", "a", "(LC/d$d;)[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig;", "Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;", "c", "(Lcom/adguard/android/management/filtering/a$c;)Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode;", "Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;", "b", "()Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig;", "Lcom/adguard/android/management/filtering/a$c$f;", "stealthModeParams", "f", "(LU3/e;Lcom/adguard/android/management/filtering/a$c$f;)V", "", "Lp1/d;", "", "Lcom/adguard/corelibs/proxy/FilteringConfig$FilterConfig;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;Lcom/adguard/android/storage/FilteringQuality;)Ljava/util/List;", "k", "(Ljava/util/Map;)Ljava/util/List;", "LC/a;", "j", "(Ljava/util/List;)Ljava/util/List;", "LF5/f;", "Lq4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringConfigProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

    /* JADX INFO: renamed from: U0.a$A */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class A extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10236e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10236e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("First-party cookies TTL", String.valueOf(this.f10236e.getFirstPartyCookieParams().getFirstPartyCookieValue()));
        }
    }

    /* JADX INFO: renamed from: U0.a$B */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class B extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10237e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10237e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Self destructing third-party cookies", String.valueOf(this.f10237e.getThirdPartyCookieParams().getSelfDestructingThirdPartyCookie()));
        }
    }

    /* JADX INFO: renamed from: U0.a$C */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10238e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10238e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Third-party cookies TTL", String.valueOf(this.f10238e.getThirdPartyCookieParams().getThirdPartyCookieValue()));
        }
    }

    /* JADX INFO: renamed from: U0.a$D */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class D extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10239e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10239e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Hide User-Agent", String.valueOf(this.f10239e.getCustomUserAgentParams().getHideUserAgent()));
        }
    }

    /* JADX INFO: renamed from: U0.a$E */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class E extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10240e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10240e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Custom User-Agent", this.f10240e.getCustomUserAgentParams().getCustomUserAgent());
        }
    }

    /* JADX INFO: renamed from: U0.a$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11858a extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C11858a f10241e = new C11858a();

        public C11858a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Filtering settings", "");
        }
    }

    /* JADX INFO: renamed from: U0.a$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11859b extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection f10242e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11859b(FilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f10242e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Filtering quality", String.valueOf(this.f10242e.getFilteringQuality()));
        }
    }

    /* JADX INFO: renamed from: U0.a$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11860c extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection f10243e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11860c(FilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f10243e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Browsing security enabled", String.valueOf(this.f10243e.getBrowsingSecurityEnabled()));
        }
    }

    /* JADX INFO: renamed from: U0.a$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11861d extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10244e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11861d(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10244e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Hide IP address", String.valueOf(this.f10244e.getCustomIPAddressParams().getHideIpAddress()));
        }
    }

    /* JADX INFO: renamed from: U0.a$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11862e extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10245e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11862e(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10245e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Custom IP address", this.f10245e.getCustomIPAddressParams().getCustomIpAddress());
        }
    }

    /* JADX INFO: renamed from: U0.a$f */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10246e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10246e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Hide Referer from third-parties", String.valueOf(this.f10246e.getCustomRefererParams().getHideRefererFromThirdParties()));
        }
    }

    /* JADX INFO: renamed from: U0.a$g */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10247e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10247e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Custom Referer", this.f10247e.getCustomRefererParams().getCustomReferer());
        }
    }

    /* JADX INFO: renamed from: U0.a$h */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10248e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10248e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Block location", String.valueOf(this.f10248e.getBlockLocation()));
        }
    }

    /* JADX INFO: renamed from: U0.a$i */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10249e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10249e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Block push API", String.valueOf(this.f10249e.getBlockPushApi()));
        }
    }

    /* JADX INFO: renamed from: U0.a$j */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class j extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10250e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10250e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Block WebRTC", String.valueOf(this.f10250e.getBlockWebRtc()));
        }
    }

    /* JADX INFO: renamed from: U0.a$k */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10251e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10251e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Disable third-party requests authorization", String.valueOf(this.f10251e.getDisableThirdPartyRequestsAuthorization()));
        }
    }

    /* JADX INFO: renamed from: U0.a$l */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class l extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10252e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10252e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Disable cache for third-party requests", String.valueOf(this.f10252e.getDisableCacheForThirdPartyRequests()));
        }
    }

    /* JADX INFO: renamed from: U0.a$m */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class m extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10253e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10253e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Remove X-Client data header", String.valueOf(this.f10253e.getRemoveXClientDataHeader()));
        }
    }

    /* JADX INFO: renamed from: U0.a$n */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class n extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final n f10254e = new n();

        public n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Extensions", "");
        }
    }

    /* JADX INFO: renamed from: U0.a$o */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class o extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExtensionsManager.ParamsForProtection f10255e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ExtensionsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f10255e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Extensions enabled", String.valueOf(this.f10255e != null));
        }
    }

    /* JADX INFO: renamed from: U0.a$p */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class p extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10256e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10256e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Protect from DPI", String.valueOf(this.f10256e.getProtectFromDpiParams().getProtectFromDpi()));
        }
    }

    /* JADX INFO: renamed from: U0.a$q */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class q extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10257e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10257e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Send Do-Not-Track signals", String.valueOf(this.f10257e.getSendDoNotTrackSignals()));
        }
    }

    /* JADX INFO: renamed from: U0.a$r */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class r extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10258e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10258e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Hide search query", String.valueOf(this.f10258e.getHideSearchQuery()));
        }
    }

    /* JADX INFO: renamed from: U0.a$s */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class s extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10259e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10259e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("HTTP space juggling", String.valueOf(this.f10259e.getProtectFromDpiParams().getHttpSpaceJuggling()));
        }
    }

    /* JADX INFO: renamed from: U0.a$t */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class t extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10260e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10260e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Increase first packet size", String.valueOf(this.f10260e.getProtectFromDpiParams().getIncreaseFirstPacketSize()));
        }
    }

    /* JADX INFO: renamed from: U0.a$u */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class u extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10261e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10261e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Client hello split fragment size", String.valueOf(this.f10261e.getProtectFromDpiParams().getClientHelloSplitFragmentSize()));
        }
    }

    /* JADX INFO: renamed from: U0.a$v */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class v extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10262e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10262e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Client hello split strategy", String.valueOf(this.f10262e.getProtectFromDpiParams().getClientHelloSplitStrategy()));
        }
    }

    /* JADX INFO: renamed from: U0.a$w */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class w extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10263e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10263e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Split delay ms", String.valueOf(this.f10263e.getSplitDelayMs()));
        }
    }

    /* JADX INFO: renamed from: U0.a$x */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class x extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10264e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10264e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("HTTP split fragment size", String.valueOf(this.f10264e.getProtectFromDpiParams().getHttpSplitFragmentSize()));
        }
    }

    /* JADX INFO: renamed from: U0.a$y */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class y extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10265e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10265e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Stealth mode enabled", String.valueOf(this.f10265e != null));
        }
    }

    /* JADX INFO: renamed from: U0.a$z */
    /* JADX INFO: compiled from: FilteringConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class z extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager.ParamsForProtection.StealthModeParams f10266e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
            super(0);
            this.f10266e = stealthModeParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Self destructing first-party cookies", String.valueOf(this.f10266e.getFirstPartyCookieParams().getSelfDestructingFirstPartyCookie()));
        }
    }

    public FilteringConfigProvider(Localization localization, InterfaceC9980a fsAdapter) {
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.localization = localization;
        this.fsAdapter = fsAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final FilteringConfig.UserscriptConfig[] m11718a(ExtensionsManager.ParamsForProtection paramsFromExtensions) {
        if (paramsFromExtensions == null) {
            return null;
        }
        List<Extension> listM1049a = paramsFromExtensions.m1049a();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM1049a, 10));
        for (Extension extension : listM1049a) {
            arrayList.add(new FilteringConfig.UserscriptConfig(extension.getMetaInJson(), extension.getSource()));
        }
        return (FilteringConfig.UserscriptConfig[]) arrayList.toArray(new FilteringConfig.UserscriptConfig[0]);
    }

    /* JADX INFO: renamed from: b */
    public final FilteringConfig.ClickedLinksInterceptionConfig m11719b() {
        FilteringConfig.ClickedLinksInterceptionConfig clickedLinksInterceptionConfig = new FilteringConfig.ClickedLinksInterceptionConfig();
        clickedLinksInterceptionConfig.setSubscriptionEnabled(true);
        clickedLinksInterceptionConfig.setUserscriptEnabled(true);
        return clickedLinksInterceptionConfig;
    }

    /* JADX INFO: renamed from: c */
    public final FilteringConfig.Stealthmode m11720c(FilteringManager.ParamsForProtection paramsFromFiltering) {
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
    public final String m11721d(FilteringQuality filteringQuality, String rules) {
        if (filteringQuality != FilteringQuality.Simple) {
            return rules;
        }
        List listM9002D0 = Strings2.m9002D0(rules, new String[]{"\n"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM9002D0) {
            String str = (String) obj;
            if (str.length() > 0 && (!FilterUtils.f12372a.m13795a(str))) {
                arrayList.add(obj);
            }
        }
        return _Collections.m28223u0(arrayList, "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m11722e(TablePrinterPackager packager, ExtensionsManager.ParamsForProtection paramsFromExtensions) {
        Intrinsics3.m34267g(packager, "packager");
        packager.m11788i(n.f10254e);
        packager.m11788i(new o(paramsFromExtensions));
        if (paramsFromExtensions != null) {
            TablePrinterPackagerExtensions.m28756a(packager, "Enabled extensions", m11727j(paramsFromExtensions.m1049a()));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11723f(TablePrinterPackager tablePrinterPackager, FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams) {
        tablePrinterPackager.m11788i(new y(stealthModeParams));
        if (stealthModeParams == null) {
            return;
        }
        tablePrinterPackager.m11788i(new z(stealthModeParams));
        tablePrinterPackager.m11788i(new A(stealthModeParams));
        tablePrinterPackager.m11788i(new B(stealthModeParams));
        tablePrinterPackager.m11788i(new C(stealthModeParams));
        tablePrinterPackager.m11788i(new D(stealthModeParams));
        tablePrinterPackager.m11788i(new E(stealthModeParams));
        tablePrinterPackager.m11788i(new C11861d(stealthModeParams));
        tablePrinterPackager.m11788i(new C11862e(stealthModeParams));
        tablePrinterPackager.m11788i(new f(stealthModeParams));
        tablePrinterPackager.m11788i(new g(stealthModeParams));
        tablePrinterPackager.m11788i(new h(stealthModeParams));
        tablePrinterPackager.m11788i(new i(stealthModeParams));
        tablePrinterPackager.m11788i(new j(stealthModeParams));
        tablePrinterPackager.m11788i(new k(stealthModeParams));
        tablePrinterPackager.m11788i(new l(stealthModeParams));
        tablePrinterPackager.m11788i(new m(stealthModeParams));
        tablePrinterPackager.m11788i(new p(stealthModeParams));
        tablePrinterPackager.m11788i(new q(stealthModeParams));
        tablePrinterPackager.m11788i(new r(stealthModeParams));
        tablePrinterPackager.m11788i(new s(stealthModeParams));
        tablePrinterPackager.m11788i(new t(stealthModeParams));
        tablePrinterPackager.m11788i(new u(stealthModeParams));
        tablePrinterPackager.m11788i(new v(stealthModeParams));
        tablePrinterPackager.m11788i(new w(stealthModeParams));
        tablePrinterPackager.m11788i(new x(stealthModeParams));
    }

    /* JADX INFO: renamed from: g */
    public final void m11724g(TablePrinterPackager packager, FilteringManager.ParamsForProtection paramsFromFiltering) {
        Intrinsics3.m34267g(packager, "packager");
        Intrinsics3.m34267g(paramsFromFiltering, "paramsFromFiltering");
        packager.m11788i(C11858a.f10241e);
        packager.m11788i(new C11859b(paramsFromFiltering));
        packager.m11788i(new C11860c(paramsFromFiltering));
        m11723f(packager, paramsFromFiltering.getStealthModeParams());
        TablePrinterPackagerExtensions.m28756a(packager, "Filters", m11728k(paramsFromFiltering.m16601a()));
    }

    /* JADX INFO: renamed from: h */
    public final FilteringConfig m11725h(Context context, FilteringManager.ParamsForProtection paramsFromFiltering, ExtensionsManager.ParamsForProtection paramsFromExtensions) {
        InterfaceC9496e interfaceC9496eM37356c;
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(paramsFromFiltering, "paramsFromFiltering");
        FilteringConfig filteringConfig = new FilteringConfig();
        filteringConfig.setAdguardHeadersEnabled(false);
        filteringConfig.setLocale(this.localization.m3187a().m3185c());
        filteringConfig.setAdBlockingEnabled(!paramsFromFiltering.m16601a().isEmpty());
        if (paramsFromFiltering.getBrowsingSecurityEnabled()) {
            filteringConfig.setSafebrowsingConfig(new FilteringConfig.Safebrowsing());
        }
        filteringConfig.setFilters(m11726i(paramsFromFiltering.m16601a(), paramsFromFiltering.getFilteringQuality()));
        filteringConfig.setUserscripts(m11718a(paramsFromExtensions));
        filteringConfig.setStealthmodeConfig(m11720c(paramsFromFiltering));
        filteringConfig.setUserFilterListId(-1);
        filteringConfig.setClickedLinksInterceptionConfig(m11719b());
        if (paramsFromFiltering.getWriteHar() && (interfaceC9496eM37356c = LogDataManager.INSTANCE.m37356c(this.fsAdapter)) != null) {
            FilteringConfig.HarWriter harWriter = new FilteringConfig.HarWriter();
            harWriter.setLocation(interfaceC9496eM37356c.mo34366a());
            filteringConfig.setHarWriterConfig(harWriter);
        }
        return filteringConfig;
    }

    /* JADX INFO: renamed from: i */
    public final List<FilteringConfig.FilterConfig> m11726i(Map<FilterWithMeta, String> map, FilteringQuality filteringQuality) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<FilterWithMeta, String> entry : map.entrySet()) {
            FilterWithMeta key = entry.getKey();
            String value = entry.getValue();
            FilteringConfig.FilterConfig filterConfig = new FilteringConfig.FilterConfig();
            filterConfig.setName(key.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
            filterConfig.setListId(key.m37226b());
            filterConfig.setContent(m11721d(filteringQuality, value));
            filterConfig.setTrusted(key.getMeta().getTrusted());
            filterConfig.setStrictBlocked(false);
            arrayList.add(filterConfig);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final List<String> m11727j(List<Extension> list) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        for (Extension extension : list) {
            arrayList.add("name=[" + extension.getMeta().getName() + "], version=[" + extension.getMeta().getVersion() + "], url=[" + extension.getMeta().m1017m() + "]");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m11728k(Map<FilterWithMeta, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<FilterWithMeta, String> entry : map.entrySet()) {
            FilterWithMeta key = entry.getKey();
            String value = entry.getValue();
            int iM37226b = key.m37226b();
            int i10 = 0;
            for (int i11 = 0; i11 < value.length(); i11++) {
                if (value.charAt(i11) == '\n') {
                    i10++;
                }
            }
            int iHashCode = value.hashCode();
            Date lastTimeDownloaded = key.getFilter().getLastTimeDownloaded();
            Long lValueOf = lastTimeDownloaded != null ? Long.valueOf(lastTimeDownloaded.getTime()) : null;
            arrayList.add("id=[" + iM37226b + "], rules count=[" + i10 + "], hash=[" + iHashCode + "], update time=[" + lValueOf + "], trusted=[" + key.getMeta().getTrusted() + "]");
        }
        return arrayList;
    }
}
