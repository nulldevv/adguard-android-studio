package p103K2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p505v2.BrowserEngine;
import p505v2.PageLoadingState;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K2.h, reason: use source file name */
/* JADX INFO: compiled from: TabConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"LK2/h;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "LK2/h$a;", "LK2/h$b;", "LK2/h$c;", "LK2/h$d;", "LK2/h$e;", "LK2/h$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class TabConfiguration {

    /* JADX INFO: renamed from: K2.h$a, reason: from toString */
    /* JADX INFO: compiled from: TabConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m34209d2 = {"LK2/h$a;", "LK2/h;", "", "tabsCount", "", "initialInput", "Lv2/c$c;", "bundle", "", "isDarkTheme", "<init>", "(ILjava/lang/String;Lv2/c$c;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "Ljava/lang/String;", "e", "c", "Lv2/c$c;", DateTokenConverter.CONVERTER_KEY, "()Lv2/c$c;", "Z", "g", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Initial extends TabConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int tabsCount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String initialInput;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final BrowserEngine.c bundle;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isDarkTheme;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initial(int i10, String initialInput, BrowserEngine.c bundle, boolean z9) {
            super(null);
            Intrinsics3.m34267g(initialInput, "initialInput");
            Intrinsics3.m34267g(bundle, "bundle");
            this.tabsCount = i10;
            this.initialInput = initialInput;
            this.bundle = bundle;
            this.isDarkTheme = z9;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BrowserEngine.c getBundle() {
            return this.bundle;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getInitialInput() {
            return this.initialInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initial)) {
                return false;
            }
            Initial initial = (Initial) other;
            return this.tabsCount == initial.tabsCount && Intrinsics3.m34262b(this.initialInput, initial.initialInput) && Intrinsics3.m34262b(this.bundle, initial.bundle) && this.isDarkTheme == initial.isDarkTheme;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getTabsCount() {
            return this.tabsCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsDarkTheme() {
            return this.isDarkTheme;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.tabsCount) * 31) + this.initialInput.hashCode()) * 31) + this.bundle.hashCode()) * 31) + Boolean.hashCode(this.isDarkTheme);
        }

        public String toString() {
            return "Initial(tabsCount=" + this.tabsCount + ", initialInput=" + this.initialInput + ", bundle=" + this.bundle + ", isDarkTheme=" + this.isDarkTheme + ")";
        }
    }

    /* JADX INFO: renamed from: K2.h$b, reason: from toString */
    /* JADX INFO: compiled from: TabConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"LK2/h$b;", "LK2/h;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Load extends TabConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Load(String url) {
            super(null);
            Intrinsics3.m34267g(url, "url");
            this.url = url;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Load) && Intrinsics3.m34262b(this.url, ((Load) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "Load(url=" + this.url + ")";
        }
    }

    /* JADX INFO: renamed from: K2.h$c, reason: from toString */
    /* JADX INFO: compiled from: TabConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK2/h$c;", "LK2/h;", "Lv2/o;", "pageLoadingState", "<init>", "(Lv2/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lv2/o;", DateTokenConverter.CONVERTER_KEY, "()Lv2/o;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class PageLoading extends TabConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final PageLoadingState pageLoadingState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PageLoading(PageLoadingState pageLoadingState) {
            super(null);
            Intrinsics3.m34267g(pageLoadingState, "pageLoadingState");
            this.pageLoadingState = pageLoadingState;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final PageLoadingState getPageLoadingState() {
            return this.pageLoadingState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PageLoading) && Intrinsics3.m34262b(this.pageLoadingState, ((PageLoading) other).pageLoadingState);
        }

        public int hashCode() {
            return this.pageLoadingState.hashCode();
        }

        public String toString() {
            return "PageLoading(pageLoadingState=" + this.pageLoadingState + ")";
        }
    }

    /* JADX INFO: renamed from: K2.h$d, reason: from toString */
    /* JADX INFO: compiled from: TabConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LK2/h$d;", "LK2/h;", "Lv2/c$c;", "bundle", "", "isDarkTheme", "<init>", "(Lv2/c$c;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lv2/c$c;", DateTokenConverter.CONVERTER_KEY, "()Lv2/c$c;", "b", "Z", "e", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Reconfiguration extends TabConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final BrowserEngine.c bundle;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isDarkTheme;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reconfiguration(BrowserEngine.c bundle, boolean z9) {
            super(null);
            Intrinsics3.m34267g(bundle, "bundle");
            this.bundle = bundle;
            this.isDarkTheme = z9;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BrowserEngine.c getBundle() {
            return this.bundle;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsDarkTheme() {
            return this.isDarkTheme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reconfiguration)) {
                return false;
            }
            Reconfiguration reconfiguration = (Reconfiguration) other;
            return Intrinsics3.m34262b(this.bundle, reconfiguration.bundle) && this.isDarkTheme == reconfiguration.isDarkTheme;
        }

        public int hashCode() {
            return (this.bundle.hashCode() * 31) + Boolean.hashCode(this.isDarkTheme);
        }

        public String toString() {
            return "Reconfiguration(bundle=" + this.bundle + ", isDarkTheme=" + this.isDarkTheme + ")";
        }
    }

    /* JADX INFO: renamed from: K2.h$e */
    /* JADX INFO: compiled from: TabConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LK2/h$e;", "LK2/h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class e extends TabConfiguration {

        /* JADX INFO: renamed from: a */
        public static final e f6079a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 1984184148;
        }

        public String toString() {
            return "Reload";
        }
    }

    /* JADX INFO: renamed from: K2.h$f, reason: from toString */
    /* JADX INFO: compiled from: TabConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001d¨\u0006 "}, m34209d2 = {"LK2/h$f;", "LK2/h;", "LK2/e;", "", "searchSuggestionsEnabled", "", "", "searchQueryList", "popularWebsite", "searchEngineName", "enabledSearchSuggestionsDialogWasShown", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "a", "()Ljava/util/List;", "b", "c", "()Ljava/lang/String;", "e", "()Z", DateTokenConverter.CONVERTER_KEY, "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Ljava/util/List;", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Search extends TabConfiguration implements SearchConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean searchSuggestionsEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> searchQueryList;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> popularWebsite;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String searchEngineName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean enabledSearchSuggestionsDialogWasShown;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Search(boolean z9, List<String> searchQueryList, List<String> popularWebsite, String searchEngineName, boolean z10) {
            super(null);
            Intrinsics3.m34267g(searchQueryList, "searchQueryList");
            Intrinsics3.m34267g(popularWebsite, "popularWebsite");
            Intrinsics3.m34267g(searchEngineName, "searchEngineName");
            this.searchSuggestionsEnabled = z9;
            this.searchQueryList = searchQueryList;
            this.popularWebsite = popularWebsite;
            this.searchEngineName = searchEngineName;
            this.enabledSearchSuggestionsDialogWasShown = z10;
        }

        @Override // p103K2.SearchConfiguration
        /* JADX INFO: renamed from: a */
        public List<String> mo7082a() {
            return this.searchQueryList;
        }

        @Override // p103K2.SearchConfiguration
        /* JADX INFO: renamed from: b */
        public List<String> mo7083b() {
            return this.popularWebsite;
        }

        @Override // p103K2.SearchConfiguration
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getSearchEngineName() {
            return this.searchEngineName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getEnabledSearchSuggestionsDialogWasShown() {
            return this.enabledSearchSuggestionsDialogWasShown;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public boolean getSearchSuggestionsEnabled() {
            return this.searchSuggestionsEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Search)) {
                return false;
            }
            Search search = (Search) other;
            return this.searchSuggestionsEnabled == search.searchSuggestionsEnabled && Intrinsics3.m34262b(this.searchQueryList, search.searchQueryList) && Intrinsics3.m34262b(this.popularWebsite, search.popularWebsite) && Intrinsics3.m34262b(this.searchEngineName, search.searchEngineName) && this.enabledSearchSuggestionsDialogWasShown == search.enabledSearchSuggestionsDialogWasShown;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.searchSuggestionsEnabled) * 31) + this.searchQueryList.hashCode()) * 31) + this.popularWebsite.hashCode()) * 31) + this.searchEngineName.hashCode()) * 31) + Boolean.hashCode(this.enabledSearchSuggestionsDialogWasShown);
        }

        public String toString() {
            return "Search(searchSuggestionsEnabled=" + this.searchSuggestionsEnabled + ", searchQueryList=" + this.searchQueryList + ", popularWebsite=" + this.popularWebsite + ", searchEngineName=" + this.searchEngineName + ", enabledSearchSuggestionsDialogWasShown=" + this.enabledSearchSuggestionsDialogWasShown + ")";
        }
    }

    public TabConfiguration() {
    }

    public /* synthetic */ TabConfiguration(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
