package com.adguard.android.p298ui.fragment.updates;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.fragment.updates.PermissionsForAutoUpdateFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p032D1.Links;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p278b2.RelatedToWatchdog;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p495u3.DataHashable;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.PermissionsForAutoUpdateViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002CDB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J'\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b1\u00102R$\u00109\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010\b\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010@¨\u0006E"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;", "LP1/j;", "Lb2/m0;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Le7/E;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lz/e;", "I", "()Lz/e;", "N", "Q", "", "layout", "Landroid/app/Activity;", "activity", "Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;", "permission", "L", "(ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View;", "O", "(Landroid/app/Activity;Landroid/view/View;)V", "P", "LD1/h;", "m", "Le7/g;", "J", "()LD1/h;", "links", "Lm3/e;", "n", "A", "()Lm3/e;", "bus", "LI2/O;", "o", "K", "()LI2/O;", "vm", "LJ5/a;", "", "Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;", "p", "LJ5/a;", "permissionStateBox", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Landroid/widget/LinearLayout;", "r", "Landroid/widget/LinearLayout;", "s", "containerSuccess", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PermissionsForAutoUpdateFragment extends BackButtonTelemetryTrackingFragment implements RelatedToWatchdog {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public StateBox<Object, EnumC6607b> permissionStateBox;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public LinearLayout container;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public LinearLayout containerSuccess;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$a */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;", "", "", "title", "summary", "<init>", "(Ljava/lang/String;III)V", "I", "getTitle", "()I", "getSummary", "Alarm", "Battery", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6606a {
        Alarm(C7996l.f29110Ng, C7996l.f29068Mg),
        Battery(C7996l.f29194Pg, C7996l.f29152Og);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final int summary;
        private final int title;

        EnumC6606a(int i10, int i11) {
            this.title = i10;
            this.summary = i11;
        }

        public static EnumEntries<EnumC6606a> getEntries() {
            return $ENTRIES;
        }

        public final int getSummary() {
            return this.summary;
        }

        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$b */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "AllEnabled", "AllDisabled", "AlarmDisabled", "BatteryDisabled", "InProgress", "Error", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6607b implements DataHashable {
        AllEnabled,
        AllDisabled,
        AlarmDisabled,
        BatteryDisabled,
        InProgress,
        Error;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC6607b> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$c */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6608c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24648a;

        static {
            int[] iArr = new int[EnumC6606a.values().length];
            try {
                iArr[EnumC6606a.Alarm.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6606a.Battery.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24648a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$d */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/O$b;", "it", "Le7/E;", "a", "(LI2/O$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6609d extends Lambda implements Function1<PermissionsForAutoUpdateViewModel.b, Unit> {
        public C6609d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23357a(PermissionsForAutoUpdateViewModel.b it) {
            EnumC6607b enumC6607b;
            StateBox stateBox;
            Intrinsics3.m34267g(it, "it");
            if (Intrinsics3.m34262b(it, PermissionsForAutoUpdateViewModel.b.C10916b.f4031a)) {
                enumC6607b = EnumC6607b.AllDisabled;
            } else if (Intrinsics3.m34262b(it, PermissionsForAutoUpdateViewModel.b.c.f4032a)) {
                enumC6607b = EnumC6607b.AllEnabled;
            } else if (Intrinsics3.m34262b(it, PermissionsForAutoUpdateViewModel.b.a.f4030a)) {
                enumC6607b = EnumC6607b.AlarmDisabled;
            } else if (Intrinsics3.m34262b(it, PermissionsForAutoUpdateViewModel.b.d.f4033a)) {
                enumC6607b = EnumC6607b.BatteryDisabled;
            } else if (Intrinsics3.m34262b(it, PermissionsForAutoUpdateViewModel.b.e.f4034a)) {
                enumC6607b = EnumC6607b.Error;
            } else {
                if (!Intrinsics3.m34262b(it, PermissionsForAutoUpdateViewModel.b.f.f4035a)) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC6607b = EnumC6607b.InProgress;
            }
            StateBox stateBox2 = PermissionsForAutoUpdateFragment.this.permissionStateBox;
            if ((stateBox2 != null ? (EnumC6607b) stateBox2.m6854b() : null) == enumC6607b || (stateBox = PermissionsForAutoUpdateFragment.this.permissionStateBox) == null) {
                return;
            }
            stateBox.m6853a(enumC6607b);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PermissionsForAutoUpdateViewModel.b bVar) {
            m23357a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$e */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6610e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f24651i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6610e(View view) {
            super(0);
            this.f24651i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PermissionsForAutoUpdateViewModel.m5130f(PermissionsForAutoUpdateFragment.this.m23351K(), 0L, 1, null);
            new Snack(this.f24651i).m14362r(C7996l.f29026Lg);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6611f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f24653i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Activity f24654j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$f$a */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<View, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f24655e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PermissionsForAutoUpdateFragment f24656i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Activity activity, PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
                super(1);
                this.f24655e = activity;
                this.f24656i = permissionsForAutoUpdateFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m23358a(View it) {
                Intrinsics3.m34267g(it, "it");
                Navigation2.m29027F(Navigation2.f32346a, this.f24655e, this.f24656i.m23348J().mo1645e(), null, false, 12, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                m23358a(view);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6611f(View view, Activity activity) {
            super(0);
            this.f24653i = view;
            this.f24654j = activity;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PermissionsForAutoUpdateViewModel.m5130f(PermissionsForAutoUpdateFragment.this.m23351K(), 0L, 1, null);
            ((Snack) ((Snack) SnackMessageBuilder.a.m14393b(new Snack(this.f24653i), C7989e.f27447d1, false, 2, null)).m14379E(FragmentExtensions.m23996e(PermissionsForAutoUpdateFragment.this, C7996l.f29278Rg, new Object[0], null, 4, null), new a(this.f24654j, PermissionsForAutoUpdateFragment.this)).m14362r(C7996l.f29236Qg)).m14369y();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$g */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6612g implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f24657a;

        public C6612g(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f24657a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f24657a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f24657a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6613h extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinearLayout f24658e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PermissionsForAutoUpdateFragment f24659i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FragmentActivity f24660j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$h$a */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PermissionsForAutoUpdateFragment f24661e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
                super(0);
                this.f24661e = permissionsForAutoUpdateFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f24661e.preloader;
                if (animationView == null) {
                    return;
                }
                animationView.setVisibility(8);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6613h(LinearLayout linearLayout, PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment, FragmentActivity fragmentActivity) {
            super(1);
            this.f24658e = linearLayout;
            this.f24659i = permissionsForAutoUpdateFragment;
            this.f24660j = fragmentActivity;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            this.f24658e.removeAllViews();
            Animation.m29565r(Animation.f32811a, new View[]{this.f24659i.preloader}, false, new View[]{this.f24658e}, false, new a(this.f24659i), 10, null);
            this.f24658e.addView(this.f24659i.m23352L(C7991g.f28250S3, this.f24660j, EnumC6606a.Alarm));
            this.f24658e.addView(this.f24659i.m23352L(C7991g.f28256T3, this.f24660j, EnumC6606a.Battery));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$i */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6614i extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinearLayout f24662e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PermissionsForAutoUpdateFragment f24663i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FragmentActivity f24664j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$i$a */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PermissionsForAutoUpdateFragment f24665e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
                super(0);
                this.f24665e = permissionsForAutoUpdateFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f24665e.preloader;
                if (animationView == null) {
                    return;
                }
                animationView.setVisibility(8);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6614i(LinearLayout linearLayout, PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment, FragmentActivity fragmentActivity) {
            super(1);
            this.f24662e = linearLayout;
            this.f24663i = permissionsForAutoUpdateFragment;
            this.f24664j = fragmentActivity;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            this.f24662e.removeAllViews();
            Animation.m29565r(Animation.f32811a, new View[]{this.f24663i.preloader}, false, new View[]{this.f24662e}, false, new a(this.f24663i), 10, null);
            this.f24662e.addView(this.f24663i.m23352L(C7991g.f28250S3, this.f24664j, EnumC6606a.Alarm));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$j */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6615j extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinearLayout f24666e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PermissionsForAutoUpdateFragment f24667i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FragmentActivity f24668j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$j$a */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PermissionsForAutoUpdateFragment f24669e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
                super(0);
                this.f24669e = permissionsForAutoUpdateFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f24669e.preloader;
                if (animationView == null) {
                    return;
                }
                animationView.setVisibility(8);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6615j(LinearLayout linearLayout, PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment, FragmentActivity fragmentActivity) {
            super(1);
            this.f24666e = linearLayout;
            this.f24667i = permissionsForAutoUpdateFragment;
            this.f24668j = fragmentActivity;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            this.f24666e.removeAllViews();
            Animation.m29565r(Animation.f32811a, new View[]{this.f24667i.preloader}, false, new View[]{this.f24666e}, false, new a(this.f24667i), 10, null);
            this.f24666e.addView(this.f24667i.m23352L(C7991g.f28250S3, this.f24668j, EnumC6606a.Battery));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$k */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6616k extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinearLayout f24670e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PermissionsForAutoUpdateFragment f24671i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$k$a */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PermissionsForAutoUpdateFragment f24672e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
                super(0);
                this.f24672e = permissionsForAutoUpdateFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f24672e.preloader;
                if (animationView != null) {
                    animationView.setVisibility(8);
                }
                LinearLayout linearLayout = this.f24672e.containerSuccess;
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6616k(LinearLayout linearLayout, PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
            super(1);
            this.f24670e = linearLayout;
            this.f24671i = permissionsForAutoUpdateFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            this.f24670e.removeAllViews();
            Animation.m29565r(Animation.f32811a, new View[]{this.f24671i.preloader}, false, new View[]{this.f24671i.containerSuccess}, false, new a(this.f24671i), 10, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$l */
    /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6617l extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinearLayout f24673e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PermissionsForAutoUpdateFragment f24674i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$l$a */
        /* JADX INFO: compiled from: PermissionsForAutoUpdateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PermissionsForAutoUpdateFragment f24675e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
                super(0);
                this.f24675e = permissionsForAutoUpdateFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f24675e.preloader;
                if (animationView != null) {
                    animationView.setVisibility(0);
                }
                LinearLayout linearLayout = this.f24675e.containerSuccess;
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(8);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6617l(LinearLayout linearLayout, PermissionsForAutoUpdateFragment permissionsForAutoUpdateFragment) {
            super(1);
            this.f24673e = linearLayout;
            this.f24674i = permissionsForAutoUpdateFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            this.f24673e.removeAllViews();
            Animation.m29565r(Animation.f32811a, new View[]{this.f24673e}, false, new View[]{this.f24674i.preloader}, false, new a(this.f24674i), 10, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$m */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6618m extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24676e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6618m(String str) {
            super(0);
            this.f24676e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f24676e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6619n extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24677e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6619n(String str) {
            super(0);
            this.f24677e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f24677e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$o */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6620o extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24678e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6620o(String str) {
            super(0);
            this.f24678e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f24678e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6621p extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f24679e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6621p(Fragment fragment) {
            super(0);
            this.f24679e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f24679e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6622q extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24680e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6622q(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f24680e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f24680e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6623r extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f24681e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6623r(Lazy5 lazy5) {
            super(0);
            this.f24681e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f24681e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.updates.PermissionsForAutoUpdateFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6624s extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24682e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f24683i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6624s(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f24682e = interfaceC10177a;
            this.f24683i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f24682e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f24683i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public PermissionsForAutoUpdateFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C6618m(null));
        this.bus = LazyJVM.m27662b(new C6619n(null));
        C6620o c6620o = new C6620o(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6622q(new C6621p(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(PermissionsForAutoUpdateViewModel.class), new C6623r(lazy5M27661a), new C6624s(null, lazy5M27661a), c6620o);
    }

    /* JADX INFO: renamed from: A */
    private final Bus m23340A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final Links m23348J() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: M */
    public static final void m23349M(EnumC6606a permission, PermissionsForAutoUpdateFragment this$0, Activity activity, View view, View view2) {
        Intrinsics3.m34267g(permission, "$permission");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(activity, "$activity");
        int i10 = C6608c.f24648a[permission.ordinal()];
        if (i10 == 1) {
            Intrinsics3.m34264d(view);
            this$0.m23354O(activity, view);
        } else {
            if (i10 != 2) {
                return;
            }
            Intrinsics3.m34264d(view);
            this$0.m23355P(activity, view);
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.AutomaticFiltersUpdate;
    }

    /* JADX INFO: renamed from: K */
    public final PermissionsForAutoUpdateViewModel m23351K() {
        return (PermissionsForAutoUpdateViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final View m23352L(int layout, final Activity activity, final EnumC6606a permission) {
        final View viewInflate = LayoutInflater.from(activity).inflate(layout, (ViewGroup) this.container, false);
        TextView textView = (TextView) viewInflate.findViewById(C7990f.f27965k6);
        if (textView != null) {
            textView.setText(permission.getTitle());
        }
        TextView textView2 = (TextView) viewInflate.findViewById(C7990f.f27954j6);
        if (textView2 != null) {
            textView2.setText(permission.getSummary());
        }
        Button button = (Button) viewInflate.findViewById(C7990f.f27943i6);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: n2.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PermissionsForAutoUpdateFragment.m23349M(permission, this, activity, viewInflate, view);
                }
            });
        }
        Intrinsics3.m34264d(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: renamed from: N */
    public final void m23353N() {
        RealTimeLiveData<PermissionsForAutoUpdateViewModel.b> realTimeLiveDataM5133h = m23351K().m5133h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5133h.observe(viewLifecycleOwner, new C6612g(new C6609d()));
    }

    /* JADX INFO: renamed from: O */
    public final void m23354O(Activity activity, View view) {
        m23351K().m5134i();
        Navigation2.m29029i(Navigation2.f32346a, activity, new C6610e(view), null, 4, null);
    }

    /* JADX INFO: renamed from: P */
    public final void m23355P(Activity activity, View view) {
        m23351K().m7880a(EventName2.AllowRunInBackgroundClick, mo9433c());
        m23351K().m7881b(EventRefererPage.RunInBackground, mo9433c());
        m23351K().m5134i();
        m23340A().mo35001a(Reflection.m34216b(PermissionsForAutoUpdateViewModel.BatterySettingsDialogShownEvent.class), new PermissionsForAutoUpdateViewModel.BatterySettingsDialogShownEvent(EventName2.AllowRunBatteryClick, mo9433c()));
        Navigation2.f32346a.m29044j(activity, new C6611f(view, activity));
    }

    /* JADX INFO: renamed from: Q */
    public final void m23356Q() {
        LinearLayout linearLayout;
        FragmentActivity activity = getActivity();
        if (activity == null || (linearLayout = this.container) == null) {
            return;
        }
        StateBoxBuilder stateBoxBuilderM6856a = new StateBoxBuilder(new Object()).m6856a(EnumC6607b.AllDisabled, new C6613h(linearLayout, this, activity)).m6856a(EnumC6607b.AlarmDisabled, new C6614i(linearLayout, this, activity)).m6856a(EnumC6607b.BatteryDisabled, new C6615j(linearLayout, this, activity)).m6856a(EnumC6607b.AllEnabled, new C6616k(linearLayout, this));
        EnumC6607b enumC6607b = EnumC6607b.InProgress;
        this.permissionStateBox = stateBoxBuilderM6856a.m6856a(enumC6607b, new C6617l(linearLayout, this)).m6858c(enumC6607b);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28394o1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        m23351K().m5133h().removeObservers(getViewLifecycleOwner());
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m23351K().m5134i();
        m23351K().m5131e(1000L);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.preloader = (AnimationView) view.findViewById(C7990f.f28076u7);
        this.container = (LinearLayout) view.findViewById(C7990f.f28049s2);
        this.containerSuccess = (LinearLayout) view.findViewById(C7990f.f28060t2);
        m23356Q();
        m23353N();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m23351K(), null, 1, null);
    }
}
