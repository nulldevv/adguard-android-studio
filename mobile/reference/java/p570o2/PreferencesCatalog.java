package p570o2;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p032D1.Links;
import p094J3.EventEntity2;
import p094J3.EventPageView2;
import p094J3.EventsManager;
import p315e.C7989e;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.Navigation2;
import p348h.ApplicationExitManager;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.d0, reason: use source file name */
/* JADX INFO: compiled from: PreferencesCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Lo2/d0;", "Lo2/G0;", "Lj1/c;", "uiSettingsManager", "LJ3/t;", "eventsManager", "Lh/a;", "applicationExitManager", "LD1/h;", "links", "Lm3/N;", "threading", "<init>", "(Lj1/c;LJ3/t;Lh/a;LD1/h;Lm3/N;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "e", "Lj1/c;", IntegerTokenConverter.CONVERTER_KEY, "LJ3/t;", "j", "Lh/a;", "k", "LD1/h;", "l", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreferencesCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ApplicationExitManager applicationExitManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o2.d0$a */
    /* JADX INFO: compiled from: PreferencesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f38311i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(2);
            this.f38311i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m35931a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            PreferencesCatalog.this.eventsManager.mo6794c(new EventEntity2(EventName2.AdguardProductsClick.getEventName(), EventRefererPage.SettingsScreen.getTitle()));
            Activity activityMo36149k = host.mo36149k();
            if (activityMo36149k == null) {
                return;
            }
            Navigation2.m29027F(Navigation2.f32346a, activityMo36149k, this.f38311i, sourceView, false, 8, null);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35931a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.d0$b */
    /* JADX INFO: compiled from: PreferencesCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: o2.d0$b$a */
        /* JADX INFO: compiled from: PreferencesCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PreferencesCatalog f38313e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38314i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f38315j;

            /* JADX INFO: renamed from: o2.d0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PreferencesCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11643a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38316e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f38317i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f38318j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ PreferencesCatalog f38319k;

                /* JADX INFO: renamed from: o2.d0$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PreferencesCatalog.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "neverAskAgain", "Le7/E;", "a", "(Ljava/lang/Boolean;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11644a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ boolean f38320e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ PreferencesCatalog f38321i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ View f38322j;

                    /* JADX INFO: renamed from: o2.d0$b$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: PreferencesCatalog.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11645a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ boolean f38323e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ PreferencesCatalog f38324i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ Boolean f38325j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ View f38326k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11645a(boolean z9, PreferencesCatalog preferencesCatalog, Boolean bool, View view) {
                            super(0);
                            this.f38323e = z9;
                            this.f38324i = preferencesCatalog;
                            this.f38325j = bool;
                            this.f38326k = view;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            if (this.f38323e) {
                                this.f38324i.eventsManager.mo6794c(new EventEntity2(EventName2.QuitClick.getEventName(), EventRefererPage.QuitDialog.getTitle()));
                                Boolean bool = this.f38325j;
                                if (bool != null) {
                                    this.f38324i.uiSettingsManager.mo32993a7(!bool.booleanValue());
                                }
                            }
                            ApplicationExitManager applicationExitManager = this.f38324i.applicationExitManager;
                            Context applicationContext = this.f38326k.getContext().getApplicationContext();
                            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
                            applicationExitManager.mo29353a(applicationContext);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11644a(boolean z9, PreferencesCatalog preferencesCatalog, View view) {
                        super(1);
                        this.f38320e = z9;
                        this.f38321i = preferencesCatalog;
                        this.f38322j = view;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m35933a(Boolean bool) {
                        OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11645a(this.f38320e, this.f38321i, bool, this.f38322j));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m35933a(bool);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: o2.d0$b$a$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PreferencesCatalog.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11646b extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ PreferencesCatalog f38327e;

                    /* JADX INFO: renamed from: o2.d0$b$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: PreferencesCatalog.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11647a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ PreferencesCatalog f38328e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11647a(PreferencesCatalog preferencesCatalog) {
                            super(0);
                            this.f38328e = preferencesCatalog;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f38328e.eventsManager.mo6793b(new EventPageView2(EventRefererPage.QuitDialog.getTitle(), EventRefererPage.SettingsScreen.getTitle()));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11646b(PreferencesCatalog preferencesCatalog) {
                        super(0);
                        this.f38327e = preferencesCatalog;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11647a(this.f38327e));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11643a(SettingHost settingHost, View view, boolean z9, PreferencesCatalog preferencesCatalog) {
                    super(0);
                    this.f38316e = settingHost;
                    this.f38317i = view;
                    this.f38318j = z9;
                    this.f38319k = preferencesCatalog;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    RootSettingActions rootSettingActions = RootSettingActions.f38406a;
                    SettingHost settingHost = this.f38316e;
                    View view = this.f38317i;
                    boolean z9 = this.f38318j;
                    rootSettingActions.m35993b(settingHost, view, z9, new C11644a(z9, this.f38319k, view), new C11646b(this.f38319k));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PreferencesCatalog preferencesCatalog, SettingHost settingHost, View view) {
                super(0);
                this.f38313e = preferencesCatalog;
                this.f38314i = settingHost;
                this.f38315j = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SerialWorkExecutor2.m34952a(this.f38313e.threading.mo34953a(), new C11643a(this.f38314i, this.f38315j, this.f38313e.uiSettingsManager.mo33009p3(), this.f38313e));
            }
        }

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m35932a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(PreferencesCatalog.this, host, sourceView));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35932a(settingHost, view);
            return Unit.f31232a;
        }
    }

    public PreferencesCatalog(UiSettingsManager uiSettingsManager, EventsManager eventsManager, ApplicationExitManager applicationExitManager, Links links, Threading threading) {
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(applicationExitManager, "applicationExitManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(threading, "threading");
        this.uiSettingsManager = uiSettingsManager;
        this.eventsManager = eventsManager;
        this.applicationExitManager = applicationExitManager;
        this.links = links;
        this.threading = threading;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        String strMo1660q = this.links.mo1660q(EventRefererPage.SettingsScreen.getTitle());
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.RootGeneralSettings);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36172s = settingCategories.m36172s();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f28570As, null, 2, null);
        SettingText.Resource resource2 = new SettingText.Resource(C7996l.f29499Wr, null, 2, null);
        Integer numValueOf = Integer.valueOf(C7989e.f27392Q1);
        SettingRoutes settingRoutes = SettingRoutes.f37676a;
        return Collections4.m28627p(new SettingDescriptor(r10, settingCategoryM36172s, resource, resource2, null, numValueOf, null, new SettingBehavior.Navigation(settingRoutes.m35488g()), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.RootFilteringSettings), settingCategories.m36172s(), new SettingText.Resource(C7996l.f30742zs, null, 2, null), new SettingText.Resource(C7996l.f29457Vr, null, 2, null), null, Integer.valueOf(C7989e.f27482k1), null, new SettingBehavior.Navigation(settingRoutes.m35486e()), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.RootManageLicense), settingCategories.m36172s(), new SettingText.Resource(C7996l.f28613Bs, null, 2, null), new SettingText.Resource(C7996l.f29541Xr, null, 2, null), null, Integer.valueOf(C7989e.f27449d3), null, new SettingBehavior.Navigation(settingRoutes.m35491j()), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.RootSupport), settingCategories.m36172s(), new SettingText.Resource(C7996l.f28656Cs, null, 2, null), new SettingText.Resource(C7996l.f29583Yr, null, 2, null), null, Integer.valueOf(C7989e.f27388P1), null, new SettingBehavior.Navigation(settingRoutes.m35495n()), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.RootAboutApp), settingCategories.m36172s(), new SettingText.Resource(C7996l.f30613ws, null, 2, null), new SettingText.Resource(C7996l.f29331Sr, null, 2, null), null, Integer.valueOf(C7989e.f27547x1), null, new SettingBehavior.Navigation(settingRoutes.m35482a()), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.RootAdguardProducts), settingCategories.m36172s(), new SettingText.Resource(C7996l.f30656xs, null, 2, null), new SettingText.Resource(C7996l.f29373Tr, null, 2, null), null, Integer.valueOf(C7989e.f27342G), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new a(strMo1660q))), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.RootExit), settingCategories.m36172s(), new SettingText.Resource(C7996l.f30699ys, null, 2, null), new SettingText.Resource(C7996l.f29415Ur, null, 2, null), null, Integer.valueOf(C7989e.f27457f1), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new b())), null, false, 848, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }
}
