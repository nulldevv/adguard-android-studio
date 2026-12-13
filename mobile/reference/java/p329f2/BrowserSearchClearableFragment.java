package p329f2;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.view.ConstructIEII;
import com.adguard.android.p298ui.viewmodel.browser.BrowserViewModel;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p103K2.SearchConfiguration;
import p139N8.StringsJVM;
import p225W4.VisibilityExtensions;
import p255Z4.NavigationTelemetryTrackingFragment;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Unit;
import p334f7.Iterables2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p544z.EventName2;
import p544z.EventRefererPage;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: f2.l, reason: use source file name */
/* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b&\u0018\u00002\u00020\u0001:\u0005FGHIJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H$¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0007H$¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH$¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u001e\u0010\u0003J\u0013\u0010 \u001a\u00020\u001f*\u00020\u001fH\u0004¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\u0007*\u00020\"H\u0004¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u0007*\u00020\"H\u0004¢\u0006\u0004\b%\u0010$J\u001b\u0010(\u001a\u00020\u0007*\u00020\"2\u0006\u0010'\u001a\u00020&H\u0004¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020\u0007*\u00020*H\u0002¢\u0006\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R$\u00108\u001a\u0004\u0018\u00010\"8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010$R$\u0010?\u001a\u0004\u0018\u00010\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010E\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010\u0016¨\u0006K"}, m34209d2 = {"Lf2/l;", "LZ4/m;", "<init>", "()V", "Lz/e;", "D", "()Lz/e;", "Le7/E;", "onDestroyView", "", "url", "J", "(Ljava/lang/String;)V", "K", "O", "Lf2/l$a;", "strategy", "z", "(Lf2/l$a;)V", "Landroid/view/View;", "view", "Q", "(Landroid/view/View;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "configurationHolder", "LN4/Q;", "P", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "T", "", "H", "(I)I", "Lcom/adguard/android/ui/view/ConstructIEII;", "B", "(Lcom/adguard/android/ui/view/ConstructIEII;)V", "L", "Landroid/text/TextWatcher;", "textChangeListener", "A", "(Lcom/adguard/android/ui/view/ConstructIEII;Landroid/text/TextWatcher;)V", "Landroid/widget/TextView;", "C", "(Landroid/widget/TextView;)V", "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "k", "Le7/g;", "I", "()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "vm", "l", "Lcom/adguard/android/ui/view/ConstructIEII;", "F", "()Lcom/adguard/android/ui/view/ConstructIEII;", "N", "search", "m", "LN4/Q;", "E", "()LN4/Q;", "M", "(LN4/Q;)V", "recyclerAssistant", "n", "Landroid/view/View;", "G", "()Landroid/view/View;", "setSuggestionPermissionRequestView", "suggestionPermissionRequestView", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BrowserSearchClearableFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(BrowserViewModel.class), new l(this), new m(null, this), new k(null));

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ConstructIEII search;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public View suggestionPermissionRequestView;

    /* JADX INFO: renamed from: f2.l$a */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lf2/l$a;", "", "<init>", "(Ljava/lang/String;I)V", "Immediately", "EmptySearch", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        Immediately,
        EmptySearch;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: f2.l$b */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lf2/l$b;", "LN4/S;", "Lf2/l;", "", "text", "<init>", "(Lf2/l;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends AbstractC1350S<b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String text;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ BrowserSearchClearableFragment f31747h;

        /* JADX INFO: renamed from: f2.l$b$a */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31748e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BrowserSearchClearableFragment f31749i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, BrowserSearchClearableFragment browserSearchClearableFragment) {
                super(3);
                this.f31748e = str;
                this.f31749i = browserSearchClearableFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m28084c(BrowserSearchClearableFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.mo27907z(a.Immediately);
            }

            /* JADX INFO: renamed from: b */
            public final void m28085b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f31748e);
                }
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27917g2);
                if (imageView != null) {
                    final BrowserSearchClearableFragment browserSearchClearableFragment = this.f31749i;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.m
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            BrowserSearchClearableFragment.b.a.m28084c(browserSearchClearableFragment, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m28085b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$b;", "Lf2/l;", "it", "", "a", "(Lf2/l$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11578b extends Lambda implements Function1<b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final C11578b f31750e = new C11578b();

            public C11578b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: f2.l$b$c */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$b;", "Lf2/l;", "it", "", "a", "(Lf2/l$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31751e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f31751e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f31751e, it.getText()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BrowserSearchClearableFragment browserSearchClearableFragment, String text) {
            super(C7991g.f28268V3, new a(text, browserSearchClearableFragment), null, C11578b.f31750e, new c(text), false, 36, null);
            Intrinsics3.m34267g(text, "text");
            this.f31747h = browserSearchClearableFragment;
            this.text = text;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: renamed from: f2.l$c */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lf2/l$c;", "LN4/v;", "Lf2/l;", "Landroid/graphics/drawable/Drawable;", "icon", "", "url", "<init>", "(Lf2/l;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "g", "Landroid/graphics/drawable/Drawable;", IntegerTokenConverter.CONVERTER_KEY, "()Landroid/graphics/drawable/Drawable;", "h", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class c extends C1384v<c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Drawable icon;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserSearchClearableFragment f31754i;

        /* JADX INFO: renamed from: f2.l$c$a */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31755e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Drawable f31756i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ BrowserSearchClearableFragment f31757j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Drawable drawable, BrowserSearchClearableFragment browserSearchClearableFragment) {
                super(3);
                this.f31755e = str;
                this.f31756i = drawable;
                this.f31757j = browserSearchClearableFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m28091c(BrowserSearchClearableFragment this$0, String url, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(url, "$url");
                ConstructIEII search = this$0.getSearch();
                if (search != null) {
                    search.clearFocus();
                }
                FragmentExtensions.m23997f(this$0);
                this$0.mo27866J(url);
            }

            /* JADX INFO: renamed from: b */
            public final void m28092b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f31755e);
                view.setMiddleTitleSingleLine(true);
                Drawable drawable = this.f31756i;
                if (drawable == null) {
                    drawable = ContextCompat.getDrawable(view.getContext(), C7989e.f27474i3);
                }
                StartImage.a.m37261b(view, drawable, false, 2, null);
                final BrowserSearchClearableFragment browserSearchClearableFragment = this.f31757j;
                final String str = this.f31755e;
                view.setOnClickListener(new View.OnClickListener() { // from class: f2.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BrowserSearchClearableFragment.c.a.m28091c(browserSearchClearableFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m28092b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.l$c$b */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$c;", "Lf2/l;", "it", "", "a", "(Lf2/l$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f31758e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: f2.l$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$c;", "Lf2/l;", "it", "", "a", "(Lf2/l$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11579c extends Lambda implements Function1<c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Drawable f31759e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f31760i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11579c(Drawable drawable, String str) {
                super(1);
                this.f31759e = drawable;
                this.f31760i = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getIcon(), this.f31759e) && Intrinsics3.m34262b(it.getUrl(), this.f31760i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BrowserSearchClearableFragment browserSearchClearableFragment, Drawable drawable, String url) {
            super(new a(url, drawable, browserSearchClearableFragment), null, b.f31758e, new C11579c(drawable, url), false, 18, null);
            Intrinsics3.m34267g(url, "url");
            this.f31754i = browserSearchClearableFragment;
            this.icon = drawable;
            this.url = url;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Drawable getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: renamed from: f2.l$d */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lf2/l$d;", "LN4/v;", "Lf2/l;", "", "searchQuery", "<init>", "(Lf2/l;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class d extends C1384v<d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String searchQuery;

        /* JADX INFO: renamed from: f2.l$d$a */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31763e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BrowserSearchClearableFragment f31764i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, BrowserSearchClearableFragment browserSearchClearableFragment) {
                super(3);
                this.f31763e = str;
                this.f31764i = browserSearchClearableFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m28097c(String str, BrowserSearchClearableFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                if (str != null) {
                    ConstructIEII search = this$0.getSearch();
                    if (search != null) {
                        search.clearFocus();
                    }
                    FragmentExtensions.m23997f(this$0);
                    this$0.mo27866J(str);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m28098b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f31763e);
                view.setMiddleTitleSingleLine(true);
                StartImage.a.m37260a(view, C7989e.f27325C2, false, 2, null);
                final String str = this.f31763e;
                final BrowserSearchClearableFragment browserSearchClearableFragment = this.f31764i;
                view.setOnClickListener(new View.OnClickListener() { // from class: f2.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BrowserSearchClearableFragment.d.a.m28097c(str, browserSearchClearableFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m28098b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.l$d$b */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$d;", "Lf2/l;", "it", "", "a", "(Lf2/l$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f31765e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: f2.l$d$c */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$d;", "Lf2/l;", "it", "", "a", "(Lf2/l$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31766e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f31766e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getSearchQuery(), this.f31766e));
            }
        }

        public d(String str) {
            super(new a(str, BrowserSearchClearableFragment.this), null, b.f31765e, new c(str), false, 18, null);
            this.searchQuery = str;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getSearchQuery() {
            return this.searchQuery;
        }
    }

    /* JADX INFO: renamed from: f2.l$e */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lf2/l$e;", "LN4/S;", "Lf2/l;", "", "text", "<init>", "(Lf2/l;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class e extends AbstractC1350S<e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String text;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ BrowserSearchClearableFragment f31768h;

        /* JADX INFO: renamed from: f2.l$e$a */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31769e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(3);
                this.f31769e = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m28102a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView == null) {
                    return;
                }
                textView.setText(this.f31769e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m28102a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.l$e$b */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$e;", "Lf2/l;", "it", "", "a", "(Lf2/l$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f31770e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: f2.l$e$c */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lf2/l$e;", "Lf2/l;", "it", "", "a", "(Lf2/l$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f31771e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f31771e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f31771e, it.getText()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(BrowserSearchClearableFragment browserSearchClearableFragment, String text) {
            super(C7991g.f28274W3, new a(text), null, b.f31770e, new c(text), false, 36, null);
            Intrinsics3.m34267g(text, "text");
            this.f31768h = browserSearchClearableFragment;
            this.text = text;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: renamed from: f2.l$f */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f31772e = new f();

        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: f2.l$g */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f31773e = new g();

        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: f2.l$h */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserSearchClearableFragment.this.mo27907z(a.EmptySearch);
        }
    }

    /* JADX INFO: renamed from: f2.l$i */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"f2/l$i", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Le7/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class i extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.setClassName(Button.class.getName());
        }
    }

    /* JADX INFO: renamed from: f2.l$j */
    /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<?> f31775e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserSearchClearableFragment f31776i;

        /* JADX INFO: renamed from: f2.l$j$a */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<?> f31777e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BrowserSearchClearableFragment f31778i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<?> optionalHolder, BrowserSearchClearableFragment browserSearchClearableFragment) {
                super(1);
                this.f31777e = optionalHolder;
                this.f31778i = browserSearchClearableFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                Object objM1363a = this.f31777e.m1363a();
                SearchConfiguration searchConfiguration = objM1363a instanceof SearchConfiguration ? (SearchConfiguration) objM1363a : null;
                if (searchConfiguration == null) {
                    return;
                }
                List<String> listMo7082a = searchConfiguration.mo7082a();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo7082a) {
                    if (!StringsJVM.m8997y((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    BrowserSearchClearableFragment browserSearchClearableFragment = this.f31778i;
                    String string = browserSearchClearableFragment.getString(C7996l.f29859fA, searchConfiguration.getSearchEngineName());
                    Intrinsics3.m34266f(string, "getString(...)");
                    entities.add(new b(browserSearchClearableFragment, string));
                    BrowserSearchClearableFragment browserSearchClearableFragment2 = this.f31778i;
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(browserSearchClearableFragment2.new d((String) it.next()));
                    }
                    entities.addAll(arrayList2);
                }
                if (!searchConfiguration.mo7083b().isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        BrowserSearchClearableFragment browserSearchClearableFragment3 = this.f31778i;
                        String string2 = browserSearchClearableFragment3.getString(C7996l.f29339Sz);
                        Intrinsics3.m34266f(string2, "getString(...)");
                        entities.add(new e(browserSearchClearableFragment3, string2));
                    } else {
                        BrowserSearchClearableFragment browserSearchClearableFragment4 = this.f31778i;
                        String string3 = browserSearchClearableFragment4.getString(C7996l.f29339Sz);
                        Intrinsics3.m34266f(string3, "getString(...)");
                        entities.add(new b(browserSearchClearableFragment4, string3));
                    }
                    List<String> listMo7083b = searchConfiguration.mo7083b();
                    BrowserSearchClearableFragment browserSearchClearableFragment5 = this.f31778i;
                    ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listMo7083b, 10));
                    Iterator<T> it2 = listMo7083b.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new c(browserSearchClearableFragment5, null, (String) it2.next()));
                    }
                    entities.addAll(arrayList3);
                }
            }
        }

        /* JADX INFO: renamed from: f2.l$j$b */
        /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f31779e = new b();

            /* JADX INFO: renamed from: f2.l$j$b$a */
            /* JADX INFO: compiled from: BrowserSearchClearableFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f31780e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m28107a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m28107a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m28106a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f31780e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m28106a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(OptionalHolder<?> optionalHolder, BrowserSearchClearableFragment browserSearchClearableFragment) {
            super(1);
            this.f31775e = optionalHolder;
            this.f31776i = browserSearchClearableFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m28105a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f31775e, this.f31776i));
            linearRecycler.m8718q(b.f31779e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m28105a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.l$k */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f31781e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(0);
            this.f31781e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f31781e, false);
        }
    }

    /* JADX INFO: renamed from: f2.l$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f31782e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Fragment fragment) {
            super(0);
            this.f31782e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f31782e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: f2.l$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f31783e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f31784i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f31783e = interfaceC10177a;
            this.f31784i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f31783e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f31784i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: R */
    public static final void m28064R(BrowserSearchClearableFragment this$0, View view, View view2) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28075I().m7880a(EventName2.BrowserDisableSuggestionsClick, this$0.mo9433c());
        if (view != null) {
            VisibilityExtensions.m13035b(view, false, 1, null);
        }
        this$0.mo27868K();
    }

    /* JADX INFO: renamed from: S */
    public static final void m28065S(BrowserSearchClearableFragment this$0, View view, View view2) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28075I().m7880a(EventName2.BrowserEnableSuggestionsClick, this$0.mo9433c());
        this$0.mo27874O();
        if (view != null) {
            VisibilityExtensions.m13035b(view, false, 1, null);
        }
        this$0.mo27868K();
    }

    /* JADX INFO: renamed from: A */
    public final void m28068A(ConstructIEII constructIEII, TextWatcher textChangeListener) {
        Intrinsics3.m34267g(constructIEII, "<this>");
        Intrinsics3.m34267g(textChangeListener, "textChangeListener");
        constructIEII.m23420r(textChangeListener);
        constructIEII.setText("");
        constructIEII.mo23417k(textChangeListener);
        m28076L(constructIEII);
    }

    /* JADX INFO: renamed from: B */
    public final void m28069B(ConstructIEII constructIEII) {
        Intrinsics3.m34267g(constructIEII, "<this>");
        StartImage.a.m37260a(constructIEII, C7989e.f27325C2, false, 2, null);
        constructIEII.setStartIconClickListener(f.f31772e);
        ImageView imageView = (ImageView) constructIEII.findViewById(C7990f.f27800V8);
        if (imageView != null) {
            imageView.setContentDescription(null);
            imageView.setImportantForAccessibility(2);
        }
        ConstructEditText editTextView = constructIEII.getEditTextView();
        if (editTextView != null) {
            editTextView.setContentDescription(constructIEII.getContext().getString(C7996l.f29382U));
        }
        constructIEII.setMiddleIconVisibility(8);
        constructIEII.setMiddleIconClickListener(g.f31773e);
        m28076L(constructIEII);
        constructIEII.setEndIconClickListener(new h());
    }

    /* JADX INFO: renamed from: C */
    public final void m28070C(TextView textView) {
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setImportantForAccessibility(1);
        textView.setAccessibilityDelegate(new i());
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: D */
    public EventRefererPage mo9433c() {
        return EventRefererPage.PrivateBrowserScreen;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final RecyclerAssistant getRecyclerAssistant() {
        return this.recyclerAssistant;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final ConstructIEII getSearch() {
        return this.search;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final View getSuggestionPermissionRequestView() {
        return this.suggestionPermissionRequestView;
    }

    /* JADX INFO: renamed from: H */
    public final int m28074H(int i10) {
        switch (i10) {
            case 1:
                return C7989e.f27370L2;
            case 2:
                return C7989e.f27375M2;
            case 3:
                return C7989e.f27380N2;
            case 4:
                return C7989e.f27385O2;
            case 5:
                return C7989e.f27389P2;
            case 6:
                return C7989e.f27393Q2;
            case 7:
                return C7989e.f27397R2;
            case 8:
                return C7989e.f27401S2;
            case 9:
                return C7989e.f27405T2;
            default:
                return C7989e.f27409U2;
        }
    }

    /* JADX INFO: renamed from: I */
    public final BrowserViewModel m28075I() {
        return (BrowserViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: J */
    public abstract void mo27866J(String url);

    /* JADX INFO: renamed from: K */
    public abstract void mo27868K();

    /* JADX INFO: renamed from: L */
    public final void m28076L(ConstructIEII constructIEII) {
        Intrinsics3.m34267g(constructIEII, "<this>");
        ConstructEditText editTextView = constructIEII.getEditTextView();
        Editable text = editTextView != null ? editTextView.getText() : null;
        if (text == null || text.length() == 0) {
            EndImage.a.m37253b(constructIEII, null, false, 2, null);
        } else {
            EndImage.a.m37252a(constructIEII, C7989e.f27415W0, false, 2, null);
            constructIEII.setEndImageTalkback(C7996l.f29130O);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m28077M(RecyclerAssistant recyclerAssistant) {
        this.recyclerAssistant = recyclerAssistant;
    }

    /* JADX INFO: renamed from: N */
    public final void m28078N(ConstructIEII constructIEII) {
        this.search = constructIEII;
    }

    /* JADX INFO: renamed from: O */
    public abstract void mo27874O();

    /* JADX INFO: renamed from: P */
    public final RecyclerAssistant m28079P(RecyclerView recyclerView, OptionalHolder<?> configurationHolder) {
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(configurationHolder, "configurationHolder");
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new j(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: Q */
    public final void m28080Q(View view) {
        Intrinsics3.m34267g(view, "view");
        final View viewFindViewById = view.findViewById(C7990f.f27979l9);
        this.suggestionPermissionRequestView = viewFindViewById;
        viewFindViewById.bringToFront();
        viewFindViewById.setImportantForAccessibility(2);
        viewFindViewById.setClickable(false);
        viewFindViewById.setFocusable(false);
        TextView textView = (TextView) viewFindViewById.findViewById(C7990f.f27595D1);
        Intrinsics3.m34264d(textView);
        m28070C(textView);
        textView.setOnClickListener(new View.OnClickListener() { // from class: f2.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrowserSearchClearableFragment.m28064R(this.f31732e, viewFindViewById, view2);
            }
        });
        TextView textView2 = (TextView) viewFindViewById.findViewById(C7990f.f27617F1);
        Intrinsics3.m34264d(textView2);
        m28070C(textView2);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: f2.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrowserSearchClearableFragment.m28065S(this.f31738e, viewFindViewById, view2);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public final void m28081T() {
        m28075I().m23589m1();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.search = null;
        this.recyclerAssistant = null;
        this.suggestionPermissionRequestView = null;
    }

    /* JADX INFO: renamed from: z */
    public abstract void mo27907z(a strategy);
}
