package p263c4;

import android.view.View;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.d, reason: use source file name */
/* JADX INFO: compiled from: MarketRedirectFallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lc4/d;", "", "a", "b", "c", "Lc4/d$a;", "Lc4/d$b;", "Lc4/d$c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface MarketRedirectFallback {

    /* JADX INFO: renamed from: c4.d$a, reason: from toString */
    /* JADX INFO: compiled from: MarketRedirectFallback.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\r\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lc4/d$a;", "Lc4/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "url", "Landroid/view/View;", "b", "Landroid/view/View;", "()Landroid/view/View;", "rootView", "Z", "()Z", "noHistory", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class CustomTab implements MarketRedirectFallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final View rootView;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean noHistory;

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
            return Intrinsics.m19854a(this.url, customTab.url) && Intrinsics.m19854a(this.rootView, customTab.rootView) && this.noHistory == customTab.noHistory;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            View view = this.rootView;
            return ((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + Boolean.hashCode(this.noHistory);
        }

        public String toString() {
            return "CustomTab(url=" + this.url + ", rootView=" + this.rootView + ", noHistory=" + this.noHistory + ")";
        }
    }

    /* JADX INFO: renamed from: c4.d$b, reason: from toString */
    /* JADX INFO: compiled from: MarketRedirectFallback.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lc4/d$b;", "Lc4/d;", "Lkotlin/Function0;", "Lm6/E;", "action", "<init>", "(LB6/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LB6/a;", "()LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Direct implements MarketRedirectFallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final InterfaceC0107a<Unit> action;

        public Direct(InterfaceC0107a<Unit> action) {
            Intrinsics.m19859f(action, "action");
            this.action = action;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0107a<Unit> m10257a() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Direct) && Intrinsics.m19854a(this.action, ((Direct) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "Direct(action=" + this.action + ")";
        }
    }

    /* JADX INFO: renamed from: c4.d$c, reason: from toString */
    /* JADX INFO: compiled from: MarketRedirectFallback.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lc4/d$c;", "Lc4/d;", "Lkotlin/Function0;", "Lm6/E;", "onFailure", "<init>", "(LB6/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LB6/a;", "()LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class WebStore implements MarketRedirectFallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final InterfaceC0107a<Unit> onFailure;

        /* JADX WARN: Multi-variable type inference failed */
        public WebStore() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC0107a<Unit> m10258a() {
            return this.onFailure;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebStore) && Intrinsics.m19854a(this.onFailure, ((WebStore) other).onFailure);
        }

        public int hashCode() {
            InterfaceC0107a<Unit> interfaceC0107a = this.onFailure;
            if (interfaceC0107a == null) {
                return 0;
            }
            return interfaceC0107a.hashCode();
        }

        public String toString() {
            return "WebStore(onFailure=" + this.onFailure + ")";
        }

        public WebStore(InterfaceC0107a<Unit> interfaceC0107a) {
            this.onFailure = interfaceC0107a;
        }

        public /* synthetic */ WebStore(InterfaceC0107a interfaceC0107a, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? null : interfaceC0107a);
        }
    }
}
