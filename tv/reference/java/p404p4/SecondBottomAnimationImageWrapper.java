package p404p4;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p362l2.C6505e;
import p362l2.C6509i;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p4.o, reason: use source file name */
/* JADX INFO: compiled from: SecondBottomAnimationImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0011B=\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m19802d2 = {"Lp4/o;", "Lp4/e;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;LB6/a;)V", "x", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SecondBottomAnimationImageWrapper extends BottomAnimationImageWrapper {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p4.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SecondBottomAnimationImageWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lp4/o$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lp4/o;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lp4/o;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: p4.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SecondBottomAnimationImageWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lp4/o;", "a", "(Landroid/content/res/TypedArray;)Lp4/o;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7863a extends Lambda implements Function1<TypedArray, SecondBottomAnimationImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f19489e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, AnimationView> f19490i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19491j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7863a(Context context, Function1<? super Integer, AnimationView> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19489e = context;
                this.f19490i = function1;
                this.f19491j = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SecondBottomAnimationImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new SecondBottomAnimationImageWrapper(useStyledAttributes, this.f19489e, this.f19490i, this.f19491j, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SecondBottomAnimationImageWrapper m23173a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] SecondBottomImage = C6509i.f17121B4;
            Intrinsics.m19858e(SecondBottomImage, "SecondBottomImage");
            return (SecondBottomAnimationImageWrapper) ResourceExtensions.m290c(context, set, SecondBottomImage, defStyleAttr, defStyleRes, new C7863a(context, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SecondBottomAnimationImageWrapper(TypedArray typedArray, Context context, Function1 function1, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(typedArray, context, function1, interfaceC0107a);
    }

    public SecondBottomAnimationImageWrapper(TypedArray typedArray, Context context, Function1<? super Integer, AnimationView> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(C6505e.f17023S, typedArray.getString(C6509i.f17193K4), TypedArrayExtensions.m12076d(typedArray, C6509i.f17145E4), TypedArrayExtensions.m12076d(typedArray, C6509i.f17137D4), (int) TypedArrayExtensions.m12075c(typedArray, C6509i.f17185J4, context, 0, 0, 12, null), typedArray.getResourceId(C6509i.f17169H4, 0), typedArray.getResourceId(C6509i.f17161G4, 0), typedArray.getResourceId(C6509i.f17177I4, 0), typedArray.getResourceId(C6509i.f17153F4, 0), typedArray.getBoolean(C6509i.f17129C4, false), function1, interfaceC0107a);
    }
}
