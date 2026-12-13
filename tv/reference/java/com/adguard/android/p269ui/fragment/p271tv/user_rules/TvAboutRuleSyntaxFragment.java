package com.adguard.android.p269ui.fragment.p271tv.user_rules;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import java.io.Serializable;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p261c2.UserFilterType;
import p263c4.QRCodeGenerator;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p431s1.Links;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvAboutRuleSyntaxFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvAboutRuleSyntaxFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Ls1/h;", "j", "Lm6/g;", "r", "()Ls1/h;", "links", "k", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAboutRuleSyntaxFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$b */
    /* JADX INFO: compiled from: TvAboutRuleSyntaxFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4083b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10555a;

        static {
            int[] iArr = new int[UserFilterType.values().length];
            try {
                iArr[UserFilterType.HttpsFilter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserFilterType.DnsFilter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10555a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4084c extends Lambda implements InterfaceC0107a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10556e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4084c(String str) {
            super(0);
            this.f10556e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s1.h] */
        @Override // p016B6.InterfaceC0107a
        public final Links invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Links.class), this.f10556e);
        }
    }

    public TvAboutRuleSyntaxFragment() {
        DI di = DI.f21784a;
        this.links = LazyJVM.m21605a(new C4084c(null));
    }

    /* JADX INFO: renamed from: r */
    private final Links m11687r() {
        return (Links) this.links.getValue();
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getLogin() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12399G, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("tv_about_user_rule_syntax_mode") : null;
        UserFilterType userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        if (userFilterType == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        TextView textView = (TextView) view.findViewById(C5310e.f12250F1);
        int i9 = C4083b.f10555a[userFilterType.ordinal()];
        if (i9 == 1) {
            textView.setText(view.getContext().getString(C5315j.f12601O2));
            QRCodeGenerator qRCodeGenerator = QRCodeGenerator.f8519a;
            View viewFindViewById = view.findViewById(C5310e.f12335h1);
            Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
            QRCodeGenerator.m10274d(qRCodeGenerator, (ImageView) viewFindViewById, m11687r().mo15060a(), 0, 4, null);
            return;
        }
        if (i9 != 2) {
            return;
        }
        textView.setText(view.getContext().getString(C5315j.f12577K2));
        QRCodeGenerator qRCodeGenerator2 = QRCodeGenerator.f8519a;
        View viewFindViewById2 = view.findViewById(C5310e.f12335h1);
        Intrinsics.m19858e(viewFindViewById2, "findViewById(...)");
        QRCodeGenerator.m10274d(qRCodeGenerator2, (ImageView) viewFindViewById2, m11687r().getExample(), 0, 4, null);
    }
}
