package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.adguard.android.p298ui.fragment.preferences.DevOnlyFragment;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p124M3.UpdateState;
import p152P1.BackButtonTelemetryTrackingFragment;
import p262a1.SettingsManager;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.Clipboard;
import p383k1.UpdateManager2;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p502v.DevSettingsManager;
import p506v3.DI;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p556J0.PeriodicUpdateJobFactory;
import p556J0.PeriodicUpdateJobId;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DevOnlyFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0014R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u001f\u001a\u0004\b9\u0010:¨\u0006="}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M", "sourceView", "a0", "(Landroid/view/View;)V", "b0", "Z", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "m", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "devName", "n", "customTelemetryUrl", "Lv/a;", "o", "Le7/g;", "N", "()Lv/a;", "devSettingsManager", "La1/a;", "p", "P", "()La1/a;", "settingsManager", "Lk1/d;", "q", "S", "()Lk1/d;", "updateManager", "LJ0/a;", "r", "O", "()LJ0/a;", "periodicUpdateJobFactory", "Lm3/N;", "s", "R", "()Lm3/N;", "threading", "Lm3/L;", "t", "Q", "()Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DevOnlyFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ConstructITI devName;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstructITI customTelemetryUrl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 devSettingsManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 updateManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 periodicUpdateJobFactory;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy5 singleThread;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$a */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5160a extends Exception {
        public C5160a() {
            super("Special test crash");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$b */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5161b extends Lambda implements InterfaceC10177a<Unit> {
        public C5161b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PeriodicJob periodicJobMo6691a = DevOnlyFragment.this.m19093O().mo6691a(PeriodicUpdateJobId.ApplicationUpdate);
            if (periodicJobMo6691a != null) {
                periodicJobMo6691a.m23732d();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$c */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5162c extends Lambda implements Function1<Boolean, Unit> {
        public C5162c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19099a(boolean z9) {
            DevOnlyFragment.this.m19092N().m38819f(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m19099a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$d */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5163d extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5163d f18338e = new C5163d();

        public C5163d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19100a(UpdateState it) {
            Intrinsics3.m34267g(it, "it");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m19100a(updateState);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$e */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5164e extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5164e f18339e = new C5164e();

        public C5164e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19101a(UpdateState it) {
            Intrinsics3.m34267g(it, "it");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m19101a(updateState);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$f */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5165f extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$f$a */
        /* JADX INFO: compiled from: DevOnlyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f18341e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DevOnlyFragment f18342i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<ConstructLEIT> ref4, DevOnlyFragment devOnlyFragment) {
                super(1);
                this.f18341e = ref4;
                this.f18342i = devOnlyFragment;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: c */
            public static final void m19104c(Ref4 editInput, DevOnlyFragment this$0, View view, Dialog dialog) {
                Intrinsics3.m34267g(editInput, "$editInput");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                T t10 = 0;
                ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                if (constructLEIT != null) {
                    constructLEIT.setText(this$0.m19092N().m38814a());
                    t10 = constructLEIT;
                }
                editInput.f36707e = t10;
            }

            /* JADX INFO: renamed from: b */
            public final void m19105b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f18341e;
                final DevOnlyFragment devOnlyFragment = this.f18342i;
                customView.m1806a(new ViewConfiguration() { // from class: W1.e0
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        DevOnlyFragment.C5165f.a.m19104c(ref4, devOnlyFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m19105b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$f$b */
        /* JADX INFO: compiled from: DevOnlyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f18343e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DevOnlyFragment f18344i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$f$b$a */
            /* JADX INFO: compiled from: DevOnlyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f18345e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DevOnlyFragment f18346i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ConstructLEIT> ref4, DevOnlyFragment devOnlyFragment) {
                    super(1);
                    this.f18345e = ref4;
                    this.f18346i = devOnlyFragment;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m19108c(Ref4 editInput, DevOnlyFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Unit unit;
                    String trimmedText;
                    Intrinsics3.m34267g(editInput, "$editInput");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    T t10 = editInput.f36707e;
                    if (((ConstructLEIT) t10) != null) {
                        ConstructLEIT constructLEIT = (ConstructLEIT) t10;
                        if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                            trimmedText = "";
                        }
                        this$0.m19092N().m38817d(trimmedText);
                        ConstructITI constructITI = this$0.customTelemetryUrl;
                        if (constructITI != null) {
                            constructITI.setMiddleSummary(trimmedText);
                        }
                        dialog.dismiss();
                        unit = Unit.f31232a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        dialog.dismiss();
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m19109b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29676az);
                    final Ref4<ConstructLEIT> ref4 = this.f18345e;
                    final DevOnlyFragment devOnlyFragment = this.f18346i;
                    positive.m1757e(new DialogInterface.b() { // from class: W1.f0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            DevOnlyFragment.C5165f.b.a.m19108c(ref4, devOnlyFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19109b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref4<ConstructLEIT> ref4, DevOnlyFragment devOnlyFragment) {
                super(1);
                this.f18343e = ref4;
                this.f18344i = devOnlyFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19106a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f18343e, this.f18344i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19106a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5165f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19102a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref4 ref4 = new Ref4();
            defaultDialog.getTitle().m29804h(C7996l.f29718bz);
            defaultDialog.m1298C(C7991g.f28190I3, new a(ref4, DevOnlyFragment.this));
            defaultDialog.m1296A(new b(ref4, DevOnlyFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19102a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5166g extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$a */
        /* JADX INFO: compiled from: DevOnlyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f18348e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DevOnlyFragment f18349i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<ConstructLEIT> ref4, DevOnlyFragment devOnlyFragment) {
                super(1);
                this.f18348e = ref4;
                this.f18349i = devOnlyFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: c */
            public static final void m19112c(Ref4 editInput, DevOnlyFragment this$0, View view, Dialog dialog) {
                Intrinsics3.m34267g(editInput, "$editInput");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                T t10 = 0;
                ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                if (constructLEIT != null) {
                    constructLEIT.setText(this$0.m19092N().m38815b());
                    t10 = constructLEIT;
                }
                editInput.f36707e = t10;
            }

            /* JADX INFO: renamed from: b */
            public final void m19113b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f18348e;
                final DevOnlyFragment devOnlyFragment = this.f18349i;
                customView.m1806a(new ViewConfiguration() { // from class: W1.g0
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        DevOnlyFragment.C5166g.a.m19112c(ref4, devOnlyFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m19113b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$b */
        /* JADX INFO: compiled from: DevOnlyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f18350e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DevOnlyFragment f18351i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$b$a */
            /* JADX INFO: compiled from: DevOnlyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f18352e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DevOnlyFragment f18353i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ConstructLEIT> ref4, DevOnlyFragment devOnlyFragment) {
                    super(1);
                    this.f18352e = ref4;
                    this.f18353i = devOnlyFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m19116c(Ref4 editInput, DevOnlyFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Unit unit;
                    String trimmedText;
                    Intrinsics3.m34267g(editInput, "$editInput");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    T t10 = editInput.f36707e;
                    if (((ConstructLEIT) t10) != null) {
                        ConstructLEIT constructLEIT = (ConstructLEIT) t10;
                        if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                            trimmedText = "";
                        }
                        this$0.m19092N().m38818e(trimmedText);
                        ConstructITI constructITI = this$0.devName;
                        if (constructITI != null) {
                            constructITI.setMiddleSummary(trimmedText);
                        }
                        dialog.dismiss();
                        unit = Unit.f31232a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        dialog.dismiss();
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m19117b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29761cz);
                    final Ref4<ConstructLEIT> ref4 = this.f18352e;
                    final DevOnlyFragment devOnlyFragment = this.f18353i;
                    positive.m1757e(new DialogInterface.b() { // from class: W1.h0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            DevOnlyFragment.C5166g.b.a.m19116c(ref4, devOnlyFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19117b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref4<ConstructLEIT> ref4, DevOnlyFragment devOnlyFragment) {
                super(1);
                this.f18350e = ref4;
                this.f18351i = devOnlyFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19114a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f18350e, this.f18351i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19114a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5166g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19110a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref4 ref4 = new Ref4();
            defaultDialog.getTitle().m29804h(C7996l.f29804dz);
            defaultDialog.m1298C(C7991g.f28190I3, new a(ref4, DevOnlyFragment.this));
            defaultDialog.m1296A(new b(ref4, DevOnlyFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19110a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5167h extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5167h f18354e = new C5167h();

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a */
        /* JADX INFO: compiled from: DevOnlyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f18355e = new a();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DevOnlyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11209a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11209a f18356e = new C11209a();

                public C11209a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m19121c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) throws C5160a {
                    Intrinsics3.m34267g(dialog, "<anonymous parameter 0>");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    throw new C5160a();
                }

                /* JADX INFO: renamed from: b */
                public final void m19122b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29548Xy);
                    negative.m1757e(new DialogInterface.b() { // from class: W1.i0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) throws DevOnlyFragment.C5160a {
                            DevOnlyFragment.C5167h.a.C11209a.m19121c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19122b(buttons2);
                    return Unit.f31232a;
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19119a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(C11209a.f18356e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19119a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5167h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19118a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29632Zy);
            defaultDialog.m1281o().m1315g(C7996l.f29590Yy);
            defaultDialog.m1296A(a.f18355e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19118a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$i */
    /* JADX INFO: compiled from: DevOnlyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5168i extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {
        public C5168i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return DevOnlyFragment.this.m19084R().mo34954b("dev-only-fragment");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5169j extends Lambda implements InterfaceC10177a<DevSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18358e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5169j(String str) {
            super(0);
            this.f18358e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, v.a] */
        @Override // p488t7.InterfaceC10177a
        public final DevSettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DevSettingsManager.class), this.f18358e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5170k extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18359e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5170k(String str) {
            super(0);
            this.f18359e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f18359e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5171l extends Lambda implements InterfaceC10177a<UpdateManager2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18360e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5171l(String str) {
            super(0);
            this.f18360e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, k1.d] */
        @Override // p488t7.InterfaceC10177a
        public final UpdateManager2 invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(UpdateManager2.class), this.f18360e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$m */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5172m extends Lambda implements InterfaceC10177a<PeriodicUpdateJobFactory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18361e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5172m(String str) {
            super(0);
            this.f18361e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J0.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final PeriodicUpdateJobFactory invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(PeriodicUpdateJobFactory.class), this.f18361e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DevOnlyFragment$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5173n extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18362e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5173n(String str) {
            super(0);
            this.f18362e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f18362e);
        }
    }

    public DevOnlyFragment() {
        DI di = DI.f41138a;
        this.devSettingsManager = LazyJVM.m27662b(new C5169j(null));
        this.settingsManager = LazyJVM.m27662b(new C5170k(null));
        this.updateManager = LazyJVM.m27662b(new C5171l(null));
        this.periodicUpdateJobFactory = LazyJVM.m27662b(new C5172m(null));
        this.threading = LazyJVM.m27662b(new C5173n(null));
        this.singleThread = LazyJVM.m27662b(new C5168i());
    }

    /* JADX INFO: renamed from: P */
    private final SettingsManager m19083P() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final Threading m19084R() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: T */
    public static final void m19085T(DevOnlyFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34264d(view);
        this$0.m19097a0(view);
    }

    /* JADX INFO: renamed from: U */
    public static final void m19086U(DevOnlyFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34264d(view);
        this$0.m19096Z(view);
    }

    /* JADX INFO: renamed from: V */
    public static final void m19087V(DevOnlyFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34264d(view);
        this$0.m19098b0(view);
    }

    /* JADX INFO: renamed from: W */
    public static final void m19088W(View view, DevOnlyFragment this$0, View view2) {
        Intrinsics3.m34267g(view, "$view");
        Intrinsics3.m34267g(this$0, "this$0");
        Clipboard clipboard = Clipboard.f32337a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Intrinsics3.m34264d(view2);
        clipboard.m29000a(context, view2, this$0.m19083P().mo14248I4(), C7996l.f29506Wy);
    }

    /* JADX INFO: renamed from: X */
    public static final void m19089X(DevOnlyFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m19095S().m7850c("filters-with-locales", C5163d.f18338e);
        this$0.m19095S().m7850c("dns-filters-with-locales", C5164e.f18339e);
    }

    /* JADX INFO: renamed from: Y */
    public static final void m19090Y(DevOnlyFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m19091M();
    }

    /* JADX INFO: renamed from: M */
    public final void m19091M() {
        m19094Q().mo34931d(new C5161b());
    }

    /* JADX INFO: renamed from: N */
    public final DevSettingsManager m19092N() {
        return (DevSettingsManager) this.devSettingsManager.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final PeriodicUpdateJobFactory m19093O() {
        return (PeriodicUpdateJobFactory) this.periodicUpdateJobFactory.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final SerialWorkExecutor m19094Q() {
        return (SerialWorkExecutor) this.singleThread.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final UpdateManager2 m19095S() {
        return (UpdateManager2) this.updateManager.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public final void m19096Z(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Change custom telemetry url dialog", null, sourceView, new C5165f(), 4, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m19097a0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Change developer name dialog", null, sourceView, new C5166g(), 4, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m19098b0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Crash dialog", null, sourceView, C5167h.f18354e, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28135A0, container, false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27739Q2);
        ConstructITI constructITI2 = null;
        if (constructITI != null) {
            constructITI.setMiddleSummary(m19092N().m38815b());
            constructITI.setOnClickListener(new View.OnClickListener() { // from class: W1.Y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOnlyFragment.m19085T(this.f11497e, view2);
                }
            });
        } else {
            constructITI = null;
        }
        this.devName = constructITI;
        ConstructITI constructITI3 = (ConstructITI) view.findViewById(C7990f.f27629G2);
        if (constructITI3 != null) {
            constructITI3.setMiddleSummary(m19092N().m38814a());
            constructITI3.setOnClickListener(new View.OnClickListener() { // from class: W1.Z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOnlyFragment.m19086U(this.f11498e, view2);
                }
            });
            constructITI2 = constructITI3;
        }
        this.customTelemetryUrl = constructITI2;
        ConstructITI constructITI4 = (ConstructITI) view.findViewById(C7990f.f27574B2);
        if (constructITI4 != null) {
            constructITI4.setOnClickListener(new View.OnClickListener() { // from class: W1.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOnlyFragment.m19087V(this.f11500e, view2);
                }
            });
        }
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27723O8);
        if (constructITS != null) {
            constructITS.m24350w(m19092N().m38816c(), new C5162c());
        }
        ConstructITI constructITI5 = (ConstructITI) view.findViewById(C7990f.f27916g1);
        if (constructITI5 != null) {
            constructITI5.setMiddleSummary(m19083P().mo14248I4());
            constructITI5.setOnClickListener(new View.OnClickListener() { // from class: W1.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOnlyFragment.m19088W(view, this, view2);
                }
            });
        }
        ConstructITI constructITI6 = (ConstructITI) view.findViewById(C7990f.f27761S2);
        if (constructITI6 != null) {
            constructITI6.setOnClickListener(new View.OnClickListener() { // from class: W1.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOnlyFragment.m19089X(this.f11510e, view2);
                }
            });
        }
        ConstructITI constructITI7 = (ConstructITI) view.findViewById(C7990f.f27826Y1);
        if (constructITI7 != null) {
            constructITI7.setOnClickListener(new View.OnClickListener() { // from class: W1.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOnlyFragment.m19090Y(this.f11513e, view2);
                }
            });
        }
    }
}
