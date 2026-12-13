package com.adguard.android.p298ui.fragment.protection;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.AnnoyancesBlockingFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026C5.C0280c;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p032D1.Links;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p354h5.Animation;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p554I2.AnnoyanceBlockingViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002:\u0003234B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u0004R\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;", "LP1/j;", "Lu2/f;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/h$a;", "configurationHolder", "LN4/Q;", "M", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "I", "()Lz/e;", "onResume", "onDestroyView", "LI2/h;", "m", "Le7/g;", "L", "()LI2/h;", "vm", "LD1/h;", "n", "J", "()LD1/h;", "links", "Lp0/a;", "o", "K", "()Lp0/a;", "localizationManager", "p", "LN4/Q;", "recyclerAssistant", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AnnoyancesBlockingFragment extends BackButtonTelemetryTrackingFragment implements RelatedToAnnoyanceFiltersConsent {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localizationManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a */
    /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0006\u000b\r\u0012\u0013\u0010\u0014B9\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u000b\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\u0082\u0001\u0006\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "", "Lp1/d;", "filterWithMeta", "", "titleId", "messageId", "activeIconId", "nonActiveIconId", "<init>", "(Lp1/d;IIII)V", "a", "Lp1/d;", "b", "()Lp1/d;", "I", "e", "()I", "c", DateTokenConverter.CONVERTER_KEY, "f", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$a;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$b;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$c;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$d;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$e;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC5710a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final FilterWithMeta filterWithMeta;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int titleId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int messageId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int activeIconId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int nonActiveIconId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$a */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$a;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "Lp1/d;", "blockWidgetsFilter", "<init>", "(Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC5710a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterWithMeta blockWidgetsFilter) {
                super(blockWidgetsFilter, C7996l.f29216Q1, C7996l.f29258R1, C7989e.f27519r3, C7989e.f27524s3, null);
                Intrinsics3.m34267g(blockWidgetsFilter, "blockWidgetsFilter");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$b */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$b;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "Lp1/d;", "cookieNoticesFilter", "<init>", "(Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC5710a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FilterWithMeta cookieNoticesFilter) {
                super(cookieNoticesFilter, C7996l.f28795G1, C7996l.f28838H1, C7989e.f27387P0, C7989e.f27391Q0, null);
                Intrinsics3.m34267g(cookieNoticesFilter, "cookieNoticesFilter");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$c */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$c;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "Lp1/d;", "blockMobileAppBannersFilter", "<init>", "(Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC5710a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FilterWithMeta blockMobileAppBannersFilter) {
                super(blockMobileAppBannersFilter, C7996l.f28880I1, C7996l.f28922J1, C7989e.f27392Q1, C7989e.f27396R1, null);
                Intrinsics3.m34267g(blockMobileAppBannersFilter, "blockMobileAppBannersFilter");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$d */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$d;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "Lp1/d;", "otherAnnoyancesFilter", "<init>", "(Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends AbstractC5710a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(FilterWithMeta otherAnnoyancesFilter) {
                super(otherAnnoyancesFilter, C7996l.f28964K1, C7996l.f29006L1, C7989e.f27420X1, C7989e.f27424Y1, null);
                Intrinsics3.m34267g(otherAnnoyancesFilter, "otherAnnoyancesFilter");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$e */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$e;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "Lp1/d;", "blockPopupsFilter", "<init>", "(Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends AbstractC5710a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(FilterWithMeta blockPopupsFilter) {
                super(blockPopupsFilter, C7996l.f29048M1, C7996l.f29090N1, C7989e.f27426Z, C7989e.f27431a0, null);
                Intrinsics3.m34267g(blockPopupsFilter, "blockPopupsFilter");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$f */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$f;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "Lp1/d;", "blockSocialWidgetsFilter", "<init>", "(Lp1/d;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends AbstractC5710a {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(FilterWithMeta blockSocialWidgetsFilter) {
                super(blockSocialWidgetsFilter, C7996l.f29132O1, C7996l.f29174P1, C7989e.f27345G2, C7989e.f27350H2, null);
                Intrinsics3.m34267g(blockSocialWidgetsFilter, "blockSocialWidgetsFilter");
            }
        }

        public /* synthetic */ AbstractC5710a(FilterWithMeta filterWithMeta, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(filterWithMeta, i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getActiveIconId() {
            return this.activeIconId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final FilterWithMeta getFilterWithMeta() {
            return this.filterWithMeta;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getNonActiveIconId() {
            return this.nonActiveIconId;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getTitleId() {
            return this.titleId;
        }

        public AbstractC5710a(FilterWithMeta filterWithMeta, @StringRes int i10, @StringRes int i11, @DrawableRes int i12, @DrawableRes int i13) {
            this.filterWithMeta = filterWithMeta;
            this.titleId = i10;
            this.messageId = i11;
            this.activeIconId = i12;
            this.nonActiveIconId = i13;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b */
    /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "annoyancesFilterConfiguration", "LC5/a;", "", "enabledHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;LC5/a;LX4/a;)V", "g", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;", "h", "LC5/a;", "k", "()LC5/a;", "LX4/a;", "j", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5711b extends C1386x<C5711b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AbstractC5710a annoyancesFilterConfiguration;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabledHolder;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnnoyancesBlockingFragment f20545j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$a */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC5710a f20546e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20547i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f20548j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AnnoyancesBlockingFragment f20549k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11322a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AnnoyancesBlockingFragment f20550e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AbstractC5710a f20551i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11322a(AnnoyancesBlockingFragment annoyancesBlockingFragment, AbstractC5710a abstractC5710a) {
                    super(1);
                    this.f20550e = annoyancesBlockingFragment;
                    this.f20551i = abstractC5710a;
                }

                /* JADX INFO: renamed from: a */
                public final void m20548a(boolean z9) {
                    this.f20550e.m20538L().m5728l(this.f20551i.getFilterWithMeta(), z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20548a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC5710a abstractC5710a, ColorStrategy colorStrategy, Holder<Boolean> holder, AnnoyancesBlockingFragment annoyancesBlockingFragment) {
                super(3);
                this.f20546e = abstractC5710a;
                this.f20547i = colorStrategy;
                this.f20548j = holder;
                this.f20549k = annoyancesBlockingFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20547a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.m24349v(this.f20546e.getTitleId(), this.f20546e.getMessageId());
                view.setSwitchTalkback(this.f20546e.getTitleId());
                ViewColorStrategyExtensions.m13528i(view, this.f20547i, this.f20546e.getActiveIconId(), this.f20546e.getNonActiveIconId());
                ViewColorStrategyExtensions.m13527h(view, this.f20547i);
                view.m24350w(this.f20548j.m1361a().booleanValue(), new C11322a(this.f20549k, this.f20546e));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m20547a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$b */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5711b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC5710a f20552e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractC5710a abstractC5710a) {
                super(1);
                this.f20552e = abstractC5710a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5711b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20552e.getFilterWithMeta().m37226b() == it.getAnnoyancesFilterConfiguration().getFilterWithMeta().m37226b());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$c */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5711b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f20553e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20554i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f20553e = holder;
                this.f20554i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5711b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20553e.m1361a().booleanValue() == it.m20546k().m1361a().booleanValue() && this.f20554i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5711b(AnnoyancesBlockingFragment annoyancesBlockingFragment, AbstractC5710a annoyancesFilterConfiguration, Holder<Boolean> enabledHolder, ColorStrategy colorStrategy) {
            super(new a(annoyancesFilterConfiguration, colorStrategy, enabledHolder, annoyancesBlockingFragment), null, new b(annoyancesFilterConfiguration), new c(enabledHolder, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(annoyancesFilterConfiguration, "annoyancesFilterConfiguration");
            Intrinsics3.m34267g(enabledHolder, "enabledHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f20545j = annoyancesBlockingFragment;
            this.annoyancesFilterConfiguration = annoyancesFilterConfiguration;
            this.enabledHolder = enabledHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final AbstractC5710a getAnnoyancesFilterConfiguration() {
            return this.annoyancesFilterConfiguration;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m20546k() {
            return this.enabledHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c */
    /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$c;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;", "", "Lp1/d;", "enabledFilters", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Ljava/util/List;LX4/a;)V", "g", "Ljava/util/List;", "h", "LX4/a;", "j", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5712c extends C1384v<C5712c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final List<FilterWithMeta> enabledFilters;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnnoyancesBlockingFragment f20557i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c$a */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f20558e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AnnoyancesBlockingFragment f20559i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<FilterWithMeta> f20560j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(ColorStrategy colorStrategy, AnnoyancesBlockingFragment annoyancesBlockingFragment, List<? extends FilterWithMeta> list) {
                super(3);
                this.f20558e = colorStrategy;
                this.f20559i = annoyancesBlockingFragment;
                this.f20560j = list;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20554c(AnnoyancesBlockingFragment this$0, List enabledFilters, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(enabledFilters, "$enabledFilters");
                int[] iArr = {C7990f.f27909f5};
                int i10 = C7990f.f27653I4;
                Bundle bundle = new Bundle();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(enabledFilters, 10));
                Iterator it = enabledFilters.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                }
                bundle.putIntegerArrayList("filter_ids", new ArrayList<>(arrayList));
                BundleExtensions.m39803i(bundle, this$0.mo9433c());
                Unit unit = Unit.f31232a;
                this$0.m14047s(iArr, i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m20555b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                StartImage.a.m37260a(view, C7989e.f27487l1, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f20558e);
                view.setMiddleTitle(C7996l.f29342T1);
                view.setMiddleSummary(FragmentExtensions.m23996e(this.f20559i, C7996l.f29300S1, new Object[]{Integer.valueOf(this.f20560j.size())}, null, 4, null));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final AnnoyancesBlockingFragment annoyancesBlockingFragment = this.f20559i;
                final List<FilterWithMeta> list = this.f20560j;
                view.setOnClickListener(new View.OnClickListener() { // from class: d2.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AnnoyancesBlockingFragment.C5712c.a.m20554c(annoyancesBlockingFragment, list, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20555b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c$b */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$c;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5712c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f20561e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5712c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c$c */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$c;", "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5712c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<FilterWithMeta> f20562e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20563i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends FilterWithMeta> list, ColorStrategy colorStrategy) {
                super(1);
                this.f20562e = list;
                this.f20563i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5712c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20562e, it.enabledFilters) && this.f20563i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5712c(AnnoyancesBlockingFragment annoyancesBlockingFragment, List<? extends FilterWithMeta> enabledFilters, ColorStrategy colorStrategy) {
            super(new a(colorStrategy, annoyancesBlockingFragment, enabledFilters), null, b.f20561e, new c(enabledFilters, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(enabledFilters, "enabledFilters");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f20557i = annoyancesBlockingFragment;
            this.enabledFilters = enabledFilters;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d */
    /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "LI2/h$a;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5713d extends Lambda implements Function1<OptionalHolder<AnnoyanceBlockingViewModel.a>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f20564e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f20565i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstructITS f20566j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnnoyancesBlockingFragment f20567k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AnimationView f20568l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ RecyclerView f20569m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ CollapsingView f20570n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d$a */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnnoyancesBlockingFragment f20571e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TextView f20572i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AnnoyanceBlockingViewModel.a f20573j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnnoyancesBlockingFragment annoyancesBlockingFragment, TextView textView, AnnoyanceBlockingViewModel.a aVar) {
                super(1);
                this.f20571e = annoyancesBlockingFragment;
                this.f20572i = textView;
                this.f20573j = aVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m20559a(boolean z9) {
                this.f20571e.m20538L().m5727k(z9);
                TextView textView = this.f20572i;
                if (textView != null) {
                    AnnoyanceBlockingViewModel.a aVar = this.f20573j;
                    if (!z9 || aVar.getIsAnyFiltersEnabled()) {
                        VisibilityExtensions.m13035b(textView, false, 1, null);
                    } else {
                        VisibilityExtensions.m13036c(textView);
                    }
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20559a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5713d(ImageView imageView, TextView textView, ConstructITS constructITS, AnnoyancesBlockingFragment annoyancesBlockingFragment, AnimationView animationView, RecyclerView recyclerView, CollapsingView collapsingView) {
            super(1);
            this.f20564e = imageView;
            this.f20565i = textView;
            this.f20566j = constructITS;
            this.f20567k = annoyancesBlockingFragment;
            this.f20568l = animationView;
            this.f20569m = recyclerView;
            this.f20570n = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m20558a(OptionalHolder<AnnoyanceBlockingViewModel.a> optionalHolder) {
            AnnoyanceBlockingViewModel.a aVarM1363a = optionalHolder.m1363a();
            if (aVarM1363a == null) {
                return;
            }
            ImageView imageView = this.f20564e;
            if (imageView != null) {
                imageView.setImageResource(C7989e.f27436b0);
                ViewColorStrategyExtensions.m13526g(imageView, aVarM1363a.getColorStrategy());
            }
            TextView textView = this.f20565i;
            if (textView != null) {
                if (!aVarM1363a.getAnnoyancesBlockingEnabled() || aVarM1363a.getIsAnyFiltersEnabled()) {
                    VisibilityExtensions.m13035b(textView, false, 1, null);
                } else {
                    VisibilityExtensions.m13036c(textView);
                }
            }
            ConstructITS constructITS = this.f20566j;
            if (constructITS != null) {
                AnnoyancesBlockingFragment annoyancesBlockingFragment = this.f20567k;
                TextView textView2 = this.f20565i;
                ViewColorStrategyExtensions.m13527h(constructITS, aVarM1363a.getColorStrategy());
                constructITS.m24350w(aVarM1363a.getAnnoyancesBlockingEnabled(), new a(annoyancesBlockingFragment, textView2, aVarM1363a));
            }
            RecyclerAssistant recyclerAssistant = this.f20567k.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f20568l;
            animationView.m24171e();
            Unit unit = Unit.f31232a;
            Animation.m29565r(animation, new View[]{animationView}, false, new View[]{this.f20569m, this.f20570n}, false, null, 26, null);
            AnnoyancesBlockingFragment annoyancesBlockingFragment2 = this.f20567k;
            RecyclerView recyclerView = this.f20569m;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            Intrinsics3.m34264d(optionalHolder);
            annoyancesBlockingFragment2.recyclerAssistant = annoyancesBlockingFragment2.m20536M(recyclerView, optionalHolder);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AnnoyanceBlockingViewModel.a> optionalHolder) {
            m20558a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e */
    /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LI2/h$b;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "a", "(LI2/h$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5714e extends Lambda implements Function1<AnnoyanceBlockingViewModel.b, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f20575i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnnoyancesBlockingFragment f20576e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AnnoyanceBlockingViewModel.b f20577i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnnoyancesBlockingFragment annoyancesBlockingFragment, AnnoyanceBlockingViewModel.b bVar) {
                super(0);
                this.f20576e = annoyancesBlockingFragment;
                this.f20577i = bVar;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnnoyanceBlockingViewModel annoyanceBlockingViewModelM20538L = this.f20576e.m20538L();
                List<FilterWithMeta> listM5741a = this.f20577i.m5741a();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5741a, 10));
                Iterator<T> it = listM5741a.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                }
                annoyanceBlockingViewModelM20538L.m5726j(arrayList);
                this.f20576e.m20538L().m5730n(this.f20577i.m5741a());
                AnnoyanceBlockingViewModel.b bVar = this.f20577i;
                if (bVar instanceof AnnoyanceBlockingViewModel.b.a) {
                    this.f20576e.m20538L().m5727k(true);
                } else {
                    boolean z9 = bVar instanceof AnnoyanceBlockingViewModel.b.C10925b;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5714e(RecyclerView recyclerView) {
            super(1);
            this.f20575i = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m20560a(AnnoyanceBlockingViewModel.b bVar) {
            AnnoyancesBlockingFragment annoyancesBlockingFragment = AnnoyancesBlockingFragment.this;
            C0280c c0280c = new C0280c(annoyancesBlockingFragment.getActivity());
            List<FilterWithMeta> listM5741a = bVar.m5741a();
            String strMo1652i = AnnoyancesBlockingFragment.this.m20534J().mo1652i();
            LocalizationManager localizationManagerM20535K = AnnoyancesBlockingFragment.this.m20535K();
            RecyclerView recyclerView = this.f20575i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(annoyancesBlockingFragment, c0280c, listM5741a, strMo1652i, localizationManagerM20535K, recyclerView, (64 & 32) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.a.f40148e : null, (64 & 64) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.b.f40149e : null, new a(AnnoyancesBlockingFragment.this, bVar));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AnnoyanceBlockingViewModel.b bVar) {
            m20560a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$f */
    /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5715f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20578a;

        public C5715f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20578a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20578a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20578a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g */
    /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5716g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AnnoyanceBlockingViewModel.a> f20579e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnnoyancesBlockingFragment f20580i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a */
        /* JADX INFO: compiled from: AnnoyancesBlockingFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AnnoyanceBlockingViewModel.a> f20581e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AnnoyancesBlockingFragment f20582i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<AnnoyanceBlockingViewModel.a> optionalHolder, AnnoyancesBlockingFragment annoyancesBlockingFragment) {
                super(1);
                this.f20581e = optionalHolder;
                this.f20582i = annoyancesBlockingFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AnnoyanceBlockingViewModel.a aVarM1363a = this.f20581e.m1363a();
                if (aVarM1363a == null) {
                    return;
                }
                FilterWithMeta blockSocialWidgetsFilter = aVarM1363a.getBlockSocialWidgetsFilter();
                if (blockSocialWidgetsFilter != null) {
                    entities.add(new C5711b(this.f20582i, new AbstractC5710a.f(blockSocialWidgetsFilter), new Holder(Boolean.valueOf(blockSocialWidgetsFilter.getMeta().getEnabled())), aVarM1363a.getColorStrategy()));
                }
                FilterWithMeta blockCookiesNoticesFilter = aVarM1363a.getBlockCookiesNoticesFilter();
                if (blockCookiesNoticesFilter != null) {
                    entities.add(new C5711b(this.f20582i, new AbstractC5710a.b(blockCookiesNoticesFilter), new Holder(Boolean.valueOf(blockCookiesNoticesFilter.getMeta().getEnabled())), aVarM1363a.getColorStrategy()));
                }
                FilterWithMeta blockPopupsFilter = aVarM1363a.getBlockPopupsFilter();
                if (blockPopupsFilter != null) {
                    entities.add(new C5711b(this.f20582i, new AbstractC5710a.e(blockPopupsFilter), new Holder(Boolean.valueOf(blockPopupsFilter.getMeta().getEnabled())), aVarM1363a.getColorStrategy()));
                }
                FilterWithMeta blockMobileAppBanners = aVarM1363a.getBlockMobileAppBanners();
                if (blockMobileAppBanners != null) {
                    entities.add(new C5711b(this.f20582i, new AbstractC5710a.c(blockMobileAppBanners), new Holder(Boolean.valueOf(blockMobileAppBanners.getMeta().getEnabled())), aVarM1363a.getColorStrategy()));
                }
                FilterWithMeta blockWidgetsFilter = aVarM1363a.getBlockWidgetsFilter();
                if (blockWidgetsFilter != null) {
                    entities.add(new C5711b(this.f20582i, new AbstractC5710a.a(blockWidgetsFilter), new Holder(Boolean.valueOf(blockWidgetsFilter.getMeta().getEnabled())), aVarM1363a.getColorStrategy()));
                }
                FilterWithMeta blockOtherAnnoyancesFilter = aVarM1363a.getBlockOtherAnnoyancesFilter();
                if (blockOtherAnnoyancesFilter != null) {
                    entities.add(new C5711b(this.f20582i, new AbstractC5710a.d(blockOtherAnnoyancesFilter), new Holder(Boolean.valueOf(blockOtherAnnoyancesFilter.getMeta().getEnabled())), aVarM1363a.getColorStrategy()));
                }
                if (aVarM1363a.m5739i() == null) {
                    return;
                }
                entities.add(new C5712c(this.f20582i, aVarM1363a.m5739i(), aVarM1363a.getColorStrategy()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5716g(OptionalHolder<AnnoyanceBlockingViewModel.a> optionalHolder, AnnoyancesBlockingFragment annoyancesBlockingFragment) {
            super(1);
            this.f20579e = optionalHolder;
            this.f20580i = annoyancesBlockingFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20561a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f20579e, this.f20580i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m20561a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5717h extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20583e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5717h(String str) {
            super(0);
            this.f20583e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f20583e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5718i extends Lambda implements InterfaceC10177a<LocalizationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20584e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5718i(String str) {
            super(0);
            this.f20584e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LocalizationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocalizationManager.class), this.f20584e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$j */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5719j extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20585e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5719j(String str) {
            super(0);
            this.f20585e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20585e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5720k extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20586e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5720k(Fragment fragment) {
            super(0);
            this.f20586e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20586e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5721l extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20587e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5721l(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20587e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20587e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5722m extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20588e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5722m(Lazy5 lazy5) {
            super(0);
            this.f20588e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20588e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5723n extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20589e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20590i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5723n(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20589e = interfaceC10177a;
            this.f20590i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20589e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20590i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AnnoyancesBlockingFragment() {
        C5719j c5719j = new C5719j(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5721l(new C5720k(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AnnoyanceBlockingViewModel.class), new C5722m(lazy5M27661a), new C5723n(null, lazy5M27661a), c5719j);
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5717h(null));
        this.localizationManager = LazyJVM.m27662b(new C5718i(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final Links m20534J() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final LocalizationManager m20535K() {
        return (LocalizationManager) this.localizationManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final RecyclerAssistant m20536M(RecyclerView recyclerView, OptionalHolder<AnnoyanceBlockingViewModel.a> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5716g(configurationHolder, this), 2, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.AnnoyanceBlockingScreen;
    }

    /* JADX INFO: renamed from: L */
    public final AnnoyanceBlockingViewModel m20538L() {
        return (AnnoyanceBlockingViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28344h0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m20538L().m5725h();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) collapsingView.findViewById(C7990f.f27792V0);
        TextView textView = (TextView) collapsingView.findViewById(C7990f.f27820X6);
        ConstructITS constructITS = (ConstructITS) collapsingView.findViewById(C7990f.f27781U0);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27792V0), Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27820X6), Integer.valueOf(C7990f.f27781U0)))));
        m20538L().m5723f().observe(getViewLifecycleOwner(), new C5715f(new C5713d(imageView, textView, constructITS, this, animationView, recyclerView, collapsingView)));
        m20538L().m5724g().observe(getViewLifecycleOwner(), new C5715f(new C5714e(recyclerView)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m20538L(), null, 1, null);
    }
}
