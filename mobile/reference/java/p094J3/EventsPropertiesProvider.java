package p094J3;

import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: J3.v, reason: use source file name */
/* JADX INFO: compiled from: EventsPropertiesProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LJ3/v;", "", "LJ3/i;", "b", "()LJ3/i;", "current", "a", "(LJ3/i;)LJ3/i;", "Lkotlin/Function1;", "LJ3/j;", "Le7/E;", "callback", "c", "(Lkotlin/jvm/functions/Function1;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface EventsPropertiesProvider {
    /* JADX INFO: renamed from: a */
    EventPropertiesBundle mo6821a(EventPropertiesBundle current);

    /* JADX INFO: renamed from: b */
    EventPropertiesBundle mo6822b();

    /* JADX INFO: renamed from: c */
    void mo6823c(Function1<? super EventPropertiesRecalculationType, Unit> callback);
}
