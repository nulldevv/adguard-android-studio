package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.p516lifecycle.Lifecycle;
import com.adguard.android.p269ui.fragment.p271tv.TvAboutFragment;
import com.adguard.corelibs.CoreLibs;
import com.adguard.dnslibs.proxy.DnsProxy;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import java.util.Calendar;
import p016B6.InterfaceC0107a;
import p056G1.TvFocusableNavigationFragment;
import p058G3.TvDialog3;
import p202W3.NavigationFragment;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p309g.ViewExtensions;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p431s1.Configurations;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvAboutFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u000e*\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u000e*\u00020\n2\u0006\u0010\u0017\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAboutFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "", "p", "()Ljava/lang/String;", "Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;", "strategy", "t", "(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;)V", "Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;", "r", "(Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$b;)V", "Ls1/a;", "j", "Lm6/g;", "q", "()Ls1/a;", "configurations", "k", "Landroid/view/View;", "privacyPolicy", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAboutFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 configurations;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public View privacyPolicy;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutFragment$a */
    /* JADX INFO: compiled from: TvAboutFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3741a extends Lambda implements InterfaceC0107a<Unit> {
        public C3741a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m7331i(TvAboutFragment.this, C5310e.f12354o, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutFragment$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3742b extends Lambda implements InterfaceC0107a<Configurations> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9729e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3742b(String str) {
            super(0);
            this.f9729e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s1.a] */
        @Override // p016B6.InterfaceC0107a
        public final Configurations invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Configurations.class), this.f9729e);
        }
    }

    public TvAboutFragment() {
        DI di = DI.f21784a;
        this.configurations = LazyJVM.m21605a(new C3742b(null));
    }

    /* JADX INFO: renamed from: s */
    public static final void m11087s(TvAboutFragment this$0, TvDialogAboutFragment.EnumC3778b strategy, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(strategy, "$strategy");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        int i9 = C5312g.f12480c;
        Bundle bundle = new Bundle();
        bundle.putSerializable("show_strategy", strategy);
        Unit unit = Unit.f18551a;
        TvDialog3.m1732d("TV about fragment", activity, lifecycle, i9, 0, bundle, view, 16, null);
    }

    /* JADX INFO: renamed from: u */
    public static final void m11088u(TvAboutFragment this$0, TvDialogAboutQrFragment.EnumC3787b strategy, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(strategy, "$strategy");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        int i9 = C5312g.f12481d;
        Bundle bundle = new Bundle();
        bundle.putSerializable("show_strategy", strategy);
        Unit unit = Unit.f18551a;
        TvDialog3.m1732d("TV about QR code fragment", activity, lifecycle, i9, 0, bundle, view, 16, null);
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m, reason: from getter */
    public View getPrivacyPolicy() {
        return this.privacyPolicy;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12397E, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((TextView) view.findViewById(C5310e.f12389z1)).setText(m11089p());
        View viewFindViewById = view.findViewById(C5310e.f12323d1);
        Intrinsics.m19856c(viewFindViewById);
        m11091r(viewFindViewById, TvDialogAboutFragment.EnumC3778b.PrivacyPolicy);
        this.privacyPolicy = viewFindViewById;
        View viewFindViewById2 = view.findViewById(C5310e.f12267L0);
        Intrinsics.m19858e(viewFindViewById2, "findViewById(...)");
        m11091r(viewFindViewById2, TvDialogAboutFragment.EnumC3778b.Eula);
        View viewFindViewById3 = view.findViewById(C5310e.f12318c);
        Intrinsics.m19858e(viewFindViewById3, "findViewById(...)");
        m11092t(viewFindViewById3, TvDialogAboutQrFragment.EnumC3787b.Acknowledgments);
        View viewFindViewById4 = view.findViewById(C5310e.f12314a2);
        Intrinsics.m19858e(viewFindViewById4, "findViewById(...)");
        m11092t(viewFindViewById4, TvDialogAboutQrFragment.EnumC3787b.VersionHistory);
        View viewFindViewById5 = view.findViewById(C5310e.f12313a1);
        Intrinsics.m19858e(viewFindViewById5, "findViewById(...)");
        m11092t(viewFindViewById5, TvDialogAboutQrFragment.EnumC3787b.Website);
        View viewFindViewById6 = view.findViewById(C5310e.f12250F1);
        Intrinsics.m19858e(viewFindViewById6, "findViewById(...)");
        ViewExtensions.m15012c(viewFindViewById6, 0, new C3741a(), 1, null);
    }

    /* JADX INFO: renamed from: p */
    public final String m11089p() {
        CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
        StringBuilder sb = new StringBuilder();
        sb.append(m11090q().getVersionTitle() + " (" + m11090q().getAppVersion() + ")");
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        sb.append("CoreLibs v" + coreLibsVersions.core);
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        sb.append("DnsLibs v" + DnsProxy.version());
        Intrinsics.m19858e(sb, "append(...)");
        sb.append('\n');
        Intrinsics.m19858e(sb, "append(...)");
        sb.append(FragmentExtensions.m12051f(this, C5315j.f12559H2, new Object[]{String.valueOf(Calendar.getInstance().get(1))}, null, 4, null));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: q */
    public final Configurations m11090q() {
        return (Configurations) this.configurations.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final void m11091r(View view, final TvDialogAboutFragment.EnumC3778b enumC3778b) {
        view.setOnClickListener(new View.OnClickListener() { // from class: G1.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvAboutFragment.m11087s(this.f1400e, enumC3778b, view2);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public final void m11092t(View view, final TvDialogAboutQrFragment.EnumC3787b enumC3787b) {
        view.setOnClickListener(new View.OnClickListener() { // from class: G1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvAboutFragment.m11088u(this.f1397e, enumC3787b, view2);
            }
        });
    }
}
