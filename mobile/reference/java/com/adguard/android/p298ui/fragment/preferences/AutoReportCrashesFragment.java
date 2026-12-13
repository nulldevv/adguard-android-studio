package com.adguard.android.p298ui.fragment.preferences;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import com.adguard.android.extension.CharSequenceExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import java.util.Arrays;
import p032D1.Links;
import p152P1.BackButtonTelemetryTrackingFragment;
import p262a1.SettingsManager;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AutoReportCrashesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u000e*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#¨\u0006%"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "", "state", "G", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Z)V", "Landroid/widget/ImageView;", "enabled", "H", "(Landroid/widget/ImageView;Z)V", "LD1/h;", "m", "Le7/g;", "E", "()LD1/h;", "links", "La1/a;", "n", "F", "()La1/a;", "settingsManager", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutoReportCrashesFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$a */
    /* JADX INFO: compiled from: AutoReportCrashesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5130a extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f18271i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstructITS f18272j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5130a(ImageView imageView, ConstructITS constructITS) {
            super(1);
            this.f18271i = imageView;
            this.f18272j = constructITS;
        }

        /* JADX INFO: renamed from: a */
        public final void m19042a(boolean z9) {
            AutoReportCrashesFragment.this.m19039F().mo14277h7(z9);
            AutoReportCrashesFragment autoReportCrashesFragment = AutoReportCrashesFragment.this;
            ImageView iconImageView = this.f18271i;
            Intrinsics3.m34266f(iconImageView, "$iconImageView");
            autoReportCrashesFragment.m19041H(iconImageView, z9);
            AutoReportCrashesFragment autoReportCrashesFragment2 = AutoReportCrashesFragment.this;
            ConstructITS mainSwitch = this.f18272j;
            Intrinsics3.m34266f(mainSwitch, "$mainSwitch");
            autoReportCrashesFragment2.m19040G(mainSwitch, z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m19042a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5131b extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18273e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5131b(String str) {
            super(0);
            this.f18273e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f18273e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AutoReportCrashesFragment$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5132c extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18274e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5132c(String str) {
            super(0);
            this.f18274e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f18274e);
        }
    }

    public AutoReportCrashesFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5131b(null));
        this.settingsManager = LazyJVM.m27662b(new C5132c(null));
    }

    /* JADX INFO: renamed from: E */
    private final Links m19038E() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final SettingsManager m19039F() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final void m19040G(ConstructITS constructITS, boolean z9) {
        if (z9) {
            StartImage.a.m37260a(constructITS, C7989e.f27511q0, false, 2, null);
        } else {
            StartImage.a.m37260a(constructITS, C7989e.f27516r0, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m19041H(ImageView imageView, boolean z9) {
        if (z9) {
            imageView.setImageResource(C7989e.f27521s0);
        } else {
            imageView.setImageResource(C7989e.f27526t0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28436u1, container, false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
        boolean zMo14274f = m19039F().mo14274f();
        Intrinsics3.m34264d(imageView);
        m19041H(imageView, zMo14274f);
        Intrinsics3.m34264d(constructITS);
        m19040G(constructITS, zMo14274f);
        constructITS.m24350w(zMo14274f, new C5130a(imageView, constructITS));
        TextView textView = (TextView) view.findViewById(C7990f.f27600D6);
        FragmentActivity activity = getActivity();
        SpannableString spannableStringM16438a = null;
        if (activity != null) {
            Intrinsics3.m34264d(activity);
            int i10 = C7996l.f30131lj;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(activity.getString(i10, Arrays.copyOf(new Object[]{m19038E().mo1656m("auto_report_crashes")}, 1)), 63);
            if (spannedFromHtml != null) {
                spannableStringM16438a = CharSequenceExtensions.m16438a(spannedFromHtml);
            }
        }
        textView.setText(spannableStringM16438a);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
