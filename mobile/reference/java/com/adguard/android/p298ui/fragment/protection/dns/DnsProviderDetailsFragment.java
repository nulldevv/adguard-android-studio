package com.adguard.android.p298ui.fragment.protection.dns;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.dns.DnsProviderDetailsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Recycler3;
import p056F5.Localization;
import p081I0.OutboundProxy;
import p084I3.DnsProvider;
import p084I3.DnsServerType;
import p084I3.Feature2;
import p084I3.FeaturedDnsServer;
import p113L2.DnsProviderDetailsViewModel;
import p225W4.ShadowExtensions2;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p351h2.DnsServerTypeExtensions;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p538y3.DrawableExtensions2;
import p539y4.Dialog;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 12\u00020\u0001:\u0006234567B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u000b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00068"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "LZ4/k;", "<init>", "()V", "Landroid/view/View;", "LC5/b;", "LL2/e$b;", "configurationHolder", "Le7/E;", "I", "(Landroid/view/View;LC5/b;)V", "LN4/Q;", "H", "(Landroid/view/View;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "configuration", "sourceView", "J", "(LL2/e$b;Landroid/view/View;)V", "LL2/e;", "j", "Le7/g;", "G", "()LL2/e;", "vm", "LF5/f;", "k", "F", "()LF5/f;", "localization", "LA2/b;", "l", "LA2/b;", "transitiveWarningHandler", "m", "LN4/Q;", "recyclerAssistant", "n", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsProviderDetailsFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;", "LN4/v;", "", Action.NAME_ATTRIBUTE, "description", "", "drawableId", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILX4/a;)V", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "h", "j", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6031b extends C1384v<C6031b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String description;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21880e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f21881i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f21882j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f21883k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, int i10, ColorStrategy colorStrategy) {
                super(3);
                this.f21880e = str;
                this.f21881i = str2;
                this.f21882j = i10;
                this.f21883k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m21462a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f21880e);
                view.setMiddleSummary(this.f21881i);
                StartImage.a.m37260a(view, this.f21882j, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21883k);
                EndImage.a.m37252a(view, C7989e.f27363K0, false, 2, null);
                view.setEndIconTintByColorStrategy(this.f21883k);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21462a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b$b */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6031b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21884e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6031b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b$c */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6031b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21885e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f21886i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f21887j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2, ColorStrategy colorStrategy) {
                super(1);
                this.f21885e = str;
                this.f21886i = str2;
                this.f21887j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6031b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getName(), this.f21885e) && Intrinsics3.m34262b(it.getDescription(), this.f21886i) && it.getColorStrategy() == this.f21887j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6031b(String name, String description, @DrawableRes int i10, ColorStrategy colorStrategy) {
            super(new a(name, description, i10, colorStrategy), null, b.f21884e, new c(name, description, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(description, "description");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.name = name;
            this.description = description;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "", Action.NAME_ATTRIBUTE, "description", "LX4/a;", "colorStrategy", "", "providerId", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Ljava/lang/String;Ljava/lang/String;LX4/a;I)V", "g", "LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6032c extends AbstractC1350S<C6032c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DnsProviderDetailsFragment f21889h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21890e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f21891i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DnsProviderDetailsFragment f21892j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f21893k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f21894l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, DnsProviderDetailsFragment dnsProviderDetailsFragment, int i10, ColorStrategy colorStrategy) {
                super(3);
                this.f21890e = str;
                this.f21891i = str2;
                this.f21892j = dnsProviderDetailsFragment;
                this.f21893k = i10;
                this.f21894l = colorStrategy;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21467c(DnsProviderDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m21468b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                ImageView imageView;
                Drawable drawableM13525f;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final DnsProviderDetailsFragment dnsProviderDetailsFragment = this.f21892j;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: h2.F
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            DnsProviderDetailsFragment.C6032c.a.m21467c(dnsProviderDetailsFragment, view2);
                        }
                    });
                }
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f21890e);
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 != null) {
                    textView2.setText(this.f21891i);
                }
                if (!this.f21892j.m21457G().m7610i(this.f21893k) || (imageView = (ImageView) aVar.m8778b(C7990f.f27634G7)) == null) {
                    return;
                }
                ColorStrategy colorStrategy = this.f21894l;
                Drawable drawable = ContextCompat.getDrawable(imageView.getContext(), C7989e.f27475j);
                if (drawable != null) {
                    Intrinsics3.m34264d(drawable);
                    drawableM13525f = ViewColorStrategyExtensions.m13525f(drawable, colorStrategy);
                } else {
                    drawableM13525f = null;
                }
                imageView.setImageDrawable(drawableM13525f);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21468b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$b */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6032c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21895e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6032c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$c */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6032c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f21896e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f21896e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6032c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f21896e == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6032c(DnsProviderDetailsFragment dnsProviderDetailsFragment, String name, String description, ColorStrategy colorStrategy, int i10) {
            super(C7991g.f28340g3, new a(name, description, dnsProviderDetailsFragment, i10, colorStrategy), null, b.f21895e, new c(colorStrategy), false, 36, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(description, "description");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f21889h = dnsProviderDetailsFragment;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "LL2/e$b;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;)V", "g", "LL2/e$b;", IntegerTokenConverter.CONVERTER_KEY, "()LL2/e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6033d extends C1384v<C6033d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DnsProviderDetailsViewModel.Configuration configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DnsProviderDetailsFragment f21898h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsProviderDetailsViewModel.Configuration f21899e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsProviderDetailsFragment f21900i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsProviderDetailsViewModel.Configuration configuration, DnsProviderDetailsFragment dnsProviderDetailsFragment) {
                super(3);
                this.f21899e = configuration;
                this.f21900i = dnsProviderDetailsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21473c(DnsProviderDetailsFragment this$0, DnsProviderDetailsViewModel.Configuration configuration, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(configuration, "$configuration");
                Intrinsics3.m34264d(view);
                this$0.m21458J(configuration, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m21474b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27416W1, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21899e.getColorStrategy());
                view.setMiddleTitle(C7996l.f30701yu);
                view.setMiddleSummary(DnsServerTypeExtensions.m29512a(this.f21899e.getPreferredServer().getType()));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final DnsProviderDetailsFragment dnsProviderDetailsFragment = this.f21900i;
                final DnsProviderDetailsViewModel.Configuration configuration = this.f21899e;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.G
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsProviderDetailsFragment.C6033d.a.m21473c(dnsProviderDetailsFragment, configuration, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21474b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$b */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6033d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21901e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6033d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$c */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6033d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsProviderDetailsViewModel.Configuration f21902e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsProviderDetailsViewModel.Configuration configuration) {
                super(1);
                this.f21902e = configuration;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6033d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getConfiguration().getPreferredServer().getType() == this.f21902e.getPreferredServer().getType() && it.getConfiguration().getColorStrategy() == this.f21902e.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6033d(DnsProviderDetailsFragment dnsProviderDetailsFragment, DnsProviderDetailsViewModel.Configuration configuration) {
            super(new a(configuration, dnsProviderDetailsFragment), null, b.f21901e, new c(configuration), false, 18, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f21898h = dnsProviderDetailsFragment;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final DnsProviderDetailsViewModel.Configuration getConfiguration() {
            return this.configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$e */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6034e extends AbstractC1350S<C6034e> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$e$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f21904e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21477a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f30658xu);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21477a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$e$b */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$e;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6034e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21905e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6034e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$e$c */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$e;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6034e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21906e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6034e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6034e() {
            super(C7991g.f28347h3, a.f21904e, null, b.f21905e, c.f21906e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$f;", "LN4/v;", "", "website", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;LX4/a;)V", "g", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6035f extends C1384v<C6035f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f21908e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f21909i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ColorStrategy colorStrategy, String str) {
                super(3);
                this.f21908e = colorStrategy;
                this.f21909i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m21482c(ConstructITI view, String website, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(website, "$website");
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, website, null, false, 12, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m21483b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27469h3, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21908e);
                view.setMiddleTitle(C7996l.f28787Fu);
                view.setMiddleSummary(this.f21909i);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final String str = this.f21909i;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.H
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsProviderDetailsFragment.C6035f.a.m21482c(view, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21483b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f$b */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$f;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6035f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21910e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6035f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f$c */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$f;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6035f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f21911e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f21911e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6035f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.colorStrategy == this.f21911e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6035f(String website, ColorStrategy colorStrategy) {
            super(new a(colorStrategy, website), null, b.f21910e, new c(colorStrategy), false, 18, null);
            Intrinsics3.m34267g(website, "website");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$g */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LL2/e$b;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6036g extends Lambda implements Function1<OptionalHolder<DnsProviderDetailsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21913i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6036g(View view) {
            super(1);
            this.f21913i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21486a(OptionalHolder<DnsProviderDetailsViewModel.Configuration> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            if (configurationHolder.m1363a() == null) {
                FragmentExtensions.m23993b(DnsProviderDetailsFragment.this, false, null, 3, null);
                return;
            }
            RecyclerAssistant recyclerAssistant = DnsProviderDetailsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            DnsProviderDetailsFragment.this.m21452I(this.f21913i, configurationHolder);
            DnsProviderDetailsFragment dnsProviderDetailsFragment = DnsProviderDetailsFragment.this;
            dnsProviderDetailsFragment.recyclerAssistant = dnsProviderDetailsFragment.m21451H(this.f21913i, configurationHolder);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
            m21486a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$h */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6037h implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21914a;

        public C6037h(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21914a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21914a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21914a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6038i extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21915e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsProviderDetailsFragment f21916i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f21917j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21918e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsProviderDetailsFragment f21919i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f21920j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder, DnsProviderDetailsFragment dnsProviderDetailsFragment, View view) {
                super(1);
                this.f21918e = optionalHolder;
                this.f21919i = dnsProviderDetailsFragment;
                this.f21920j = view;
            }

            /* JADX INFO: renamed from: b */
            public static final void m21489b(DnsProviderDetailsFragment this$0, DnsProviderDetailsViewModel.Configuration configuration, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(configuration, "$configuration");
                this$0.m21457G().m7611n(configuration.getPreferredServer());
                FragmentExtensions.m23999h(this$0);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                final DnsProviderDetailsViewModel.Configuration configurationM1363a = this.f21918e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f21919i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                DnsProvider provider = configurationM1363a.getProvider();
                DnsProviderDetailsFragment dnsProviderDetailsFragment = this.f21919i;
                entities.add(new C6032c(dnsProviderDetailsFragment, provider.m6258f(dnsProviderDetailsFragment.m21450F()), provider.m6257e(this.f21919i.m21450F()), configurationM1363a.getColorStrategy(), provider.getId()));
                String homepage = provider.getHomepage();
                if (homepage != null) {
                    entities.add(new C6035f(homepage, configurationM1363a.getColorStrategy()));
                }
                entities.add(new C6033d(this.f21919i, configurationM1363a));
                entities.add(this.f21919i.new C6034e());
                List<Feature2> listM7621f = configurationM1363a.m7621f();
                DnsProviderDetailsFragment dnsProviderDetailsFragment2 = this.f21919i;
                View view = this.f21920j;
                ArrayList arrayList = new ArrayList();
                for (Feature2 feature2 : listM7621f) {
                    String strM6271b = feature2.m6271b(dnsProviderDetailsFragment2.m21450F());
                    String strM6270a = feature2.m6270a(dnsProviderDetailsFragment2.m21450F());
                    String logo = feature2.getLogo();
                    Context context = view.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    arrayList.add(new C6031b(strM6271b, strM6270a, DrawableExtensions2.m40377b(context, null, logo, C7989e.f27402T, 1, null), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(arrayList);
                View viewFindViewById = this.f21920j.findViewById(C7990f.f27624F8);
                final DnsProviderDetailsFragment dnsProviderDetailsFragment3 = this.f21919i;
                Button button = (Button) viewFindViewById;
                button.setText(configurationM1363a.getProviderSelected() ? C7996l.f30529uu : C7996l.f30572vu);
                button.setEnabled(!configurationM1363a.getProviderSelected());
                button.setOnClickListener(new View.OnClickListener() { // from class: h2.I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsProviderDetailsFragment.C6038i.a.m21489b(dnsProviderDetailsFragment3, configurationM1363a, view2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$b */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f21921e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21490a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.getHideBetweenTypes().m8759g(Collections4.m28627p(Tuples3.m27680a(Reflection.m34216b(C6032c.class), Reflection.m34216b(C6035f.class)), Tuples3.m27680a(Reflection.m34216b(C6033d.class), Reflection.m34216b(C6034e.class)), Tuples3.m27680a(Reflection.m34216b(C6034e.class), Reflection.m34216b(C6031b.class))));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m21490a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6038i(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder, DnsProviderDetailsFragment dnsProviderDetailsFragment, View view) {
            super(1);
            this.f21915e = optionalHolder;
            this.f21916i = dnsProviderDetailsFragment;
            this.f21917j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21487a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f21915e, this.f21916i, this.f21917j));
            linearRecycler.m8718q(b.f21921e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21487a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$j */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6039j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21923i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6039j(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21923i = optionalHolder;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxy selectedProxy;
            Integer id;
            DnsProviderDetailsFragment dnsProviderDetailsFragment = DnsProviderDetailsFragment.this;
            int[] iArr = {C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5, C7990f.f27975l5, C7990f.f27986m5};
            int i10 = C7990f.f27598D4;
            Bundle bundle = new Bundle();
            DnsProviderDetailsViewModel.Configuration configurationM1363a = this.f21923i.m1363a();
            if (configurationM1363a != null && (selectedProxy = configurationM1363a.getSelectedProxy()) != null && (id = selectedProxy.getId()) != null) {
                bundle.putInt("current_proxy_id", id.intValue());
            }
            Unit unit = Unit.f31232a;
            dnsProviderDetailsFragment.m14047s(iArr, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$k */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6040k extends Lambda implements InterfaceC10177a<Unit> {
        public C6040k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(DnsProviderDetailsFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$l */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6041l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f21925e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$l$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f21926e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f21926e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f21926e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6041l(View view) {
            super(0);
            this.f21925e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f21925e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f21925e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$m */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6042m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21927e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsProviderDetailsFragment f21928i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6042m(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder, DnsProviderDetailsFragment dnsProviderDetailsFragment) {
            super(0);
            this.f21927e = optionalHolder;
            this.f21928i = dnsProviderDetailsFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsProvider provider;
            DnsProviderDetailsViewModel.Configuration configurationM1363a = this.f21927e.m1363a();
            if (configurationM1363a == null || (provider = configurationM1363a.getProvider()) == null) {
                return;
            }
            this.f21928i.m21457G().m7612o(provider.getId());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$n */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6043n extends Lambda implements InterfaceC10177a<Unit> {
        public C6043n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DnsProviderDetailsFragment.this, C7990f.f28084v4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$o */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6044o extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21930e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6044o(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21930e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsProviderDetailsViewModel.Configuration configurationM1363a = this.f21930e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getDnsProtectionEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$p */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6045p extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21931e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6045p(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21931e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsProviderDetailsViewModel.Configuration configurationM1363a = this.f21931e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getManualProxyEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$q */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6046q extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21932e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6046q(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21932e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsProviderDetailsViewModel.Configuration configurationM1363a = this.f21932e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getPrivateDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$r */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6047r extends Lambda implements InterfaceC10177a<Unit> {
        public C6047r() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsProviderDetailsFragment.this.m21457G().m7608g();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$s */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6048s extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsProviderDetailsViewModel.Configuration> f21934e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6048s(OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21934e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsProviderDetailsViewModel.Configuration configurationM1363a = this.f21934e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getFakeDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t */
    /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "LI3/c;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6049t extends Lambda implements Function1<SingleChoiceDialogPackager<DnsServerType>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsProviderDetailsViewModel.Configuration f21935e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsProviderDetailsFragment f21936i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a */
        /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "LI3/c;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DnsServerType>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsProviderDetailsViewModel.Configuration f21937e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsProviderDetailsFragment f21938i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LI3/c;", "dnsServerType", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LI3/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11409a extends Lambda implements Function2<ConstructRTI, DnsServerType, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11409a f21939e = new C11409a();

                public C11409a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m21493a(ConstructRTI view, DnsServerType dnsServerType) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dnsServerType, "dnsServerType");
                    view.setMiddleTitle(DnsServerTypeExtensions.m29512a(dnsServerType));
                    view.setCompoundButtonTalkback(DnsServerTypeExtensions.m29512a(dnsServerType));
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, DnsServerType dnsServerType) {
                    m21493a(constructRTI, dnsServerType);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b */
            /* JADX INFO: compiled from: DnsProviderDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LI3/c;", "dnsServerType", "Ly4/b;", "dialog", "Le7/E;", "a", "(LI3/c;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DnsServerType, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsProviderDetailsViewModel.Configuration f21940e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsProviderDetailsFragment f21941i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DnsProviderDetailsViewModel.Configuration configuration, DnsProviderDetailsFragment dnsProviderDetailsFragment) {
                    super(2);
                    this.f21940e = configuration;
                    this.f21941i = dnsProviderDetailsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21494a(DnsServerType dnsServerType, Dialog dialog) {
                    Object next;
                    Intrinsics3.m34267g(dnsServerType, "dnsServerType");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Iterator<T> it = this.f21940e.getProvider().m6259g().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((FeaturedDnsServer) next).getType() != dnsServerType);
                    FeaturedDnsServer featuredDnsServer = (FeaturedDnsServer) next;
                    if (featuredDnsServer != null) {
                        DnsProviderDetailsFragment dnsProviderDetailsFragment = this.f21941i;
                        DnsProviderDetailsViewModel.Configuration configuration = this.f21940e;
                        dnsProviderDetailsFragment.m21457G().m7613p(configuration.getProvider().getId(), featuredDnsServer, configuration.getProviderSelected());
                    }
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DnsServerType dnsServerType, Dialog dialog) {
                    m21494a(dnsServerType, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsProviderDetailsViewModel.Configuration configuration, DnsProviderDetailsFragment dnsProviderDetailsFragment) {
                super(1);
                this.f21937e = configuration;
                this.f21938i = dnsProviderDetailsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21492a(Recycler3<DnsServerType> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                List<FeaturedDnsServer> listM6259g = this.f21937e.getProvider().m6259g();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6259g, 10));
                Iterator<T> it = listM6259g.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FeaturedDnsServer) it.next()).getType());
                }
                recycler.m1801f(arrayList);
                recycler.m1800e(this.f21937e.getPreferredServer().getType());
                recycler.m1798c(C11409a.f21939e);
                recycler.m1799d(new b(this.f21937e, this.f21938i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DnsServerType> recycler3) {
                m21492a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6049t(DnsProviderDetailsViewModel.Configuration configuration, DnsProviderDetailsFragment dnsProviderDetailsFragment) {
            super(1);
            this.f21935e = configuration;
            this.f21936i = dnsProviderDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21491a(SingleChoiceDialogPackager<DnsServerType> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f30615wu);
            singleChoiceDialog.m1356A(new a(this.f21935e, this.f21936i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DnsServerType> singleChoiceDialogPackager) {
            m21491a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$u */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6050u extends Lambda implements InterfaceC10177a<DnsProviderDetailsViewModel> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21942e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6050u(String str) {
            super(0);
            this.f21942e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [L2.e, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final DnsProviderDetailsViewModel invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DnsProviderDetailsViewModel.class), this.f21942e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6051v extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21943e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6051v(String str) {
            super(0);
            this.f21943e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f21943e);
        }
    }

    public DnsProviderDetailsFragment() {
        DI di = DI.f41138a;
        this.vm = LazyJVM.m27662b(new C6050u(null));
        this.localization = LazyJVM.m27662b(new C6051v(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final Localization m21450F() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final RecyclerAssistant m21451H(View view, OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        Intrinsics3.m34264d(recyclerView);
        ShadowExtensions2.m13023f(recyclerView, new View[0], null, 2, null);
        Intrinsics3.m34266f(viewFindViewById, "also(...)");
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6038i(optionalHolder, this, view), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final void m21452I(View view, OptionalHolder<DnsProviderDetailsViewModel.Configuration> optionalHolder) {
        int i10;
        Spanned spannedFromHtml;
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C6040k c6040k = new C6040k();
        C6041l c6041l = new C6041l(view);
        C6039j c6039j = new C6039j(optionalHolder);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i11 = C7996l.f28658Cu;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30744zu), (InterfaceC10177a) new C6042m(optionalHolder, this), (InterfaceC10177a) new C6043n(), (InterfaceC10177a) new C6044o(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i12 = C7996l.f28701Du;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f28572Au), (InterfaceC10177a) c6040k, (InterfaceC10177a) c6040k, (InterfaceC10177a) new C6045p(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i13 = C7996l.f28744Eu;
        Object[] objArr = new Object[0];
        if (i13 == 0) {
            spannedFromHtml = null;
            i10 = 63;
        } else {
            String string = context3.getString(i13, Arrays.copyOf(objArr, 0));
            i10 = 63;
            spannedFromHtml = HtmlCompat.fromHtml(string, 63);
        }
        TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) spannedFromHtml, view.getContext().getText(C7996l.f28615Bu), (InterfaceC10177a) c6041l, (InterfaceC10177a) c6041l, (InterfaceC10177a) new C6046q(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context4 = view.getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        int i14 = C7996l.f29800dv;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, new TransitiveWarningBundle((CharSequence) (i14 == 0 ? null : HtmlCompat.fromHtml(context4.getString(i14, Arrays.copyOf(new Object[0], 0)), i10)), view.getContext().getText(C7996l.f29672av), (InterfaceC10177a) new C6047r(), (InterfaceC10177a) c6039j, (InterfaceC10177a) new C6048s(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: G */
    public final DnsProviderDetailsViewModel m21457G() {
        return (DnsProviderDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final void m21458J(DnsProviderDetailsViewModel.Configuration configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Choose a DNS provider server type", null, sourceView, new C6049t(configuration, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28163E0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
        } else {
            m21457G().m7614q(arguments.getInt("provider_id"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RealTimeLiveData<OptionalHolder<DnsProviderDetailsViewModel.Configuration>> realTimeLiveDataM7609h = m21457G().m7609h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM7609h.observe(viewLifecycleOwner, new C6037h(new C6036g(view)));
    }
}
