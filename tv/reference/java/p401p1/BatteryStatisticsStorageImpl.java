package p401p1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p379n.BatteryUsageStatHistoryItem;
import p386n6.Collections5;
import p386n6._Collections;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p1.b, reason: use source file name */
/* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m19802d2 = {"Lp1/b;", "Lp1/a;", "Lo3/a;", "fsAdapter", "<init>", "(Lo3/a;)V", "", "rotateAfterHours", "Ln/b;", "statistics", "Lm6/E;", "a", "(ILn/b;)V", "b", "()V", "Lkotlin/Function1;", "transform", "", "e", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lo3/a;", "", "Ljava/lang/String;", "usageHistoryFileName", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "c", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "rwLock", "Lo3/c;", DateTokenConverter.CONVERTER_KEY, "Lm6/g;", "f", "()Lo3/c;", "usageHistoryFileUrl", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BatteryStatisticsStorageImpl implements BatteryStatisticsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String usageHistoryFileName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ReentrantReadWriteLock rwLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy5 usageHistoryFileUrl;

    /* JADX INFO: renamed from: p1.b$b */
    /* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ln/b;", "it", "", "a", "(Ln/b;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<BatteryUsageStatHistoryItem, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final b f19266e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(BatteryUsageStatHistoryItem it) {
            Intrinsics.m19859f(it, "it");
            return it.toString();
        }
    }

    /* JADX INFO: renamed from: p1.b$c */
    /* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ln/b;", "a", "(Ln/b;)Ln/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<BatteryUsageStatHistoryItem, BatteryUsageStatHistoryItem> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f19267e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j9) {
            super(1);
            this.f19267e = j9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BatteryUsageStatHistoryItem invoke(BatteryUsageStatHistoryItem getHistory) {
            Intrinsics.m19859f(getHistory, "$this$getHistory");
            if (getHistory.getTimestamp() < this.f19267e) {
                return null;
            }
            return getHistory;
        }
    }

    /* JADX INFO: renamed from: p1.b$d */
    /* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/c;", "a", "()Lo3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<InterfaceC6792c> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6792c invoke() {
            return BatteryStatisticsStorageImpl.this.fsAdapter.mo18807b().mo22546b(BatteryStatisticsStorageImpl.this.usageHistoryFileName);
        }
    }

    public BatteryStatisticsStorageImpl(InterfaceC6790a fsAdapter) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
        this.usageHistoryFileName = "battery.dat";
        this.rwLock = new ReentrantReadWriteLock();
        this.usageHistoryFileUrl = LazyJVM.m21605a(new d());
    }

    @Override // p401p1.BatteryStatisticsStorage
    /* JADX INFO: renamed from: a */
    public void mo22899a(int rotateAfterHours, BatteryUsageStatHistoryItem statistics) {
        Intrinsics.m19859f(statistics, "statistics");
        ReentrantReadWriteLock reentrantReadWriteLock = this.rwLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i9 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i10 = 0; i10 < readHoldCount; i10++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            List<BatteryUsageStatHistoryItem> listM22903e = m22903e(new c(System.currentTimeMillis() - ((long) (rotateAfterHours * 3600000))));
            if (listM22903e == null) {
                listM22903e = Collections5.m22325m();
            }
            List listM21906b1 = _Collections.m21906b1(listM22903e);
            listM21906b1.add(statistics);
            this.fsAdapter.mo18827l(m22904f(), _Collections.m21932v0(listM21906b1, "\n", null, null, 0, null, b.f19266e, 30, null));
        } finally {
            while (i9 < readHoldCount) {
                lock.lock();
                i9++;
            }
            writeLock.unlock();
        }
    }

    @Override // p401p1.BatteryStatisticsStorage
    /* JADX INFO: renamed from: b */
    public void mo22900b() {
        this.fsAdapter.mo18827l(m22904f(), "");
    }

    /* JADX INFO: renamed from: e */
    public final List<BatteryUsageStatHistoryItem> m22903e(Function1<? super BatteryUsageStatHistoryItem, BatteryUsageStatHistoryItem> transform) {
        List<String> listMo18831p = this.fsAdapter.mo18831p(m22904f());
        if (listMo18831p == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo18831p.iterator();
        while (it.hasNext()) {
            BatteryUsageStatHistoryItem batteryUsageStatHistoryItemM21757a = BatteryUsageStatHistoryItem.INSTANCE.m21757a((String) it.next());
            BatteryUsageStatHistoryItem batteryUsageStatHistoryItemInvoke = batteryUsageStatHistoryItemM21757a != null ? transform.invoke(batteryUsageStatHistoryItemM21757a) : null;
            if (batteryUsageStatHistoryItemInvoke != null) {
                arrayList.add(batteryUsageStatHistoryItemInvoke);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC6792c m22904f() {
        return (InterfaceC6792c) this.usageHistoryFileUrl.getValue();
    }
}
