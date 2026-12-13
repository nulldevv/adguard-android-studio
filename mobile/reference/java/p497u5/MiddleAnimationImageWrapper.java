package p497u5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import p323e7.Unit;
import p363i3.C8499f;
import p363i3.C8503j;
import p442p5.MiddleImage;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u5.n, reason: use source file name */
/* JADX INFO: compiled from: MiddleAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001*B=\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0017¨\u0006+"}, m34209d2 = {"Lu5/n;", "Lu5/d;", "Lp5/i;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "drawableId", "startAnimation", "Le7/E;", "f", "(IZ)V", "visibility", "Q", "(I)V", "K", "Landroid/graphics/drawable/Drawable;", "iconBackground", "L", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "N", "(Ljava/lang/Boolean;)V", "listener", "M", "(Lt7/a;)V", "", "text", "P", "(Ljava/lang/String;)V", "resId", "O", "x", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class MiddleAnimationImageWrapper extends AnimationImageWrapper implements MiddleImage {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u5.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MiddleAnimationImageWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lu5/n$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lu5/n;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lu5/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: u5.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MiddleAnimationImageWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lu5/n;", "a", "(Landroid/content/res/TypedArray;)Lu5/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11701a extends Lambda implements Function1<TypedArray, MiddleAnimationImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f40264e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, AnimationView> f40265i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f40266j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11701a(Context context, Function1<? super Integer, AnimationView> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f40264e = context;
                this.f40265i = function1;
                this.f40266j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MiddleAnimationImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new MiddleAnimationImageWrapper(useStyledAttributes, this.f40264e, this.f40265i, this.f40266j);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final MiddleAnimationImageWrapper m38419a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] MiddleImage = C8503j.f33662u3;
            Intrinsics3.m34266f(MiddleImage, "MiddleImage");
            return (MiddleAnimationImageWrapper) ResourceExtensions.m40385d(context, set, MiddleImage, defStyleAttr, defStyleRes, new C11701a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiddleAnimationImageWrapper(TypedArray attrs, Context context, Function1<? super Integer, AnimationView> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        super(C8499f.f33195F, attrs.getString(C8503j.f33344D3), TypedArrayExtensions.m24011d(attrs, C8503j.f33683x3), TypedArrayExtensions.m24011d(attrs, C8503j.f33676w3), (int) TypedArrayExtensions.m24010c(attrs, C8503j.f33337C3, context, 0, 0, 12, null), attrs.getInt(C8503j.f33351E3, 0), attrs.getResourceId(C8503j.f33323A3, 0), attrs.getResourceId(C8503j.f33697z3, 0), attrs.getResourceId(C8503j.f33330B3, 0), attrs.getResourceId(C8503j.f33690y3, 0), attrs.getBoolean(C8503j.f33669v3, false), findViewById, getParentEnabled);
        Intrinsics3.m34267g(attrs, "attrs");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(findViewById, "findViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
    }

    /* JADX INFO: renamed from: K */
    public void m38412K(int drawableId) {
        m38362t(drawableId);
    }

    /* JADX INFO: renamed from: L */
    public void m38413L(Drawable iconBackground) {
        m38363u(iconBackground);
    }

    /* JADX INFO: renamed from: M */
    public void m38414M(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        m38346B(listener);
    }

    /* JADX INFO: renamed from: N */
    public void m38415N(Boolean enabled) {
        m38347D(enabled);
    }

    /* JADX INFO: renamed from: O */
    public void m38416O(int resId) {
        m38351H(resId);
    }

    /* JADX INFO: renamed from: P */
    public void m38417P(String text) {
        m38352I(text);
    }

    /* JADX INFO: renamed from: Q */
    public void m38418Q(int visibility) {
        m38350G(visibility);
    }

    @Override // p442p5.MiddleImage
    /* JADX INFO: renamed from: f */
    public void mo23413f(int drawableId, boolean startAnimation) {
        m38366x(drawableId, startAnimation);
    }
}
