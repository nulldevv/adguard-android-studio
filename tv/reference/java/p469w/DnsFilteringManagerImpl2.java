package p469w;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CountDownLatch;
import p376m6.Tuples;
import p376m6.Tuples3;
import p494y4.Holder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: w.e, reason: use source file name */
/* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0018"}, m19802d2 = {"Lw/e;", "", "", "size", "Ly4/a;", "", "resultHolder", "<init>", "(ILy4/a;)V", "Lm6/E;", "a", "()V", "result", "b", "(Z)V", "I", "Ly4/a;", "Ljava/util/concurrent/CountDownLatch;", "c", "Ljava/util/concurrent/CountDownLatch;", "latch", DateTokenConverter.CONVERTER_KEY, "count", "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsFilteringManagerImpl2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Holder<Boolean> resultHolder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CountDownLatch latch;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int count;

    /* JADX INFO: renamed from: w.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lw/e$a;", "", "<init>", "()V", "", "size", "Lm6/n;", "Lw/e;", "Ly4/a;", "", "a", "(I)Lm6/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Tuples<DnsFilteringManagerImpl2, Holder<Boolean>> m25620a(int size) {
            Holder holder = new Holder(Boolean.TRUE);
            return Tuples3.m21624a(new DnsFilteringManagerImpl2(size, holder, null), holder);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ DnsFilteringManagerImpl2(int i9, Holder holder, DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, holder);
    }

    /* JADX INFO: renamed from: a */
    public final void m25618a() throws InterruptedException {
        this.latch.await();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m25619b(boolean result) {
        if (this.resultHolder.m26194a().booleanValue()) {
            this.count++;
            this.resultHolder.m26195b(Boolean.valueOf(result));
            if (this.count == this.size || !result) {
                this.latch.countDown();
            }
        }
    }

    public DnsFilteringManagerImpl2(int i9, Holder<Boolean> holder) {
        this.size = i9;
        this.resultHolder = holder;
        this.latch = new CountDownLatch(1);
    }
}
