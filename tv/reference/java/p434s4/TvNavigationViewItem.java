package p434s4;

import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: TvNavigationViewItem.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0019\u0010\u001cR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, m19802d2 = {"Ls4/f;", "", "", "title", "summary", "icon", "navDestination", "Lkotlin/Function1;", "Landroid/view/View;", "Lm6/E;", "payload", "<init>", "(ILjava/lang/Integer;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "Ljava/lang/Integer;", "getSummary", "()Ljava/lang/Integer;", "c", "e", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class TvNavigationViewItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer summary;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int icon;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer navDestination;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Function1<View, Unit> payload;

    /* JADX WARN: Multi-variable type inference failed */
    public TvNavigationViewItem(@StringRes int i9, @StringRes Integer num, @DrawableRes int i10, @IdRes Integer num2, Function1<? super View, Unit> payload) {
        Intrinsics.m19859f(payload, "payload");
        this.title = i9;
        this.summary = num;
        this.icon = i10;
        this.navDestination = num2;
        this.payload = payload;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getNavDestination() {
        return this.navDestination;
    }

    /* JADX INFO: renamed from: c */
    public final Function1<View, Unit> m23877c() {
        return this.payload;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TvNavigationViewItem)) {
            return false;
        }
        TvNavigationViewItem tvNavigationViewItem = (TvNavigationViewItem) other;
        return this.title == tvNavigationViewItem.title && Intrinsics.m19854a(this.summary, tvNavigationViewItem.summary) && this.icon == tvNavigationViewItem.icon && Intrinsics.m19854a(this.navDestination, tvNavigationViewItem.navDestination) && Intrinsics.m19854a(this.payload, tvNavigationViewItem.payload);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.title) * 31;
        Integer num = this.summary;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.icon)) * 31;
        Integer num2 = this.navDestination;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.payload.hashCode();
    }

    public String toString() {
        return "TvNavigationViewItem(title=" + this.title + ", summary=" + this.summary + ", icon=" + this.icon + ", navDestination=" + this.navDestination + ", payload=" + this.payload + ")";
    }
}
