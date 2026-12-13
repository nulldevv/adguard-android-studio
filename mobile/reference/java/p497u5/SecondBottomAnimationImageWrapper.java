package p497u5;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import p363i3.C8499f;
import p363i3.C8503j;
import p442p5.SecondBottomImage;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u5.o, reason: use source file name */
/* JADX INFO: compiled from: SecondBottomAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0016B=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"Lu5/o;", "Lu5/e;", "Lp5/k;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "drawableId", "startAnimation", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(IZ)V", "x", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SecondBottomAnimationImageWrapper extends BottomAnimationImageWrapper implements SecondBottomImage {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u5.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SecondBottomAnimationImageWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lu5/o$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lu5/o;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lu5/o;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: u5.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SecondBottomAnimationImageWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lu5/o;", "a", "(Landroid/content/res/TypedArray;)Lu5/o;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11702a extends Lambda implements Function1<TypedArray, SecondBottomAnimationImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f40268e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, AnimationView> f40269i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f40270j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11702a(Context context, Function1<? super Integer, AnimationView> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f40268e = context;
                this.f40269i = function1;
                this.f40270j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SecondBottomAnimationImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new SecondBottomAnimationImageWrapper(useStyledAttributes, this.f40268e, this.f40269i, this.f40270j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SecondBottomAnimationImageWrapper m38421a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] SecondBottomImage = C8503j.f33422O4;
            Intrinsics3.m34266f(SecondBottomImage, "SecondBottomImage");
            return (SecondBottomAnimationImageWrapper) ResourceExtensions.m40385d(context, set, SecondBottomImage, defStyleAttr, defStyleRes, new C11702a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SecondBottomAnimationImageWrapper(TypedArray typedArray, Context context, Function1 function1, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC10177a);
    }

    @Override // p442p5.SecondBottomImage
    /* JADX INFO: renamed from: i */
    public void mo24285i(@DrawableRes int drawableId, boolean startAnimation) {
        m38369K(drawableId, startAnimation);
    }

    public SecondBottomAnimationImageWrapper(TypedArray typedArray, Context context, Function1<? super Integer, AnimationView> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(C8499f.f33206Q, typedArray.getString(C8503j.f33485X4), TypedArrayExtensions.m24011d(typedArray, C8503j.f33443R4), TypedArrayExtensions.m24011d(typedArray, C8503j.f33436Q4), (int) TypedArrayExtensions.m24010c(typedArray, C8503j.f33478W4, context, 0, 0, 12, null), typedArray.getResourceId(C8503j.f33464U4, 0), typedArray.getResourceId(C8503j.f33457T4, 0), typedArray.getResourceId(C8503j.f33471V4, 0), typedArray.getResourceId(C8503j.f33450S4, 0), typedArray.getBoolean(C8503j.f33429P4, false), function1, interfaceC10177a);
    }
}
