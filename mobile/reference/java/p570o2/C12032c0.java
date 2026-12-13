package p570o2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.c0, reason: use source file name and from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: OutcomeDelivery.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\r\u001a\u00020\f*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lkotlin/Function0;", "Lo2/N0;", "write", DateTokenConverter.CONVERTER_KEY, "(Lt7/a;)Lo2/N0;", "Lo2/t0$f;", "Lo2/A0;", Action.KEY_ATTRIBUTE, "", "enabled", "Lo2/z0;", "host", "Le7/E;", "c", "(Lo2/t0$f;Lo2/A0;ZLo2/z0;)V", "outcome", "a", "(Lo2/N0;Lo2/A0;Lo2/z0;)V", "b", "(Lo2/z0;Lo2/A0;Lo2/N0;)V", "LC3/a;", "LC3/a;", "LOG", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C12032c0 {

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator f38267a = new AsyncLoggerDecorator(LoggerFactory.f756a.m1214a("settings-catalog-writes"));

    /* JADX INFO: renamed from: o2.c0$a */
    /* JADX INFO: compiled from: OutcomeDelivery.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/N0;", "result", "Le7/E;", "a", "(Lo2/N0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<ToggleOutcome, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingKey f38268e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingHost f38269i;

        /* JADX INFO: renamed from: o2.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OutcomeDelivery.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11638a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ToggleOutcome f38270e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingKey f38271i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ SettingHost f38272j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11638a(ToggleOutcome toggleOutcome, SettingKey settingKey, SettingHost settingHost) {
                super(0);
                this.f38270e = toggleOutcome;
                this.f38271i = settingKey;
                this.f38272j = settingHost;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C12032c0.m35904a(this.f38270e, this.f38271i, this.f38272j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SettingKey settingKey, SettingHost settingHost) {
            super(1);
            this.f38268e = settingKey;
            this.f38269i = settingHost;
        }

        /* JADX INFO: renamed from: a */
        public final void m35908a(ToggleOutcome result) {
            Intrinsics3.m34267g(result, "result");
            if (result instanceof ToggleOutcome.a) {
                C12032c0.m35904a(result, this.f38268e, this.f38269i);
            } else {
                SerialWorkExecutor2.m34952a(((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34953a(), new C11638a(result, this.f38268e, this.f38269i));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ToggleOutcome toggleOutcome) {
            m35908a(toggleOutcome);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.c0$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: OutcomeDelivery.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "Lo2/N0;", "Le7/E;", "deliver", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super ToggleOutcome, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ToggleOutcome f38273e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingHost f38274i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SettingKey f38275j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CatalogChoices.a f38276k;

        /* JADX INFO: renamed from: o2.c0$b$a */
        /* JADX INFO: compiled from: OutcomeDelivery.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/N0;", "result", "Le7/E;", "a", "(Lo2/N0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<ToggleOutcome, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SettingHost f38277e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingKey f38278i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ CatalogChoices.a f38279j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ p568kotlin.jvm.functions.Function1<ToggleOutcome, Unit> f38280k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(SettingHost settingHost, SettingKey settingKey, CatalogChoices.a aVar, p568kotlin.jvm.functions.Function1<? super ToggleOutcome, Unit> function1) {
                super(1);
                this.f38277e = settingHost;
                this.f38278i = settingKey;
                this.f38279j = aVar;
                this.f38280k = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m35910a(ToggleOutcome result) {
                Intrinsics3.m34267g(result, "result");
                this.f38277e.mo36148j().getChoices().m35966a(this.f38278i, this.f38279j);
                this.f38280k.invoke(result);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ToggleOutcome toggleOutcome) {
                m35910a(toggleOutcome);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function1(ToggleOutcome toggleOutcome, SettingHost settingHost, SettingKey settingKey, CatalogChoices.a aVar) {
            super(1);
            this.f38273e = toggleOutcome;
            this.f38274i = settingHost;
            this.f38275j = settingKey;
            this.f38276k = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m35909a(p568kotlin.jvm.functions.Function1<? super ToggleOutcome, Unit> deliver) {
            Intrinsics3.m34267g(deliver, "deliver");
            ((ToggleOutcome.d) this.f38273e).m35609a().invoke(new a(this.f38274i, this.f38275j, this.f38276k, deliver));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super ToggleOutcome, ? extends Unit> function1) {
            m35909a(function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.c0$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: OutcomeDelivery.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "Lo2/N0;", "Le7/E;", "deliver", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12033c extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super ToggleOutcome, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<ToggleOutcome> f38281e;

        /* JADX INFO: renamed from: o2.c0$c$a */
        /* JADX INFO: compiled from: OutcomeDelivery.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<ToggleOutcome> f38282e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ p568kotlin.jvm.functions.Function1<ToggleOutcome, Unit> f38283i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC10177a<? extends ToggleOutcome> interfaceC10177a, p568kotlin.jvm.functions.Function1<? super ToggleOutcome, Unit> function1) {
                super(0);
                this.f38282e = interfaceC10177a;
                this.f38283i = function1;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    this.f38283i.invoke(this.f38282e.invoke());
                } catch (Throwable th) {
                    this.f38283i.invoke(new ToggleOutcome.Failed(th));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12033c(InterfaceC10177a<? extends ToggleOutcome> interfaceC10177a) {
            super(1);
            this.f38281e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m35911a(p568kotlin.jvm.functions.Function1<? super ToggleOutcome, Unit> deliver) {
            Intrinsics3.m34267g(deliver, "deliver");
            OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(this.f38281e, deliver));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super ToggleOutcome, ? extends Unit> function1) {
            m35911a(function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m35904a(ToggleOutcome outcome, SettingKey key, SettingHost host) {
        Intrinsics3.m34267g(outcome, "outcome");
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(host, "host");
        if (outcome instanceof ToggleOutcome.a) {
            m35905b(host, key, outcome);
            return;
        }
        if (outcome instanceof ToggleOutcome.AppliedWithRequest) {
            m35905b(host, key, outcome);
            host.mo36142d(((ToggleOutcome.AppliedWithRequest) outcome).getRequest());
            return;
        }
        if (outcome instanceof ToggleOutcome.ConfirmationRequired) {
            m35905b(host, key, outcome);
            host.mo36142d(((ToggleOutcome.ConfirmationRequired) outcome).getRequest());
            return;
        }
        if (outcome instanceof ToggleOutcome.d) {
            ((ToggleOutcome.d) outcome).m35609a().invoke(new a(key, host));
            return;
        }
        if (outcome instanceof ToggleOutcome.Failed) {
            f38267a.warn("The setting " + key + " could not be written", ((ToggleOutcome.Failed) outcome).getCause());
            m35905b(host, key, outcome);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m35905b(SettingHost host, SettingKey key, ToggleOutcome outcome) {
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(outcome, "outcome");
        host.mo36145g().mo35001a(Reflection.m34216b(SettingRowInvalidated.class), new SettingRowInvalidated(key, outcome));
    }

    /* JADX INFO: renamed from: c */
    public static final void m35906c(SettingBehavior.Switch r10, SettingKey key, boolean z9, SettingHost host) {
        Intrinsics3.m34267g(r10, "<this>");
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(host, "host");
        host.mo36148j().getGenerations().m35985b(key);
        CatalogChoices.a aVarM35967b = host.mo36148j().getChoices().m35967b(key, z9);
        ToggleOutcome toggleOutcomeMo40893invoke = r10.m36136a().mo40893invoke(Boolean.valueOf(z9), host);
        if (toggleOutcomeMo40893invoke instanceof ToggleOutcome.d) {
            m35904a(new ToggleOutcome.d(new Function1(toggleOutcomeMo40893invoke, host, key, aVarM35967b)), key, host);
        } else {
            host.mo36148j().getChoices().m35966a(key, aVarM35967b);
            m35904a(toggleOutcomeMo40893invoke, key, host);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final ToggleOutcome m35907d(InterfaceC10177a<? extends ToggleOutcome> write) {
        Intrinsics3.m34267g(write, "write");
        return new ToggleOutcome.d(new C12033c(write));
    }
}
