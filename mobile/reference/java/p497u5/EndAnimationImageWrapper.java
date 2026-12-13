package p497u5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import p235X4.ColorStrategy;
import p323e7.Unit;
import p363i3.C8499f;
import p363i3.C8503j;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u5.g, reason: use source file name */
/* JADX INFO: compiled from: EndAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00014B=\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u001bJ\u0017\u0010)\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH\u0016¢\u0006\u0004\b1\u00102¨\u00065"}, m34209d2 = {"Lu5/g;", "Lu5/d;", "Lp5/d;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "drawableId", "startAnimation", "Le7/E;", "j", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "h", "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "setEndIconVisibility", "(I)V", "L", "iconBackground", "M", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "P", "(Ljava/lang/Boolean;)V", "", "text", "U", "(Ljava/lang/String;)V", "resId", "T", "Q", "(Z)V", "R", "LX4/a;", "colorStrategy", "S", "(LX4/a;)V", "listener", "N", "(Lt7/a;)V", "x", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class EndAnimationImageWrapper extends AnimationImageWrapper implements EndImage {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u5.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndAnimationImageWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lu5/g$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lu5/g;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lu5/g;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: u5.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EndAnimationImageWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lu5/g;", "a", "(Landroid/content/res/TypedArray;)Lu5/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11695a extends Lambda implements Function1<TypedArray, EndAnimationImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f40226e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, AnimationView> f40227i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f40228j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11695a(Context context, Function1<? super Integer, AnimationView> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f40226e = context;
                this.f40227i = function1;
                this.f40228j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EndAnimationImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new EndAnimationImageWrapper(useStyledAttributes, this.f40226e, this.f40227i, this.f40228j);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EndAnimationImageWrapper m38383a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] HideableEndImage = C8503j.f33553g3;
            Intrinsics3.m34266f(HideableEndImage, "HideableEndImage");
            return (EndAnimationImageWrapper) ResourceExtensions.m40385d(context, set, HideableEndImage, defStyleAttr, defStyleRes, new C11695a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndAnimationImageWrapper(TypedArray attrs, Context context, Function1<? super Integer, AnimationView> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        super(C8499f.f33230j, attrs.getString(C8503j.f33615o1), TypedArrayExtensions.m24011d(attrs, C8503j.f33567i1), TypedArrayExtensions.m24011d(attrs, C8503j.f33559h1), (int) TypedArrayExtensions.m24010c(attrs, C8503j.f33607n1, context, 0, 0, 12, null), attrs.getInt(C8503j.f33623p1, 0), attrs.getResourceId(C8503j.f33591l1, 0), attrs.getResourceId(C8503j.f33583k1, 0), attrs.getResourceId(C8503j.f33599m1, 0), attrs.getResourceId(C8503j.f33575j1, 0), attrs.getBoolean(C8503j.f33595l5, false), findViewById, getParentEnabled);
        Intrinsics3.m34267g(attrs, "attrs");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(findViewById, "findViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
    }

    /* JADX INFO: renamed from: O */
    public static final void m38373O(InterfaceC10177a listener, View view) {
        Intrinsics3.m34267g(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: renamed from: L */
    public void m38374L(int drawableId) {
        m38362t(drawableId);
    }

    /* JADX INFO: renamed from: M */
    public void m38375M(Drawable iconBackground) {
        m38363u(iconBackground);
    }

    /* JADX INFO: renamed from: N */
    public void m38376N(final InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        AnimationView iconView = getIconView();
        if (iconView != null) {
            iconView.setOnClickListener(new View.OnClickListener() { // from class: u5.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EndAnimationImageWrapper.m38373O(listener, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: P */
    public void m38377P(Boolean enabled) {
        m38347D(enabled);
    }

    /* JADX INFO: renamed from: Q */
    public void m38378Q(boolean enabled) {
        AnimationView iconView = getIconView();
        if (iconView == null) {
            return;
        }
        iconView.setFocusable(enabled);
    }

    /* JADX INFO: renamed from: R */
    public void m38379R(boolean enabled) {
        AnimationView iconView = getIconView();
        if (iconView == null) {
            return;
        }
        iconView.setFocusableInTouchMode(enabled);
    }

    /* JADX INFO: renamed from: S */
    public void m38380S(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        m38349F(colorStrategy);
    }

    /* JADX INFO: renamed from: T */
    public void m38381T(int resId) {
        AnimationView iconView = getIconView();
        if (iconView != null) {
            iconView.setContentDescription(iconView.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: U */
    public void m38382U(String text) {
        AnimationView iconView = getIconView();
        if (iconView == null) {
            return;
        }
        iconView.setContentDescription(text);
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: h */
    public void mo23415h(Drawable icon, boolean startAnimation) {
        m38367y(icon, startAnimation);
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: j */
    public void mo23416j(int drawableId, boolean startAnimation) {
        m38366x(drawableId, startAnimation);
    }

    @Override // p442p5.EndImage
    public void setEndIconVisibility(int visibility) {
        m38350G(visibility);
    }
}
