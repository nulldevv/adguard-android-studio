package p497u5;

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
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import p225W4.ApplyConfigExtensions;
import p235X4.ColorStrategy;
import p323e7.Unit;
import p363i3.C8499f;
import p363i3.C8503j;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: u5.i, reason: use source file name */
/* JADX INFO: compiled from: EndDivImageWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0001GBi\b\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u00142\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u00142\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010&J\u0019\u0010,\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010&J\u0017\u00104\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010\u001aJ\u0017\u00105\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u001aJ\u0017\u00108\u001a\u00020\u00142\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u0010¢\u0006\u0004\b<\u0010=R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010?R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010?R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010?R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010AR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010E¨\u0006H"}, m34209d2 = {"Lu5/i;", "Lp5/d;", "", "Lu5/g;", "endImageWrapper", "", "divLineMarginTop", "divLineMarginEnd", "divLineMarginBottom", "divLineColor", "Landroid/graphics/drawable/Drawable;", "endWrapperBackground", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "<init>", "(Lu5/g;IIIILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "Le7/E;", "c", "(Lkotlin/jvm/functions/Function1;)V", DateTokenConverter.CONVERTER_KEY, "enabled", "e", "(Z)V", "l", "(Ljava/lang/Boolean;)V", "drawableId", "startAnimation", "j", "(IZ)V", "icon", "h", "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "setEndIconVisibility", "(I)V", "listener", IntegerTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "f", "iconBackground", "g", "(Landroid/graphics/drawable/Drawable;)V", "", "text", "q", "(Ljava/lang/String;)V", "resId", "p", "m", "n", "LX4/a;", "colorStrategy", "o", "(LX4/a;)V", "gainFocus", "isEnabled", "b", "(ZZ)V", "Lu5/g;", "I", "k", "Landroid/graphics/drawable/Drawable;", "Lt7/a;", "Landroid/view/View;", "endDivImageWrapper", "Ljava/lang/Boolean;", "endDivImageCustomEnabled", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public final InterfaceC10177a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public View endDivImageWrapper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Boolean endDivImageCustomEnabled;

    /* JADX INFO: renamed from: u5.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndDivImageWrapper.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lu5/i$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "findAnimationViewById", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lu5/i;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lu5/i;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: u5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EndDivImageWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11696a extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Drawable> f40240e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11696a(Ref4<Drawable> ref4) {
                super(1);
                this.f40240e = ref4;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m38401a(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                this.f40240e.f36707e = useStyledAttributes.getDrawable(C8503j.f33592l2);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m38401a(typedArray);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: u5.i$a$b */
        /* JADX INFO: compiled from: EndDivImageWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lu5/i;", "a", "(Landroid/content/res/TypedArray;)Lu5/i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<TypedArray, EndDivImageWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EndAnimationImageWrapper f40241e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f40242i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<Drawable> f40243j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<Integer, View> f40244k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10177a<Boolean> f40245l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(EndAnimationImageWrapper endAnimationImageWrapper, Context context, Ref4<Drawable> ref4, Function1<? super Integer, ? extends View> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f40241e = endAnimationImageWrapper;
                this.f40242i = context;
                this.f40243j = ref4;
                this.f40244k = function1;
                this.f40245l = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EndDivImageWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new EndDivImageWrapper(this.f40241e, useStyledAttributes.getResourceId(C8503j.f33543f1, 0), useStyledAttributes.getResourceId(C8503j.f33535e1, 0), useStyledAttributes.getResourceId(C8503j.f33527d1, 0), TypedArrayExtensions.m24008a(useStyledAttributes, C8503j.f33519c1, this.f40242i, 0), this.f40243j.f36707e, this.f40244k, this.f40245l, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EndDivImageWrapper m38400a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, AnimationView> findAnimationViewById, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) throws Throwable {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(findAnimationViewById, "findAnimationViewById");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            Ref4 ref4 = new Ref4();
            int[] EndWrapper = C8503j.f33584k2;
            Intrinsics3.m34266f(EndWrapper, "EndWrapper");
            ResourceExtensions.m40385d(context, set, EndWrapper, defStyleAttr, defStyleRes, new C11696a(ref4));
            EndAnimationImageWrapper endAnimationImageWrapperM38383a = EndAnimationImageWrapper.INSTANCE.m38383a(context, set, defStyleAttr, defStyleRes, findAnimationViewById, getParentEnabled);
            int[] EndDivLine = C8503j.f33511b1;
            Intrinsics3.m34266f(EndDivLine, "EndDivLine");
            return (EndDivImageWrapper) ResourceExtensions.m40385d(context, set, EndDivLine, defStyleAttr, defStyleRes, new b(endAnimationImageWrapperM38383a, context, ref4, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EndDivImageWrapper(EndAnimationImageWrapper endAnimationImageWrapper, int i10, int i11, int i12, int i13, Drawable drawable, Function1 function1, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(endAnimationImageWrapper, i10, i11, i12, i13, drawable, function1, interfaceC10177a);
    }

    /* JADX INFO: renamed from: c */
    private final void m38386c(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C8499f.f33225e0));
        if (viewInvoke != null) {
            ApplyConfigExtensions.m12976e(viewInvoke, 0, this.divLineMarginTop, this.divLineMarginEnd, this.divLineMarginBottom, 0, 0, 0, 0, 241, null);
            int i10 = this.divLineColor;
            if (i10 != 0) {
                viewInvoke.setBackgroundColor(i10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m38387d(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C8499f.f33231k));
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

    /* JADX INFO: renamed from: k */
    public static final void m38388k(InterfaceC10177a listener, View view) {
        Intrinsics3.m34267g(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: renamed from: b */
    public final void m38389b(boolean gainFocus, boolean isEnabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38354k(gainFocus, isEnabled);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m38390e(boolean enabled) {
        View view;
        if (this.endDivImageCustomEnabled == null && (view = this.endDivImageWrapper) != null) {
            view.setEnabled(enabled);
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38365w(enabled);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m38391f(int drawableId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38374L(drawableId);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m38392g(Drawable iconBackground) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38375M(iconBackground);
        }
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: h */
    public void mo23415h(Drawable icon, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo23415h(icon, startAnimation);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m38393i(final InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        View view = this.endDivImageWrapper;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: u5.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EndDivImageWrapper.m38388k(listener, view2);
                }
            });
        }
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: j */
    public void mo23416j(int drawableId, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo23416j(drawableId, startAnimation);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m38394l(Boolean enabled) {
        this.endDivImageCustomEnabled = enabled;
        View view = this.endDivImageWrapper;
        if (view != null) {
            view.setEnabled(enabled != null ? enabled.booleanValue() : this.getParentEnabled.invoke().booleanValue());
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38377P(enabled);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m38395m(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38378Q(enabled);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m38396n(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38379R(enabled);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m38397o(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38380S(colorStrategy);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m38398p(int resId) {
        View view = this.endDivImageWrapper;
        if (view != null) {
            view.setContentDescription(view.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: q */
    public void m38399q(String text) {
        View view = this.endDivImageWrapper;
        if (view == null) {
            return;
        }
        view.setContentDescription(text);
    }

    @Override // p442p5.EndImage
    public void setEndIconVisibility(int visibility) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.setEndIconVisibility(visibility);
        }
    }

    public EndDivImageWrapper(EndAnimationImageWrapper endAnimationImageWrapper, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, @ColorInt int i13, Drawable drawable, Function1<? super Integer, ? extends View> function1, InterfaceC10177a<Boolean> interfaceC10177a) {
        this.endImageWrapper = endAnimationImageWrapper;
        this.divLineMarginTop = i10;
        this.divLineMarginEnd = i11;
        this.divLineMarginBottom = i12;
        this.divLineColor = i13;
        this.endWrapperBackground = drawable;
        this.getParentEnabled = interfaceC10177a;
        m38386c(function1);
        m38387d(function1);
    }
}
