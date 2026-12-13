package androidx.p516lifecycle;

import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.lifecycle.Transformations$switchMap$2$onChanged$1, reason: use source file name */
/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"X", "Y", "kotlin.jvm.PlatformType", "y", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
public final class Transformations4 extends Lambda implements Function1 {
    final /* synthetic */ MediatorLiveData $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transformations4(MediatorLiveData mediatorLiveData) {
        super(1);
        this.$result = mediatorLiveData;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m26433invoke(obj);
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m26433invoke(Object obj) {
        this.$result.setValue(obj);
    }
}
