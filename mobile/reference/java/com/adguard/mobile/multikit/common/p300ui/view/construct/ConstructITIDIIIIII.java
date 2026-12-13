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
import p442p5.EndImage;
import p442p5.FifthBottomImage;
import p442p5.FirstBottomImage;
import p442p5.FourthBottomImage;
import p442p5.MiddleImage;
import p442p5.MiddleTextBlock;
import p442p5.SecondBottomImage;
import p442p5.StartImage;
import p442p5.ThirdBottomImage;
import p488t7.InterfaceC10177a;
import p497u5.EndDivImageWrapper;
import p497u5.FifthBottomAnimationImageWrapper;
import p497u5.FirstBottomAnimationImageWrapper;
import p497u5.FourthBottomAnimationImageWrapper;
import p497u5.MiddleAnimationImageWrapper;
import p497u5.SecondBottomAnimationImageWrapper;
import p497u5.StartAnimationImageWrapper;
import p497u5.ThirdBottomAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000bB1\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u0019\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010\u001dJ\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b.\u0010\u0019J\u0019\u0010.\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b.\u0010\u001bJ\u0019\u0010.\u001a\u00020\u00172\b\b\u0001\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010\u001dJ\u0019\u0010/\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u001dJ\u0019\u00100\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010\u001dJ\u0019\u00101\u001a\u00020\u00172\b\b\u0001\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u0010\u001dJ\u0017\u00102\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b2\u0010$J\u0017\u00103\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u0010\u001dJ\u0017\u00104\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b4\u0010,J\u0019\u00106\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b6\u0010\u0019J\u0019\u00106\u001a\u00020\u00172\b\b\u0001\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b6\u0010\u001dJ\u0019\u00106\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b6\u0010\u001bJ\u0017\u00107\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010\u001dJ\u0017\u00108\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b8\u0010\u001dJ\u0017\u00109\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010\u001dJ\u0019\u0010;\u001a\u00020\u00172\b\b\u0001\u0010:\u001a\u00020\u0010H\u0016¢\u0006\u0004\b;\u0010\u001dJ\u0017\u0010<\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b<\u0010$J\u0017\u0010=\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b=\u0010\u001dJ\u0017\u0010>\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010\u001dJ\u0017\u0010?\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b?\u0010,J\u0017\u0010A\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bA\u0010\u001dJ\u0017\u0010D\u001a\u00020\u00172\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00172\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bF\u0010EJ!\u0010H\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bH\u0010IJ!\u0010L\u001a\u00020\u00172\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020\u00172\b\b\u0001\u0010N\u001a\u00020\u0010H\u0016¢\u0006\u0004\bO\u0010\u001dJ\u0017\u0010P\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010\u001dJ\u0017\u0010Q\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010\u001dJ\u0019\u0010Q\u001a\u00020\u00172\b\u0010R\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bQ\u0010SJ\u0019\u0010U\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u00172\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\u00020\u00172\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00170[H\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u00020\u00172\b\u0010_\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b`\u0010\u0019J\u0017\u0010`\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b`\u0010\u001dJ!\u0010a\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\ba\u0010IJ\u0017\u0010b\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bb\u0010\u001dJ\u0019\u0010c\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bc\u0010VJ!\u0010d\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bd\u0010IJ\u0017\u0010e\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\be\u0010\u001dJ\u0019\u0010f\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bf\u0010VJ!\u0010g\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bg\u0010IJ\u0017\u0010h\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bh\u0010\u001dJ\u0019\u0010i\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bi\u0010VJ!\u0010j\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bj\u0010IJ\u0017\u0010k\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bk\u0010\u001dJ\u0019\u0010l\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bl\u0010VJ!\u0010m\u001a\u00020\u00172\b\b\u0001\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bm\u0010IJ\u0017\u0010n\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bn\u0010\u001dJ\u0019\u0010o\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bo\u0010VJ\u001f\u0010p\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bp\u0010IJ\u0017\u0010q\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bq\u0010\u001dJ\u0017\u0010r\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\br\u0010\u001dJ\u0019\u0010r\u001a\u00020\u00172\b\u0010R\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\br\u0010SJ\u0019\u0010s\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bs\u0010VJ\u001d\u0010t\u001a\u00020\u00172\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00170[H\u0016¢\u0006\u0004\bt\u0010^J\u0019\u0010u\u001a\u00020\u00172\b\u0010_\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bu\u0010\u0019J\u0017\u0010u\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\bu\u0010\u001dJ\u001f\u0010v\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00102\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bv\u0010IJ!\u0010w\u001a\u00020\u00172\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bw\u0010MJ\u0017\u0010x\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0010H\u0016¢\u0006\u0004\bx\u0010\u001dJ\u001d\u0010y\u001a\u00020\u00172\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00170[H\u0016¢\u0006\u0004\by\u0010^J\u0017\u0010z\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\bz\u0010\u001dJ\u0019\u0010z\u001a\u00020\u00172\b\u0010R\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bz\u0010SJ\u0019\u0010{\u001a\u00020\u00172\b\u0010_\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b{\u0010\u0019J\u0017\u0010{\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b{\u0010\u001dJ\u0019\u0010|\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\b|\u0010VJ\u0017\u0010}\u001a\u00020\u00172\u0006\u0010T\u001a\u00020BH\u0016¢\u0006\u0004\b}\u0010EJ\u0017\u0010~\u001a\u00020\u00172\u0006\u0010T\u001a\u00020BH\u0016¢\u0006\u0004\b~\u0010EJ\u0017\u0010\u007f\u001a\u00020\u00172\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\b\u007f\u0010ZJ\u001a\u0010\u0081\u0001\u001a\u00020\u00172\u0007\u0010\u0080\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b\u0081\u0001\u0010EJ\u001a\u0010\u0082\u0001\u001a\u00020\u00172\u0007\u0010\u0080\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b\u0082\u0001\u0010EJ\u001a\u0010\u0083\u0001\u001a\u00020\u00172\u0007\u0010\u0080\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b\u0083\u0001\u0010EJ\u0012\u0010\u0084\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u0086\u0001\u0010VJ\u001b\u0010\u0087\u0001\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u0087\u0001\u0010VJ\u001b\u0010\u0088\u0001\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u0088\u0001\u0010VJ\u0019\u0010\u0089\u0001\u001a\u00020\u00172\u0006\u0010T\u001a\u00020BH\u0016¢\u0006\u0005\b\u0089\u0001\u0010EJ(\u0010\u008e\u0001\u001a\u00020\u00172\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00012\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0014¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J1\u0010\u0091\u0001\u001a\u00020\u00172\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0012\u001a\u00020\u0010H\u0014¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J0\u0010\u0097\u0001\u001a\u00020\u00172\u0007\u0010\u0093\u0001\u001a\u00020B2\u0007\u0010\u0094\u0001\u001a\u00020\u00102\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0014¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u009e\u0001R\u001b\u0010¢\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010¬\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010¯\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001¨\u0006¹\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDIIIIII;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/j;", "Lp5/l;", "Lp5/i;", "Lp5/d;", "Lp5/g;", "Lp5/k;", "Lp5/n;", "Lp5/h;", "Lp5/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Le7/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "text", "setStartIconTalkback", "e", "setFirstBottomIconVisibility", "setFirstBottomIconCustomEnabled", IntegerTokenConverter.CONVERTER_KEY, "setSecondBottomIconVisibility", "setSecondBottomIconCustomEnabled", "c", "setThirdBottomIconVisibility", "setThirdBottomIconCustomEnabled", "m", "setFourthBottomIconVisibility", "setFourthBottomIconCustomEnabled", "a", "setFifthBottomIconVisibility", "setFifthBottomIconCustomEnabled", "f", "setMiddleIconVisibility", "setMiddleIconBackground", "setMiddleIconCustomEnabled", "setMiddleIconClickListener", "setMiddleIconTalkback", "j", "h", "setEndIconVisibility", "setEndIconClickListener", "setEndIconBackground", "setEndImageTalkback", "setEndIconCustomEnabled", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "setEndIconTintByColorStrategy", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "l", "()V", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/p;", "Lu5/p;", "startImageViewWrapper", "Lu5/n;", "Lu5/n;", "middleImageWrapper", "Lu5/i;", "n", "Lu5/i;", "endDivImageWrapper", "Lu5/k;", "o", "Lu5/k;", "firstBottomImageWrapper", "Lu5/o;", "Lu5/o;", "secondBottomImageWrapper", "Lu5/q;", "Lu5/q;", "thirdBottomImageWrapper", "Lu5/l;", "r", "Lu5/l;", "fourthBottomImageWrapper", "Lu5/j;", "s", "Lu5/j;", "fifthBottomImageWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructITIDIIIIII extends ConstructBase implements CompactableView, MiddleTextBlock, StartImage, MiddleImage, EndImage, FirstBottomImage, SecondBottomImage, ThirdBottomImage, FourthBottomImage, FifthBottomImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public MiddleAnimationImageWrapper middleImageWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public EndDivImageWrapper endDivImageWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public FirstBottomAnimationImageWrapper firstBottomImageWrapper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public SecondBottomAnimationImageWrapper secondBottomImageWrapper;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ThirdBottomAnimationImageWrapper thirdBottomImageWrapper;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FourthBottomAnimationImageWrapper fourthBottomImageWrapper;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public FifthBottomAnimationImageWrapper fifthBottomImageWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$a */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6991a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6991a(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24314b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24314b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$b */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6992b extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6992b(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24315b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24315b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$c */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6993c extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6993c(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24316b(int i10) {
            return ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24316b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$d */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6994d extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6994d(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24317b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24317b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$e */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6995e extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6995e(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24318b(int i10) {
            return ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24318b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$f */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6996f extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6996f(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24319b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24319b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$g */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6997g extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6997g(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24320b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24320b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$h */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6998h extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6998h(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24321b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24321b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$i */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6999i extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6999i(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24322b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24322b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$j */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7000j extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C7000j(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24323b(int i10) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24323b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$k */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C7001k extends Lambda implements InterfaceC10177a<Boolean> {
        public C7001k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITIDIIIIII.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITIDIIIIII(Context context, AttributeSet attributeSet) {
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
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23414g(icon, startAnimation);
        }
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: h */
    public void mo23415h(Drawable icon, boolean startAnimation) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.mo23415h(icon, startAnimation);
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

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: j */
    public void mo23416j(int drawableId, boolean startAnimation) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.mo23416j(drawableId, startAnimation);
        }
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
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38389b(gainFocus, isEnabled());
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
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C7001k c7001k = new C7001k();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructITIDIIIIII = C8503j.f33574j0;
        Intrinsics3.m34266f(ConstructITIDIIIIII, "ConstructITIDIIIIII");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructITIDIIIIII, defStyleAttr, defStyleRes, C8503j.f33582k0, C8495b.f33165t);
        EndDivImageWrapper.Companion companion = EndDivImageWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.endDivImageWrapper = companion.m38400a(context2, set, iM36311a, defStyleRes, new C6992b(this), new C6993c(this), c7001k);
        MiddleAnimationImageWrapper.Companion companion2 = MiddleAnimationImageWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.middleImageWrapper = companion2.m38419a(context3, set, iM36311a, defStyleRes, new C6994d(this), c7001k);
        MiddleTextBlockWrapper2.Companion companion3 = MiddleTextBlockWrapper2.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.middleTextBlockWrapper = companion3.m24452a(context4, set, iM36311a, defStyleRes, new C6995e(this), c7001k);
        StartAnimationImageWrapper.Companion companion4 = StartAnimationImageWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        this.startImageViewWrapper = companion4.m38430a(context5, set, iM36311a, defStyleRes, new C6996f(this), c7001k);
        FirstBottomAnimationImageWrapper.Companion companion5 = FirstBottomAnimationImageWrapper.INSTANCE;
        Context context6 = getContext();
        Intrinsics3.m34266f(context6, "getContext(...)");
        this.firstBottomImageWrapper = companion5.m38405a(context6, set, iM36311a, defStyleRes, new C6997g(this), c7001k);
        SecondBottomAnimationImageWrapper.Companion companion6 = SecondBottomAnimationImageWrapper.INSTANCE;
        Context context7 = getContext();
        Intrinsics3.m34266f(context7, "getContext(...)");
        this.secondBottomImageWrapper = companion6.m38421a(context7, set, iM36311a, defStyleRes, new C6998h(this), c7001k);
        ThirdBottomAnimationImageWrapper.Companion companion7 = ThirdBottomAnimationImageWrapper.INSTANCE;
        Context context8 = getContext();
        Intrinsics3.m34266f(context8, "getContext(...)");
        this.thirdBottomImageWrapper = companion7.m38432a(context8, set, iM36311a, defStyleRes, new C6999i(this), c7001k);
        FourthBottomAnimationImageWrapper.Companion companion8 = FourthBottomAnimationImageWrapper.INSTANCE;
        Context context9 = getContext();
        Intrinsics3.m34266f(context9, "getContext(...)");
        this.fourthBottomImageWrapper = companion8.m38407a(context9, set, iM36311a, defStyleRes, new C7000j(this), c7001k);
        FifthBottomAnimationImageWrapper.Companion companion9 = FifthBottomAnimationImageWrapper.INSTANCE;
        Context context10 = getContext();
        Intrinsics3.m34266f(context10, "getContext(...)");
        this.fifthBottomImageWrapper = companion9.m38403a(context10, set, iM36311a, defStyleRes, new C6991a(this), c7001k);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39344i(enabled);
        }
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38390e(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38365w(enabled);
        }
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38365w(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper2 = this.startImageViewWrapper;
        if (startAnimationImageWrapper2 != null) {
            startAnimationImageWrapper2.m38365w(enabled);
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

    public void setEndIconBackground(int drawableId) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.setEndIconVisibility(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38393i(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38394l(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38395m(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38396n(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38397o(colorStrategy);
        }
    }

    @Override // p442p5.EndImage
    public void setEndIconVisibility(int visibility) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.setEndIconVisibility(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38399q(text);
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

    public void setMiddleIconTalkback(String text) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38417P(text);
        }
    }

    public void setMiddleIconVisibility(int visibility) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38418Q(visibility);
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

    public /* synthetic */ ConstructITIDIIIIII(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33168u : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setEndIconBackground(Drawable iconBackground) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38392g(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m38398p(resId);
        }
    }

    public void setMiddleIconBackground(Drawable iconBackground) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38413L(iconBackground);
        }
    }

    public void setMiddleIconTalkback(int resId) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38416O(resId);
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
    public ConstructITIDIIIIII(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33265S, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
