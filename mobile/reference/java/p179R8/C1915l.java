package p179R8;

import java.util.concurrent.CancellationException;
import p159P8.C1741c0;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: R8.l */
/* JADX INFO: compiled from: Channels.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LR8/t;", "", "cause", "Le7/E;", "a", "(LR8/t;Ljava/lang/Throwable;)V", "", "DEFAULT_CLOSE_MESSAGE", "Ljava/lang/String;", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/channels/ChannelsKt")
public final /* synthetic */ class C1915l {
    /* JADX INFO: renamed from: a */
    public static final void m10534a(Channel7<?> channel7, Throwable th) {
        CancellationException cancellationExceptionM9944a = null;
        if (th != null) {
            cancellationExceptionM9944a = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionM9944a == null) {
                cancellationExceptionM9944a = C1741c0.m9944a("Channel was consumed, consumer had failed", th);
            }
        }
        channel7.mo10436i(cancellationExceptionM9944a);
    }
}
