package com.adguard.android.p298ui.viewmodel.browser;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a, reason: use source file name */
/* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000e\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0082\u0001\u000e\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "n", "Lcom/adguard/android/ui/viewmodel/browser/a$a;", "Lcom/adguard/android/ui/viewmodel/browser/a$b;", "Lcom/adguard/android/ui/viewmodel/browser/a$c;", "Lcom/adguard/android/ui/viewmodel/browser/a$d;", "Lcom/adguard/android/ui/viewmodel/browser/a$e;", "Lcom/adguard/android/ui/viewmodel/browser/a$f;", "Lcom/adguard/android/ui/viewmodel/browser/a$g;", "Lcom/adguard/android/ui/viewmodel/browser/a$h;", "Lcom/adguard/android/ui/viewmodel/browser/a$i;", "Lcom/adguard/android/ui/viewmodel/browser/a$j;", "Lcom/adguard/android/ui/viewmodel/browser/a$k;", "Lcom/adguard/android/ui/viewmodel/browser/a$l;", "Lcom/adguard/android/ui/viewmodel/browser/a$m;", "Lcom/adguard/android/ui/viewmodel/browser/a$n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface BrowserNavigationStrategy {

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$a, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$a;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "startTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ClearCookiesAndOpenSplashScreen implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long startTime;

        public ClearCookiesAndOpenSplashScreen(long j10) {
            this.startTime = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClearCookiesAndOpenSplashScreen) && this.startTime == ((ClearCookiesAndOpenSplashScreen) other).startTime;
        }

        public int hashCode() {
            return Long.hashCode(this.startTime);
        }

        public String toString() {
            return "ClearCookiesAndOpenSplashScreen(startTime=" + this.startTime + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$b, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$b;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "clearWebViews", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class CloseAllTabsAndOpenHomeScreen implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean clearWebViews;

        public CloseAllTabsAndOpenHomeScreen(boolean z9) {
            this.clearWebViews = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getClearWebViews() {
            return this.clearWebViews;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CloseAllTabsAndOpenHomeScreen) && this.clearWebViews == ((CloseAllTabsAndOpenHomeScreen) other).clearWebViews;
        }

        public int hashCode() {
            return Boolean.hashCode(this.clearWebViews);
        }

        public String toString() {
            return "CloseAllTabsAndOpenHomeScreen(clearWebViews=" + this.clearWebViews + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$c */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$c;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a */
        public static final c f24907a = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 1154087585;
        }

        public String toString() {
            return "CloseBrowser";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$d */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$d;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class d implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a */
        public static final d f24908a = new d();

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 271840943;
        }

        public String toString() {
            return "CloseSplashScreenAndOpenHomeTab";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$e, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$e;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "sessionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class HideTabAndOpenHomeScreen implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sessionId;

        public HideTabAndOpenHomeScreen(String sessionId) {
            Intrinsics3.m34267g(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HideTabAndOpenHomeScreen) && Intrinsics3.m34262b(this.sessionId, ((HideTabAndOpenHomeScreen) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "HideTabAndOpenHomeScreen(sessionId=" + this.sessionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$f, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$f;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "sessionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class MarkTabPendingDeleteAndProvideOpenedTabs implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sessionId;

        public MarkTabPendingDeleteAndProvideOpenedTabs(String sessionId) {
            Intrinsics3.m34267g(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MarkTabPendingDeleteAndProvideOpenedTabs) && Intrinsics3.m34262b(this.sessionId, ((MarkTabPendingDeleteAndProvideOpenedTabs) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "MarkTabPendingDeleteAndProvideOpenedTabs(sessionId=" + this.sessionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$g */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$g;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class g implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a */
        public static final g f24911a = new g();

        public boolean equals(Object other) {
            return this == other || (other instanceof g);
        }

        public int hashCode() {
            return -515504638;
        }

        public String toString() {
            return "OpenCreateShortcutsScreen";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$h, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$h;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "sessionId", "sessionIdToBeClosed", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class OpenExistingTabAndCloseAnotherTabIfNecessary implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sessionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String sessionIdToBeClosed;

        public OpenExistingTabAndCloseAnotherTabIfNecessary(String sessionId, String str) {
            Intrinsics3.m34267g(sessionId, "sessionId");
            this.sessionId = sessionId;
            this.sessionIdToBeClosed = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSessionIdToBeClosed() {
            return this.sessionIdToBeClosed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenExistingTabAndCloseAnotherTabIfNecessary)) {
                return false;
            }
            OpenExistingTabAndCloseAnotherTabIfNecessary openExistingTabAndCloseAnotherTabIfNecessary = (OpenExistingTabAndCloseAnotherTabIfNecessary) other;
            return Intrinsics3.m34262b(this.sessionId, openExistingTabAndCloseAnotherTabIfNecessary.sessionId) && Intrinsics3.m34262b(this.sessionIdToBeClosed, openExistingTabAndCloseAnotherTabIfNecessary.sessionIdToBeClosed);
        }

        public int hashCode() {
            int iHashCode = this.sessionId.hashCode() * 31;
            String str = this.sessionIdToBeClosed;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "OpenExistingTabAndCloseAnotherTabIfNecessary(sessionId=" + this.sessionId + ", sessionIdToBeClosed=" + this.sessionIdToBeClosed + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$i, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$i;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "sessionIdToBeClosed", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class OpenHomeScreenAndCloseAnotherTabIfNecessary implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sessionIdToBeClosed;

        /* JADX WARN: Multi-variable type inference failed */
        public OpenHomeScreenAndCloseAnotherTabIfNecessary() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSessionIdToBeClosed() {
            return this.sessionIdToBeClosed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenHomeScreenAndCloseAnotherTabIfNecessary) && Intrinsics3.m34262b(this.sessionIdToBeClosed, ((OpenHomeScreenAndCloseAnotherTabIfNecessary) other).sessionIdToBeClosed);
        }

        public int hashCode() {
            String str = this.sessionIdToBeClosed;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "OpenHomeScreenAndCloseAnotherTabIfNecessary(sessionIdToBeClosed=" + this.sessionIdToBeClosed + ")";
        }

        public OpenHomeScreenAndCloseAnotherTabIfNecessary(String str) {
            this.sessionIdToBeClosed = str;
        }

        public /* synthetic */ OpenHomeScreenAndCloseAnotherTabIfNecessary(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$j, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$j;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "sessionId", "input", "", "externalLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class OpenNewTab implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sessionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String input;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean externalLink;

        public OpenNewTab(String sessionId, String input, boolean z9) {
            Intrinsics3.m34267g(sessionId, "sessionId");
            Intrinsics3.m34267g(input, "input");
            this.sessionId = sessionId;
            this.input = input;
            this.externalLink = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getExternalLink() {
            return this.externalLink;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenNewTab)) {
                return false;
            }
            OpenNewTab openNewTab = (OpenNewTab) other;
            return Intrinsics3.m34262b(this.sessionId, openNewTab.sessionId) && Intrinsics3.m34262b(this.input, openNewTab.input) && this.externalLink == openNewTab.externalLink;
        }

        public int hashCode() {
            return (((this.sessionId.hashCode() * 31) + this.input.hashCode()) * 31) + Boolean.hashCode(this.externalLink);
        }

        public String toString() {
            return "OpenNewTab(sessionId=" + this.sessionId + ", input=" + this.input + ", externalLink=" + this.externalLink + ")";
        }

        public /* synthetic */ OpenNewTab(String str, String str2, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? false : z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$k */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$k;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class k implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a */
        public static final k f24918a = new k();

        public boolean equals(Object other) {
            return this == other || (other instanceof k);
        }

        public int hashCode() {
            return 1915580622;
        }

        public String toString() {
            return "OpenOpenedTabsScreen";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$l, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$l;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "sessionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class RemoveTab implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sessionId;

        public RemoveTab(String sessionId) {
            Intrinsics3.m34267g(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RemoveTab) && Intrinsics3.m34262b(this.sessionId, ((RemoveTab) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "RemoveTab(sessionId=" + this.sessionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$m, reason: from toString */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$m;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "", "sessionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class RestoreTab implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sessionId;

        public RestoreTab(String sessionId) {
            Intrinsics3.m34267g(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestoreTab) && Intrinsics3.m34262b(this.sessionId, ((RestoreTab) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "RestoreTab(sessionId=" + this.sessionId + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.a$n */
    /* JADX INFO: compiled from: BrowserNavigationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/a$n;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class n implements BrowserNavigationStrategy {

        /* JADX INFO: renamed from: a */
        public static final n f24921a = new n();

        public boolean equals(Object other) {
            return this == other || (other instanceof n);
        }

        public int hashCode() {
            return -653960879;
        }

        public String toString() {
            return "ShowClearDataDialog";
        }
    }
}
