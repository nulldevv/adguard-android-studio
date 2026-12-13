package com.adguard.android.p269ui.fragment.p271tv.dev_only;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.adguard.android.p269ui.fragment.p271tv.dev_only.TvDialogCustomTelemetryUrlFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TVConstructLEIT;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p175T3.ConstructLEITExtensions;
import p175T3.RequestFocusExtensions;
import p289e.C5310e;
import p289e.C5311f;
import p304f4.TvSoftInputModeAssistant;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p439t.DevSettingsManager;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogCustomTelemetryUrlFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/dev_only/TvDialogCustomTelemetryUrlFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Lt/a;", "j", "Lm6/g;", "s", "()Lt/a;", "devSettingsManager", "Lf4/e;", "k", "Lf4/e;", "softInputAssistant", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "input", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogCustomTelemetryUrlFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 devSettingsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TvSoftInputModeAssistant softInputAssistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TVConstructLEIT input;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$a */
    /* JADX INFO: compiled from: TvDialogCustomTelemetryUrlFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3982a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f10330i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3982a(Button button) {
            super(0);
            this.f10330i = button;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FragmentExtensions.m12052g(TvDialogCustomTelemetryUrlFragment.this);
            Button button = this.f10330i;
            if (button != null) {
                button.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3983b extends Lambda implements InterfaceC0107a<DevSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10331e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3983b(String str) {
            super(0);
            this.f10331e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, t.a] */
        @Override // p016B6.InterfaceC0107a
        public final DevSettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DevSettingsManager.class), this.f10331e);
        }
    }

    public TvDialogCustomTelemetryUrlFragment() {
        DI di = DI.f21784a;
        this.devSettingsManager = LazyJVM.m21605a(new C3983b(null));
        this.softInputAssistant = new TvSoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: s */
    private final DevSettingsManager m11544s() {
        return (DevSettingsManager) this.devSettingsManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public static final void m11545t(TvDialogCustomTelemetryUrlFragment this$0, View view) {
        String trimmedText;
        Intrinsics.m19859f(this$0, "this$0");
        DevSettingsManager devSettingsManagerM11544s = this$0.m11544s();
        TVConstructLEIT tVConstructLEIT = this$0.input;
        if (tVConstructLEIT == null || (trimmedText = tVConstructLEIT.getTrimmedText()) == null) {
            trimmedText = "";
        }
        devSettingsManagerM11544s.m24260d(trimmedText);
        this$0.m1725n();
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.input;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12407O, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TvSoftInputModeAssistant tvSoftInputModeAssistant = this.softInputAssistant;
        View viewFindViewById = view.findViewById(C5310e.f12362q1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        tvSoftInputModeAssistant.m14829g(viewFindViewById);
        this.input = (TVConstructLEIT) view.findViewById(C5310e.f12249F0);
        Button button = (Button) view.findViewById(C5310e.f12272N);
        TVConstructLEIT tVConstructLEIT = this.input;
        if (tVConstructLEIT != null) {
            tVConstructLEIT.setText(m11544s().m24257a());
            ConstructEditText editTextView = tVConstructLEIT.getEditTextView();
            if (editTextView != null) {
                RequestFocusExtensions.m6323e(editTextView, 0L, false, 3, null);
            }
            ConstructLEITExtensions.m6308a(tVConstructLEIT, new C3982a(button));
        }
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: I1.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDialogCustomTelemetryUrlFragment.m11545t(this.f2001e, view2);
                }
            });
        }
    }
}
