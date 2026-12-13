package p124M3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Iterables2;
import p407m3.C9591k;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.SpreadBuilder;
import p571o3.FlowKeeper;
import p571o3.FlowOperationStatus;
import p571o3.FlowOperations3;

/* JADX INFO: renamed from: M3.a, reason: use source file name */
/* JADX INFO: compiled from: BaseUpdatableModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ1\u0010\u0011\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m34209d2 = {"LM3/a;", "LM3/b;", "", Action.NAME_ATTRIBUTE, "Lo3/f;", "keeper", "<init>", "(Ljava/lang/String;Lo3/f;)V", "Lm3/N;", "threading", "(Ljava/lang/String;Lm3/N;)V", "Lkotlin/Function1;", "LM3/d;", "Le7/E;", "stateListener", "Lkotlin/Function0;", "finish", "D", "(Lkotlin/jvm/functions/Function1;Lt7/a;)V", "progressListener", "c2", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "Lo3/f;", "e", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BaseUpdatableModule implements UpdatableModule {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final Logger2 f6766f = LoggerFactory.f756a.m1215b(Reflection.m34216b(BaseUpdatableModule.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FlowKeeper keeper;

    /* JADX INFO: renamed from: M3.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LM3/a$a;", "", "<init>", "()V", "LC3/n;", "LOG", "LC3/n;", "a", "()LC3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m7845a() {
            return BaseUpdatableModule.f6766f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: M3.a$b */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Tuples<UpdateState, Boolean>> f6769e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<UpdateState, Unit> f6770i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f6771j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BaseUpdatableModule f6772k;

        /* JADX INFO: renamed from: M3.a$b$a */
        /* JADX INFO: compiled from: BaseUpdatableModule.kt */
        @Metadata(m34208d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"M3/a$b$a", "LM3/d$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements UpdateState.a {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC10177a<? extends Tuples<? extends UpdateState, Boolean>> interfaceC10177a, Function1<? super UpdateState, Unit> function1, InterfaceC10177a<Unit> interfaceC10177a2, BaseUpdatableModule baseUpdatableModule) {
            super(1);
            this.f6769e = interfaceC10177a;
            this.f6770i = function1;
            this.f6771j = interfaceC10177a2;
            this.f6772k = baseUpdatableModule;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            boolean zBooleanValue;
            Intrinsics3.m34267g(it, "it");
            try {
                Tuples<UpdateState, Boolean> tuplesInvoke = this.f6769e.invoke();
                UpdateState updateStateM27664a = tuplesInvoke.m27664a();
                zBooleanValue = tuplesInvoke.m27665b().booleanValue();
                this.f6770i.invoke(updateStateM27664a);
                InterfaceC10177a<Unit> interfaceC10177a = this.f6771j;
                if (!zBooleanValue) {
                    interfaceC10177a.invoke();
                }
            } catch (Throwable th) {
                BaseUpdatableModule.INSTANCE.m7845a().error("Update flow failed in module '" + this.f6772k.name + "', forcing finish", th);
                this.f6770i.invoke(new a());
                this.f6771j.invoke();
                zBooleanValue = false;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: M3.a$c */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f6773e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f6773e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m7847a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            this.f6773e.invoke();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m7847a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: M3.a$d */
    /* JADX INFO: compiled from: BaseUpdatableModule.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f6774e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C9591k f6775i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC10177a<Unit> interfaceC10177a, C9591k c9591k) {
            super(0);
            this.f6774e = interfaceC10177a;
            this.f6775i = c9591k;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f6774e.invoke();
            this.f6775i.m35028c();
        }
    }

    public BaseUpdatableModule(String str, FlowKeeper flowKeeper) {
        this.name = str;
        this.keeper = flowKeeper;
    }

    @Override // p124M3.UpdatableModule
    /* JADX INFO: renamed from: D */
    public void mo7843D(Function1<? super UpdateState, Unit> stateListener, InterfaceC10177a<Unit> finish) {
        Intrinsics3.m34267g(stateListener, "stateListener");
        Intrinsics3.m34267g(finish, "finish");
        C9591k c9591k = new C9591k(1);
        m7844c2(stateListener, new d(finish, c9591k));
        c9591k.m35026a();
    }

    /* JADX INFO: renamed from: c2 */
    public final void m7844c2(Function1<? super UpdateState, Unit> progressListener, InterfaceC10177a<Unit> finish) {
        FlowKeeper flowKeeper = this.keeper;
        String str = this.name;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> listMo1070z = mo1070z();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo1070z, 10));
        Iterator<T> it = listMo1070z.iterator();
        while (it.hasNext()) {
            arrayList.add(p571o3.Function1.m36294a(new b((InterfaceC10177a) it.next(), progressListener, finish, this)));
        }
        spreadBuilder.m34226b(arrayList.toArray(new FlowOperations3[0]));
        spreadBuilder.m34225a(p571o3.Function1.m36295b(new c(finish)));
        flowKeeper.m36281f(str, (FlowOperations3[]) spreadBuilder.m34228d(new FlowOperations3[spreadBuilder.m34227c()]));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseUpdatableModule(String name, Threading threading) {
        this(name, new FlowKeeper(threading));
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(threading, "threading");
    }
}
