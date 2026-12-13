package com.adguard.android.p298ui.fragment.https_ca_installation;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.https_ca_installation.HttpsInstallCAFragment;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p063G2.ClipboardExtensions;
import p063G2.ContextExtensions;
import p063G2.NavigationExtensions;
import p090J.SecurityCertificateType;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p343g5.Clipboard;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p376j5.CustomizableLinkMovementMethod;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p538y3.ColorExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.HttpsInstallCaViewModel;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 .2\u00020\u0001:\u0005/0123B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00064"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "I", "()Lz/e;", "onResume", "LI2/I$e;", "type", "K", "(LI2/I$e;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "LI2/I$c;", "configuration", "LN4/Q;", "L", "(Landroidx/recyclerview/widget/RecyclerView;LI2/I$c;)LN4/Q;", "LI2/I;", "m", "Le7/g;", "J", "()LI2/I;", "vm", "Landroid/widget/Button;", "n", "Landroid/widget/Button;", "nextButton", "", "o", "Ljava/lang/String;", "certFileName", "p", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsInstallCAFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: q */
    public static final AsyncLoggerDecorator f17054q = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(HttpsInstallCAFragment.class)));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Button nextButton;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String certFileName;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;", "LN4/S;", "LI2/I$a;", "tooltipType", "", "expanded", "Lkotlin/Function0;", "Le7/E;", "onHeaderClick", "", "settingsLabelIdentifier", "<init>", "(LI2/I$a;ZLt7/a;Ljava/lang/String;)V", "g", "LI2/I$a;", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "j", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4823a extends AbstractC1350S<C4823a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HttpsInstallCaViewModel.a tooltipType;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean expanded;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> onHeaderClick;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final String settingsLabelIdentifier;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17062e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f17063i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f17064j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ HttpsInstallCaViewModel.a f17065k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11143a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<CharSequence> f17066e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TextView f17067i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ HttpsInstallCaViewModel.a f17068j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref4<CharSequence> f17069k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11143a(Ref4<CharSequence> ref4, TextView textView, HttpsInstallCaViewModel.a aVar, Ref4<CharSequence> ref5) {
                    super(0);
                    this.f17066e = ref4;
                    this.f17067i = textView;
                    this.f17068j = aVar;
                    this.f17069k = ref5;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Ref4<CharSequence> ref4 = this.f17066e;
                    Context context = this.f17067i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    int fallbackTextResId = this.f17068j.getFallbackTextResId();
                    ref4.f36707e = fallbackTextResId == 0 ? 0 : HtmlCompat.fromHtml(context.getString(fallbackTextResId, Arrays.copyOf(new Object[0], 0)), 63);
                    Ref4<CharSequence> ref5 = this.f17069k;
                    Context context2 = this.f17067i.getContext();
                    Intrinsics3.m34266f(context2, "getContext(...)");
                    int i10 = C7996l.f29825ed;
                    ref5.f36707e = i10 != 0 ? HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[]{this.f17066e.f36707e, Integer.valueOf(this.f17068j.getManEntryToReturnTo())}, 2)), 63) : 0;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$b */
            /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "label", "Lkotlin/Function1;", "", "Le7/E;", "a", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<String, Function1<? super Throwable, ? extends Unit>> {

                /* JADX INFO: renamed from: e */
                public static final b f17070e = new b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11144a extends Lambda implements Function1<Throwable, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ String f17071e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11144a(String str) {
                        super(1);
                        this.f17071e = str;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        Intrinsics3.m34267g(it, "it");
                        HttpsInstallCAFragment.f17054q.warn("Failed to get system settings label (" + this.f17071e + ")", it);
                    }
                }

                public b() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Function1<Throwable, Unit> invoke(String label) {
                    Intrinsics3.m34267g(label, "label");
                    return new C11144a(label);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z9, InterfaceC10177a<Unit> interfaceC10177a, HttpsInstallCaViewModel.a aVar) {
                super(3);
                this.f17062e = str;
                this.f17063i = z9;
                this.f17064j = interfaceC10177a;
                this.f17065k = aVar;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18141c(InterfaceC10177a onHeaderClick, View view) {
                Intrinsics3.m34267g(onHeaderClick, "$onHeaderClick");
                onHeaderClick.invoke();
            }

            /* JADX WARN: Code duplicated, block: B:11:0x006d  */
            /* JADX WARN: Code duplicated, block: B:12:0x006f  */
            /* JADX WARN: Code duplicated, block: B:9:0x0060  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: b */
            public final void m18142b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Context context;
                int i10;
                Object[] objArr;
                Spanned spannedFromHtml;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27676K5);
                TextView textView = (TextView) view.findViewById(C7990f.f28070u1);
                b bVar2 = b.f17070e;
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                String str = this.f17062e;
                String strM3749b = ContextExtensions.m3749b(context2, str, bVar2.invoke(str));
                boolean z9 = this.f17063i;
                final InterfaceC10177a<Unit> interfaceC10177a = this.f17064j;
                if (strM3749b != null) {
                    Context context3 = constructITI.getContext();
                    Intrinsics3.m34266f(context3, "getContext(...)");
                    int i11 = C7996l.f29911gd;
                    spannedFromHtml = i11 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i11, Arrays.copyOf(new Object[]{strM3749b}, 1)), 63);
                    if (spannedFromHtml == null) {
                        context = constructITI.getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        i10 = C7996l.f29868fd;
                        objArr = new Object[0];
                        if (i10 == 0) {
                            spannedFromHtml = null;
                        } else {
                            spannedFromHtml = HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArr, 0)), 63);
                        }
                    }
                } else {
                    context = constructITI.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    i10 = C7996l.f29868fd;
                    objArr = new Object[0];
                    if (i10 == 0) {
                        spannedFromHtml = null;
                    } else {
                        spannedFromHtml = HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArr, 0)), 63);
                    }
                }
                constructITI.setMiddleTitle(spannedFromHtml);
                int i12 = z9 ? C7989e.f27481k0 : C7989e.f27466h0;
                Intrinsics3.m34264d(constructITI);
                EndImage.a.m37252a(constructITI, i12, false, 2, null);
                Intrinsics3.m34264d(textView);
                if (z9) {
                    VisibilityExtensions.m13036c(textView);
                } else {
                    VisibilityExtensions.m13035b(textView, false, 1, null);
                }
                constructITI.setOnClickListener(new View.OnClickListener() { // from class: R1.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HttpsInstallCAFragment.C4823a.a.m18141c(interfaceC10177a, view2);
                    }
                });
                HttpsInstallCaViewModel.a aVar2 = this.f17065k;
                Ref4 ref4 = new Ref4();
                Ref4 ref5 = new Ref4();
                if (strM3749b != null) {
                    Context context4 = textView.getContext();
                    Intrinsics3.m34266f(context4, "getContext(...)");
                    int fillableTextResId = aVar2.getFillableTextResId();
                    ref4.f36707e = fillableTextResId == 0 ? 0 : HtmlCompat.fromHtml(context4.getString(fillableTextResId, Arrays.copyOf(new Object[]{strM3749b}, 1)), 63);
                    Context context5 = textView.getContext();
                    Intrinsics3.m34266f(context5, "getContext(...)");
                    int i13 = C7996l.f29825ed;
                    ref5.f36707e = i13 != 0 ? HtmlCompat.fromHtml(context5.getString(i13, Arrays.copyOf(new Object[]{ref4.f36707e, Integer.valueOf(aVar2.getManEntryToReturnTo())}, 2)), 63) : 0;
                    Unit unit = Unit.f31232a;
                } else {
                    new C11143a(ref4, textView, aVar2, ref5);
                }
                textView.setText((CharSequence) ref5.f36707e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18142b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$b */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;", "<anonymous parameter 0>", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4823a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17072e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4823a c4823a) {
                Intrinsics3.m34267g(c4823a, "<anonymous parameter 0>");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$c */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4823a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsInstallCaViewModel.a f17073e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f17074i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpsInstallCaViewModel.a aVar, boolean z9) {
                super(1);
                this.f17073e = aVar;
                this.f17074i = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4823a other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(other.tooltipType == this.f17073e && this.f17074i == other.expanded);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4823a(HttpsInstallCaViewModel.a tooltipType, boolean z9, InterfaceC10177a<Unit> onHeaderClick, String settingsLabelIdentifier) {
            super(C7991g.f28225O2, new a(settingsLabelIdentifier, z9, onHeaderClick, tooltipType), null, b.f17072e, new c(tooltipType, z9), false, 36, null);
            Intrinsics3.m34267g(tooltipType, "tooltipType");
            Intrinsics3.m34267g(onHeaderClick, "onHeaderClick");
            Intrinsics3.m34267g(settingsLabelIdentifier, "settingsLabelIdentifier");
            this.tooltipType = tooltipType;
            this.expanded = z9;
            this.onHeaderClick = onHeaderClick;
            this.settingsLabelIdentifier = settingsLabelIdentifier;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;", "LN4/S;", "", "copyableText", "Landroid/view/View;", "anchorView", "", "idx", "<init>", "(Ljava/lang/String;Landroid/view/View;I)V", "g", "Ljava/lang/String;", "h", "Landroid/view/View;", IntegerTokenConverter.CONVERTER_KEY, "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4825c extends AbstractC1350S<C4825c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String copyableText;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final View anchorView;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int idx;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f17078e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17079i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f17080j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, String str, View view) {
                super(3);
                this.f17078e = i10;
                this.f17079i = str;
                this.f17080j = view;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18149c(View view, View anchorView, String copyableText, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(anchorView, "$anchorView");
                Intrinsics3.m34267g(copyableText, "$copyableText");
                Clipboard clipboard = Clipboard.f32337a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                ClipboardExtensions.m3745a(clipboard, context, anchorView, copyableText, C7996l.f29274Rc);
            }

            /* JADX INFO: renamed from: b */
            public final void m18150b(UniversalViewHolder.a aVar, final View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                int i10 = C7996l.f29526Xc;
                ((TextView) view.findViewById(C7990f.f28133z9)).setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{Integer.valueOf(this.f17078e)}, 1)), 63));
                ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f28038r2);
                constructITI.setMiddleTitle(this.f17079i);
                Intrinsics3.m34264d(constructITI);
                EndImage.a.m37252a(constructITI, C7989e.f27395R0, false, 2, null);
                final View view2 = this.f17080j;
                final String str = this.f17079i;
                constructITI.setOnClickListener(new View.OnClickListener() { // from class: R1.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        HttpsInstallCAFragment.C4825c.a.m18149c(view, view2, str, view3);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18150b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$b */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4825c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f17081e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f17081e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4825c other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(other.idx == this.f17081e);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$c */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4825c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17082e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f17082e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4825c other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(Intrinsics3.m34262b(other.copyableText, this.f17082e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4825c(String copyableText, View anchorView, int i10) {
            super(C7991g.f28231P2, new a(i10, copyableText, anchorView), null, new b(i10), new c(copyableText), false, 36, null);
            Intrinsics3.m34267g(copyableText, "copyableText");
            Intrinsics3.m34267g(anchorView, "anchorView");
            this.copyableText = copyableText;
            this.anchorView = anchorView;
            this.idx = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$d;", "LN4/S;", "", "text", "", "idx", "<init>", "(Ljava/lang/CharSequence;I)V", "g", "Ljava/lang/CharSequence;", "h", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4826d extends AbstractC1350S<C4826d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final CharSequence text;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int idx;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$a */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CharSequence f17085e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CharSequence charSequence) {
                super(3);
                this.f17085e = charSequence;
            }

            /* JADX INFO: renamed from: a */
            public final void m18155a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ((TextView) view.findViewById(C7990f.f28067t9)).setText(this.f17085e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18155a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$b */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$d;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4826d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f17086e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f17086e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4826d other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(other.idx == this.f17086e);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d$c */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$d;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4826d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CharSequence f17087e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CharSequence charSequence) {
                super(1);
                this.f17087e = charSequence;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4826d other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(Intrinsics3.m34262b(other.text, this.f17087e));
            }
        }

        public C4826d(CharSequence charSequence, int i10) {
            super(C7991g.f28237Q2, new a(charSequence), null, new b(i10), new c(charSequence), false, 36, null);
            this.text = charSequence;
            this.idx = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$e;", "LN4/S;", "", "textRes", "idx", "Lkotlin/Function0;", "Le7/E;", "action", "<init>", "(IILt7/a;)V", "g", "I", "h", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4827e extends AbstractC1350S<C4827e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int textRes;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int idx;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> action;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$a */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f17091e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f17092i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f17093j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, int i11, InterfaceC10177a<Unit> interfaceC10177a) {
                super(3);
                this.f17091e = i10;
                this.f17092i = i11;
                this.f17093j = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m18160a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                int i10 = this.f17091e;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{Integer.valueOf(this.f17092i), "action_" + this.f17092i}, 2)), 63);
                View viewFindViewById = view.findViewById(C7990f.f28067t9);
                int i11 = this.f17092i;
                InterfaceC10177a<Unit> interfaceC10177a = this.f17093j;
                TextView textView = (TextView) viewFindViewById;
                textView.setText(spannedFromHtml);
                Intrinsics3.m34264d(textView);
                textView.setMovementMethod(new CustomizableLinkMovementMethod(textView, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("action_" + i11, interfaceC10177a)}));
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                textView.setLinkTextColor(ColorExtensions.m40365a(context2, C7986b.f27275I));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18160a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$b */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$e;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4827e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f17094e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f17094e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4827e other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(other.idx == this.f17094e);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e$c */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$e;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4827e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f17095e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f17095e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4827e other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(other.textRes == this.f17095e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4827e(int i10, int i11, InterfaceC10177a<Unit> action) {
            super(C7991g.f28237Q2, new a(i10, i11, action), null, new b(i11), new c(i10), false, 36, null);
            Intrinsics3.m34267g(action, "action");
            this.textRes = i10;
            this.idx = i11;
            this.action = action;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$f */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4828f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17096a;

        static {
            int[] iArr = new int[HttpsInstallCaViewModel.e.values().length];
            try {
                iArr[HttpsInstallCaViewModel.e.Settings.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpsInstallCaViewModel.e.SecuritySettings.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17096a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$g */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4829g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f17097e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4829g(View view) {
            super(0);
            this.f17097e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((Snack) new Snack(this.f17097e).m14362r(C7996l.f29316Sc)).m14369y();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$h */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4830h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f17098e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4830h(View view) {
            super(0);
            this.f17098e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((Snack) new Snack(this.f17098e).m14362r(C7996l.f29316Sc)).m14369y();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$i */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/I$c;", "configuration", "Le7/E;", "b", "(LI2/I$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4831i extends Lambda implements Function1<HttpsInstallCaViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnimationView f17100i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextView f17101j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f17102k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4831i(AnimationView animationView, TextView textView, RecyclerView recyclerView) {
            super(1);
            this.f17100i = animationView;
            this.f17101j = textView;
            this.f17102k = recyclerView;
        }

        /* JADX INFO: renamed from: c */
        public static final void m18164c(HttpsInstallCAFragment this$0, HttpsInstallCaViewModel.Configuration configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(configuration, "$configuration");
            this$0.m18135J().m7880a(EventName2.OpenSettingsInstallationInstructionsClick, this$0.mo9433c());
            this$0.m18136K(configuration.getSettingsNavigationType());
        }

        /* JADX INFO: renamed from: b */
        public final void m18165b(final HttpsInstallCaViewModel.Configuration configuration) {
            FragmentActivity activity;
            Intrinsics3.m34267g(configuration, "configuration");
            Button button = HttpsInstallCAFragment.this.nextButton;
            if (button == null) {
                return;
            }
            Animation animation = Animation.f32811a;
            AnimationView progress = this.f17100i;
            Intrinsics3.m34266f(progress, "$progress");
            Animation.m29564q(animation, progress, new View[]{this.f17101j, button, this.f17102k}, null, 4, null);
            Bundle arguments = HttpsInstallCAFragment.this.getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("cert_type") : null;
            SecurityCertificateType securityCertificateType = serializable instanceof SecurityCertificateType ? (SecurityCertificateType) serializable : null;
            if (securityCertificateType == null) {
                securityCertificateType = SecurityCertificateType.Personal;
            }
            if (((configuration.getCertInstalled() && securityCertificateType == SecurityCertificateType.Personal) || (configuration.getCertAndIntermediateCertInstalled() && securityCertificateType == SecurityCertificateType.Intermediate)) && (activity = HttpsInstallCAFragment.this.getActivity()) != null) {
                HttpsInstallCAFragment.this.m18135J().m5005n(true);
                activity.setResult(-1);
                activity.finish();
            }
            HttpsInstallCAFragment httpsInstallCAFragment = HttpsInstallCAFragment.this;
            RecyclerView recycler = this.f17102k;
            Intrinsics3.m34266f(recycler, "$recycler");
            httpsInstallCAFragment.m18137L(recycler, configuration);
            final HttpsInstallCAFragment httpsInstallCAFragment2 = HttpsInstallCAFragment.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: R1.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HttpsInstallCAFragment.C4831i.m18164c(httpsInstallCAFragment2, configuration, view);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsInstallCaViewModel.Configuration configuration) {
            m18165b(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$j */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4832j implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17103a;

        public C4832j(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17103a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17103a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17103a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k */
    /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4833k extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f17105i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HttpsInstallCaViewModel.Configuration f17106j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsInstallCAFragment f17107e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RecyclerView f17108i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HttpsInstallCaViewModel.Configuration f17109j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11145a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsInstallCAFragment f17110e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsInstallCaViewModel.Configuration f17111i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11145a(HttpsInstallCAFragment httpsInstallCAFragment, HttpsInstallCaViewModel.Configuration configuration) {
                    super(0);
                    this.f17110e = httpsInstallCAFragment;
                    this.f17111i = configuration;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17110e.m18136K(this.f17111i.getSettingsNavigationType());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$b */
            /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsInstallCAFragment f17112e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsInstallCaViewModel.Configuration f17113i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(HttpsInstallCAFragment httpsInstallCAFragment, HttpsInstallCaViewModel.Configuration configuration) {
                    super(0);
                    this.f17112e = httpsInstallCAFragment;
                    this.f17113i = configuration;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17112e.m18136K(this.f17113i.getSettingsNavigationType());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$c */
            /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsInstallCAFragment f17114e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(HttpsInstallCAFragment httpsInstallCAFragment) {
                    super(0);
                    this.f17114e = httpsInstallCAFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17114e.m14045o(C7990f.f27758S, BundleExtensions.m39803i(new Bundle(), this.f17114e.mo9433c()));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$d */
            /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class d extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
                public d(Object obj) {
                    super(0, obj, HttpsInstallCaViewModel.class, "tooltipHeaderClicked", "tooltipHeaderClicked()V", 0);
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((HttpsInstallCaViewModel) this.receiver).m5007p();
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$e */
            /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "label", "Lkotlin/Function1;", "", "Le7/E;", "a", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class e extends Lambda implements Function1<String, Function1<? super Throwable, ? extends Unit>> {

                /* JADX INFO: renamed from: e */
                public static final e f17115e = new e();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$e$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11146a extends Lambda implements Function1<Throwable, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ String f17116e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11146a(String str) {
                        super(1);
                        this.f17116e = str;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        Intrinsics3.m34267g(it, "it");
                        HttpsInstallCAFragment.f17054q.warn("Failed to get system settings label (" + this.f17116e + ")", it);
                    }
                }

                public e() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Function1<Throwable, Unit> invoke(String label) {
                    Intrinsics3.m34267g(label, "label");
                    return new C11146a(label);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsInstallCAFragment httpsInstallCAFragment, RecyclerView recyclerView, HttpsInstallCaViewModel.Configuration configuration) {
                super(1);
                this.f17107e = httpsInstallCAFragment;
                this.f17108i = recyclerView;
                this.f17109j = configuration;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX WARN: Code duplicated, block: B:37:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Context context;
                Object c4826d;
                Spanned spannedFromHtml;
                Intrinsics3.m34267g(entities, "$this$entities");
                Button button = this.f17107e.nextButton;
                if (button == null || (context = this.f17108i.getContext()) == null) {
                    return;
                }
                e eVar = e.f17115e;
                List<HttpsInstallCaViewModel.d> listM5014g = this.f17109j.m5014g();
                HttpsInstallCAFragment httpsInstallCAFragment = this.f17107e;
                RecyclerView recyclerView = this.f17108i;
                HttpsInstallCaViewModel.Configuration configuration = this.f17109j;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5014g, 10));
                int i10 = 0;
                for (Object obj : listM5014g) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        Collections4.m28634w();
                    }
                    HttpsInstallCaViewModel.d dVar = (HttpsInstallCaViewModel.d) obj;
                    if (dVar instanceof HttpsInstallCaViewModel.d.c) {
                        HttpsInstallCaViewModel.d.c cVar = (HttpsInstallCaViewModel.d.c) dVar;
                        String strM3749b = ContextExtensions.m3749b(context, cVar.getSettingsLabelIdentifier(), eVar.invoke(cVar.getSettingsLabelIdentifier()));
                        if (strM3749b == null && (strM3749b = ContextExtensions.m3749b(context, "ca_certificate", eVar.invoke("ca_certificate"))) == null) {
                            strM3749b = httpsInstallCAFragment.getString(C7996l.f29484Wc);
                            Intrinsics3.m34266f(strM3749b, "getString(...)");
                        }
                        c4826d = new C4825c(strM3749b, button, i11);
                    } else if (Intrinsics3.m34262b(dVar, HttpsInstallCaViewModel.d.C10912d.f3922a)) {
                        c4826d = new C4827e(C7996l.f29568Yc, i11, new C11145a(httpsInstallCAFragment, configuration));
                    } else if (Intrinsics3.m34262b(dVar, HttpsInstallCaViewModel.d.e.f3923a)) {
                        c4826d = new C4827e(C7996l.f29610Zc, i11, new b(httpsInstallCAFragment, configuration));
                    } else if (dVar instanceof HttpsInstallCaViewModel.d.f) {
                        HttpsInstallCaViewModel.d.f fVar = (HttpsInstallCaViewModel.d.f) dVar;
                        String strM3749b2 = ContextExtensions.m3749b(context, fVar.getSettingsLabelIdentifier(), eVar.invoke(fVar.getSettingsLabelIdentifier()));
                        if (strM3749b2 != null) {
                            int i12 = C7996l.f29697bd;
                            spannedFromHtml = i12 == 0 ? null : HtmlCompat.fromHtml(context.getString(i12, Arrays.copyOf(new Object[]{Integer.valueOf(i11), strM3749b2}, 2)), 63);
                            if (spannedFromHtml == null) {
                                int i13 = C7996l.f29654ad;
                                spannedFromHtml = i13 != 0 ? HtmlCompat.fromHtml(context.getString(i13, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1)), 63) : null;
                            }
                        } else {
                            int i14 = C7996l.f29654ad;
                            spannedFromHtml = i14 != 0 ? HtmlCompat.fromHtml(context.getString(i14, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1)), 63) : null;
                        }
                        c4826d = new C4826d(spannedFromHtml, i11);
                    } else if (dVar instanceof HttpsInstallCaViewModel.d.g) {
                        HttpsInstallCaViewModel.d.g gVar = (HttpsInstallCaViewModel.d.g) dVar;
                        String strM3749b3 = ContextExtensions.m3749b(context, gVar.getSettingsLabelIdentifier1(), eVar.invoke(gVar.getSettingsLabelIdentifier1()));
                        String strM3749b4 = ContextExtensions.m3749b(context, gVar.getSettingsLabelIdentifier2(), eVar.invoke(gVar.getSettingsLabelIdentifier2()));
                        if (strM3749b3 == null && strM3749b4 == null) {
                            return;
                        }
                        int i15 = C7996l.f29739cd;
                        c4826d = new C4826d(i15 != 0 ? HtmlCompat.fromHtml(context.getString(i15, Arrays.copyOf(new Object[]{Integer.valueOf(i11), strM3749b3, strM3749b4}, 3)), 63) : null, i11);
                    } else if (Intrinsics3.m34262b(dVar, HttpsInstallCaViewModel.d.a.f3919a)) {
                        c4826d = new C4827e(C7996l.f29400Uc, i11, new c(httpsInstallCAFragment));
                    } else {
                        if (!Intrinsics3.m34262b(dVar, HttpsInstallCaViewModel.d.b.f3920a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String string = httpsInstallCAFragment.certFileName;
                        if (string == null) {
                            string = httpsInstallCAFragment.getString(C7996l.f29442Vc);
                            Intrinsics3.m34266f(string, "getString(...)");
                        }
                        Context context2 = recyclerView.getContext();
                        Intrinsics3.m34266f(context2, "getContext(...)");
                        int i16 = C7996l.f29782dd;
                        c4826d = new C4826d(i16 != 0 ? HtmlCompat.fromHtml(context2.getString(i16, Arrays.copyOf(new Object[]{Integer.valueOf(i11), string}, 2)), 63) : null, i11);
                    }
                    arrayList.add(c4826d);
                    i10 = i11;
                }
                entities.addAll(arrayList);
                HttpsInstallCaViewModel.a additionalTooltipType = this.f17109j.getAdditionalTooltipType();
                if (additionalTooltipType == null) {
                    return;
                }
                entities.add(new C4823a(additionalTooltipType, this.f17109j.getTooltipExpanded(), new d(this.f17107e.m18135J()), this.f17109j.getCertificateLabelId()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$b */
        /* JADX INFO: compiled from: HttpsInstallCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f17117e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18168a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(Collections4.m28627p(Reflection.m34216b(C4827e.class), Reflection.m34216b(C4826d.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m18168a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4833k(RecyclerView recyclerView, HttpsInstallCaViewModel.Configuration configuration) {
            super(1);
            this.f17105i = recyclerView;
            this.f17106j = configuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m18166a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(HttpsInstallCAFragment.this, this.f17105i, this.f17106j));
            linearRecycler.m8718q(b.f17117e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m18166a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$l */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4834l extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17118e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4834l(String str) {
            super(0);
            this.f17118e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17118e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4835m extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17119e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4835m(Fragment fragment) {
            super(0);
            this.f17119e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17119e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4836n extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17120e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4836n(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17120e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17120e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4837o extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17121e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4837o(Lazy5 lazy5) {
            super(0);
            this.f17121e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17121e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4838p extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17122e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17123i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4838p(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17122e = interfaceC10177a;
            this.f17123i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17122e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17123i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public HttpsInstallCAFragment() {
        C4834l c4834l = new C4834l(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4836n(new C4835m(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(HttpsInstallCaViewModel.class), new C4837o(lazy5M27661a), new C4838p(null, lazy5M27661a), c4834l);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.InstallationInstructionsScreen;
    }

    /* JADX INFO: renamed from: J */
    public final HttpsInstallCaViewModel m18135J() {
        return (HttpsInstallCaViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final void m18136K(HttpsInstallCaViewModel.e type) {
        View view;
        Context context = getContext();
        if (context == null || (view = getView()) == null) {
            return;
        }
        int i10 = C4828f.f17096a[type.ordinal()];
        if (i10 == 1) {
            NavigationExtensions.m3752b(Navigation2.f32346a, context, new C4829g(view));
        } else {
            if (i10 != 2) {
                return;
            }
            NavigationExtensions.m3753c(Navigation2.f32346a, context, new C4830h(view));
        }
    }

    /* JADX INFO: renamed from: L */
    public final RecyclerAssistant m18137L(RecyclerView recycler, HttpsInstallCaViewModel.Configuration configuration) {
        return LinearRecyclerPackager2.m8586d(recycler, null, new C4833k(recycler, configuration), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28296a1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m18135J().m5004m();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        this.nextButton = (Button) view.findViewById(C7990f.f27809W6);
        Bundle arguments = getArguments();
        this.certFileName = arguments != null ? arguments.getString("cert_file_name") : null;
        RealTimeLiveData<HttpsInstallCaViewModel.Configuration> realTimeLiveDataM5003l = m18135J().m5003l();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5003l.observe(viewLifecycleOwner, new C4832j(new C4831i(animationView, textView, recyclerView)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m18135J(), null, 1, null);
    }
}
