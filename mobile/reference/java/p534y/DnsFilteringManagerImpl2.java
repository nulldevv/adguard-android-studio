package p534y;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CountDownLatch;
import p026C5.Holder;
import p323e7.Tuples;
import p323e7.Tuples3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: y.i, reason: use source file name */
/* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\nB\u001f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0018"}, m34209d2 = {"Ly/i;", "", "", "size", "LC5/a;", "", "resultHolder", "<init>", "(ILC5/a;)V", "Le7/E;", "a", "()V", "result", "b", "(Z)V", "I", "LC5/a;", "Ljava/util/concurrent/CountDownLatch;", "c", "Ljava/util/concurrent/CountDownLatch;", "latch", DateTokenConverter.CONVERTER_KEY, "count", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: y.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Ly/i$a;", "", "<init>", "()V", "", "size", "Le7/n;", "Ly/i;", "LC5/a;", "", "a", "(I)Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Tuples<DnsFilteringManagerImpl2, Holder<Boolean>> m40275a(int size) {
            Holder holder = new Holder(Boolean.TRUE);
            return Tuples3.m27680a(new DnsFilteringManagerImpl2(size, holder, null), holder);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ DnsFilteringManagerImpl2(int i10, Holder holder, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, holder);
    }

    /* JADX INFO: renamed from: a */
    public final void m40273a() throws InterruptedException {
        this.latch.await();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m40274b(boolean result) {
        if (this.resultHolder.m1361a().booleanValue()) {
            this.count++;
            this.resultHolder.m1362b(Boolean.valueOf(result));
            if (this.count == this.size || !result) {
                this.latch.countDown();
            }
        }
    }

    public DnsFilteringManagerImpl2(int i10, Holder<Boolean> holder) {
        this.size = i10;
        this.resultHolder = holder;
        this.latch = new CountDownLatch(1);
    }
}
