package p060G;

import p291c4.DeserializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G.i, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEvents.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "E", "Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class FilteringLogEvents2 extends Lambda implements Function1<DeserializedJsonView, String> {

    /* JADX INFO: renamed from: e */
    public static final FilteringLogEvents2 f2307e = new FilteringLogEvents2();

    public FilteringLogEvents2() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke(DeserializedJsonView arrayView) {
        Intrinsics3.m34267g(arrayView, "arrayView");
        return arrayView.mo13967e();
    }
}
