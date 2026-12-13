package p462r3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p323e7.Unit;
import p440p3.Subscription2;
import p451q3.Scheduler3;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: r3.b, reason: use source file name */
/* JADX INFO: compiled from: Subject.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015RZ\u0010\u001b\u001aB\u0012\u0004\u0012\u00020\u000b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0016j \u0012\u0004\u0012\u00020\u000b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b`\u00178\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lr3/b;", "T", "", "<init>", "()V", "Lq3/b;", "scheduler", "dataType", "Lkotlin/Function2;", "Le7/E;", "block", "Lp3/a;", "c", "(Lq3/b;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lp3/a;", "subscription", DateTokenConverter.CONVERTER_KEY, "(Lp3/a;)V", "data", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "getSubscriptionsWithActions", "()Ljava/util/HashMap;", "subscriptionsWithActions", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class Subject2<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<Subscription2, Function2<Object, T, Unit>> subscriptionsWithActions = new HashMap<>();

    /* JADX INFO: renamed from: r3.b$a */
    /* JADX INFO: compiled from: Subject.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "", "type", "data", "Le7/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Object, T, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Scheduler3 f39541e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2<Object, T, Unit> f39542i;

        /* JADX INFO: renamed from: r3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Subject.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11678a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<Object, T, Unit> f39543e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f39544i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ T f39545j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11678a(Function2<Object, ? super T, Unit> function2, Object obj, T t10) {
                super(0);
                this.f39543e = function2;
                this.f39544i = obj;
                this.f39545j = t10;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f39543e.mo40893invoke(this.f39544i, this.f39545j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Scheduler3 scheduler3, Function2<Object, ? super T, Unit> function2) {
            super(2);
            this.f39541e = scheduler3;
            this.f39542i = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m37733a(Object type, T t10) {
            Intrinsics3.m34267g(type, "type");
            this.f39541e.mo37468a(new C11678a(this.f39542i, type, t10));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Object obj2) {
            m37733a(obj, obj2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo37728a(Object dataType, T data) {
        Intrinsics3.m34267g(dataType, "dataType");
        Iterator<Map.Entry<Subscription2, Function2<Object, T, Unit>>> it = this.subscriptionsWithActions.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo40893invoke(dataType, data);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo37729b(Object dataType, Function2<Object, ? super T, Unit> block) {
        Intrinsics3.m34267g(dataType, "dataType");
        Intrinsics3.m34267g(block, "block");
    }

    /* JADX INFO: renamed from: c */
    public final Subscription2 m37731c(Scheduler3 scheduler, Object dataType, Function2<Object, ? super T, Unit> block) {
        Intrinsics3.m34267g(scheduler, "scheduler");
        Intrinsics3.m34267g(dataType, "dataType");
        Intrinsics3.m34267g(block, "block");
        Subscription2 subscription2 = new Subscription2(String.valueOf(dataType));
        a aVar = new a(scheduler, block);
        this.subscriptionsWithActions.put(subscription2, aVar);
        mo37729b(dataType, aVar);
        return subscription2;
    }

    /* JADX INFO: renamed from: d */
    public final void m37732d(Subscription2 subscription) {
        Intrinsics3.m34267g(subscription, "subscription");
        this.subscriptionsWithActions.remove(subscription);
    }
}
