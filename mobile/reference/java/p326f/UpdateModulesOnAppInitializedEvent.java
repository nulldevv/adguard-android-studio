package p326f;

import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: UpdateModulesOnAppInitializedEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lf/a;", "", "", "", "moduleIds", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class UpdateModulesOnAppInitializedEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<String> moduleIds;

    public UpdateModulesOnAppInitializedEvent(List<String> moduleIds) {
        Intrinsics3.m34267g(moduleIds, "moduleIds");
        this.moduleIds = moduleIds;
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m27785a() {
        return this.moduleIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdateModulesOnAppInitializedEvent) && Intrinsics3.m34262b(this.moduleIds, ((UpdateModulesOnAppInitializedEvent) other).moduleIds);
    }

    public int hashCode() {
        return this.moduleIds.hashCode();
    }

    public String toString() {
        return "UpdateModulesOnAppInitializedEvent(moduleIds=" + this.moduleIds + ")";
    }
}
