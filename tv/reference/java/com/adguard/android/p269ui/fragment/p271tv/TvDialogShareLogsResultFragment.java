package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import com.adguard.android.management.SupportManager;
import java.util.ArrayList;
import java.util.Arrays;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p284d4.Animation;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p432s2.Subscription2;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogShareLogsResultFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogShareLogsResultFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/widget/TextView;", "t", "()Landroid/widget/TextView;", "Lcom/adguard/android/management/SupportManager$b;", NotificationCompat.CATEGORY_EVENT, "u", "(Lcom/adguard/android/management/SupportManager$b;)V", "j", "Landroid/widget/TextView;", "title", "k", "summary", "Landroid/widget/ImageView;", "l", "Landroid/widget/ImageView;", "agnar", "m", "preloader", "Lp2/e;", "n", "Lm6/g;", "s", "()Lp2/e;", "bus", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "o", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogShareLogsResultFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TextView summary;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ImageView agnar;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ImageView preloader;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment$a */
    /* JADX INFO: compiled from: TvDialogShareLogsResultFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3895a extends FunctionReferenceImpl implements Function1<SupportManager.InterfaceC3558b, Unit> {
        public C3895a(Object obj) {
            super(1, obj, TvDialogShareLogsResultFragment.class, "onMessageSentResult", "onMessageSentResult(Lcom/adguard/android/management/SupportManager$MessageSentState;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SupportManager.InterfaceC3558b interfaceC3558b) {
            m11397t(interfaceC3558b);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m11397t(SupportManager.InterfaceC3558b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvDialogShareLogsResultFragment) this.receiver).m11396u(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3896b extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10090e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3896b(String str) {
            super(0);
            this.f10090e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10090e);
        }
    }

    public TvDialogShareLogsResultFragment() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new C3896b(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: s */
    private final Bus m11394s() {
        return (Bus) this.bus.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12459u, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Bus.a.m23025b(m11394s(), this.subscriptions, false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.title = (TextView) view.findViewById(C5310e.f12250F1);
        this.summary = (TextView) view.findViewById(C5310e.f12389z1);
        this.agnar = (ImageView) view.findViewById(C5310e.f12236B);
        this.preloader = (ImageView) view.findViewById(C5310e.f12326e1);
        this.subscriptions.add(m11394s().mo23021c(Reflection.m19809b(SupportManager.InterfaceC3558b.class), true, false, true, new C3895a(this)));
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: t, reason: from getter and merged with bridge method [inline-methods] */
    public TextView getDisable() {
        return this.title;
    }

    /* JADX INFO: renamed from: u */
    public final void m11396u(SupportManager.InterfaceC3558b event) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (Intrinsics.m19854a(event, SupportManager.InterfaceC3558b.c.f9210a)) {
            TextView textView = this.title;
            if (textView != null) {
                textView.setText(C5315j.f12706h2);
            }
            TextView textView2 = this.summary;
            if (textView2 != null) {
                textView2.setText(C5315j.f12700g2);
            }
            ImageView imageView = this.agnar;
            if (imageView != null) {
                imageView.setImageResource(C5309d.f12215i);
            }
        } else {
            TextView textView3 = this.title;
            if (textView3 != null) {
                textView3.setText(C5315j.f12694f2);
            }
            TextView textView4 = this.summary;
            if (textView4 != null) {
                int i9 = C5315j.f12688e2;
                textView4.setText(i9 == 0 ? null : HtmlCompat.fromHtml(activity.getString(i9, Arrays.copyOf(new Object[0], 0)), 63));
            }
            ImageView imageView2 = this.agnar;
            if (imageView2 != null) {
                imageView2.setImageResource(C5309d.f12214h);
            }
        }
        Animation.m14340p(Animation.f12118a, new View[]{this.preloader}, false, new View[]{this.title, this.summary, this.agnar}, false, null, 26, null);
    }
}
