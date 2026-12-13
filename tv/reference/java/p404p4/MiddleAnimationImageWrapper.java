package p404p4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p362l2.C6505e;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p4.n, reason: use source file name */
/* JADX INFO: compiled from: MiddleAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001'B=\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u00112\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0013¨\u0006("}, m19802d2 = {"Lp4/n;", "Lp4/d;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V", "visibility", "Lm6/E;", "K", "(I)V", "drawableId", "E", "Landroid/graphics/drawable/Drawable;", "iconBackground", "F", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "H", "(Ljava/lang/Boolean;)V", "listener", "G", "(LB6/a;)V", "", "text", "J", "(Ljava/lang/String;)V", "resId", "I", "x", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class MiddleAnimationImageWrapper extends AnimationImageWrapper {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p4.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MiddleAnimationImageWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lp4/n$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lp4/n;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lp4/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: p4.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MiddleAnimationImageWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lp4/n;", "a", "(Landroid/content/res/TypedArray;)Lp4/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7862a extends Lambda implements Function1<TypedArray, MiddleAnimationImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f19485e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, AnimationView> f19486i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19487j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7862a(Context context, Function1<? super Integer, AnimationView> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19485e = context;
                this.f19486i = function1;
                this.f19487j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MiddleAnimationImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new MiddleAnimationImageWrapper(useStyledAttributes, this.f19485e, this.f19486i, this.f19487j);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final MiddleAnimationImageWrapper m23171a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] MiddleImage = C6509i.f17375h3;
            Intrinsics.m19858e(MiddleImage, "MiddleImage");
            return (MiddleAnimationImageWrapper) ResourceExtensions.m290c(context, set, MiddleImage, defStyleAttr, defStyleRes, new C7862a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiddleAnimationImageWrapper(TypedArray attrs, Context context, Function1<? super Integer, AnimationView> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        super(C6505e.f17011G, attrs.getString(C6509i.f17447q3), TypedArrayExtensions.m12076d(attrs, C6509i.f17399k3), TypedArrayExtensions.m12076d(attrs, C6509i.f17391j3), (int) TypedArrayExtensions.m12075c(attrs, C6509i.f17439p3, context, 0, 0, 12, null), attrs.getInt(C6509i.f17455r3, 0), attrs.getResourceId(C6509i.f17423n3, 0), attrs.getResourceId(C6509i.f17415m3, 0), attrs.getResourceId(C6509i.f17431o3, 0), attrs.getResourceId(C6509i.f17407l3, 0), attrs.getBoolean(C6509i.f17383i3, false), findViewById, getParentEnabled);
        Intrinsics.m19859f(attrs, "attrs");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(findViewById, "findViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
    }

    /* JADX INFO: renamed from: E */
    public void m23164E(int drawableId) {
        m23108n(drawableId);
    }

    /* JADX INFO: renamed from: F */
    public void m23165F(Drawable iconBackground) {
        m23109o(iconBackground);
    }

    /* JADX INFO: renamed from: G */
    public void m23166G(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        m23116v(listener);
    }

    /* JADX INFO: renamed from: H */
    public void m23167H(Boolean enabled) {
        m23117x(enabled);
    }

    /* JADX INFO: renamed from: I */
    public void m23168I(int resId) {
        m23097B(resId);
    }

    /* JADX INFO: renamed from: J */
    public void m23169J(String text) {
        m23098C(text);
    }

    /* JADX INFO: renamed from: K */
    public void m23170K(int visibility) {
        m23096A(visibility);
    }
}
