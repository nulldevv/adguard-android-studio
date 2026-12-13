package p138P2;

import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Tuples;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P2.b, reason: use source file name */
/* JADX INFO: compiled from: UpdatableModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\r\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LP2/b;", "", "", "Lkotlin/Function0;", "Lm6/n;", "LP2/d;", "", "O0", "()Ljava/util/List;", "Lkotlin/Function1;", "Lm6/E;", "stateListener", "finish", "z0", "(Lkotlin/jvm/functions/Function1;LB6/a;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface UpdatableModule {
    /* JADX INFO: renamed from: O0 */
    List<InterfaceC0107a<Tuples<UpdateState, Boolean>>> mo43O0();

    /* JADX INFO: renamed from: z0 */
    void mo5070z0(Function1<? super UpdateState, Unit> stateListener, InterfaceC0107a<Unit> finish);
}
