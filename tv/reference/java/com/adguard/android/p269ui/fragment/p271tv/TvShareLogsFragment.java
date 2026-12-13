package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import androidx.p516lifecycle.Lifecycle;
import com.adguard.android.management.SupportManager;
import com.adguard.android.p269ui.fragment.p271tv.TvShareLogsFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TVConstructLEIT;
import p003A2.StringExtensions;
import p016B6.InterfaceC0107a;
import p056G1.TvFocusableNavigationFragment;
import p058G3.TvDialog3;
import p175T3.ConstructLEITExtensions;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p304f4.TvSoftInputModeAssistant;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvShareLogsFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006*"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;", "LG1/J;", "<init>", "()V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "r", "()Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "sourceView", "v", "(Landroid/view/View;)V", "Lcom/adguard/android/management/SupportManager;", "j", "Lm6/g;", "s", "()Lcom/adguard/android/management/SupportManager;", "supportManager", "Lf4/e;", "k", "Lf4/e;", "softInputAssistant", "Landroid/widget/Button;", "l", "Landroid/widget/Button;", "sendButton", "m", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;", "emailInput", "n", "messageInput", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvShareLogsFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 supportManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TvSoftInputModeAssistant softInputAssistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Button sendButton;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TVConstructLEIT emailInput;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TVConstructLEIT messageInput;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvShareLogsFragment$a */
    /* JADX INFO: compiled from: TvShareLogsFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3925a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TVConstructLEIT f10154e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3925a(TVConstructLEIT tVConstructLEIT) {
            super(0);
            this.f10154e = tVConstructLEIT;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Editable text;
            this.f10154e.requestFocus();
            ConstructEditText editTextView = this.f10154e.getEditTextView();
            if (editTextView == null || (text = editTextView.getText()) == null) {
                return;
            }
            text.clear();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvShareLogsFragment$b */
    /* JADX INFO: compiled from: TvShareLogsFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3926b extends Lambda implements InterfaceC0107a<Unit> {
        public C3926b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FragmentExtensions.m12052g(TvShareLogsFragment.this);
            TVConstructLEIT tVConstructLEIT = TvShareLogsFragment.this.messageInput;
            if (tVConstructLEIT != null) {
                tVConstructLEIT.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c */
    /* JADX INFO: compiled from: TvShareLogsFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3927c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TVConstructLEIT f10156e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3927c(TVConstructLEIT tVConstructLEIT) {
            super(0);
            this.f10156e = tVConstructLEIT;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Editable text;
            this.f10156e.requestFocus();
            ConstructEditText editTextView = this.f10156e.getEditTextView();
            if (editTextView == null || (text = editTextView.getText()) == null) {
                return;
            }
            text.clear();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvShareLogsFragment$d */
    /* JADX INFO: compiled from: TvShareLogsFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3928d extends Lambda implements InterfaceC0107a<Unit> {
        public C3928d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FragmentExtensions.m12052g(TvShareLogsFragment.this);
            Button button = TvShareLogsFragment.this.sendButton;
            if (button != null) {
                button.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvShareLogsFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3929e extends Lambda implements InterfaceC0107a<SupportManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10158e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3929e(String str) {
            super(0);
            this.f10158e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.adguard.android.management.SupportManager, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SupportManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SupportManager.class), this.f10158e);
        }
    }

    public TvShareLogsFragment() {
        DI di = DI.f21784a;
        this.supportManager = LazyJVM.m21605a(new C3929e(null));
        this.softInputAssistant = new TvSoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: t */
    public static final void m11450t(TvShareLogsFragment this$0, View view, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        if (z9) {
            FragmentExtensions.m12052g(this$0);
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m11451u(TvShareLogsFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19856c(view);
        this$0.m11454v(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12434h0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TvSoftInputModeAssistant tvSoftInputModeAssistant = this.softInputAssistant;
        View viewFindViewById = view.findViewById(C5310e.f12362q1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        tvSoftInputModeAssistant.m14829g(viewFindViewById);
        this.sendButton = (Button) view.findViewById(C5310e.f12365r1);
        this.emailInput = (TVConstructLEIT) view.findViewById(C5310e.f12373u0);
        this.messageInput = (TVConstructLEIT) view.findViewById(C5310e.f12297V0);
        TVConstructLEIT tVConstructLEIT = this.emailInput;
        if (tVConstructLEIT != null) {
            tVConstructLEIT.setEndIconClickListener(new C3925a(tVConstructLEIT));
            ConstructLEITExtensions.m6308a(tVConstructLEIT, new C3926b());
        }
        TVConstructLEIT tVConstructLEIT2 = this.messageInput;
        if (tVConstructLEIT2 != null) {
            tVConstructLEIT2.setEndIconClickListener(new C3927c(tVConstructLEIT2));
            ConstructLEITExtensions.m6308a(tVConstructLEIT2, new C3928d());
        }
        Button button = this.sendButton;
        if (button != null) {
            button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: G1.O
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z9) {
                    TvShareLogsFragment.m11450t(this.f1380e, view2, z9);
                }
            });
        }
        Button button2 = this.sendButton;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: G1.P
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvShareLogsFragment.m11451u(this.f1381e, view2);
                }
            });
        }
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: r, reason: from getter and merged with bridge method [inline-methods] */
    public TVConstructLEIT getPrivacyPolicy() {
        return this.emailInput;
    }

    /* JADX INFO: renamed from: s */
    public final SupportManager m11453s() {
        return (SupportManager) this.supportManager.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final void m11454v(View sourceView) {
        String trimmedText;
        String trimmedText2;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        TVConstructLEIT tVConstructLEIT = this.emailInput;
        String str = "";
        if (tVConstructLEIT == null || (trimmedText = tVConstructLEIT.getTrimmedText()) == null) {
            trimmedText = "";
        }
        TVConstructLEIT tVConstructLEIT2 = this.messageInput;
        if (tVConstructLEIT2 != null && (trimmedText2 = tVConstructLEIT2.getTrimmedText()) != null) {
            str = trimmedText2;
        }
        if (trimmedText.length() == 0) {
            TVConstructLEIT tVConstructLEIT3 = this.emailInput;
            if (tVConstructLEIT3 != null) {
                tVConstructLEIT3.m12271o(C5315j.f12672b4, 1);
            }
            TVConstructLEIT tVConstructLEIT4 = this.emailInput;
            if (tVConstructLEIT4 != null) {
                tVConstructLEIT4.requestFocus();
                return;
            }
            return;
        }
        if (!StringExtensions.m111f(trimmedText)) {
            TVConstructLEIT tVConstructLEIT5 = this.emailInput;
            if (tVConstructLEIT5 != null) {
                tVConstructLEIT5.m12271o(C5315j.f12666a4, 1);
            }
            TVConstructLEIT tVConstructLEIT6 = this.emailInput;
            if (tVConstructLEIT6 != null) {
                tVConstructLEIT6.requestFocus();
                return;
            }
            return;
        }
        TVConstructLEIT tVConstructLEIT7 = this.emailInput;
        if (tVConstructLEIT7 != null) {
            tVConstructLEIT7.m12269m();
        }
        m11453s().m10465j(trimmedText, str, true, SupportManager.FeedbackType.BugReport);
        FragmentExtensions.m12053h(this);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("share logs result", activity, lifecycle, C5312g.f12498u, 0, null, sourceView, 48, null);
    }
}
