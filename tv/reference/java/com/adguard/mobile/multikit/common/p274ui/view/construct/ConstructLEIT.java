package com.adguard.mobile.multikit.common.p274ui.view.construct;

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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.ContextExtensions2;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import p012B2.StyleExtensions;
import p016B6.InterfaceC0107a;
import p184U3.ColorStrategy;
import p334i4.CompactableView;
import p334i4.ConstructExtensions;
import p344j4.Edit;
import p344j4.EndImage;
import p354k4.HideableEndImageWrapperAndEditWrapperConfigurator;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6506f;
import p362l2.C6509i;
import p376m6.Unit;
import p404p4.HideableEndAnimationImageWrapper;
import p414q4.BottomTextWrapper;
import p414q4.EditWrapper;
import p414q4.LabelWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructLEIT.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0004B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00102\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u0019\u0010\u0018\u001a\u00020\u00102\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0019\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0012J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J-\u0010+\u001a\u0004\u0018\u00010$2\u001a\u0010*\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u00190(H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J\u0011\u00107\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b7\u00108J\u0011\u00109\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010\u0015J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010\u0012J\u0019\u0010=\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b=\u0010\u001cJ!\u0010@\u001a\u00020\u00102\b\b\u0001\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0019H\u0016¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u00020\u00102\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010?\u001a\u00020\u0019H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010\u0012J\u001d\u0010I\u001a\u00020\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100HH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010\u0012J\u0019\u0010K\u001a\u00020\u00102\b\u0010L\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bK\u0010MJ\u0019\u0010N\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010N\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010\u0012J\u0019\u0010Q\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bQ\u0010\u001cJ\u0017\u0010R\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\bR\u0010#J\u0017\u0010S\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\bS\u0010#J\u0017\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010Y\u001a\u00020\u00102\u0006\u0010X\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0010H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00102\u0006\u0010]\u001a\u00020\nH\u0016¢\u0006\u0004\b^\u0010\u0012J\u0019\u0010_\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b_\u0010\u001cJ\u0017\u0010`\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b`\u0010#J!\u0010e\u001a\u00020\u00102\b\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010d\u001a\u00020cH\u0014¢\u0006\u0004\be\u0010fJ-\u0010h\u001a\u00020\u00102\b\u0010g\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0004\bh\u0010iR\u0017\u0010n\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010q\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bo\u0010k\u001a\u0004\bp\u0010mR\u0017\u0010s\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b[\u0010k\u001a\u0004\br\u0010mR\u0018\u0010v\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018F¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Li4/a;", "Lj4/a;", "", "Lj4/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "labelTextId", "Lm6/E;", "setLabelText", "(I)V", "", "labelText", "(Ljava/lang/CharSequence;)V", TypedValues.Custom.S_COLOR, "setLabelTextColorByRes", "setLabelTextColorByAttr", "", "enabled", "setLabelCustomEnabled", "(Ljava/lang/Boolean;)V", "text", "setText", "type", "setInputType", "singleLine", "setSingleLine", "(Z)V", "Landroid/widget/TextView$OnEditorActionListener;", "listener", "setOnEditorActionListener", "(Landroid/widget/TextView$OnEditorActionListener;)V", "Lkotlin/Function2;", "Landroid/view/KeyEvent;", "block", "n", "(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener;", "Landroid/text/method/TransformationMethod;", "method", "setTransformationMethod", "(Landroid/text/method/TransformationMethod;)V", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "", "getTrimmedText", "()Ljava/lang/String;", "getTrimmedTextAsCharSequence", "()Ljava/lang/CharSequence;", "getTransformationMethod", "()Landroid/text/method/TransformationMethod;", "hint", "setHint", "setEditCustomEnabled", "drawableId", "startAnimation", "e", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;Z)V", "visibility", "setEndIconVisibility", "Lkotlin/Function0;", "setEndIconClickListener", "(LB6/a;)V", "setEndIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "setEndImageTalkback", "(Ljava/lang/String;)V", "resId", "setEndIconCustomEnabled", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "LU3/a;", "colorStrategy", "setEndIconTintByColorStrategy", "(LU3/a;)V", "textId", "o", "(II)V", "m", "()V", "strategy", "setHideStrategy", "setBottomTextCustomEnabled", "setEnabled", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "j", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "k", "I", "getLeitContainerLayoutId", "()I", "leitContainerLayoutId", "l", "getLabelTextViewId", "labelTextViewId", "getEditTextViewId", "editTextViewId", "Lq4/d;", "Lq4/d;", "editWrapper", "Lq4/e;", "Lq4/e;", "labelWrapper", "Lp4/m;", "p", "Lp4/m;", "endImageViewWrapper", "Lq4/b;", "q", "Lq4/b;", "bottomTextWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "getEditTextView", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "editTextView", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4413a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4413a(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12272t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12272t(int i9) {
            return (AnimationView) ((ConstructLEIT) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$b */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Lm6/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4414b extends Lambda implements Function1<ConstructEditText, Unit> {
        public C4414b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12273a(ConstructEditText it) {
            Intrinsics.m19859f(it, "it");
            new HideableEndImageWrapperAndEditWrapperConfigurator().m19276a(ConstructLEIT.this.endImageViewWrapper, it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m12273a(constructEditText);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$c */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4415c extends FunctionReferenceImpl implements Function1<Integer, ConstructEditText> {
        public C4415c(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ConstructEditText invoke(Integer num) {
            return m12274t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final ConstructEditText m12274t(int i9) {
            return (ConstructEditText) ((ConstructLEIT) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$d */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4416d extends FunctionReferenceImpl implements Function1<Integer, TextView> {
        public C4416d(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
            return m12275t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final TextView m12275t(int i9) {
            return (TextView) ((ConstructLEIT) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$e */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "oldType", "newType", "Lm6/E;", "a", "(II)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4417e extends Lambda implements Function2<Integer, Integer, Unit> {
        public C4417e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12276a(int i9, int i10) {
            EditWrapper editWrapper;
            if (i9 == 1 && i10 != 1) {
                EditWrapper editWrapper2 = ConstructLEIT.this.editWrapper;
                if (editWrapper2 != null) {
                    editWrapper2.m23471h();
                    return;
                }
                return;
            }
            if (i9 == 1 || i10 != 1 || (editWrapper = ConstructLEIT.this.editWrapper) == null) {
                return;
            }
            editWrapper.m23472i();
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Integer num, Integer num2) {
            m12276a(num.intValue(), num2.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$f */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/text/TextWatcher;", "it", "Lm6/E;", "a", "(Landroid/text/TextWatcher;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4418f extends Lambda implements Function1<TextWatcher, Unit> {
        public C4418f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12277a(TextWatcher it) {
            Intrinsics.m19859f(it, "it");
            EditWrapper editWrapper = ConstructLEIT.this.editWrapper;
            if (editWrapper != null) {
                editWrapper.m23465b(it);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextWatcher textWatcher) {
            m12277a(textWatcher);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$g */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4419g extends FunctionReferenceImpl implements Function1<Integer, TextView> {
        public C4419g(Object obj) {
            super(1, obj, ConstructLEIT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ TextView invoke(Integer num) {
            return m12278t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final TextView m12278t(int i9) {
            return (TextView) ((ConstructLEIT) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$h */
    /* JADX INFO: compiled from: ConstructLEIT.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4420h extends Lambda implements InterfaceC0107a<Boolean> {
        public C4420h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructLEIT.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructLEIT(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: d */
    public void mo12177d(Drawable icon, boolean startAnimation) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.mo12177d(icon, startAnimation);
        }
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: e */
    public void mo12178e(@DrawableRes int drawableId, boolean startAnimation) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.mo12178e(drawableId, startAnimation);
        }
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
        return Edit.a.m18841a(this);
    }

    public final int getLabelTextViewId() {
        return this.labelTextViewId;
    }

    public final int getLeitContainerLayoutId() {
        return this.leitContainerLayoutId;
    }

    @Override // p344j4.Edit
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
            return editWrapper.m23467d();
        }
        return null;
    }

    public String getTrimmedText() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m23468e();
        }
        return null;
    }

    public CharSequence getTrimmedTextAsCharSequence() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m23469f();
        }
        return null;
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: i */
    public void mo12167i(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C4420h c4420h = new C4420h();
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] ConstructLEIT = C6509i.f17300Y;
        Intrinsics.m19858e(ConstructLEIT, "ConstructLEIT");
        int iM15618a = ConstructExtensions.m15618a(this, context, set, ConstructLEIT, defStyleAttr, defStyleRes, C6509i.f17308Z, C6502b.f16923E);
        HideableEndAnimationImageWrapper.Companion companion = HideableEndAnimationImageWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        this.endImageViewWrapper = companion.m23162a(context2, set, iM15618a, defStyleRes, new C4413a(this), c4420h);
        EditWrapper.Companion companion2 = EditWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics.m19858e(context3, "getContext(...)");
        this.editWrapper = companion2.m23484a(context3, set, iM15618a, defStyleRes, new C4414b(), new C4415c(this), c4420h);
        LabelWrapper.Companion companion3 = LabelWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics.m19858e(context4, "getContext(...)");
        this.labelWrapper = companion3.m23496a(context4, set, iM15618a, defStyleRes, new C4416d(this), c4420h);
        BottomTextWrapper.Companion companion4 = BottomTextWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics.m19858e(context5, "getContext(...)");
        this.bottomTextWrapper = companion4.m23461a(context5, set, iM15618a, defStyleRes, new C4417e(), new C4418f(), new C4419g(this), c4420h);
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: j */
    public void mo12168j(View.OnClickListener onClickListener, View v9) {
        Intrinsics.m19859f(v9, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v9);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m12269m() {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m23454f();
        }
    }

    /* JADX INFO: renamed from: n */
    public TextView.OnEditorActionListener m12270n(Function2<? super Integer, ? super KeyEvent, Boolean> block) {
        Intrinsics.m19859f(block, "block");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m23478o(block);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public void m12271o(int textId, int type) {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m23459k(textId, type);
        }
    }

    public void setBottomTextCustomEnabled(Boolean enabled) {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m23456h(enabled);
        }
    }

    public void setEditCustomEnabled(Boolean enabled) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23473j(enabled);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23474k(enabled);
        }
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m23490b(enabled);
        }
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23111q(enabled);
        }
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m23457i(enabled);
        }
    }

    public void setEndIconBackground(int drawableId) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23124F(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23126H(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23127J(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23128K(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23129L(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23130M(colorStrategy);
        }
    }

    public void setEndIconVisibility(int visibility) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23131N(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23133P(text);
        }
    }

    public void setHideStrategy(int strategy) {
        BottomTextWrapper bottomTextWrapper = this.bottomTextWrapper;
        if (bottomTextWrapper != null) {
            bottomTextWrapper.m23458j(strategy);
        }
    }

    public void setHint(CharSequence hint) {
        Intrinsics.m19859f(hint, "hint");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23476m(hint);
        }
    }

    public void setInputType(int type) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23477n(type);
        }
    }

    public void setLabelCustomEnabled(Boolean enabled) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m23491c(enabled);
        }
    }

    public void setLabelText(@StringRes int labelTextId) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m23492d(labelTextId);
        }
    }

    public void setLabelTextColorByAttr(@AttrRes int color) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m23494f(color);
        }
    }

    public void setLabelTextColorByRes(@ColorRes int color) {
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m23495g(color);
        }
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener listener) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23479p(listener);
        }
    }

    public void setSingleLine(boolean singleLine) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23480r(singleLine);
        }
    }

    public void setText(CharSequence text) {
        Intrinsics.m19859f(text, "text");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23481s(text);
        }
    }

    public void setTransformationMethod(TransformationMethod method) {
        Intrinsics.m19859f(method, "method");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23482t(method);
        }
    }

    public /* synthetic */ ConstructLEIT(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16924F : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    public void setEndIconBackground(Drawable iconBackground) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23125G(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        HideableEndAnimationImageWrapper hideableEndAnimationImageWrapper = this.endImageViewWrapper;
        if (hideableEndAnimationImageWrapper != null) {
            hideableEndAnimationImageWrapper.m23132O(resId);
        }
    }

    public void setHint(int hint) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m23475l(hint);
        }
    }

    public void setLabelText(CharSequence labelText) {
        Intrinsics.m19859f(labelText, "labelText");
        LabelWrapper labelWrapper = this.labelWrapper;
        if (labelWrapper != null) {
            labelWrapper.m23493e(labelText);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructLEIT(Context context, AttributeSet attributeSet, @AttrRes int i9, @StyleRes int i10) {
        super(C6506f.f17066F, ContextExtensions2.m12043e(StyleExtensions.m295a(context, C6502b.f16924F), context, C6502b.f16930L), attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
        this.leitContainerLayoutId = C6505e.f17008D;
        this.labelTextViewId = C6505e.f17007C;
        this.editTextViewId = C6505e.f17044j;
    }
}
