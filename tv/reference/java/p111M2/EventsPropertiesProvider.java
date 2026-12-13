package p111M2;

import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: M2.u, reason: use source file name */
/* JADX INFO: compiled from: EventsPropertiesProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LM2/u;", "", "LM2/h;", "a", "()LM2/h;", "current", "b", "(LM2/h;)LM2/h;", "Lkotlin/Function1;", "LM2/i;", "Lm6/E;", "callback", "c", "(Lkotlin/jvm/functions/Function1;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface EventsPropertiesProvider {
    /* JADX INFO: renamed from: a */
    EventPropertiesBundle mo4069a();

    /* JADX INFO: renamed from: b */
    EventPropertiesBundle mo4070b(EventPropertiesBundle current);

    /* JADX INFO: renamed from: c */
    void mo4071c(Function1<? super EventPropertiesRecalculationType, Unit> callback);
}
