package p452u2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p432s2.Subscription2;
import p442t2.Scheduler3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u2.b, reason: use source file name */
/* JADX INFO: compiled from: Subject.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015RZ\u0010\u001b\u001aB\u0012\u0004\u0012\u00020\u000b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0016j \u0012\u0004\u0012\u00020\u000b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b`\u00178\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m19802d2 = {"Lu2/b;", "T", "", "<init>", "()V", "Lt2/b;", "scheduler", "dataType", "Lkotlin/Function2;", "Lm6/E;", "block", "Ls2/a;", "c", "(Lt2/b;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ls2/a;", "subscription", DateTokenConverter.CONVERTER_KEY, "(Ls2/a;)V", "data", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "getSubscriptionsWithActions", "()Ljava/util/HashMap;", "subscriptionsWithActions", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class Subject2<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<Subscription2, Function2<Object, T, Unit>> subscriptionsWithActions = new HashMap<>();

    /* JADX INFO: renamed from: u2.b$a */
    /* JADX INFO: compiled from: Subject.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "", "type", "data", "Lm6/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Object, T, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Scheduler3 f20942e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function2<Object, T, Unit> f20943i;

        /* JADX INFO: renamed from: u2.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Subject.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7904a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<Object, T, Unit> f20944e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f20945i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ T f20946j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7904a(Function2<Object, ? super T, Unit> function2, Object obj, T t9) {
                super(0);
                this.f20944e = function2;
                this.f20945i = obj;
                this.f20946j = t9;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f20944e.mo26418invoke(this.f20945i, this.f20946j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Scheduler3 scheduler3, Function2<Object, ? super T, Unit> function2) {
            super(2);
            this.f20942e = scheduler3;
            this.f20943i = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m25102a(Object type, T t9) {
            Intrinsics.m19859f(type, "type");
            this.f20942e.mo24695a(new C7904a(this.f20943i, type, t9));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Object obj2) {
            m25102a(obj, obj2);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo25097a(Object dataType, T data) {
        Intrinsics.m19859f(dataType, "dataType");
        Iterator<Map.Entry<Subscription2, Function2<Object, T, Unit>>> it = this.subscriptionsWithActions.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo26418invoke(dataType, data);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo25098b(Object dataType, Function2<Object, ? super T, Unit> block) {
        Intrinsics.m19859f(dataType, "dataType");
        Intrinsics.m19859f(block, "block");
    }

    /* JADX INFO: renamed from: c */
    public final Subscription2 m25100c(Scheduler3 scheduler, Object dataType, Function2<Object, ? super T, Unit> block) {
        Intrinsics.m19859f(scheduler, "scheduler");
        Intrinsics.m19859f(dataType, "dataType");
        Intrinsics.m19859f(block, "block");
        Subscription2 subscription2 = new Subscription2(String.valueOf(dataType));
        a aVar = new a(scheduler, block);
        this.subscriptionsWithActions.put(subscription2, aVar);
        mo25098b(dataType, aVar);
        return subscription2;
    }

    /* JADX INFO: renamed from: d */
    public final void m25101d(Subscription2 subscription) {
        Intrinsics.m19859f(subscription, "subscription");
        this.subscriptionsWithActions.remove(subscription);
    }
}
