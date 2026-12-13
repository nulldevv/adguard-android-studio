package p570o2;

import android.app.Activity;
import android.view.View;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p032D1.Links;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.SetsJVM;
import p343g5.Navigation2;
import p403m.AutomationManager;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.g, reason: use source file name */
/* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lo2/g;", "Lo2/G0;", "Lm/b;", "automationManager", "LD1/h;", "links", "Lm3/N;", "threading", "<init>", "(Lm/b;LD1/h;Lm3/N;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "", "taskerLink", "e", "(Ljava/lang/String;)Ljava/util/List;", "Lm/b;", IntegerTokenConverter.CONVERTER_KEY, "LD1/h;", "j", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutomationSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o2.g$a */
    /* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(AutomationSettingsCatalog.this.automationManager.mo34838N2());
        }
    }

    /* JADX INFO: renamed from: o2.g$b */
    /* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35962a(boolean z9) {
            AutomationSettingsCatalog.this.automationManager.mo34835G8(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35962a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.g$c */
    /* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<SettingText> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Raw(AutomationSettingsCatalog.this.automationManager.mo34836J(), null);
        }
    }

    /* JADX INFO: renamed from: o2.g$d */
    /* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: o2.g$d$a */
        /* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AutomationSettingsCatalog f38364e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38365i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f38366j;

            /* JADX INFO: renamed from: o2.g$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11650a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38367e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AutomationSettingsCatalog f38368i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f38369j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ View f38370k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11650a(SettingHost settingHost, AutomationSettingsCatalog automationSettingsCatalog, String str, View view) {
                    super(0);
                    this.f38367e = settingHost;
                    this.f38368i = automationSettingsCatalog;
                    this.f38369j = str;
                    this.f38370k = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AutomationSettingActions.f38284a.m35914c(this.f38367e, this.f38368i.automationManager, this.f38369j, this.f38370k);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AutomationSettingsCatalog automationSettingsCatalog, SettingHost settingHost, View view) {
                super(0);
                this.f38364e = automationSettingsCatalog;
                this.f38365i = settingHost;
                this.f38366j = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SerialWorkExecutor2.m34952a(this.f38364e.threading.mo34953a(), new C11650a(this.f38365i, this.f38364e, this.f38364e.automationManager.mo34836J(), this.f38366j));
            }
        }

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m35964a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(AutomationSettingsCatalog.this, host, sourceView));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35964a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.g$e */
    /* JADX INFO: compiled from: AutomationSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38371e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(2);
            this.f38371e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m35965a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            Activity activityMo36149k = host.mo36149k();
            if (activityMo36149k == null) {
                return;
            }
            Navigation2.m29027F(Navigation2.f32346a, activityMo36149k, this.f38371e, sourceView, false, 8, null);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35965a(settingHost, view);
            return Unit.f31232a;
        }
    }

    public AutomationSettingsCatalog(AutomationManager automationManager, Links links, Threading threading) {
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(threading, "threading");
        this.automationManager = automationManager;
        this.links = links;
        this.threading = threading;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        return m35961e(this.links.mo1614D());
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: e */
    public final List<SettingDescriptor> m35961e(String taskerLink) {
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.AutomationEnabled);
        SettingCategories settingCategories = SettingCategories.f38571a;
        return Collections4.m28627p(new SettingDescriptor(r10, settingCategories.m36156c(), new SettingText.Resource(C7996l.f30518uj, null, 2, null), null, null, null, null, Function0.m35599b(new a(), new b()), new RowDynamic(null, null, null, null, null, SetsJVM.m28320c(new SettingKey.Static(StaticSettingId.AdvancedAutomation)), SetsJVM.m28320c(StorageKey2.AutomationEnabled), null, 159, null), false, SyslogConstants.LOG_CLOCK, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.AutomationPinCode), settingCategories.m36156c(), new SettingText.Resource(C7996l.f30475tj, null, 2, null), null, null, null, null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new d())), new RowDynamic(new c(), null, null, null, null, null, SetsJVM.m28320c(StorageKey2.AutomationPinCode), null, 190, null), false, 632, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.AutomationAvailableOptions), settingCategories.m36156c(), new SettingText.Resource(C7996l.f30217nj, null, 2, null), new SettingText.Resource(C7996l.f30174mj, null, 2, null), null, null, null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new e(taskerLink))), null, false, 880, null));
    }
}
