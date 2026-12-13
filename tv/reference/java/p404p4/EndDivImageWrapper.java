package p404p4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p175T3.ApplyConfigExtensions;
import p184U3.ColorStrategy;
import p344j4.EndImage;
import p362l2.C6505e;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: p4.i, reason: use source file name */
/* JADX INFO: compiled from: EndDivImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0001GBi\b\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u00152\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010#J\u0019\u0010)\u001a\u00020\u00152\b\u0010(\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010#J\u0017\u00101\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u0010\u0017J\u0017\u00102\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b2\u0010\u0017J\u0017\u00105\u001a\u00020\u00152\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u001d\u00109\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0010¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u00020\u00152\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0004\b;\u0010<J%\u0010=\u001a\u00020\u00152\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0004\b=\u0010<R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010?R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010?R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010?R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010AR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010E¨\u0006H"}, m19802d2 = {"Lp4/i;", "Lj4/b;", "", "Lp4/g;", "endImageWrapper", "", "divLineMarginTop", "divLineMarginEnd", "divLineMarginBottom", "divLineColor", "Landroid/graphics/drawable/Drawable;", "endWrapperBackground", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Lp4/g;IIIILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;LB6/a;)V", "enabled", "Lm6/E;", "g", "(Z)V", "l", "(Ljava/lang/Boolean;)V", "drawableId", "startAnimation", "e", "(IZ)V", "icon", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "p", "(I)V", "listener", "j", "(LB6/a;)V", "h", "iconBackground", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;)V", "", "text", "r", "(Ljava/lang/String;)V", "resId", "q", "m", "n", "LU3/a;", "colorStrategy", "o", "(LU3/a;)V", "gainFocus", "isEnabled", "b", "(ZZ)V", "c", "(Lkotlin/jvm/functions/Function1;)V", "f", "Lp4/g;", "I", "k", "Landroid/graphics/drawable/Drawable;", "LB6/a;", "Landroid/view/View;", "endDivImageWrapper", "Ljava/lang/Boolean;", "endDivImageCustomEnabled", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EndDivImageWrapper implements EndImage {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final EndAnimationImageWrapper endImageWrapper;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int divLineMarginTop;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int divLineMarginEnd;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int divLineMarginBottom;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int divLineColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Drawable endWrapperBackground;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public View endDivImageWrapper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Boolean endDivImageCustomEnabled;

    /* JADX INFO: renamed from: p4.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndDivImageWrapper.kt */
    @Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lp4/i$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findAnimationViewById", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lp4/i;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lp4/i;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: p4.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EndDivImageWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7857a extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref3<Drawable> f19461e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7857a(Ref3<Drawable> ref3) {
                super(1);
                this.f19461e = ref3;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m23153a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f19461e.f16745e = useStyledAttributes.getDrawable(C6509i.f17302Y1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m23153a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: p4.i$a$b */
        /* JADX INFO: compiled from: EndDivImageWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lp4/i;", "a", "(Landroid/content/res/TypedArray;)Lp4/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<TypedArray, EndDivImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EndAnimationImageWrapper f19462e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f19463i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref3<Drawable> f19464j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<Integer, View> f19465k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19466l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(EndAnimationImageWrapper endAnimationImageWrapper, Context context, Ref3<Drawable> ref3, Function1<? super Integer, ? extends View> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19462e = endAnimationImageWrapper;
                this.f19463i = context;
                this.f19464j = ref3;
                this.f19465k = function1;
                this.f19466l = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EndDivImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new EndDivImageWrapper(this.f19462e, useStyledAttributes.getResourceId(C6509i.f17253S0, 0), useStyledAttributes.getResourceId(C6509i.f17245R0, 0), useStyledAttributes.getResourceId(C6509i.f17237Q0, 0), TypedArrayExtensions.m12073a(useStyledAttributes, C6509i.f17229P0, this.f19463i, 0), this.f19464j.f16745e, this.f19465k, this.f19466l, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EndDivImageWrapper m23152a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findAnimationViewById, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) throws Throwable {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findAnimationViewById, "findAnimationViewById");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            Ref3 ref3 = new Ref3();
            int[] EndWrapper = C6509i.f17294X1;
            Intrinsics.m19858e(EndWrapper, "EndWrapper");
            ResourceExtensions.m290c(context, set, EndWrapper, defStyleAttr, defStyleRes, new C7857a(ref3));
            EndAnimationImageWrapper endAnimationImageWrapperM23134a = EndAnimationImageWrapper.INSTANCE.m23134a(context, set, defStyleAttr, defStyleRes, findAnimationViewById, getParentEnabled);
            int[] EndDivLine = C6509i.f17221O0;
            Intrinsics.m19858e(EndDivLine, "EndDivLine");
            return (EndDivImageWrapper) ResourceExtensions.m290c(context, set, EndDivLine, defStyleAttr, defStyleRes, new b(endAnimationImageWrapperM23134a, context, ref3, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EndDivImageWrapper(EndAnimationImageWrapper endAnimationImageWrapper, int i9, int i10, int i11, int i12, Drawable drawable, Function1 function1, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(endAnimationImageWrapper, i9, i10, i11, i12, drawable, function1, interfaceC0107a);
    }

    /* JADX INFO: renamed from: k */
    public static final void m23137k(InterfaceC0107a listener, View view) {
        Intrinsics.m19859f(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: renamed from: b */
    public final void m23138b(boolean gainFocus, boolean isEnabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23100f(gainFocus, isEnabled);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m23139c(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C6505e.f17038d0));
        if (viewInvoke != null) {
            ApplyConfigExtensions.m6293e(viewInvoke, 0, this.divLineMarginTop, this.divLineMarginEnd, this.divLineMarginBottom, 0, 0, 0, 0, 241, null);
            int i9 = this.divLineColor;
            if (i9 != 0) {
                viewInvoke.setBackgroundColor(i9);
            }
        }
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: d */
    public void mo12177d(Drawable icon, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo12177d(icon, startAnimation);
        }
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: e */
    public void mo12178e(int drawableId, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo12178e(drawableId, startAnimation);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m23140f(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C6505e.f17046l));
        if (viewInvoke != null) {
            Drawable drawable = this.endWrapperBackground;
            if (drawable != null) {
                viewInvoke.setBackground(drawable);
            }
        } else {
            viewInvoke = null;
        }
        this.endDivImageWrapper = viewInvoke;
    }

    /* JADX INFO: renamed from: g */
    public void m23141g(boolean enabled) {
        View view;
        if (this.endDivImageCustomEnabled == null && (view = this.endDivImageWrapper) != null) {
            view.setEnabled(enabled);
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23111q(enabled);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m23142h(int drawableId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23124F(drawableId);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m23143i(Drawable iconBackground) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23125G(iconBackground);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m23144j(final InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        View view = this.endDivImageWrapper;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: p4.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EndDivImageWrapper.m23137k(listener, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public void m23145l(Boolean enabled) {
        this.endDivImageCustomEnabled = enabled;
        View view = this.endDivImageWrapper;
        if (view != null) {
            view.setEnabled(enabled != null ? enabled.booleanValue() : this.getParentEnabled.invoke().booleanValue());
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23127J(enabled);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m23146m(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23128K(enabled);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m23147n(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23129L(enabled);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m23148o(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23130M(colorStrategy);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m23149p(int visibility) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23131N(visibility);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m23150q(int resId) {
        View view = this.endDivImageWrapper;
        if (view != null) {
            view.setContentDescription(view.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: r */
    public void m23151r(String text) {
        View view = this.endDivImageWrapper;
        if (view == null) {
            return;
        }
        view.setContentDescription(text);
    }

    public EndDivImageWrapper(EndAnimationImageWrapper endAnimationImageWrapper, @DimenRes int i9, @DimenRes int i10, @DimenRes int i11, @ColorInt int i12, Drawable drawable, Function1<? super Integer, ? extends View> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
        this.endImageWrapper = endAnimationImageWrapper;
        this.divLineMarginTop = i9;
        this.divLineMarginEnd = i10;
        this.divLineMarginBottom = i11;
        this.divLineColor = i12;
        this.endWrapperBackground = drawable;
        this.getParentEnabled = interfaceC0107a;
        m23139c(function1);
        m23140f(function1);
    }
}
