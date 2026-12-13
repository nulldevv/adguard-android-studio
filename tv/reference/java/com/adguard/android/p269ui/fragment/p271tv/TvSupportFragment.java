package com.adguard.android.p269ui.fragment.p271tv;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.adguard.android.p269ui.activity.p270tv.TvShareLogsActivity;
import com.adguard.android.p269ui.fragment.p271tv.TvSupportFragment;
import p016B6.InterfaceC0107a;
import p056G1.TvFocusableNavigationFragment;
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

/* JADX INFO: compiled from: TvSupportFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvSupportFragment;", "LG1/J;", "<init>", "()V", "Landroid/widget/Button;", "o", "()Landroid/widget/Button;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ls1/h;", "j", "Lm6/g;", "p", "()Ls1/h;", "links", "k", "Landroid/widget/Button;", "shareLogsButton", "Landroid/widget/ImageView;", "l", "Landroid/widget/ImageView;", "imageView", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvSupportFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Button shareLogsButton;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ImageView imageView;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvSupportFragment$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3930a extends Lambda implements InterfaceC0107a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10162e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3930a(String str) {
            super(0);
            this.f10162e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s1.h] */
        @Override // p016B6.InterfaceC0107a
        public final Links invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Links.class), this.f10162e);
        }
    }

    public TvSupportFragment() {
        DI di = DI.f21784a;
        this.links = LazyJVM.m21605a(new C3930a(null));
    }

    /* JADX INFO: renamed from: p */
    private final Links m11456p() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: q */
    public static final void m11457q(Context context, View view) {
        Navigation2.m10260i(Navigation2.f8517a, context, TvShareLogsActivity.class, null, null, null, 0, 60, null);
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: o, reason: from getter and merged with bridge method [inline-methods] */
    public Button mo1672m() {
        return this.shareLogsButton;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12436i0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final Context context = view.getContext();
        ImageView imageView = (ImageView) view.findViewById(C5310e.f12341j1);
        this.imageView = imageView;
        if (imageView != null) {
            QRCodeGenerator.m10274d(QRCodeGenerator.f8519a, imageView, m11456p().mo15073n(), 0, 4, null);
        }
        Button button = (Button) view.findViewById(C5310e.f12368s1);
        this.shareLogsButton = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: G1.Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvSupportFragment.m11457q(context, view2);
                }
            });
        }
    }
}
