package p486t5;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructHybridCheckBox;
import p323e7.Unit;
import p363i3.C8499f;
import p363i3.C8502i;
import p363i3.C8503j;
import p442p5.CompoundButton;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t5.k, reason: use source file name */
/* JADX INFO: compiled from: HybridCheckBoxWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001!B=\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ-\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00142\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\""}, m34209d2 = {"Lt5/k;", "Lt5/f;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;", "", "Landroid/content/res/TypedArray;", "attrs", "Lkotlin/Function1;", "", "Landroid/view/View;", "findViewById", "drawableIdRes", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILt7/a;)V", "state", "Le7/E;", "B", "(Z)V", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "block", "C", "(Lkotlin/jvm/functions/Function1;)V", "A", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "D", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V", "E", "newListener", "F", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;Lkotlin/jvm/functions/Function1;)V", "z", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HybridCheckBoxWrapper extends CompoundButtonWrapper<ConstructHybridCheckBox> implements CompoundButton {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A */
    public static final ConstructHybridCheckBox.EnumC6925c f39949A = ConstructHybridCheckBox.EnumC6925c.Unchecked;

    /* JADX INFO: renamed from: t5.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HybridCheckBoxWrapper.kt */
    @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lt5/k$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lt5/k;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Lt5/k;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "undefinedState", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "b", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: t5.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HybridCheckBoxWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lt5/k;", "a", "(Landroid/content/res/TypedArray;)Lt5/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11686a extends Lambda implements Function1<TypedArray, HybridCheckBoxWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, View> f39951e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f39952i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f39953j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11686a(Function1<? super Integer, ? extends View> function1, Context context, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f39951e = function1;
                this.f39952i = context;
                this.f39953j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HybridCheckBoxWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new HybridCheckBoxWrapper(useStyledAttributes, this.f39951e, ResourceExtensions.m40384c(this.f39952i, R.attr.button, C8502i.f33308b, 0), this.f39953j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HybridCheckBoxWrapper m38152a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] StartCompoundButtonWrapper = C8503j.f33499Z4;
            Intrinsics3.m34266f(StartCompoundButtonWrapper, "StartCompoundButtonWrapper");
            return (HybridCheckBoxWrapper) ResourceExtensions.m40385d(context, set, StartCompoundButtonWrapper, defStyleAttr, defStyleRes, new C11686a(findViewById, context, getParentEnabled));
        }

        /* JADX INFO: renamed from: b */
        public final ConstructHybridCheckBox.EnumC6925c m38153b() {
            return HybridCheckBoxWrapper.f39949A;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ HybridCheckBoxWrapper(TypedArray typedArray, Function1 function1, int i10, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, function1, i10, interfaceC10177a);
    }

    /* JADX INFO: renamed from: A */
    public ConstructHybridCheckBox.EnumC6925c m38146A() {
        ConstructHybridCheckBox.EnumC6925c state;
        ConstructHybridCheckBox constructHybridCheckBoxM38107i = m38107i();
        return (constructHybridCheckBoxM38107i == null || (state = constructHybridCheckBoxM38107i.getState()) == null) ? f39949A : state;
    }

    /* JADX INFO: renamed from: B */
    public void m38147B(boolean state) {
        ConstructHybridCheckBox constructHybridCheckBoxM38107i = m38107i();
        if (constructHybridCheckBoxM38107i != null) {
            constructHybridCheckBoxM38107i.setIndeterminate(state);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m38148C(Function1<? super ConstructHybridCheckBox.EnumC6925c, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        ConstructHybridCheckBox constructHybridCheckBoxM38107i = m38107i();
        if (constructHybridCheckBoxM38107i != null) {
            constructHybridCheckBoxM38107i.setOnStateChangedListener(block);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m38149D(ConstructHybridCheckBox.EnumC6925c state) {
        Intrinsics3.m34267g(state, "state");
        ConstructHybridCheckBox constructHybridCheckBoxM38107i = m38107i();
        if (constructHybridCheckBoxM38107i != null) {
            constructHybridCheckBoxM38107i.setState(state);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m38150E(ConstructHybridCheckBox.EnumC6925c state) {
        Intrinsics3.m34267g(state, "state");
        ConstructHybridCheckBox constructHybridCheckBoxM38107i = m38107i();
        if (constructHybridCheckBoxM38107i != null) {
            constructHybridCheckBoxM38107i.setStateQuietly(state);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m38151F(ConstructHybridCheckBox.EnumC6925c state, Function1<? super ConstructHybridCheckBox.EnumC6925c, Unit> newListener) {
        Intrinsics3.m34267g(state, "state");
        ConstructHybridCheckBox constructHybridCheckBoxM38107i = m38107i();
        if (constructHybridCheckBoxM38107i != null) {
            constructHybridCheckBoxM38107i.m24182b(state, newListener);
        }
    }

    public HybridCheckBoxWrapper(TypedArray typedArray, Function1<? super Integer, ? extends View> function1, int i10, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(i10, typedArray.getBoolean(C8503j.f33579j5, true), C8499f.f33222d, C8499f.f33224e, typedArray.getString(C8503j.f33555g5), typedArray.getResourceId(C8503j.f33531d5, 0), typedArray.getResourceId(C8503j.f33539e5, 0), typedArray.getResourceId(C8503j.f33523c5, 0), typedArray.getResourceId(C8503j.f33515b5, 0), typedArray.getInt(C8503j.f33571i5, 0), typedArray.getDrawable(C8503j.f33507a5), typedArray.getResourceId(C8503j.f33507a5, 0), typedArray.getDimensionPixelSize(C8503j.f33547f5, 0), function1, interfaceC10177a);
    }
}
