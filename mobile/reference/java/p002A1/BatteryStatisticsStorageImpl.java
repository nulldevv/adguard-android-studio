package p002A1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7._Collections;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p436p.BatteryUsageStatHistoryItem;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A1.b, reason: use source file name */
/* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00112\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\"¨\u0006$"}, m34209d2 = {"LA1/b;", "LA1/a;", "Ll4/c;", "fsAdapter", "<init>", "(Ll4/c;)V", "", "rotateAfterHours", "Lp/c;", "statistics", "Le7/E;", "c", "(ILp/c;)V", "b", "()V", "Lkotlin/Function1;", "transform", "", "f", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "a", "Ll4/c;", "", "Ljava/lang/String;", "usageHistoryFileName", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "rwLock", "Ll4/e;", DateTokenConverter.CONVERTER_KEY, "Le7/g;", "g", "()Ll4/e;", "usageHistoryFileUrl", "()Ljava/util/List;", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BatteryStatisticsStorageImpl implements BatteryStatisticsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String usageHistoryFileName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ReentrantReadWriteLock rwLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy5 usageHistoryFileUrl;

    /* JADX INFO: renamed from: A1.b$b */
    /* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lp/c;", "it", "", "a", "(Lp/c;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<BatteryUsageStatHistoryItem, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final b f59e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(BatteryUsageStatHistoryItem it) {
            Intrinsics3.m34267g(it, "it");
            return it.toString();
        }
    }

    /* JADX INFO: renamed from: A1.b$c */
    /* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lp/c;", "a", "(Lp/c;)Lp/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<BatteryUsageStatHistoryItem, BatteryUsageStatHistoryItem> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f60e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10) {
            super(1);
            this.f60e = j10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BatteryUsageStatHistoryItem invoke(BatteryUsageStatHistoryItem getHistory) {
            Intrinsics3.m34267g(getHistory, "$this$getHistory");
            if (getHistory.getTimestamp() < this.f60e) {
                return null;
            }
            return getHistory;
        }
    }

    /* JADX INFO: renamed from: A1.b$d */
    /* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lp/c;", "a", "(Lp/c;)Lp/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<BatteryUsageStatHistoryItem, BatteryUsageStatHistoryItem> {

        /* JADX INFO: renamed from: e */
        public static final d f61e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BatteryUsageStatHistoryItem invoke(BatteryUsageStatHistoryItem getHistory) {
            Intrinsics3.m34267g(getHistory, "$this$getHistory");
            return getHistory;
        }
    }

    /* JADX INFO: renamed from: A1.b$e */
    /* JADX INFO: compiled from: BatteryStatisticsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/e;", "a", "()Ll4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<InterfaceC9496e> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9496e invoke() {
            return BatteryStatisticsStorageImpl.this.fsAdapter.mo9405b().mo34367b(BatteryStatisticsStorageImpl.this.usageHistoryFileName);
        }
    }

    public BatteryStatisticsStorageImpl(InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
        this.usageHistoryFileName = "battery.dat";
        this.rwLock = new ReentrantReadWriteLock();
        this.usageHistoryFileUrl = LazyJVM.m27662b(new e());
    }

    @Override // p002A1.BatteryStatisticsStorage
    /* JADX INFO: renamed from: a */
    public List<BatteryUsageStatHistoryItem> mo21a() {
        ReentrantReadWriteLock.ReadLock lock = this.rwLock.readLock();
        lock.lock();
        try {
            return m26f(d.f61e);
        } finally {
            lock.unlock();
        }
    }

    @Override // p002A1.BatteryStatisticsStorage
    /* JADX INFO: renamed from: b */
    public void mo22b() {
        this.fsAdapter.mo9413j(m27g(), "");
    }

    @Override // p002A1.BatteryStatisticsStorage
    /* JADX INFO: renamed from: c */
    public void mo23c(int rotateAfterHours, BatteryUsageStatHistoryItem statistics) {
        Intrinsics3.m34267g(statistics, "statistics");
        ReentrantReadWriteLock reentrantReadWriteLock = this.rwLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            List<BatteryUsageStatHistoryItem> listM26f = m26f(new c(System.currentTimeMillis() - ((long) (rotateAfterHours * 3600000))));
            if (listM26f == null) {
                listM26f = Collections4.m28624m();
            }
            List listM28198b1 = _Collections.m28198b1(listM26f);
            listM28198b1.add(statistics);
            this.fsAdapter.mo9413j(m27g(), _Collections.m28223u0(listM28198b1, "\n", null, null, 0, null, b.f59e, 30, null));
        } finally {
            while (i10 < readHoldCount) {
                lock.lock();
                i10++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: renamed from: f */
    public final List<BatteryUsageStatHistoryItem> m26f(Function1<? super BatteryUsageStatHistoryItem, BatteryUsageStatHistoryItem> transform) {
        List<String> listMo9423t = this.fsAdapter.mo9423t(m27g());
        if (listMo9423t == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo9423t.iterator();
        while (it.hasNext()) {
            BatteryUsageStatHistoryItem batteryUsageStatHistoryItemM37174a = BatteryUsageStatHistoryItem.INSTANCE.m37174a((String) it.next());
            BatteryUsageStatHistoryItem batteryUsageStatHistoryItemInvoke = batteryUsageStatHistoryItemM37174a != null ? transform.invoke(batteryUsageStatHistoryItemM37174a) : null;
            if (batteryUsageStatHistoryItemInvoke != null) {
                arrayList.add(batteryUsageStatHistoryItemInvoke);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC9496e m27g() {
        return (InterfaceC9496e) this.usageHistoryFileUrl.getValue();
    }
}
