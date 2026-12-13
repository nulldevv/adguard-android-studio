package com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase;
import com.adguard.mobile.multikit.common.p274ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p274ui.view.construct.wrapper.text.MiddleTextBlockWrapper;
import com.google.android.material.materialswitch.MaterialSwitch;
import p016B6.InterfaceC0107a;
import p184U3.ColorStrategy;
import p344j4.MiddleTextBlock;
import p344j4.StartImage;
import p362l2.C6502b;
import p362l2.C6506f;
import p374m4.TvSwitchWrapper;
import p376m6.Unit;
import p404p4.StartAnimationImageWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TvConstructITS.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B1\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\b\b\u0003\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010!J\u0019\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b\u001e\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010!J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010!J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010!J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b1\u00100J\u0019\u00102\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b2\u00100J\u0017\u00103\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010!J\u0017\u00105\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010!J\u0017\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010!J\u0017\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b=\u0010\u001fJ\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010!J\u0019\u0010=\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b=\u0010#J\u0017\u0010>\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b>\u0010\u001bJ\u0017\u0010?\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010!J\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010!J\u0017\u0010A\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\bA\u0010.J\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010!J\u0017\u0010C\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010!J\u0017\u0010D\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bD\u0010;J\u0017\u0010F\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u0018H\u0016¢\u0006\u0004\bF\u0010\u001bJ\u0017\u0010H\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u0010!J\u0019\u0010J\u001a\u00020\u000f2\b\u0010I\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bJ\u0010\u001fJ\u0017\u0010J\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\bJ\u0010!J\u0019\u0010J\u001a\u00020\u000f2\b\u0010I\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\bJ\u0010#J\u0017\u0010K\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\bK\u0010\u001bJ\u0017\u0010L\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010!J\u0017\u0010M\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010!J\u0017\u0010N\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\bN\u0010!J\u0017\u0010O\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\bO\u0010.J\u000f\u0010P\u001a\u00020\u000fH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\bR\u0010!J\u0017\u0010S\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bS\u0010;J\u0017\u0010T\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u0018H\u0016¢\u0006\u0004\bT\u0010\u001bJ!\u0010X\u001a\u00020\u000f2\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010W\u001a\u00020\u0018H\u0016¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\t2\u0006\u0010W\u001a\u00020\u0018H\u0016¢\u0006\u0004\bZ\u0010[J\u0019\u0010]\u001a\u00020\u000f2\b\u0010\\\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010_\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b_\u00100J\u0017\u0010]\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b]\u0010!J\u0017\u0010a\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\tH\u0016¢\u0006\u0004\ba\u0010!J\u0017\u0010b\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\tH\u0016¢\u0006\u0004\bb\u0010!J\u0017\u0010e\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\be\u0010fJ\u001d\u0010i\u001a\u00020\u000f2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u000f0gH\u0016¢\u0006\u0004\bi\u0010jJ\u0019\u0010l\u001a\u00020\u000f2\b\u0010k\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\bl\u0010#J\u0017\u0010l\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\bl\u0010!J\u000f\u0010m\u001a\u00020\u0018H\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020\u000f2\u0006\u0010o\u001a\u00020\u0018H\u0016¢\u0006\u0004\bp\u0010\u001bJ\u0017\u0010r\u001a\u00020\u000f2\u0006\u0010q\u001a\u00020\u0018H\u0016¢\u0006\u0004\br\u0010\u001bJ%\u0010t\u001a\u00020\u000f2\u0014\u0010h\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f\u0018\u00010sH\u0016¢\u0006\u0004\bt\u0010uJ\u0019\u0010v\u001a\u00020\u000f2\b\u0010h\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bv\u0010wJ\u0019\u0010x\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bx\u00100J\u0017\u0010y\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\by\u0010!J\u0019\u0010y\u001a\u00020\u000f2\b\u0010k\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\by\u0010#J\u0017\u0010{\u001a\u00020\u000f2\u0006\u0010z\u001a\u00020\tH\u0016¢\u0006\u0004\b{\u0010!J\u0017\u0010|\u001a\u00020\u000f2\u0006\u0010z\u001a\u00020\tH\u0016¢\u0006\u0004\b|\u0010!J+\u0010~\u001a\u00020\u000f2\u0006\u0010q\u001a\u00020\u00182\u0012\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f0sH\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0080\u0001\u0010QJ0\u0010\u0085\u0001\u001a\u00020\u000f2\u0007\u0010\u0081\u0001\u001a\u00020\u00182\u0007\u0010\u0082\u0001\u001a\u00020\t2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lj4/d;", "Lj4/c;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "set", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "j", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "", "enabled", "setEnabled", "(Z)V", "", "noteText", "setMiddleNote", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", "", "(Ljava/lang/String;)V", "allCaps", "setMiddleNoteAllCaps", TypedValues.Custom.S_COLOR, "setMiddleNoteColor", "setMiddleNoteColorByAttr", "drawableId", "setMiddleNoteCompoundStartIcon", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleNoteEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "setMiddleTitleCustomEnabled", "(Ljava/lang/Boolean;)V", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "maxLines", "setMiddleNoteMaxLines", "Landroid/text/method/MovementMethod;", "method", "setMiddleNoteMovementMethod", "(Landroid/text/method/MovementMethod;)V", "summary", "setMiddleSummary", "setMiddleSummaryAllCaps", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryEllipsize", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMaxLines", "setMiddleSummaryMovementMethod", "state", "setMiddleSummarySingleLine", "visibility", "setMiddleSummaryVisibility", "title", "setMiddleTitle", "setMiddleTitleAllCaps", "setMiddleTitleColor", "setMiddleTitleColorByAttr", "setMiddleTitleCompoundEndIcon", "setMiddleTitleEllipsize", "f", "()V", "setMiddleTitleMaxLines", "setMiddleTitleMovementMethod", "setMiddleTitleSingleLine", "Landroid/graphics/drawable/Drawable;", "icon", "startAnimation", "b", "(Landroid/graphics/drawable/Drawable;Z)V", "a", "(IZ)V", "iconBackground", "setStartIconBackground", "(Landroid/graphics/drawable/Drawable;)V", "setStartIconCustomEnabled", "size", "setStartIconSize", "setStartIconVisibility", "LU3/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LU3/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(LB6/a;)V", "text", "setStartIconTalkback", "isChecked", "()Z", "p0", "setChecked", "checked", "setCheckedQuietly", "Lkotlin/Function1;", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "setSwitchCustomEnabled", "setSwitchTalkback", "attrId", "setThumbTintListColorByAttribute", "setTrackTintListColorByAttribute", "onCheckChanged", "k", "(ZLkotlin/jvm/functions/Function1;)V", "toggle", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lp4/p;", "Lp4/p;", "startImageViewWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lm4/f;", "m", "Lm4/f;", "tvSwitchWrapper", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvConstructITS extends ConstructBase implements StartImage, MiddleTextBlock, Checkable {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public MiddleTextBlockWrapper middleTextBlockWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TvSwitchWrapper tvSwitchWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS$a */
    /* JADX INFO: compiled from: TvConstructITS.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4441a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4441a(Object obj) {
            super(1, obj, TvConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12306t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12306t(int i9) {
            return (AnimationView) ((TvConstructITS) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS$b */
    /* JADX INFO: compiled from: TvConstructITS.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4442b extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4442b(Object obj) {
            super(1, obj, TvConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12307t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12307t(int i9) {
            return ((TvConstructITS) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS$c */
    /* JADX INFO: compiled from: TvConstructITS.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4443c extends FunctionReferenceImpl implements Function1<Integer, MaterialSwitch> {
        public C4443c(Object obj) {
            super(1, obj, TvConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ MaterialSwitch invoke(Integer num) {
            return m12308t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final MaterialSwitch m12308t(int i9) {
            return (MaterialSwitch) ((TvConstructITS) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS$d */
    /* JADX INFO: compiled from: TvConstructITS.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4444d extends Lambda implements InterfaceC0107a<Boolean> {
        public C4444d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(TvConstructITS.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TvConstructITS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    @Override // p344j4.StartImage
    /* JADX INFO: renamed from: a */
    public void mo12175a(int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo12175a(drawableId, startAnimation);
        }
    }

    @Override // p344j4.StartImage
    /* JADX INFO: renamed from: b */
    public void mo12176b(Drawable icon, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo12176b(icon, startAnimation);
        }
    }

    @Override // p344j4.MiddleTextBlock
    /* JADX INFO: renamed from: f */
    public void mo12179f() {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.mo12179f();
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: i */
    public void mo12167i(AttributeSet set, int defStyleAttr, int defStyleRes) {
        C4444d c4444d = new C4444d();
        StartAnimationImageWrapper.Companion companion = StartAnimationImageWrapper.INSTANCE;
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        this.startImageViewWrapper = companion.m23184a(context, set, defStyleAttr, defStyleRes, new C4441a(this), c4444d);
        MiddleTextBlockWrapper.Companion companion2 = MiddleTextBlockWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        this.middleTextBlockWrapper = companion2.m12377a(context2, set, defStyleAttr, defStyleRes, new C4442b(this), c4444d);
        TvSwitchWrapper.Companion companion3 = TvSwitchWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics.m19858e(context3, "getContext(...)");
        this.tvSwitchWrapper = companion3.m21467a(context3, set, defStyleAttr, defStyleRes, new C4443c(this), c4444d);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            return tvSwitchWrapper.isChecked();
        }
        return false;
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: j */
    public void mo12168j(View.OnClickListener onClickListener, View v9) {
        Intrinsics.m19859f(v9, "v");
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.toggle();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m12305k(boolean checked, Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics.m19859f(onCheckChanged, "onCheckChanged");
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21466r(checked, onCheckChanged);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m23424a(gainFocus, isEnabled());
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21454e(gainFocus, isEnabled());
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean p9) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper == null) {
            return;
        }
        tvSwitchWrapper.setChecked(p9);
    }

    public void setCheckedQuietly(boolean checked) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21456g(checked);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23111q(enabled);
        }
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m23431i(enabled);
        }
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21457h(enabled);
        }
    }

    public void setMiddleNote(CharSequence noteText) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12351b0(noteText);
        }
    }

    public void setMiddleNoteAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12353d0(allCaps);
        }
    }

    public void setMiddleNoteColor(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12354e0(color);
        }
    }

    public void setMiddleNoteColorByAttr(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12355f0(color);
        }
    }

    public void setMiddleNoteCompoundStartIcon(int drawableId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12356g0(drawableId);
        }
    }

    public void setMiddleNoteCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12357h0(enabled);
        }
    }

    public void setMiddleNoteEllipsize(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12358i0(ellipsize);
        }
    }

    public void setMiddleNoteLinkColor(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12359j0(color);
        }
    }

    public void setMiddleNoteLinkColorByAttr(int colorAttr) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12360k0(colorAttr);
        }
    }

    public void setMiddleNoteMaxLines(int maxLines) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12361l0(maxLines);
        }
    }

    public void setMiddleNoteMovementMethod(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12362m0(method);
        }
    }

    public void setMiddleSummary(CharSequence summary) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12364o0(summary);
        }
    }

    public void setMiddleSummaryAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12366q0(allCaps);
        }
    }

    public void setMiddleSummaryColor(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12367r0(color);
        }
    }

    public void setMiddleSummaryColorByAttr(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12368s0(color);
        }
    }

    public void setMiddleSummaryCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12369t0(enabled);
        }
    }

    public void setMiddleSummaryEllipsize(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12370u0(ellipsize);
        }
    }

    public void setMiddleSummaryLinkColorByAttr(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12371v0(color);
        }
    }

    public void setMiddleSummaryMaxLines(int maxLines) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12372w0(maxLines);
        }
    }

    public void setMiddleSummaryMovementMethod(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12373x0(method);
        }
    }

    public void setMiddleSummarySingleLine(boolean state) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12374y0(state);
        }
    }

    public void setMiddleSummaryVisibility(int visibility) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12375z0(visibility);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitle(CharSequence title) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitle(title);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitleAllCaps(allCaps);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleColor(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitleColor(color);
        }
    }

    public void setMiddleTitleColorByAttr(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12343C0(color);
        }
    }

    public void setMiddleTitleCompoundEndIcon(int drawableId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12344D0(drawableId);
        }
    }

    public void setMiddleTitleCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12345E0(enabled);
        }
    }

    public void setMiddleTitleEllipsize(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12346F0(ellipsize);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleMaxLines(int maxLines) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitleMaxLines(maxLines);
        }
    }

    public void setMiddleTitleMovementMethod(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12347G0(method);
        }
    }

    public void setMiddleTitleSingleLine(boolean state) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12348H0(state);
        }
    }

    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21459k(listener);
        }
    }

    public void setOnSwitchClickListener(View.OnClickListener listener) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21460l(listener);
        }
    }

    public void setStartIconBackground(Drawable iconBackground) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23176F(iconBackground);
        }
    }

    public void setStartIconClickListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23177G(listener);
        }
    }

    public void setStartIconCustomEnabled(Boolean enabled) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23178H(enabled);
        }
    }

    public void setStartIconSize(int size) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23179I(size);
        }
    }

    public void setStartIconTalkback(String text) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23181K(text);
        }
    }

    public void setStartIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23182L(colorStrategy);
        }
    }

    public void setStartIconVisibility(int visibility) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23183M(visibility);
        }
    }

    public void setSwitchCustomEnabled(Boolean enabled) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21461m(enabled);
        }
    }

    public void setSwitchTalkback(int resId) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21462n(resId);
        }
    }

    public void setThumbTintListColorByAttribute(int attrId) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21464p(attrId);
        }
    }

    public void setTrackTintListColorByAttribute(int attrId) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21465q(attrId);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.toggle();
        }
    }

    public /* synthetic */ TvConstructITS(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16942X : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    public void setMiddleNote(int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12350a0(resId);
        }
    }

    public void setMiddleSummary(int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12363n0(resId);
        }
    }

    public void setMiddleTitle(int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12341A0(resId);
        }
    }

    public void setStartIconBackground(int drawableId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23175E(drawableId);
        }
    }

    public void setStartIconTalkback(int resId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23180J(resId);
        }
    }

    public void setSwitchTalkback(String text) {
        TvSwitchWrapper tvSwitchWrapper = this.tvSwitchWrapper;
        if (tvSwitchWrapper != null) {
            tvSwitchWrapper.m21463o(text);
        }
    }

    public void setMiddleNote(String noteText) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12352c0(noteText);
        }
    }

    public void setMiddleSummary(String summary) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12365p0(summary);
        }
    }

    public void setMiddleTitle(String title) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12342B0(title);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvConstructITS(Context context, AttributeSet attributeSet, @AttrRes int i9, @StyleRes int i10) {
        super(C6506f.f17071K, context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
    }
}
