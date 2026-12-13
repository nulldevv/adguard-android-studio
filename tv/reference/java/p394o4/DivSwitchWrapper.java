package p394o4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructSwitch;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p175T3.ApplyConfigExtensions;
import p362l2.C6505e;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref2;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: o4.i, reason: use source file name */
/* JADX INFO: compiled from: DivSwitchWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\u0018\u0000 M2\u00020\u0001:\u0001NBÏ\u0001\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006\u0012\b\b\u0001\u0010\r\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020\u0016*\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010 J\u0017\u0010-\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010 J\u0019\u0010/\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00162\b\u00106\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b7\u00105J\u0017\u00108\u001a\u00020\u00162\b\u00106\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b8\u00105J\u0017\u00109\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b9\u0010 J%\u0010:\u001a\u00020\u00162\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015H\u0002¢\u0006\u0004\b:\u0010;J%\u0010<\u001a\u00020\u00162\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015H\u0002¢\u0006\u0004\b<\u0010;J\u0013\u0010=\u001a\u00020\u0016*\u00020\u0018H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010?R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010?R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010?R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010AR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010AR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010AR$\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006O"}, m19802d2 = {"Lo4/i;", "Lo4/n;", "", "checked", "", "switchTalkback", "", "switchMarginStart", "switchMarginTop", "switchMarginEnd", "switchMarginBottom", "switchVerticalGravity", "divLineMarginTop", "divLineMarginEnd", "divLineMarginBottom", "divLineColor", "Landroid/graphics/drawable/Drawable;", "endWrapperBackground", "activeStartIcon", "nonActiveStartIcon", "initialIcon", "Lkotlin/Function1;", "Lm6/E;", "iconSetter", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)V", "enabled", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "Landroid/view/View$OnClickListener;", "listener", "l", "(Landroid/view/View$OnClickListener;)V", "m", "(Ljava/lang/Boolean;)V", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "j", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V", "toggle", "()V", "h", "setChecked", "text", "o", "(Ljava/lang/String;)V", "resId", "n", "(I)V", "y", "(Landroid/graphics/drawable/Drawable;)V", "icon", "x", "z", "B", "t", "(Lkotlin/jvm/functions/Function1;)V", "u", "w", "(Landroid/view/View;)V", "I", "v", "Landroid/graphics/drawable/Drawable;", "A", "C", "Lkotlin/jvm/functions/Function1;", "D", "LB6/a;", "E", "Landroid/view/View;", "switchWrapper", "F", "Ljava/lang/Boolean;", "switchWrapperCustomEnabled", "G", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DivSwitchWrapper extends SwitchWrapper {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Drawable nonActiveStartIcon;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Drawable initialIcon;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Function1<? super Drawable, Unit> iconSetter;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public View switchWrapper;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Boolean switchWrapperCustomEnabled;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final int divLineMarginTop;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final int divLineMarginEnd;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int divLineMarginBottom;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final int divLineColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Drawable endWrapperBackground;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Drawable activeStartIcon;

    /* JADX INFO: renamed from: o4.i$a */
    /* JADX INFO: compiled from: DivSwitchWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "a", "(I)Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Integer, ConstructSwitch> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Integer, View> f19051e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Integer, ? extends View> function1) {
            super(1);
            this.f19051e = function1;
        }

        /* JADX INFO: renamed from: a */
        public final ConstructSwitch m22596a(int i9) {
            View viewInvoke = this.f19051e.invoke(Integer.valueOf(i9));
            if (viewInvoke instanceof ConstructSwitch) {
                return (ConstructSwitch) viewInvoke;
            }
            return null;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ConstructSwitch invoke(Integer num) {
            return m22596a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: o4.i$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DivSwitchWrapper.kt */
    @Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jy\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"Lo4/i$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Landroid/graphics/drawable/Drawable;", "initialIcon", "Lkotlin/Function1;", "Lm6/E;", "iconSetter", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lo4/i;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lo4/i;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: o4.i$b$a */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref2 f19052e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref2 f19053i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref2 f19054j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref2 f19055k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref2 f19056l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref3<String> f19057m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref2 ref2, Ref2 ref3, Ref2 ref4, Ref2 ref5, Ref2 ref6, Ref3<String> ref7) {
                super(1);
                this.f19052e = ref2;
                this.f19053i = ref3;
                this.f19054j = ref4;
                this.f19055k = ref5;
                this.f19056l = ref6;
                this.f19057m = ref7;
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
            /* JADX INFO: renamed from: a */
            public final void m22598a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f19052e.f16744e = useStyledAttributes.getResourceId(C6509i.f17365g1, 0);
                this.f19053i.f16744e = useStyledAttributes.getResourceId(C6509i.f17373h1, 0);
                this.f19054j.f16744e = useStyledAttributes.getResourceId(C6509i.f17357f1, 0);
                this.f19055k.f16744e = useStyledAttributes.getResourceId(C6509i.f17349e1, 0);
                this.f19056l.f16744e = useStyledAttributes.getInt(C6509i.f17389j1, 0);
                this.f19057m.f16745e = useStyledAttributes.getString(C6509i.f17381i1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m22598a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: o4.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7842b extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref3<Drawable> f19058e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7842b(Ref3<Drawable> ref3) {
                super(1);
                this.f19058e = ref3;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m22599a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f19058e.f16745e = useStyledAttributes.getDrawable(C6509i.f17302Y1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m22599a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: o4.i$b$c */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref3<Drawable> f19059e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref3<Drawable> f19060i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref3<Drawable> ref3, Ref3<Drawable> ref4) {
                super(1);
                this.f19059e = ref3;
                this.f19060i = ref4;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m22600a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f19059e.f16745e = useStyledAttributes.getDrawable(C6509i.f17138D5);
                this.f19060i.f16745e = useStyledAttributes.getDrawable(C6509i.f17146E5);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m22600a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: o4.i$b$d */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lo4/i;", "a", "(Landroid/content/res/TypedArray;)Lo4/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<TypedArray, DivSwitchWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f19061e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref3<String> f19062i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref2 f19063j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref2 f19064k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref2 f19065l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref2 f19066m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Ref2 f19067n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f19068o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ Ref3<Drawable> f19069p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ Ref3<Drawable> f19070q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ Ref3<Drawable> f19071r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ Drawable f19072s;

            /* JADX INFO: renamed from: t */
            public final /* synthetic */ Function1<Drawable, Unit> f19073t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Function1<Integer, View> f19074u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19075v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(boolean z9, Ref3<String> ref3, Ref2 ref2, Ref2 ref4, Ref2 ref5, Ref2 ref6, Ref2 ref7, Context context, Ref3<Drawable> ref8, Ref3<Drawable> ref9, Ref3<Drawable> ref10, Drawable drawable, Function1<? super Drawable, Unit> function1, Function1<? super Integer, ? extends View> function2, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19061e = z9;
                this.f19062i = ref3;
                this.f19063j = ref2;
                this.f19064k = ref4;
                this.f19065l = ref5;
                this.f19066m = ref6;
                this.f19067n = ref7;
                this.f19068o = context;
                this.f19069p = ref8;
                this.f19070q = ref9;
                this.f19071r = ref10;
                this.f19072s = drawable;
                this.f19073t = function1;
                this.f19074u = function2;
                this.f19075v = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DivSwitchWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new DivSwitchWrapper(this.f19061e, this.f19062i.f16745e, this.f19063j.f16744e, this.f19064k.f16744e, this.f19065l.f16744e, this.f19066m.f16744e, this.f19067n.f16744e, useStyledAttributes.getResourceId(C6509i.f17253S0, 0), useStyledAttributes.getResourceId(C6509i.f17245R0, 0), useStyledAttributes.getResourceId(C6509i.f17237Q0, 0), TypedArrayExtensions.m12073a(useStyledAttributes, C6509i.f17229P0, this.f19068o, 0), this.f19069p.f16745e, this.f19070q.f16745e, this.f19071r.f16745e, this.f19072s, this.f19073t, this.f19074u, this.f19075v, null);
            }
        }

        /* JADX INFO: renamed from: o4.i$b$e */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "", "a", "(Landroid/content/res/TypedArray;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<TypedArray, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f19076e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(boolean z9) {
                super(1);
                this.f19076e = z9;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return Boolean.valueOf(useStyledAttributes.getBoolean(C6509i.f17451r, this.f19076e));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DivSwitchWrapper m22597a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Drawable initialIcon, Function1<? super Drawable, Unit> iconSetter, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) throws Throwable {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(iconSetter, "iconSetter");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] Checkable = C6509i.f17443q;
            Intrinsics.m19858e(Checkable, "Checkable");
            Boolean bool = (Boolean) ResourceExtensions.m290c(context, set, Checkable, defStyleAttr, defStyleRes, new e(false));
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Ref2 ref2 = new Ref2();
            Ref2 ref3 = new Ref2();
            Ref2 ref4 = new Ref2();
            Ref2 ref5 = new Ref2();
            Ref2 ref6 = new Ref2();
            Ref3 ref7 = new Ref3();
            int[] EndSwitch = C6509i.f17341d1;
            Intrinsics.m19858e(EndSwitch, "EndSwitch");
            ResourceExtensions.m290c(context, set, EndSwitch, defStyleAttr, defStyleRes, new a(ref2, ref3, ref4, ref5, ref6, ref7));
            Ref3 ref8 = new Ref3();
            int[] EndWrapper = C6509i.f17294X1;
            Intrinsics.m19858e(EndWrapper, "EndWrapper");
            ResourceExtensions.m290c(context, set, EndWrapper, defStyleAttr, defStyleRes, new C7842b(ref8));
            Ref3 ref9 = new Ref3();
            Ref3 ref10 = new Ref3();
            int[] SyncIconForCheckableViews = C6509i.f17130C5;
            Intrinsics.m19858e(SyncIconForCheckableViews, "SyncIconForCheckableViews");
            ResourceExtensions.m290c(context, set, SyncIconForCheckableViews, defStyleAttr, defStyleRes, new c(ref9, ref10));
            int[] EndDivLine = C6509i.f17221O0;
            Intrinsics.m19858e(EndDivLine, "EndDivLine");
            return (DivSwitchWrapper) ResourceExtensions.m290c(context, set, EndDivLine, defStyleAttr, defStyleRes, new d(zBooleanValue, ref7, ref2, ref3, ref4, ref5, ref6, context, ref8, ref9, ref10, initialIcon, iconSetter, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: o4.i$c */
    /* JADX INFO: compiled from: DivSwitchWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"o4/i$c", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Lm6/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends View.AccessibilityDelegate {
        public c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.m19859f(host, "host");
            Intrinsics.m19859f(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            DivSwitchWrapper divSwitchWrapper = DivSwitchWrapper.this;
            info.setClassName("android.widget.Switch");
            info.setCheckable(true);
            info.setChecked(divSwitchWrapper.isChecked());
            info.setText(divSwitchWrapper.getSwitchTalkback());
        }
    }

    public /* synthetic */ DivSwitchWrapper(boolean z9, String str, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Function1 function1, Function1 function2, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, str, i9, i10, i11, i12, i13, i14, i15, i16, i17, drawable, drawable2, drawable3, drawable4, function1, function2, interfaceC0107a);
    }

    /* JADX INFO: renamed from: A */
    public static final void m22578A(DivSwitchWrapper this$0, CompoundButton compoundButton, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(compoundButton, "<anonymous parameter 0>");
        this$0.m22582B(z9);
        Function1<Boolean, Unit> function1M22631c = this$0.m22631c();
        if (function1M22631c != null) {
            function1M22631c.invoke(Boolean.valueOf(z9));
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m22581v(DivSwitchWrapper this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.toggle();
    }

    /* JADX INFO: renamed from: B */
    public final void m22582B(boolean checked) {
        Drawable drawable;
        Drawable drawable2;
        if (this.initialIcon != null || (drawable = this.activeStartIcon) == null || (drawable2 = this.nonActiveStartIcon) == null) {
            return;
        }
        Function1<? super Drawable, Unit> function1 = this.iconSetter;
        if (!checked) {
            drawable = drawable2;
        }
        function1.invoke(drawable);
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: h */
    public void mo22583h(boolean checked) {
        super.mo22583h(checked);
        m22582B(isChecked());
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: i */
    public void mo22584i(boolean enabled) {
        View view;
        super.mo22584i(enabled);
        if (this.switchWrapperCustomEnabled != null || (view = this.switchWrapper) == null) {
            return;
        }
        view.setEnabled(enabled);
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: j */
    public void mo22585j(ConstructSwitch constructSwitch) {
        Intrinsics.m19859f(constructSwitch, "<this>");
        constructSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o4.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                DivSwitchWrapper.m22578A(this.f19037a, compoundButton, z9);
            }
        });
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: l */
    public void mo22586l(View.OnClickListener listener) {
        View view = this.switchWrapper;
        if (view != null) {
            view.setOnClickListener(listener);
        }
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: m */
    public void mo22587m(Boolean enabled) {
        super.mo22587m(enabled);
        this.switchWrapperCustomEnabled = enabled;
        View view = this.switchWrapper;
        if (view == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        view.setEnabled(enabled.booleanValue());
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: n */
    public void mo22588n(int resId) {
        super.mo22588n(resId);
        View view = this.switchWrapper;
        if (view != null) {
            view.setContentDescription(view.getContext().getString(resId));
        }
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: o */
    public void mo22589o(String text) {
        super.mo22589o(text);
        View view = this.switchWrapper;
        if (view == null) {
            return;
        }
        view.setContentDescription(text);
    }

    @Override // p394o4.SwitchWrapper, android.widget.Checkable
    public void setChecked(boolean checked) {
        super.setChecked(checked);
        m22582B(isChecked());
    }

    /* JADX INFO: renamed from: t */
    public final void m22590t(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C6505e.f17038d0));
        if (viewInvoke != null) {
            ApplyConfigExtensions.m6293e(viewInvoke, 0, this.divLineMarginTop, this.divLineMarginEnd, this.divLineMarginBottom, 0, 0, 0, 0, 241, null);
            int i9 = this.divLineColor;
            if (i9 != 0) {
                viewInvoke.setBackgroundColor(i9);
            }
        }
    }

    @Override // p394o4.SwitchWrapper, android.widget.Checkable
    public void toggle() {
        super.toggle();
        m22582B(isChecked());
    }

    /* JADX INFO: renamed from: u */
    public final void m22591u(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C6505e.f17028X));
        if (viewInvoke != null) {
            viewInvoke.setOnClickListener(new View.OnClickListener() { // from class: o4.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DivSwitchWrapper.m22581v(this.f19036e, view);
                }
            });
            m22592w(viewInvoke);
            Drawable drawable = this.endWrapperBackground;
            if (drawable != null) {
                viewInvoke.setBackground(drawable);
            }
        } else {
            viewInvoke = null;
        }
        this.switchWrapper = viewInvoke;
    }

    /* JADX INFO: renamed from: w */
    public final void m22592w(View view) {
        view.setAccessibilityDelegate(new c());
    }

    /* JADX INFO: renamed from: x */
    public final void m22593x(Drawable icon) {
        this.activeStartIcon = icon;
    }

    /* JADX INFO: renamed from: y */
    public final void m22594y(Drawable initialIcon) {
        this.initialIcon = initialIcon;
    }

    /* JADX INFO: renamed from: z */
    public final void m22595z(Drawable icon) {
        this.nonActiveStartIcon = icon;
    }

    public DivSwitchWrapper(boolean z9, String str, int i9, int i10, int i11, int i12, int i13, @DimenRes int i14, @DimenRes int i15, @DimenRes int i16, @ColorInt int i17, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Function1<? super Drawable, Unit> function1, Function1<? super Integer, ? extends View> function2, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(z9, str, i9, i10, i11, i12, i13, new a(function2), interfaceC0107a);
        this.divLineMarginTop = i14;
        this.divLineMarginEnd = i15;
        this.divLineMarginBottom = i16;
        this.divLineColor = i17;
        this.endWrapperBackground = drawable;
        this.activeStartIcon = drawable2;
        this.nonActiveStartIcon = drawable3;
        this.initialIcon = drawable4;
        this.iconSetter = function1;
        this.getParentEnabled = interfaceC0107a;
        m22591u(function2);
        m22590t(function2);
        m22582B(isChecked());
    }
}
