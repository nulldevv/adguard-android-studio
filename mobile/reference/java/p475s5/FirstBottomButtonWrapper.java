package p475s5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8503j;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: s5.b, reason: use source file name */
/* JADX INFO: compiled from: FirstBottomButtonWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u0019\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006%"}, m34209d2 = {"Ls5/b;", "Ls5/a;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Landroid/widget/Button;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "", "text", "Le7/E;", "s", "(Ljava/lang/CharSequence;)V", "Landroid/view/View$OnClickListener;", "listener", "o", "(Landroid/view/View$OnClickListener;)V", "backgroundRes", "n", "(I)V", "minHeight", "q", "minWidth", "r", "enabled", "p", "(Ljava/lang/Boolean;)V", "u", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
@SuppressLint({"ResourceType"})
public final class FirstBottomButtonWrapper extends ButtonWrapper {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s5.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirstBottomButtonWrapper.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Ls5/b$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/widget/Button;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Ls5/b;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lt7/a;)Ls5/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: s5.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirstBottomButtonWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Ls5/b;", "a", "(Landroid/content/res/TypedArray;)Ls5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11680a extends Lambda implements Function1<TypedArray, FirstBottomButtonWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f39792e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, Button> f39793i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Boolean> f39794j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11680a(Context context, Function1<? super Integer, ? extends Button> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f39792e = context;
                this.f39793i = function1;
                this.f39794j = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirstBottomButtonWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new FirstBottomButtonWrapper(useStyledAttributes, this.f39792e, this.f39793i, this.f39794j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FirstBottomButtonWrapper m37972a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends Button> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] FirstBottomButton = C8503j.f33675w2;
            Intrinsics3.m34266f(FirstBottomButton, "FirstBottomButton");
            return (FirstBottomButtonWrapper) ResourceExtensions.m40385d(context, set, FirstBottomButton, defStyleAttr, defStyleRes, new C11680a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FirstBottomButtonWrapper(TypedArray typedArray, Context context, Function1 function1, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC10177a);
    }

    /* JADX INFO: renamed from: n */
    public void m37966n(int backgroundRes) {
        m37954b(backgroundRes);
    }

    /* JADX INFO: renamed from: o */
    public void m37967o(View.OnClickListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        m37955c(listener);
    }

    /* JADX INFO: renamed from: p */
    public void m37968p(Boolean enabled) {
        m37965m(enabled);
    }

    /* JADX INFO: renamed from: q */
    public void m37969q(int minHeight) {
        m37957e(minHeight);
    }

    /* JADX INFO: renamed from: r */
    public void m37970r(int minWidth) {
        m37958f(minWidth);
    }

    /* JADX INFO: renamed from: s */
    public void m37971s(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        m37960h(text);
    }

    public FirstBottomButtonWrapper(TypedArray typedArray, Context context, Function1<? super Integer, ? extends Button> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(context, C8499f.f33238r, typedArray.getString(C8503j.f33378I2), typedArray.getColorStateList(C8503j.f33392K2), TypedArrayExtensions.m24010c(typedArray, C8503j.f33399L2, context, C8495b.f33124f0, 0, 8, null), typedArray.getBoolean(C8503j.f33385J2, false), typedArray.getResourceId(C8503j.f33322A2, 0), typedArray.getResourceId(C8503j.f33329B2, 0), typedArray.getResourceId(C8503j.f33696z2, 0), typedArray.getResourceId(C8503j.f33689y2, 0), TypedArrayExtensions.m24011d(typedArray, C8503j.f33682x2), typedArray.getResourceId(C8503j.f33343D2, 0), typedArray.getResourceId(C8503j.f33336C2, 0), typedArray.getResourceId(C8503j.f33364G2, 0), typedArray.getResourceId(C8503j.f33371H2, 0), typedArray.getResourceId(C8503j.f33357F2, 0), typedArray.getResourceId(C8503j.f33350E2, 0), function1, interfaceC10177a);
    }
}
