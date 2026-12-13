package p539y4;

import androidx.annotation.IdRes;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: y4.k, reason: use source file name and from toString */
/* JADX INFO: compiled from: DialogViewExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, m34209d2 = {"Ly4/k;", "", "", "previewContainerId", "contentContainerId", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class LandscapePreviewIds {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int previewContainerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int contentContainerId;

    public LandscapePreviewIds(@IdRes int i10, @IdRes int i11) {
        this.previewContainerId = i10;
        this.contentContainerId = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getContentContainerId() {
        return this.contentContainerId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getPreviewContainerId() {
        return this.previewContainerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LandscapePreviewIds)) {
            return false;
        }
        LandscapePreviewIds landscapePreviewIds = (LandscapePreviewIds) other;
        return this.previewContainerId == landscapePreviewIds.previewContainerId && this.contentContainerId == landscapePreviewIds.contentContainerId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.previewContainerId) * 31) + Integer.hashCode(this.contentContainerId);
    }

    public String toString() {
        return "LandscapePreviewIds(previewContainerId=" + this.previewContainerId + ", contentContainerId=" + this.contentContainerId + ")";
    }
}
