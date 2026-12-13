package p036E;

import p303f3.DeserializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E.i, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEvents.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "E", "Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class FilteringLogEvents2 extends Lambda implements Function1<DeserializedJsonView, String> {

    /* JADX INFO: renamed from: e */
    public static final FilteringLogEvents2 f812e = new FilteringLogEvents2();

    public FilteringLogEvents2() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke(DeserializedJsonView arrayView) {
        Intrinsics.m19859f(arrayView, "arrayView");
        return arrayView.mo10211e();
    }
}
