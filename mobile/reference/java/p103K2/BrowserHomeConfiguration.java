package p103K2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K2.a, reason: use source file name */
/* JADX INFO: compiled from: BrowserHomeConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"LK2/a;", "", "<init>", "()V", "a", "b", "LK2/a$a;", "LK2/a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BrowserHomeConfiguration {

    /* JADX INFO: renamed from: K2.a$a */
    /* JADX INFO: compiled from: BrowserHomeConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, m34209d2 = {"LK2/a$a;", "LK2/a;", "", "showDefaultBrowserDialog", "showCreateShortcutsDialog", "<init>", "(ZZ)V", "a", "Z", "e", "()Z", "b", DateTokenConverter.CONVERTER_KEY, "LK2/a$a$a;", "LK2/a$a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a extends BrowserHomeConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean showDefaultBrowserDialog;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean showCreateShortcutsDialog;

        /* JADX INFO: renamed from: K2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BrowserHomeConfiguration.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LK2/a$a$a;", "LK2/a$a;", "", "showDefaultBrowserDialog", "", "tabsCount", "showCreateShortcutsDialog", "<init>", "(ZIZ)V", "c", "I", "f", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10942a extends a {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final int tabsCount;

            public C10942a(boolean z9, int i10, boolean z10) {
                super(z9, z10, null);
                this.tabsCount = i10;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final int getTabsCount() {
                return this.tabsCount;
            }
        }

        /* JADX INFO: renamed from: K2.a$a$b */
        /* JADX INFO: compiled from: BrowserHomeConfiguration.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LK2/a$a$b;", "LK2/a$a;", "", "showDefaultBrowserDialog", "showCreateShortcutsDialog", "canShowCreateShortcutXiaomiDialog", "<init>", "(ZZZ)V", "c", "Z", "f", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends a {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final boolean canShowCreateShortcutXiaomiDialog;

            public b(boolean z9, boolean z10, boolean z11) {
                super(z9, z10, null);
                this.canShowCreateShortcutXiaomiDialog = z11;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getCanShowCreateShortcutXiaomiDialog() {
                return this.canShowCreateShortcutXiaomiDialog;
            }
        }

        public /* synthetic */ a(boolean z9, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z9, z10);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getShowCreateShortcutsDialog() {
            return this.showCreateShortcutsDialog;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getShowDefaultBrowserDialog() {
            return this.showDefaultBrowserDialog;
        }

        public a(boolean z9, boolean z10) {
            super(null);
            this.showDefaultBrowserDialog = z9;
            this.showCreateShortcutsDialog = z10;
        }
    }

    /* JADX INFO: renamed from: K2.a$b */
    /* JADX INFO: compiled from: BrowserHomeConfiguration.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0018"}, m34209d2 = {"LK2/a$b;", "LK2/a;", "LK2/e;", "", "searchSuggestionsEnabled", "", "", "searchQueryList", "popularWebsite", "searchEngineName", "enabledSearchSuggestionsDialogWasShown", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "a", "()Ljava/util/List;", "b", "c", "()Ljava/lang/String;", "e", "()Z", DateTokenConverter.CONVERTER_KEY, "Z", "Ljava/util/List;", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends BrowserHomeConfiguration implements SearchConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean searchSuggestionsEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<String> searchQueryList;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List<String> popularWebsite;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String searchEngineName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean enabledSearchSuggestionsDialogWasShown;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z9, List<String> searchQueryList, List<String> popularWebsite, String searchEngineName, boolean z10) {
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
    }

    public BrowserHomeConfiguration() {
    }

    public /* synthetic */ BrowserHomeConfiguration(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
