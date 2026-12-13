package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p376m6.Unit;
import p432s2.Subscription2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: p2.e, reason: use source file name */
/* JADX INFO: compiled from: Bus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J)\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007JS\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\fH&¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\b\b\u0002\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0001H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m19802d2 = {"Lp2/e;", "", "T", "dataType", "data", "Lm6/E;", "b", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "receiveOnUi", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "block", "Ls2/a;", "c", "(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;", "subscription", "a", "(Ls2/a;Z)V", "", "subscriptions", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;Z)V", "e", "(Ljava/lang/Object;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Bus {

    /* JADX INFO: renamed from: p2.e$a */
    /* JADX INFO: compiled from: Bus.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m23024a(Bus bus, Subscription2 subscription2, boolean z9, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribe");
            }
            if ((i9 & 2) != 0) {
                z9 = true;
            }
            bus.mo23019a(subscription2, z9);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m23025b(Bus bus, List list, boolean z9, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribeAndClear");
            }
            if ((i9 & 2) != 0) {
                z9 = true;
            }
            bus.mo23022d(list, z9);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo23019a(Subscription2 subscription, boolean useDebugLog);

    /* JADX INFO: renamed from: b */
    <T> void mo23020b(Object dataType, T data);

    /* JADX INFO: renamed from: c */
    <T> Subscription2 mo23021c(Object dataType, boolean receiveOnUi, boolean receiveLastEvent, boolean useDebugLog, Function1<? super T, Unit> block);

    /* JADX INFO: renamed from: d */
    void mo23022d(List<Subscription2> subscriptions, boolean useDebugLog);

    /* JADX INFO: renamed from: e */
    void mo23023e(Object dataType);
}
