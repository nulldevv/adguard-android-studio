package com.adguard.mobile.multikit.common.p300ui.view.construct;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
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
import p442p5.MiddleTextBlock;
import p442p5.StartImage;
import p475s5.FirstBottomButtonWrapper;
import p475s5.SecondBottomButtonWrapper;
import p488t7.InterfaceC10177a;
import p497u5.EndAnimationImageWrapper;
import p497u5.StartAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITIBB.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0006B1\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00122\b\b\u0001\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u0018J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u0018J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b)\u0010\u0014J\u0019\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b)\u0010\u0016J\u0019\u0010)\u001a\u00020\u00122\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u0018J\u0019\u0010*\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u0018J\u0019\u0010+\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010\u0018J\u0019\u0010,\u001a\u00020\u00122\b\b\u0001\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\u0018J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b-\u0010\u001fJ\u0017\u0010.\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\u0018J\u0017\u0010/\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b/\u0010'J\u0019\u00101\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b1\u0010\u0014J\u0019\u00101\u001a\u00020\u00122\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u0018J\u0019\u00101\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b1\u0010\u0016J\u0017\u00102\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u0018J\u0017\u00103\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0018J\u0017\u00104\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u0018J\u0019\u00106\u001a\u00020\u00122\b\b\u0001\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u0018J\u0017\u00107\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b7\u0010\u001fJ\u0017\u00108\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u0018J\u0017\u00109\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\u0018J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b:\u0010'J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010\u0018J\u0017\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\bA\u0010@J!\u0010C\u001a\u00020\u00122\b\b\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\bC\u0010DJ!\u0010G\u001a\u00020\u00122\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020\u00122\b\b\u0001\u0010I\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010\u0018J\u0017\u0010K\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bK\u0010\u0018J\u0017\u0010L\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\bL\u0010\u0018J\u0019\u0010L\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bL\u0010NJ\u0019\u0010P\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\u00122\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u001d\u0010X\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120VH\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u00020\u00122\b\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b[\u0010\u0014J\u0017\u0010[\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b[\u0010\u0018J!\u0010\\\u001a\u00020\u00122\b\b\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\b\\\u0010DJ!\u0010]\u001a\u00020\u00122\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\b]\u0010HJ\u0017\u0010^\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b^\u0010\u0018J\u001d\u0010_\u001a\u00020\u00122\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120VH\u0016¢\u0006\u0004\b_\u0010YJ\u0017\u0010`\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b`\u0010\u0018J\u0019\u0010`\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\b`\u0010NJ\u0019\u0010a\u001a\u00020\u00122\b\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\ba\u0010\u0014J\u0017\u0010a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\ba\u0010\u0018J\u0019\u0010b\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bb\u0010QJ\u0017\u0010c\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016¢\u0006\u0004\bc\u0010@J\u0017\u0010d\u001a\u00020\u00122\u0006\u0010O\u001a\u00020=H\u0016¢\u0006\u0004\bd\u0010@J\u0017\u0010e\u001a\u00020\u00122\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\be\u0010UJ\u0017\u0010g\u001a\u00020\u00122\u0006\u0010f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bg\u0010\u0018J\u0017\u0010g\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u0015H\u0016¢\u0006\u0004\bg\u0010\u0016J\u0017\u0010i\u001a\u00020\u00122\u0006\u0010W\u001a\u00020hH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u000bH\u0016¢\u0006\u0004\bl\u0010\u0018J\u0017\u0010m\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\bm\u0010\u0018J\u0017\u0010n\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bn\u0010\u0018J\u0017\u0010o\u001a\u00020\u00122\u0006\u0010f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bo\u0010\u0018J\u0017\u0010o\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u0015H\u0016¢\u0006\u0004\bo\u0010\u0016J\u0017\u0010p\u001a\u00020\u00122\u0006\u0010W\u001a\u00020hH\u0016¢\u0006\u0004\bp\u0010jJ\u0017\u0010q\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u000bH\u0016¢\u0006\u0004\bq\u0010\u0018J\u0017\u0010r\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\br\u0010\u0018J\u0017\u0010s\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\bs\u0010\u0018J\u0017\u0010u\u001a\u00020\u00122\u0006\u0010t\u001a\u00020\u000bH\u0016¢\u0006\u0004\bu\u0010\u0018J\u0017\u0010w\u001a\u00020\u00122\u0006\u0010v\u001a\u00020\u000bH\u0016¢\u0006\u0004\bw\u0010\u0018J\u0017\u0010y\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u000bH\u0016¢\u0006\u0004\by\u0010\u0018J\u0017\u0010z\u001a\u00020\u00122\u0006\u0010t\u001a\u00020\u000bH\u0016¢\u0006\u0004\bz\u0010\u0018J\u0017\u0010{\u001a\u00020\u00122\u0006\u0010v\u001a\u00020\u000bH\u0016¢\u0006\u0004\b{\u0010\u0018J\u0017\u0010|\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u000bH\u0016¢\u0006\u0004\b|\u0010\u0018J\u0017\u0010~\u001a\u00020\u00122\u0006\u0010}\u001a\u00020=H\u0016¢\u0006\u0004\b~\u0010@J\u0017\u0010\u007f\u001a\u00020\u00122\u0006\u0010}\u001a\u00020=H\u0016¢\u0006\u0004\b\u007f\u0010@J\u0019\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010}\u001a\u00020=H\u0016¢\u0006\u0005\b\u0080\u0001\u0010@J\u0019\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u0010}\u001a\u00020=H\u0016¢\u0006\u0005\b\u0081\u0001\u0010@J\u0019\u0010\u0082\u0001\u001a\u00020\u00122\u0006\u0010}\u001a\u00020=H\u0016¢\u0006\u0005\b\u0082\u0001\u0010@J\u0012\u0010\u0083\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0005\b\u0085\u0001\u0010QJ\u001b\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0005\b\u0086\u0001\u0010QJ\u001b\u0010\u0087\u0001\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0005\b\u0087\u0001\u0010QJ\u0012\u0010\u0088\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0084\u0001J\u001b\u0010\u0089\u0001\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0005\b\u0089\u0001\u0010QJ\u0012\u0010\u008a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u0084\u0001J\u001b\u0010\u008b\u0001\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0005\b\u008b\u0001\u0010QJ-\u0010\u008d\u0001\u001a\u00020\u00122\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J'\u0010\u0092\u0001\u001a\u00020\u00122\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010h2\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001H\u0014¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0099\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/l;", "Lp5/j;", "Lp5/d;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Le7/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "text", "setStartIconTalkback", "j", "h", "setEndIconVisibility", "setEndIconClickListener", "setEndIconBackground", "setEndImageTalkback", "setEndIconCustomEnabled", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "setEndIconTintByColorStrategy", "textId", "setFirstBottomButtonText", "Landroid/view/View$OnClickListener;", "setFirstBottomButtonClickListener", "(Landroid/view/View$OnClickListener;)V", "colorRes", "setFirstBottomButtonTextColor", "setFirstBottomButtonTextColorByAttr", "setFirstBottomButtonVisibility", "setSecondBottomButtonText", "setSecondBottomButtonClickListener", "setSecondBottomButtonTextColor", "setSecondBottomButtonTextColorByAttr", "setSecondBottomButtonVisibility", "backgroundRes", "setFirstBottomButtonBackground", "minHeight", "setFirstBottomButtonMinHeightByRes", "minWidth", "setFirstBottomButtonMinWidthByRes", "setSecondBottomButtonBackground", "setSecondBottomButtonMinHeightByRes", "setSecondBottomButtonMinWidthByRes", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "setFirstBottomButtonTextAllCaps", "setSecondBottomButtonTextAllCaps", "l", "()V", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "r", "setFirstBottomButtonCustomEnabled", "s", "setSecondBottomButtonCustomEnabled", "set", "p", "(Landroid/util/AttributeSet;II)V", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/p;", "Lu5/p;", "startImageViewWrapper", "Lu5/g;", "m", "Lu5/g;", "endImageViewWrapper", "Ls5/b;", "n", "Ls5/b;", "firstBottomButtonWrapper", "Ls5/c;", "o", "Ls5/c;", "secondBottomButtonWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructITIBB extends ConstructBase implements CompactableView, StartImage, MiddleTextBlock, EndImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public EndAnimationImageWrapper endImageViewWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FirstBottomButtonWrapper firstBottomButtonWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public SecondBottomButtonWrapper secondBottomButtonWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB$a */
    /* JADX INFO: compiled from: ConstructITIBB.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6979a extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6979a(Object obj) {
            super(1, obj, ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24304b(int i10) {
            return ((ConstructITIBB) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24304b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB$b */
    /* JADX INFO: compiled from: ConstructITIBB.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6980b extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6980b(Object obj) {
            super(1, obj, ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24305b(int i10) {
            return (AnimationView) ((ConstructITIBB) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24305b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB$c */
    /* JADX INFO: compiled from: ConstructITIBB.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6981c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6981c(Object obj) {
            super(1, obj, ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24306b(int i10) {
            return (AnimationView) ((ConstructITIBB) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24306b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB$d */
    /* JADX INFO: compiled from: ConstructITIBB.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6982d extends FunctionReferenceImpl implements Function1<Integer, Button> {
        public C6982d(Object obj) {
            super(1, obj, ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final Button m24307b(int i10) {
            return (Button) ((ConstructITIBB) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Button invoke(Integer num) {
            return m24307b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB$e */
    /* JADX INFO: compiled from: ConstructITIBB.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6983e extends FunctionReferenceImpl implements Function1<Integer, Button> {
        public C6983e(Object obj) {
            super(1, obj, ConstructITIBB.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final Button m24308b(int i10) {
            return (Button) ((ConstructITIBB) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Button invoke(Integer num) {
            return m24308b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB$f */
    /* JADX INFO: compiled from: ConstructITIBB.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6984f extends Lambda implements InterfaceC10177a<Boolean> {
        public C6984f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITIBB.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITIBB(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: b */
    public void mo23412b(@DrawableRes int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23412b(drawableId, startAnimation);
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
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo23415h(icon, startAnimation);
        }
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: j */
    public void mo23416j(@DrawableRes int drawableId, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo23416j(drawableId, startAnimation);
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

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, int defStyleAttr, int defStyleRes) {
        C6984f c6984f = new C6984f();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructITIBB = C8503j.f33542f0;
        Intrinsics3.m34266f(ConstructITIBB, "ConstructITIBB");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructITIBB, defStyleAttr, defStyleRes, C8503j.f33550g0, C8495b.f33159r);
        MiddleTextBlockWrapper2.Companion bVar = MiddleTextBlockWrapper2.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.middleTextBlockWrapper = bVar.m24452a(context2, set, iM36311a, defStyleRes, new C6979a(this), c6984f);
        StartAnimationImageWrapper.Companion aVar = StartAnimationImageWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.startImageViewWrapper = aVar.m38430a(context3, set, iM36311a, defStyleRes, new C6980b(this), c6984f);
        EndAnimationImageWrapper.Companion aVar2 = EndAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.endImageViewWrapper = aVar2.m38383a(context4, set, iM36311a, defStyleRes, new C6981c(this), c6984f);
        FirstBottomButtonWrapper.Companion aVar3 = FirstBottomButtonWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        this.firstBottomButtonWrapper = aVar3.m37972a(context5, set, iM36311a, defStyleRes, new C6982d(this), c6984f);
        SecondBottomButtonWrapper.Companion aVar4 = SecondBottomButtonWrapper.INSTANCE;
        Context context6 = getContext();
        Intrinsics3.m34266f(context6, "getContext(...)");
        this.secondBottomButtonWrapper = aVar4.m37978a(context6, set, iM36311a, defStyleRes, new C6983e(this), c6984f);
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
    public void m24302r() {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37956d();
        }
    }

    /* JADX INFO: renamed from: s */
    public void m24303s() {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37956d();
        }
    }

    public void setEndIconBackground(int drawableId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38374L(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38376N(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38377P(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38378Q(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38379R(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38380S(colorStrategy);
        }
    }

    @Override // p442p5.EndImage
    public void setEndIconVisibility(int visibility) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.setEndIconVisibility(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38382U(text);
        }
    }

    public void setFirstBottomButtonBackground(int backgroundRes) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37966n(backgroundRes);
        }
    }

    public void setFirstBottomButtonClickListener(View.OnClickListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37967o(listener);
        }
    }

    public void setFirstBottomButtonCustomEnabled(Boolean enabled) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37968p(enabled);
        }
    }

    public void setFirstBottomButtonMinHeightByRes(int minHeight) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37969q(minHeight);
        }
    }

    public void setFirstBottomButtonMinWidthByRes(int minWidth) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37970r(minWidth);
        }
    }

    public void setFirstBottomButtonText(int textId) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37959g(textId);
        }
    }

    public void setFirstBottomButtonTextAllCaps(boolean allCaps) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37961i(allCaps);
        }
    }

    public void setFirstBottomButtonTextColor(int colorRes) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37962j(colorRes);
        }
    }

    public void setFirstBottomButtonTextColorByAttr(int colorAttr) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37963k(colorAttr);
        }
    }

    public void setFirstBottomButtonVisibility(int visibility) {
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37964l(visibility);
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

    public void setSecondBottomButtonBackground(int backgroundRes) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37974n(backgroundRes);
        }
    }

    public void setSecondBottomButtonClickListener(View.OnClickListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37955c(listener);
        }
    }

    public void setSecondBottomButtonCustomEnabled(Boolean enabled) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37975o(enabled);
        }
    }

    public void setSecondBottomButtonMinHeightByRes(int minHeight) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37976p(minHeight);
        }
    }

    public void setSecondBottomButtonMinWidthByRes(int minWidth) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37977q(minWidth);
        }
    }

    public void setSecondBottomButtonText(int textId) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37959g(textId);
        }
    }

    public void setSecondBottomButtonTextAllCaps(boolean allCaps) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37961i(allCaps);
        }
    }

    public void setSecondBottomButtonTextColor(int colorRes) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37962j(colorRes);
        }
    }

    public void setSecondBottomButtonTextColorByAttr(int colorAttr) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37963k(colorAttr);
        }
    }

    public void setSecondBottomButtonVisibility(int visibility) {
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37964l(visibility);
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

    public /* synthetic */ ConstructITIBB(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33162s : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setEndIconBackground(Drawable iconBackground) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38375M(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38381T(resId);
        }
    }

    public void setFirstBottomButtonText(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        FirstBottomButtonWrapper firstBottomButtonWrapper = this.firstBottomButtonWrapper;
        if (firstBottomButtonWrapper != null) {
            firstBottomButtonWrapper.m37971s(text);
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

    public void setSecondBottomButtonText(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        SecondBottomButtonWrapper secondBottomButtonWrapper = this.secondBottomButtonWrapper;
        if (secondBottomButtonWrapper != null) {
            secondBottomButtonWrapper.m37960h(text);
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
    public ConstructITIBB(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33263Q, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
