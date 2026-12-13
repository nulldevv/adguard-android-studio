package p486t5;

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
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructSwitch;
import p225W4.ApplyConfigExtensions;
import p323e7.Unit;
import p363i3.C8499f;
import p363i3.C8503j;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: t5.j, reason: use source file name */
/* JADX INFO: compiled from: DivSwitchWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\u0018\u0000 O2\u00020\u0001:\u0001PBÏ\u0001\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006\u0012\b\b\u0001\u0010\r\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b'\u0010(J\u0013\u0010*\u001a\u00020\u0016*\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010&J\u0017\u0010-\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010 J\u0017\u0010.\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b.\u0010 J\u0019\u00100\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00100\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u00103J\u0017\u00104\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00162\b\u00106\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b7\u00105J\u0017\u00108\u001a\u00020\u00162\b\u00106\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b8\u00105J\u0017\u00109\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b9\u0010 J%\u0010:\u001a\u00020\u00162\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015H\u0002¢\u0006\u0004\b:\u0010;J%\u0010<\u001a\u00020\u00162\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015H\u0002¢\u0006\u0004\b<\u0010;J\u0013\u0010=\u001a\u00020\u0016*\u00020\u0018H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010?R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010?R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010?R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010BR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR$\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, m34209d2 = {"Lt5/j;", "Lt5/o;", "", "checked", "", "switchTalkback", "", "switchMarginStart", "switchMarginTop", "switchMarginEnd", "switchMarginBottom", "switchVerticalGravity", "divLineMarginTop", "divLineMarginEnd", "divLineMarginBottom", "divLineColor", "Landroid/graphics/drawable/Drawable;", "endWrapperBackground", "activeStartIcon", "nonActiveStartIcon", "initialIcon", "Lkotlin/Function1;", "Le7/E;", "iconSetter", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "enabled", "h", "(Z)V", "Landroid/view/View$OnClickListener;", "listener", "j", "(Landroid/view/View$OnClickListener;)V", "u", "()V", "k", "(Ljava/lang/Boolean;)V", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V", "toggle", "setCheckedQuietly", "setChecked", "text", "setSwitchTalkback", "(Ljava/lang/String;)V", "resId", "(I)V", "w", "(Landroid/graphics/drawable/Drawable;)V", "icon", "t", "x", "z", "p", "(Lkotlin/jvm/functions/Function1;)V", "q", "s", "(Landroid/view/View;)V", "I", "v", "y", "Landroid/graphics/drawable/Drawable;", "A", "B", "C", "Lkotlin/jvm/functions/Function1;", "D", "Lt7/a;", "E", "Landroid/view/View;", "switchWrapper", "F", "Ljava/lang/Boolean;", "switchWrapperCustomEnabled", "G", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public final InterfaceC10177a<Boolean> getParentEnabled;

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

    /* JADX INFO: renamed from: t5.j$a */
    /* JADX INFO: compiled from: DivSwitchWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "a", "(I)Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Integer, ConstructSwitch> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Integer, View> f39922e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Integer, ? extends View> function1) {
            super(1);
            this.f39922e = function1;
        }

        /* JADX INFO: renamed from: a */
        public final ConstructSwitch m38138a(int i10) {
            View viewInvoke = this.f39922e.invoke(Integer.valueOf(i10));
            if (viewInvoke instanceof ConstructSwitch) {
                return (ConstructSwitch) viewInvoke;
            }
            return null;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ConstructSwitch invoke(Integer num) {
            return m38138a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: t5.j$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DivSwitchWrapper.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jy\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lt5/j$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Landroid/graphics/drawable/Drawable;", "initialIcon", "Lkotlin/Function1;", "Le7/E;", "iconSetter", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lt5/j;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lt5/j;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: t5.j$b$a */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref2 f39923e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref2 f39924i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref2 f39925j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref2 f39926k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref2 f39927l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref4<String> f39928m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref2 ref2, Ref2 ref3, Ref2 ref4, Ref2 ref5, Ref2 ref6, Ref4<String> ref7) {
                super(1);
                this.f39923e = ref2;
                this.f39924i = ref3;
                this.f39925j = ref4;
                this.f39926k = ref5;
                this.f39927l = ref6;
                this.f39928m = ref7;
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
            /* JADX INFO: renamed from: a */
            public final void m38140a(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                this.f39923e.f36705e = useStyledAttributes.getResourceId(C8503j.f33653t1, 0);
                this.f39924i.f36705e = useStyledAttributes.getResourceId(C8503j.f33660u1, 0);
                this.f39925j.f36705e = useStyledAttributes.getResourceId(C8503j.f33646s1, 0);
                this.f39926k.f36705e = useStyledAttributes.getResourceId(C8503j.f33639r1, 0);
                this.f39927l.f36705e = useStyledAttributes.getInt(C8503j.f33674w1, 0);
                this.f39928m.f36707e = useStyledAttributes.getString(C8503j.f33667v1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m38140a(typedArray);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: t5.j$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11685b extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Drawable> f39929e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11685b(Ref4<Drawable> ref4) {
                super(1);
                this.f39929e = ref4;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m38141a(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                this.f39929e.f36707e = useStyledAttributes.getDrawable(C8503j.f33592l2);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m38141a(typedArray);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: t5.j$b$c */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Drawable> f39930e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<Drawable> f39931i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref4<Drawable> ref4, Ref4<Drawable> ref5) {
                super(1);
                this.f39930e = ref4;
                this.f39931i = ref5;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m38142a(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                this.f39930e.f36707e = useStyledAttributes.getDrawable(C8503j.f33437Q5);
                this.f39931i.f36707e = useStyledAttributes.getDrawable(C8503j.f33444R5);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m38142a(typedArray);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: t5.j$b$d */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lt5/j;", "a", "(Landroid/content/res/TypedArray;)Lt5/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<TypedArray, DivSwitchWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f39932e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<String> f39933i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref2 f39934j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref2 f39935k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref2 f39936l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref2 f39937m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Ref2 f39938n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Context f39939o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ Ref4<Drawable> f39940p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ Ref4<Drawable> f39941q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ Ref4<Drawable> f39942r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ Drawable f39943s;

            /* JADX INFO: renamed from: t */
            public final /* synthetic */ Function1<Drawable, Unit> f39944t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Function1<Integer, View> f39945u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC10177a<Boolean> f39946v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(boolean z9, Ref4<String> ref4, Ref2 ref2, Ref2 ref3, Ref2 ref5, Ref2 ref6, Ref2 ref7, Context context, Ref4<Drawable> ref8, Ref4<Drawable> ref9, Ref4<Drawable> ref10, Drawable drawable, Function1<? super Drawable, Unit> function1, Function1<? super Integer, ? extends View> function2, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f39932e = z9;
                this.f39933i = ref4;
                this.f39934j = ref2;
                this.f39935k = ref3;
                this.f39936l = ref5;
                this.f39937m = ref6;
                this.f39938n = ref7;
                this.f39939o = context;
                this.f39940p = ref8;
                this.f39941q = ref9;
                this.f39942r = ref10;
                this.f39943s = drawable;
                this.f39944t = function1;
                this.f39945u = function2;
                this.f39946v = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DivSwitchWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new DivSwitchWrapper(this.f39932e, this.f39933i.f36707e, this.f39934j.f36705e, this.f39935k.f36705e, this.f39936l.f36705e, this.f39937m.f36705e, this.f39938n.f36705e, useStyledAttributes.getResourceId(C8503j.f33543f1, 0), useStyledAttributes.getResourceId(C8503j.f33535e1, 0), useStyledAttributes.getResourceId(C8503j.f33527d1, 0), TypedArrayExtensions.m24008a(useStyledAttributes, C8503j.f33519c1, this.f39939o, 0), this.f39940p.f36707e, this.f39941q.f36707e, this.f39942r.f36707e, this.f39943s, this.f39944t, this.f39945u, this.f39946v, null);
            }
        }

        /* JADX INFO: renamed from: t5.j$b$e */
        /* JADX INFO: compiled from: DivSwitchWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "", "a", "(Landroid/content/res/TypedArray;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<TypedArray, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f39947e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(boolean z9) {
                super(1);
                this.f39947e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return Boolean.valueOf(useStyledAttributes.getBoolean(C8503j.f33375I, this.f39947e));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DivSwitchWrapper m38139a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Drawable initialIcon, Function1<? super Drawable, Unit> iconSetter, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) throws Throwable {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(iconSetter, "iconSetter");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] Checkable = C8503j.f33368H;
            Intrinsics3.m34266f(Checkable, "Checkable");
            Boolean bool = (Boolean) ResourceExtensions.m40385d(context, set, Checkable, defStyleAttr, defStyleRes, new e(false));
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Ref2 ref2 = new Ref2();
            Ref2 ref3 = new Ref2();
            Ref2 ref4 = new Ref2();
            Ref2 ref5 = new Ref2();
            Ref2 ref6 = new Ref2();
            Ref4 ref7 = new Ref4();
            int[] EndSwitch = C8503j.f33631q1;
            Intrinsics3.m34266f(EndSwitch, "EndSwitch");
            ResourceExtensions.m40385d(context, set, EndSwitch, defStyleAttr, defStyleRes, new a(ref2, ref3, ref4, ref5, ref6, ref7));
            Ref4 ref8 = new Ref4();
            int[] EndWrapper = C8503j.f33584k2;
            Intrinsics3.m34266f(EndWrapper, "EndWrapper");
            ResourceExtensions.m40385d(context, set, EndWrapper, defStyleAttr, defStyleRes, new C11685b(ref8));
            Ref4 ref9 = new Ref4();
            Ref4 ref10 = new Ref4();
            int[] SyncIconForCheckableViews = C8503j.f33430P5;
            Intrinsics3.m34266f(SyncIconForCheckableViews, "SyncIconForCheckableViews");
            ResourceExtensions.m40385d(context, set, SyncIconForCheckableViews, defStyleAttr, defStyleRes, new c(ref9, ref10));
            int[] EndDivLine = C8503j.f33511b1;
            Intrinsics3.m34266f(EndDivLine, "EndDivLine");
            return (DivSwitchWrapper) ResourceExtensions.m40385d(context, set, EndDivLine, defStyleAttr, defStyleRes, new d(zBooleanValue, ref7, ref2, ref3, ref4, ref5, ref6, context, ref8, ref9, ref10, initialIcon, iconSetter, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: t5.j$c */
    /* JADX INFO: compiled from: DivSwitchWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"t5/j$c", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Le7/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends View.AccessibilityDelegate {
        public c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            DivSwitchWrapper divSwitchWrapper = DivSwitchWrapper.this;
            info.setClassName("android.widget.Switch");
            info.setCheckable(true);
            info.setChecked(divSwitchWrapper.isChecked());
            info.setText(divSwitchWrapper.getSwitchTalkback());
        }
    }

    public /* synthetic */ DivSwitchWrapper(boolean z9, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Function1 function1, Function1 function2, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, str, i10, i11, i12, i13, i14, i15, i16, i17, i18, drawable, drawable2, drawable3, drawable4, function1, function2, interfaceC10177a);
    }

    /* JADX INFO: renamed from: r */
    public static final void m38123r(DivSwitchWrapper this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.toggle();
    }

    /* JADX INFO: renamed from: v */
    public static final void m38124v(DivSwitchWrapper this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.toggle();
    }

    /* JADX INFO: renamed from: y */
    public static final void m38125y(DivSwitchWrapper this$0, CompoundButton compoundButton, boolean z9) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(compoundButton, "<anonymous parameter 0>");
        this$0.m38137z(z9);
        Function1<Boolean, Unit> function1M38174c = this$0.m38174c();
        if (function1M38174c != null) {
            function1M38174c.invoke(Boolean.valueOf(z9));
        }
    }

    @Override // p486t5.SwitchWrapper
    /* JADX INFO: renamed from: h */
    public void mo38126h(boolean enabled) {
        View view;
        super.mo38126h(enabled);
        if (this.switchWrapperCustomEnabled != null || (view = this.switchWrapper) == null) {
            return;
        }
        view.setEnabled(enabled);
    }

    @Override // p486t5.SwitchWrapper
    /* JADX INFO: renamed from: i */
    public void mo38127i(ConstructSwitch constructSwitch) {
        Intrinsics3.m34267g(constructSwitch, "<this>");
        constructSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t5.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                DivSwitchWrapper.m38125y(this.f39907a, compoundButton, z9);
            }
        });
    }

    @Override // p486t5.SwitchWrapper
    /* JADX INFO: renamed from: j */
    public void mo38128j(View.OnClickListener listener) {
        View view = this.switchWrapper;
        if (view != null) {
            view.setOnClickListener(listener);
        }
    }

    @Override // p486t5.SwitchWrapper
    /* JADX INFO: renamed from: k */
    public void mo38129k(Boolean enabled) {
        super.mo38129k(enabled);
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

    /* JADX INFO: renamed from: p */
    public final void m38130p(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C8499f.f33225e0));
        if (viewInvoke != null) {
            ApplyConfigExtensions.m12976e(viewInvoke, 0, this.divLineMarginTop, this.divLineMarginEnd, this.divLineMarginBottom, 0, 0, 0, 0, 241, null);
            int i10 = this.divLineColor;
            if (i10 != 0) {
                viewInvoke.setBackgroundColor(i10);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m38131q(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(C8499f.f33219b0));
        if (viewInvoke != null) {
            viewInvoke.setOnClickListener(new View.OnClickListener() { // from class: t5.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DivSwitchWrapper.m38123r(this.f39906e, view);
                }
            });
            m38132s(viewInvoke);
            Drawable drawable = this.endWrapperBackground;
            if (drawable != null) {
                viewInvoke.setBackground(drawable);
            }
        } else {
            viewInvoke = null;
        }
        this.switchWrapper = viewInvoke;
    }

    /* JADX INFO: renamed from: s */
    public final void m38132s(View view) {
        view.setAccessibilityDelegate(new c());
    }

    @Override // p486t5.SwitchWrapper, android.widget.Checkable
    public void setChecked(boolean checked) {
        super.setChecked(checked);
        m38137z(isChecked());
    }

    @Override // p486t5.SwitchWrapper, p442p5.Switch
    public void setCheckedQuietly(boolean checked) {
        super.setCheckedQuietly(checked);
        m38137z(isChecked());
    }

    @Override // p486t5.SwitchWrapper, p442p5.Switch
    public void setSwitchTalkback(String text) {
        super.setSwitchTalkback(text);
        View view = this.switchWrapper;
        if (view == null) {
            return;
        }
        view.setContentDescription(text);
    }

    /* JADX INFO: renamed from: t */
    public final void m38133t(Drawable icon) {
        this.activeStartIcon = icon;
    }

    @Override // p486t5.SwitchWrapper, android.widget.Checkable
    public void toggle() {
        super.toggle();
        m38137z(isChecked());
    }

    /* JADX INFO: renamed from: u */
    public void m38134u() {
        mo38128j(new View.OnClickListener() { // from class: t5.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DivSwitchWrapper.m38124v(this.f39908e, view);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public final void m38135w(Drawable initialIcon) {
        this.initialIcon = initialIcon;
    }

    /* JADX INFO: renamed from: x */
    public final void m38136x(Drawable icon) {
        this.nonActiveStartIcon = icon;
    }

    /* JADX INFO: renamed from: z */
    public final void m38137z(boolean checked) {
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

    public DivSwitchWrapper(boolean z9, String str, int i10, int i11, int i12, int i13, int i14, @DimenRes int i15, @DimenRes int i16, @DimenRes int i17, @ColorInt int i18, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Function1<? super Drawable, Unit> function1, Function1<? super Integer, ? extends View> function2, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(z9, str, i10, i11, i12, i13, i14, new a(function2), interfaceC10177a);
        this.divLineMarginTop = i15;
        this.divLineMarginEnd = i16;
        this.divLineMarginBottom = i17;
        this.divLineColor = i18;
        this.endWrapperBackground = drawable;
        this.activeStartIcon = drawable2;
        this.nonActiveStartIcon = drawable3;
        this.initialIcon = drawable4;
        this.iconSetter = function1;
        this.getParentEnabled = interfaceC10177a;
        m38131q(function2);
        m38130p(function2);
        m38137z(isChecked());
    }

    @Override // p486t5.SwitchWrapper, p442p5.Switch
    public void setSwitchTalkback(int resId) {
        super.setSwitchTalkback(resId);
        View view = this.switchWrapper;
        if (view != null) {
            view.setContentDescription(view.getContext().getString(resId));
        }
    }
}
