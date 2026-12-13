package com.adguard.android.p269ui.fragment.p271tv;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogDnsProvidersFragment;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p263c4.Navigation2;
import p263c4.QRCodeGenerator;
import p289e.C5310e;
import p289e.C5311f;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p431s1.Links;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogDnsProvidersFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsProvidersFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Ls1/h;", "j", "Lm6/g;", "s", "()Ls1/h;", "links", "Landroid/widget/Button;", "k", "Landroid/widget/Button;", "button", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogDnsProvidersFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Button button;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsProvidersFragment$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3829a extends Lambda implements InterfaceC0107a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9910e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3829a(String str) {
            super(0);
            this.f9910e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s1.h] */
        @Override // p016B6.InterfaceC0107a
        public final Links invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Links.class), this.f9910e);
        }
    }

    public TvDialogDnsProvidersFragment() {
        DI di = DI.f21784a;
        this.links = LazyJVM.m21605a(new C3829a(null));
    }

    /* JADX INFO: renamed from: s */
    private final Links m11252s() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: t */
    public static final void m11253t(View view, TvDialogDnsProvidersFragment this$0, View view2) {
        Intrinsics.m19859f(view, "$view");
        Intrinsics.m19859f(this$0, "this$0");
        Navigation2 navigation2 = Navigation2.f8517a;
        Context context = view.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        Navigation2.m10262m(navigation2, context, this$0.m11252s().mo15078s(), null, false, 12, null);
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getLogin() {
        return this.button;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12439k, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ImageView imageView = (ImageView) view.findViewById(C5310e.f12335h1);
        this.button = (Button) view.findViewById(C5310e.f12272N);
        QRCodeGenerator qRCodeGenerator = QRCodeGenerator.f8519a;
        Intrinsics.m19856c(imageView);
        QRCodeGenerator.m10274d(qRCodeGenerator, imageView, m11252s().mo15078s(), 0, 4, null);
        Button button = this.button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDialogDnsProvidersFragment.m11253t(view, this, view2);
                }
            });
        }
    }
}
