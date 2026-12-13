package p329f2;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.core.graphics.Insets;
import androidx.core.text.HtmlCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.classic.Level;
import com.adguard.android.p298ui.view.ConstructIEII;
import com.adguard.android.p298ui.viewmodel.browser.BrowserViewModel;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.Arrays;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p063G2.ConstructIEIIExtensions;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p103K2.BrowserHomeConfiguration;
import p225W4.RequestFocusExtensions;
import p225W4.VisibilityExtensions;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p281b5.DefaultSnackbarWrapper;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p385k3.AndroidVersion;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p495u3.DataHashable;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogThemeStrategy;
import p544z.EventRefererPage;
import p552z7._Ranges;
import p557N4.RecyclerAssistant;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f2.f, reason: use source file name */
/* JADX INFO: compiled from: BrowserHomeFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0002]^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010(\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\u0003J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b-\u0010.J5\u00104\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00152\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0002¢\u0006\u0004\b4\u00105J_\u0010@\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u00062\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020&2\u0006\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010DJ'\u0010G\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u0018H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\bI\u0010DJ\u000f\u0010J\u001a\u00020\u000eH\u0002¢\u0006\u0004\bJ\u0010\u0003R$\u0010P\u001a\u0010\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006_"}, m34209d2 = {"Lf2/f;", "Lf2/l;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lz/e;", "D", "()Lz/e;", "", "v", "()Z", "", "url", "J", "(Ljava/lang/String;)V", "input", "h0", "K", "O", "Lf2/l$a;", "cancelSearchStrategy", "z", "(Lf2/l$a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "searchRecycler", "Landroid/widget/ImageView;", "tabs", "e0", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/ImageView;)V", "p0", "LK2/a$a;", "configuration", "c0", "(LK2/a$a;Landroid/widget/ImageView;)V", "searchSuggestionsEnabled", "searchSuggestionsDialogWasShown", "LC5/b;", "LK2/a;", "configurationHolder", "d0", "(Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V", "settingsContainer", "Landroid/widget/Space;", "space", "placeholder", "Lcom/google/android/material/progressindicator/LinearProgressIndicator;", "progressBar", "clear", "reload", "back", "forward", "l0", "(Landroid/view/ViewGroup;Landroid/widget/Space;Landroid/view/ViewGroup;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V", "anchorView", "o0", "(Landroid/view/View;)V", "rootView", "sessionId", "q0", "(Landroid/view/View;Landroid/view/View;Ljava/lang/String;)V", "i0", "m0", "LJ5/a;", "Lcom/adguard/android/ui/view/ConstructIEII;", "Lf2/f$a;", "o", "LJ5/a;", "stateBox", "p", "Landroid/view/View;", "createShortcut", "Lb5/a;", "q", "Lb5/a;", "dataClearedSnack", "Landroid/text/TextWatcher;", "r", "Landroid/text/TextWatcher;", "textChangeListener", "s", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowserHomeFragment extends BrowserSearchClearableFragment {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public StateBox<ConstructIEII, a> stateBox;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public View createShortcut;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public DefaultSnackbarWrapper dataClearedSnack;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final TextWatcher textChangeListener = new l();

    /* JADX INFO: renamed from: f2.f$a */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"Lf2/f$a;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "HomeWithoutTabs", "HomeWithTabs", "SearchWithoutSuggestions", "SearchWithSuggestions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a implements DataHashable {
        HomeWithoutTabs,
        HomeWithTabs,
        SearchWithoutSuggestions,
        SearchWithSuggestions;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: f2.f$c */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LK2/a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<OptionalHolder<BrowserHomeConfiguration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f31666i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f31667j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ImageView imageView, RecyclerView recyclerView) {
            super(1);
            this.f31666i = imageView;
            this.f31667j = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m28047a(OptionalHolder<BrowserHomeConfiguration> it) {
            Intrinsics3.m34267g(it, "it");
            BrowserHomeConfiguration browserHomeConfigurationM1363a = it.m1363a();
            if (browserHomeConfigurationM1363a == null) {
                return;
            }
            if (browserHomeConfigurationM1363a instanceof BrowserHomeConfiguration.a) {
                BrowserHomeFragment.this.m28037c0((BrowserHomeConfiguration.a) browserHomeConfigurationM1363a, this.f31666i);
            } else if (browserHomeConfigurationM1363a instanceof BrowserHomeConfiguration.b) {
                BrowserHomeConfiguration.b bVar = (BrowserHomeConfiguration.b) browserHomeConfigurationM1363a;
                BrowserHomeFragment.this.m28038d0(this.f31667j, bVar.getSearchSuggestionsEnabled(), bVar.getEnabledSearchSuggestionsDialogWasShown(), it);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<BrowserHomeConfiguration> optionalHolder) {
            m28047a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.f$d */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructIEII f31668e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserHomeFragment f31669i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstructIEII constructIEII, BrowserHomeFragment browserHomeFragment) {
            super(0);
            this.f31668e = constructIEII;
            this.f31669i = browserHomeFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            Editable text = this.f31668e.getText();
            if (text == null || (string = text.toString()) == null) {
                return;
            }
            ConstructIEII constructIEII = this.f31668e;
            BrowserHomeFragment browserHomeFragment = this.f31669i;
            constructIEII.clearFocus();
            FragmentExtensions.m23997f(browserHomeFragment);
            BrowserViewModel.m23504O0(browserHomeFragment.m28075I(), string, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: f2.f$e */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f31670a;

        public e(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f31670a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f31670a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f31670a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: f2.f$f */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinearProgressIndicator f31671e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f31672i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BrowserHomeFragment f31673j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ViewGroup f31674k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ViewGroup f31675l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Space f31676m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31677n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31678o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31679p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ImageView f31680q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ ImageView f31681r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, BrowserHomeFragment browserHomeFragment, ViewGroup viewGroup, ViewGroup viewGroup2, Space space, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5) {
            super(1);
            this.f31671e = linearProgressIndicator;
            this.f31672i = recyclerView;
            this.f31673j = browserHomeFragment;
            this.f31674k = viewGroup;
            this.f31675l = viewGroup2;
            this.f31676m = space;
            this.f31677n = imageView;
            this.f31678o = imageView2;
            this.f31679p = imageView3;
            this.f31680q = imageView4;
            this.f31681r = imageView5;
        }

        /* JADX INFO: renamed from: a */
        public final void m28048a(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            this.f31671e.hide();
            VisibilityExtensions.m13035b(this.f31672i, false, 1, null);
            View viewM28073G = this.f31673j.getSuggestionPermissionRequestView();
            if (viewM28073G != null) {
                VisibilityExtensions.m13035b(viewM28073G, false, 1, null);
            }
            VisibilityExtensions.m13036c(this.f31674k);
            VisibilityExtensions.m13035b(this.f31675l, false, 1, null);
            VisibilityExtensions.m13036c(this.f31676m);
            this.f31677n.setEnabled(false);
            this.f31678o.setEnabled(false);
            this.f31679p.setEnabled(false);
            this.f31680q.setEnabled(false);
            this.f31681r.setEnabled(false);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m28048a(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.f$g */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinearProgressIndicator f31682e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f31683i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BrowserHomeFragment f31684j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ViewGroup f31685k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ViewGroup f31686l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Space f31687m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31688n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31689o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31690p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ImageView f31691q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ ImageView f31692r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, BrowserHomeFragment browserHomeFragment, ViewGroup viewGroup, ViewGroup viewGroup2, Space space, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5) {
            super(1);
            this.f31682e = linearProgressIndicator;
            this.f31683i = recyclerView;
            this.f31684j = browserHomeFragment;
            this.f31685k = viewGroup;
            this.f31686l = viewGroup2;
            this.f31687m = space;
            this.f31688n = imageView;
            this.f31689o = imageView2;
            this.f31690p = imageView3;
            this.f31691q = imageView4;
            this.f31692r = imageView5;
        }

        /* JADX INFO: renamed from: a */
        public final void m28049a(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            this.f31682e.hide();
            VisibilityExtensions.m13035b(this.f31683i, false, 1, null);
            View viewM28073G = this.f31684j.getSuggestionPermissionRequestView();
            if (viewM28073G != null) {
                VisibilityExtensions.m13035b(viewM28073G, false, 1, null);
            }
            VisibilityExtensions.m13036c(this.f31685k);
            VisibilityExtensions.m13036c(this.f31686l);
            VisibilityExtensions.m13035b(this.f31687m, false, 1, null);
            this.f31688n.setEnabled(true);
            this.f31689o.setEnabled(false);
            this.f31690p.setEnabled(false);
            this.f31691q.setEnabled(false);
            this.f31692r.setEnabled(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m28049a(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.f$h */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LinearProgressIndicator f31694i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f31695j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ViewGroup f31696k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ImageView f31697l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ImageView f31698m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31699n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31700o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31701p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, ViewGroup viewGroup, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5) {
            super(1);
            this.f31694i = linearProgressIndicator;
            this.f31695j = recyclerView;
            this.f31696k = viewGroup;
            this.f31697l = imageView;
            this.f31698m = imageView2;
            this.f31699n = imageView3;
            this.f31700o = imageView4;
            this.f31701p = imageView5;
        }

        /* JADX INFO: renamed from: a */
        public final void m28050a(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            View view = BrowserHomeFragment.this.createShortcut;
            if (view != null) {
                VisibilityExtensions.m13035b(view, false, 1, null);
            }
            this.f31694i.hide();
            VisibilityExtensions.m13036c(this.f31695j);
            VisibilityExtensions.m13035b(this.f31696k, false, 1, null);
            this.f31697l.setEnabled(true);
            this.f31698m.setEnabled(false);
            this.f31699n.setEnabled(false);
            this.f31700o.setEnabled(false);
            this.f31701p.setEnabled(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m28050a(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.f$i */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LinearProgressIndicator f31703i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f31704j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ViewGroup f31705k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ImageView f31706l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ImageView f31707m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31708n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31709o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31710p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, ViewGroup viewGroup, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5) {
            super(1);
            this.f31703i = linearProgressIndicator;
            this.f31704j = recyclerView;
            this.f31705k = viewGroup;
            this.f31706l = imageView;
            this.f31707m = imageView2;
            this.f31708n = imageView3;
            this.f31709o = imageView4;
            this.f31710p = imageView5;
        }

        /* JADX INFO: renamed from: a */
        public final void m28051a(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            View view = BrowserHomeFragment.this.createShortcut;
            if (view != null) {
                VisibilityExtensions.m13035b(view, false, 1, null);
            }
            this.f31703i.hide();
            VisibilityExtensions.m13036c(this.f31704j);
            VisibilityExtensions.m13035b(this.f31705k, false, 1, null);
            this.f31706l.setEnabled(true);
            this.f31707m.setEnabled(false);
            this.f31708n.setEnabled(false);
            this.f31709o.setEnabled(false);
            this.f31710p.setEnabled(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m28051a(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.f$j */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f31711e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserHomeFragment f31712i;

        /* JADX INFO: renamed from: f2.f$j$a */
        /* JADX INFO: compiled from: BrowserHomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final a f31713e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29902gA;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: f2.f$j$b */
        /* JADX INFO: compiled from: BrowserHomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f31714e;

            /* JADX INFO: renamed from: f2.f$j$b$a */
            /* JADX INFO: compiled from: BrowserHomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f31715e;

                /* JADX INFO: renamed from: f2.f$j$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BrowserHomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11576a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11576a f31716e = new C11576a();

                    public C11576a() {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FragmentActivity fragmentActivity) {
                    super(1);
                    this.f31715e = fragmentActivity;
                }

                /* JADX INFO: renamed from: c */
                public static final void m28058c(FragmentActivity activity, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    Navigation2.f32346a.m29046l(activity, C11576a.f31716e);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28059b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29988iA);
                    final FragmentActivity fragmentActivity = this.f31715e;
                    positive.m1757e(new DialogInterface.b() { // from class: f2.h
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            BrowserHomeFragment.j.b.a.m28058c(fragmentActivity, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28059b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.f$j$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BrowserHomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11577b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11577b f31717e = new C11577b();

                public C11577b() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m28061c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m28062b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f29945hA);
                    neutral.m1757e(new DialogInterface.b() { // from class: f2.i
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            BrowserHomeFragment.j.b.C11577b.m28061c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m28062b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FragmentActivity fragmentActivity) {
                super(1);
                this.f31714e = fragmentActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m28056a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f31714e));
                buttons.m1770o(C11577b.f31717e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m28056a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(FragmentActivity fragmentActivity, BrowserHomeFragment browserHomeFragment) {
            super(1);
            this.f31711e = fragmentActivity;
            this.f31712i = browserHomeFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m28053c(BrowserHomeFragment this$0, Dialog it) {
            ConstructEditText editTextView;
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m28075I().m23571d1(null);
            ConstructIEII constructIEIIM28072F = this$0.getSearch();
            if (constructIEIIM28072F == null || (editTextView = constructIEIIM28072F.getEditTextView()) == null) {
                return;
            }
            RequestFocusExtensions.m13010f(editTextView, 0L, 1, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m28054b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30030jA);
            defaultDialog.m1281o().m1317i(a.f31713e);
            defaultDialog.m1296A(new b(this.f31711e));
            final BrowserHomeFragment browserHomeFragment = this.f31712i;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: f2.g
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    BrowserHomeFragment.j.m28053c(browserHomeFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m28054b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.f$k */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f31719i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(1);
            this.f31719i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m28063a(View it) {
            Intrinsics3.m34267g(it, "it");
            BrowserHomeFragment.this.m28075I().m23591n1(this.f31719i);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m28063a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m28032f0(BrowserHomeFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28075I().m23543P0();
    }

    /* JADX INFO: renamed from: g0 */
    public static final void m28033g0(ConstructIEII constructIEII, BrowserHomeFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        constructIEII.clearFocus();
        FragmentExtensions.m23997f(this$0);
        this$0.m28081T();
    }

    /* JADX INFO: renamed from: j0 */
    public static final void m28034j0(BrowserHomeFragment this$0, View view, View view2) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28075I().m23573e1();
        Intrinsics3.m34264d(view);
        VisibilityExtensions.m13035b(view, false, 1, null);
        this$0.m28075I().m23536H0();
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m28035k0(BrowserHomeFragment this$0, View view, View view2) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28075I().m23573e1();
        Intrinsics3.m34264d(view);
        VisibilityExtensions.m13035b(view, false, 1, null);
    }

    /* JADX INFO: renamed from: n0 */
    public static final WindowInsetsCompat m28036n0(View bottomBar, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(bottomBar, "$bottomBar");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        Insets insets2 = windowInsets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        int i10 = insets.bottom;
        bottomBar.setPadding(bottomBar.getPaddingLeft(), bottomBar.getPaddingTop(), bottomBar.getPaddingRight(), i10 > 0 ? _Ranges.m40819c(i10 - insets2.bottom, 0) : 0);
        return windowInsets;
    }

    @Override // p329f2.BrowserSearchClearableFragment, p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: D */
    public EventRefererPage mo9433c() {
        return EventRefererPage.PrivateBrowserScreen;
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: J */
    public void mo27866J(String url) {
        Intrinsics3.m34267g(url, "url");
        BrowserViewModel.m23504O0(m28075I(), url, false, 2, null);
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: K */
    public void mo27868K() {
        m28075I().m23577g1(null);
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: O */
    public void mo27874O() {
        Editable text;
        BrowserViewModel browserViewModelM28075I = m28075I();
        ConstructIEII constructIEIIM28072F = getSearch();
        browserViewModelM28075I.m23585k1(null, (constructIEIIM28072F == null || (text = constructIEIIM28072F.getText()) == null) ? null : text.toString());
    }

    /* JADX INFO: renamed from: c0 */
    public final void m28037c0(BrowserHomeConfiguration.a configuration, ImageView tabs) {
        StateBox<ConstructIEII, a> stateBox;
        ConstructEditText editTextView;
        if (configuration.getShowCreateShortcutsDialog()) {
            View view = this.createShortcut;
            if (view != null) {
                VisibilityExtensions.m13036c(view);
            }
        } else {
            View view2 = this.createShortcut;
            if (view2 != null) {
                VisibilityExtensions.m13035b(view2, false, 1, null);
            }
        }
        if (configuration instanceof BrowserHomeConfiguration.a.C10942a) {
            tabs.setImageResource(m28074H(((BrowserHomeConfiguration.a.C10942a) configuration).getTabsCount()));
            StateBox<ConstructIEII, a> stateBox2 = this.stateBox;
            if (stateBox2 != null) {
                stateBox2.m6853a(a.HomeWithTabs);
            }
        } else if ((configuration instanceof BrowserHomeConfiguration.a.b) && (stateBox = this.stateBox) != null) {
            stateBox.m6853a(a.HomeWithoutTabs);
        }
        if (configuration.getShowDefaultBrowserDialog()) {
            m28045p0();
            return;
        }
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F == null || (editTextView = constructIEIIM28072F.getEditTextView()) == null) {
            return;
        }
        RequestFocusExtensions.m13010f(editTextView, 0L, 1, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m28038d0(RecyclerView searchRecycler, boolean searchSuggestionsEnabled, boolean searchSuggestionsDialogWasShown, OptionalHolder<BrowserHomeConfiguration> configurationHolder) {
        View viewM28073G;
        if (searchSuggestionsEnabled) {
            StateBox<ConstructIEII, a> stateBox = this.stateBox;
            if (stateBox != null) {
                stateBox.m6853a(a.SearchWithSuggestions);
            }
        } else {
            StateBox<ConstructIEII, a> stateBox2 = this.stateBox;
            if (stateBox2 != null) {
                stateBox2.m6853a(a.SearchWithoutSuggestions);
            }
        }
        if (!searchSuggestionsDialogWasShown && (viewM28073G = getSuggestionPermissionRequestView()) != null) {
            VisibilityExtensions.m13036c(viewM28073G);
        }
        RecyclerAssistant recyclerAssistantM28071E = getRecyclerAssistant();
        if (recyclerAssistantM28071E != null) {
            recyclerAssistantM28071E.m8658a();
        } else {
            m28077M(m28079P(searchRecycler, configurationHolder));
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m28039e0(RecyclerView searchRecycler, ImageView tabs) {
        RealTimeLiveData<OptionalHolder<BrowserHomeConfiguration>> realTimeLiveDataM23582j0 = m28075I().m23582j0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23582j0.observe(viewLifecycleOwner, new e(new c(tabs, searchRecycler)));
    }

    /* JADX INFO: renamed from: h0 */
    public void m28040h0(String input) {
        m28075I().m23559X0(null, input);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m28041i0(View view) {
        final View viewFindViewById = view.findViewById(C7990f.f27968k9);
        this.createShortcut = viewFindViewById;
        viewFindViewById.findViewById(C7990f.f27939i2).setOnClickListener(new View.OnClickListener() { // from class: f2.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrowserHomeFragment.m28035k0(this.f31647e, viewFindViewById, view2);
            }
        });
        viewFindViewById.findViewById(C7990f.f27858b).setOnClickListener(new View.OnClickListener() { // from class: f2.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrowserHomeFragment.m28034j0(this.f31655e, viewFindViewById, view2);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public final void m28042l0(ViewGroup settingsContainer, Space space, ViewGroup placeholder, RecyclerView searchRecycler, LinearProgressIndicator progressBar, ImageView clear, ImageView reload, ImageView back, ImageView forward, ImageView tabs) {
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F == null) {
            return;
        }
        this.stateBox = new StateBoxBuilder(constructIEIIM28072F).m6856a(a.HomeWithoutTabs, new f(progressBar, searchRecycler, this, placeholder, settingsContainer, space, clear, reload, back, forward, tabs)).m6856a(a.HomeWithTabs, new g(progressBar, searchRecycler, this, placeholder, settingsContainer, space, clear, reload, back, forward, tabs)).m6856a(a.SearchWithoutSuggestions, new h(progressBar, searchRecycler, placeholder, clear, reload, back, forward, tabs)).m6856a(a.SearchWithSuggestions, new i(progressBar, searchRecycler, placeholder, clear, reload, back, forward, tabs)).m6857b();
    }

    /* JADX INFO: renamed from: m0 */
    public final void m28043m0() {
        View view;
        final View viewFindViewById;
        if (!AndroidVersion.f36465a.m33754k() || (view = getView()) == null || (viewFindViewById = view.findViewById(C7990f.f28081v1)) == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: f2.c
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BrowserHomeFragment.m28036n0(viewFindViewById, view2, windowInsetsCompat);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o0 */
    public final void m28044o0(View anchorView) {
        DefaultSnackbarWrapper defaultSnackbarWrapper = null;
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) SnackMessageBuilder.a.m14393b(SnackMessageBuilder.a.m14392a((SnackMessageBuilder) ((Snack) new Snack(anchorView).m14352f(anchorView)).m14362r(C7996l.f30073kA), true, null, 2, null), C7989e.f27363K0, false, 2, null)).m14355j();
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
            defaultSnackbarWrapper = defaultSnackbarWrapperM14355j;
        }
        this.dataClearedSnack = defaultSnackbarWrapper;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28421s0, container, false);
    }

    @Override // p329f2.BrowserSearchClearableFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F != null) {
            constructIEIIM28072F.m23420r(this.textChangeListener);
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.dataClearedSnack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
        this.dataClearedSnack = null;
        this.stateBox = null;
        this.createShortcut = null;
        super.onDestroyView();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final ConstructIEII constructIEII = (ConstructIEII) view.findViewById(C7990f.f28132z8);
        m28078N(constructIEII);
        if (constructIEII != null) {
            constructIEII.mo23417k(this.textChangeListener);
        }
        if (constructIEII != null) {
            m28069B(constructIEII);
        }
        View viewFindViewById = view.findViewById(C7990f.f28081v1);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C7990f.f28054s7);
        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) view.findViewById(C7990f.f28120y7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27569A8);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C7990f.f27690L8);
        Space space = (Space) view.findViewById(C7990f.f27767S8);
        view.findViewById(C7990f.f28133z9);
        ImageView imageView = (ImageView) viewGroup2.findViewById(C7990f.f27873c2);
        ImageView imageView2 = (ImageView) viewGroup2.findViewById(C7990f.f27982m1);
        ImageView imageView3 = (ImageView) viewGroup2.findViewById(C7990f.f27806W3);
        ImageView imageView4 = (ImageView) viewGroup2.findViewById(C7990f.f27832Y7);
        ImageView imageView5 = (ImageView) viewGroup2.findViewById(C7990f.f28034q9);
        imageView5.setImageResource(m28074H(m28075I().m23592o0()));
        Intrinsics3.m34264d(constructIEII);
        ConstructIEIIExtensions.m3746a(constructIEII, new d(constructIEII, this));
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: f2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrowserHomeFragment.m28032f0(this.f31633e, view2);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrowserHomeFragment.m28033g0(constructIEII, this, view2);
            }
        });
        Intrinsics3.m34264d(viewGroup2);
        Intrinsics3.m34264d(space);
        Intrinsics3.m34264d(viewGroup);
        Intrinsics3.m34264d(recyclerView);
        Intrinsics3.m34264d(linearProgressIndicator);
        Intrinsics3.m34264d(imageView);
        Intrinsics3.m34264d(imageView4);
        Intrinsics3.m34264d(imageView2);
        Intrinsics3.m34264d(imageView3);
        Intrinsics3.m34264d(imageView5);
        m28042l0(viewGroup2, space, viewGroup, recyclerView, linearProgressIndicator, imageView, imageView4, imageView2, imageView3, imageView5);
        m28039e0(recyclerView, imageView5);
        m28080Q(view);
        m28075I().m23551T0();
        m28043m0();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("flag_show_data_cleared_snack")) {
            Intrinsics3.m34264d(viewFindViewById);
            m28044o0(viewFindViewById);
        }
        Bundle arguments2 = getArguments();
        boolean z9 = arguments2 != null ? arguments2.getBoolean("flag_show_tab_closed_snack") : false;
        Bundle arguments3 = getArguments();
        String string = arguments3 != null ? arguments3.getString("extra_closed_tab_session_id") : null;
        if (z9 && string != null) {
            Intrinsics3.m34264d(viewFindViewById);
            m28046q0(view, viewFindViewById, string);
        }
        m28041i0(view);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m28045p0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1301a(activity, "Set browser default", DialogThemeStrategy.FollowParent, null, new j(activity, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q0 */
    public final void m28046q0(View rootView, View anchorView, String sessionId) {
        ((Snack) ((Snack) SnackMessageBuilder.a.m14392a((SnackMessageBuilder) ((Snack) new Snack(rootView).m14352f(anchorView)).m14362r(C7996l.f30159mA), true, null, 2, null)).m14378D(C7996l.f30202nA, new k(sessionId)).m14356k(Level.TRACE_INT)).m14369y();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        m28075I().m23537I0();
        return true;
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: z */
    public void mo27907z(BrowserSearchClearableFragment.a cancelSearchStrategy) {
        Intrinsics3.m34267g(cancelSearchStrategy, "cancelSearchStrategy");
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F != null) {
            m28068A(constructIEIIM28072F, this.textChangeListener);
        }
        m28075I().m23548S(null);
    }

    /* JADX INFO: renamed from: f2.f$l */
    /* JADX INFO: compiled from: BrowserHomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"f2/f$l", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class l implements TextWatcher {
        public l() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            BrowserHomeFragment browserHomeFragment = BrowserHomeFragment.this;
            ConstructIEII constructIEIIM28072F = browserHomeFragment.getSearch();
            FragmentExtensions.m24000i(browserHomeFragment, constructIEIIM28072F != null ? constructIEIIM28072F.getEditTextView() : null);
            String string = s10 != null ? s10.toString() : null;
            if (string == null || string.length() == 0) {
                BrowserHomeFragment.this.m28075I().m23548S(null);
            } else {
                BrowserHomeFragment.this.m28040h0(String.valueOf(s10));
            }
            ConstructIEII constructIEIIM28072F2 = BrowserHomeFragment.this.getSearch();
            if (constructIEIIM28072F2 != null) {
                BrowserHomeFragment.this.m28076L(constructIEIIM28072F2);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
        }
    }
}
