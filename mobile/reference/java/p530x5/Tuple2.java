package p530x5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.w, reason: use source file name */
/* JADX INFO: compiled from: Tuple2.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\n\u0010\tR\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\r\u0010\t¨\u0006\u000e"}, m34209d2 = {"Lx5/w;", "", "A", "B", "first", "second", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "b", "Ljava/lang/Object;", "c", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Tuple2<A, B> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final A first;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final B second;

    public Tuple2(A first, B second) {
        Intrinsics3.m34267g(first, "first");
        Intrinsics3.m34267g(second, "second");
        this.first = first;
        this.second = second;
    }

    /* JADX INFO: renamed from: a */
    public final A m39958a() {
        return this.first;
    }

    /* JADX INFO: renamed from: b */
    public final B m39959b() {
        return this.second;
    }

    /* JADX INFO: renamed from: c */
    public final A m39960c() {
        return this.first;
    }

    /* JADX INFO: renamed from: d */
    public final B m39961d() {
        return this.second;
    }
}
