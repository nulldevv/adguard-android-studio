package p486t5;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructRadioButton;
import p363i3.C8499f;
import p363i3.C8502i;
import p363i3.C8503j;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t5.l, reason: use source file name */
/* JADX INFO: compiled from: RadioWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lt5/l;", "Lt5/f;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructRadioButton;", "Landroid/content/res/TypedArray;", "attrs", "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "drawableIdRes", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILt7/a;)V", "Landroid/view/View$OnClickListener;", "listener", "Le7/E;", "n", "(Landroid/view/View$OnClickListener;)V", "z", "()V", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RadioWrapper extends CompoundButtonWrapper<ConstructRadioButton> {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t5.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RadioWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lt5/l$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lt5/l;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lt5/l;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: t5.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RadioWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lt5/l;", "a", "(Landroid/content/res/TypedArray;)Lt5/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11687a extends Lambda implements Function1<TypedArray, RadioWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, View> f39955e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f39956i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f39957j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11687a(Function1<? super Integer, ? extends View> function1, Context context, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f39955e = function1;
                this.f39956i = context;
                this.f39957j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RadioWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new RadioWrapper(useStyledAttributes, this.f39955e, ResourceExtensions.m40384c(this.f39956i, R.attr.button, C8502i.f33309c, 0), this.f39957j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final RadioWrapper m38156a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] StartCompoundButtonWrapper = C8503j.f33499Z4;
            Intrinsics3.m34266f(StartCompoundButtonWrapper, "StartCompoundButtonWrapper");
            return (RadioWrapper) ResourceExtensions.m40385d(context, set, StartCompoundButtonWrapper, defStyleAttr, defStyleRes, new C11687a(findViewById, context, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ RadioWrapper(TypedArray typedArray, Function1 function1, int i10, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, function1, i10, interfaceC10177a);
    }

    @Override // p486t5.CompoundButtonWrapper
    /* JADX INFO: renamed from: n */
    public void mo38110n(View.OnClickListener listener) {
        super.mo38110n(listener);
    }

    /* JADX INFO: renamed from: z */
    public final void m38155z() {
        ConstructRadioButton constructRadioButtonM38107i = m38107i();
        if (constructRadioButtonM38107i != null) {
            constructRadioButtonM38107i.performClick();
        }
    }

    public RadioWrapper(TypedArray typedArray, Function1<? super Integer, ? extends View> function1, int i10, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(i10, typedArray.getBoolean(C8503j.f33579j5, true), C8499f.f33218b, C8499f.f33220c, typedArray.getString(C8503j.f33555g5), typedArray.getResourceId(C8503j.f33531d5, 0), typedArray.getResourceId(C8503j.f33539e5, 0), typedArray.getResourceId(C8503j.f33523c5, 0), typedArray.getResourceId(C8503j.f33515b5, 0), typedArray.getInt(C8503j.f33571i5, 0), typedArray.getDrawable(C8503j.f33507a5), typedArray.getResourceId(C8503j.f33563h5, 0), typedArray.getDimensionPixelSize(C8503j.f33547f5, 0), function1, interfaceC10177a);
    }
}
