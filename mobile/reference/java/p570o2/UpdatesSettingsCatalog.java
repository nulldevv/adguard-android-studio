package p570o2;

import android.app.Activity;
import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.List;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p035D4.Recycler3;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p262a1.SettingsManager;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p334f7._Collections;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.O0, reason: use source file name */
/* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lo2/O0;", "Lo2/G0;", "La1/a;", "settingsManager", "Lm3/N;", "threading", "<init>", "(La1/a;Lm3/N;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "g", "Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "f", "(Lo2/z0;La1/a;Landroid/view/View;)V", "e", "La1/a;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdatesSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o2.O0$a */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingsManager f37956e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesSettingsCatalog f37957i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Activity f37958j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f37959k;

        /* JADX INFO: renamed from: o2.O0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11627a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f37960e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f37961i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AutoUpdatePeriod f37962j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ SettingsManager f37963k;

            /* JADX INFO: renamed from: o2.O0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11628a extends Lambda implements Function1<SingleChoiceDialogPackager<AutoUpdatePeriod>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AutoUpdatePeriod f37964e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SettingsManager f37965i;

                /* JADX INFO: renamed from: o2.O0$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11629a extends Lambda implements Function1<Recycler3<AutoUpdatePeriod>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AutoUpdatePeriod f37966e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ SettingsManager f37967i;

                    /* JADX INFO: renamed from: o2.O0$a$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
                    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "autoUpdatePeriod", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/AutoUpdatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11630a extends Lambda implements Function2<ConstructRTI, AutoUpdatePeriod, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11630a f37968e = new C11630a();

                        public C11630a() {
                            super(2);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m35704a(ConstructRTI view, AutoUpdatePeriod autoUpdatePeriod) {
                            Intrinsics3.m34267g(view, "view");
                            Intrinsics3.m34267g(autoUpdatePeriod, "autoUpdatePeriod");
                            int iM35714a = UpdatesSettingsCatalog2.m35714a(autoUpdatePeriod);
                            view.setMiddleTitle(iM35714a);
                            view.setCompoundButtonTalkback(iM35714a);
                        }

                        @Override // p568kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: invoke */
                        public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, AutoUpdatePeriod autoUpdatePeriod) {
                            m35704a(constructRTI, autoUpdatePeriod);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX INFO: renamed from: o2.O0$a$a$a$a$b */
                    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
                    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/AutoUpdatePeriod;", "autoUpdatePeriod", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/AutoUpdatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class b extends Lambda implements Function2<AutoUpdatePeriod, Dialog, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ SettingsManager f37969e;

                        /* JADX INFO: renamed from: o2.O0$a$a$a$a$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
                        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11631a extends Lambda implements InterfaceC10177a<Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ SettingsManager f37970e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ AutoUpdatePeriod f37971i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11631a(SettingsManager settingsManager, AutoUpdatePeriod autoUpdatePeriod) {
                                super(0);
                                this.f37970e = settingsManager;
                                this.f37971i = autoUpdatePeriod;
                            }

                            @Override // p488t7.InterfaceC10177a
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f31232a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                this.f37970e.mo14241E2(this.f37971i);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(SettingsManager settingsManager) {
                            super(2);
                            this.f37969e = settingsManager;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m35705a(AutoUpdatePeriod autoUpdatePeriod, Dialog dialog) {
                            Intrinsics3.m34267g(autoUpdatePeriod, "autoUpdatePeriod");
                            Intrinsics3.m34267g(dialog, "dialog");
                            OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11631a(this.f37969e, autoUpdatePeriod));
                            dialog.dismiss();
                        }

                        @Override // p568kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: invoke */
                        public /* bridge */ /* synthetic */ Unit mo40893invoke(AutoUpdatePeriod autoUpdatePeriod, Dialog dialog) {
                            m35705a(autoUpdatePeriod, dialog);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11629a(AutoUpdatePeriod autoUpdatePeriod, SettingsManager settingsManager) {
                        super(1);
                        this.f37966e = autoUpdatePeriod;
                        this.f37967i = settingsManager;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m35703a(Recycler3<AutoUpdatePeriod> recycler) {
                        Intrinsics3.m34267g(recycler, "$this$recycler");
                        recycler.m1801f(_Collections.m28194Z0(AutoUpdatePeriod.getEntries()));
                        recycler.m1800e(this.f37966e);
                        recycler.m1798c(C11630a.f37968e);
                        recycler.m1799d(new b(this.f37967i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Recycler3<AutoUpdatePeriod> recycler3) {
                        m35703a(recycler3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11628a(AutoUpdatePeriod autoUpdatePeriod, SettingsManager settingsManager) {
                    super(1);
                    this.f37964e = autoUpdatePeriod;
                    this.f37965i = settingsManager;
                }

                /* JADX INFO: renamed from: a */
                public final void m35702a(SingleChoiceDialogPackager<AutoUpdatePeriod> singleChoiceDialog) {
                    Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
                    singleChoiceDialog.getTitle().m29804h(C7996l.f28712E4);
                    singleChoiceDialog.m1356A(new C11629a(this.f37964e, this.f37965i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<AutoUpdatePeriod> singleChoiceDialogPackager) {
                    m35702a(singleChoiceDialogPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11627a(Activity activity, View view, AutoUpdatePeriod autoUpdatePeriod, SettingsManager settingsManager) {
                super(0);
                this.f37960e = activity;
                this.f37961i = view;
                this.f37962j = autoUpdatePeriod;
                this.f37963k = settingsManager;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SingleChoiceDialogPackager2.m1359b(this.f37960e, "Auto-update period", null, this.f37961i, new C11628a(this.f37962j, this.f37963k), 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SettingsManager settingsManager, UpdatesSettingsCatalog updatesSettingsCatalog, Activity activity, View view) {
            super(0);
            this.f37956e = settingsManager;
            this.f37957i = updatesSettingsCatalog;
            this.f37958j = activity;
            this.f37959k = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SerialWorkExecutor2.m34952a(this.f37957i.threading.mo34953a(), new C11627a(this.f37958j, this.f37959k, this.f37956e.mo14291q2(), this.f37956e));
        }
    }

    /* JADX INFO: renamed from: o2.O0$b */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UpdatesSettingsCatalog.this.settingsManager.mo14268c1());
        }
    }

    /* JADX INFO: renamed from: o2.O0$c */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: o2.O0$c$a */
        /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesSettingsCatalog f37974e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f37975i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesSettingsCatalog updatesSettingsCatalog, boolean z9) {
                super(0);
                this.f37974e = updatesSettingsCatalog;
                this.f37975i = z9;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                this.f37974e.settingsManager.mo14278j5(this.f37975i);
                return ToggleOutcome.a.f37822a;
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m35706a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(UpdatesSettingsCatalog.this, z9));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m35706a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.O0$d */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SettingHost, View, Unit> {
        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m35708a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            UpdatesSettingsCatalog updatesSettingsCatalog = UpdatesSettingsCatalog.this;
            updatesSettingsCatalog.m35700f(host, updatesSettingsCatalog.settingsManager, sourceView);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35708a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.O0$e */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<SettingText> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(UpdatesSettingsCatalog2.m35714a(UpdatesSettingsCatalog.this.settingsManager.mo14291q2()), null, 2, null);
        }
    }

    /* JADX INFO: renamed from: o2.O0$f */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: e */
        public static final f f37978e = new f();

        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35710a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35710a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.O0$g */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<Boolean> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UpdatesSettingsCatalog.this.settingsManager.mo14295s3());
        }
    }

    /* JADX INFO: renamed from: o2.O0$h */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Boolean, Unit> {
        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35711a(boolean z9) {
            UpdatesSettingsCatalog.this.settingsManager.mo14250Ja(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35711a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.O0$i */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Boolean, ColorStrategy> {
        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35712a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(UpdatesSettingsCatalog.this.settingsManager.mo14268c1());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35712a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.O0$j */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<SettingText> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f29513X4, CollectionsJVM.m28616e(new SettingText.Resource(UpdatesSettingsCatalog2.m35716c(UpdatesSettingsCatalog.this.settingsManager.mo14280k2()), null, 2, null)));
        }
    }

    public UpdatesSettingsCatalog(SettingsManager settingsManager, Threading threading) {
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.settingsManager = settingsManager;
        this.threading = threading;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        return m35701g();
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: f */
    public final void m35700f(SettingHost host, SettingsManager settingsManager, View sourceView) {
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null) {
            return;
        }
        OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(settingsManager, this, activityMo36149k, sourceView));
    }

    /* JADX INFO: renamed from: g */
    public final List<SettingDescriptor> m35701g() {
        StaticSettingId staticSettingId = StaticSettingId.UpdatesAutoUpdateFilters;
        SettingKey.Static r10 = new SettingKey.Static(staticSettingId);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36174u = settingCategories.m36174u();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f28712E4, null, 2, null);
        SettingBehavior.ActionWithToggle actionWithToggle = new SettingBehavior.ActionWithToggle(new SettingBehavior.Switch(new b(), new c()), new SettingBehavior.BodyAction(new d()));
        e eVar = new e();
        f fVar = f.f37978e;
        StorageKey2 storageKey2 = StorageKey2.AutoUpdateEnabled;
        return Collections4.m28627p(new SettingDescriptor(r10, settingCategoryM36174u, resource, null, null, null, null, actionWithToggle, new RowDynamic(eVar, null, fVar, null, null, null, Sets2.m28326i(storageKey2, StorageKey2.AutoUpdatePeriod), null, 186, null), false, 632, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.UpdatesOnlyViaWiFi), settingCategories.m36174u(), new SettingText.Resource(C7996l.f29555Y4, null, 2, null), null, null, null, null, Function0.m35599b(new g(), new h()), new RowDynamic(null, null, new i(), null, null, SetsJVM.m28320c(new SettingKey.Static(staticSettingId)), Sets2.m28326i(StorageKey2.UpdateViaWiFiOnly, storageKey2), null, 155, null), false, 632, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.UpdatesChannel), settingCategories.m36174u(), new SettingText.Resource(C7996l.f29387U4, null, 2, null), null, null, null, null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f28129z5, null, 2, null)), new RowDynamic(new j(), null, null, null, null, null, SetsJVM.m28320c(StorageKey2.UpdateChannel), null, 190, null), false, 632, null));
    }
}
