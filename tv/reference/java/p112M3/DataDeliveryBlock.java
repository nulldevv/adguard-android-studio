package p112M3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.NoWhenBranchMatchedException;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M3.a, reason: use source file name */
/* JADX INFO: compiled from: DataDeliveryBlock.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0018B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\f0\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\f*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010\u001e\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u0011¨\u0006 "}, m19802d2 = {"LM3/a;", "", "Lkotlin/Function0;", "", "LL3/p;", "getUserEntities", "<init>", "(LB6/a;)V", "LM3/b;", "strategy", "", "synchronizationAllowed", "", IntegerTokenConverter.CONVERTER_KEY, "(LM3/b;Z)LB6/a;", "Lm6/E;", "l", "()V", "k", "()Ljava/util/List;", "j", "h", "(Ljava/util/List;)Ljava/util/List;", "Lm2/a;", "a", "Lm2/a;", "primaryUserEntities", "b", "Ljava/util/List;", "getActualUserEntities$annotations", "actualUserEntities", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DataDeliveryBlock {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f3363d = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(DataDeliveryBlock.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CacheBox<List<RecyclerEntities3<?>>> primaryUserEntities;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List<RecyclerEntities3<?>> actualUserEntities;

    /* JADX INFO: renamed from: M3.a$b */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3366a;

        static {
            int[] iArr = new int[PrimaryTransformStrategy.values().length];
            try {
                iArr[PrimaryTransformStrategy.GetPrimaryCached.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimaryTransformStrategy.GetPrimary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimaryTransformStrategy.GetActual.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3366a = iArr;
        }
    }

    /* JADX INFO: renamed from: M3.a$c */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "LL3/p;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<List<RecyclerEntities3<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3368i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z9) {
            super(0);
            this.f3368i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<RecyclerEntities3<?>> invoke() {
            List<RecyclerEntities3<?>> listM4085j;
            DataDeliveryBlock dataDeliveryBlock = DataDeliveryBlock.this;
            boolean z9 = this.f3368i;
            synchronized (dataDeliveryBlock) {
                try {
                    listM4085j = dataDeliveryBlock.m4085j();
                    if (listM4085j == null) {
                        listM4085j = new ArrayList<>();
                        DataDeliveryBlock.f3363d.mo1497l("Primary entities don't exist for the 'Get Primary Cached' strategy");
                    } else if (z9) {
                        dataDeliveryBlock.actualUserEntities = listM4085j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return listM4085j;
        }
    }

    /* JADX INFO: renamed from: M3.a$d */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "LL3/p;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<List<RecyclerEntities3<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3370i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f3370i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<RecyclerEntities3<?>> invoke() {
            List<RecyclerEntities3<?>> listM4085j;
            DataDeliveryBlock dataDeliveryBlock = DataDeliveryBlock.this;
            boolean z9 = this.f3370i;
            synchronized (dataDeliveryBlock) {
                try {
                    dataDeliveryBlock.primaryUserEntities.m21429g();
                    listM4085j = dataDeliveryBlock.m4085j();
                    if (listM4085j == null) {
                        listM4085j = new ArrayList<>();
                        DataDeliveryBlock.f3363d.mo1497l("Primary entities don't exist for the 'Get Primary' strategy");
                    } else if (z9) {
                        dataDeliveryBlock.actualUserEntities = listM4085j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return listM4085j;
        }
    }

    /* JADX INFO: renamed from: M3.a$e */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "LL3/p;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<List<RecyclerEntities3<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3372i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f3372i = z9;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001e A[Catch: all -> 0x0010, TRY_LEAVE, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0005, B:6:0x000b, B:12:0x0017, B:15:0x001e), top: B:20:0x0005 }] */
        @Override // p016B6.InterfaceC0107a
        public final List<RecyclerEntities3<?>> invoke() {
            List<RecyclerEntities3<?>> arrayList;
            DataDeliveryBlock dataDeliveryBlock = DataDeliveryBlock.this;
            boolean z9 = this.f3372i;
            synchronized (dataDeliveryBlock) {
                try {
                    arrayList = dataDeliveryBlock.actualUserEntities;
                    if (arrayList == null) {
                        arrayList = dataDeliveryBlock.m4086k();
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        DataDeliveryBlock.f3363d.mo1497l("Primary entities don't exist for the 'Get Actual' strategy");
                    } else {
                        if (!z9) {
                            arrayList = dataDeliveryBlock.m4083h(arrayList);
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            DataDeliveryBlock.f3363d.mo1497l("Primary entities don't exist for the 'Get Actual' strategy");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        }
    }

    public DataDeliveryBlock(InterfaceC0107a<? extends List<? extends RecyclerEntities3<?>>> getUserEntities) {
        Intrinsics.m19859f(getUserEntities, "getUserEntities");
        this.primaryUserEntities = new CacheBox<>(CacheExpire.b.f18368b, false, false, getUserEntities, 6, null);
    }

    /* JADX INFO: renamed from: h */
    public final List<RecyclerEntities3<?>> m4083h(List<? extends RecyclerEntities3<?>> list) {
        RecyclerEntities3 recyclerEntities3;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            RecyclerEntities3 recyclerEntities4 = (RecyclerEntities3) it.next();
            InterfaceC0107a interfaceC0107aM3586d = recyclerEntities4.m3586d();
            if (interfaceC0107aM3586d != null && (recyclerEntities3 = (RecyclerEntities3) interfaceC0107aM3586d.invoke()) != null) {
                recyclerEntities4 = recyclerEntities3;
            }
            arrayList.add(recyclerEntities4);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC0107a<List<RecyclerEntities3<?>>> m4084i(PrimaryTransformStrategy strategy, boolean synchronizationAllowed) {
        Intrinsics.m19859f(strategy, "strategy");
        int i9 = b.f3366a[strategy.ordinal()];
        if (i9 == 1) {
            return new c(synchronizationAllowed);
        }
        if (i9 == 2) {
            return new d(synchronizationAllowed);
        }
        if (i9 == 3) {
            return new e(synchronizationAllowed);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j */
    public final List<RecyclerEntities3<?>> m4085j() {
        List<RecyclerEntities3<?>> listM21424b = this.primaryUserEntities.m21424b();
        if (listM21424b != null) {
            return m4083h(listM21424b);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final List<RecyclerEntities3<?>> m4086k() {
        List<RecyclerEntities3<?>> listM4085j = m4085j();
        if (listM4085j == null) {
            return null;
        }
        this.actualUserEntities = listM4085j;
        return listM4085j;
    }

    /* JADX INFO: renamed from: l */
    public final void m4087l() {
        this.primaryUserEntities.m21429g();
        this.actualUserEntities = null;
    }
}
