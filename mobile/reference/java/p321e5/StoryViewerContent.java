package p321e5;

import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e5.e, reason: use source file name and from toString */
/* JADX INFO: compiled from: StoryViewerContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, m34209d2 = {"Le5/e;", "", "", "Le5/a;", "groups", "", "initialGroupIndex", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class StoryViewerContent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<StoryGroupDescriptor> groups;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int initialGroupIndex;

    public StoryViewerContent(List<StoryGroupDescriptor> groups, int i10) {
        Intrinsics3.m34267g(groups, "groups");
        this.groups = groups;
        this.initialGroupIndex = i10;
    }

    /* JADX INFO: renamed from: a */
    public final List<StoryGroupDescriptor> m27624a() {
        return this.groups;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getInitialGroupIndex() {
        return this.initialGroupIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryViewerContent)) {
            return false;
        }
        StoryViewerContent storyViewerContent = (StoryViewerContent) other;
        return Intrinsics3.m34262b(this.groups, storyViewerContent.groups) && this.initialGroupIndex == storyViewerContent.initialGroupIndex;
    }

    public int hashCode() {
        return (this.groups.hashCode() * 31) + Integer.hashCode(this.initialGroupIndex);
    }

    public String toString() {
        return "StoryViewerContent(groups=" + this.groups + ", initialGroupIndex=" + this.initialGroupIndex + ")";
    }
}
