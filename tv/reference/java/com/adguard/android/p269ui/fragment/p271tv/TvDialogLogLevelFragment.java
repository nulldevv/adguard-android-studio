package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogLogLevelFragment;
import com.adguard.android.storage.LogLevel;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITR;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p181U0.SettingsManager;
import p289e.C5310e;
import p289e.C5311f;
import p319h.LogLevelManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogLogLevelFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u000e*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogLogLevelFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;", "defaultLogLevel", "debugLogLevel", "w", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;)V", "Lcom/adguard/android/storage/LogLevel;", "associatedLogLevel", "selectedLogLevel", "u", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;Lcom/adguard/android/storage/LogLevel;Lcom/adguard/android/storage/LogLevel;)V", "Lh/g;", "j", "Lm6/g;", "s", "()Lh/g;", "logLevelManager", "LU0/a;", "k", "t", "()LU0/a;", "settingsManager", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogLogLevelFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 logLevelManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TvConstructITR defaultLogLevel;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3861a extends Lambda implements InterfaceC0107a<LogLevelManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10017e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3861a(String str) {
            super(0);
            this.f10017e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [h.g, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final LogLevelManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(LogLevelManager.class), this.f10017e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3862b extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10018e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3862b(String str) {
            super(0);
            this.f10018e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f10018e);
        }
    }

    public TvDialogLogLevelFragment() {
        DI di = DI.f21784a;
        this.logLevelManager = LazyJVM.m21605a(new C3861a(null));
        this.settingsManager = LazyJVM.m21605a(new C3862b(null));
    }

    /* JADX INFO: renamed from: t */
    private final SettingsManager m11334t() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: v */
    public static final void m11335v(TvDialogLogLevelFragment this$0, LogLevel associatedLogLevel, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(associatedLogLevel, "$associatedLogLevel");
        this$0.m11336s().mo15320a(associatedLogLevel);
        this$0.dismiss();
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.defaultLogLevel;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12469z, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C5310e.f12340j0);
        TvConstructITR tvConstructITR = (TvConstructITR) viewFindViewById;
        this.defaultLogLevel = tvConstructITR;
        Intrinsics.m19858e(viewFindViewById, "also(...)");
        View viewFindViewById2 = view.findViewById(C5310e.f12337i0);
        Intrinsics.m19858e(viewFindViewById2, "findViewById(...)");
        m11338w(tvConstructITR, (TvConstructITR) viewFindViewById2);
    }

    /* JADX INFO: renamed from: s */
    public final LogLevelManager m11336s() {
        return (LogLevelManager) this.logLevelManager.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final void m11337u(TvConstructITR tvConstructITR, final LogLevel logLevel, LogLevel logLevel2) {
        tvConstructITR.setCheckedQuietly(logLevel == logLevel2);
        tvConstructITR.setOnClickListener(new View.OnClickListener() { // from class: G1.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TvDialogLogLevelFragment.m11335v(this.f1432e, logLevel, view);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public final void m11338w(TvConstructITR defaultLogLevel, TvConstructITR debugLogLevel) {
        LogLevel logLevelMo6430F = m11334t().mo6430F();
        m11337u(defaultLogLevel, LogLevel.Default, logLevelMo6430F);
        m11337u(debugLogLevel, LogLevel.Debug, logLevelMo6430F);
    }
}
