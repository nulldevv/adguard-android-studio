package p321e5;

import android.os.Bundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e5.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: StoryPageDescriptor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Le5/b;", "", "", "pageKey", "Landroid/os/Bundle;", "arguments", "<init>", "(Ljava/lang/String;Landroid/os/Bundle;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class StoryPageDescriptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String pageKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Bundle arguments;

    public StoryPageDescriptor(String pageKey, Bundle bundle) {
        Intrinsics3.m34267g(pageKey, "pageKey");
        this.pageKey = pageKey;
        this.arguments = bundle;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bundle getArguments() {
        return this.arguments;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPageKey() {
        return this.pageKey;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryPageDescriptor)) {
            return false;
        }
        StoryPageDescriptor storyPageDescriptor = (StoryPageDescriptor) other;
        return Intrinsics3.m34262b(this.pageKey, storyPageDescriptor.pageKey) && Intrinsics3.m34262b(this.arguments, storyPageDescriptor.arguments);
    }

    public int hashCode() {
        int iHashCode = this.pageKey.hashCode() * 31;
        Bundle bundle = this.arguments;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public String toString() {
        return "StoryPageDescriptor(pageKey=" + this.pageKey + ", arguments=" + this.arguments + ")";
    }
}
