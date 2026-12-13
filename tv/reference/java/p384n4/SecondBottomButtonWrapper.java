package p384n4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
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

/* JADX INFO: renamed from: n4.c, reason: use source file name */
/* JADX INFO: compiled from: SecondBottomButtonWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001cB=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u0019\u0010\u0019\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m19802d2 = {"Ln4/c;", "Ln4/a;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Landroid/widget/Button;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V", "backgroundRes", "Lm6/E;", "n", "(I)V", "minHeight", "p", "minWidth", "q", "enabled", "o", "(Ljava/lang/Boolean;)V", "u", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
@SuppressLint({"ResourceType"})
public final class SecondBottomButtonWrapper extends ButtonWrapper {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n4.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SecondBottomButtonWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Ln4/c$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/widget/Button;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Ln4/c;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Ln4/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: n4.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SecondBottomButtonWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Ln4/c;", "a", "(Landroid/content/res/TypedArray;)Ln4/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7838a extends Lambda implements Function1<TypedArray, SecondBottomButtonWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f18768e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, Button> f18769i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f18770j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7838a(Context context, Function1<? super Integer, ? extends Button> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f18768e = context;
                this.f18769i = function1;
                this.f18770j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SecondBottomButtonWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new SecondBottomButtonWrapper(useStyledAttributes, this.f18768e, this.f18769i, this.f18770j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SecondBottomButtonWrapper m21868a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends Button> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] SecondBottomButton = C6509i.f17408l4;
            Intrinsics.m19858e(SecondBottomButton, "SecondBottomButton");
            return (SecondBottomButtonWrapper) ResourceExtensions.m290c(context, set, SecondBottomButton, defStyleAttr, defStyleRes, new C7838a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SecondBottomButtonWrapper(TypedArray typedArray, Context context, Function1 function1, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC0107a);
    }

    /* JADX INFO: renamed from: n */
    public void m21864n(int backgroundRes) {
        m21844b(backgroundRes);
    }

    /* JADX INFO: renamed from: o */
    public void m21865o(Boolean enabled) {
        m21855m(enabled);
    }

    /* JADX INFO: renamed from: p */
    public void m21866p(int minHeight) {
        m21847e(minHeight);
    }

    /* JADX INFO: renamed from: q */
    public void m21867q(int minWidth) {
        m21848f(minWidth);
    }

    public SecondBottomButtonWrapper(TypedArray typedArray, Context context, Function1<? super Integer, ? extends Button> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(context, C6505e.f17022R, typedArray.getString(C6509i.f17504x4), typedArray.getColorStateList(C6509i.f17520z4), TypedArrayExtensions.m12075c(typedArray, C6509i.f17113A4, context, C6502b.f16938T, 0, 8, null), typedArray.getBoolean(C6509i.f17512y4, false), typedArray.getResourceId(C6509i.f17440p4, 0), typedArray.getResourceId(C6509i.f17448q4, 0), typedArray.getResourceId(C6509i.f17432o4, 0), typedArray.getResourceId(C6509i.f17424n4, 0), TypedArrayExtensions.m12076d(typedArray, C6509i.f17416m4), typedArray.getResourceId(C6509i.f17464s4, 0), typedArray.getResourceId(C6509i.f17456r4, 0), typedArray.getResourceId(C6509i.f17488v4, 0), typedArray.getResourceId(C6509i.f17496w4, 0), typedArray.getResourceId(C6509i.f17480u4, 0), typedArray.getResourceId(C6509i.f17472t4, 0), function1, interfaceC0107a);
    }
}
