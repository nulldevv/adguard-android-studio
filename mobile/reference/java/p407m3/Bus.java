package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p323e7.Unit;
import p440p3.Subscription2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: m3.e, reason: use source file name */
/* JADX INFO: compiled from: Bus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J)\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007JS\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\fH&¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\b\b\u0002\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0001H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lm3/e;", "", "T", "dataType", "data", "Le7/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "receiveOnUi", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "block", "Lp3/a;", "b", "(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;", "subscription", "e", "(Lp3/a;Z)V", "", "subscriptions", "c", "(Ljava/util/List;Z)V", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Bus {

    /* JADX INFO: renamed from: m3.e$a */
    /* JADX INFO: compiled from: Bus.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Subscription2 m35006a(Bus bus, Object obj, boolean z9, boolean z10, boolean z11, Function1 function1, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribe");
            }
            boolean z12 = (i10 & 2) != 0 ? false : z9;
            boolean z13 = (i10 & 4) != 0 ? false : z10;
            if ((i10 & 8) != 0) {
                z11 = true;
            }
            return bus.mo35002b(obj, z12, z13, z11, function1);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m35007b(Bus bus, Subscription2 subscription2, boolean z9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribe");
            }
            if ((i10 & 2) != 0) {
                z9 = true;
            }
            bus.mo35005e(subscription2, z9);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m35008c(Bus bus, List list, boolean z9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribeAndClear");
            }
            if ((i10 & 2) != 0) {
                z9 = true;
            }
            bus.mo35003c(list, z9);
        }
    }

    /* JADX INFO: renamed from: a */
    <T> void mo35001a(Object dataType, T data);

    /* JADX INFO: renamed from: b */
    <T> Subscription2 mo35002b(Object dataType, boolean receiveOnUi, boolean receiveLastEvent, boolean useDebugLog, Function1<? super T, Unit> block);

    /* JADX INFO: renamed from: c */
    void mo35003c(List<Subscription2> subscriptions, boolean useDebugLog);

    /* JADX INFO: renamed from: d */
    void mo35004d(Object dataType);

    /* JADX INFO: renamed from: e */
    void mo35005e(Subscription2 subscription, boolean useDebugLog);
}
