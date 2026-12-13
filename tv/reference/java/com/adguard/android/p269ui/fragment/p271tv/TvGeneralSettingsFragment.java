package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p516lifecycle.Lifecycle;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.fragment.p271tv.TvGeneralSettingsFragment;
import com.adguard.android.storage.LogLevel;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import p016B6.InterfaceC0107a;
import p058G3.TvDialog3;
import p111M2.EventsManager;
import p181U0.SettingsManager;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvGeneralSettingsFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0018R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/adguard/android/storage/LogLevel;", "", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/storage/LogLevel;)I", "sourceView", "o", "(Landroid/view/View;)V", "n", "m", "LU0/a;", "e", "Lm6/g;", "h", "()LU0/a;", "settingsManager", "LM2/s;", "g", "()LM2/s;", "eventsManager", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "j", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "logLevel", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvGeneralSettingsFragment extends Fragment {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 eventsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ConstructITI logLevel;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$a */
    /* JADX INFO: compiled from: TvGeneralSettingsFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3905a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10107a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.Debug.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10107a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$b */
    /* JADX INFO: compiled from: TvGeneralSettingsFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3906b extends Lambda implements Function1<Boolean, Unit> {
        public C3906b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11419a(boolean z9) {
            TvGeneralSettingsFragment.this.m11410h().mo6445b1(z9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11419a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$c */
    /* JADX INFO: compiled from: TvGeneralSettingsFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3907c extends Lambda implements Function1<Boolean, Unit> {
        public C3907c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11420a(boolean z9) {
            TvGeneralSettingsFragment.this.m11410h().mo6438Q0(z9);
            if (z9) {
                TvGeneralSettingsFragment.this.m11414g().mo4041a();
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11420a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$d */
    /* JADX INFO: compiled from: TvGeneralSettingsFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3908d extends Lambda implements Function1<Boolean, Unit> {
        public C3908d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11421a(boolean z9) {
            TvGeneralSettingsFragment.this.m11410h().mo6432K1(z9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11421a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3909e extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10111e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3909e(String str) {
            super(0);
            this.f10111e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f10111e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvGeneralSettingsFragment$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3910f extends Lambda implements InterfaceC0107a<EventsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10112e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3910f(String str) {
            super(0);
            this.f10112e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [M2.s, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final EventsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(EventsManager.class), this.f10112e);
        }
    }

    public TvGeneralSettingsFragment() {
        DI di = DI.f21784a;
        this.settingsManager = LazyJVM.m21605a(new C3909e(null));
        this.eventsManager = LazyJVM.m21605a(new C3910f(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final SettingsManager m11410h() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: j */
    public static final void m11411j(TvGeneralSettingsFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19856c(view);
        this$0.m11417n(view);
    }

    /* JADX INFO: renamed from: k */
    public static final void m11412k(TvGeneralSettingsFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19856c(view);
        this$0.m11416m(view);
    }

    /* JADX INFO: renamed from: l */
    public static final void m11413l(TvGeneralSettingsFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19856c(view);
        this$0.m11418o(view);
    }

    /* JADX INFO: renamed from: g */
    public final EventsManager m11414g() {
        return (EventsManager) this.eventsManager.getValue();
    }

    @StringRes
    /* JADX INFO: renamed from: i */
    public final int m11415i(LogLevel logLevel) {
        int i9 = C3905a.f10107a[logLevel.ordinal()];
        if (i9 == 1) {
            return C5315j.f12755p3;
        }
        if (i9 == 2) {
            return C5315j.f12749o3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: m */
    public final void m11416m(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("Advanced", activity, lifecycle, C5312g.f12483f, 0, null, sourceView, 48, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m11417n(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("Clear statistics", activity, lifecycle, C5312g.f12486i, 0, null, sourceView, 48, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m11418o(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("Logging level", activity, lifecycle, C5312g.f12493p, 0, null, sourceView, 48, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12411S, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ConstructITI constructITI = this.logLevel;
        if (constructITI != null) {
            constructITI.setMiddleSummary(FragmentExtensions.m12051f(this, C5315j.f12761q3, new Object[]{FragmentExtensions.m12051f(this, m11415i(m11410h().mo6430F()), new Object[0], null, 4, null)}, null, 4, null));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TvConstructITS tvConstructITS = (TvConstructITS) view.findViewById(C5310e.f12254H);
        tvConstructITS.m12305k(m11410h().mo6453i0(), new C3908d());
        ((TvConstructITS) view.findViewById(C5310e.f12322d0)).m12305k(m11410h().mo6450f(), new C3906b());
        ((TvConstructITS) view.findViewById(C5310e.f12244D1)).m12305k(m11410h().mo6455m(), new C3907c());
        ((ConstructITI) view.findViewById(C5310e.f12293U)).setOnClickListener(new View.OnClickListener() { // from class: G1.K
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvGeneralSettingsFragment.m11411j(this.f1376e, view2);
            }
        });
        ((ConstructITI) view.findViewById(C5310e.f12233A)).setOnClickListener(new View.OnClickListener() { // from class: G1.L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvGeneralSettingsFragment.m11412k(this.f1377e, view2);
            }
        });
        ConstructITI constructITI = (ConstructITI) view.findViewById(C5310e.f12285R0);
        constructITI.setOnClickListener(new View.OnClickListener() { // from class: G1.M
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvGeneralSettingsFragment.m11413l(this.f1378e, view2);
            }
        });
        this.logLevel = constructITI;
        tvConstructITS.requestFocus();
    }
}
