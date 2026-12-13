package p343g5;

import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p026C5.C0280c;
import p323e7.Unit;
import p385k3.AndroidVersion;
import p488t7.InterfaceC10177a;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: g5.q, reason: use source file name */
/* JADX INFO: compiled from: SoftInputModeAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00182\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u00020\b*\u00020\u00022\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, m34209d2 = {"Lg5/q;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Landroid/view/View;", "customView", "Le7/E;", "q", "(Landroid/view/View;)V", "k", "()V", "p", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "A", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lkotlin/Function1;", "", "onKeyboardHeightChanged", "y", "(Lkotlin/jvm/functions/Function1;)V", "rootView", "Lkotlin/Function0;", "getBottomEdge", "w", "(Landroid/view/View;Lt7/a;Lkotlin/jvm/functions/Function1;)V", "view", "o", "u", "l", "(Landroid/view/View;)I", "m", "", "n", "(Landroid/view/View;)Z", "mode", "v", "(Landroidx/fragment/app/Fragment;I)V", "LC5/c;", "a", "LC5/c;", "fragmentHolder", "b", "I", "originalSoftInputMode", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", DateTokenConverter.CONVERTER_KEY, "Landroid/view/View;", "listenerRootView", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SoftInputModeAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C0280c<Fragment> fragmentHolder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int originalSoftInputMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View listenerRootView;

    /* JADX INFO: renamed from: g5.q$a */
    /* JADX INFO: compiled from: SoftInputModeAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m34209d2 = {"g5/q$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Le7/E;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f32373i;

        public a(View view) {
            this.f32373i = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            Intrinsics3.m34267g(v10, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            ViewTreeObserver viewTreeObserver;
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
            Intrinsics3.m34267g(v10, "v");
            View view = SoftInputModeAssistant.this.listenerRootView;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && (onGlobalLayoutListener = SoftInputModeAssistant.this.globalLayoutListener) != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            SoftInputModeAssistant.this.globalLayoutListener = null;
            SoftInputModeAssistant.this.listenerRootView = null;
            this.f32373i.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: g5.q$b */
    /* JADX INFO: compiled from: SoftInputModeAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f32375i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(0);
            this.f32375i = view;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(SoftInputModeAssistant.this.m29076m(this.f32375i));
        }
    }

    /* JADX INFO: renamed from: g5.q$c */
    /* JADX INFO: compiled from: SoftInputModeAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "keyboardHeight", "Le7/E;", "b", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f32376e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f32377i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f32378j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f32379k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SoftInputModeAssistant f32380l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view, int i10, boolean z9, View view2, SoftInputModeAssistant softInputModeAssistant) {
            super(1);
            this.f32376e = view;
            this.f32377i = i10;
            this.f32378j = z9;
            this.f32379k = view2;
            this.f32380l = softInputModeAssistant;
        }

        /* JADX INFO: renamed from: c */
        public static final void m29087c(SoftInputModeAssistant this$0, View targetView) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(targetView, "$targetView");
            this$0.m29081u((RecyclerView) targetView);
        }

        /* JADX INFO: renamed from: b */
        public final void m29088b(int i10) {
            View view = this.f32376e;
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10 > 0 ? i10 : this.f32377i);
            if (!this.f32378j || i10 <= 0) {
                return;
            }
            final View view2 = this.f32379k;
            final SoftInputModeAssistant softInputModeAssistant = this.f32380l;
            view2.post(new Runnable() { // from class: g5.r
                @Override // java.lang.Runnable
                public final void run() {
                    SoftInputModeAssistant.c.m29087c(softInputModeAssistant, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m29088b(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g5.q$d */
    /* JADX INFO: compiled from: SoftInputModeAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f32382i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(0);
            this.f32382i = view;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(SoftInputModeAssistant.this.m29076m(this.f32382i));
        }
    }

    /* JADX INFO: renamed from: g5.q$e */
    /* JADX INFO: compiled from: SoftInputModeAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "keyboardHeight", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerView f32383e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f32384i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RecyclerView recyclerView, int i10) {
            super(1);
            this.f32383e = recyclerView;
            this.f32384i = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m29090a(int i10) {
            RecyclerView recyclerView = this.f32383e;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), this.f32384i + i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m29090a(num.intValue());
            return Unit.f31232a;
        }
    }

    public SoftInputModeAssistant(Fragment fragment) {
        Intrinsics3.m34267g(fragment, "fragment");
        this.fragmentHolder = new C0280c<>(fragment);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m29068r(SoftInputModeAssistant softInputModeAssistant, View view, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            view = null;
        }
        softInputModeAssistant.m29080q(view);
    }

    /* JADX INFO: renamed from: s */
    public static final WindowInsetsCompat m29069s(final SoftInputModeAssistant this$0, int i10, boolean z9, final View targetView, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(targetView, "$targetView");
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        int iMax = Math.max(insets.bottom - this$0.m29075l(view), 0);
        if (iMax > 0) {
            i10 = iMax;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
        if (z9 && insets.bottom > 0) {
            targetView.post(new Runnable() { // from class: g5.o
                @Override // java.lang.Runnable
                public final void run() {
                    SoftInputModeAssistant.m29070t(this.f32361e, targetView);
                }
            });
        }
        return windowInsets;
    }

    /* JADX INFO: renamed from: t */
    public static final void m29070t(SoftInputModeAssistant this$0, View targetView) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(targetView, "$targetView");
        this$0.m29081u((RecyclerView) targetView);
    }

    /* JADX INFO: renamed from: x */
    public static final void m29071x(View rootView, Rect visibleFrame, InterfaceC10177a getBottomEdge, Ref2 lastAppliedHeight, Function1 onKeyboardHeightChanged) {
        Intrinsics3.m34267g(rootView, "$rootView");
        Intrinsics3.m34267g(visibleFrame, "$visibleFrame");
        Intrinsics3.m34267g(getBottomEdge, "$getBottomEdge");
        Intrinsics3.m34267g(lastAppliedHeight, "$lastAppliedHeight");
        Intrinsics3.m34267g(onKeyboardHeightChanged, "$onKeyboardHeightChanged");
        rootView.getWindowVisibleDisplayFrame(visibleFrame);
        int iMax = Math.max(((Number) getBottomEdge.invoke()).intValue() - visibleFrame.bottom, 0);
        if (iMax == lastAppliedHeight.f36705e) {
            return;
        }
        lastAppliedHeight.f36705e = iMax;
        onKeyboardHeightChanged.invoke(Integer.valueOf(iMax));
    }

    /* JADX INFO: renamed from: z */
    public static final WindowInsetsCompat m29072z(Function1 onKeyboardHeightChanged, SoftInputModeAssistant this$0, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(onKeyboardHeightChanged, "$onKeyboardHeightChanged");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        onKeyboardHeightChanged.invoke(Integer.valueOf(Math.max(insets.bottom - this$0.m29075l(view), 0)));
        return windowInsets;
    }

    /* JADX INFO: renamed from: A */
    public final void m29073A(RecyclerView recyclerView) {
        View view;
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Fragment fragmentM1369a = this.fragmentHolder.m1369a();
        if (fragmentM1369a == null || (view = fragmentM1369a.getView()) == null || !m29077n(view)) {
            return;
        }
        int paddingBottom = recyclerView.getPaddingBottom();
        recyclerView.setClipToPadding(false);
        m29084y(new e(recyclerView, paddingBottom));
    }

    /* JADX INFO: renamed from: k */
    public final void m29074k() {
        Fragment fragmentM1369a = this.fragmentHolder.m1369a();
        if (fragmentM1369a == null) {
            return;
        }
        m29082v(fragmentM1369a, 36);
    }

    /* JADX INFO: renamed from: l */
    public final int m29075l(View view) {
        return _Ranges.m40819c(view.getRootView().getHeight() - m29076m(view), 0);
    }

    /* JADX INFO: renamed from: m */
    public final int m29076m(View view) {
        int top = 0;
        View view2 = view;
        while (view2 != null && !Intrinsics3.m34262b(view2, view.getRootView())) {
            top += view2.getTop();
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        return top + view.getHeight();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m29077n(View view) {
        return !(view instanceof ScrollView);
    }

    /* JADX INFO: renamed from: o */
    public final void m29078o(View view) {
        view.addOnAttachStateChangeListener(new a(view));
    }

    /* JADX INFO: renamed from: p */
    public final void m29079p() {
        Fragment fragmentM1369a = this.fragmentHolder.m1369a();
        if (fragmentM1369a == null) {
            return;
        }
        m29082v(fragmentM1369a, this.originalSoftInputMode);
    }

    /* JADX INFO: renamed from: q */
    public final void m29080q(View customView) {
        FragmentActivity activity;
        View view;
        Fragment fragmentM1369a = this.fragmentHolder.m1369a();
        if (fragmentM1369a == null || (activity = fragmentM1369a.getActivity()) == null || (view = fragmentM1369a.getView()) == null) {
            return;
        }
        this.originalSoftInputMode = activity.getWindow().getAttributes().softInputMode;
        if (m29077n(view)) {
            final View view2 = customView == null ? view : customView;
            final boolean z9 = view2 instanceof RecyclerView;
            View view3 = z9 ? view : view2;
            final int paddingBottom = view3.getPaddingBottom();
            if (AndroidVersion.f36465a.m33754k()) {
                ViewCompat.setOnApplyWindowInsetsListener(view3, new OnApplyWindowInsetsListener() { // from class: g5.n
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view4, WindowInsetsCompat windowInsetsCompat) {
                        return SoftInputModeAssistant.m29069s(this.f32357a, paddingBottom, z9, view2, view4, windowInsetsCompat);
                    }
                });
            } else {
                m29083w(view, new b(view), new c(view3, paddingBottom, z9, view2, this));
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m29081u(RecyclerView recyclerView) {
        Layout layout;
        View viewFindFocus = recyclerView.findFocus();
        EditText editText = viewFindFocus instanceof EditText ? (EditText) viewFindFocus : null;
        if (editText == null || (layout = editText.getLayout()) == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(editText.getSelectionEnd());
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        if (num != null) {
            int lineForOffset = layout.getLineForOffset(num.intValue());
            int lineTop = layout.getLineTop(lineForOffset);
            int lineBottom = layout.getLineBottom(lineForOffset);
            if (lineForOffset >= layout.getLineCount() - 1) {
                lineBottom = editText.getHeight();
            }
            editText.requestRectangleOnScreen(new Rect(0, lineTop, editText.getWidth(), lineBottom + editText.getCompoundPaddingBottom()));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m29082v(Fragment fragment, int i10) {
        Window window;
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(i10);
    }

    /* JADX INFO: renamed from: w */
    public final void m29083w(final View rootView, final InterfaceC10177a<Integer> getBottomEdge, final Function1<? super Integer, Unit> onKeyboardHeightChanged) {
        final Rect rect = new Rect();
        final Ref2 ref2 = new Ref2();
        ref2.f36705e = -1;
        m29078o(rootView);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: g5.p
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SoftInputModeAssistant.m29071x(rootView, rect, getBottomEdge, ref2, onKeyboardHeightChanged);
            }
        };
        this.globalLayoutListener = onGlobalLayoutListener;
        this.listenerRootView = rootView;
        rootView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* JADX INFO: renamed from: y */
    public final void m29084y(final Function1<? super Integer, Unit> onKeyboardHeightChanged) {
        View view;
        Intrinsics3.m34267g(onKeyboardHeightChanged, "onKeyboardHeightChanged");
        Fragment fragmentM1369a = this.fragmentHolder.m1369a();
        if (fragmentM1369a == null || (view = fragmentM1369a.getView()) == null || !m29077n(view)) {
            return;
        }
        if (AndroidVersion.f36465a.m33754k()) {
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: g5.m
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return SoftInputModeAssistant.m29072z(onKeyboardHeightChanged, this, view2, windowInsetsCompat);
                }
            });
        } else {
            m29083w(view, new d(view), onKeyboardHeightChanged);
        }
    }
}
