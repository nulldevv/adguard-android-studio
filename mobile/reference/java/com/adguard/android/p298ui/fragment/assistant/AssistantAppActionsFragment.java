package com.adguard.android.p298ui.fragment.assistant;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.fragment.assistant.AssistantAppActionsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import java.util.List;
import p046E5.Icon;
import p070H.AbstractC0712w;
import p070H.C0700k;
import p070H.C0701l;
import p070H.C0702m;
import p070H.C0703n;
import p070H.C0704o;
import p070H.C0705p;
import p070H.C0706q;
import p070H.C0707r;
import p070H.C0708s;
import p070H.C0709t;
import p162Q1.AssistantFragment;
import p225W4.MakeRoundedExtensions;
import p225W4.MakeRoundedExtensions2;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.Navigation2;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p530x5.MemCache;
import p538y3.DimensionExtensions;
import p554I2.AssistantViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0006)*+,-.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R'\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020$0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010'¨\u0006/"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;", "LQ1/i;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "packageName", "packageNameParamName", "action", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "E", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V", "", "uid", "D", "(ILjava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V", "LI2/m;", "k", "Le7/g;", "C", "()LI2/m;", "vm", "Lx5/n;", "LE5/b;", "l", "B", "()Lx5/n;", "iconCache", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantAppActionsFragment extends AssistantFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AssistantViewModel.class), new C4798i(this), new C4799j(null, this), new C4797h(null));

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a */
    /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;", "LI2/m$a;", "app", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;LI2/m$a;)V", "g", "LI2/m$a;", "getApp", "()LI2/m$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4790a extends C1384v<C4790a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AssistantViewModel.App app;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AssistantAppActionsFragment f16964h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppActionsFragment f16965e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AssistantViewModel.App f16966i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantAppActionsFragment assistantAppActionsFragment, AssistantViewModel.App app) {
                super(3);
                this.f16965e = assistantAppActionsFragment;
                this.f16966i = app;
            }

            /* JADX INFO: renamed from: a */
            public final void m18066a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f16965e.m18060B().m39907i(this.f16966i.getPackageName());
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleTitle(this.f16966i.getAppName());
                AbstractC0712w firewallBlockingStrategy = this.f16966i.getFirewallBlockingStrategy();
                if ((firewallBlockingStrategy instanceof C0700k) || (firewallBlockingStrategy instanceof C0701l) || (firewallBlockingStrategy instanceof C0702m) || (firewallBlockingStrategy instanceof C0705p) || (firewallBlockingStrategy instanceof C0706q) || (firewallBlockingStrategy instanceof C0707r) || (firewallBlockingStrategy instanceof C0703n) || (firewallBlockingStrategy instanceof C0704o) || (firewallBlockingStrategy instanceof C0708s) || (firewallBlockingStrategy instanceof C0709t)) {
                    AssistantAppActionsFragment assistantAppActionsFragment = this.f16965e;
                    view.setMiddleSummary(FragmentExtensions.m23996e(assistantAppActionsFragment, C7996l.f29553Y2, new Object[]{assistantAppActionsFragment.m10136x(this.f16966i.getTime())}, null, 4, null));
                } else if (firewallBlockingStrategy == null) {
                    AssistantAppActionsFragment assistantAppActionsFragment2 = this.f16965e;
                    view.setMiddleSummary(FragmentExtensions.m23996e(assistantAppActionsFragment2, C7996l.f29595Z2, new Object[]{assistantAppActionsFragment2.m10136x(this.f16966i.getTime())}, null, 4, null));
                }
                if (this.f16966i.getFirewallBlockingStrategy() != null) {
                    view.setMiddleSummaryColorByAttr(C7986b.f27273G);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18066a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4790a(AssistantAppActionsFragment assistantAppActionsFragment, AssistantViewModel.App app) {
            super(new a(assistantAppActionsFragment, app), null, null, null, false, 30, null);
            Intrinsics3.m34267g(app, "app");
            this.f16964h = assistantAppActionsFragment;
            this.app = app;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$b */
    /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$b;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;", "", "uid", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;ILcom/adguard/android/ui/activity/MainActivity$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4791b extends C1384v<C4791b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$b$a */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppActionsFragment f16968e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f16969i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ MainActivity.EnumC4569b f16970j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantAppActionsFragment assistantAppActionsFragment, int i10, MainActivity.EnumC4569b enumC4569b) {
                super(3);
                this.f16968e = assistantAppActionsFragment;
                this.f16969i = i10;
                this.f16970j = enumC4569b;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18068c(AssistantAppActionsFragment this$0, int i10, MainActivity.EnumC4569b enumC4569b, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m18064D(i10, "uid", "navigate to apps management for app", enumC4569b);
            }

            /* JADX INFO: renamed from: b */
            public final void m18069b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29385U2);
                StartImage.a.m37260a(view, C7989e.f27451e0, false, 2, null);
                final AssistantAppActionsFragment assistantAppActionsFragment = this.f16968e;
                final int i10 = this.f16969i;
                final MainActivity.EnumC4569b enumC4569b = this.f16970j;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantAppActionsFragment.C4791b.a.m18068c(assistantAppActionsFragment, i10, enumC4569b, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18069b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        public C4791b(int i10, MainActivity.EnumC4569b enumC4569b) {
            super(new a(AssistantAppActionsFragment.this, i10, enumC4569b), null, null, null, false, 30, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$c */
    /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$c;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4792c extends C1384v<C4792c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$c$a */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppActionsFragment f16972e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantAppActionsFragment assistantAppActionsFragment) {
                super(3);
                this.f16972e = assistantAppActionsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18071c(AssistantAppActionsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m18072b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29638a3);
                StartImage.a.m37260a(view, C7989e.f27471i0, false, 2, null);
                final AssistantAppActionsFragment assistantAppActionsFragment = this.f16972e;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantAppActionsFragment.C4792c.a.m18071c(assistantAppActionsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18072b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        public C4792c() {
            super(new a(AssistantAppActionsFragment.this), null, null, null, false, 30, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d */
    /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$b;", "Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;", "", "uid", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;ILcom/adguard/android/ui/activity/MainActivity$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4793d extends C1384v<C4791b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppActionsFragment f16974e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f16975i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ MainActivity.EnumC4569b f16976j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantAppActionsFragment assistantAppActionsFragment, int i10, MainActivity.EnumC4569b enumC4569b) {
                super(3);
                this.f16974e = assistantAppActionsFragment;
                this.f16975i = i10;
                this.f16976j = enumC4569b;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m18074c(AssistantAppActionsFragment this$0, int i10, MainActivity.EnumC4569b enumC4569b, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m18064D(i10, "uid", "navigate to custom firewall rules for app", enumC4569b);
            }

            /* JADX INFO: renamed from: b */
            public final void m18075b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29427V2);
                StartImage.a.m37260a(view, C7989e.f27497n1, false, 2, null);
                final AssistantAppActionsFragment assistantAppActionsFragment = this.f16974e;
                final int i10 = this.f16975i;
                final MainActivity.EnumC4569b enumC4569b = this.f16976j;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantAppActionsFragment.C4793d.a.m18074c(assistantAppActionsFragment, i10, enumC4569b, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18075b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        public C4793d(int i10, MainActivity.EnumC4569b enumC4569b) {
            super(new a(AssistantAppActionsFragment.this, i10, enumC4569b), null, null, null, false, 30, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$e */
    /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$e;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;", "", "packageName", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4794e extends C1384v<C4794e> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AssistantAppActionsFragment f16977g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$e$a */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppActionsFragment f16978e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f16979i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ MainActivity.EnumC4569b f16980j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantAppActionsFragment assistantAppActionsFragment, String str, MainActivity.EnumC4569b enumC4569b) {
                super(3);
                this.f16978e = assistantAppActionsFragment;
                this.f16979i = str;
                this.f16980j = enumC4569b;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18077c(AssistantAppActionsFragment this$0, String packageName, MainActivity.EnumC4569b enumC4569b, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                this$0.m18065E(packageName, "search query", "navigate to recent activity with search query", enumC4569b);
            }

            /* JADX INFO: renamed from: b */
            public final void m18078b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29469W2);
                StartImage.a.m37260a(view, C7989e.f27369L1, false, 2, null);
                final AssistantAppActionsFragment assistantAppActionsFragment = this.f16978e;
                final String str = this.f16979i;
                final MainActivity.EnumC4569b enumC4569b = this.f16980j;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantAppActionsFragment.C4794e.a.m18077c(assistantAppActionsFragment, str, enumC4569b, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18078b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4794e(AssistantAppActionsFragment assistantAppActionsFragment, String packageName, MainActivity.EnumC4569b enumC4569b) {
            super(new a(assistantAppActionsFragment, packageName, enumC4569b), null, null, null, false, 30, null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.f16977g = assistantAppActionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$f */
    /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$f;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;", "", "packageName", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4795f extends C1384v<C4795f> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AssistantAppActionsFragment f16981g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$f$a */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppActionsFragment f16982e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f16983i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ MainActivity.EnumC4569b f16984j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantAppActionsFragment assistantAppActionsFragment, String str, MainActivity.EnumC4569b enumC4569b) {
                super(3);
                this.f16982e = assistantAppActionsFragment;
                this.f16983i = str;
                this.f16984j = enumC4569b;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m18080c(AssistantAppActionsFragment this$0, String packageName, MainActivity.EnumC4569b enumC4569b, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                this$0.m18065E(packageName, "package name", "navigate to statistics for app", enumC4569b);
            }

            /* JADX INFO: renamed from: b */
            public final void m18081b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29511X2);
                StartImage.a.m37260a(view, C7989e.f27423Y0, false, 2, null);
                final AssistantAppActionsFragment assistantAppActionsFragment = this.f16982e;
                final String str = this.f16983i;
                final MainActivity.EnumC4569b enumC4569b = this.f16984j;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantAppActionsFragment.C4795f.a.m18080c(assistantAppActionsFragment, str, enumC4569b, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18081b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4795f(AssistantAppActionsFragment assistantAppActionsFragment, String packageName, MainActivity.EnumC4569b enumC4569b) {
            super(new a(assistantAppActionsFragment, packageName, enumC4569b), null, null, null, false, 30, null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.f16981g = assistantAppActionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$g */
    /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4796g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AssistantViewModel.App f16986i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MainActivity.EnumC4569b f16987j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$g$a */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppActionsFragment f16988e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AssistantViewModel.App f16989i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ MainActivity.EnumC4569b f16990j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantAppActionsFragment assistantAppActionsFragment, AssistantViewModel.App app, MainActivity.EnumC4569b enumC4569b) {
                super(1);
                this.f16988e = assistantAppActionsFragment;
                this.f16989i = app;
                this.f16990j = enumC4569b;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                entities.add(new C4790a(this.f16988e, this.f16989i));
                entities.add(new C4794e(this.f16988e, this.f16989i.getPackageName(), this.f16990j));
                entities.add(new C4795f(this.f16988e, this.f16989i.getPackageName(), this.f16990j));
                entities.add(this.f16988e.new C4791b(this.f16989i.getUid(), this.f16990j));
                entities.add(this.f16988e.new C4793d(this.f16989i.getUid(), this.f16990j));
                entities.add(this.f16988e.new C4792c());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$g$b */
        /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f16991e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$g$b$a */
            /* JADX INFO: compiled from: AssistantAppActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f16992e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m18084a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.valueOf(hideIf instanceof C4790a);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m18084a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18083a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f16992e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m18083a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4796g(AssistantViewModel.App app, MainActivity.EnumC4569b enumC4569b) {
            super(1);
            this.f16986i = app;
            this.f16987j = enumC4569b;
        }

        /* JADX INFO: renamed from: a */
        public final void m18082a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(AssistantAppActionsFragment.this, this.f16986i, this.f16987j));
            linearRecycler.m8718q(b.f16991e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m18082a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$h */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4797h extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16993e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4797h(String str) {
            super(0);
            this.f16993e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16993e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4798i extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f16994e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4798i(Fragment fragment) {
            super(0);
            this.f16994e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f16994e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4799j extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16995e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f16996i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4799j(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f16995e = interfaceC10177a;
            this.f16996i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16995e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f16996i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4800k extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16997e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4800k(String str) {
            super(0);
            this.f16997e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f16997e);
        }
    }

    public AssistantAppActionsFragment() {
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C4800k(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final MemCache<String, Icon> m18060B() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final AssistantViewModel m18063C() {
        return (AssistantViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final void m18064D(int uid, String packageNameParamName, String action, MainActivity.EnumC4569b strategy) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Bundle bundle = new Bundle();
        bundle.putBoolean(action, true);
        bundle.putInt(packageNameParamName, uid);
        bundle.putSerializable("navigate strategy", strategy);
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, activity, MainActivity.class, bundle, null, null, 0, 56, null);
        activity.finish();
    }

    /* JADX INFO: renamed from: E */
    public final void m18065E(String packageName, String packageNameParamName, String action, MainActivity.EnumC4569b strategy) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Bundle bundle = new Bundle();
        bundle.putBoolean(action, true);
        bundle.putString(packageNameParamName, packageName);
        bundle.putSerializable("navigate strategy", strategy);
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, activity, MainActivity.class, bundle, null, null, 0, 56, null);
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28379m0, container, false);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        MainActivity.EnumC4569b enumC4569b = (MainActivity.EnumC4569b) (arguments != null ? arguments.getSerializable("navigate strategy") : null);
        AssistantViewModel.App selectedApp = m18063C().getSelectedApp();
        if (selectedApp == null) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34264d(recyclerView);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        MakeRoundedExtensions.m13003b(recyclerView, DimensionExtensions.m40373b(context, C7986b.f27282c), MakeRoundedExtensions2.All);
        Intrinsics3.m34264d(recyclerView);
        LinearRecyclerPackager2.m8586d(recyclerView, null, new C4796g(selectedApp, enumC4569b), 2, null);
    }
}
