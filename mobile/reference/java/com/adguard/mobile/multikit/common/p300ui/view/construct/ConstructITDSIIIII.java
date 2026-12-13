package com.adguard.mobile.multikit.common.p300ui.view.construct;

import android.content.Context;
import android.graphics.Rect;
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
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p300ui.view.construct.wrapper.text.MiddleTextBlockWrapper2;
import p235X4.ColorStrategy;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8500g;
import p363i3.C8503j;
import p431o5.CompactableView;
import p431o5.ConstructExtensions;
import p442p5.ActiveStartIcon;
import p442p5.FifthBottomImage;
import p442p5.FirstBottomImage;
import p442p5.FourthBottomImage;
import p442p5.MiddleTextBlock;
import p442p5.SecondBottomImage;
import p442p5.StartImage;
import p442p5.Switch;
import p442p5.ThirdBottomImage;
import p486t5.DivSwitchWrapper;
import p488t7.InterfaceC10177a;
import p497u5.FifthBottomAnimationImageWrapper;
import p497u5.FirstBottomAnimationImageWrapper;
import p497u5.FourthBottomAnimationImageWrapper;
import p497u5.SecondBottomAnimationImageWrapper;
import p497u5.StartAnimationImageWrapper;
import p497u5.ThirdBottomAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITDSIIIII.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000bB1\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u0019\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010\u001dJ\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b.\u0010\u0019J\u0019\u0010.\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b.\u0010\u001bJ\u0019\u0010.\u001a\u00020\u00172\b\b\u0001\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010\u001dJ\u0019\u0010/\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u001dJ\u0019\u00100\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010\u001dJ\u0019\u00101\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u0010\u001dJ\u0017\u00102\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b2\u0010$J\u0017\u00103\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u0010\u001dJ\u0017\u00104\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b4\u0010,J\u0019\u00106\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b6\u0010\u0019J\u0019\u00106\u001a\u00020\u00172\b\b\u0001\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b6\u0010\u001dJ\u0019\u00106\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b6\u0010\u001bJ\u0017\u00107\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010\u001dJ\u0017\u00108\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b8\u0010\u001dJ\u0017\u00109\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010\u001dJ\u0019\u0010;\u001a\u00020\u00172\b\b\u0001\u0010:\u001a\u00020\u0010H\u0016¢\u0006\u0004\b;\u0010\u001dJ\u0017\u0010<\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b<\u0010$J\u0017\u0010=\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b=\u0010\u001dJ\u0017\u0010>\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010\u001dJ\u0017\u0010?\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b?\u0010,J\u0017\u0010A\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bA\u0010\u001dJ\u0017\u0010D\u001a\u00020\u00172\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00172\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bF\u0010EJ!\u0010H\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bH\u0010IJ!\u0010L\u001a\u00020\u00172\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00172\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\u0010H\u0016¢\u0006\u0004\bS\u0010\u001dJ\u0017\u0010S\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\u0010H\u0016¢\u0006\u0004\bU\u0010\u001dJ\u0017\u0010U\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bU\u0010TJ\u0019\u0010W\u001a\u00020\u00172\b\u0010V\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bW\u0010\u0019J\u0017\u0010W\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\bW\u0010\u001dJ\u0017\u0010Y\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\u0010H\u0016¢\u0006\u0004\bY\u0010\u001dJ\u0017\u0010Z\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\u0010H\u0016¢\u0006\u0004\bZ\u0010\u001dJ\u0019\u0010\\\u001a\u00020\u00172\b\b\u0001\u0010[\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\\\u0010\u001dJ\u0017\u0010]\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\b]\u0010\u001dJ\u0017\u0010^\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b^\u0010\u001dJ\u0019\u0010^\u001a\u00020\u00172\b\u0010_\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\b^\u0010TJ\u0019\u0010a\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\ba\u0010bJ\u001d\u0010e\u001a\u00020\u00172\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00170cH\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020\u00172\b\u0010V\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bg\u0010\u0019J\u0017\u0010g\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\bg\u0010\u001dJ\u0017\u0010i\u001a\u00020\u00172\u0006\u0010h\u001a\u00020BH\u0016¢\u0006\u0004\bi\u0010EJ+\u0010l\u001a\u00020\u00172\u0006\u0010h\u001a\u00020B2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00170jH\u0016¢\u0006\u0004\bl\u0010mJ%\u0010n\u001a\u00020\u00172\u0014\u0010d\u001a\u0010\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u0017\u0018\u00010jH\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\u00172\u0006\u0010h\u001a\u00020BH\u0016¢\u0006\u0004\bp\u0010EJ\u000f\u0010q\u001a\u00020BH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u0017H\u0016¢\u0006\u0004\bs\u0010tJ\u0019\u0010v\u001a\u00020\u00172\b\u0010d\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\bv\u0010wJ\u0019\u0010x\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bx\u0010bJ!\u0010y\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\by\u0010IJ\u0017\u0010z\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bz\u0010\u001dJ\u0019\u0010{\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\b{\u0010bJ!\u0010|\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\b|\u0010IJ\u0017\u0010}\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\b}\u0010\u001dJ\u0019\u0010~\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\b~\u0010bJ!\u0010\u007f\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\b\u007f\u0010IJ\u0019\u0010\u0080\u0001\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u001dJ\u001b\u0010\u0081\u0001\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u0081\u0001\u0010bJ#\u0010\u0082\u0001\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0005\b\u0082\u0001\u0010IJ\u0019\u0010\u0083\u0001\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u0083\u0001\u0010\u001dJ\u001b\u0010\u0084\u0001\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u0084\u0001\u0010bJ#\u0010\u0085\u0001\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0005\b\u0085\u0001\u0010IJ\u0019\u0010\u0086\u0001\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u001dJ\u001b\u0010\u0087\u0001\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u0087\u0001\u0010bJ\u001a\u0010\u0089\u0001\u001a\u00020\u00172\u0007\u0010\u0088\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b\u0089\u0001\u0010EJ\u001a\u0010\u008a\u0001\u001a\u00020\u00172\u0007\u0010\u0088\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b\u008a\u0001\u0010EJ\u001a\u0010\u008b\u0001\u001a\u00020\u00172\u0007\u0010\u0088\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b\u008b\u0001\u0010EJ\u0011\u0010\u008c\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u008c\u0001\u0010tJ\u001b\u0010\u008d\u0001\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u008d\u0001\u0010bJ\u001b\u0010\u008e\u0001\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u008e\u0001\u0010bJ\u001b\u0010\u008f\u0001\u001a\u00020\u00172\b\u0010`\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u008f\u0001\u0010bJ\u0019\u0010\u0090\u0001\u001a\u00020\u00172\u0006\u0010`\u001a\u00020BH\u0016¢\u0006\u0005\b\u0090\u0001\u0010EJ'\u0010\u0094\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010u2\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0014¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J1\u0010\u0097\u0001\u001a\u00020\u00172\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0012\u001a\u00020\u0010H\u0014¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J0\u0010\u009d\u0001\u001a\u00020\u00172\u0007\u0010\u0099\u0001\u001a\u00020B2\u0007\u0010\u009a\u0001\u001a\u00020\u00102\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0014¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010¤\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010§\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010²\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010´\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010µ\u0001R\u001c\u0010º\u0001\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001¨\u0006»\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/j;", "Lp5/l;", "Lp5/m;", "Lp5/g;", "Lp5/k;", "Lp5/n;", "Lp5/h;", "Lp5/f;", "Lp5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Le7/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "iconId", "setActiveStartIcon", "(Landroid/graphics/drawable/Drawable;)V", "setNonActiveStartIcon", "text", "setSwitchTalkback", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "setStartIconTalkback", "checked", "setCheckedQuietly", "Lkotlin/Function1;", "onCheckChanged", "s", "(ZLkotlin/jvm/functions/Function1;)V", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "setChecked", "isChecked", "()Z", "toggle", "()V", "Landroid/view/View$OnClickListener;", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "setSwitchCustomEnabled", "e", "setFirstBottomIconVisibility", "setFirstBottomIconCustomEnabled", IntegerTokenConverter.CONVERTER_KEY, "setSecondBottomIconVisibility", "setSecondBottomIconCustomEnabled", "c", "setThirdBottomIconVisibility", "setThirdBottomIconCustomEnabled", "m", "setFourthBottomIconVisibility", "setFourthBottomIconCustomEnabled", "a", "setFifthBottomIconVisibility", "setFifthBottomIconCustomEnabled", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "l", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/p;", "Lu5/p;", "startImageViewWrapper", "Lt5/j;", "Lt5/j;", "divSwitchWrapper", "Lu5/k;", "n", "Lu5/k;", "firstBottomImageWrapper", "Lu5/o;", "o", "Lu5/o;", "secondBottomImageWrapper", "Lu5/q;", "Lu5/q;", "thirdBottomImageWrapper", "Lu5/l;", "Lu5/l;", "fourthBottomImageWrapper", "Lu5/j;", "r", "Lu5/j;", "fifthBottomImageWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructITDSIIIII extends ConstructBase implements CompactableView, MiddleTextBlock, StartImage, Switch, FirstBottomImage, SecondBottomImage, ThirdBottomImage, FourthBottomImage, FifthBottomImage, ActiveStartIcon {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DivSwitchWrapper divSwitchWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FirstBottomAnimationImageWrapper firstBottomImageWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public SecondBottomAnimationImageWrapper secondBottomImageWrapper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ThirdBottomAnimationImageWrapper thirdBottomImageWrapper;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public FourthBottomAnimationImageWrapper fourthBottomImageWrapper;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FifthBottomAnimationImageWrapper fifthBottomImageWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$a */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6965a extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6965a(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24288b(int i10) {
            return ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24288b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$b */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6966b extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6966b(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24289b(int i10) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24289b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$c */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6967c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6967c(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24290b(int i10) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24290b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$d */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6968d extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6968d(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24291b(int i10) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24291b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$e */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6969e extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6969e(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24292b(int i10) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24292b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$f */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6970f extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6970f(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24293b(int i10) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24293b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$g */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6971g extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6971g(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24294b(int i10) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24294b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$h */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6972h extends Lambda implements Function1<Drawable, Unit> {
        public C6972h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24295a(Drawable drawable) {
            StartAnimationImageWrapper startAnimationImageWrapper = ConstructITDSIIIII.this.startImageViewWrapper;
            if (startAnimationImageWrapper != null) {
                StartImage.a.m37261b(startAnimationImageWrapper, drawable, false, 2, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            m24295a(drawable);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$i */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6973i extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6973i(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24296b(int i10) {
            return ((ConstructITDSIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24296b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$j */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6974j extends Lambda implements InterfaceC10177a<Boolean> {
        public C6974j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITDSIIIII.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITDSIIIII(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // p442p5.FifthBottomImage
    /* JADX INFO: renamed from: a */
    public void mo24282a(@DrawableRes int drawableId, boolean startAnimation) {
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m38369K(drawableId, startAnimation);
        }
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: b */
    public void mo23412b(@DrawableRes int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23412b(drawableId, startAnimation);
        }
    }

    @Override // p442p5.ThirdBottomImage
    /* JADX INFO: renamed from: c */
    public void mo24283c(@DrawableRes int drawableId, boolean startAnimation) {
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m38369K(drawableId, startAnimation);
        }
    }

    @Override // p442p5.FirstBottomImage
    /* JADX INFO: renamed from: e */
    public void mo24284e(@DrawableRes int drawableId, boolean startAnimation) {
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m38369K(drawableId, startAnimation);
        }
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: g */
    public void mo23414g(Drawable icon, boolean startAnimation) {
        AnimationView iconView;
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23414g(icon, startAnimation);
            Unit unit = Unit.f31232a;
            DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
            if (divSwitchWrapper != null) {
                StartAnimationImageWrapper startAnimationImageWrapper2 = this.startImageViewWrapper;
                divSwitchWrapper.m38135w((startAnimationImageWrapper2 == null || (iconView = startAnimationImageWrapper2.getIconView()) == null) ? null : iconView.getDrawable());
            }
        }
    }

    @Override // p442p5.SecondBottomImage
    /* JADX INFO: renamed from: i */
    public void mo24285i(@DrawableRes int drawableId, boolean startAnimation) {
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m38369K(drawableId, startAnimation);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            return divSwitchWrapper.isChecked();
        }
        return false;
    }

    @Override // p442p5.MiddleTextBlock
    /* JADX INFO: renamed from: l */
    public void mo24175l() {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.mo24175l();
        }
    }

    @Override // p442p5.FourthBottomImage
    /* JADX INFO: renamed from: m */
    public void mo24286m(@DrawableRes int drawableId, boolean startAnimation) {
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m38369K(drawableId, startAnimation);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39335a(gainFocus, isEnabled());
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38173b(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C6974j c6974j = new C6974j();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructITDSIIIII = C8503j.f33510b0;
        Intrinsics3.m34266f(ConstructITDSIIIII, "ConstructITDSIIIII");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructITDSIIIII, defStyleAttr, defStyleRes, C8503j.f33518c0, C8495b.f33147n);
        MiddleTextBlockWrapper2.Companion companion = MiddleTextBlockWrapper2.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.middleTextBlockWrapper = companion.m24452a(context2, set, iM36311a, defStyleRes, new C6965a(this), c6974j);
        StartAnimationImageWrapper.Companion companion2 = StartAnimationImageWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.startImageViewWrapper = companion2.m38430a(context3, set, iM36311a, defStyleRes, new C6966b(this), c6974j);
        FirstBottomAnimationImageWrapper.Companion companion3 = FirstBottomAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.firstBottomImageWrapper = companion3.m38405a(context4, set, iM36311a, defStyleRes, new C6967c(this), c6974j);
        SecondBottomAnimationImageWrapper.Companion companion4 = SecondBottomAnimationImageWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        this.secondBottomImageWrapper = companion4.m38421a(context5, set, iM36311a, defStyleRes, new C6968d(this), c6974j);
        ThirdBottomAnimationImageWrapper.Companion companion5 = ThirdBottomAnimationImageWrapper.INSTANCE;
        Context context6 = getContext();
        Intrinsics3.m34266f(context6, "getContext(...)");
        this.thirdBottomImageWrapper = companion5.m38432a(context6, set, iM36311a, defStyleRes, new C6969e(this), c6974j);
        FourthBottomAnimationImageWrapper.Companion companion6 = FourthBottomAnimationImageWrapper.INSTANCE;
        Context context7 = getContext();
        Intrinsics3.m34266f(context7, "getContext(...)");
        this.fourthBottomImageWrapper = companion6.m38407a(context7, set, iM36311a, defStyleRes, new C6970f(this), c6974j);
        FifthBottomAnimationImageWrapper.Companion companion7 = FifthBottomAnimationImageWrapper.INSTANCE;
        Context context8 = getContext();
        Intrinsics3.m34266f(context8, "getContext(...)");
        this.fifthBottomImageWrapper = companion7.m38403a(context8, set, iM36311a, defStyleRes, new C6971g(this), c6974j);
        DivSwitchWrapper.Companion companion8 = DivSwitchWrapper.INSTANCE;
        Context context9 = getContext();
        Intrinsics3.m34266f(context9, "getContext(...)");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        this.divSwitchWrapper = companion8.m38139a(context9, set, iM36311a, defStyleRes, startAnimationImageWrapper != null ? startAnimationImageWrapper.getIcon() : null, new C6972h(), new C6973i(this), c6974j);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m24287s(boolean checked, Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38179l(checked, onCheckChanged);
        }
    }

    @Override // p442p5.ActiveStartIcon
    public void setActiveStartIcon(int iconId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38133t(getContext().getDrawable(iconId));
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setChecked(checked);
        }
    }

    @Override // p442p5.Switch
    public void setCheckedQuietly(boolean checked) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setCheckedQuietly(checked);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39344i(enabled);
        }
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo38126h(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38365w(enabled);
        }
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m38365w(enabled);
        }
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m38365w(enabled);
        }
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m38365w(enabled);
        }
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m38365w(enabled);
        }
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m38365w(enabled);
        }
    }

    public void setFifthBottomIconCustomEnabled(Boolean enabled) {
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m38370L(enabled);
        }
    }

    public void setFifthBottomIconVisibility(int visibility) {
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m38371M(visibility);
        }
    }

    public void setFirstBottomIconCustomEnabled(Boolean enabled) {
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m38370L(enabled);
        }
    }

    public void setFirstBottomIconVisibility(int visibility) {
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m38371M(visibility);
        }
    }

    public void setFourthBottomIconCustomEnabled(Boolean enabled) {
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m38370L(enabled);
        }
    }

    public void setFourthBottomIconVisibility(int visibility) {
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m38371M(visibility);
        }
    }

    public void setMiddleNote(String noteText) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24429e0(noteText);
        }
    }

    public void setMiddleNoteAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24430f0(allCaps);
        }
    }

    public void setMiddleNoteColor(int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24431g0(color);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNoteColorByAttr(int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleNoteColorByAttr(color);
        }
    }

    public void setMiddleNoteCompoundStartIcon(int drawableId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24432h0(drawableId);
        }
    }

    public void setMiddleNoteCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24433i0(enabled);
        }
    }

    public void setMiddleNoteEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24434j0(ellipsize);
        }
    }

    public void setMiddleNoteLinkColor(int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24435k0(color);
        }
    }

    public void setMiddleNoteLinkColorByAttr(@AttrRes int colorAttr) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24436l0(colorAttr);
        }
    }

    public void setMiddleNoteMaxLines(int maxLines) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24437m0(maxLines);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNoteMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleNoteMovementMethod(method);
        }
    }

    public void setMiddleSummary(String summary) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24439o0(summary);
        }
    }

    public void setMiddleSummaryAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24440p0(allCaps);
        }
    }

    public void setMiddleSummaryColor(@ColorRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24441q0(color);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummaryColorByAttr(color);
        }
    }

    public void setMiddleSummaryCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24442r0(enabled);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummaryEllipsize(ellipsize);
        }
    }

    public void setMiddleSummaryLinkColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24443s0(color);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryMaxLines(int maxLines) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummaryMaxLines(maxLines);
        }
    }

    public void setMiddleSummaryMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24444t0(method);
        }
    }

    public void setMiddleSummarySingleLine(boolean state) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24445u0(state);
        }
    }

    public void setMiddleSummaryVisibility(int visibility) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24446v0(visibility);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(String title) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitle(title);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitleAllCaps(allCaps);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleColor(@ColorRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitleColor(color);
        }
    }

    public void setMiddleTitleColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24449y0(color);
        }
    }

    public void setMiddleTitleCompoundEndIcon(@DrawableRes int drawableId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24450z0(drawableId);
        }
    }

    public void setMiddleTitleCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24423A0(enabled);
        }
    }

    public void setMiddleTitleEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24424B0(ellipsize);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleMaxLines(int maxLines) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitleMaxLines(maxLines);
        }
    }

    public void setMiddleTitleMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24425C0(method);
        }
    }

    public void setMiddleTitleSingleLine(boolean state) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24426D0(state);
        }
    }

    @Override // p442p5.ActiveStartIcon
    public void setNonActiveStartIcon(int iconId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38136x(getContext().getDrawable(iconId));
        }
    }

    @Override // p442p5.Switch
    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setOnSwitchCheckedChangeListener(listener);
        }
    }

    public void setOnSwitchClickListener(View.OnClickListener listener) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo38128j(listener);
        }
    }

    public void setSecondBottomIconCustomEnabled(Boolean enabled) {
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m38370L(enabled);
        }
    }

    public void setSecondBottomIconVisibility(int visibility) {
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m38371M(visibility);
        }
    }

    public void setStartIconBackground(int drawableId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38423K(drawableId);
        }
    }

    public void setStartIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38425M(listener);
        }
    }

    public void setStartIconCustomEnabled(Boolean enabled) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38426N(enabled);
        }
    }

    public void setStartIconSize(@Px int size) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38427O(size);
        }
    }

    public void setStartIconTalkback(String text) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38429Q(text);
        }
    }

    @Override // p442p5.StartImage
    public void setStartIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.setStartIconTintByColorStrategy(colorStrategy);
        }
    }

    @Override // p442p5.StartImage
    public void setStartIconVisibility(int visibility) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.setStartIconVisibility(visibility);
        }
    }

    public void setSwitchCustomEnabled(Boolean enabled) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo38129k(enabled);
        }
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(String text) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setSwitchTalkback(text);
        }
    }

    public void setThirdBottomIconCustomEnabled(Boolean enabled) {
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m38370L(enabled);
        }
    }

    public void setThirdBottomIconVisibility(int visibility) {
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m38371M(visibility);
        }
    }

    @Override // p442p5.Switch
    public void setThumbTintListColorByAttribute(int attrId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setThumbTintListColorByAttribute(attrId);
        }
    }

    @Override // p442p5.Switch
    public void setTrackTintListColorByAttribute(int attrId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setTrackTintListColorByAttribute(attrId);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.toggle();
        }
    }

    public /* synthetic */ ConstructITDSIIIII(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33150o : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setActiveStartIcon(Drawable icon) {
        Intrinsics3.m34267g(icon, "icon");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38133t(icon);
        }
    }

    public void setMiddleNote(@StringRes int resId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24428d0(resId);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummary(CharSequence summary) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummary(summary);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(CharSequence title) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitle(title);
        }
    }

    public void setNonActiveStartIcon(Drawable icon) {
        Intrinsics3.m34267g(icon, "icon");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38136x(icon);
        }
    }

    public void setStartIconBackground(Drawable iconBackground) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38424L(iconBackground);
        }
    }

    public void setStartIconTalkback(int resId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38428P(resId);
        }
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(int resId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setSwitchTalkback(resId);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNote(CharSequence noteText) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleNote(noteText);
        }
    }

    public void setMiddleSummary(@StringRes int resId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24438n0(resId);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(@StringRes int resId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitle(resId);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructITDSIIIII(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33261O, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
