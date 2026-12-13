package p402p2;

import java.util.Arrays;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: p2.g, reason: use source file name */
/* JADX INFO: compiled from: ChannelExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009f\u0001\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\n\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\t0\b\"\n\u0012\u0006\b\u0001\u0012\u00028\u00000\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0091\u0001\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\b\"\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006\u001c"}, m19802d2 = {"", "T", "Lp2/e;", "bus", "Lp2/O;", "executor", "", "timeMillis", "", "Lkotlin/reflect/KClass;", "eventTypes", "", "message", "", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "finishIf", "Lkotlin/Function0;", "Lm6/E;", "block", "a", "(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object;", "c", "(Lp2/e;J[Ljava/lang/Object;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;Lp2/O;)Ljava/lang/Object;", "LF2/n;", "LF2/n;", "LOG", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ChannelExtensions {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f19363a = LoggerFactory.f1319a.m1581a("ChannelExtensions");

    /* JADX INFO: renamed from: a */
    public static final <T> T m23033a(Bus bus, WorkExecutor executor, long j9, KClass<? extends T>[] eventTypes, String str, boolean z9, boolean z10, Function1<? super T, Boolean> function1, InterfaceC0107a<Unit> interfaceC0107a) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(executor, "executor");
        Intrinsics.m19859f(eventTypes, "eventTypes");
        return (T) m23035c(bus, j9, Arrays.copyOf(eventTypes, eventTypes.length), str, z9, z10, function1, interfaceC0107a, executor);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0033  */
    /* JADX INFO: renamed from: c */
    public static final <T> T m23035c(Bus bus, long j9, Object[] eventTypes, String str, boolean z9, boolean z10, Function1<? super T, Boolean> function1, InterfaceC0107a<Unit> interfaceC0107a, WorkExecutor executor) {
        String str2;
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(eventTypes, "eventTypes");
        Intrinsics.m19859f(executor, "executor");
        if (j9 < 1) {
            return null;
        }
        if (str != null) {
            str2 = ": " + str;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        String str3 = "The 'receive' channel related function is starting" + str2;
        Logger2 logger2 = f19363a;
        if (z10) {
            logger2.debug(str3);
        } else {
            logger2.info(str3);
        }
        try {
            return (T) new ChannelReceiver(bus, executor).m23039c(j9, eventTypes, z9, z10, function1, interfaceC0107a);
        } catch (Throwable th) {
            f19363a.error("The error occurred while receiving events through ChannelReceiver", th);
            return null;
        }
    }
}
