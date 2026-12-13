package com.adguard.mobile.multikit.common.p300ui.view.construct;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import p235X4.ColorStrategy;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8500g;
import p363i3.C8503j;
import p431o5.CompactableView;
import p431o5.ConstructExtensions;
import p442p5.Edit;
import p442p5.EndImage;
import p453q5.HideableEndImageWrapperAndEditWrapperConfigurator;
import p488t7.InterfaceC10177a;
import p497u5.HideableEndAnimationImageWrapper;
import p508v5.BottomTextWrapper;
import p508v5.EditWrapper;
import p508v5.LabelWrapper;
import p538y3.StyleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructLEIT.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0004B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00102\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u0019\u0010\u0018\u001a\u00020\u00102\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0019\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0012J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010'J\u0019\u0010*\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J-\u0010/\u001a\u0004\u0018\u00010)2\u001a\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0004\u0012\u00020\u00190,H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b5\u00106J\u0011\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b=\u0010>J%\u0010A\u001a\u0004\u0018\u00010:2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100?H\u0016¢\u0006\u0004\bA\u0010BJ\u0011\u0010C\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00102\u0006\u0010E\u001a\u00020\u0013H\u0016¢\u0006\u0004\bF\u0010\u0015J\u0017\u0010F\u001a\u00020\u00102\u0006\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bF\u0010\u0012J\u0019\u0010G\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bG\u0010\u001cJ!\u0010J\u001a\u00020\u00102\b\b\u0001\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0019H\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010N\u001a\u00020\u00102\b\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010I\u001a\u00020\u0019H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010\u0012J\u001d\u0010S\u001a\u00020\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100RH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010\u0012J\u0019\u0010U\u001a\u00020\u00102\b\u0010V\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bU\u0010WJ\u0019\u0010X\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010X\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020\nH\u0016¢\u0006\u0004\bX\u0010\u0012J\u0019\u0010[\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b[\u0010\u001cJ\u0017\u0010\\\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\\\u0010#J\u0017\u0010]\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b]\u0010#J\u0017\u0010`\u001a\u00020\u00102\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ\u001f\u0010c\u001a\u00020\u00102\u0006\u0010b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\bc\u0010dJ\u001f\u0010e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0010H\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u00102\u0006\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\bj\u0010\u0012J\u0019\u0010k\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bk\u0010\u001cJ\u0017\u0010l\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\bl\u0010#J!\u0010p\u001a\u00020\u00102\b\u0010n\u001a\u0004\u0018\u00010m2\u0006\u0010g\u001a\u00020oH\u0014¢\u0006\u0004\bp\u0010qJ-\u0010s\u001a\u00020\u00102\b\u0010r\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0004\bs\u0010tR\u0017\u0010x\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010u\u001a\u0004\bv\u0010wR\u0017\u0010{\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\by\u0010u\u001a\u0004\bz\u0010wR\u0017\u0010~\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b|\u0010u\u001a\u0004\b}\u0010wR\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bs\u0010\u0088\u0001R\u001b\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bp\u0010\u008b\u0001R\u0017\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0091\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/c;", "", "Lp5/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "labelTextId", "Le7/E;", "setLabelText", "(I)V", "", "labelText", "(Ljava/lang/CharSequence;)V", TypedValues.Custom.S_COLOR, "setLabelTextColorByRes", "setLabelTextColorByAttr", "", "enabled", "setLabelCustomEnabled", "(Ljava/lang/Boolean;)V", "text", "setText", "type", "setInputType", "singleLine", "setSingleLine", "(Z)V", "Landroid/text/TextWatcher;", "listener", "k", "(Landroid/text/TextWatcher;)V", "w", "Landroid/widget/TextView$OnEditorActionListener;", "setOnEditorActionListener", "(Landroid/widget/TextView$OnEditorActionListener;)V", "Lkotlin/Function2;", "Landroid/view/KeyEvent;", "block", "x", "(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener;", "Landroid/text/method/TransformationMethod;", "method", "setTransformationMethod", "(Landroid/text/method/TransformationMethod;)V", "t", "()Ljava/lang/Boolean;", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "", "getTrimmedText", "()Ljava/lang/String;", "getTrimmedTextAsCharSequence", "()Ljava/lang/CharSequence;", "Lkotlin/Function1;", "payloadIfTooLong", "u", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "getTransformationMethod", "()Landroid/text/method/TransformationMethod;", "hint", "setHint", "setEditCustomEnabled", "drawableId", "startAnimation", "j", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "h", "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "setEndIconVisibility", "Lkotlin/Function0;", "setEndIconClickListener", "(Lt7/a;)V", "setEndIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "setEndImageTalkback", "(Ljava/lang/String;)V", "resId", "setEndIconCustomEnabled", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "LX4/a;", "colorStrategy", "setEndIconTintByColorStrategy", "(LX4/a;)V", "textId", "y", "(II)V", "z", "(Ljava/lang/CharSequence;I)V", "v", "()V", "strategy", "setHideStrategy", "setBottomTextCustomEnabled", "setEnabled", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "I", "getLeitContainerLayoutId", "()I", "leitContainerLayoutId", "l", "getLabelTextViewId", "labelTextViewId", "m", "getEditTextViewId", "editTextViewId", "Lv5/d;", "n", "Lv5/d;", "editWrapper", "Lv5/e;", "o", "Lv5/e;", "labelWrapper", "Lu5/m;", "Lu5/m;", "endImageViewWrapper", "Lv5/b;", "Lv5/b;", "bottomTextWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "getEditTextView", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "editTextView", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ConstructLEIT extends ConstructBase implements CompactableView, Edit, EndImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int leitContainerLayoutId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int labelTextViewId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int editTextViewId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public EditWrapper editWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public LabelWrapper labelWrapper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public HideableEndAnimationImageWrapper endImageViewWrapper;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public BottomTextWrapper bottomTextWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$a */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7032a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C7032a(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24369b(int i10) {
            return (AnimationView) ((ConstructLEIT) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24369b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$b */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C7033b extends Lambda implements Function1<ConstructEditText, Unit> {
        public C7033b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24370a(ConstructEditText it) {
            Intrinsics3.m34267g(it, "it");
            new HideableEndImageWrapperAndEditWrapperConfigurator().m37472a(ConstructLEIT.this.endImageViewWrapper, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m24370a(constructEditText);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$c */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7034c extends FunctionReferenceImpl implements Function1<Integer, ConstructEditText> {
        public C7034c(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final ConstructEditText m24371b(int i10) {
            return (ConstructEditText) ((ConstructLEIT) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ConstructEditText invoke(Integer num) {
            return m24371b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$d */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7035d extends FunctionReferenceImpl implements Function1<Integer, TextView> {
        public C7035d(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final TextView m24372b(int i10) {
            return (TextView) ((ConstructLEIT) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
            return m24372b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$e */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "oldType", "newType", "Le7/E;", "a", "(II)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C7036e extends Lambda implements Function2<Integer, Integer, Unit> {
        public C7036e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m24373a(int i10, int i11) {
            EditWrapper editWrapper;
            if (i10 == 1 && i11 != 1) {
                EditWrapper editWrapper2 = ConstructLEIT.this.editWrapper;
                if (editWrapper2 != null) {
                    editWrapper2.m39385j();
                    return;
                }
                return;
            }
            if (i10 == 1 || i11 != 1 || (editWrapper = ConstructLEIT.this.editWrapper) == null) {
                return;
            }
            editWrapper.m39386l();
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Integer num2) {
            m24373a(num.intValue(), num2.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$f */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/text/TextWatcher;", "it", "Le7/E;", "a", "(Landroid/text/TextWatcher;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C7037f extends Lambda implements Function1<TextWatcher, Unit> {
        public C7037f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24374a(TextWatcher it) {
            Intrinsics3.m34267g(it, "it");
            EditWrapper editWrapper = ConstructLEIT.this.editWrapper;
            if (editWrapper != null) {
                editWrapper.mo23417k(it);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextWatcher textWatcher) {
            m24374a(textWatcher);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$g */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7038g extends FunctionReferenceImpl implements Function1<Integer, TextView> {
        public C7038g(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final TextView m24375b(int i10) {
            return (TextView) ((ConstructLEIT) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
            return m24375b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$h */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C7039h extends Lambda implements InterfaceC10177a<Boolean> {
        public C7039h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructLEIT.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructLEIT(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    public final ConstructEditText getEditTextView() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.getEditTextView();
        }
        return null;
    }

    public final int getEditTextViewId() {
        return this.editTextViewId;
    }

    public boolean getHasInput() {
        return Edit.a.m37251a(this);
    }

    public final int getLabelTextViewId() {
        return this.labelTextViewId;
    }

    public final int getLeitContainerLayoutId() {
        return this.leitContainerLayoutId;
    }

    @Override // p442p5.Edit
    public Editable getText() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.getText();
        }
        return null;
    }

    public TransformationMethod getTransformationMethod() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m39379d();
        }
        return null;
    }

    public String getTrimmedText() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m39380e();
        }
        return null;
    }

    public CharSequence getTrimmedTextAsCharSequence() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m39381f();
        }
        return null;
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: h */
    public void mo23415h(Drawable icon, boolean startAnimation) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.mo23415h(icon, startAnimation);
        }
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: j */
    public void mo23416j(@DrawableRes int drawableId, boolean startAnimation) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.mo23416j(drawableId, startAnimation);
        }
    }

    @Override // p442p5.Edit
    /* JADX INFO: renamed from: k */
    public void mo23417k(TextWatcher listener) {
        Intrinsics3.m34267g(listener, "listener");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.mo23417k(listener);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C7039h c7039h = new C7039h();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructLEIT = C8503j.f33666v0;
        Intrinsics3.m34266f(ConstructLEIT, "ConstructLEIT");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructLEIT, defStyleAttr, defStyleRes, C8503j.f33673w0, C8495b.f33074J);
        HideableEndAnimationImageWrapper.Companion companion = HideableEndAnimationImageWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.endImageViewWrapper = companion.m38410a(context2, set, iM36311a, defStyleRes, new C7032a(this), c7039h);
        EditWrapper.Companion companion2 = EditWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.editWrapper = companion2.m39400a(context3, set, iM36311a, defStyleRes, new C7033b(), new C7034c(this), c7039h);
        LabelWrapper.Companion companion3 = LabelWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.labelWrapper = companion3.m39412a(context4, set, iM36311a, defStyleRes, new C7035d(this), c7039h);
        BottomTextWrapper.Companion companion4 = BottomTextWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        this.bottomTextWrapper = companion4.m39373a(context5, set, iM36311a, defStyleRes, new C7036e(), new C7037f(), new C7038g(this), c7039h);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    public void setBottomTextCustomEnabled(Boolean enabled) {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m39368h(enabled);
        }
    }

    public void setEditCustomEnabled(Boolean enabled) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39389o(enabled);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39390p(enabled);
        }
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m39406b(enabled);
        }
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38365w(enabled);
        }
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m39369i(enabled);
        }
    }

    public void setEndIconBackground(int drawableId) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38374L(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38376N(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38377P(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38378Q(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38379R(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38380S(colorStrategy);
        }
    }

    @Override // p442p5.EndImage
    public void setEndIconVisibility(int visibility) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.setEndIconVisibility(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38382U(text);
        }
    }

    public void setHideStrategy(int strategy) {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m39370j(strategy);
        }
    }

    public void setHint(CharSequence hint) {
        Intrinsics3.m34267g(hint, "hint");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39392r(hint);
        }
    }

    public void setInputType(int type) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39393s(type);
        }
    }

    public void setLabelCustomEnabled(Boolean enabled) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m39407c(enabled);
        }
    }

    public void setLabelText(@StringRes int labelTextId) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m39408d(labelTextId);
        }
    }

    public void setLabelTextColorByAttr(@AttrRes int color) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m39410f(color);
        }
    }

    public void setLabelTextColorByRes(@ColorRes int color) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m39411g(color);
        }
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener listener) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39395u(listener);
        }
    }

    public void setSingleLine(boolean singleLine) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39396w(singleLine);
        }
    }

    public void setText(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39397x(text);
        }
    }

    public void setTransformationMethod(TransformationMethod method) {
        Intrinsics3.m34267g(method, "method");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39398y(method);
        }
    }

    /* JADX INFO: renamed from: t */
    public Boolean m24362t() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m39377b();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public String m24363u(Function1<? super Integer, Unit> payloadIfTooLong) {
        Intrinsics3.m34267g(payloadIfTooLong, "payloadIfTooLong");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m39383h(payloadIfTooLong);
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public void m24364v() {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m39366f();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m24365w(TextWatcher listener) {
        Intrinsics3.m34267g(listener, "listener");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39387m(listener);
        }
    }

    /* JADX INFO: renamed from: x */
    public TextView.OnEditorActionListener m24366x(Function2<? super Integer, ? super KeyEvent, Boolean> block) {
        Intrinsics3.m34267g(block, "block");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m39394t(block);
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public void m24367y(int textId, int type) {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m39371k(textId, type);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m24368z(CharSequence text, int type) {
        Intrinsics3.m34267g(text, "text");
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m39372l(text, type);
        }
    }

    public /* synthetic */ ConstructLEIT(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33076K : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setEndIconBackground(Drawable iconBackground) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38375M(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m38381T(resId);
        }
    }

    public void setHint(int hint) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39391q(hint);
        }
    }

    public void setLabelText(CharSequence labelText) {
        Intrinsics3.m34267g(labelText, "labelText");
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m39409e(labelText);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructLEIT(Context context, AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(C8500g.f33271Y, ContextExtensions2.m23985e(StyleExtensions.m40393a(context, C8495b.f33076K), context, C8495b.f33088Q), attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
        this.leitContainerLayoutId = C8499f.f33194E;
        this.labelTextViewId = C8499f.f33193D;
        this.editTextViewId = C8499f.f33229i;
    }
}
