package com.adguard.android.p298ui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase;
import p235X4.ColorStrategy;
import p315e.C7986b;
import p315e.C7991g;
import p323e7.Unit;
import p442p5.Edit;
import p442p5.EndImage;
import p442p5.MiddleImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p497u5.EndAnimationImageWrapper;
import p497u5.MiddleAnimationImageWrapper;
import p497u5.StartAnimationImageWrapper;
import p508v5.EditWrapper;
import p538y3.StyleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructIEII.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010 J\u0019\u0010\"\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u001bJ\u0019\u0010-\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b-\u00100J\u0017\u00102\u001a\u00020\u00122\u0006\u0010/\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00122\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u001bJ\u0017\u00107\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010)\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010)\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010;J\u0019\u0010>\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b>\u0010?J-\u0010C\u001a\u0004\u0018\u00010=2\u001a\u0010B\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010A\u0012\u0004\u0012\u00020\u00100@H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u0011\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bJ\u0010KJ\u0011\u0010L\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bL\u0010MJ\u0011\u0010N\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\bN\u0010OJ\u0011\u0010P\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00122\u0006\u0010R\u001a\u000201H\u0016¢\u0006\u0004\bS\u00103J\u0017\u0010S\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010\u001bJ\u0019\u0010T\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bT\u0010#J\u000f\u0010U\u001a\u00020\u0012H\u0016¢\u0006\u0004\bU\u0010VJ\u001f\u0010W\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bW\u0010\u0014J\u0017\u0010X\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\bX\u0010\u001bJ\u0017\u0010Y\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\bY\u0010\u001bJ\u0019\u0010Y\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bY\u0010 J\u0019\u0010Z\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bZ\u0010#J\u001d\u0010[\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120(H\u0016¢\u0006\u0004\b[\u0010+J\u0017\u0010\\\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b\\\u0010\u001bJ\u0019\u0010\\\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b\\\u00100J\u001f\u0010]\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b]\u0010\u0014J!\u0010^\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b^\u0010\u0018J\u0017\u0010_\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b_\u0010\u001bJ\u001d\u0010`\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120(H\u0016¢\u0006\u0004\b`\u0010+J\u0017\u0010a\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\ba\u0010\u001bJ\u0019\u0010a\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\ba\u0010 J\u0019\u0010b\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\bb\u00100J\u0017\u0010b\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\bb\u0010\u001bJ\u0019\u0010c\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bc\u0010#J\u0017\u0010d\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\bd\u00108J\u0017\u0010e\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\be\u00108J\u0017\u0010f\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bf\u0010'J\u0017\u0010g\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\bg\u00108J)\u0010i\u001a\u00020\u00122\b\u0010h\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0004\bi\u0010jJ!\u0010o\u001a\u00020\u00122\b\u0010l\u001a\u0004\u0018\u00010k2\u0006\u0010n\u001a\u00020mH\u0014¢\u0006\u0004\bo\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010rR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018F¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lp5/l;", "Lp5/c;", "Lp5/i;", "Lp5/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "drawableId", "", "startAnimation", "Le7/E;", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "size", "setStartIconSize", "(I)V", "visibility", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "resId", "setStartIconTalkback", "", "text", "(Ljava/lang/String;)V", "", "setText", "(Ljava/lang/CharSequence;)V", "type", "setInputType", "singleLine", "setSingleLine", "(Z)V", "Landroid/text/TextWatcher;", "k", "(Landroid/text/TextWatcher;)V", "r", "Landroid/widget/TextView$OnEditorActionListener;", "setOnEditorActionListener", "(Landroid/widget/TextView$OnEditorActionListener;)V", "Lkotlin/Function2;", "Landroid/view/KeyEvent;", "block", "t", "(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener;", "Landroid/text/method/TransformationMethod;", "method", "setTransformationMethod", "(Landroid/text/method/TransformationMethod;)V", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "getTrimmedText", "()Ljava/lang/String;", "getTrimmedTextAsCharSequence", "()Ljava/lang/CharSequence;", "getTransformationMethod", "()Landroid/text/method/TransformationMethod;", "hint", "setHint", "setEditCustomEnabled", "s", "()V", "f", "setMiddleIconVisibility", "setMiddleIconBackground", "setMiddleIconCustomEnabled", "setMiddleIconClickListener", "setMiddleIconTalkback", "j", "h", "setEndIconVisibility", "setEndIconClickListener", "setEndIconBackground", "setEndImageTalkback", "setEndIconCustomEnabled", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "setEndIconTintByColorStrategy", "setEnabled", "set", "p", "(Landroid/util/AttributeSet;II)V", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "Lu5/p;", "Lu5/p;", "startImageWrapper", "Lv5/d;", "l", "Lv5/d;", "editWrapper", "Lu5/n;", "m", "Lu5/n;", "middleImageWrapper", "Lu5/g;", "n", "Lu5/g;", "endImageWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "getEditTextView", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "editTextView", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructIEII extends ConstructBase implements StartImage, Edit, MiddleImage, EndImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public EditWrapper editWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public MiddleAnimationImageWrapper middleImageWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public EndAnimationImageWrapper endImageWrapper;

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructIEII$a */
    /* JADX INFO: compiled from: ConstructIEII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6639a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6639a(Object obj) {
            super(1, obj, ConstructIEII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m23423b(int i10) {
            return (AnimationView) ((ConstructIEII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m23423b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructIEII$b */
    /* JADX INFO: compiled from: ConstructIEII.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6640b extends Lambda implements Function1<ConstructEditText, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C6640b f24735e = new C6640b();

        public C6640b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23424a(ConstructEditText it) {
            Intrinsics3.m34267g(it, "it");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m23424a(constructEditText);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructIEII$c */
    /* JADX INFO: compiled from: ConstructIEII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6641c extends FunctionReferenceImpl implements Function1<Integer, ConstructEditText> {
        public C6641c(Object obj) {
            super(1, obj, ConstructIEII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final ConstructEditText m23425b(int i10) {
            return (ConstructEditText) ((ConstructIEII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ConstructEditText invoke(Integer num) {
            return m23425b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructIEII$d */
    /* JADX INFO: compiled from: ConstructIEII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6642d extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6642d(Object obj) {
            super(1, obj, ConstructIEII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m23426b(int i10) {
            return (AnimationView) ((ConstructIEII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m23426b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructIEII$e */
    /* JADX INFO: compiled from: ConstructIEII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6643e extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6643e(Object obj) {
            super(1, obj, ConstructIEII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m23427b(int i10) {
            return (AnimationView) ((ConstructIEII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m23427b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.view.ConstructIEII$f */
    /* JADX INFO: compiled from: ConstructIEII.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6644f extends Lambda implements InterfaceC10177a<Boolean> {
        public C6644f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructIEII.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructIEII(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: b */
    public void mo23412b(int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23412b(drawableId, startAnimation);
        }
    }

    @Override // p442p5.MiddleImage
    /* JADX INFO: renamed from: f */
    public void mo23413f(int drawableId, boolean startAnimation) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.mo23413f(drawableId, startAnimation);
        }
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: g */
    public void mo23414g(Drawable icon, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23414g(icon, startAnimation);
        }
    }

    public final ConstructEditText getEditTextView() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.getEditTextView();
        }
        return null;
    }

    public boolean getHasInput() {
        return Edit.a.m37251a(this);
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
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo23415h(icon, startAnimation);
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
    public void mo23418p(AttributeSet set, int defStyleAttr, int defStyleRes) {
        C6644f c6644f = new C6644f();
        StartAnimationImageWrapper.Companion companion = StartAnimationImageWrapper.INSTANCE;
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        this.startImageWrapper = companion.m38430a(context, set, defStyleAttr, defStyleRes, new C6639a(this), c6644f);
        EditWrapper.Companion companion2 = EditWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.editWrapper = companion2.m39400a(context2, set, defStyleAttr, defStyleRes, C6640b.f24735e, new C6641c(this), c6644f);
        MiddleAnimationImageWrapper.Companion companion3 = MiddleAnimationImageWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.middleImageWrapper = companion3.m38419a(context3, set, defStyleAttr, defStyleRes, new C6642d(this), c6644f);
        EndAnimationImageWrapper.Companion companion4 = EndAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.endImageWrapper = companion4.m38383a(context4, set, defStyleAttr, defStyleRes, new C6643e(this), c6644f);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m23420r(TextWatcher listener) {
        Intrinsics3.m34267g(listener, "listener");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39387m(listener);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m23421s() {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39388n();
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
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38365w(enabled);
        }
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39390p(enabled);
        }
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38365w(enabled);
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38365w(enabled);
        }
    }

    public void setEndIconBackground(int drawableId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38374L(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38376N(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38377P(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38378Q(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38379R(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38380S(colorStrategy);
        }
    }

    @Override // p442p5.EndImage
    public void setEndIconVisibility(int visibility) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.setEndIconVisibility(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38382U(text);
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

    public void setMiddleIconBackground(int drawableId) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38412K(drawableId);
        }
    }

    public void setMiddleIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38414M(listener);
        }
    }

    public void setMiddleIconCustomEnabled(Boolean enabled) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38415N(enabled);
        }
    }

    public void setMiddleIconTalkback(int resId) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38416O(resId);
        }
    }

    public void setMiddleIconVisibility(int visibility) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38418Q(visibility);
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

    public void setStartIconBackground(int drawableId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38423K(drawableId);
        }
    }

    public void setStartIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38425M(listener);
        }
    }

    public void setStartIconCustomEnabled(Boolean enabled) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38426N(enabled);
        }
    }

    public void setStartIconSize(int size) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38427O(size);
        }
    }

    public void setStartIconTalkback(int resId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38428P(resId);
        }
    }

    @Override // p442p5.StartImage
    public void setStartIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.setStartIconTintByColorStrategy(colorStrategy);
        }
    }

    @Override // p442p5.StartImage
    public void setStartIconVisibility(int visibility) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.setStartIconVisibility(visibility);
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
    public TextView.OnEditorActionListener m23422t(Function2<? super Integer, ? super KeyEvent, Boolean> block) {
        Intrinsics3.m34267g(block, "block");
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            return editWrapper.m39394t(block);
        }
        return null;
    }

    public /* synthetic */ ConstructIEII(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C7986b.f27283d : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setEndIconBackground(Drawable iconBackground) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38375M(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38381T(resId);
        }
    }

    public void setHint(int hint) {
        EditWrapper editWrapper = this.editWrapper;
        if (editWrapper != null) {
            editWrapper.m39391q(hint);
        }
    }

    public void setMiddleIconBackground(Drawable iconBackground) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38413L(iconBackground);
        }
    }

    public void setMiddleIconTalkback(String text) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38417P(text);
        }
    }

    public void setStartIconBackground(Drawable iconBackground) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38424L(iconBackground);
        }
    }

    public void setStartIconTalkback(String text) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38429Q(text);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructIEII(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C7991g.f28447v5, ContextExtensions2.m23985e(StyleExtensions.m40393a(context, C7986b.f27283d), context, C7986b.f27295p), attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
