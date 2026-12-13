package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m3.P, reason: use source file name */
/* JADX INFO: compiled from: WorkExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lm3/P;", "", "Lkotlin/Function0;", "Le7/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "", "delayMillis", "Lm3/H;", "a", "(JLt7/a;)Lm3/H;", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface WorkExecutor {
    /* JADX INFO: renamed from: a */
    ScheduledWork mo34930a(long delayMillis, InterfaceC10177a<Unit> block);

    /* JADX INFO: renamed from: d */
    void mo34931d(InterfaceC10177a<Unit> block);
}
