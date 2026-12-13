package p434s4;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.e, reason: use source file name and from toString */
/* JADX INFO: compiled from: TvNavigationTopViewItem.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m19802d2 = {"Ls4/e;", "", "", "title", "summary", "", NotificationCompat.CATEGORY_EMAIL, "icon", "Lkotlin/Function0;", "Lm6/E;", "payload", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;ILB6/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "Ljava/lang/String;", "e", "LB6/a;", "getPayload", "()LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class TvNavigationTopViewItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer summary;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String email;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int icon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final InterfaceC0107a<Unit> payload;

    public TvNavigationTopViewItem(@StringRes int i9, @StringRes Integer num, String str, @DrawableRes int i10, InterfaceC0107a<Unit> payload) {
        Intrinsics.m19859f(payload, "payload");
        this.title = i9;
        this.summary = num;
        this.email = str;
        this.icon = i10;
        this.payload = payload;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TvNavigationTopViewItem)) {
            return false;
        }
        TvNavigationTopViewItem tvNavigationTopViewItem = (TvNavigationTopViewItem) other;
        return this.title == tvNavigationTopViewItem.title && Intrinsics.m19854a(this.summary, tvNavigationTopViewItem.summary) && Intrinsics.m19854a(this.email, tvNavigationTopViewItem.email) && this.icon == tvNavigationTopViewItem.icon && Intrinsics.m19854a(this.payload, tvNavigationTopViewItem.payload);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.title) * 31;
        Integer num = this.summary;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.email;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.icon)) * 31) + this.payload.hashCode();
    }

    public String toString() {
        return "TvNavigationTopViewItem(title=" + this.title + ", summary=" + this.summary + ", email=" + this.email + ", icon=" + this.icon + ", payload=" + this.payload + ")";
    }
}
