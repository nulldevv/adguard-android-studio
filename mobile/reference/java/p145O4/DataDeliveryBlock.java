package p145O4;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.NoWhenBranchMatchedException;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p488t7.InterfaceC10177a;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O4.a, reason: use source file name */
/* JADX INFO: compiled from: DataDeliveryBlock.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0018B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\f0\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\f*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010\u001e\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u0011¨\u0006 "}, m34209d2 = {"LO4/a;", "", "Lkotlin/Function0;", "", "LN4/S;", "getUserEntities", "<init>", "(Lt7/a;)V", "LO4/b;", "strategy", "", "synchronizationAllowed", "", IntegerTokenConverter.CONVERTER_KEY, "(LO4/b;Z)Lt7/a;", "Le7/E;", "l", "()V", "k", "()Ljava/util/List;", "j", "h", "(Ljava/util/List;)Ljava/util/List;", "Lj3/a;", "a", "Lj3/a;", "primaryUserEntities", "b", "Ljava/util/List;", "getActualUserEntities$annotations", "actualUserEntities", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DataDeliveryBlock {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f7750d = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(DataDeliveryBlock.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CacheBox<List<AbstractC1350S<?>>> primaryUserEntities;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List<AbstractC1350S<?>> actualUserEntities;

    /* JADX INFO: renamed from: O4.a$b */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7753a;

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
            f7753a = iArr;
        }
    }

    /* JADX INFO: renamed from: O4.a$c */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "LN4/S;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<List<AbstractC1350S<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7755i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z9) {
            super(0);
            this.f7755i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<AbstractC1350S<?>> invoke() {
            List<AbstractC1350S<?>> listM9197j;
            DataDeliveryBlock dataDeliveryBlock = DataDeliveryBlock.this;
            boolean z9 = this.f7755i;
            synchronized (dataDeliveryBlock) {
                try {
                    listM9197j = dataDeliveryBlock.m9197j();
                    if (listM9197j == null) {
                        listM9197j = new ArrayList<>();
                        DataDeliveryBlock.f7750d.mo1130n("Primary entities don't exist for the 'Get Primary Cached' strategy");
                    } else if (z9) {
                        dataDeliveryBlock.actualUserEntities = listM9197j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return listM9197j;
        }
    }

    /* JADX INFO: renamed from: O4.a$d */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "LN4/S;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<List<AbstractC1350S<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7757i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f7757i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<AbstractC1350S<?>> invoke() {
            List<AbstractC1350S<?>> listM9197j;
            DataDeliveryBlock dataDeliveryBlock = DataDeliveryBlock.this;
            boolean z9 = this.f7757i;
            synchronized (dataDeliveryBlock) {
                try {
                    dataDeliveryBlock.primaryUserEntities.m33058g();
                    listM9197j = dataDeliveryBlock.m9197j();
                    if (listM9197j == null) {
                        listM9197j = new ArrayList<>();
                        DataDeliveryBlock.f7750d.mo1130n("Primary entities don't exist for the 'Get Primary' strategy");
                    } else if (z9) {
                        dataDeliveryBlock.actualUserEntities = listM9197j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return listM9197j;
        }
    }

    /* JADX INFO: renamed from: O4.a$e */
    /* JADX INFO: compiled from: DataDeliveryBlock.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "LN4/S;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<List<AbstractC1350S<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f7759i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f7759i = z9;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001e A[Catch: all -> 0x0010, TRY_LEAVE, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0005, B:6:0x000b, B:12:0x0017, B:15:0x001e), top: B:20:0x0005 }] */
        @Override // p488t7.InterfaceC10177a
        public final List<AbstractC1350S<?>> invoke() {
            List<AbstractC1350S<?>> arrayList;
            DataDeliveryBlock dataDeliveryBlock = DataDeliveryBlock.this;
            boolean z9 = this.f7759i;
            synchronized (dataDeliveryBlock) {
                try {
                    arrayList = dataDeliveryBlock.actualUserEntities;
                    if (arrayList == null) {
                        arrayList = dataDeliveryBlock.m9198k();
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        DataDeliveryBlock.f7750d.mo1130n("Primary entities don't exist for the 'Get Actual' strategy");
                    } else {
                        if (!z9) {
                            arrayList = dataDeliveryBlock.m9195h(arrayList);
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            DataDeliveryBlock.f7750d.mo1130n("Primary entities don't exist for the 'Get Actual' strategy");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        }
    }

    public DataDeliveryBlock(InterfaceC10177a<? extends List<? extends AbstractC1350S<?>>> getUserEntities) {
        Intrinsics3.m34267g(getUserEntities, "getUserEntities");
        this.primaryUserEntities = new CacheBox<>(CacheExpire.b.f36033b, false, false, getUserEntities, 6, null);
    }

    /* JADX INFO: renamed from: h */
    public final List<AbstractC1350S<?>> m9195h(List<? extends AbstractC1350S<?>> list) {
        AbstractC1350S abstractC1350S;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC1350S abstractC1350S2 = (AbstractC1350S) it.next();
            InterfaceC10177a interfaceC10177aM8662f = abstractC1350S2.m8662f();
            if (interfaceC10177aM8662f != null && (abstractC1350S = (AbstractC1350S) interfaceC10177aM8662f.invoke()) != null) {
                abstractC1350S2 = abstractC1350S;
            }
            arrayList.add(abstractC1350S2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC10177a<List<AbstractC1350S<?>>> m9196i(PrimaryTransformStrategy strategy, boolean synchronizationAllowed) {
        Intrinsics3.m34267g(strategy, "strategy");
        int i10 = b.f7753a[strategy.ordinal()];
        if (i10 == 1) {
            return new c(synchronizationAllowed);
        }
        if (i10 == 2) {
            return new d(synchronizationAllowed);
        }
        if (i10 == 3) {
            return new e(synchronizationAllowed);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j */
    public final List<AbstractC1350S<?>> m9197j() {
        List<AbstractC1350S<?>> listM33053b = this.primaryUserEntities.m33053b();
        if (listM33053b != null) {
            return m9195h(listM33053b);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final List<AbstractC1350S<?>> m9198k() {
        List<AbstractC1350S<?>> listM9197j = m9197j();
        if (listM9197j == null) {
            return null;
        }
        this.actualUserEntities = listM9197j;
        return listM9197j;
    }

    /* JADX INFO: renamed from: l */
    public final void m9199l() {
        this.primaryUserEntities.m33058g();
        this.actualUserEntities = null;
    }
}
