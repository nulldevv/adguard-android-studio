package p159P8;

import ch.qos.logback.core.CoreConstants;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.E, reason: use source file name */
/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m34209d2 = {"LP8/E;", "Lj7/g$b;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "exception", "Le7/E;", "R", "(Lj7/g;Ljava/lang/Throwable;)V", "c", "a", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface CoroutineExceptionHandler extends CoroutineContext4.b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f8467e;

    /* JADX INFO: renamed from: P8.E$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"LP8/E$a;", "Lj7/g$c;", "LP8/E;", "<init>", "()V", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class Companion implements CoroutineContext4.c<CoroutineExceptionHandler> {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ Companion f8467e = new Companion();
    }

    /* JADX INFO: renamed from: R */
    void mo9835R(CoroutineContext4 context, Throwable exception);
}
