package p444t4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.v, reason: use source file name */
/* JADX INFO: compiled from: Tuple2.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\n\u0010\tR\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\r\u0010\t¨\u0006\u000e"}, m19802d2 = {"Lt4/v;", "", "A", "B", "first", "second", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "b", "Ljava/lang/Object;", "c", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Tuple2<A, B> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final A first;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final B second;

    public Tuple2(A first, B second) {
        Intrinsics.m19859f(first, "first");
        Intrinsics.m19859f(second, "second");
        this.first = first;
        this.second = second;
    }

    /* JADX INFO: renamed from: a */
    public final A m24763a() {
        return this.first;
    }

    /* JADX INFO: renamed from: b */
    public final B m24764b() {
        return this.second;
    }

    /* JADX INFO: renamed from: c */
    public final A m24765c() {
        return this.first;
    }

    /* JADX INFO: renamed from: d */
    public final B m24766d() {
        return this.second;
    }
}
