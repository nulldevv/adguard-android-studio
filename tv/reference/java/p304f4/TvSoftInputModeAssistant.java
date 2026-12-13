package p304f4;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ScrollView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p382n2.AndroidVersion;
import p494y4.C7577c;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.e, reason: use source file name */
/* JADX INFO: compiled from: TvSoftInputModeAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0002#&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0019R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00103R\u0014\u00106\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0016\u00109\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010'R\u0016\u0010>\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00105R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010@¨\u0006B"}, m19802d2 = {"Lf4/e;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Landroid/view/View;", "scrollableView", "Lm6/E;", "g", "(Landroid/view/View;)V", "Landroid/app/Activity;", "activity", "root", "r", "(Landroid/app/Activity;Landroid/view/View;)V", "p", "", "newHeight", "l", "(I)V", "", "m", "()Z", "f", "()V", "view", "", TypedValues.Attributes.S_TARGET, "h", "(Landroid/view/View;F)V", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "Ly4/c;", "a", "Ly4/c;", "fragmentHolder", "b", "Landroid/view/View;", "rootView", "Landroid/widget/ScrollView;", "c", "Landroid/widget/ScrollView;", "scrollView", DateTokenConverter.CONVERTER_KEY, "scrollContent", "Landroid/view/Window;", "e", "Landroid/view/Window;", "legacyWindow", "I", "originalSoftInputMode", "Z", "shouldRestoreDecorFitsSystemWindows", "Lf4/e$b;", "Lf4/e$b;", "imeState", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "focusListener", "monitoredFocusView", "pendingAdjust", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View$OnLayoutChangeListener;", "layoutChangeListener", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvSoftInputModeAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C7577c<Fragment> fragmentHolder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ScrollView scrollView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View scrollContent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Window legacyWindow;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int originalSoftInputMode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean shouldRestoreDecorFitsSystemWindows;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public b imeState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ViewTreeObserver.OnGlobalFocusChangeListener focusListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public View monitoredFocusView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean pendingAdjust;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final View.OnLayoutChangeListener layoutChangeListener;

    /* JADX INFO: renamed from: f4.e$b */
    /* JADX INFO: compiled from: TvSoftInputModeAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lf4/e$b;", "", "<init>", "()V", "a", "b", "Lf4/e$b$a;", "Lf4/e$b$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: f4.e$b$a */
        /* JADX INFO: compiled from: TvSoftInputModeAssistant.kt */
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lf4/e$b$a;", "Lf4/e$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f13163a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1187989935;
            }

            public String toString() {
                return "Hidden";
            }
        }

        /* JADX INFO: renamed from: f4.e$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: TvSoftInputModeAssistant.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m19802d2 = {"Lf4/e$b$b;", "Lf4/e$b;", "", "height", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class Visible extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int height;

            public Visible(int i9) {
                super(null);
                this.height = i9;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getHeight() {
                return this.height;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Visible) && this.height == ((Visible) other).height;
            }

            public int hashCode() {
                return Integer.hashCode(this.height);
            }

            public String toString() {
                return "Visible(height=" + this.height + ")";
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: f4.e$c */
    /* JADX INFO: compiled from: TvSoftInputModeAssistant.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m19802d2 = {"f4/e$c", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lm6/E;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f13166i;

        public c(View view) {
            this.f13166i = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v9) {
            Intrinsics.m19859f(v9, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v9) {
            Intrinsics.m19859f(v9, "v");
            TvSoftInputModeAssistant.this.m14833k();
            this.f13166i.removeOnAttachStateChangeListener(this);
        }
    }

    public TvSoftInputModeAssistant(Fragment fragment) {
        Intrinsics.m19859f(fragment, "fragment");
        this.fragmentHolder = new C7577c<>(fragment);
        this.shouldRestoreDecorFitsSystemWindows = !AndroidVersion.f18740a.m21838k();
        this.imeState = b.a.f13163a;
        this.layoutChangeListener = new View.OnLayoutChangeListener() { // from class: f4.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                TvSoftInputModeAssistant.m14824n(this.f13148a, view, i9, i10, i11, i12, i13, i14, i15, i16);
            }
        };
    }

    /* JADX INFO: renamed from: n */
    public static final void m14824n(final TvSoftInputModeAssistant this$0, View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        View view2;
        Intrinsics.m19859f(this$0, "this$0");
        if (i12 - i10 == i16 - i14 || !(this$0.imeState instanceof b.Visible) || this$0.pendingAdjust || (view2 = this$0.scrollContent) == null) {
            return;
        }
        this$0.pendingAdjust = true;
        OneShotPreDrawListener.add(view2, new Runnable() { // from class: f4.d
            @Override // java.lang.Runnable
            public final void run() {
                TvSoftInputModeAssistant.m14825o(this.f13149e);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public static final void m14825o(TvSoftInputModeAssistant this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.pendingAdjust = false;
        this$0.m14828f();
    }

    /* JADX INFO: renamed from: q */
    public static final void m14826q(TvSoftInputModeAssistant this$0, View view, View view2) {
        Intrinsics.m19859f(this$0, "this$0");
        if (view2 == null || !(this$0.imeState instanceof b.Visible)) {
            return;
        }
        if (view != view2) {
            this$0.m14832j();
            this$0.m14831i(view2);
        }
        this$0.m14828f();
    }

    /* JADX INFO: renamed from: s */
    public static final WindowInsetsCompat m14827s(TvSoftInputModeAssistant this$0, View view, WindowInsetsCompat insets) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(view, "<anonymous parameter 0>");
        Intrinsics.m19859f(insets, "insets");
        this$0.m14834l(insets.getInsets(WindowInsetsCompat.Type.ime()).bottom);
        return insets;
    }

    /* JADX INFO: renamed from: f */
    public final void m14828f() {
        View view;
        View viewFindFocus;
        ScrollView scrollView = this.scrollView;
        if (scrollView == null || (view = this.scrollContent) == null) {
            return;
        }
        b bVar = this.imeState;
        b.Visible visible = bVar instanceof b.Visible ? (b.Visible) bVar : null;
        if (visible == null || (viewFindFocus = scrollView.findFocus()) == null) {
            return;
        }
        int height = scrollView.getRootView().getHeight();
        int[] iArr = new int[2];
        viewFindFocus.getLocationInWindow(iArr);
        int i9 = iArr[1];
        if (i9 < 0) {
            return;
        }
        float height2 = (i9 + viewFindFocus.getHeight()) - view.getTranslationY();
        float height3 = visible.getHeight() > 0 ? height - visible.getHeight() : height * 0.55f;
        m14830h(view, height2 > height3 ? height3 - height2 : 0.0f);
    }

    /* JADX INFO: renamed from: g */
    public final void m14829g(View scrollableView) {
        FragmentActivity activity;
        View view;
        View childAt;
        Intrinsics.m19859f(scrollableView, "scrollableView");
        Fragment fragmentM26201a = this.fragmentHolder.m26201a();
        if (fragmentM26201a == null || (activity = fragmentM26201a.getActivity()) == null || (view = fragmentM26201a.getView()) == null) {
            return;
        }
        ScrollView scrollView = scrollableView instanceof ScrollView ? (ScrollView) scrollableView : null;
        if (scrollView == null || (childAt = scrollView.getChildAt(0)) == null) {
            return;
        }
        this.rootView = view;
        this.scrollView = scrollView;
        this.scrollContent = childAt;
        view.addOnAttachStateChangeListener(new c(view));
        if (AndroidVersion.f18740a.m21834g()) {
            m14837r(activity, view);
            m14836p(view);
            return;
        }
        Window window = activity.getWindow();
        this.legacyWindow = window;
        int i9 = window.getAttributes().softInputMode;
        this.originalSoftInputMode = i9;
        window.setSoftInputMode((i9 & (-241)) | 16);
    }

    /* JADX INFO: renamed from: h */
    public final void m14830h(View view, float target) {
        if (view.getTranslationY() == target) {
            return;
        }
        view.animate().cancel();
        view.animate().translationY(target).setDuration(200L).start();
    }

    /* JADX INFO: renamed from: i */
    public final void m14831i(View view) {
        if (view == this.monitoredFocusView) {
            return;
        }
        m14832j();
        this.monitoredFocusView = view;
        view.addOnLayoutChangeListener(this.layoutChangeListener);
    }

    /* JADX INFO: renamed from: j */
    public final void m14832j() {
        View view = this.monitoredFocusView;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.layoutChangeListener);
        }
        this.monitoredFocusView = null;
        this.pendingAdjust = false;
    }

    /* JADX INFO: renamed from: k */
    public final void m14833k() {
        Window window;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener;
        if (!AndroidVersion.f18740a.m21834g()) {
            Window window2 = this.legacyWindow;
            if (window2 != null) {
                WindowManager.LayoutParams attributes = window2.getAttributes();
                attributes.softInputMode = this.originalSoftInputMode;
                window2.setAttributes(attributes);
            }
            this.legacyWindow = null;
            this.rootView = null;
            this.scrollView = null;
            this.scrollContent = null;
            return;
        }
        m14832j();
        View view = this.scrollContent;
        if (view != null) {
            view.animate().cancel();
            view.setTranslationY(0.0f);
        }
        View view2 = this.rootView;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null && viewTreeObserver.isAlive() && (onGlobalFocusChangeListener = this.focusListener) != null) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
        }
        this.focusListener = null;
        View view3 = this.rootView;
        if (view3 != null) {
            ViewCompat.setOnApplyWindowInsetsListener(view3, null);
        }
        if (this.shouldRestoreDecorFitsSystemWindows) {
            View view4 = this.rootView;
            Context context = view4 != null ? view4.getContext() : null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (window = activity.getWindow()) != null) {
                WindowCompat.setDecorFitsSystemWindows(window, true);
            }
        }
        this.rootView = null;
        this.scrollView = null;
        this.scrollContent = null;
    }

    /* JADX INFO: renamed from: l */
    public final void m14834l(int newHeight) {
        View viewFindFocus;
        ScrollView scrollView;
        View viewFindFocus2;
        b bVar = this.imeState;
        boolean z9 = bVar instanceof b.Visible;
        if (newHeight > 0) {
            if (z9) {
                b.Visible visible = bVar instanceof b.Visible ? (b.Visible) bVar : null;
                if (visible != null && visible.getHeight() == newHeight) {
                    return;
                }
            }
            this.imeState = new b.Visible(newHeight);
            if (!z9 && (scrollView = this.scrollView) != null && (viewFindFocus2 = scrollView.findFocus()) != null) {
                m14831i(viewFindFocus2);
            }
            m14828f();
            return;
        }
        if (!z9) {
            if (m14835m()) {
                this.imeState = new b.Visible(0);
                ScrollView scrollView2 = this.scrollView;
                if (scrollView2 != null && (viewFindFocus = scrollView2.findFocus()) != null) {
                    m14831i(viewFindFocus);
                }
                m14828f();
                return;
            }
            return;
        }
        if (!z9 || m14835m()) {
            return;
        }
        this.imeState = b.a.f13163a;
        m14832j();
        View view = this.scrollContent;
        if (view != null) {
            m14830h(view, 0.0f);
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m14835m() {
        View view = this.rootView;
        if (view != null) {
            WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
            Boolean boolValueOf = rootWindowInsets != null ? Boolean.valueOf(rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime())) : null;
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m14836p(View root) {
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: f4.b
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view, View view2) {
                TvSoftInputModeAssistant.m14826q(this.f13147e, view, view2);
            }
        };
        this.focusListener = onGlobalFocusChangeListener;
        root.getViewTreeObserver().addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    /* JADX INFO: renamed from: r */
    public final void m14837r(Activity activity, View root) {
        if (this.shouldRestoreDecorFitsSystemWindows) {
            WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), false);
        }
        ViewCompat.setOnApplyWindowInsetsListener(root, new OnApplyWindowInsetsListener() { // from class: f4.a
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return TvSoftInputModeAssistant.m14827s(this.f13146a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(root);
    }
}
