package p253b4;

import p229Z3.StoryPlaybackState;
import p229Z3.StoryPosition;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b4.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: StoryPlaybackSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lb4/a;", "", "LZ3/l;", "position", "LZ3/k;", "state", "<init>", "(LZ3/l;LZ3/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LZ3/k;", "getState", "()LZ3/k;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class StoryPlaybackSnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final StoryPlaybackState state;

    public StoryPlaybackSnapshot(StoryPosition storyPosition, StoryPlaybackState state) {
        Intrinsics.m19859f(state, "state");
        this.state = state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryPlaybackSnapshot)) {
            return false;
        }
        StoryPlaybackSnapshot storyPlaybackSnapshot = (StoryPlaybackSnapshot) other;
        storyPlaybackSnapshot.getClass();
        return Intrinsics.m19854a(null, null) && Intrinsics.m19854a(this.state, storyPlaybackSnapshot.state);
    }

    public int hashCode() {
        return this.state.hashCode();
    }

    public String toString() {
        return "StoryPlaybackSnapshot(position=" + ((Object) null) + ", state=" + this.state + ")";
    }
}
