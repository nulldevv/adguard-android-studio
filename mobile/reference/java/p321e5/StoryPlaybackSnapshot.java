package p321e5;

import com.adguard.mobile.multikit.common.p300ui.stories.StoryPlaybackState;
import p292c5.StoryPosition;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e5.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: StoryPlaybackSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Le5/c;", "", "Lc5/p;", "position", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "state", "<init>", "(Lc5/p;Lcom/adguard/mobile/multikit/common/ui/stories/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lc5/p;", "()Lc5/p;", "b", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "()Lcom/adguard/mobile/multikit/common/ui/stories/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class StoryPlaybackSnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final StoryPosition position;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final StoryPlaybackState state;

    public StoryPlaybackSnapshot(StoryPosition storyPosition, StoryPlaybackState state) {
        Intrinsics3.m34267g(state, "state");
        this.position = storyPosition;
        this.state = state;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final StoryPosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StoryPlaybackState getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryPlaybackSnapshot)) {
            return false;
        }
        StoryPlaybackSnapshot storyPlaybackSnapshot = (StoryPlaybackSnapshot) other;
        return Intrinsics3.m34262b(this.position, storyPlaybackSnapshot.position) && Intrinsics3.m34262b(this.state, storyPlaybackSnapshot.state);
    }

    public int hashCode() {
        StoryPosition storyPosition = this.position;
        return ((storyPosition == null ? 0 : storyPosition.hashCode()) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "StoryPlaybackSnapshot(position=" + this.position + ", state=" + this.state + ")";
    }
}
