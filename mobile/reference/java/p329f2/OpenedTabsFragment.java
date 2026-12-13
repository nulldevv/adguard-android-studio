package p329f2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.viewmodel.browser.BrowserViewModel;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p152P1.BackButtonTelemetryTrackingFragment;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p281b5.DefaultSnackbarWrapper;
import p281b5.SnackbarWrapper;
import p315e.C7988d;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Unit;
import p334f7.Iterables2;
import p343g5.RealTimeLiveData;
import p442p5.EndImage;
import p442p5.StartImage;
import p471s1.Tab;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p528x3.StringExtensions3;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogThemeStrategy;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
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
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: f2.w, reason: use source file name */
/* JADX INFO: compiled from: OpenedTabsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u000278B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0017¢\u0006\u0004\b!\u0010\u0003J\u0015\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00069"}, m34209d2 = {"Lf2/w;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "", "Ls1/d;", "tabsConfigurationHolder", "LN4/Q;", "L", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "v", "()Z", "onDestroyView", "hidden", "onHiddenChanged", "(Z)V", "H", "", "sessionId", "N", "(Ljava/lang/String;)V", "sourceView", "M", "(Landroid/view/View;)V", "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "m", "Le7/g;", "I", "()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "vm", "n", "LN4/Q;", "recyclerAssistant", "Lb5/c;", "o", "Lb5/c;", "tabClosedSnack", "p", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OpenedTabsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(BrowserViewModel.class), new i(this), new j(null, this), new h(null));

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public SnackbarWrapper tabClosedSnack;

    /* JADX INFO: renamed from: f2.w$b */
    /* JADX INFO: compiled from: OpenedTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lf2/w$b;", "LN4/A;", "Lf2/w;", "", "sessionId", "title", "url", "Landroid/graphics/drawable/Drawable;", "icon", "<init>", "(Lf2/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "g", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "h", "k", IntegerTokenConverter.CONVERTER_KEY, "l", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends C1333A<b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String sessionId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String title;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Drawable icon;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ OpenedTabsFragment f31820k;

        /* JADX INFO: renamed from: f2.w$b$a */
        /* JADX INFO: compiled from: OpenedTabsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OpenedTabsFragment f31821e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Drawable f31822i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f31823j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f31824k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f31825l;

            /* JADX INFO: renamed from: f2.w$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OpenedTabsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11581a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OpenedTabsFragment f31826e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f31827i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11581a(OpenedTabsFragment openedTabsFragment, String str) {
                    super(0);
                    this.f31826e = openedTabsFragment;
                    this.f31827i = str;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f31826e.m28123I().m23568c0(this.f31827i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OpenedTabsFragment openedTabsFragment, Drawable drawable, String str, String str2, String str3) {
                super(3);
                this.f31821e = openedTabsFragment;
                this.f31822i = drawable;
                this.f31823j = str;
                this.f31824k = str2;
                this.f31825l = str3;
            }

            /* JADX INFO: renamed from: c */
            public static final void m28135c(OpenedTabsFragment this$0, String sessionId, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(sessionId, "$sessionId");
                this$0.m28123I().m23540L0(sessionId);
            }

            /* JADX INFO: renamed from: b */
            public final void m28136b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Drawable drawable;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                int dimensionPixelSize = this.f31821e.getResources().getDimensionPixelSize(C7988d.f27309b);
                Drawable drawable2 = this.f31822i;
                Bitmap bitmap$default = drawable2 != null ? androidx.core.graphics.drawable.Drawable.toBitmap$default(drawable2, dimensionPixelSize, dimensionPixelSize, null, 4, null) : null;
                view.setMiddleTitle(this.f31823j);
                view.setMiddleSummary(this.f31824k);
                if (bitmap$default != null) {
                    Resources resources = this.f31821e.getResources();
                    Intrinsics3.m34266f(resources, "getResources(...)");
                    drawable = new BitmapDrawable(resources, bitmap$default);
                } else {
                    drawable = ContextCompat.getDrawable(view.getContext(), C7989e.f27474i3);
                }
                StartImage.a.m37261b(view, drawable, false, 2, null);
                EndImage.a.m37252a(view, C7989e.f27407U0, false, 2, null);
                view.setEndImageTalkback(C7996l.f29172P);
                view.setEndIconClickListener(new C11581a(this.f31821e, this.f31825l));
                final OpenedTabsFragment openedTabsFragment = this.f31821e;
                final String str = this.f31825l;
                view.setOnClickListener(new View.OnClickListener() { // from class: f2.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        OpenedTabsFragment.b.a.m28135c(openedTabsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m28136b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.w$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OpenedTabsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/w$b;", "Lf2/w;", "it", "", "a", "(Lf2/w$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11582b extends Lambda implements Function1<b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31828e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11582b(String str) {
                super(1);
                this.f31828e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f31828e, it.getSessionId()));
            }
        }

        /* JADX INFO: renamed from: f2.w$b$c */
        /* JADX INFO: compiled from: OpenedTabsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/w$b;", "Lf2/w;", "it", "", "a", "(Lf2/w$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31829e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f31830i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Drawable f31831j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2, Drawable drawable) {
                super(1);
                this.f31829e = str;
                this.f31830i = str2;
                this.f31831j = drawable;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f31829e, it.getTitle()) && Intrinsics3.m34262b(this.f31830i, it.getUrl()) && Intrinsics3.m34262b(this.f31831j, it.getIcon()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OpenedTabsFragment openedTabsFragment, String sessionId, String title, String url, Drawable drawable) {
            super(C7991g.f28213M2, new a(openedTabsFragment, drawable, title, url, sessionId), null, new C11582b(sessionId), new c(title, url, drawable), false, 36, null);
            Intrinsics3.m34267g(sessionId, "sessionId");
            Intrinsics3.m34267g(title, "title");
            Intrinsics3.m34267g(url, "url");
            this.f31820k = openedTabsFragment;
            this.sessionId = sessionId;
            this.title = title;
            this.url = url;
            this.icon = drawable;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Drawable getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: renamed from: f2.w$c */
    /* JADX INFO: compiled from: OpenedTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "", "Ls1/d;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<OptionalHolder<List<? extends Tab>>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f31833i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView recyclerView) {
            super(1);
            this.f31833i = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m28139a(OptionalHolder<List<Tab>> it) {
            Intrinsics3.m34267g(it, "it");
            if (OpenedTabsFragment.this.recyclerAssistant != null) {
                RecyclerAssistant recyclerAssistant = OpenedTabsFragment.this.recyclerAssistant;
                if (recyclerAssistant != null) {
                    recyclerAssistant.m8658a();
                    return;
                }
                return;
            }
            OpenedTabsFragment openedTabsFragment = OpenedTabsFragment.this;
            RecyclerView recyclerView = this.f31833i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            openedTabsFragment.recyclerAssistant = openedTabsFragment.m28126L(recyclerView, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<List<? extends Tab>> optionalHolder) {
            m28139a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.w$d */
    /* JADX INFO: compiled from: OpenedTabsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f31834a;

        public d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f31834a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f31834a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f31834a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: f2.w$e */
    /* JADX INFO: compiled from: OpenedTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<List<Tab>> f31835e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OpenedTabsFragment f31836i;

        /* JADX INFO: renamed from: f2.w$e$a */
        /* JADX INFO: compiled from: OpenedTabsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<List<Tab>> f31837e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OpenedTabsFragment f31838i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<List<Tab>> optionalHolder, OpenedTabsFragment openedTabsFragment) {
                super(1);
                this.f31837e = optionalHolder;
                this.f31838i = openedTabsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                String host;
                Intrinsics3.m34267g(entities, "$this$entities");
                List<Tab> listM1363a = this.f31837e.m1363a();
                if (listM1363a == null) {
                    return;
                }
                if (listM1363a.isEmpty()) {
                    this.f31838i.m28123I().m23560Y();
                    return;
                }
                OpenedTabsFragment openedTabsFragment = this.f31838i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM1363a, 10));
                for (Tab tab : listM1363a) {
                    String sessionId = tab.getSessionId();
                    String title = tab.getTitle();
                    if ((title == null || (host = (String) StringExtensions3.m39841e(title)) == null) && (host = Uri.parse(tab.getUrl()).getHost()) == null) {
                        host = tab.getUrl();
                    }
                    arrayList.add(new b(openedTabsFragment, sessionId, host, tab.getUrl(), tab.getIcon()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: f2.w$e$b */
        /* JADX INFO: compiled from: OpenedTabsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f31839e = new b();

            /* JADX INFO: renamed from: f2.w$e$b$a */
            /* JADX INFO: compiled from: OpenedTabsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f31840e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m28142a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m28142a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m28141a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f31840e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m28141a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(OptionalHolder<List<Tab>> optionalHolder, OpenedTabsFragment openedTabsFragment) {
            super(1);
            this.f31835e = optionalHolder;
            this.f31836i = openedTabsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m28140a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f31835e, this.f31836i));
            linearRecycler.m8718q(b.f31839e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m28140a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.w$f */
    /* JADX INFO: compiled from: OpenedTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: f2.w$f$a */
        /* JADX INFO: compiled from: OpenedTabsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OpenedTabsFragment f31842e;

            /* JADX INFO: renamed from: f2.w$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OpenedTabsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11583a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OpenedTabsFragment f31843e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11583a(OpenedTabsFragment openedTabsFragment) {
                    super(1);
                    this.f31843e = openedTabsFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m28146c(OpenedTabsFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m28123I().m23560Y();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28147b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29542Xs);
                    final OpenedTabsFragment openedTabsFragment = this.f31843e;
                    negative.m1757e(new DialogInterface.b() { // from class: f2.y
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            OpenedTabsFragment.f.a.C11583a.m28146c(openedTabsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28147b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OpenedTabsFragment openedTabsFragment) {
                super(1);
                this.f31842e = openedTabsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m28144a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11583a(this.f31842e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28144a(buttons3);
                return Unit.f31232a;
            }
        }

        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m28143a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29626Zs);
            defaultDialog.m1281o().m1315g(C7996l.f29584Ys);
            defaultDialog.m1296A(new a(OpenedTabsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28143a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.w$g */
    /* JADX INFO: compiled from: OpenedTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f31845i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(1);
            this.f31845i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m28148a(View it) {
            Intrinsics3.m34267g(it, "it");
            OpenedTabsFragment.this.m28123I().m23593o1(this.f31845i);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m28148a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.w$h */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f31846e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f31846e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f31846e, false);
        }
    }

    /* JADX INFO: renamed from: f2.w$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f31847e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Fragment fragment) {
            super(0);
            this.f31847e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f31847e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: f2.w$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f31848e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f31849i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f31848e = interfaceC10177a;
            this.f31849i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f31848e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f31849i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final BrowserViewModel m28123I() {
        return (BrowserViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: J */
    public static final void m28124J(OpenedTabsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28123I().m23541M0();
    }

    /* JADX INFO: renamed from: K */
    public static final void m28125K(OpenedTabsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34264d(view);
        this$0.m28128M(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final RecyclerAssistant m28126L(RecyclerView recyclerView, OptionalHolder<List<Tab>> tabsConfigurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new e(tabsConfigurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: H */
    public final void m28127H() {
        Snackbar snackbar;
        SnackbarWrapper snackbarWrapper = this.tabClosedSnack;
        View view = (snackbarWrapper == null || (snackbar = snackbarWrapper.getSnackbar()) == null) ? null : snackbar.getView();
        if (view != null) {
            view.setVisibility(8);
        }
        SnackbarWrapper snackbarWrapper2 = this.tabClosedSnack;
        if (snackbarWrapper2 != null) {
            snackbarWrapper2.m15549a();
        }
        this.tabClosedSnack = null;
    }

    /* JADX INFO: renamed from: M */
    public final void m28128M(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1301a(activity, "Close all tabs dialog", DialogThemeStrategy.FollowParent, sourceView, new f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final void m28129N(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        View view = getView();
        if (view == null) {
            return;
        }
        Button button = (Button) view.findViewById(C7990f.f27928h2);
        SnackbarWrapper snackbarWrapper = this.tabClosedSnack;
        if (snackbarWrapper != null) {
            snackbarWrapper.m15549a();
        }
        Snack snack = new Snack(view);
        Intrinsics3.m34264d(button);
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) ((Snack) SnackMessageBuilder.a.m14392a((SnackMessageBuilder) ((Snack) snack.m14352f(button)).m14362r(C7996l.f30159mA), true, null, 2, null)).m14378D(C7996l.f30202nA, new g(sessionId)).m14356k(Level.TRACE_INT)).m14355j();
        this.tabClosedSnack = defaultSnackbarWrapperM14355j;
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28380m1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        m28127H();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        SnackbarWrapper snackbarWrapper;
        super.onHiddenChanged(hidden);
        if (!hidden || (snackbarWrapper = this.tabClosedSnack) == null) {
            return;
        }
        snackbarWrapper.m15549a();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ImageView) view.findViewById(C7990f.f27660J0)).setOnClickListener(new View.OnClickListener() { // from class: f2.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OpenedTabsFragment.m28124J(this.f31810e, view2);
            }
        });
        ((Button) view.findViewById(C7990f.f27928h2)).setOnClickListener(new View.OnClickListener() { // from class: f2.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OpenedTabsFragment.m28125K(this.f31811e, view2);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<List<Tab>>> realTimeLiveDataM23584k0 = m28123I().m23584k0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23584k0.observe(viewLifecycleOwner, new d(new c(recyclerView)));
        m28123I().m23555V0();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        m28123I().m23539K0();
        return true;
    }
}
