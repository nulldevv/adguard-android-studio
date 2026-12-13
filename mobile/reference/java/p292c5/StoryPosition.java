package p292c5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: c5.p, reason: use source file name and from toString */
/* JADX INFO: compiled from: StoryPosition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0016\u0010\fR\u0011\u0010\u0018\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"Lc5/p;", "", "", "groupIndex", "pageIndex", "groupCount", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", DateTokenConverter.CONVERTER_KEY, "getGroupCount", "()Z", "canGoPrevious", "canGoNext", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class StoryPosition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int groupIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int pageIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int groupCount;

    public StoryPosition(int i10, int i11, int i12) {
        this.groupIndex = i10;
        this.pageIndex = i11;
        this.groupCount = i12;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m16190a() {
        return this.groupIndex < this.groupCount - 1;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m16191b() {
        return this.groupIndex > 0;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getGroupIndex() {
        return this.groupIndex;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPageIndex() {
        return this.pageIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryPosition)) {
            return false;
        }
        StoryPosition storyPosition = (StoryPosition) other;
        return this.groupIndex == storyPosition.groupIndex && this.pageIndex == storyPosition.pageIndex && this.groupCount == storyPosition.groupCount;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.groupIndex) * 31) + Integer.hashCode(this.pageIndex)) * 31) + Integer.hashCode(this.groupCount);
    }

    public String toString() {
        return "StoryPosition(groupIndex=" + this.groupIndex + ", pageIndex=" + this.pageIndex + ", groupCount=" + this.groupCount + ")";
    }
}
