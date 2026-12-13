package p343g5;

import android.view.View;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g5.d, reason: use source file name */
/* JADX INFO: compiled from: MarketRedirectFallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lg5/d;", "", "a", "b", "c", "Lg5/d$a;", "Lg5/d$b;", "Lg5/d$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface MarketRedirectFallback {

    /* JADX INFO: renamed from: g5.d$b, reason: from toString */
    /* JADX INFO: compiled from: MarketRedirectFallback.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lg5/d$b;", "Lg5/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function0;", "Le7/E;", "a", "Lt7/a;", "()Lt7/a;", "action", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Direct implements MarketRedirectFallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final InterfaceC10177a<Unit> action;

        /* JADX INFO: renamed from: a */
        public final InterfaceC10177a<Unit> m29017a() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Direct) && Intrinsics3.m34262b(this.action, ((Direct) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "Direct(action=" + this.action + ")";
        }
    }

    /* JADX INFO: renamed from: g5.d$c, reason: from toString */
    /* JADX INFO: compiled from: MarketRedirectFallback.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lg5/d$c;", "Lg5/d;", "Lkotlin/Function0;", "Le7/E;", "onFailure", "<init>", "(Lt7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lt7/a;", "()Lt7/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class WebStore implements MarketRedirectFallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final InterfaceC10177a<Unit> onFailure;

        /* JADX WARN: Multi-variable type inference failed */
        public WebStore() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC10177a<Unit> m29018a() {
            return this.onFailure;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebStore) && Intrinsics3.m34262b(this.onFailure, ((WebStore) other).onFailure);
        }

        public int hashCode() {
            InterfaceC10177a<Unit> interfaceC10177a = this.onFailure;
            if (interfaceC10177a == null) {
                return 0;
            }
            return interfaceC10177a.hashCode();
        }

        public String toString() {
            return "WebStore(onFailure=" + this.onFailure + ")";
        }

        public WebStore(InterfaceC10177a<Unit> interfaceC10177a) {
            this.onFailure = interfaceC10177a;
        }

        public /* synthetic */ WebStore(InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : interfaceC10177a);
        }
    }

    /* JADX INFO: renamed from: g5.d$a, reason: from toString */
    /* JADX INFO: compiled from: MarketRedirectFallback.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lg5/d$a;", "Lg5/d;", "", "url", "Landroid/view/View;", "rootView", "", "noHistory", "<init>", "(Ljava/lang/String;Landroid/view/View;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Landroid/view/View;", "()Landroid/view/View;", "Z", "()Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class CustomTab implements MarketRedirectFallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final View rootView;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean noHistory;

        public CustomTab(String url, View view, boolean z9) {
            Intrinsics3.m34267g(url, "url");
            this.url = url;
            this.rootView = view;
            this.noHistory = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getNoHistory() {
            return this.noHistory;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final View getRootView() {
            return this.rootView;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomTab)) {
                return false;
            }
            CustomTab customTab = (CustomTab) other;
            return Intrinsics3.m34262b(this.url, customTab.url) && Intrinsics3.m34262b(this.rootView, customTab.rootView) && this.noHistory == customTab.noHistory;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            View view = this.rootView;
            return ((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + Boolean.hashCode(this.noHistory);
        }

        public String toString() {
            return "CustomTab(url=" + this.url + ", rootView=" + this.rootView + ", noHistory=" + this.noHistory + ")";
        }

        public /* synthetic */ CustomTab(String str, View view, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : view, (i10 & 4) != 0 ? false : z9);
        }
    }
}
