package p124M3;

import java.util.List;
import p323e7.Tuples;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: M3.b, reason: use source file name */
/* JADX INFO: compiled from: UpdatableModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\r\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LM3/b;", "", "", "Lkotlin/Function0;", "Le7/n;", "LM3/d;", "", "z", "()Ljava/util/List;", "Lkotlin/Function1;", "Le7/E;", "stateListener", "finish", "D", "(Lkotlin/jvm/functions/Function1;Lt7/a;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface UpdatableModule {
    /* JADX INFO: renamed from: D */
    void mo7843D(Function1<? super UpdateState, Unit> stateListener, InterfaceC10177a<Unit> finish);

    /* JADX INFO: renamed from: z */
    List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> mo1070z();
}
