package com.adguard.android.p298ui.fragment.assistant;

import android.content.Context;
import android.graphics.drawable.Drawable;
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
import com.adguard.android.p298ui.fragment.assistant.AssistantWebsiteActionsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import java.util.List;
import java.util.Map;
import p162Q1.AssistantFragment;
import p225W4.MakeRoundedExtensions;
import p225W4.MakeRoundedExtensions2;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p343g5.Navigation2;
import p442p5.StartImage;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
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

/* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0006\u001f !\"#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006%"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;", "LQ1/i;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "action", "", "stringExtras", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "C", "(Ljava/lang/String;Ljava/util/Map;Lcom/adguard/android/ui/activity/MainActivity$b;)V", "LI2/m;", "k", "Le7/g;", "B", "()LI2/m;", "vm", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantWebsiteActionsFragment extends AssistantFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AssistantViewModel.class), new C4815i(this), new C4816j(null, this), new C4814h(null));

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$a */
    /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;", "", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4807a extends C1384v<C4807a> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AssistantWebsiteActionsFragment f17008g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$a$a */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantWebsiteActionsFragment f17009e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17010i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String str) {
                super(3);
                this.f17009e = assistantWebsiteActionsFragment;
                this.f17010i = str;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18102c(AssistantWebsiteActionsFragment this$0, String domain, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                this$0.m18097B().m5985p(domain);
                int i10 = C7990f.f27593D;
                Bundle bundle = new Bundle();
                bundle.putBoolean("extra_added", true);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m18103b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29938h3);
                StartImage.a.m37260a(view, C7989e.f27417W2, false, 2, null);
                final AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.f17009e;
                final String str = this.f17010i;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantWebsiteActionsFragment.C4807a.a.m18102c(assistantWebsiteActionsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18103b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4807a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String domain) {
            super(new a(assistantWebsiteActionsFragment, domain), null, null, null, false, 30, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f17008g = assistantWebsiteActionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$b */
    /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$b;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4808b extends C1384v<C4808b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$b$a */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantWebsiteActionsFragment f17012e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment) {
                super(3);
                this.f17012e = assistantWebsiteActionsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18105c(AssistantWebsiteActionsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m18106b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29638a3);
                StartImage.a.m37260a(view, C7989e.f27471i0, false, 2, null);
                final AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.f17012e;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantWebsiteActionsFragment.C4808b.a.m18105c(assistantWebsiteActionsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18106b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        public C4808b() {
            super(new a(AssistantWebsiteActionsFragment.this), null, null, null, false, 30, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$c */
    /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$c;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;", "", "domain", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4809c extends C1384v<C4809c> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AssistantWebsiteActionsFragment f17013g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$c$a */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantWebsiteActionsFragment f17014e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17015i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ MainActivity.EnumC4569b f17016j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String str, MainActivity.EnumC4569b enumC4569b) {
                super(3);
                this.f17014e = assistantWebsiteActionsFragment;
                this.f17015i = str;
                this.f17016j = enumC4569b;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18108c(AssistantWebsiteActionsFragment this$0, String domain, MainActivity.EnumC4569b enumC4569b, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                this$0.m18100C("navigate to recent activity with search query", MapsJVM.m28275e(Tuples3.m27680a("search query", domain)), enumC4569b);
            }

            /* JADX INFO: renamed from: b */
            public final void m18109b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29981i3);
                StartImage.a.m37260a(view, C7989e.f27369L1, false, 2, null);
                final AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.f17014e;
                final String str = this.f17015i;
                final MainActivity.EnumC4569b enumC4569b = this.f17016j;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantWebsiteActionsFragment.C4809c.a.m18108c(assistantWebsiteActionsFragment, str, enumC4569b, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18109b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4809c(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String domain, MainActivity.EnumC4569b enumC4569b) {
            super(new a(assistantWebsiteActionsFragment, domain, enumC4569b), null, null, null, false, 30, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f17013g = assistantWebsiteActionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$d */
    /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;", "", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4810d extends C1384v<C4810d> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AssistantWebsiteActionsFragment f17017g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$d$a */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantWebsiteActionsFragment f17018e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17019i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String str) {
                super(3);
                this.f17018e = assistantWebsiteActionsFragment;
                this.f17019i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m18111c(AssistantWebsiteActionsFragment this$0, String domain, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                this$0.m18097B().m5981F(domain);
                int i10 = C7990f.f27593D;
                Bundle bundle = new Bundle();
                bundle.putBoolean("extra_added", false);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m18112b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30023j3);
                StartImage.a.m37260a(view, C7989e.f27403T0, false, 2, null);
                final AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.f17018e;
                final String str = this.f17019i;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantWebsiteActionsFragment.C4810d.a.m18111c(assistantWebsiteActionsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18112b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4810d(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String domain) {
            super(new a(assistantWebsiteActionsFragment, domain), null, null, null, false, 30, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f17017g = assistantWebsiteActionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e */
    /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$e;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;", "", "domain", "companyName", "Lcom/adguard/android/ui/activity/MainActivity$b;", "strategy", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4811e extends C1384v<C4811e> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AssistantWebsiteActionsFragment f17020g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantWebsiteActionsFragment f17021e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17022i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f17023j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ MainActivity.EnumC4569b f17024k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String str, String str2, MainActivity.EnumC4569b enumC4569b) {
                super(3);
                this.f17021e = assistantWebsiteActionsFragment;
                this.f17022i = str;
                this.f17023j = str2;
                this.f17024k = enumC4569b;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18114c(AssistantWebsiteActionsFragment this$0, String domain, String companyName, MainActivity.EnumC4569b enumC4569b, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                Intrinsics3.m34267g(companyName, "$companyName");
                this$0.m18100C("navigate to statistics for domain", Maps2.m28281k(Tuples3.m27680a("domain", domain), Tuples3.m27680a("company name", companyName)), enumC4569b);
            }

            /* JADX INFO: renamed from: b */
            public final void m18115b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30066k3);
                StartImage.a.m37260a(view, C7989e.f27423Y0, false, 2, null);
                final AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.f17021e;
                final String str = this.f17022i;
                final String str2 = this.f17023j;
                final MainActivity.EnumC4569b enumC4569b = this.f17024k;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantWebsiteActionsFragment.C4811e.a.m18114c(assistantWebsiteActionsFragment, str, str2, enumC4569b, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18115b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4811e(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String domain, String companyName, MainActivity.EnumC4569b enumC4569b) {
            super(new a(assistantWebsiteActionsFragment, domain, companyName, enumC4569b), null, null, null, false, 30, null);
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(companyName, "companyName");
            this.f17020g = assistantWebsiteActionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$f */
    /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$f;", "LN4/v;", "Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;", "", "domain", "", "time", "Lt1/c;", "company", "<init>", "(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;JLt1/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4812f extends C1384v<C4812f> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AssistantWebsiteActionsFragment f17025g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$f$a */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantWebsiteActionsFragment f17026e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17027i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Company f17028j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f17029k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11142a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITI f17030e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11142a(ConstructITI constructITI) {
                    super(1);
                    this.f17030e = constructITI;
                }

                /* JADX INFO: renamed from: a */
                public final void m18117a(Drawable drawable) {
                    StartImage.a.m37261b(this.f17030e, drawable, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m18117a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String str, Company company, long j10) {
                super(3);
                this.f17026e = assistantWebsiteActionsFragment;
                this.f17027i = str;
                this.f17028j = company;
                this.f17029k = j10;
            }

            /* JADX INFO: renamed from: a */
            public final void m18116a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f17026e.m18097B().m5980E(this.f17027i, this.f17028j, new C11142a(view));
                view.setMiddleTitle(this.f17027i);
                AssistantWebsiteActionsFragment assistantWebsiteActionsFragment = this.f17026e;
                view.setMiddleSummary(FragmentExtensions.m23996e(assistantWebsiteActionsFragment, C7996l.f30152m3, new Object[]{assistantWebsiteActionsFragment.m10136x(this.f17029k)}, null, 4, null));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18116a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4812f(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, String domain, long j10, Company company) {
            super(new a(assistantWebsiteActionsFragment, domain, company, j10), null, null, null, false, 30, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f17025g = assistantWebsiteActionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$g */
    /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4813g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AssistantViewModel.Website f17032i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MainActivity.EnumC4569b f17033j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$g$a */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantWebsiteActionsFragment f17034e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AssistantViewModel.Website f17035i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ MainActivity.EnumC4569b f17036j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantWebsiteActionsFragment assistantWebsiteActionsFragment, AssistantViewModel.Website website, MainActivity.EnumC4569b enumC4569b) {
                super(1);
                this.f17034e = assistantWebsiteActionsFragment;
                this.f17035i = website;
                this.f17036j = enumC4569b;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                entities.add(new C4812f(this.f17034e, this.f17035i.getDomain(), this.f17035i.getTime(), this.f17035i.getCompany()));
                if (this.f17034e.m18097B().m5978C(this.f17035i.getDomain())) {
                    entities.add(new C4810d(this.f17034e, this.f17035i.getDomain()));
                } else {
                    entities.add(new C4807a(this.f17034e, this.f17035i.getDomain()));
                }
                entities.add(new C4809c(this.f17034e, this.f17035i.getDomain(), this.f17036j));
                if (this.f17035i.getCompany() != null) {
                    entities.add(new C4811e(this.f17034e, this.f17035i.getDomain(), this.f17035i.getCompany().getName(), this.f17036j));
                }
                entities.add(this.f17034e.new C4808b());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$g$b */
        /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f17037e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$g$b$a */
            /* JADX INFO: compiled from: AssistantWebsiteActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f17038e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m18120a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.valueOf(hideIf instanceof C4812f);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m18120a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18119a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f17038e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m18119a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4813g(AssistantViewModel.Website website, MainActivity.EnumC4569b enumC4569b) {
            super(1);
            this.f17032i = website;
            this.f17033j = enumC4569b;
        }

        /* JADX INFO: renamed from: a */
        public final void m18118a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(AssistantWebsiteActionsFragment.this, this.f17032i, this.f17033j));
            linearRecycler.m8718q(b.f17037e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m18118a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$h */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4814h extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17039e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4814h(String str) {
            super(0);
            this.f17039e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17039e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4815i extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17040e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4815i(Fragment fragment) {
            super(0);
            this.f17040e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f17040e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4816j extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17041e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f17042i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4816j(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f17041e = interfaceC10177a;
            this.f17042i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17041e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f17042i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final AssistantViewModel m18097B() {
        return (AssistantViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final void m18100C(String action, Map<String, String> stringExtras, MainActivity.EnumC4569b strategy) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Bundle bundle = new Bundle();
        bundle.putBoolean(action, true);
        for (Map.Entry<String, String> entry : stringExtras.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        bundle.putSerializable("navigate strategy", strategy);
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, activity, MainActivity.class, bundle, null, null, 0, 56, null);
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28400p0, container, false);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        MainActivity.EnumC4569b enumC4569b = (MainActivity.EnumC4569b) (arguments != null ? arguments.getSerializable("navigate strategy") : null);
        AssistantViewModel.Website selectedWebsite = m18097B().getSelectedWebsite();
        if (selectedWebsite == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34264d(recyclerView);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        MakeRoundedExtensions.m13003b(recyclerView, DimensionExtensions.m40373b(context, C7986b.f27282c), MakeRoundedExtensions2.All);
        Intrinsics3.m34264d(recyclerView);
        LinearRecyclerPackager2.m8586d(recyclerView, null, new C4813g(selectedWebsite, enumC4569b), 2, null);
    }
}
