package p570o2;

import p323e7.Lazy5;
import p323e7.LazyJVM;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.o, reason: use source file name */
/* JADX INFO: compiled from: OutcomeDelivery.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lo2/o;", "", "<init>", "()V", "Lm3/N;", "b", "Le7/g;", "c", "()Lm3/N;", "threading", "Lm3/L;", "()Lm3/L;", "serial", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OutcomeDelivery2 {

    /* JADX INFO: renamed from: a */
    public static final OutcomeDelivery2 f38448a = new OutcomeDelivery2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 threading;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 serial;

    /* JADX INFO: renamed from: o2.o$a */
    /* JADX INFO: compiled from: OutcomeDelivery.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final a f38451e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return OutcomeDelivery2.f38448a.m36044c().mo34954b("settings-catalog-writes");
        }
    }

    /* JADX INFO: renamed from: o2.o$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38452e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f38452e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f38452e);
        }
    }

    static {
        DI di = DI.f41138a;
        threading = LazyJVM.m27662b(new b(null));
        serial = LazyJVM.m27662b(a.f38451e);
    }

    /* JADX INFO: renamed from: b */
    public final SerialWorkExecutor m36043b() {
        return (SerialWorkExecutor) serial.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Threading m36044c() {
        return (Threading) threading.getValue();
    }
}
