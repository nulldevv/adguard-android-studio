package p570o2;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.M0, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: ToggleBehaviors.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lkotlin/Function0;", "", "state", "Lkotlin/Function1;", "Le7/E;", "write", "Lo2/t0$g;", "b", "(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;", "Lo2/B0;", "route", "Lo2/t0$e;", "a", "(Lo2/B0;Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$e;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Function0 {

    /* JADX INFO: renamed from: o2.M0$a */
    /* JADX INFO: compiled from: ToggleBehaviors.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f37814e;

        /* JADX INFO: renamed from: o2.M0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ToggleBehaviors.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11618a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Boolean, Unit> f37815e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f37816i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11618a(Function1<? super Boolean, Unit> function1, boolean z9) {
                super(0);
                this.f37815e = function1;
                this.f37816i = z9;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                this.f37815e.invoke(Boolean.valueOf(this.f37816i));
                return ToggleOutcome.a.f37822a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Boolean, Unit> function1) {
            super(2);
            this.f37814e = function1;
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m35600a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new C11618a(this.f37814e, z9));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m35600a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.M0$b */
    /* JADX INFO: compiled from: ToggleBehaviors.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f37817e;

        /* JADX INFO: renamed from: o2.M0$b$a */
        /* JADX INFO: compiled from: ToggleBehaviors.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Boolean, Unit> f37818e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f37819i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Boolean, Unit> function1, boolean z9) {
                super(0);
                this.f37818e = function1;
                this.f37819i = z9;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                this.f37818e.invoke(Boolean.valueOf(this.f37819i));
                return ToggleOutcome.a.f37822a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Boolean, Unit> function1) {
            super(2);
            this.f37817e = function1;
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m35602a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(this.f37817e, z9));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m35602a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final SettingBehavior.NavigationWithToggle m35598a(SettingRoute route, InterfaceC10177a<Boolean> state, Function1<? super Boolean, Unit> write) {
        Intrinsics3.m34267g(route, "route");
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(write, "write");
        return new SettingBehavior.NavigationWithToggle(route, new SettingBehavior.Switch(state, new a(write)));
    }

    /* JADX INFO: renamed from: b */
    public static final SettingBehavior.Toggle m35599b(InterfaceC10177a<Boolean> state, Function1<? super Boolean, Unit> write) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(write, "write");
        return new SettingBehavior.Toggle(new SettingBehavior.Switch(state, new b(write)));
    }
}
