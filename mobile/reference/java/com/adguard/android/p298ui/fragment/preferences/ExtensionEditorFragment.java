package com.adguard.android.p298ui.fragment.preferences;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.fragment.preferences.ExtensionEditorFragment;
import com.adguard.android.p298ui.view.ThumbDraggableVerticalScrollBarScrollView;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.LifecycleOwnerExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.io.Serializable;
import p020C.Extension;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.ListenerExtensions;
import p225W4.ShadowExtensions2;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p281b5.DefaultSnackbarWrapper;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.MapsJVM;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.ExtensionEditorViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ExtensionEditorFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 =2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u001cJ\u001f\u0010&\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020(*\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020(*\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010*J\u0013\u0010-\u001a\u00020(*\u00020,H\u0002¢\u0006\u0004\b-\u0010.J-\u00105\u001a\u0004\u0018\u00010\u00172\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00172\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\u0004H\u0016¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010\u0003R\u001b\u0010E\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;", "LP1/j;", "<init>", "()V", "Le7/E;", "M", "LI2/v$b;", "configuration", "T", "(LI2/v$b;)V", "LI2/v$f;", "notifyAction", "P", "(LI2/v$f;)V", "R", "LI2/v$d;", "mode", "LI2/v$h;", "successKind", "Y", "(LI2/v$d;LI2/v$h;)V", "LC/a;", "extension", "Landroid/view/View;", "sourceView", "W", "(LC/a;Landroid/view/View;)V", "X", "(Landroid/view/View;)V", "Z", "N", "S", "rootView", "U", "Landroid/widget/EditText;", "editText", "", "keyboardHeight", "K", "(Landroid/widget/EditText;I)V", "", "b0", "(LI2/v$b;)Ljava/lang/String;", "Q", "LI2/v$c;", "a0", "(LI2/v$c;)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "", "v", "()Z", "onDestroyView", "LI2/v;", "m", "Le7/g;", "L", "()LI2/v;", "vm", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "n", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "editorInput", "Landroid/widget/Button;", "p", "Landroid/widget/Button;", "saveButton", "Landroid/widget/TextView;", "q", "Landroid/widget/TextView;", "titleTextView", "r", "collapsedTitleTextView", "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;", "s", "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;", "scrollView", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "t", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "Lg5/q;", "u", "Lg5/q;", "softInputModeAssistant", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionEditorFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT editorInput;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Button saveButton;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public TextView titleTextView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public TextView collapsedTitleTextView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ThumbDraggableVerticalScrollBarScrollView scrollView;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public CollapsingView collapsingView;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$b */
    /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5255b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18542a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f18543b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f18544c;

        static {
            int[] iArr = new int[ExtensionEditorViewModel.h.values().length];
            try {
                iArr[ExtensionEditorViewModel.h.Replace.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExtensionEditorViewModel.h.Save.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18542a = iArr;
            int[] iArr2 = new int[ExtensionEditorViewModel.e.values().length];
            try {
                iArr2[ExtensionEditorViewModel.e.Userscript.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ExtensionEditorViewModel.e.Userstyle.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f18543b = iArr2;
            int[] iArr3 = new int[ExtensionEditorViewModel.c.values().length];
            try {
                iArr3[ExtensionEditorViewModel.c.UnsupportedUserStyle.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[ExtensionEditorViewModel.c.ParseError.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[ExtensionEditorViewModel.c.NameTooLong.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f18544c = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$c */
    /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/v$b;", "conf", "Le7/E;", "a", "(LI2/v$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5256c extends Lambda implements Function1<ExtensionEditorViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18546i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$c$a */
        /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionEditorFragment f18547e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionEditorFragment extensionEditorFragment) {
                super(0);
                this.f18547e = extensionEditorFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f18547e.preloader;
                if (animationView != null) {
                    animationView.m24171e();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5256c(View view) {
            super(1);
            this.f18546i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m19254a(ExtensionEditorViewModel.Configuration conf) {
            Intrinsics3.m34267g(conf, "conf");
            Animation.f32811a.m29574o(new View[]{ExtensionEditorFragment.this.preloader}, true, new View[]{this.f18546i.findViewById(C7990f.f28071u2), this.f18546i.findViewById(C7990f.f28088v8)}, true, new a(ExtensionEditorFragment.this));
            ExtensionEditorFragment.this.m19246T(conf);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ExtensionEditorViewModel.Configuration configuration) {
            m19254a(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$e */
    /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5258e extends Lambda implements Function1<ThumbDraggableVerticalScrollBarScrollView, Unit> {
        public C5258e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19255a(ThumbDraggableVerticalScrollBarScrollView it) {
            Intrinsics3.m34267g(it, "it");
            if (it.canScrollVertically(1)) {
                CollapsingView collapsingView = ExtensionEditorFragment.this.collapsingView;
                if (collapsingView != null) {
                    collapsingView.setExpanded(false);
                }
                it.fullScroll(130);
                it.pageScroll(130);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView) {
            m19255a(thumbDraggableVerticalScrollBarScrollView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$f */
    /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5259f extends Lambda implements Function1<ConstructEditText, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Insets f18551i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Insets f18552j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5259f(Insets insets, Insets insets2) {
            super(1);
            this.f18551i = insets;
            this.f18552j = insets2;
        }

        /* JADX INFO: renamed from: a */
        public final void m19256a(ConstructEditText it) {
            Intrinsics3.m34267g(it, "it");
            ExtensionEditorFragment.this.m19238K(it, this.f18551i.bottom - this.f18552j.bottom);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m19256a(constructEditText);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g */
    /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5260g extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f18554i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g$a */
        /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionEditorFragment f18555e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Extension f18556i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11212a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionEditorFragment f18557e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Extension f18558i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11212a(ExtensionEditorFragment extensionEditorFragment, Extension extension) {
                    super(1);
                    this.f18557e = extensionEditorFragment;
                    this.f18558i = extension;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19260c(ExtensionEditorFragment this$0, Extension extension, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(extension, "$extension");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19239L().m6138C(extension);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m19261b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29830ei);
                    final ExtensionEditorFragment extensionEditorFragment = this.f18557e;
                    final Extension extension = this.f18558i;
                    positive.m1757e(new DialogInterface.b() { // from class: W1.u0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ExtensionEditorFragment.C5260g.a.C11212a.m19260c(extensionEditorFragment, extension, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19261b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionEditorFragment extensionEditorFragment, Extension extension) {
                super(1);
                this.f18555e = extensionEditorFragment;
                this.f18556i = extension;
            }

            /* JADX INFO: renamed from: a */
            public final void m19258a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11212a(this.f18555e, this.f18556i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19258a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5260g(Extension extension) {
            super(1);
            this.f18554i = extension;
        }

        /* JADX INFO: renamed from: a */
        public final void m19257a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29873fi);
            defaultDialog.m1281o().m1315g(C7996l.f29787di);
            defaultDialog.m1296A(new a(ExtensionEditorFragment.this, this.f18554i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19257a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h */
    /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5261h extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h$a */
        /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionEditorFragment f18560e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11213a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionEditorFragment f18561e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11213a(ExtensionEditorFragment extensionEditorFragment) {
                    super(1);
                    this.f18561e = extensionEditorFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19265c(ExtensionEditorFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    this$0.m19244R();
                }

                /* JADX INFO: renamed from: b */
                public final void m19266b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30456t6);
                    final ExtensionEditorFragment extensionEditorFragment = this.f18561e;
                    positive.m1757e(new DialogInterface.b() { // from class: W1.v0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ExtensionEditorFragment.C5261h.a.C11213a.m19265c(extensionEditorFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19266b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionEditorFragment extensionEditorFragment) {
                super(1);
                this.f18560e = extensionEditorFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19263a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11213a(this.f18560e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19263a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5261h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19262a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30542v6);
            defaultDialog.m1281o().m1315g(C7996l.f30499u6);
            defaultDialog.m1296A(new a(ExtensionEditorFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19262a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$i */
    /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5262i extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$i$a */
        /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionEditorFragment f18563e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11214a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionEditorFragment f18564e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11214a(ExtensionEditorFragment extensionEditorFragment) {
                    super(1);
                    this.f18564e = extensionEditorFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m19270c(ExtensionEditorFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19244R();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m19271b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30671y6);
                    final ExtensionEditorFragment extensionEditorFragment = this.f18564e;
                    positive.m1757e(new DialogInterface.b() { // from class: W1.w0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ExtensionEditorFragment.C5262i.a.C11214a.m19270c(extensionEditorFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19271b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$i$a$b */
            /* JADX INFO: compiled from: ExtensionEditorFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionEditorFragment f18565e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ExtensionEditorFragment extensionEditorFragment) {
                    super(1);
                    this.f18565e = extensionEditorFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m19273c(ExtensionEditorFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19241N();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m19274b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f30585w6);
                    final ExtensionEditorFragment extensionEditorFragment = this.f18565e;
                    neutral.m1757e(new DialogInterface.b() { // from class: W1.x0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ExtensionEditorFragment.C5262i.a.b.m19273c(extensionEditorFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19274b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionEditorFragment extensionEditorFragment) {
                super(1);
                this.f18563e = extensionEditorFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19268a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11214a(this.f18563e));
                buttons.m1770o(new b(this.f18563e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19268a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5262i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19267a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30714z6);
            defaultDialog.m1281o().m1315g(C7996l.f30628x6);
            defaultDialog.m1296A(new a(ExtensionEditorFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19267a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$j */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5263j extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18566e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5263j(String str) {
            super(0);
            this.f18566e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18566e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5264k extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18567e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5264k(Fragment fragment) {
            super(0);
            this.f18567e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18567e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5265l extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18568e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5265l(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18568e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18568e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5266m extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18569e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5266m(Lazy5 lazy5) {
            super(0);
            this.f18569e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18569e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5267n extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18570e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18571i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5267n(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18570e = interfaceC10177a;
            this.f18571i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18570e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18571i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public ExtensionEditorFragment() {
        C5263j c5263j = new C5263j(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5265l(new C5264k(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ExtensionEditorViewModel.class), new C5266m(lazy5M27661a), new C5267n(null, lazy5M27661a), c5263j);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: O */
    public static final void m19236O(ExtensionEditorFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m19244R();
    }

    /* JADX INFO: renamed from: V */
    public static final WindowInsetsCompat m19237V(Button saveButton, ConstructLEIT editorInput, ConstraintLayout.LayoutParams layoutParams, int i10, ExtensionEditorFragment this$0, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(saveButton, "$saveButton");
        Intrinsics3.m34267g(editorInput, "$editorInput");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        Insets insets2 = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        Insets insets3 = windowInsets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets3, "getInsets(...)");
        int i11 = insets.bottom;
        boolean z9 = i11 > 0;
        if (layoutParams != null) {
            if (z9) {
                i10 = Math.max((i11 - insets3.bottom) - insets2.bottom, 0);
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i10;
            saveButton.setLayoutParams(layoutParams);
        }
        ConstructEditText editTextView = editorInput.getEditTextView();
        if (editTextView != null) {
            ListenerExtensions.m13000b(editTextView, this$0.new C5259f(insets, insets3));
        }
        return windowInsets;
    }

    /* JADX INFO: renamed from: K */
    public final void m19238K(EditText editText, int keyboardHeight) {
        Layout layout;
        int selectionStart;
        if (editText.isFocused() && (layout = editText.getLayout()) != null && (selectionStart = editText.getSelectionStart()) >= 0) {
            int lineForOffset = layout.getLineForOffset(selectionStart);
            editText.requestRectangleOnScreen(new Rect(0, layout.getLineTop(lineForOffset), editText.getWidth(), layout.getLineBottom(lineForOffset) + keyboardHeight));
        }
    }

    /* JADX INFO: renamed from: L */
    public final ExtensionEditorViewModel m19239L() {
        return (ExtensionEditorViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final void m19240M() {
        String trimmedText;
        ConstructLEIT constructLEIT = this.editorInput;
        if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
            m19241N();
        } else {
            m19239L().m6136A(trimmedText);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m19241N() {
        FragmentExtensions.m23993b(this, false, null, 2, null);
    }

    /* JADX INFO: renamed from: P */
    public final void m19242P(ExtensionEditorViewModel.f notifyAction) {
        Button button = this.saveButton;
        if (button == null) {
            return;
        }
        if (notifyAction instanceof ExtensionEditorViewModel.f.DuplicateName) {
            m19248W(((ExtensionEditorViewModel.f.DuplicateName) notifyAction).getExtension(), button);
        } else if (Intrinsics3.m34262b(notifyAction, ExtensionEditorViewModel.f.b.f5152a)) {
            m19241N();
        } else if (Intrinsics3.m34262b(notifyAction, ExtensionEditorViewModel.f.c.f5153a)) {
            m19249X(button);
        } else if (Intrinsics3.m34262b(notifyAction, ExtensionEditorViewModel.f.d.f5154a)) {
            m19251Z();
        }
        m19239L().m6146x();
    }

    /* JADX INFO: renamed from: Q */
    public final String m19243Q(ExtensionEditorViewModel.Configuration configuration) {
        ExtensionEditorViewModel.d mode = configuration.getMode();
        if (mode instanceof ExtensionEditorViewModel.d.b) {
            String string = getString(C7996l.f30413s6);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (!Intrinsics3.m34262b(mode, ExtensionEditorViewModel.d.a.f5149a)) {
            throw new NoWhenBranchMatchedException();
        }
        String string2 = getString(C7996l.f30370r6);
        Intrinsics3.m34266f(string2, "getString(...)");
        return string2;
    }

    /* JADX INFO: renamed from: R */
    public final void m19244R() {
        ConstructLEIT constructLEIT = this.editorInput;
        if (constructLEIT == null) {
            return;
        }
        String trimmedText = constructLEIT.getTrimmedText();
        if (trimmedText == null || StringsJVM.m8997y(trimmedText)) {
            constructLEIT.m24367y(C7996l.f28542A6, 1);
        } else {
            m19239L().m6141F(trimmedText);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m19245S() {
        ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView = this.scrollView;
        if (thumbDraggableVerticalScrollBarScrollView != null) {
            ListenerExtensions.m13000b(thumbDraggableVerticalScrollBarScrollView, new C5258e());
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m19246T(ExtensionEditorViewModel.Configuration configuration) {
        ConstructLEIT constructLEIT;
        NavController navControllerM23994c;
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        String strM19253b0 = m19253b0(configuration);
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setText(strM19253b0);
        }
        TextView textView2 = this.collapsedTitleTextView;
        if (textView2 != null) {
            textView2.setText(strM19253b0);
        }
        Button button = this.saveButton;
        if (button != null) {
            button.setText(m19243Q(configuration));
        }
        ConstructLEIT constructLEIT2 = this.editorInput;
        String trimmedText = constructLEIT2 != null ? constructLEIT2.getTrimmedText() : null;
        if ((trimmedText == null || StringsJVM.m8997y(trimmedText)) && (constructLEIT = this.editorInput) != null) {
            constructLEIT.setText(configuration.getSource());
        }
        ExtensionEditorViewModel.g state = configuration.getState();
        if (Intrinsics3.m34262b(state, ExtensionEditorViewModel.g.a.f5155a)) {
            ConstructLEIT constructLEIT3 = this.editorInput;
            if (constructLEIT3 != null) {
                constructLEIT3.m24364v();
            }
        } else if (state instanceof ExtensionEditorViewModel.g.SourceError) {
            ConstructLEIT constructLEIT4 = this.editorInput;
            if (constructLEIT4 != null) {
                constructLEIT4.m24368z(m19252a0(((ExtensionEditorViewModel.g.SourceError) state).getError()), 1);
            }
            m19245S();
        } else if (state instanceof ExtensionEditorViewModel.g.Success) {
            ExtensionEditorViewModel.g.Success success = (ExtensionEditorViewModel.g.Success) state;
            String extensionName = success.getExtensionName();
            if (extensionName != null && (navControllerM23994c = FragmentExtensions.m23994c(this)) != null && (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
                savedStateHandle.set("extension_result_name", extensionName);
            }
            m19250Y(configuration.getMode(), success.getKind());
            m19241N();
        }
        ExtensionEditorViewModel.f notifyAction = configuration.getNotifyAction();
        if (notifyAction != null) {
            m19242P(notifyAction);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m19247U(View rootView) {
        final ConstructLEIT constructLEIT;
        final Button button = this.saveButton;
        if (button == null || (constructLEIT = this.editorInput) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        final ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        final int i10 = layoutParams2 != null ? ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin : 0;
        ViewCompat.setOnApplyWindowInsetsListener(rootView, new OnApplyWindowInsetsListener() { // from class: W1.t0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return ExtensionEditorFragment.m19237V(button, constructLEIT, layoutParams2, i10, this, view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public final void m19248W(Extension extension, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Duplicate extension dialog", null, sourceView, new C5260g(extension), 4, null);
    }

    /* JADX INFO: renamed from: X */
    public final void m19249X(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Failed to save extension dialog", null, sourceView, new C5261h(), 4, null);
    }

    /* JADX INFO: renamed from: Y */
    public final void m19250Y(ExtensionEditorViewModel.d mode, ExtensionEditorViewModel.h successKind) {
        int i10;
        View view = getView();
        if (view == null) {
            return;
        }
        int i11 = C5255b.f18542a[successKind.ordinal()];
        if (i11 == 1) {
            i10 = C7996l.f28757F6;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics3.m34262b(mode, ExtensionEditorViewModel.d.a.f5149a)) {
                i10 = C7996l.f28714E6;
            } else {
                if (!(mode instanceof ExtensionEditorViewModel.d.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = C7996l.f28800G6;
            }
        }
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) SnackMessageBuilder.a.m14392a((SnackMessageBuilder) new Snack(view).m14362r(i10), true, null, 2, null)).m14355j();
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m19251Z() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Unsaved extension dialog", null, null, new C5262i(), 4, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final String m19252a0(ExtensionEditorViewModel.c cVar) {
        int i10 = C5255b.f18544c[cVar.ordinal()];
        if (i10 == 1) {
            String string = getString(C7996l.f28560Ai);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (i10 == 2) {
            String string2 = getString(C7996l.f28585B6);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = getString(C7996l.f30603wi);
        Intrinsics3.m34266f(string3, "getString(...)");
        return string3;
    }

    /* JADX INFO: renamed from: b0 */
    public final String m19253b0(ExtensionEditorViewModel.Configuration configuration) {
        String string;
        int i10 = C5255b.f18543b[configuration.getType().ordinal()];
        if (i10 == 1) {
            string = getString(C7996l.f30026j6);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = getString(C7996l.f30069k6);
        }
        Intrinsics3.m34264d(string);
        ExtensionEditorViewModel.d mode = configuration.getMode();
        if (mode instanceof ExtensionEditorViewModel.d.b) {
            String string2 = getString(C7996l.f28671D6, string);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        if (!Intrinsics3.m34262b(mode, ExtensionEditorViewModel.d.a.f5149a)) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = getString(C7996l.f28628C6, string);
        Intrinsics3.m34266f(string3, "getString(...)");
        return string3;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28187I0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentExtensions.m23997f(this);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String trimmedText;
        super.onPause();
        this.softInputModeAssistant.m29079p();
        ConstructLEIT constructLEIT = this.editorInput;
        if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
            return;
        }
        m19239L().m6143H(trimmedText);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.softInputModeAssistant.m29074k();
        m19239L().m6142G();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.preloader = (AnimationView) view.findViewById(C7990f.f28076u7);
        this.titleTextView = (TextView) view.findViewById(C7990f.f28133z9);
        this.collapsedTitleTextView = (TextView) view.findViewById(C7990f.f27972l2);
        this.scrollView = (ThumbDraggableVerticalScrollBarScrollView) view.findViewById(C7990f.f28121y8);
        this.collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView = this.scrollView;
        if (thumbDraggableVerticalScrollBarScrollView != null) {
            thumbDraggableVerticalScrollBarScrollView.setFastScrollEnabled(true);
        }
        SoftInputModeAssistant.m29068r(this.softInputModeAssistant, null, 1, null);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27984m3);
        if (constructLEIT != null) {
            ConstructEditText editTextView = constructLEIT.getEditTextView();
            if (editTextView != null) {
                editTextView.setSaveEnabled(false);
            }
            ConstructEditText editTextView2 = constructLEIT.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.setMinLines(8);
            }
            constructLEIT.mo23417k(new C5257d(constructLEIT));
        } else {
            constructLEIT = null;
        }
        this.editorInput = constructLEIT;
        Button button = (Button) view.findViewById(C7990f.f28088v8);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: W1.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ExtensionEditorFragment.m19236O(this.f11561e, view2);
                }
            });
            ThumbDraggableVerticalScrollBarScrollView thumbDraggableVerticalScrollBarScrollView2 = this.scrollView;
            if (thumbDraggableVerticalScrollBarScrollView2 != null) {
                ShadowExtensions2.m13027j(thumbDraggableVerticalScrollBarScrollView2, new View[]{button}, null, 2, null);
            }
            button.requestLayout();
        } else {
            button = null;
        }
        this.saveButton = button;
        m19247U(view);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f28133z9)))));
        ExtensionEditorViewModel extensionEditorViewModelM19239L = m19239L();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        extensionEditorViewModelM19239L.m7886i(LifecycleOwnerExtensions2.m24001a(viewLifecycleOwner), new C5256c(view));
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("extension_key") : null;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("extension_type") : null;
        ExtensionEditorViewModel.e eVar = serializable instanceof ExtensionEditorViewModel.e ? (ExtensionEditorViewModel.e) serializable : null;
        if (eVar == null) {
            eVar = ExtensionEditorViewModel.e.Userscript;
        }
        m19239L().m6139D(string, eVar);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        m19240M();
        return true;
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionEditorFragment$d */
    /* JADX INFO: compiled from: InputExtensions.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/extension/InputExtensionsKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5257d implements TextWatcher {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f18548e;

        public C5257d(ConstructLEIT constructLEIT) {
            this.f18548e = constructLEIT;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            if (s10 == null || StringsJVM.m8997y(s10)) {
                this.f18548e.m24367y(C7996l.f28542A6, 1);
            } else {
                this.f18548e.m24364v();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }
}
