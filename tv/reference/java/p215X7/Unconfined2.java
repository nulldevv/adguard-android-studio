package p215X7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: X7.N0, reason: use source file name */
/* JADX INFO: compiled from: Unconfined.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, m19802d2 = {"LX7/N0;", "Lr6/a;", "<init>", "()V", "", "e", "Z", "dispatcherWasUnconfined", IntegerTokenConverter.CONVERTER_KEY, "a", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Unconfined2 extends CoroutineContextImpl {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean dispatcherWasUnconfined;

    /* JADX INFO: renamed from: X7.N0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Unconfined.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"LX7/N0$a;", "Lr6/g$c;", "LX7/N0;", "<init>", "()V", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class Companion implements CoroutineContext4.c<Unconfined2> {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Unconfined2() {
        super(INSTANCE);
    }
}
