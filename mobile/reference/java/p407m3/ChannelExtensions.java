package p407m3;

import java.util.Arrays;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: m3.h, reason: use source file name */
/* JADX INFO: compiled from: ChannelExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009f\u0001\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\n\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\t0\b\"\n\u0012\u0006\b\u0001\u0012\u00028\u00000\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0091\u0001\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\b\"\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"", "T", "Lm3/e;", "bus", "Lm3/P;", "executor", "", "timeMillis", "", "Lkotlin/reflect/KClass;", "eventTypes", "", "message", "", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "finishIf", "Lkotlin/Function0;", "Le7/E;", "block", "a", "(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;)Ljava/lang/Object;", "c", "(Lm3/e;J[Ljava/lang/Object;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;Lm3/P;)Ljava/lang/Object;", "LC3/n;", "LC3/n;", "LOG", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ChannelExtensions {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f37298a = LoggerFactory.f756a.m1214a("ChannelExtensions");

    /* JADX INFO: renamed from: a */
    public static final <T> T m35016a(Bus bus, WorkExecutor executor, long j10, KClass<? extends T>[] eventTypes, String str, boolean z9, boolean z10, Function1<? super T, Boolean> function1, InterfaceC10177a<Unit> interfaceC10177a) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(executor, "executor");
        Intrinsics3.m34267g(eventTypes, "eventTypes");
        return (T) m35018c(bus, j10, Arrays.copyOf(eventTypes, eventTypes.length), str, z9, z10, function1, interfaceC10177a, executor);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0033  */
    /* JADX INFO: renamed from: c */
    public static final <T> T m35018c(Bus bus, long j10, Object[] eventTypes, String str, boolean z9, boolean z10, Function1<? super T, Boolean> function1, InterfaceC10177a<Unit> interfaceC10177a, WorkExecutor executor) {
        String str2;
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventTypes, "eventTypes");
        Intrinsics3.m34267g(executor, "executor");
        if (j10 < 1) {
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
        Logger2 logger2 = f37298a;
        if (z10) {
            logger2.debug(str3);
        } else {
            logger2.info(str3);
        }
        try {
            return (T) new ChannelReceiver(bus, executor).m35022c(j10, eventTypes, z9, z10, function1, interfaceC10177a);
        } catch (Throwable th) {
            f37298a.error("The error occurred while receiving events through ChannelReceiver", th);
            return null;
        }
    }
}
