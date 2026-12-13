package p138P2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Tuples;
import p376m6.Unit;
import p386n6.Iterables2;
import p402p2.C6869j;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.jvm.internal.SpreadBuilder;
import p524r2.FlowKeeper;
import p524r2.FlowOperationStatus;
import p524r2.FlowOperations3;

/* JADX INFO: renamed from: P2.a, reason: use source file name */
/* JADX INFO: compiled from: BaseUpdatableModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ1\u0010\u0011\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m19802d2 = {"LP2/a;", "LP2/b;", "", Action.NAME_ATTRIBUTE, "Lr2/f;", "keeper", "<init>", "(Ljava/lang/String;Lr2/f;)V", "Lp2/M;", "threading", "(Ljava/lang/String;Lp2/M;)V", "Lkotlin/Function1;", "LP2/d;", "Lm6/E;", "stateListener", "Lkotlin/Function0;", "finish", "z0", "(Lkotlin/jvm/functions/Function1;LB6/a;)V", "progressListener", "U1", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "Lr2/f;", "e", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class BaseUpdatableModule implements UpdatableModule {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final Logger2 f4282f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BaseUpdatableModule.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FlowKeeper keeper;

    /* JADX INFO: renamed from: P2.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LP2/a$a;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m5071a() {
            return BaseUpdatableModule.f4282f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: P2.a$b */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<Tuples<UpdateState, Boolean>> f4285e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<UpdateState, Unit> f4286i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC0107a<Unit> f4287j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BaseUpdatableModule f4288k;

        /* JADX INFO: renamed from: P2.a$b$a */
        /* JADX INFO: compiled from: BaseUpdatableModule.kt */
        @Metadata(m19801d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"P2/a$b$a", "LP2/d$a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements UpdateState.a {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC0107a<? extends Tuples<? extends UpdateState, Boolean>> interfaceC0107a, Function1<? super UpdateState, Unit> function1, InterfaceC0107a<Unit> interfaceC0107a2, BaseUpdatableModule baseUpdatableModule) {
            super(1);
            this.f4285e = interfaceC0107a;
            this.f4286i = function1;
            this.f4287j = interfaceC0107a2;
            this.f4288k = baseUpdatableModule;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            boolean zBooleanValue;
            Intrinsics.m19859f(it, "it");
            try {
                Tuples<UpdateState, Boolean> tuplesInvoke = this.f4285e.invoke();
                UpdateState updateStateM21608a = tuplesInvoke.m21608a();
                zBooleanValue = tuplesInvoke.m21609b().booleanValue();
                this.f4286i.invoke(updateStateM21608a);
                InterfaceC0107a<Unit> interfaceC0107a = this.f4287j;
                if (!zBooleanValue) {
                    interfaceC0107a.invoke();
                }
            } catch (Throwable th) {
                BaseUpdatableModule.INSTANCE.m5071a().error("Update flow failed in module '" + this.f4288k.name + "', forcing finish", th);
                this.f4286i.invoke(new a());
                this.f4287j.invoke();
                zBooleanValue = false;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: P2.a$c */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<Unit> f4289e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0107a<Unit> interfaceC0107a) {
            super(1);
            this.f4289e = interfaceC0107a;
        }

        /* JADX INFO: renamed from: a */
        public final void m5073a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            this.f4289e.invoke();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m5073a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: P2.a$d */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<Unit> f4290e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C6869j f4291i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0107a<Unit> interfaceC0107a, C6869j c6869j) {
            super(0);
            this.f4290e = interfaceC0107a;
            this.f4291i = c6869j;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f4290e.invoke();
            this.f4291i.m23045c();
        }
    }

    public BaseUpdatableModule(String str, FlowKeeper flowKeeper) {
        this.name = str;
        this.keeper = flowKeeper;
    }

    /* JADX INFO: renamed from: U1 */
    public final void m5069U1(Function1<? super UpdateState, Unit> progressListener, InterfaceC0107a<Unit> finish) {
        FlowKeeper flowKeeper = this.keeper;
        String str = this.name;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        List<InterfaceC0107a<Tuples<UpdateState, Boolean>>> listMo43O0 = mo43O0();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo43O0, 10));
        Iterator<T> it = listMo43O0.iterator();
        while (it.hasNext()) {
            arrayList.add(p524r2.Function1.m23716a(new b((InterfaceC0107a) it.next(), progressListener, finish, this)));
        }
        spreadBuilder.m19819b(arrayList.toArray(new FlowOperations3[0]));
        spreadBuilder.m19818a(p524r2.Function1.m23717b(new c(finish)));
        flowKeeper.m23703f(str, (FlowOperations3[]) spreadBuilder.m19821d(new FlowOperations3[spreadBuilder.m19820c()]));
    }

    @Override // p138P2.UpdatableModule
    /* JADX INFO: renamed from: z0 */
    public void mo5070z0(Function1<? super UpdateState, Unit> stateListener, InterfaceC0107a<Unit> finish) {
        Intrinsics.m19859f(stateListener, "stateListener");
        Intrinsics.m19859f(finish, "finish");
        C6869j c6869j = new C6869j(1);
        m5069U1(stateListener, new d(finish, c6869j));
        c6869j.m23043a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseUpdatableModule(String name, Threading threading) {
        this(name, new FlowKeeper(threading));
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(threading, "threading");
    }
}
