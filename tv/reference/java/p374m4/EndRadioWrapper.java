package p374m4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructRadioButton;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p362l2.C6505e;
import p362l2.C6508h;
import p362l2.C6509i;
import p394o4.CompoundButtonWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m4.b, reason: use source file name */
/* JADX INFO: compiled from: EndRadioWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m19802d2 = {"Lm4/b;", "Lo4/f;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructRadioButton;", "Landroid/content/res/TypedArray;", "attrs", "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "drawableIdRes", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;)V", "Landroid/view/View$OnClickListener;", "listener", "Lm6/E;", "o", "(Landroid/view/View$OnClickListener;)V", "B", "()V", "z", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EndRadioWrapper extends CompoundButtonWrapper<ConstructRadioButton> {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m4.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndRadioWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lm4/b$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lm4/b;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lm4/b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: m4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EndRadioWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm4/b;", "a", "(Landroid/content/res/TypedArray;)Lm4/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7834a extends Lambda implements Function1<TypedArray, EndRadioWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, View> f18376e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f18377i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f18378j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7834a(Function1<? super Integer, ? extends View> function1, Context context, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f18376e = function1;
                this.f18377i = context;
                this.f18378j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EndRadioWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new EndRadioWrapper(useStyledAttributes, this.f18376e, ResourceExtensions.m289b(this.f18377i, R.attr.button, C6508h.f17104c, 0), this.f18378j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EndRadioWrapper m21438a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] EndCompoundButtonWrapper = C6509i.f17133D0;
            Intrinsics.m19858e(EndCompoundButtonWrapper, "EndCompoundButtonWrapper");
            return (EndRadioWrapper) ResourceExtensions.m290c(context, set, EndCompoundButtonWrapper, defStyleAttr, defStyleRes, new C7834a(findViewById, context, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EndRadioWrapper(TypedArray typedArray, Function1 function1, int i9, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, function1, i9, interfaceC0107a);
    }

    /* JADX INFO: renamed from: B */
    public final void m21436B() {
        ConstructRadioButton constructRadioButtonM22564i = m22564i();
        if (constructRadioButtonM22564i != null) {
            constructRadioButtonM22564i.performClick();
        }
    }

    @Override // p394o4.CompoundButtonWrapper
    /* JADX INFO: renamed from: o */
    public void mo21437o(View.OnClickListener listener) {
        super.mo21437o(listener);
    }

    public EndRadioWrapper(TypedArray typedArray, Function1<? super Integer, ? extends View> function1, int i9, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(i9, typedArray.getBoolean(C6509i.f17213N0, true), C6505e.f17037d, C6505e.f17039e, typedArray.getString(C6509i.f17189K0), typedArray.getResourceId(C6509i.f17165H0, 0), typedArray.getResourceId(C6509i.f17173I0, 0), typedArray.getResourceId(C6509i.f17157G0, 0), typedArray.getResourceId(C6509i.f17149F0, 0), typedArray.getInt(C6509i.f17205M0, 48), typedArray.getDrawable(C6509i.f17141E0), typedArray.getResourceId(C6509i.f17197L0, 0), typedArray.getDimensionPixelSize(C6509i.f17181J0, 0), function1, interfaceC0107a);
    }
}
