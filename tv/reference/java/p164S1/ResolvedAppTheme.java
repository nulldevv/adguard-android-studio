package p164S1;

import androidx.annotation.StyleRes;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: ResolvedAppTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LS1/b;", "", "", "themeId", "dynamicColorOverlayId", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class ResolvedAppTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int themeId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer dynamicColorOverlayId;

    public ResolvedAppTheme(@StyleRes int i9, @StyleRes Integer num) {
        this.themeId = i9;
        this.dynamicColorOverlayId = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getDynamicColorOverlayId() {
        return this.dynamicColorOverlayId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getThemeId() {
        return this.themeId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedAppTheme)) {
            return false;
        }
        ResolvedAppTheme resolvedAppTheme = (ResolvedAppTheme) other;
        return this.themeId == resolvedAppTheme.themeId && Intrinsics.m19854a(this.dynamicColorOverlayId, resolvedAppTheme.dynamicColorOverlayId);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.themeId) * 31;
        Integer num = this.dynamicColorOverlayId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ResolvedAppTheme(themeId=" + this.themeId + ", dynamicColorOverlayId=" + this.dynamicColorOverlayId + ")";
    }

    public /* synthetic */ ResolvedAppTheme(int i9, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, (i10 & 2) != 0 ? null : num);
    }
}
