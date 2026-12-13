package p384n4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6509i;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n4.b, reason: use source file name */
/* JADX INFO: compiled from: FirstBottomButtonWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u0019\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006%"}, m19802d2 = {"Ln4/b;", "Ln4/a;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Landroid/widget/Button;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V", "", "text", "Lm6/E;", "s", "(Ljava/lang/CharSequence;)V", "Landroid/view/View$OnClickListener;", "listener", "o", "(Landroid/view/View$OnClickListener;)V", "backgroundRes", "n", "(I)V", "minHeight", "q", "minWidth", "r", "enabled", "p", "(Ljava/lang/Boolean;)V", "u", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
@SuppressLint({"ResourceType"})
public final class FirstBottomButtonWrapper extends ButtonWrapper {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n4.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirstBottomButtonWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Ln4/b$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/widget/Button;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Ln4/b;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Ln4/b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: n4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirstBottomButtonWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Ln4/b;", "a", "(Landroid/content/res/TypedArray;)Ln4/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7837a extends Lambda implements Function1<TypedArray, FirstBottomButtonWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f18764e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, Button> f18765i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f18766j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7837a(Context context, Function1<? super Integer, ? extends Button> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f18764e = context;
                this.f18765i = function1;
                this.f18766j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirstBottomButtonWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new FirstBottomButtonWrapper(useStyledAttributes, this.f18764e, this.f18765i, this.f18766j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FirstBottomButtonWrapper m21862a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends Button> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] FirstBottomButton = C6509i.f17390j2;
            Intrinsics.m19858e(FirstBottomButton, "FirstBottomButton");
            return (FirstBottomButtonWrapper) ResourceExtensions.m290c(context, set, FirstBottomButton, defStyleAttr, defStyleRes, new C7837a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FirstBottomButtonWrapper(TypedArray typedArray, Context context, Function1 function1, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC0107a);
    }

    /* JADX INFO: renamed from: n */
    public void m21856n(int backgroundRes) {
        m21844b(backgroundRes);
    }

    /* JADX INFO: renamed from: o */
    public void m21857o(View.OnClickListener listener) {
        Intrinsics.m19859f(listener, "listener");
        m21845c(listener);
    }

    /* JADX INFO: renamed from: p */
    public void m21858p(Boolean enabled) {
        m21855m(enabled);
    }

    /* JADX INFO: renamed from: q */
    public void m21859q(int minHeight) {
        m21847e(minHeight);
    }

    /* JADX INFO: renamed from: r */
    public void m21860r(int minWidth) {
        m21848f(minWidth);
    }

    /* JADX INFO: renamed from: s */
    public void m21861s(CharSequence text) {
        Intrinsics.m19859f(text, "text");
        m21850h(text);
    }

    public FirstBottomButtonWrapper(TypedArray typedArray, Context context, Function1<? super Integer, ? extends Button> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(context, C6505e.f17052r, typedArray.getString(C6509i.f17486v2), typedArray.getColorStateList(C6509i.f17502x2), TypedArrayExtensions.m12075c(typedArray, C6509i.f17510y2, context, C6502b.f16938T, 0, 8, null), typedArray.getBoolean(C6509i.f17494w2, false), typedArray.getResourceId(C6509i.f17422n2, 0), typedArray.getResourceId(C6509i.f17430o2, 0), typedArray.getResourceId(C6509i.f17414m2, 0), typedArray.getResourceId(C6509i.f17406l2, 0), TypedArrayExtensions.m12076d(typedArray, C6509i.f17398k2), typedArray.getResourceId(C6509i.f17446q2, 0), typedArray.getResourceId(C6509i.f17438p2, 0), typedArray.getResourceId(C6509i.f17470t2, 0), typedArray.getResourceId(C6509i.f17478u2, 0), typedArray.getResourceId(C6509i.f17462s2, 0), typedArray.getResourceId(C6509i.f17454r2, 0), function1, interfaceC0107a);
    }
}
