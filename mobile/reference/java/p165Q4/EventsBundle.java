package p165Q4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p323e7.Unit;
import p407m3.Bus;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Q4.a, reason: use source file name */
/* JADX INFO: compiled from: EventsBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ;\u0010\u0013\u001a\u00020\b\"\b\b\u0000\u0010\u000f*\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LQ4/a;", "", "", "Ljava/lang/Class;", "classes", "Lm3/e;", "bus", "Lkotlin/Function0;", "Le7/E;", "processEventReceived", "<init>", "(Ljava/util/List;Lm3/e;Lt7/a;)V", "b", "()V", DateTokenConverter.CONVERTER_KEY, "T", "clazz", "Lkotlin/Function1;", "block", "c", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V", "a", "Ljava/util/List;", "Lm3/e;", "Lt7/a;", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventsBundle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<Class<?>> classes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> processEventReceived;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: Q4.a$a */
    /* JADX INFO: compiled from: EventsBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "kotlin.jvm.PlatformType", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<?, Unit> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2((Object) obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object obj) {
            EventsBundle.this.processEventReceived.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EventsBundle(List<? extends Class<?>> classes, Bus bus, InterfaceC10177a<Unit> processEventReceived) {
        Intrinsics3.m34267g(classes, "classes");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(processEventReceived, "processEventReceived");
        this.classes = classes;
        this.bus = bus;
        this.processEventReceived = processEventReceived;
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public final void m10227b() {
        Iterator<T> it = this.classes.iterator();
        while (it.hasNext()) {
            m10228c((Class) it.next(), new a());
        }
    }

    /* JADX INFO: renamed from: c */
    public final <T> void m10228c(Class<T> clazz, Function1<? super T, Unit> block) {
        this.subscriptions.add(Bus.a.m35006a(this.bus, clazz, false, false, false, block, 14, null));
    }

    /* JADX INFO: renamed from: d */
    public final void m10229d() {
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }
}
