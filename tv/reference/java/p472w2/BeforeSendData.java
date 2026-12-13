package p472w2;

import java.util.Map;
import p386n6.Maps2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w2.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: BeforeSendData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lw2/a;", "", "", "", "tags", "extras", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class BeforeSendData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Map<String, String> tags;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Map<String, String> extras;

    /* JADX WARN: Multi-variable type inference failed */
    public BeforeSendData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m25622a() {
        return this.extras;
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, String> m25623b() {
        return this.tags;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeforeSendData)) {
            return false;
        }
        BeforeSendData beforeSendData = (BeforeSendData) other;
        return Intrinsics.m19854a(this.tags, beforeSendData.tags) && Intrinsics.m19854a(this.extras, beforeSendData.extras);
    }

    public int hashCode() {
        return (this.tags.hashCode() * 31) + this.extras.hashCode();
    }

    public String toString() {
        return "BeforeSendData(tags=" + this.tags + ", extras=" + this.extras + ")";
    }

    public BeforeSendData(Map<String, String> tags, Map<String, String> extras) {
        Intrinsics.m19859f(tags, "tags");
        Intrinsics.m19859f(extras, "extras");
        this.tags = tags;
        this.extras = extras;
    }

    public /* synthetic */ BeforeSendData(Map map, Map map2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Maps2.m21986h() : map, (i9 & 2) != 0 ? Maps2.m21986h() : map2);
    }
}
