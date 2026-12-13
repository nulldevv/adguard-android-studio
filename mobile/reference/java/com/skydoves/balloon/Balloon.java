package com.skydoves.balloon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.method.MovementMethod;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleObserver;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.OnLifecycleEvent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.color.utilities.Contrast;
import com.skydoves.balloon.overlay.BalloonAnchorOverlayView;
import com.skydoves.balloon.radius.RadiusLayout;
import com.skydoves.balloon.vectortext.VectorTextView;
import java.util.ArrayList;
import java.util.Iterator;
import p007A6.LayoutBalloonLibrarySkydovesBinding;
import p007A6.LayoutBalloonOverlayLibrarySkydovesBinding;
import p017B6.ContextExtension;
import p017B6.DrawableExtension;
import p017B6.TextViewExtension;
import p017B6.ViewExtension;
import p027C6.BallonOverlayAnimation;
import p027C6.BalloonOverlayShape2;
import p027C6.BalloonOverlayShape4;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.PrimitiveIterators;
import p488t7.InterfaceC10177a;
import p510v7.MathJVM;
import p551z6.ArrowOrientation;
import p551z6.ArrowOrientationRules;
import p551z6.ArrowPositionRules;
import p551z6.AutoDismissRunnable;
import p551z6.BalloonAnimation;
import p551z6.BalloonHighlightAnimation;
import p551z6.BalloonPersistence;
import p551z6.C10772e;
import p551z6.C10783p;
import p551z6.C10786s;
import p551z6.Definition;
import p551z6.IconForm;
import p551z6.IconGravity2;
import p551z6.OnBalloonClickListener;
import p551z6.OnBalloonDismissListener;
import p551z6.OnBalloonOutsideTouchListener;
import p551z6.OnBalloonOverlayClickListener;
import p551z6.TextForm;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Balloon.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0004\u0096\u0001\u0097\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001eJ+\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J'\u0010&\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\nJ\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\nJ\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\nJ\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\nJ\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\nJ\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\nJ\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\nJ\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\nJ\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\nJ\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\nJ\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\nJ\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\nJ\u0011\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\nJ\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\nJ\u0017\u0010?\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010\u0018J\u001f\u0010C\u001a\u00020\b2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u0015H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bE\u0010\u000eJ\u001f\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u0015H\u0002¢\u0006\u0004\bG\u0010HJ+\u0010K\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010I\u001a\u00020\u00122\b\b\u0002\u0010J\u001a\u00020\u0012H\u0007¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\b¢\u0006\u0004\bM\u0010\nJ\u0015\u0010P\u001a\u0002032\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\b2\b\u0010S\u001a\u0004\u0018\u00010R¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020\b2\b\u0010W\u001a\u0004\u0018\u00010V¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\b2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\b2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\b2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\bb\u0010aJ\u0017\u0010e\u001a\u00020\b2\b\u0010d\u001a\u0004\u0018\u00010c¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\u0012¢\u0006\u0004\bg\u0010\u0014J\r\u0010h\u001a\u00020\u0012¢\u0006\u0004\bh\u0010\u0014J\u000f\u0010i\u001a\u00020\bH\u0007¢\u0006\u0004\bi\u0010\nJ\u000f\u0010j\u001a\u00020\bH\u0007¢\u0006\u0004\bj\u0010\nR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010x\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010uR$\u0010\u007f\u001a\u00020y2\u0006\u0010z\u001a\u00020y8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u0018\u0010\u0081\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u00107R!\u0010\u0087\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0084\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u0091\u0001\u001a\u00030\u008d\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u0084\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u0098\u0001"}, m34209d2 = {"Lcom/skydoves/balloon/Balloon;", "Landroidx/lifecycle/LifecycleObserver;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/skydoves/balloon/Balloon$b;", "builder", "<init>", "(Landroid/content/Context;Lcom/skydoves/balloon/Balloon$b;)V", "Le7/E;", "C", "()V", "Landroid/view/ViewGroup;", "parent", "z", "(Landroid/view/ViewGroup;)V", "", "S", "()F", "", "N", "()I", "Landroid/view/View;", "anchor", "U", "(Landroid/view/View;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "x", "y", "Landroid/graphics/Bitmap;", "(Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;", "Le7/n;", "M", "(FF)Le7/n;", "Landroid/graphics/drawable/Drawable;", "drawable", "width", "height", "F", "(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;", "G", "(Landroid/view/View;)F", "H", "V", "b0", "Y", "a0", "W", "d0", "e0", "X", "", "T", "()Z", "c0", "Z", "A", "B", "Landroid/view/animation/Animation;", "J", "()Landroid/view/animation/Animation;", "p0", "q0", "o0", "Landroidx/appcompat/widget/AppCompatTextView;", "textView", "rootView", "f0", "(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/View;)V", "r0", "measuredWidth", "Q", "(ILandroid/view/View;)I", "xOff", "yOff", "m0", "(Landroid/view/View;II)V", "D", "", "delay", "E", "(J)Z", "Lz6/l;", "onBalloonClickListener", "g0", "(Lz6/l;)V", "Lz6/m;", "onBalloonDismissListener", "h0", "(Lz6/m;)V", "Lz6/n;", "onBalloonOutsideTouchListener", "i0", "(Lz6/n;)V", "Landroid/view/View$OnTouchListener;", "onTouchListener", "l0", "(Landroid/view/View$OnTouchListener;)V", "k0", "Lz6/o;", "onBalloonOverlayClickListener", "j0", "(Lz6/o;)V", "R", "P", "onPause", "onDestroy", "LA6/a;", "e", "LA6/a;", "binding", "LA6/b;", IntegerTokenConverter.CONVERTER_KEY, "LA6/b;", "overlayBinding", "Landroid/widget/PopupWindow;", "j", "Landroid/widget/PopupWindow;", "bodyWindow", "k", "overlayWindow", "Lcom/skydoves/balloon/Balloon$a;", "<set-?>", "l", "Lcom/skydoves/balloon/Balloon$a;", "L", "()Lcom/skydoves/balloon/Balloon$a;", "balloonState", "m", "destroyed", "Landroid/os/Handler;", "n", "Le7/g;", "O", "()Landroid/os/Handler;", "handler", "Lz6/d;", "o", "I", "()Lz6/d;", "autoDismissRunnable", "Lz6/h;", "p", "K", "()Lz6/h;", "balloonPersistence", "q", "Landroid/content/Context;", "r", "Lcom/skydoves/balloon/Balloon$b;", "a", "b", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final class Balloon implements LifecycleObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final LayoutBalloonLibrarySkydovesBinding binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final LayoutBalloonOverlayLibrarySkydovesBinding overlayBinding;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final PopupWindow bodyWindow;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final PopupWindow overlayWindow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public EnumC7839a balloonState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean destroyed;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 handler;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 autoDismissRunnable;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 balloonPersistence;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final C7840b builder;

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$a */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/skydoves/balloon/Balloon$a;", "", "<init>", "(Ljava/lang/String;I)V", "ReadyToShow", "Shown", "Dismissed", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
    public enum EnumC7839a {
        ReadyToShow,
        Shown,
        Dismissed
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$b */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\tJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\tJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\tJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\tJ\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\tJ\u0017\u0010\u0019\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!R\u001e\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010#R\u001e\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u001e\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u001e\u0010(\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u001e\u0010)\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u001e\u0010*\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u001e\u0010+\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u001e\u0010,\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u001e\u0010-\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010#R\u001e\u0010.\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u001e\u0010/\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010#R\u001e\u00100\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010#R\u001e\u00101\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010#R\u001e\u00102\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u001e\u00103\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u001e\u00106\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001e\u00108\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b7\u0010#R\u001e\u0010:\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u001e\u0010<\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b;\u0010#R\u001e\u0010>\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b=\u0010#R\u001e\u0010@\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b?\u0010'R\u001e\u0010D\u001a\u00020A2\u0006\u0010\"\u001a\u00020A8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010H\u001a\u00020E2\u0006\u0010\"\u001a\u00020E8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010K\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\"\u0010O\u001a\u0004\u0018\u00010L2\b\u0010\"\u001a\u0004\u0018\u00010L8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001e\u0010Q\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bP\u0010#R\u001e\u0010S\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bR\u0010#R\u001e\u0010U\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bT\u0010#R\u001e\u0010W\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bV\u0010#R\u001e\u0010Y\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bX\u0010#R\u001e\u0010[\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bZ\u0010'R\u001e\u0010\\\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b'\u0010'R\u001e\u0010^\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b]\u0010#R\"\u0010`\u001a\u0004\u0018\u00010L2\b\u0010\"\u001a\u0004\u0018\u00010L8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b_\u0010NR\u001e\u0010a\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b#\u0010'R\u001e\u0010e\u001a\u00020b2\u0006\u0010\"\u001a\u00020b8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001e\u0010g\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bf\u0010#R\u001e\u0010i\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bh\u00105R\"\u0010m\u001a\u0004\u0018\u00010j2\b\u0010\"\u001a\u0004\u0018\u00010j8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001e\u0010o\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bn\u0010'R\u001e\u0010q\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bp\u0010#R\"\u0010u\u001a\u0004\u0018\u00010r2\b\u0010\"\u001a\u0004\u0018\u00010r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001e\u0010w\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\bv\u0010#R\"\u0010{\u001a\u0004\u0018\u00010x2\b\u0010\"\u001a\u0004\u0018\u00010x8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\by\u0010zR\"\u0010}\u001a\u0004\u0018\u00010L2\b\u0010\"\u001a\u0004\u0018\u00010L8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b|\u0010NR \u0010\u0081\u0001\u001a\u00020~2\u0006\u0010\"\u001a\u00020~8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0083\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010#R \u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010#R \u0010\u0087\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010#R \u0010\u0089\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010#R'\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u0010\"\u001a\u0005\u0018\u00010\u008a\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001f\u0010\u008e\u0001\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b5\u0010'R \u0010\u0090\u0001\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010'R'\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00012\t\u0010\"\u001a\u0005\u0018\u00010\u0091\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R%\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010\u0099\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u00105R \u0010\u009b\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010#R \u0010\u009d\u0001\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010'R'\u0010¡\u0001\u001a\u0005\u0018\u00010\u009e\u00012\t\u0010\"\u001a\u0005\u0018\u00010\u009e\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R#\u0010¥\u0001\u001a\u00030¢\u00012\u0007\u0010\"\u001a\u00030¢\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R'\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00012\t\u0010\"\u001a\u0005\u0018\u00010¦\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R'\u0010«\u0001\u001a\u0005\u0018\u00010¦\u00012\t\u0010\"\u001a\u0005\u0018\u00010¦\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¨\u0001R \u0010\u00ad\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u00105R \u0010¯\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b®\u0001\u00105R \u0010±\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b°\u0001\u00105R \u0010³\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b²\u0001\u00105R \u0010µ\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b´\u0001\u00105R\"\u0010¸\u0001\u001a\u00030¶\u00012\u0007\u0010\"\u001a\u00030¶\u00018\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010cR%\u0010»\u0001\u001a\u0004\u0018\u00010\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u00188\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R \u0010½\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b¼\u0001\u0010#R \u0010¿\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u0010#R#\u0010Ã\u0001\u001a\u00030À\u00012\u0007\u0010\"\u001a\u00030À\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R#\u0010Ç\u0001\u001a\u00030Ä\u00012\u0007\u0010\"\u001a\u00030Ä\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\"\u0010É\u0001\u001a\u00030¶\u00012\u0007\u0010\"\u001a\u00030¶\u00018\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bÈ\u0001\u0010cR#\u0010Í\u0001\u001a\u00030Ê\u00012\u0007\u0010\"\u001a\u00030Ê\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R \u0010Ï\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bÎ\u0001\u0010#R\"\u0010Ñ\u0001\u001a\u00030¶\u00012\u0007\u0010\"\u001a\u00030¶\u00018\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bÐ\u0001\u0010cR'\u0010Õ\u0001\u001a\u0005\u0018\u00010Ò\u00012\t\u0010\"\u001a\u0005\u0018\u00010Ò\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R \u0010×\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bÖ\u0001\u0010#R5\u0010Ü\u0001\u001a\f\u0012\u0005\u0012\u00030Ù\u0001\u0018\u00010Ø\u00012\u0010\u0010\"\u001a\f\u0012\u0005\u0012\u00030Ù\u0001\u0018\u00010Ø\u00018\u0006@FX\u0087\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R \u0010Þ\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bÝ\u0001\u00105R \u0010à\u0001\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bß\u0001\u0010#R \u0010â\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bá\u0001\u00105R \u0010ä\u0001\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0007\n\u0005\bã\u0001\u00105R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001¨\u0006ç\u0001"}, m34209d2 = {"Lcom/skydoves/balloon/Balloon$b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "value", IntegerTokenConverter.CONVERTER_KEY, "(I)Lcom/skydoves/balloon/Balloon$b;", "m", "j", "l", "k", "h", "Lz6/a;", "b", "(Lz6/a;)Lcom/skydoves/balloon/Balloon$b;", "c", "n", "", "o", "(F)Lcom/skydoves/balloon/Balloon$b;", "e", "Landroidx/lifecycle/LifecycleOwner;", "g", "(Landroidx/lifecycle/LifecycleOwner;)Lcom/skydoves/balloon/Balloon$b;", "", DateTokenConverter.CONVERTER_KEY, "(Z)Lcom/skydoves/balloon/Balloon$b;", "f", "Lcom/skydoves/balloon/Balloon;", "a", "()Lcom/skydoves/balloon/Balloon;", "<set-?>", "I", "width", "minWidth", "maxWidth", "F", "widthRatio", "minWidthRatio", "maxWidthRatio", "height", "paddingLeft", "paddingTop", "paddingRight", "paddingBottom", "marginRight", "marginLeft", "marginTop", "marginBottom", "p", "Z", "isVisibleArrow", "q", "arrowColor", "r", "arrowColorMatchBalloon", "s", "arrowHeight", "t", "arrowWidth", "u", "arrowPosition", "Lz6/c;", "v", "Lz6/c;", "arrowPositionRules", "Lz6/b;", "w", "Lz6/b;", "arrowOrientationRules", "x", "Lz6/a;", "arrowOrientation", "Landroid/graphics/drawable/Drawable;", "y", "Landroid/graphics/drawable/Drawable;", "arrowDrawable", "z", "arrowLeftPadding", "A", "arrowRightPadding", "B", "arrowTopPadding", "C", "arrowBottomPadding", "D", "arrowAlignAnchorPadding", "E", "arrowAlignAnchorPaddingRatio", "arrowElevation", "G", "backgroundColor", "H", "backgroundDrawable", "cornerRadius", "", "J", "Ljava/lang/CharSequence;", "text", "K", "textColor", "L", "textIsHtml", "Landroid/text/method/MovementMethod;", "M", "Landroid/text/method/MovementMethod;", "movementMethod", "N", "textSize", "O", "textTypeface", "Landroid/graphics/Typeface;", "P", "Landroid/graphics/Typeface;", "textTypefaceObject", "Q", "textGravity", "Lz6/u;", "R", "Lz6/u;", "textForm", "S", "iconDrawable", "Lz6/k;", "T", "Lz6/k;", "iconGravity", "U", "iconWidth", "V", "iconHeight", "W", "iconSpace", "X", "iconColor", "Lz6/j;", "Y", "Lz6/j;", "iconForm", "alpha", "a0", "elevation", "Landroid/view/View;", "b0", "Landroid/view/View;", "layout", "c0", "Ljava/lang/Integer;", "layoutRes", "d0", "isVisibleOverlay", "e0", "overlayColor", "f0", "overlayPadding", "Landroid/graphics/Point;", "g0", "Landroid/graphics/Point;", "overlayPosition", "LC6/e;", "h0", "LC6/e;", "overlayShape", "Landroid/view/View$OnTouchListener;", "i0", "Landroid/view/View$OnTouchListener;", "onBalloonTouchListener", "j0", "onBalloonOverlayTouchListener", "k0", "dismissWhenTouchOutside", "l0", "dismissWhenShowAgain", "m0", "dismissWhenClicked", "n0", "dismissWhenOverlayClicked", "o0", "dismissWhenLifecycleOnPause", "", "p0", "autoDismissDuration", "q0", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "r0", "balloonAnimationStyle", "s0", "balloonOverlayAnimationStyle", "Lz6/f;", "t0", "Lz6/f;", "balloonAnimation", "LC6/a;", "u0", "LC6/a;", "balloonOverlayAnimation", "v0", "circularDuration", "Lz6/g;", "w0", "Lz6/g;", "balloonHighlightAnimation", "x0", "balloonHighlightAnimationStyle", "y0", "balloonHighlightAnimationStartDelay", "", "z0", "Ljava/lang/String;", "preferenceName", "A0", "showTimes", "Lkotlin/Function0;", "Le7/E;", "B0", "Lt7/a;", "runIfReachedShowCounts", "C0", "isRtlLayout", "D0", "supportRtlLayoutFactor", "E0", "isFocusable", "F0", "isStatusBarVisible", "G0", "Landroid/content/Context;", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
    public static final class C7840b {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        public int arrowRightPadding;

        /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
        public int showTimes;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        public int arrowTopPadding;

        /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
        public InterfaceC10177a<Unit> runIfReachedShowCounts;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public int arrowBottomPadding;

        /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
        public boolean isRtlLayout;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public int arrowAlignAnchorPadding;

        /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
        public int supportRtlLayoutFactor;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public float arrowAlignAnchorPaddingRatio;

        /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
        public boolean isFocusable;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        public float arrowElevation;

        /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
        public boolean isStatusBarVisible;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata */
        @ColorInt
        public int backgroundColor;

        /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata */
        public Drawable backgroundDrawable;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata */
        @Px
        public float cornerRadius;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata */
        public CharSequence text;

        /* JADX INFO: renamed from: K, reason: from kotlin metadata */
        @ColorInt
        public int textColor;

        /* JADX INFO: renamed from: L, reason: from kotlin metadata */
        public boolean textIsHtml;

        /* JADX INFO: renamed from: M, reason: from kotlin metadata */
        public MovementMethod movementMethod;

        /* JADX INFO: renamed from: N, reason: from kotlin metadata */
        public float textSize;

        /* JADX INFO: renamed from: O, reason: from kotlin metadata */
        public int textTypeface;

        /* JADX INFO: renamed from: P, reason: from kotlin metadata */
        public Typeface textTypefaceObject;

        /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
        public int textGravity;

        /* JADX INFO: renamed from: R, reason: from kotlin metadata */
        public TextForm textForm;

        /* JADX INFO: renamed from: S, reason: from kotlin metadata */
        public Drawable iconDrawable;

        /* JADX INFO: renamed from: T, reason: from kotlin metadata */
        public IconGravity2 iconGravity;

        /* JADX INFO: renamed from: U, reason: from kotlin metadata */
        @Px
        public int iconWidth;

        /* JADX INFO: renamed from: V, reason: from kotlin metadata */
        @Px
        public int iconHeight;

        /* JADX INFO: renamed from: W, reason: from kotlin metadata */
        @Px
        public int iconSpace;

        /* JADX INFO: renamed from: X, reason: from kotlin metadata */
        @ColorInt
        public int iconColor;

        /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
        public IconForm iconForm;

        /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
        @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
        public float alpha;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Px
        public int width;

        /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
        public float elevation;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Px
        public int minWidth;

        /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
        public View layout;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Px
        public int maxWidth;

        /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
        @LayoutRes
        public Integer layoutRes;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
        public float widthRatio;

        /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
        public boolean isVisibleOverlay;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
        public float minWidthRatio;

        /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
        @ColorInt
        public int overlayColor;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
        public float maxWidthRatio;

        /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
        public float overlayPadding;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Px
        public int height;

        /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
        public Point overlayPosition;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Px
        public int paddingLeft;

        /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
        public BalloonOverlayShape4 overlayShape;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Px
        public int paddingTop;

        /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
        public View.OnTouchListener onBalloonTouchListener;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Px
        public int paddingRight;

        /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
        public View.OnTouchListener onBalloonOverlayTouchListener;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Px
        public int paddingBottom;

        /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
        public boolean dismissWhenTouchOutside;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Px
        public int marginRight;

        /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
        public boolean dismissWhenShowAgain;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @Px
        public int marginLeft;

        /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
        public boolean dismissWhenClicked;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @Px
        public int marginTop;

        /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
        public boolean dismissWhenOverlayClicked;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @Px
        public int marginBottom;

        /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
        public boolean dismissWhenLifecycleOnPause;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public boolean isVisibleArrow;

        /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
        public long autoDismissDuration;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @ColorInt
        public int arrowColor;

        /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
        public LifecycleOwner lifecycleOwner;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public boolean arrowColorMatchBalloon;

        /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
        @StyleRes
        public int balloonAnimationStyle;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @Px
        public int arrowHeight;

        /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
        @StyleRes
        public int balloonOverlayAnimationStyle;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        @Px
        public int arrowWidth;

        /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
        public BalloonAnimation balloonAnimation;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
        public float arrowPosition;

        /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
        public BallonOverlayAnimation balloonOverlayAnimation;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        public ArrowPositionRules arrowPositionRules;

        /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
        public long circularDuration;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        public ArrowOrientationRules arrowOrientationRules;

        /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
        public BalloonHighlightAnimation balloonHighlightAnimation;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        public ArrowOrientation arrowOrientation;

        /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
        @StyleRes
        public int balloonHighlightAnimationStyle;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        public Drawable arrowDrawable;

        /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
        public long balloonHighlightAnimationStartDelay;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        public int arrowLeftPadding;

        /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
        public String preferenceName;

        public C7840b(Context context) {
            Intrinsics3.m34267g(context, "context");
            this.context = context;
            this.width = Integer.MIN_VALUE;
            this.maxWidth = ContextExtension.m746b(context).x;
            this.height = Integer.MIN_VALUE;
            this.isVisibleArrow = true;
            this.arrowColor = Integer.MIN_VALUE;
            float f10 = 12;
            Resources system = Resources.getSystem();
            Intrinsics3.m34266f(system, "Resources.getSystem()");
            this.arrowHeight = MathJVM.m39427d(TypedValue.applyDimension(1, f10, system.getDisplayMetrics()));
            Resources system2 = Resources.getSystem();
            Intrinsics3.m34266f(system2, "Resources.getSystem()");
            this.arrowWidth = MathJVM.m39427d(TypedValue.applyDimension(1, f10, system2.getDisplayMetrics()));
            this.arrowPosition = 0.5f;
            this.arrowPositionRules = ArrowPositionRules.ALIGN_BALLOON;
            this.arrowOrientationRules = ArrowOrientationRules.ALIGN_FIXED;
            this.arrowOrientation = ArrowOrientation.BOTTOM;
            this.arrowAlignAnchorPaddingRatio = 2.5f;
            this.backgroundColor = ViewCompat.MEASURED_STATE_MASK;
            Resources system3 = Resources.getSystem();
            Intrinsics3.m34266f(system3, "Resources.getSystem()");
            this.cornerRadius = TypedValue.applyDimension(1, 5.0f, system3.getDisplayMetrics());
            this.text = "";
            this.textColor = -1;
            this.textSize = 12.0f;
            this.textGravity = 17;
            this.iconGravity = IconGravity2.START;
            float f11 = 28;
            Resources system4 = Resources.getSystem();
            Intrinsics3.m34266f(system4, "Resources.getSystem()");
            this.iconWidth = MathJVM.m39427d(TypedValue.applyDimension(1, f11, system4.getDisplayMetrics()));
            Resources system5 = Resources.getSystem();
            Intrinsics3.m34266f(system5, "Resources.getSystem()");
            this.iconHeight = MathJVM.m39427d(TypedValue.applyDimension(1, f11, system5.getDisplayMetrics()));
            Resources system6 = Resources.getSystem();
            Intrinsics3.m34266f(system6, "Resources.getSystem()");
            this.iconSpace = MathJVM.m39427d(TypedValue.applyDimension(1, 8, system6.getDisplayMetrics()));
            this.iconColor = Integer.MIN_VALUE;
            this.alpha = 1.0f;
            Resources system7 = Resources.getSystem();
            Intrinsics3.m34266f(system7, "Resources.getSystem()");
            this.elevation = TypedValue.applyDimension(1, 2.0f, system7.getDisplayMetrics());
            this.overlayShape = BalloonOverlayShape2.f864a;
            this.dismissWhenTouchOutside = true;
            this.dismissWhenOverlayClicked = true;
            this.autoDismissDuration = -1L;
            this.balloonAnimationStyle = Integer.MIN_VALUE;
            this.balloonOverlayAnimationStyle = Integer.MIN_VALUE;
            this.balloonAnimation = BalloonAnimation.FADE;
            this.balloonOverlayAnimation = BallonOverlayAnimation.FADE;
            this.circularDuration = 500L;
            this.balloonHighlightAnimation = BalloonHighlightAnimation.NONE;
            this.balloonHighlightAnimationStyle = Integer.MIN_VALUE;
            this.showTimes = 1;
            Resources resources = context.getResources();
            Intrinsics3.m34266f(resources, "context.resources");
            Configuration configuration = resources.getConfiguration();
            Intrinsics3.m34266f(configuration, "context.resources.configuration");
            boolean z9 = configuration.getLayoutDirection() == 1;
            this.isRtlLayout = z9;
            this.supportRtlLayoutFactor = Definition.m40741b(1, z9);
            this.isFocusable = true;
            this.isStatusBarVisible = true;
        }

        /* JADX INFO: renamed from: a */
        public final Balloon m26026a() {
            return new Balloon(this.context, this);
        }

        /* JADX INFO: renamed from: b */
        public final C7840b m26027b(ArrowOrientation value) {
            Intrinsics3.m34267g(value, "value");
            this.arrowOrientation = value;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final C7840b m26028c(@ColorInt int value) {
            this.backgroundColor = value;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final C7840b m26029d(boolean value) {
            this.dismissWhenTouchOutside = value;
            if (!value) {
                m26031f(value);
            }
            return this;
        }

        @TargetApi(21)
        /* JADX INFO: renamed from: e */
        public final C7840b m26030e(int value) {
            this.elevation = value;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C7840b m26031f(boolean value) {
            this.isFocusable = value;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C7840b m26032g(LifecycleOwner value) {
            this.lifecycleOwner = value;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final C7840b m26033h(int value) {
            this.paddingBottom = value;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final C7840b m26034i(int value) {
            m26035j(value);
            m26036k(value);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public final C7840b m26035j(int value) {
            this.paddingLeft = value;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final C7840b m26036k(int value) {
            this.paddingRight = value;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final C7840b m26037l(int value) {
            this.paddingTop = value;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final C7840b m26038m(int value) {
            m26037l(value);
            m26033h(value);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public final C7840b m26039n(@ColorInt int value) {
            this.textColor = value;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public final C7840b m26040o(float value) {
            this.textSize = ContextExtension.m748d(this.context, value);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$c */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lz6/d;", "a", "()Lz6/d;"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class C7841c extends Lambda implements InterfaceC10177a<AutoDismissRunnable> {
        public C7841c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AutoDismissRunnable invoke() {
            return new AutoDismissRunnable(Balloon.this);
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$d */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lz6/h;", "a", "()Lz6/h;"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class C7842d extends Lambda implements InterfaceC10177a<BalloonPersistence> {
        public C7842d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BalloonPersistence invoke() {
            return BalloonPersistence.INSTANCE.m40738a(Balloon.this.context);
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$e */
    /* JADX INFO: compiled from: ViewExtension.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class RunnableC7843e implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f26470e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f26471i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a f26472j;

        /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$e$a */
        /* JADX INFO: compiled from: ViewExtension.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"com/skydoves/balloon/extensions/ViewExtensionKt$circularUnRevealed$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
        public static final class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                RunnableC7843e.this.f26472j.invoke();
            }
        }

        public RunnableC7843e(View view, long j10, InterfaceC10177a interfaceC10177a) {
            this.f26470e = view;
            this.f26471i = j10;
            this.f26472j = interfaceC10177a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f26470e.isAttachedToWindow()) {
                View view = this.f26470e;
                Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, (view.getLeft() + this.f26470e.getRight()) / 2, (this.f26470e.getTop() + this.f26470e.getBottom()) / 2, Math.max(this.f26470e.getWidth(), this.f26470e.getHeight()), 0.0f);
                animatorCreateCircularReveal.setDuration(this.f26471i);
                animatorCreateCircularReveal.start();
                animatorCreateCircularReveal.addListener(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$f */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class C7844f extends Lambda implements InterfaceC10177a<Unit> {
        public C7844f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Balloon.this.balloonState = EnumC7839a.Dismissed;
            Balloon.this.bodyWindow.dismiss();
            Balloon.this.overlayWindow.dismiss();
            Balloon.this.m25956O().removeCallbacks(Balloon.this.m25989I());
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$g */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/os/Handler;", "a", "()Landroid/os/Handler;"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class C7845g extends Lambda implements InterfaceC10177a<Handler> {

        /* JADX INFO: renamed from: e */
        public static final C7845g f26475e = new C7845g();

        public C7845g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$h */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m34209d2 = {"Le7/E;", "run", "()V", "com/skydoves/balloon/Balloon$initializeArrow$1$3", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class RunnableC7846h implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AppCompatImageView f26476e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Balloon f26477i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f26478j;

        public RunnableC7846h(AppCompatImageView appCompatImageView, Balloon balloon, View view) {
            this.f26476e = appCompatImageView;
            this.f26477i = balloon;
            this.f26478j = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f26477i.getClass();
            this.f26477i.m26024y(this.f26478j);
            int i10 = C10772e.f42373a[this.f26477i.builder.arrowOrientation.ordinal()];
            if (i10 == 1) {
                this.f26476e.setRotation(180.0f);
                this.f26476e.setX(this.f26477i.m25987G(this.f26478j));
                AppCompatImageView appCompatImageView = this.f26476e;
                RadiusLayout radiusLayout = this.f26477i.binding.f245d;
                Intrinsics3.m34266f(radiusLayout, "binding.balloonCard");
                float y9 = radiusLayout.getY();
                RadiusLayout radiusLayout2 = this.f26477i.binding.f245d;
                Intrinsics3.m34266f(radiusLayout2, "binding.balloonCard");
                appCompatImageView.setY((y9 + radiusLayout2.getHeight()) - 1);
                ViewCompat.setElevation(this.f26476e, this.f26477i.builder.arrowElevation);
                if (this.f26477i.builder.arrowColorMatchBalloon) {
                    AppCompatImageView appCompatImageView2 = this.f26476e;
                    Resources resources = this.f26476e.getResources();
                    Balloon balloon = this.f26477i;
                    AppCompatImageView appCompatImageView3 = this.f26476e;
                    Intrinsics3.m34266f(appCompatImageView3, "this");
                    float x9 = this.f26476e.getX();
                    RadiusLayout radiusLayout3 = this.f26477i.binding.f245d;
                    Intrinsics3.m34266f(radiusLayout3, "binding.balloonCard");
                    appCompatImageView2.setForeground(new BitmapDrawable(resources, balloon.m26023x(appCompatImageView3, x9, radiusLayout3.getHeight())));
                }
            } else if (i10 == 2) {
                this.f26476e.setRotation(0.0f);
                this.f26476e.setX(this.f26477i.m25987G(this.f26478j));
                AppCompatImageView appCompatImageView4 = this.f26476e;
                RadiusLayout radiusLayout4 = this.f26477i.binding.f245d;
                Intrinsics3.m34266f(radiusLayout4, "binding.balloonCard");
                appCompatImageView4.setY((radiusLayout4.getY() - this.f26477i.builder.arrowHeight) + 1);
                if (this.f26477i.builder.arrowColorMatchBalloon) {
                    AppCompatImageView appCompatImageView5 = this.f26476e;
                    Resources resources2 = this.f26476e.getResources();
                    Balloon balloon2 = this.f26477i;
                    AppCompatImageView appCompatImageView6 = this.f26476e;
                    Intrinsics3.m34266f(appCompatImageView6, "this");
                    appCompatImageView5.setForeground(new BitmapDrawable(resources2, balloon2.m26023x(appCompatImageView6, this.f26476e.getX(), 0.0f)));
                }
            } else if (i10 == 3) {
                this.f26476e.setRotation(-90.0f);
                AppCompatImageView appCompatImageView7 = this.f26476e;
                RadiusLayout radiusLayout5 = this.f26477i.binding.f245d;
                Intrinsics3.m34266f(radiusLayout5, "binding.balloonCard");
                appCompatImageView7.setX((radiusLayout5.getX() - this.f26477i.builder.arrowHeight) + 1 + Math.abs((this.f26477i.builder.arrowWidth - this.f26477i.builder.arrowHeight) / 2));
                this.f26476e.setY(this.f26477i.m25988H(this.f26478j));
                if (this.f26477i.builder.arrowColorMatchBalloon) {
                    AppCompatImageView appCompatImageView8 = this.f26476e;
                    Resources resources3 = this.f26476e.getResources();
                    Balloon balloon3 = this.f26477i;
                    AppCompatImageView appCompatImageView9 = this.f26476e;
                    Intrinsics3.m34266f(appCompatImageView9, "this");
                    appCompatImageView8.setForeground(new BitmapDrawable(resources3, balloon3.m26023x(appCompatImageView9, 0.0f, this.f26476e.getY())));
                }
            } else {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f26476e.setRotation(90.0f);
                AppCompatImageView appCompatImageView10 = this.f26476e;
                RadiusLayout radiusLayout6 = this.f26477i.binding.f245d;
                Intrinsics3.m34266f(radiusLayout6, "binding.balloonCard");
                float x10 = radiusLayout6.getX();
                RadiusLayout radiusLayout7 = this.f26477i.binding.f245d;
                Intrinsics3.m34266f(radiusLayout7, "binding.balloonCard");
                appCompatImageView10.setX(((x10 + radiusLayout7.getWidth()) - 1) - Math.abs((this.f26477i.builder.arrowWidth - this.f26477i.builder.arrowHeight) / 2));
                this.f26476e.setY(this.f26477i.m25988H(this.f26478j));
                if (this.f26477i.builder.arrowColorMatchBalloon) {
                    AppCompatImageView appCompatImageView11 = this.f26476e;
                    Resources resources4 = this.f26476e.getResources();
                    Balloon balloon4 = this.f26477i;
                    AppCompatImageView appCompatImageView12 = this.f26476e;
                    Intrinsics3.m34266f(appCompatImageView12, "this");
                    RadiusLayout radiusLayout8 = this.f26477i.binding.f245d;
                    Intrinsics3.m34266f(radiusLayout8, "binding.balloonCard");
                    appCompatImageView11.setForeground(new BitmapDrawable(resources4, balloon4.m26023x(appCompatImageView12, radiusLayout8.getWidth(), this.f26476e.getY())));
                }
            }
            ViewExtension.m761d(this.f26476e, this.f26477i.builder.isVisibleArrow);
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$i */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class ViewOnClickListenerC7847i implements View.OnClickListener {
        public ViewOnClickListenerC7847i(OnBalloonClickListener onBalloonClickListener) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (Balloon.this.builder.dismissWhenClicked) {
                Balloon.this.m25984D();
            }
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$j */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "onDismiss", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class C7848j implements PopupWindow.OnDismissListener {
        public C7848j(OnBalloonDismissListener onBalloonDismissListener) {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            Balloon.this.m26021q0();
            Balloon.this.m25984D();
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$k */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"com/skydoves/balloon/Balloon$k", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
    public static final class ViewOnTouchListenerC7849k implements View.OnTouchListener {
        public ViewOnTouchListenerC7849k(OnBalloonOutsideTouchListener onBalloonOutsideTouchListener) {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent event) {
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(event, "event");
            if (event.getAction() != 4) {
                return false;
            }
            if (!Balloon.this.builder.dismissWhenTouchOutside) {
                return true;
            }
            Balloon.this.m25984D();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$l */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class ViewOnClickListenerC7850l implements View.OnClickListener {
        public ViewOnClickListenerC7850l(OnBalloonOverlayClickListener onBalloonOverlayClickListener) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (Balloon.this.builder.dismissWhenOverlayClicked) {
                Balloon.this.m25984D();
            }
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$m */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class RunnableC7851m implements Runnable {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f26484i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Balloon f26485j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f26486k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f26487l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int f26488m;

        public RunnableC7851m(View view, Balloon balloon, View view2, int i10, int i11) {
            this.f26484i = view;
            this.f26485j = balloon;
            this.f26486k = view2;
            this.f26487l = i10;
            this.f26488m = i11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    if (Balloon.this.getBalloonState() != EnumC7839a.ReadyToShow) {
                        return;
                    }
                    String str = Balloon.this.builder.preferenceName;
                    if (str != null) {
                        if (!Balloon.this.m25991K().m40737g(str, Balloon.this.builder.showTimes)) {
                            InterfaceC10177a<Unit> interfaceC10177a = Balloon.this.builder.runIfReachedShowCounts;
                            if (interfaceC10177a != null) {
                                interfaceC10177a.invoke();
                                return;
                            }
                            return;
                        }
                        Balloon.this.m25991K().m40736f(str);
                    }
                    Balloon.this.balloonState = EnumC7839a.Shown;
                    long j10 = Balloon.this.builder.autoDismissDuration;
                    if (j10 != -1) {
                        Balloon.this.m25985E(j10);
                    }
                    Balloon.this.m26010e0();
                    Balloon.this.binding.getRoot().measure(0, 0);
                    Balloon.this.bodyWindow.setWidth(Balloon.this.m25997R());
                    Balloon.this.bodyWindow.setHeight(Balloon.this.m25995P());
                    VectorTextView vectorTextView = Balloon.this.binding.f247f;
                    Intrinsics3.m34266f(vectorTextView, "this.binding.balloonText");
                    vectorTextView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    Balloon.this.m26000U(this.f26484i);
                    Balloon.this.m26002W();
                    Balloon.this.m25982B();
                    Balloon.this.m26019o0(this.f26484i);
                    Balloon.this.m25981A();
                    Balloon.this.m26020p0();
                    this.f26485j.bodyWindow.showAsDropDown(this.f26486k, this.f26485j.builder.supportRtlLayoutFactor * (((this.f26486k.getMeasuredWidth() / 2) - (this.f26485j.m25997R() / 2)) + this.f26487l), this.f26488m);
                } catch (Throwable unused) {
                    Balloon.this.m25984D();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$n */
    /* JADX INFO: compiled from: Balloon.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class RunnableC7852n implements Runnable {

        /* JADX INFO: renamed from: com.skydoves.balloon.Balloon$n$a */
        /* JADX INFO: compiled from: Balloon.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "run", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                Animation animationM25990J = Balloon.this.m25990J();
                if (animationM25990J != null) {
                    Balloon.this.binding.f243b.startAnimation(animationM25990J);
                }
            }
        }

        public RunnableC7852n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            new Handler(Looper.getMainLooper()).postDelayed(new a(), Balloon.this.builder.balloonHighlightAnimationStartDelay);
        }
    }

    public Balloon(Context context, C7840b builder) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(builder, "builder");
        this.context = context;
        this.builder = builder;
        LayoutBalloonLibrarySkydovesBinding layoutBalloonLibrarySkydovesBindingM217c = LayoutBalloonLibrarySkydovesBinding.m217c(LayoutInflater.from(context), null, false);
        Intrinsics3.m34266f(layoutBalloonLibrarySkydovesBindingM217c, "LayoutBalloonLibrarySkyd…om(context), null, false)");
        this.binding = layoutBalloonLibrarySkydovesBindingM217c;
        LayoutBalloonOverlayLibrarySkydovesBinding layoutBalloonOverlayLibrarySkydovesBindingM220c = LayoutBalloonOverlayLibrarySkydovesBinding.m220c(LayoutInflater.from(context), null, false);
        Intrinsics3.m34266f(layoutBalloonOverlayLibrarySkydovesBindingM220c, "LayoutBalloonOverlayLibr…om(context), null, false)");
        this.overlayBinding = layoutBalloonOverlayLibrarySkydovesBindingM220c;
        this.balloonState = EnumC7839a.ReadyToShow;
        builder.getClass();
        Lazy7 lazy7 = Lazy7.NONE;
        this.handler = LazyJVM.m27661a(lazy7, C7845g.f26475e);
        this.autoDismissRunnable = LazyJVM.m27661a(lazy7, new C7841c());
        this.balloonPersistence = LazyJVM.m27661a(lazy7, new C7842d());
        this.bodyWindow = new PopupWindow(layoutBalloonLibrarySkydovesBindingM217c.getRoot(), -2, -2);
        this.overlayWindow = new PopupWindow(layoutBalloonOverlayLibrarySkydovesBindingM220c.getRoot(), -1, -1);
        m25983C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final Handler m25956O() {
        return (Handler) this.handler.getValue();
    }

    /* JADX INFO: renamed from: n0 */
    public static /* synthetic */ void m25971n0(Balloon balloon, View view, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        balloon.m26018m0(view, i10, i11);
    }

    /* JADX INFO: renamed from: A */
    public final void m25981A() {
        C7840b c7840b = this.builder;
        int i10 = c7840b.balloonAnimationStyle;
        if (i10 != Integer.MIN_VALUE) {
            this.bodyWindow.setAnimationStyle(i10);
            return;
        }
        int i11 = C10772e.f42379g[c7840b.balloonAnimation.ordinal()];
        if (i11 == 1) {
            this.bodyWindow.setAnimationStyle(C10786s.f42413a);
            return;
        }
        if (i11 == 2) {
            View contentView = this.bodyWindow.getContentView();
            Intrinsics3.m34266f(contentView, "bodyWindow.contentView");
            ViewExtension.m758a(contentView, this.builder.circularDuration);
            this.bodyWindow.setAnimationStyle(C10786s.f42415c);
            return;
        }
        if (i11 == 3) {
            this.bodyWindow.setAnimationStyle(C10786s.f42414b);
        } else if (i11 == 4) {
            this.bodyWindow.setAnimationStyle(C10786s.f42417e);
        } else {
            if (i11 != 5) {
                return;
            }
            this.bodyWindow.setAnimationStyle(C10786s.f42416d);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m25982B() {
        C7840b c7840b = this.builder;
        if (c7840b.balloonOverlayAnimationStyle != Integer.MIN_VALUE) {
            this.overlayWindow.setAnimationStyle(c7840b.balloonAnimationStyle);
            return;
        }
        if (C10772e.f42380h[c7840b.balloonOverlayAnimation.ordinal()] != 1) {
            this.overlayWindow.setAnimationStyle(C10786s.f42416d);
        } else {
            this.overlayWindow.setAnimationStyle(C10786s.f42414b);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m25983C() {
        Lifecycle lifecycle;
        m26001V();
        m26006a0();
        m26007b0();
        m26003X();
        m26002W();
        m26005Z();
        m26004Y();
        FrameLayout root = this.binding.getRoot();
        Intrinsics3.m34266f(root, "binding.root");
        m26025z(root);
        C7840b c7840b = this.builder;
        LifecycleOwner lifecycleOwner = c7840b.lifecycleOwner;
        if (lifecycleOwner == null) {
            Object obj = this.context;
            if (obj instanceof LifecycleOwner) {
                c7840b.m26032g((LifecycleOwner) obj);
                ((LifecycleOwner) this.context).getLifecycle().addObserver(this);
                return;
            }
        }
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(this);
    }

    /* JADX INFO: renamed from: D */
    public final void m25984D() {
        if (this.balloonState != EnumC7839a.Shown) {
            this.balloonState = EnumC7839a.Dismissed;
            return;
        }
        C7844f c7844f = new C7844f();
        if (this.builder.balloonAnimation != BalloonAnimation.CIRCULAR) {
            c7844f.invoke();
            return;
        }
        View contentView = this.bodyWindow.getContentView();
        Intrinsics3.m34266f(contentView, "this.bodyWindow.contentView");
        contentView.post(new RunnableC7843e(contentView, this.builder.circularDuration, c7844f));
    }

    /* JADX INFO: renamed from: E */
    public final boolean m25985E(long delay) {
        return m25956O().postDelayed(m25989I(), delay);
    }

    /* JADX INFO: renamed from: F */
    public final Bitmap m25986F(Drawable drawable, int width, int height) {
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        Intrinsics3.m34266f(bitmap, "bitmap");
        return bitmap;
    }

    /* JADX INFO: renamed from: G */
    public final float m25987G(View anchor) {
        FrameLayout frameLayout = this.binding.f246e;
        Intrinsics3.m34266f(frameLayout, "binding.balloonContent");
        int i10 = ViewExtension.m760c(frameLayout).x;
        int i11 = ViewExtension.m760c(anchor).x;
        float fM25998S = m25998S();
        float fM25997R = m25997R() - fM25998S;
        C7840b c7840b = this.builder;
        float f10 = (fM25997R - c7840b.marginRight) - c7840b.marginLeft;
        float f11 = c7840b.arrowHeight / 2.0f;
        int i12 = C10772e.f42376d[c7840b.arrowPositionRules.ordinal()];
        if (i12 == 1) {
            FrameLayout frameLayout2 = this.binding.f248g;
            Intrinsics3.m34266f(frameLayout2, "binding.balloonWrapper");
            return (frameLayout2.getWidth() * this.builder.arrowPosition) - f11;
        }
        if (i12 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (anchor.getWidth() + i11 < i10) {
            return fM25998S;
        }
        if (m25997R() + i10 >= i11) {
            float width = (((anchor.getWidth() * this.builder.arrowPosition) + i11) - i10) - f11;
            if (width <= m25994N()) {
                return fM25998S;
            }
            if (width <= m25997R() - m25994N()) {
                return width;
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: H */
    public final float m25988H(View anchor) {
        int iM759b = ViewExtension.m759b(anchor, this.builder.isStatusBarVisible);
        FrameLayout frameLayout = this.binding.f246e;
        Intrinsics3.m34266f(frameLayout, "binding.balloonContent");
        int i10 = ViewExtension.m760c(frameLayout).y - iM759b;
        int i11 = ViewExtension.m760c(anchor).y - iM759b;
        float fM25998S = m25998S();
        float fM25995P = m25995P() - fM25998S;
        C7840b c7840b = this.builder;
        float f10 = (fM25995P - c7840b.marginTop) - c7840b.marginBottom;
        int i12 = c7840b.arrowHeight / 2;
        int i13 = C10772e.f42377e[c7840b.arrowPositionRules.ordinal()];
        if (i13 == 1) {
            FrameLayout frameLayout2 = this.binding.f248g;
            Intrinsics3.m34266f(frameLayout2, "binding.balloonWrapper");
            return (frameLayout2.getHeight() * this.builder.arrowPosition) - i12;
        }
        if (i13 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (anchor.getHeight() + i11 < i10) {
            return fM25998S;
        }
        if (m25995P() + i10 >= i11) {
            float height = (((anchor.getHeight() * this.builder.arrowPosition) + i11) - i10) - i12;
            if (height <= m25994N()) {
                return fM25998S;
            }
            if (height <= m25995P() - m25994N()) {
                return height;
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: I */
    public final AutoDismissRunnable m25989I() {
        return (AutoDismissRunnable) this.autoDismissRunnable.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final Animation m25990J() {
        C7840b c7840b = this.builder;
        int i10 = c7840b.balloonHighlightAnimationStyle;
        if (i10 == Integer.MIN_VALUE) {
            if (C10772e.f42382j[c7840b.balloonHighlightAnimation.ordinal()] != 1) {
                return null;
            }
            C7840b c7840b2 = this.builder;
            if (c7840b2.isVisibleArrow) {
                int i11 = C10772e.f42381i[c7840b2.arrowOrientation.ordinal()];
                if (i11 == 1) {
                    i10 = C10783p.f42401a;
                } else if (i11 == 2) {
                    i10 = C10783p.f42405e;
                } else if (i11 == 3) {
                    i10 = C10783p.f42404d;
                } else {
                    if (i11 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = C10783p.f42403c;
                }
            } else {
                i10 = C10783p.f42402b;
            }
        }
        return AnimationUtils.loadAnimation(this.context, i10);
    }

    /* JADX INFO: renamed from: K */
    public final BalloonPersistence m25991K() {
        return (BalloonPersistence) this.balloonPersistence.getValue();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final EnumC7839a getBalloonState() {
        return this.balloonState;
    }

    /* JADX INFO: renamed from: M */
    public final Tuples<Integer, Integer> m25993M(float x9, float y9) {
        int pixel;
        int pixel2;
        RadiusLayout radiusLayout = this.binding.f245d;
        Intrinsics3.m34266f(radiusLayout, "binding.balloonCard");
        Drawable background = radiusLayout.getBackground();
        Intrinsics3.m34266f(background, "binding.balloonCard.background");
        RadiusLayout radiusLayout2 = this.binding.f245d;
        Intrinsics3.m34266f(radiusLayout2, "binding.balloonCard");
        int width = radiusLayout2.getWidth() + 1;
        RadiusLayout radiusLayout3 = this.binding.f245d;
        Intrinsics3.m34266f(radiusLayout3, "binding.balloonCard");
        Bitmap bitmapM25986F = m25986F(background, width, radiusLayout3.getHeight() + 1);
        int i10 = C10772e.f42375c[this.builder.arrowOrientation.ordinal()];
        if (i10 == 1 || i10 == 2) {
            int i11 = (int) y9;
            pixel = bitmapM25986F.getPixel((int) ((this.builder.arrowHeight / 2.0f) + x9), i11);
            pixel2 = bitmapM25986F.getPixel((int) (x9 - (this.builder.arrowHeight / 2.0f)), i11);
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            int i12 = (int) x9;
            pixel = bitmapM25986F.getPixel(i12, (int) ((this.builder.arrowHeight / 2.0f) + y9));
            pixel2 = bitmapM25986F.getPixel(i12, (int) (y9 - (this.builder.arrowHeight / 2.0f)));
        }
        return new Tuples<>(Integer.valueOf(pixel), Integer.valueOf(pixel2));
    }

    /* JADX INFO: renamed from: N */
    public final int m25994N() {
        return this.builder.arrowHeight * 2;
    }

    /* JADX INFO: renamed from: P */
    public final int m25995P() {
        int i10 = this.builder.height;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        FrameLayout root = this.binding.getRoot();
        Intrinsics3.m34266f(root, "this.binding.root");
        return root.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: Q */
    public final int m25996Q(int measuredWidth, View rootView) {
        int i10;
        int i11;
        int iM40826j;
        int i12 = ContextExtension.m746b(this.context).x;
        int paddingLeft = rootView.getPaddingLeft() + rootView.getPaddingRight();
        C7840b c7840b = this.builder;
        if (c7840b.iconDrawable != null) {
            i10 = c7840b.iconWidth;
            i11 = c7840b.iconSpace;
        } else {
            i10 = c7840b.marginRight + c7840b.marginLeft;
            i11 = c7840b.arrowHeight * 2;
        }
        int i13 = paddingLeft + i10 + i11;
        int i14 = i12 - i13;
        float f10 = c7840b.widthRatio;
        if (f10 != 0.0f) {
            iM40826j = (int) (i12 * f10);
        } else {
            if (c7840b.minWidthRatio == 0.0f && c7840b.maxWidthRatio == 0.0f) {
                int i15 = c7840b.width;
                return (i15 == Integer.MIN_VALUE || i15 > i12) ? _Ranges.m40822f(measuredWidth, i14) : i15 - i13;
            }
            float f11 = c7840b.maxWidthRatio;
            if (f11 == 0.0f) {
                f11 = 1.0f;
            }
            FrameLayout root = this.binding.getRoot();
            Intrinsics3.m34266f(root, "binding.root");
            float f12 = i12;
            iM40826j = _Ranges.m40826j(root.getMeasuredWidth(), (int) (this.builder.minWidthRatio * f12), (int) (f12 * f11));
        }
        return iM40826j - i13;
    }

    /* JADX INFO: renamed from: R */
    public final int m25997R() {
        int i10 = ContextExtension.m746b(this.context).x;
        C7840b c7840b = this.builder;
        float f10 = c7840b.widthRatio;
        if (f10 != 0.0f) {
            return (int) (i10 * f10);
        }
        if (c7840b.minWidthRatio != 0.0f || c7840b.maxWidthRatio != 0.0f) {
            float f11 = c7840b.maxWidthRatio;
            if (f11 == 0.0f) {
                f11 = 1.0f;
            }
            FrameLayout root = this.binding.getRoot();
            Intrinsics3.m34266f(root, "binding.root");
            float f12 = i10;
            return _Ranges.m40826j(root.getMeasuredWidth(), (int) (this.builder.minWidthRatio * f12), (int) (f12 * f11));
        }
        int i11 = c7840b.width;
        if (i11 != Integer.MIN_VALUE) {
            return _Ranges.m40822f(i11, i10);
        }
        FrameLayout root2 = this.binding.getRoot();
        Intrinsics3.m34266f(root2, "binding.root");
        int measuredWidth = root2.getMeasuredWidth();
        C7840b c7840b2 = this.builder;
        return _Ranges.m40826j(measuredWidth, c7840b2.minWidth, c7840b2.maxWidth);
    }

    /* JADX INFO: renamed from: S */
    public final float m25998S() {
        C7840b c7840b = this.builder;
        return (c7840b.arrowHeight * c7840b.arrowAlignAnchorPaddingRatio) + c7840b.arrowAlignAnchorPadding;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m25999T() {
        C7840b c7840b = this.builder;
        return (c7840b.layoutRes == null && c7840b.layout == null) ? false : true;
    }

    /* JADX INFO: renamed from: U */
    public final void m26000U(View anchor) {
        AppCompatImageView appCompatImageView = this.binding.f244c;
        C7840b c7840b = this.builder;
        appCompatImageView.setLayoutParams(new FrameLayout.LayoutParams(c7840b.arrowWidth, c7840b.arrowHeight));
        appCompatImageView.setAlpha(this.builder.alpha);
        Drawable drawable = this.builder.arrowDrawable;
        if (drawable != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
        C7840b c7840b2 = this.builder;
        appCompatImageView.setPadding(c7840b2.arrowLeftPadding, c7840b2.arrowTopPadding, c7840b2.arrowRightPadding, c7840b2.arrowBottomPadding);
        C7840b c7840b3 = this.builder;
        int i10 = c7840b3.arrowColor;
        if (i10 != Integer.MIN_VALUE) {
            ImageViewCompat.setImageTintList(appCompatImageView, ColorStateList.valueOf(i10));
        } else {
            ImageViewCompat.setImageTintList(appCompatImageView, ColorStateList.valueOf(c7840b3.backgroundColor));
        }
        appCompatImageView.setOutlineProvider(ViewOutlineProvider.BOUNDS);
        this.binding.f245d.post(new RunnableC7846h(appCompatImageView, this, anchor));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: V */
    public final void m26001V() {
        RadiusLayout radiusLayout = this.binding.f245d;
        radiusLayout.setAlpha(this.builder.alpha);
        radiusLayout.setRadius(this.builder.cornerRadius);
        ViewCompat.setElevation(radiusLayout, this.builder.elevation);
        Drawable drawable = this.builder.backgroundDrawable;
        Drawable drawable2 = drawable;
        if (drawable == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.builder.backgroundColor);
            gradientDrawable.setCornerRadius(this.builder.cornerRadius);
            Unit unit = Unit.f31232a;
            drawable2 = gradientDrawable;
        }
        radiusLayout.setBackground(drawable2);
        C7840b c7840b = this.builder;
        radiusLayout.setPadding(c7840b.paddingLeft, c7840b.paddingTop, c7840b.paddingRight, c7840b.paddingBottom);
    }

    /* JADX INFO: renamed from: W */
    public final void m26002W() {
        C7840b c7840b = this.builder;
        int i10 = c7840b.arrowHeight - 1;
        int i11 = (int) c7840b.elevation;
        FrameLayout frameLayout = this.binding.f246e;
        int i12 = C10772e.f42378f[c7840b.arrowOrientation.ordinal()];
        if (i12 == 1) {
            frameLayout.setPadding(i10, i11, i10, i11);
            return;
        }
        if (i12 == 2) {
            frameLayout.setPadding(i10, i11, i10, i11);
        } else if (i12 == 3) {
            frameLayout.setPadding(i11, i10, i11, _Ranges.m40819c(i10, i11));
        } else {
            if (i12 != 4) {
                return;
            }
            frameLayout.setPadding(i11, i10, i11, _Ranges.m40819c(i10, i11));
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m26003X() {
        if (m25999T()) {
            m26008c0();
        } else {
            m26009d0();
            m26010e0();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m26004Y() {
        this.builder.getClass();
        m26012g0(null);
        this.builder.getClass();
        m26013h0(null);
        this.builder.getClass();
        m26014i0(null);
        m26017l0(this.builder.onBalloonTouchListener);
        this.builder.getClass();
        m26015j0(null);
        m26016k0(this.builder.onBalloonOverlayTouchListener);
    }

    /* JADX INFO: renamed from: Z */
    public final void m26005Z() {
        C7840b c7840b = this.builder;
        if (c7840b.isVisibleOverlay) {
            BalloonAnchorOverlayView balloonAnchorOverlayView = this.overlayBinding.f250b;
            balloonAnchorOverlayView.setOverlayColor(c7840b.overlayColor);
            balloonAnchorOverlayView.setOverlayPadding(this.builder.overlayPadding);
            balloonAnchorOverlayView.setOverlayPosition(this.builder.overlayPosition);
            balloonAnchorOverlayView.setBalloonOverlayShape(this.builder.overlayShape);
            this.overlayWindow.setClippingEnabled(false);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m26006a0() {
        ViewGroup.LayoutParams layoutParams = this.binding.f248g.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        C7840b c7840b = this.builder;
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(c7840b.marginLeft, c7840b.marginTop, c7840b.marginRight, c7840b.marginBottom);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m26007b0() {
        PopupWindow popupWindow = this.bodyWindow;
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(this.builder.isFocusable);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setElevation(this.builder.elevation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: c0 */
    public final void m26008c0() {
        View viewInflate;
        Integer num = this.builder.layoutRes;
        if (num != null) {
            viewInflate = LayoutInflater.from(this.context).inflate(num.intValue(), (ViewGroup) this.binding.f245d, false);
            if (viewInflate == null) {
                viewInflate = this.builder.layout;
            }
        } else {
            viewInflate = this.builder.layout;
        }
        if (viewInflate == null) {
            throw new IllegalArgumentException("The custom layout is null.");
        }
        this.binding.f245d.removeAllViews();
        this.binding.f245d.addView(viewInflate);
        RadiusLayout radiusLayout = this.binding.f245d;
        Intrinsics3.m34266f(radiusLayout, "binding.balloonCard");
        m26022r0(radiusLayout);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m26009d0() {
        VectorTextView vectorTextView = this.binding.f247f;
        IconForm iconForm = this.builder.iconForm;
        if (iconForm != null) {
            TextViewExtension.m755b(vectorTextView, iconForm);
        } else {
            Context context = vectorTextView.getContext();
            Intrinsics3.m34266f(context, "context");
            IconForm.a aVar = new IconForm.a(context);
            aVar.m40750b(this.builder.iconDrawable);
            aVar.m40755g(this.builder.iconWidth);
            aVar.m40753e(this.builder.iconHeight);
            aVar.m40752d(this.builder.iconColor);
            aVar.m40754f(this.builder.iconSpace);
            aVar.m40751c(this.builder.iconGravity);
            Unit unit = Unit.f31232a;
            TextViewExtension.m755b(vectorTextView, aVar.m40749a());
        }
        vectorTextView.m26046b(this.builder.isRtlLayout);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m26010e0() {
        VectorTextView vectorTextView = this.binding.f247f;
        TextForm textForm = this.builder.textForm;
        if (textForm != null) {
            TextViewExtension.m756c(vectorTextView, textForm);
        } else {
            Context context = vectorTextView.getContext();
            Intrinsics3.m34266f(context, "context");
            TextForm.a aVar = new TextForm.a(context);
            aVar.m40765b(this.builder.text);
            aVar.m40769f(this.builder.textSize);
            aVar.m40766c(this.builder.textColor);
            aVar.m40768e(this.builder.textIsHtml);
            aVar.m40767d(this.builder.textGravity);
            aVar.m40770g(this.builder.textTypeface);
            aVar.m40771h(this.builder.textTypefaceObject);
            vectorTextView.setMovementMethod(this.builder.movementMethod);
            Unit unit = Unit.f31232a;
            TextViewExtension.m756c(vectorTextView, aVar.m40764a());
        }
        Intrinsics3.m34266f(vectorTextView, "this");
        RadiusLayout radiusLayout = this.binding.f245d;
        Intrinsics3.m34266f(radiusLayout, "binding.balloonCard");
        m26011f0(vectorTextView, radiusLayout);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m26011f0(AppCompatTextView textView, View rootView) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        Context context = textView.getContext();
        Intrinsics3.m34266f(context, "context");
        textView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ContextExtension.m746b(context).y, 0));
        textView.setMaxWidth(m25996Q(textView.getMeasuredWidth(), rootView));
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        Intrinsics3.m34266f(compoundDrawablesRelative, "compoundDrawablesRelative");
        if (DrawableExtension.m751c(compoundDrawablesRelative)) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Intrinsics3.m34266f(compoundDrawablesRelative2, "compoundDrawablesRelative");
            textView.setMinHeight(DrawableExtension.m750b(compoundDrawablesRelative2));
            return;
        }
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics3.m34266f(compoundDrawables, "compoundDrawables");
        if (DrawableExtension.m751c(compoundDrawables)) {
            Drawable[] compoundDrawables2 = textView.getCompoundDrawables();
            Intrinsics3.m34266f(compoundDrawables2, "compoundDrawables");
            textView.setMinHeight(DrawableExtension.m750b(compoundDrawables2));
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m26012g0(OnBalloonClickListener onBalloonClickListener) {
        this.binding.f248g.setOnClickListener(new ViewOnClickListenerC7847i(onBalloonClickListener));
    }

    /* JADX INFO: renamed from: h0 */
    public final void m26013h0(OnBalloonDismissListener onBalloonDismissListener) {
        this.bodyWindow.setOnDismissListener(new C7848j(onBalloonDismissListener));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m26014i0(OnBalloonOutsideTouchListener onBalloonOutsideTouchListener) {
        this.bodyWindow.setTouchInterceptor(new ViewOnTouchListenerC7849k(onBalloonOutsideTouchListener));
    }

    /* JADX INFO: renamed from: j0 */
    public final void m26015j0(OnBalloonOverlayClickListener onBalloonOverlayClickListener) {
        this.overlayBinding.getRoot().setOnClickListener(new ViewOnClickListenerC7850l(onBalloonOverlayClickListener));
    }

    /* JADX INFO: renamed from: k0 */
    public final void m26016k0(View.OnTouchListener onTouchListener) {
        if (onTouchListener != null) {
            this.overlayWindow.setTouchInterceptor(onTouchListener);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m26017l0(View.OnTouchListener onTouchListener) {
        if (onTouchListener != null) {
            this.bodyWindow.setTouchInterceptor(onTouchListener);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m26018m0(View anchor, int xOff, int yOff) {
        Intrinsics3.m34267g(anchor, "anchor");
        if (getBalloonState() != EnumC7839a.Shown && !this.destroyed && !ContextExtension.m747c(this.context)) {
            View contentView = this.bodyWindow.getContentView();
            Intrinsics3.m34266f(contentView, "bodyWindow.contentView");
            if (contentView.getParent() == null && ViewCompat.isAttachedToWindow(anchor)) {
                anchor.post(new RunnableC7851m(anchor, this, anchor, xOff, yOff));
                return;
            }
        }
        if (this.builder.dismissWhenShowAgain) {
            m25984D();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m26019o0(View anchor) {
        if (this.builder.isVisibleOverlay) {
            this.overlayBinding.f250b.setAnchorView(anchor);
            this.overlayWindow.showAtLocation(anchor, 17, 0, 0);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.destroyed = true;
        this.overlayWindow.dismiss();
        this.bodyWindow.dismiss();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.builder.dismissWhenLifecycleOnPause) {
            m25984D();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m26020p0() {
        this.binding.f243b.post(new RunnableC7852n());
    }

    /* JADX INFO: renamed from: q0 */
    public final void m26021q0() {
        FrameLayout frameLayout = this.binding.f243b;
        Animation animation = frameLayout.getAnimation();
        if (animation != null) {
            animation.cancel();
            animation.reset();
        }
        frameLayout.clearAnimation();
    }

    /* JADX INFO: renamed from: r0 */
    public final void m26022r0(ViewGroup parent) {
        int childCount = parent.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = parent.getChildAt(i10);
            Intrinsics3.m34263c(childAt, "getChildAt(index)");
            if (childAt instanceof AppCompatTextView) {
                m26011f0((AppCompatTextView) childAt, parent);
            } else if (childAt instanceof ViewGroup) {
                m26022r0((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final Bitmap m26023x(AppCompatImageView imageView, float x9, float y9) {
        LinearGradient linearGradient;
        int i10 = this.builder.backgroundColor;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(i10, mode);
        Drawable drawable = imageView.getDrawable();
        Intrinsics3.m34266f(drawable, "imageView.drawable");
        Drawable drawable2 = imageView.getDrawable();
        Intrinsics3.m34266f(drawable2, "imageView.drawable");
        int intrinsicWidth = drawable2.getIntrinsicWidth();
        Drawable drawable3 = imageView.getDrawable();
        Intrinsics3.m34266f(drawable3, "imageView.drawable");
        Bitmap bitmapM25986F = m25986F(drawable, intrinsicWidth, drawable3.getIntrinsicHeight());
        try {
            Tuples<Integer, Integer> tuplesM25993M = m25993M(x9, y9);
            int iIntValue = tuplesM25993M.m27666c().intValue();
            int iIntValue2 = tuplesM25993M.m27667d().intValue();
            Bitmap updatedBitmap = Bitmap.createBitmap(bitmapM25986F.getWidth(), bitmapM25986F.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(updatedBitmap);
            canvas.drawBitmap(bitmapM25986F, 0.0f, 0.0f, (Paint) null);
            Paint paint = new Paint();
            int i11 = C10772e.f42374b[this.builder.arrowOrientation.ordinal()];
            if (i11 == 1 || i11 == 2) {
                linearGradient = new LinearGradient((bitmapM25986F.getWidth() / 2) - (this.builder.arrowHeight / 2), 0.0f, bitmapM25986F.getWidth(), 0.0f, iIntValue, iIntValue2, Shader.TileMode.CLAMP);
            } else {
                if (i11 != 3 && i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                linearGradient = new LinearGradient((this.builder.arrowHeight / 2) + (bitmapM25986F.getWidth() / 2), 0.0f, 0.0f, 0.0f, iIntValue, iIntValue2, Shader.TileMode.CLAMP);
            }
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(mode));
            canvas.drawRect(0.0f, 0.0f, bitmapM25986F.getWidth(), bitmapM25986F.getHeight(), paint);
            imageView.setColorFilter(0, mode);
            Intrinsics3.m34266f(updatedBitmap, "updatedBitmap");
            return updatedBitmap;
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Arrow attached outside balloon. Could not get a matching color.");
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m26024y(View anchor) {
        if (this.builder.arrowOrientationRules == ArrowOrientationRules.ALIGN_FIXED) {
            return;
        }
        Rect rect = new Rect();
        anchor.getGlobalVisibleRect(rect);
        int[] iArr = {0, 0};
        this.bodyWindow.getContentView().getLocationOnScreen(iArr);
        C7840b c7840b = this.builder;
        ArrowOrientation arrowOrientation = c7840b.arrowOrientation;
        ArrowOrientation arrowOrientation2 = ArrowOrientation.TOP;
        if (arrowOrientation == arrowOrientation2 && iArr[1] < rect.bottom) {
            c7840b.m26027b(ArrowOrientation.BOTTOM);
        } else if (arrowOrientation == ArrowOrientation.BOTTOM && iArr[1] > rect.top) {
            c7840b.m26027b(arrowOrientation2);
        }
        m26002W();
    }

    /* JADX INFO: renamed from: z */
    public final void m26025z(ViewGroup parent) {
        parent.setFitsSystemWindows(false);
        PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(0, parent.getChildCount());
        ArrayList<View> arrayList = new ArrayList(Iterables2.m28635x(primitiveRanges2M40833q, 10));
        Iterator<Integer> it = primitiveRanges2M40833q.iterator();
        while (it.hasNext()) {
            arrayList.add(parent.getChildAt(((PrimitiveIterators) it).nextInt()));
        }
        for (View child : arrayList) {
            Intrinsics3.m34266f(child, "child");
            child.setFitsSystemWindows(false);
            if (child instanceof ViewGroup) {
                m26025z((ViewGroup) child);
            }
        }
    }
}
