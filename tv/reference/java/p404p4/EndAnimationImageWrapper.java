package p404p4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p184U3.ColorStrategy;
import p344j4.EndImage;
import p362l2.C6505e;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p4.g, reason: use source file name */
/* JADX INFO: compiled from: EndAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00014B=\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u001bJ\u0017\u0010)\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH\u0016¢\u0006\u0004\b1\u00102¨\u00065"}, m19802d2 = {"Lp4/g;", "Lp4/d;", "Lj4/b;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V", "drawableId", "startAnimation", "Lm6/E;", "e", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "N", "(I)V", "F", "iconBackground", "G", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "J", "(Ljava/lang/Boolean;)V", "", "text", "P", "(Ljava/lang/String;)V", "resId", "O", "K", "(Z)V", "L", "LU3/a;", "colorStrategy", "M", "(LU3/a;)V", "listener", "H", "(LB6/a;)V", "x", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class EndAnimationImageWrapper extends AnimationImageWrapper implements EndImage {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p4.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndAnimationImageWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lp4/g$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lp4/g;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lp4/g;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: p4.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EndAnimationImageWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lp4/g;", "a", "(Landroid/content/res/TypedArray;)Lp4/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7856a extends Lambda implements Function1<TypedArray, EndAnimationImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f19447e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, AnimationView> f19448i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19449j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7856a(Context context, Function1<? super Integer, AnimationView> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19447e = context;
                this.f19448i = function1;
                this.f19449j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EndAnimationImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new EndAnimationImageWrapper(useStyledAttributes, this.f19447e, this.f19448i, this.f19449j);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EndAnimationImageWrapper m23134a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] HideableEndImage = C6509i.f17263T2;
            Intrinsics.m19858e(HideableEndImage, "HideableEndImage");
            return (EndAnimationImageWrapper) ResourceExtensions.m290c(context, set, HideableEndImage, defStyleAttr, defStyleRes, new C7856a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndAnimationImageWrapper(TypedArray attrs, Context context, Function1<? super Integer, AnimationView> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        super(C6505e.f17045k, attrs.getString(C6509i.f17325b1), TypedArrayExtensions.m12076d(attrs, C6509i.f17277V0), TypedArrayExtensions.m12076d(attrs, C6509i.f17269U0), (int) TypedArrayExtensions.m12075c(attrs, C6509i.f17317a1, context, 0, 0, 12, null), attrs.getInt(C6509i.f17333c1, 0), attrs.getResourceId(C6509i.f17301Y0, 0), attrs.getResourceId(C6509i.f17293X0, 0), attrs.getResourceId(C6509i.f17309Z0, 0), attrs.getResourceId(C6509i.f17285W0, 0), attrs.getBoolean(C6509i.f17305Y4, false), findViewById, getParentEnabled);
        Intrinsics.m19859f(attrs, "attrs");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(findViewById, "findViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
    }

    /* JADX INFO: renamed from: I */
    public static final void m23123I(InterfaceC0107a listener, View view) {
        Intrinsics.m19859f(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: renamed from: F */
    public void m23124F(int drawableId) {
        m23108n(drawableId);
    }

    /* JADX INFO: renamed from: G */
    public void m23125G(Drawable iconBackground) {
        m23109o(iconBackground);
    }

    /* JADX INFO: renamed from: H */
    public void m23126H(final InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        AnimationView iconView = getIconView();
        if (iconView != null) {
            iconView.setOnClickListener(new View.OnClickListener() { // from class: p4.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EndAnimationImageWrapper.m23123I(listener, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: J */
    public void m23127J(Boolean enabled) {
        m23117x(enabled);
    }

    /* JADX INFO: renamed from: K */
    public void m23128K(boolean enabled) {
        AnimationView iconView = getIconView();
        if (iconView == null) {
            return;
        }
        iconView.setFocusable(enabled);
    }

    /* JADX INFO: renamed from: L */
    public void m23129L(boolean enabled) {
        AnimationView iconView = getIconView();
        if (iconView == null) {
            return;
        }
        iconView.setFocusableInTouchMode(enabled);
    }

    /* JADX INFO: renamed from: M */
    public void m23130M(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        m23119z(colorStrategy);
    }

    /* JADX INFO: renamed from: N */
    public void m23131N(int visibility) {
        m23096A(visibility);
    }

    /* JADX INFO: renamed from: O */
    public void m23132O(int resId) {
        AnimationView iconView = getIconView();
        if (iconView != null) {
            iconView.setContentDescription(iconView.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: P */
    public void m23133P(String text) {
        AnimationView iconView = getIconView();
        if (iconView == null) {
            return;
        }
        iconView.setContentDescription(text);
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: d */
    public void mo12177d(Drawable icon, boolean startAnimation) {
        m23113s(icon, startAnimation);
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: e */
    public void mo12178e(int drawableId, boolean startAnimation) {
        m23112r(drawableId, startAnimation);
    }
}
