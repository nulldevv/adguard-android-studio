package p497u5;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import p363i3.C8503j;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u5.m, reason: use source file name */
/* JADX INFO: compiled from: HideableEndAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017BG\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\n\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m34209d2 = {"Lu5/m;", "Lu5/g;", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "endIconHideStrategy", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;ILt7/a;)V", "y", "I", "V", "()I", "setEndIconHideStrategy$common_release", "(I)V", "z", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HideableEndAnimationImageWrapper extends EndAnimationImageWrapper {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int endIconHideStrategy;

    /* JADX INFO: renamed from: u5.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HideableEndAnimationImageWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lu5/m$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lu5/m;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lu5/m;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: u5.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HideableEndAnimationImageWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lu5/m;", "a", "(Landroid/content/res/TypedArray;)Lu5/m;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11700a extends Lambda implements Function1<TypedArray, HideableEndAnimationImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f40260e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, AnimationView> f40261i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f40262j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11700a(Context context, Function1<? super Integer, AnimationView> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f40260e = context;
                this.f40261i = function1;
                this.f40262j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HideableEndAnimationImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new HideableEndAnimationImageWrapper(useStyledAttributes, this.f40260e, this.f40261i, 0, this.f40262j, 8, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HideableEndAnimationImageWrapper m38410a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] HideableEndImage = C8503j.f33553g3;
            Intrinsics3.m34266f(HideableEndImage, "HideableEndImage");
            return (HideableEndAnimationImageWrapper) ResourceExtensions.m40385d(context, set, HideableEndImage, defStyleAttr, defStyleRes, new C11700a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ HideableEndAnimationImageWrapper(TypedArray typedArray, Context context, Function1 function1, int i10, InterfaceC10177a interfaceC10177a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, (i11 & 8) != 0 ? typedArray.getInt(C8503j.f33561h3, 1) : i10, interfaceC10177a);
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final int getEndIconHideStrategy() {
        return this.endIconHideStrategy;
    }

    public HideableEndAnimationImageWrapper(TypedArray typedArray, Context context, Function1<? super Integer, AnimationView> function1, int i10, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(typedArray, context, function1, interfaceC10177a);
        this.endIconHideStrategy = i10;
    }
}
