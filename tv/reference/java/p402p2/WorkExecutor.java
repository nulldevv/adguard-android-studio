package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: p2.O, reason: use source file name */
/* JADX INFO: compiled from: WorkExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lp2/O;", "", "Lkotlin/Function0;", "Lm6/E;", "block", "a", "(LB6/a;)V", "", "delayMillis", "Lp2/G;", DateTokenConverter.CONVERTER_KEY, "(JLB6/a;)Lp2/G;", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface WorkExecutor {
    /* JADX INFO: renamed from: a */
    void mo22949a(InterfaceC0107a<Unit> block);

    /* JADX INFO: renamed from: d */
    ScheduledWork mo22950d(long delayMillis, InterfaceC0107a<Unit> block);
}
