package com.adguard.mobile.multikit.common.p274ui.view.construct;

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
import p376m6.Unit;
import p404p4.EndDivImageWrapper;
import p404p4.FifthBottomAnimationImageWrapper;
import p404p4.FirstBottomAnimationImageWrapper;
import p404p4.FourthBottomAnimationImageWrapper;
import p404p4.MiddleAnimationImageWrapper;
import p404p4.SecondBottomAnimationImageWrapper;
import p404p4.StartAnimationImageWrapper;
import p404p4.ThirdBottomAnimationImageWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00052\u00020\u00052\u00020\u00052\u00020\u00052\u00020\u0005B1\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00122\b\b\u0001\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u0018J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u0018J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b)\u0010\u0014J\u0019\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b)\u0010\u0016J\u0019\u0010)\u001a\u00020\u00122\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u0018J\u0019\u0010*\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u0018J\u0019\u0010+\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010\u0018J\u0019\u0010,\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\u0018J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b-\u0010\u001fJ\u0017\u0010.\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\u0018J\u0017\u0010/\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b/\u0010'J\u0019\u00101\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b1\u0010\u0014J\u0019\u00101\u001a\u00020\u00122\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u0018J\u0019\u00101\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b1\u0010\u0016J\u0017\u00102\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u0018J\u0017\u00103\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0018J\u0017\u00104\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u0018J\u0019\u00106\u001a\u00020\u00122\b\b\u0001\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u0018J\u0017\u00107\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b7\u0010\u001fJ\u0017\u00108\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u0018J\u0017\u00109\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\u0018J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b:\u0010'J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010\u0018J\u0017\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\bA\u0010@J!\u0010C\u001a\u00020\u00122\b\b\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\bC\u0010DJ!\u0010G\u001a\u00020\u00122\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020\u00122\b\b\u0001\u0010I\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010\u0018J\u0017\u0010K\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bK\u0010\u0018J\u0017\u0010L\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\bL\u0010\u0018J\u0019\u0010L\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bL\u0010NJ\u0019\u0010P\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\u00122\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u001d\u0010X\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120VH\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u00020\u00122\b\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b[\u0010\u0014J\u0017\u0010[\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b[\u0010\u0018J\u0017\u0010\\\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\\\u0010\u0018J\u0019\u0010]\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b]\u0010QJ\u0017\u0010^\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b^\u0010\u0018J\u0019\u0010_\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b_\u0010QJ\u0017\u0010`\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b`\u0010\u0018J\u0019\u0010a\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\ba\u0010QJ\u0017\u0010b\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bb\u0010\u0018J\u0019\u0010c\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bc\u0010QJ\u0017\u0010d\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bd\u0010\u0018J\u0019\u0010e\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\be\u0010QJ\u0017\u0010f\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bf\u0010\u0018J\u0017\u0010g\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\bg\u0010\u0018J\u0019\u0010g\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bg\u0010NJ\u0019\u0010h\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bh\u0010QJ\u001d\u0010i\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120VH\u0016¢\u0006\u0004\bi\u0010YJ\u0019\u0010j\u001a\u00020\u00122\b\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bj\u0010\u0014J\u0017\u0010j\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\bj\u0010\u0018J\u001f\u0010k\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\bk\u0010DJ!\u0010l\u001a\u00020\u00122\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\bl\u0010HJ\u0017\u0010m\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bm\u0010\u0018J\u001d\u0010n\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120VH\u0016¢\u0006\u0004\bn\u0010YJ\u0017\u0010o\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\bo\u0010\u0018J\u0019\u0010o\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bo\u0010NJ\u0019\u0010p\u001a\u00020\u00122\b\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bp\u0010\u0014J\u0017\u0010p\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\bp\u0010\u0018J\u0019\u0010q\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bq\u0010QJ\u0017\u0010r\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016¢\u0006\u0004\br\u0010@J\u0017\u0010s\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016¢\u0006\u0004\bs\u0010@J\u0017\u0010t\u001a\u00020\u00122\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bt\u0010UJ\u0017\u0010v\u001a\u00020\u00122\u0006\u0010u\u001a\u00020=H\u0016¢\u0006\u0004\bv\u0010@J\u0017\u0010w\u001a\u00020\u00122\u0006\u0010u\u001a\u00020=H\u0016¢\u0006\u0004\bw\u0010@J\u0017\u0010x\u001a\u00020\u00122\u0006\u0010u\u001a\u00020=H\u0016¢\u0006\u0004\bx\u0010@J\u000f\u0010y\u001a\u00020\u0012H\u0016¢\u0006\u0004\by\u0010zJ\u0019\u0010{\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b{\u0010QJ\u0019\u0010|\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b|\u0010QJ\u0019\u0010}\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b}\u0010QJ\u0017\u0010~\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016¢\u0006\u0004\b~\u0010@J'\u0010\u0083\u0001\u001a\u00020\u00122\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0014¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J1\u0010\u0086\u0001\u001a\u00020\u00122\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J0\u0010\u008c\u0001\u001a\u00020\u00122\u0007\u0010\u0088\u0001\u001a\u00020=2\u0007\u0010\u0089\u0001\u001a\u00020\u000b2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u0001H\u0014¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010±\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001¨\u0006²\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDIIIIII;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Li4/a;", "Lj4/c;", "Lj4/d;", "", "Lj4/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Lm6/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "a", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "b", "(Landroid/graphics/drawable/Drawable;Z)V", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "LU3/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LU3/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(LB6/a;)V", "text", "setStartIconTalkback", "setFirstBottomIconVisibility", "setFirstBottomIconCustomEnabled", "setSecondBottomIconVisibility", "setSecondBottomIconCustomEnabled", "setThirdBottomIconVisibility", "setThirdBottomIconCustomEnabled", "setFourthBottomIconVisibility", "setFourthBottomIconCustomEnabled", "setFifthBottomIconVisibility", "setFifthBottomIconCustomEnabled", "setMiddleIconVisibility", "setMiddleIconBackground", "setMiddleIconCustomEnabled", "setMiddleIconClickListener", "setMiddleIconTalkback", "e", DateTokenConverter.CONVERTER_KEY, "setEndIconVisibility", "setEndIconClickListener", "setEndIconBackground", "setEndImageTalkback", "setEndIconCustomEnabled", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "setEndIconTintByColorStrategy", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "f", "()V", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "j", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lp4/p;", "l", "Lp4/p;", "startImageViewWrapper", "Lp4/n;", "m", "Lp4/n;", "middleImageWrapper", "Lp4/i;", "n", "Lp4/i;", "endDivImageWrapper", "Lp4/k;", "o", "Lp4/k;", "firstBottomImageWrapper", "Lp4/o;", "p", "Lp4/o;", "secondBottomImageWrapper", "Lp4/q;", "q", "Lp4/q;", "thirdBottomImageWrapper", "Lp4/l;", "r", "Lp4/l;", "fourthBottomImageWrapper", "Lp4/j;", "s", "Lp4/j;", "fifthBottomImageWrapper", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConstructITIDIIIIII extends ConstructBase implements CompactableView, MiddleTextBlock, StartImage, EndImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper middleTextBlockWrapper;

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
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4372a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4372a(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12227t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12227t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$b */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4373b extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4373b(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12228t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12228t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$c */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4374c extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4374c(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12229t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12229t(int i9) {
            return ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$d */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4375d extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4375d(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12230t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12230t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$e */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4376e extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4376e(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12231t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12231t(int i9) {
            return ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$f */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4377f extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4377f(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12232t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12232t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$g */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4378g extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4378g(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12233t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12233t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$h */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4379h extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4379h(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12234t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12234t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$i */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4380i extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4380i(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12235t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12235t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$j */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4381j extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4381j(Object obj) {
            super(1, obj, ConstructITIDIIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12236t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12236t(int i9) {
            return (AnimationView) ((ConstructITIDIIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$k */
    /* JADX INFO: compiled from: ConstructITIDIIIIII.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4382k extends Lambda implements InterfaceC0107a<Boolean> {
        public C4382k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITIDIIIIII.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITIDIIIIII(Context context, AttributeSet attributeSet) {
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
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.mo12177d(icon, startAnimation);
        }
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: e */
    public void mo12178e(int drawableId, boolean startAnimation) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.mo12178e(drawableId, startAnimation);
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
    public void mo12167i(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C4382k c4382k = new C4382k();
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] ConstructITIDIIIIII = C6509i.f17204M;
        Intrinsics.m19858e(ConstructITIDIIIIII, "ConstructITIDIIIIII");
        int iM15618a = ConstructExtensions.m15618a(this, context, set, ConstructITIDIIIIII, defStyleAttr, defStyleRes, C6509i.f17212N, C6502b.f16973o);
        EndDivImageWrapper.Companion companion = EndDivImageWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        this.endDivImageWrapper = companion.m23152a(context2, set, iM15618a, defStyleRes, new C4373b(this), new C4374c(this), c4382k);
        MiddleAnimationImageWrapper.Companion companion2 = MiddleAnimationImageWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics.m19858e(context3, "getContext(...)");
        this.middleImageWrapper = companion2.m23171a(context3, set, iM15618a, defStyleRes, new C4375d(this), c4382k);
        MiddleTextBlockWrapper.Companion companion3 = MiddleTextBlockWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics.m19858e(context4, "getContext(...)");
        this.middleTextBlockWrapper = companion3.m12377a(context4, set, iM15618a, defStyleRes, new C4376e(this), c4382k);
        StartAnimationImageWrapper.Companion companion4 = StartAnimationImageWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics.m19858e(context5, "getContext(...)");
        this.startImageViewWrapper = companion4.m23184a(context5, set, iM15618a, defStyleRes, new C4377f(this), c4382k);
        FirstBottomAnimationImageWrapper.Companion companion5 = FirstBottomAnimationImageWrapper.INSTANCE;
        Context context6 = getContext();
        Intrinsics.m19858e(context6, "getContext(...)");
        this.firstBottomImageWrapper = companion5.m23157a(context6, set, iM15618a, defStyleRes, new C4378g(this), c4382k);
        SecondBottomAnimationImageWrapper.Companion companion6 = SecondBottomAnimationImageWrapper.INSTANCE;
        Context context7 = getContext();
        Intrinsics.m19858e(context7, "getContext(...)");
        this.secondBottomImageWrapper = companion6.m23173a(context7, set, iM15618a, defStyleRes, new C4379h(this), c4382k);
        ThirdBottomAnimationImageWrapper.Companion companion7 = ThirdBottomAnimationImageWrapper.INSTANCE;
        Context context8 = getContext();
        Intrinsics.m19858e(context8, "getContext(...)");
        this.thirdBottomImageWrapper = companion7.m23186a(context8, set, iM15618a, defStyleRes, new C4380i(this), c4382k);
        FourthBottomAnimationImageWrapper.Companion companion8 = FourthBottomAnimationImageWrapper.INSTANCE;
        Context context9 = getContext();
        Intrinsics.m19858e(context9, "getContext(...)");
        this.fourthBottomImageWrapper = companion8.m23159a(context9, set, iM15618a, defStyleRes, new C4381j(this), c4382k);
        FifthBottomAnimationImageWrapper.Companion companion9 = FifthBottomAnimationImageWrapper.INSTANCE;
        Context context10 = getContext();
        Intrinsics.m19858e(context10, "getContext(...)");
        this.fifthBottomImageWrapper = companion9.m23155a(context10, set, iM15618a, defStyleRes, new C4372a(this), c4382k);
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: j */
    public void mo12168j(View.OnClickListener onClickListener, View v9) {
        Intrinsics.m19859f(v9, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v9);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m23424a(gainFocus, isEnabled());
        }
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23138b(gainFocus, isEnabled());
        }
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m23431i(enabled);
        }
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23141g(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23111q(enabled);
        }
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23111q(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper2 = this.startImageViewWrapper;
        if (startAnimationImageWrapper2 != null) {
            startAnimationImageWrapper2.m23111q(enabled);
        }
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23111q(enabled);
        }
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23111q(enabled);
        }
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23111q(enabled);
        }
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23111q(enabled);
        }
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23111q(enabled);
        }
    }

    public void setEndIconBackground(int drawableId) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23149p(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23144j(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23145l(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23146m(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23147n(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23148o(colorStrategy);
        }
    }

    public void setEndIconVisibility(int visibility) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23149p(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23151r(text);
        }
    }

    public void setFifthBottomIconCustomEnabled(Boolean enabled) {
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setFifthBottomIconVisibility(int visibility) {
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setFirstBottomIconCustomEnabled(Boolean enabled) {
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setFirstBottomIconVisibility(int visibility) {
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setFourthBottomIconCustomEnabled(Boolean enabled) {
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setFourthBottomIconVisibility(int visibility) {
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setMiddleIconBackground(int drawableId) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23164E(drawableId);
        }
    }

    public void setMiddleIconClickListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23166G(listener);
        }
    }

    public void setMiddleIconCustomEnabled(Boolean enabled) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23167H(enabled);
        }
    }

    public void setMiddleIconTalkback(String text) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23169J(text);
        }
    }

    public void setMiddleIconVisibility(int visibility) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23170K(visibility);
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

    public void setSecondBottomIconCustomEnabled(Boolean enabled) {
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setSecondBottomIconVisibility(int visibility) {
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23121F(visibility);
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

    public void setThirdBottomIconCustomEnabled(Boolean enabled) {
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setThirdBottomIconVisibility(int visibility) {
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public /* synthetic */ ConstructITIDIIIIII(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16975p : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    public void setEndIconBackground(Drawable iconBackground) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23143i(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        EndDivImageWrapper endDivImageWrapper = this.endDivImageWrapper;
        if (endDivImageWrapper != null) {
            endDivImageWrapper.m23150q(resId);
        }
    }

    public void setMiddleIconBackground(Drawable iconBackground) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23165F(iconBackground);
        }
    }

    public void setMiddleIconTalkback(int resId) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m23168I(resId);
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
    public ConstructITIDIIIIII(Context context, AttributeSet attributeSet, int i9, @StyleRes int i10) {
        super(C6506f.f17098z, context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
    }
}
