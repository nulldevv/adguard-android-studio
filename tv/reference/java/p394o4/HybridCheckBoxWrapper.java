package p394o4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructHybridCheckBox;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p344j4.Toggleable;
import p362l2.C6505e;
import p362l2.C6508h;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o4.j, reason: use source file name */
/* JADX INFO: compiled from: HybridCheckBoxWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001eB=\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001b¨\u0006\u001f"}, m19802d2 = {"Lo4/j;", "Lo4/f;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;", "", "Landroid/content/res/TypedArray;", "attrs", "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "drawableIdRes", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;)V", "state", "Lm6/E;", "D", "(Z)V", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "block", "E", "(Lkotlin/jvm/functions/Function1;)V", "C", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "F", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V", "G", "z", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HybridCheckBoxWrapper extends CompoundButtonWrapper<ConstructHybridCheckBox> implements Checkable, Toggleable {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A */
    public static final ConstructHybridCheckBox.EnumC4313c f19078A = ConstructHybridCheckBox.EnumC4313c.Unchecked;

    /* JADX INFO: renamed from: o4.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HybridCheckBoxWrapper.kt */
    @Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"Lo4/j$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lo4/j;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lo4/j;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "undefinedState", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "b", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: o4.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HybridCheckBoxWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lo4/j;", "a", "(Landroid/content/res/TypedArray;)Lo4/j;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7843a extends Lambda implements Function1<TypedArray, HybridCheckBoxWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, View> f19080e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f19081i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19082j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7843a(Function1<? super Integer, ? extends View> function1, Context context, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19080e = function1;
                this.f19081i = context;
                this.f19082j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HybridCheckBoxWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new HybridCheckBoxWrapper(useStyledAttributes, this.f19080e, ResourceExtensions.m289b(this.f19081i, R.attr.button, C6508h.f17103b, 0), this.f19082j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HybridCheckBoxWrapper m22609a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] StartCompoundButtonWrapper = C6509i.f17209M4;
            Intrinsics.m19858e(StartCompoundButtonWrapper, "StartCompoundButtonWrapper");
            return (HybridCheckBoxWrapper) ResourceExtensions.m290c(context, set, StartCompoundButtonWrapper, defStyleAttr, defStyleRes, new C7843a(findViewById, context, getParentEnabled));
        }

        /* JADX INFO: renamed from: b */
        public final ConstructHybridCheckBox.EnumC4313c m22610b() {
            return HybridCheckBoxWrapper.f19078A;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ HybridCheckBoxWrapper(TypedArray typedArray, Function1 function1, int i9, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, function1, i9, interfaceC0107a);
    }

    /* JADX INFO: renamed from: C */
    public ConstructHybridCheckBox.EnumC4313c m22604C() {
        ConstructHybridCheckBox.EnumC4313c state;
        ConstructHybridCheckBox constructHybridCheckBoxM22564i = m22564i();
        return (constructHybridCheckBoxM22564i == null || (state = constructHybridCheckBoxM22564i.getState()) == null) ? f19078A : state;
    }

    /* JADX INFO: renamed from: D */
    public void m22605D(boolean state) {
        ConstructHybridCheckBox constructHybridCheckBoxM22564i = m22564i();
        if (constructHybridCheckBoxM22564i != null) {
            constructHybridCheckBoxM22564i.setIndeterminate(state);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m22606E(Function1<? super ConstructHybridCheckBox.EnumC4313c, Unit> block) {
        Intrinsics.m19859f(block, "block");
        ConstructHybridCheckBox constructHybridCheckBoxM22564i = m22564i();
        if (constructHybridCheckBoxM22564i != null) {
            constructHybridCheckBoxM22564i.setOnStateChangedListener(block);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m22607F(ConstructHybridCheckBox.EnumC4313c state) {
        Intrinsics.m19859f(state, "state");
        ConstructHybridCheckBox constructHybridCheckBoxM22564i = m22564i();
        if (constructHybridCheckBoxM22564i != null) {
            constructHybridCheckBoxM22564i.setState(state);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m22608G(ConstructHybridCheckBox.EnumC4313c state) {
        Intrinsics.m19859f(state, "state");
        ConstructHybridCheckBox constructHybridCheckBoxM22564i = m22564i();
        if (constructHybridCheckBoxM22564i != null) {
            constructHybridCheckBoxM22564i.setStateQuietly(state);
        }
    }

    public HybridCheckBoxWrapper(TypedArray typedArray, Function1<? super Integer, ? extends View> function1, int i9, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(i9, typedArray.getBoolean(C6509i.f17289W4, true), C6505e.f17041g, C6505e.f17042h, typedArray.getString(C6509i.f17265T4), typedArray.getResourceId(C6509i.f17241Q4, 0), typedArray.getResourceId(C6509i.f17249R4, 0), typedArray.getResourceId(C6509i.f17233P4, 0), typedArray.getResourceId(C6509i.f17225O4, 0), typedArray.getInt(C6509i.f17281V4, 0), typedArray.getDrawable(C6509i.f17217N4), typedArray.getResourceId(C6509i.f17217N4, 0), typedArray.getDimensionPixelSize(C6509i.f17257S4, 0), function1, interfaceC0107a);
    }
}
