package com.adguard.mobile.multikit.common.p274ui.view.construct;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p274ui.view.construct.wrapper.text.MiddleTextBlockWrapper;
import p016B6.InterfaceC0107a;
import p184U3.ColorStrategy;
import p334i4.CompactableView;
import p334i4.ConstructExtensions;
import p344j4.EndImage;
import p344j4.MiddleTextBlock;
import p344j4.StartImage;
import p362l2.C6502b;
import p362l2.C6506f;
import p362l2.C6509i;
import p374m4.ProgressWrapper;
import p376m6.Unit;
import p404p4.EndAnimationImageWrapper;
import p404p4.StartAnimationImageWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITIP.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B1\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\b\u0001\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010!J\u0019\u0010#\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u0010/\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u001cJ\u0019\u00103\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b3\u00100J\u0019\u00103\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b3\u00105J\u0019\u00103\u001a\u00020\u00132\b\b\u0001\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u001cJ\u0019\u00107\u001a\u00020\u00132\b\b\u0001\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\u001cJ\u0019\u00108\u001a\u00020\u00132\b\b\u0001\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u001cJ\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00132\b\b\u0001\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\u001cJ\u0017\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010\u001cJ\u0017\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010E\u001a\u00020\u00132\b\u0010D\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bE\u00100J\u0019\u0010E\u001a\u00020\u00132\b\u0010D\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\bE\u00105J\u0019\u0010E\u001a\u00020\u00132\b\b\u0001\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\bE\u0010\u001cJ\u0019\u0010F\u001a\u00020\u00132\b\b\u0001\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\bF\u0010\u001cJ\u0019\u0010G\u001a\u00020\u00132\b\b\u0001\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\bG\u0010\u001cJ\u0019\u0010H\u001a\u00020\u00132\b\b\u0001\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\bH\u0010\u001cJ\u0017\u0010I\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\bI\u0010<J\u0017\u0010J\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010\u001cJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bK\u0010CJ\u0017\u0010L\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\bL\u0010\u001cJ\u0019\u0010N\u001a\u00020\u00132\b\u0010M\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bN\u00100J\u0019\u0010N\u001a\u00020\u00132\b\b\u0001\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\bN\u0010\u001cJ\u0019\u0010N\u001a\u00020\u00132\b\u0010M\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\bN\u00105J\u0017\u0010O\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\bO\u0010\u001cJ\u0017\u0010P\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\bP\u0010\u001cJ\u0017\u0010Q\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\bQ\u0010\u001cJ\u0019\u0010S\u001a\u00020\u00132\b\b\u0001\u0010R\u001a\u00020\u000bH\u0016¢\u0006\u0004\bS\u0010\u001cJ\u0017\u0010T\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\bT\u0010<J\u0017\u0010U\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\bU\u0010\u001cJ\u0017\u0010V\u001a\u00020\u00132\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bV\u0010CJ\u0017\u0010W\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\bW\u0010\u001cJ\u0017\u0010Y\u001a\u00020\u00132\u0006\u0010X\u001a\u00020\u0011H\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00132\u0006\u0010X\u001a\u00020\u0011H\u0016¢\u0006\u0004\b[\u0010ZJ\u0017\u0010]\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u0011H\u0016¢\u0006\u0004\b]\u0010ZJ\u0017\u0010^\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u0011H\u0016¢\u0006\u0004\b^\u0010ZJ\u0017\u0010_\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u0011H\u0016¢\u0006\u0004\b_\u0010ZJ\u000f\u0010`\u001a\u00020\u0013H\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010b\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bb\u0010$J\u0019\u0010c\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bc\u0010$J\u0019\u0010d\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bd\u0010$J\u001f\u0010e\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\be\u0010\u0015J!\u0010f\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bf\u0010\u0019J\u0017\u0010g\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\bg\u0010\u001cJ\u0017\u0010h\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\bh\u0010\u001cJ\u0019\u0010h\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bh\u0010!J\u0019\u0010i\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bi\u00100J\u0017\u0010i\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\bi\u0010\u001cJ\u0019\u0010j\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bj\u0010$J\u001d\u0010k\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130)H\u0016¢\u0006\u0004\bk\u0010,J\u0017\u0010l\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\bl\u0010ZJ\u0017\u0010m\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\bm\u0010ZJ\u0017\u0010n\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\bn\u0010(J\u0017\u0010p\u001a\u00020\u00132\u0006\u0010o\u001a\u00020\u000bH\u0016¢\u0006\u0004\bp\u0010\u001cJ\u0017\u0010q\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\bq\u0010\u001cJ\u0017\u0010r\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\br\u0010\u001cJ!\u0010w\u001a\u00020\u00132\b\u0010t\u001a\u0004\u0018\u00010s2\u0006\u0010v\u001a\u00020uH\u0014¢\u0006\u0004\bw\u0010xJ+\u0010z\u001a\u00020\u00132\b\u0010y\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0004\bz\u0010{R\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008c\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Li4/a;", "Lj4/d;", "Lj4/c;", "Lj4/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "drawableId", "", "startAnimation", "Lm6/E;", "a", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "b", "(Landroid/graphics/drawable/Drawable;Z)V", "size", "setStartIconSize", "(I)V", "visibility", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "LU3/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LU3/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(LB6/a;)V", "", "text", "setStartIconTalkback", "(Ljava/lang/String;)V", "resId", "title", "setMiddleTitle", "", "(Ljava/lang/CharSequence;)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "setMiddleNoteCompoundStartIcon", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "setMiddleSummaryVisibility", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "f", "()V", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "e", DateTokenConverter.CONVERTER_KEY, "setEndIconVisibility", "setEndIconBackground", "setEndImageTalkback", "setEndIconCustomEnabled", "setEndIconClickListener", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "setEndIconTintByColorStrategy", "value", "setProgress", "setProgressColorByAttr", "setProgressBackgroundColorByAttr", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "j", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "Lp4/p;", "k", "Lp4/p;", "startImageViewWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lp4/g;", "m", "Lp4/g;", "endImageWrapper", "Lm4/d;", "n", "Lm4/d;", "progressWrapper", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConstructITIP extends ConstructBase implements CompactableView, StartImage, MiddleTextBlock, EndImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public MiddleTextBlockWrapper middleTextBlockWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public EndAnimationImageWrapper endImageWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ProgressWrapper progressWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP$a */
    /* JADX INFO: compiled from: ConstructITIP.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4398a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4398a(Object obj) {
            super(1, obj, ConstructITIP.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12251t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12251t(int i9) {
            return (AnimationView) ((ConstructITIP) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP$b */
    /* JADX INFO: compiled from: ConstructITIP.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4399b extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4399b(Object obj) {
            super(1, obj, ConstructITIP.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12252t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12252t(int i9) {
            return ((ConstructITIP) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP$c */
    /* JADX INFO: compiled from: ConstructITIP.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4400c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4400c(Object obj) {
            super(1, obj, ConstructITIP.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12253t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12253t(int i9) {
            return (AnimationView) ((ConstructITIP) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP$d */
    /* JADX INFO: compiled from: ConstructITIP.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4401d extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4401d(Object obj) {
            super(1, obj, ConstructITIP.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12254t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12254t(int i9) {
            return ((ConstructITIP) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP$e */
    /* JADX INFO: compiled from: ConstructITIP.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4402e extends Lambda implements InterfaceC0107a<Boolean> {
        public C4402e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITIP.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITIP(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    @Override // p344j4.StartImage
    /* JADX INFO: renamed from: a */
    public void mo12175a(@DrawableRes int drawableId, boolean startAnimation) {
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
    public void mo12167i(AttributeSet set, int defStyleAttr, @StyleRes int defStyleRes) {
        C4402e c4402e = new C4402e();
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] ConstructITIP = C6509i.f17252S;
        Intrinsics.m19858e(ConstructITIP, "ConstructITIP");
        int iM15618a = ConstructExtensions.m15618a(this, context, set, ConstructITIP, defStyleAttr, defStyleRes, C6509i.f17260T, C6502b.f16989w);
        StartAnimationImageWrapper.Companion companion = StartAnimationImageWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        this.startImageViewWrapper = companion.m23184a(context2, set, iM15618a, defStyleRes, new C4398a(this), c4402e);
        MiddleTextBlockWrapper.Companion companion2 = MiddleTextBlockWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics.m19858e(context3, "getContext(...)");
        this.middleTextBlockWrapper = companion2.m12377a(context3, set, iM15618a, defStyleRes, new C4399b(this), c4402e);
        EndAnimationImageWrapper.Companion companion3 = EndAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics.m19858e(context4, "getContext(...)");
        this.endImageWrapper = companion3.m23134a(context4, set, iM15618a, defStyleRes, new C4400c(this), c4402e);
        ProgressWrapper.Companion companion4 = ProgressWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics.m19858e(context5, "getContext(...)");
        this.progressWrapper = companion4.m21446a(context5, set, iM15618a, defStyleRes, new C4401d(this));
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: j */
    public void mo12168j(View.OnClickListener onClickListener, View v9) {
        Intrinsics.m19859f(v9, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v9);
        }
    }

    public void setEndIconBackground(int drawableId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            EndImage.a.m18842a(endAnimationImageWrapper, drawableId, false, 2, null);
        }
    }

    public void setEndIconClickListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23126H(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23127J(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23128K(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23129L(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23130M(colorStrategy);
        }
    }

    public void setEndIconVisibility(int visibility) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            EndImage.a.m18842a(endAnimationImageWrapper, visibility, false, 2, null);
        }
    }

    public void setEndImageTalkback(String text) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23133P(text);
        }
    }

    public void setMiddleNote(String noteText) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12352c0(noteText);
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

    public void setMiddleNoteLinkColorByAttr(@AttrRes int colorAttr) {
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

    public void setMiddleSummary(String summary) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12365p0(summary);
        }
    }

    public void setMiddleSummaryAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12366q0(allCaps);
        }
    }

    public void setMiddleSummaryColor(@ColorRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12367r0(color);
        }
    }

    public void setMiddleSummaryColorByAttr(@AttrRes int color) {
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

    public void setMiddleSummaryLinkColorByAttr(@AttrRes int color) {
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

    public void setMiddleTitle(String title) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12342B0(title);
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
    public void setMiddleTitleColor(@ColorRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitleColor(color);
        }
    }

    public void setMiddleTitleColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12343C0(color);
        }
    }

    public void setMiddleTitleCompoundEndIcon(@DrawableRes int drawableId) {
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

    public void setProgress(int value) {
        ProgressWrapper progressWrapper = this.progressWrapper;
        if (progressWrapper != null) {
            progressWrapper.m21443b(value);
        }
    }

    public void setProgressBackgroundColorByAttr(int color) {
        ProgressWrapper progressWrapper = this.progressWrapper;
        if (progressWrapper != null) {
            progressWrapper.m21444c(color);
        }
    }

    public void setProgressColorByAttr(int color) {
        ProgressWrapper progressWrapper = this.progressWrapper;
        if (progressWrapper != null) {
            progressWrapper.m21445d(color);
        }
    }

    public void setStartIconBackground(int drawableId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23175E(drawableId);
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

    public void setStartIconSize(@Px int size) {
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

    public /* synthetic */ ConstructITIP(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16991x : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    public void setEndIconBackground(Drawable iconBackground) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            EndImage.a.m18843b(endAnimationImageWrapper, iconBackground, false, 2, null);
        }
    }

    public void setEndImageTalkback(int resId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23132O(resId);
        }
    }

    public void setMiddleNote(@StringRes int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12350a0(resId);
        }
    }

    public void setMiddleSummary(CharSequence summary) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12364o0(summary);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitle(CharSequence title) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitle(title);
        }
    }

    public void setStartIconBackground(Drawable iconBackground) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23176F(iconBackground);
        }
    }

    public void setStartIconTalkback(int resId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23180J(resId);
        }
    }

    public void setMiddleNote(CharSequence noteText) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12351b0(noteText);
        }
    }

    public void setMiddleSummary(@StringRes int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12363n0(resId);
        }
    }

    public void setMiddleTitle(@StringRes int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12341A0(resId);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructITIP(Context context, AttributeSet attributeSet, int i9, @StyleRes int i10) {
        super(C6506f.f17063C, context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
    }
}
