package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p181U0.SettingsManager;
import p263c4.QRCodeGenerator;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p431s1.Links;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogAboutQrFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Ls1/h;", "j", "Lm6/g;", "r", "()Ls1/h;", "links", "LU0/a;", "k", "s", "()LU0/a;", "settingsManager", "l", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAboutQrFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b */
    /* JADX INFO: compiled from: TvDialogAboutQrFragment.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$b;", "", "<init>", "(Ljava/lang/String;I)V", "Acknowledgments", "VersionHistory", "Website", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC3787b {
        Acknowledgments,
        VersionHistory,
        Website;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC3787b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$c */
    /* JADX INFO: compiled from: TvDialogAboutQrFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3788c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9841a;

        static {
            int[] iArr = new int[EnumC3787b.values().length];
            try {
                iArr[EnumC3787b.Acknowledgments.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3787b.VersionHistory.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3787b.Website.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9841a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3789d extends Lambda implements InterfaceC0107a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9842e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3789d(String str) {
            super(0);
            this.f9842e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s1.h] */
        @Override // p016B6.InterfaceC0107a
        public final Links invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Links.class), this.f9842e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3790e extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9843e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3790e(String str) {
            super(0);
            this.f9843e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9843e);
        }
    }

    public TvDialogAboutQrFragment() {
        DI di = DI.f21784a;
        this.links = LazyJVM.m21605a(new C3789d(null));
        this.settingsManager = LazyJVM.m21605a(new C3790e(null));
    }

    /* JADX INFO: renamed from: r */
    private final Links m11204r() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: s */
    private final SettingsManager m11205s() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getLogin() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12433h, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(C5310e.f12250F1);
        ImageView imageView = (ImageView) view.findViewById(C5310e.f12338i1);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("show_strategy") : null;
        EnumC3787b enumC3787b = serializable instanceof EnumC3787b ? (EnumC3787b) serializable : null;
        if (enumC3787b == null) {
            dismiss();
            return;
        }
        int i9 = C3788c.f9841a[enumC3787b.ordinal()];
        if (i9 == 1) {
            textView.setText(C5315j.f12583L2);
            QRCodeGenerator qRCodeGenerator = QRCodeGenerator.f8519a;
            Intrinsics.m19856c(imageView);
            QRCodeGenerator.m10274d(qRCodeGenerator, imageView, m11204r().mo15067h(), 0, 4, null);
            return;
        }
        if (i9 == 2) {
            textView.setText(C5315j.f12589M2);
            QRCodeGenerator qRCodeGenerator2 = QRCodeGenerator.f8519a;
            Intrinsics.m19856c(imageView);
            QRCodeGenerator.m10274d(qRCodeGenerator2, imageView, m11204r().mo15054B("tv_about", m11205s().mo6441V().getChannelName()), 0, 4, null);
            return;
        }
        if (i9 != 3) {
            return;
        }
        textView.setText(C5315j.f12595N2);
        QRCodeGenerator qRCodeGenerator3 = QRCodeGenerator.f8519a;
        Intrinsics.m19856c(imageView);
        QRCodeGenerator.m10274d(qRCodeGenerator3, imageView, m11204r().mo15058F(), 0, 4, null);
    }
}
