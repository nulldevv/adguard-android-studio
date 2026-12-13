package p266a5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.GravityInt;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroup2;
import androidx.core.view.WindowInsetsCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.NoSuchElementException;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p225W4.MakeRoundedExtensions;
import p225W4.MakeRoundedExtensions2;
import p266a5.AbstractSnackBuilder;
import p281b5.SnackbarWrapper;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7._Arrays;
import p363i3.C8495b;
import p442p5.MiddleTextBlock;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p538y3.DimensionExtensions;
import p538y3.IntegerExtensions;
import p538y3.ResourceExtensions;
import p538y3.StyleExtensions;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: a5.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractSnackBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 ,*\u001c\b\u0000\u0010\u0001 \u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000*\u0010\b\u0001\u0010\u0005*\u00020\u0002*\u00020\u0003*\u00020\u0004*\b\b\u0002\u0010\u0007*\u00020\u00062\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\b:\u0003LPSB\u0019\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\n*\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\n*\u00020\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\"\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u000f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110 H\u0002¢\u0006\u0004\b\"\u0010#J/\u0010&\u001a\u00028\u00002\b\b\u0001\u0010$\u001a\u00020\n2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010 H\u0016¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u00028\u00002\b\u0010)\u001a\u0004\u0018\u00010(2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110 H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00028\u00002\b\b\u0001\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00028\u00002\u0006\u0010)\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00028\u00002\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00028\u00002\u0006\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010-J\u001d\u00106\u001a\u00028\u00002\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001105H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00028\u00002\u0006\u00108\u001a\u00020\u0002H\u0016¢\u0006\u0004\b9\u0010:J\u0011\u0010;\u001a\u0004\u0018\u00018\u0002H\u0017¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020\u000fH$¢\u0006\u0004\b?\u0010@J!\u0010D\u001a\u00028\u00022\u0006\u0010B\u001a\u00020A2\b\u0010C\u001a\u0004\u0018\u00018\u0001H$¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020\u00112\u0006\u0010C\u001a\u00028\u00012\u0006\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bF\u0010GR\u001a\u0010\t\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR$\u0010C\u001a\u0004\u0018\u00018\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010I\u001a\u0004\bQ\u0010K\"\u0004\bR\u0010\u0015R\u0016\u0010U\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u00103\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010MR$\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010VR\u001e\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010XR\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010IR\u0018\u0010^\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010]R\u0016\u0010a\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bb\u0010]R\u0018\u0010d\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010]R\u0018\u0010e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010]R\u0018\u0010f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u0010]R\u0016\u0010g\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010MR\u0016\u0010h\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010M¨\u0006i"}, m34209d2 = {"La5/b;", "B", "Landroid/view/View;", "Lp5/j;", "Lp5/l;", "V", "Lb5/c;", "S", "", "rootView", "", "styleId", "<init>", "(Landroid/view/View;I)V", "snackView", "Landroid/content/Context;", "styledContext", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/View;Landroid/content/Context;)V", "g", "(Landroid/view/View;)V", "m", "(Landroid/view/View;)I", "attr", "n", "(Landroid/content/Context;I)Ljava/lang/Integer;", "Landroid/view/ViewGroup$MarginLayoutParams;", "", "q", "(Landroid/view/ViewGroup$MarginLayoutParams;)Z", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "payload", "e", "(Landroid/view/View;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "messageTextId", "action", "s", "(ILkotlin/jvm/functions/Function1;)La5/b;", "", "messageText", "u", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/b;", "r", "(I)La5/b;", "", "v", "(Ljava/lang/String;)La5/b;", "t", "(Ljava/lang/CharSequence;)La5/b;", "duration", "k", "Lkotlin/Function0;", "w", "(Lt7/a;)La5/b;", "view", "f", "(Landroid/view/View;)La5/b;", "j", "()Lb5/c;", "y", "()V", "p", "(Landroid/content/Context;)Landroid/view/View;", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "contentView", "z", "(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)Lb5/c;", "x", "(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V", "a", "Landroid/view/View;", "o", "()Landroid/view/View;", "b", "I", "getStyleId", "()I", "c", "getContentView", "setContentView", DateTokenConverter.CONVERTER_KEY, "Z", "messageAllCaps", "Lkotlin/jvm/functions/Function1;", "messageLambda", "Lt7/a;", "dismissLambda", "h", "Ljava/lang/CharSequence;", "anchorView", "Ljava/lang/Integer;", "gravity", "La5/k;", "La5/k;", "widthStrategy", "l", "marginStart", "marginEnd", "marginTop", "marginBottom", "textColor", "backgroundColor", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractSnackBuilder<B extends AbstractSnackBuilder<? extends B, V, S>, V extends View & MiddleTextBlock & StartImage, S extends SnackbarWrapper> {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s */
    public static final Lazy5<AsyncLoggerDecorator> f12875s = LazyJVM.m27662b(a.f12893e);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View rootView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int styleId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public V contentView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean messageAllCaps;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int duration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function1<? super View, Unit> messageLambda;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> dismissLambda;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CharSequence messageText;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public View anchorView;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @GravityInt
    public Integer gravity;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public WidthStrategy widthStrategy;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Px
    public Integer marginStart;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Px
    public Integer marginEnd;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Px
    public Integer marginTop;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Px
    public Integer marginBottom;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @ColorRes
    public int textColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @ColorRes
    public int backgroundColor;

    /* JADX INFO: renamed from: a5.b$a */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\u001c\b\u0000\u0010\u0001 \u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0010\b\u0001\u0010\u0005*\u00020\u0002*\u00020\u0003*\u00020\u0004\"\b\b\u0002\u0010\u0007*\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"La5/b;", "B", "Landroid/view/View;", "Lp5/j;", "Lp5/l;", "V", "Lb5/c;", "S", "LC3/a;", "a", "()LC3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final a f12893e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AbstractSnackBuilder.class)));
        }
    }

    /* JADX INFO: renamed from: a5.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048DX\u0085\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m34209d2 = {"La5/b$b;", "", "<init>", "()V", "LC3/a;", "LOG$delegate", "Le7/g;", "a", "()LC3/a;", "getLOG$annotations", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final AsyncLoggerDecorator m14372a() {
            return (AsyncLoggerDecorator) AbstractSnackBuilder.f12875s.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a5.b$c */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"La5/b$c;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Lkotlin/Function0;", "Le7/E;", "payload", "<init>", "(Lt7/a;)V", "Landroid/view/MotionEvent;", "ignored", "", "onSingleTapConfirmed", "(Landroid/view/MotionEvent;)Z", "a", "Lt7/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> payload;

        public c(InterfaceC10177a<Unit> payload) {
            Intrinsics3.m34267g(payload, "payload");
            this.payload = payload;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent ignored) {
            Intrinsics3.m34267g(ignored, "ignored");
            this.payload.invoke();
            return true;
        }
    }

    /* JADX INFO: renamed from: a5.b$d */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"La5/b$d;", "Landroid/view/View$OnTouchListener;", "Landroidx/core/view/GestureDetectorCompat;", "singleTapGestureDetector", "<init>", "(Landroidx/core/view/GestureDetectorCompat;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "e", "Landroidx/core/view/GestureDetectorCompat;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final GestureDetectorCompat singleTapGestureDetector;

        public d(GestureDetectorCompat singleTapGestureDetector) {
            Intrinsics3.m34267g(singleTapGestureDetector, "singleTapGestureDetector");
            this.singleTapGestureDetector = singleTapGestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v10, MotionEvent event) {
            Intrinsics3.m34267g(event, "event");
            return this.singleTapGestureDetector.onTouchEvent(event);
        }
    }

    /* JADX INFO: renamed from: a5.b$e */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\u001c\b\u0000\u0010\u0001 \u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0010\b\u0001\u0010\u0005*\u00020\u0002*\u00020\u0003*\u00020\u0004\"\b\b\u0002\u0010\u0007*\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"La5/b;", "B", "Landroid/view/View;", "Lp5/j;", "Lp5/l;", "V", "Lb5/c;", "S", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<View, Unit> f12896e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f12897i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super View, Unit> function1, View view) {
            super(0);
            this.f12896e = function1;
            this.f12897i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f12896e.invoke(this.f12897i);
        }
    }

    public AbstractSnackBuilder(View rootView, @AttrRes int i10) {
        Intrinsics3.m34267g(rootView, "rootView");
        this.rootView = rootView;
        this.styleId = i10;
        this.widthStrategy = WidthStrategy.b.f12923a;
        Context context = rootView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        this.textColor = ResourceExtensions.m40382a(StyleExtensions.m40395c(context, i10), C8495b.f33105Y0);
    }

    /* JADX INFO: renamed from: h */
    public static final WindowInsetsCompat m14349h(AbstractSnackBuilder this$0, View snackView, int i10, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(snackView, "$snackView");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        int i11 = insets.bottom;
        int iM40819c = i11 > 0 ? _Ranges.m40819c(i11 - this$0.m14357m(snackView), 0) : 0;
        ViewGroup.LayoutParams layoutParams = snackView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = iM40819c + i10;
        }
        snackView.setLayoutParams(layoutParams);
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX INFO: renamed from: l */
    public static final AsyncLoggerDecorator m14350l() {
        return INSTANCE.m14372a();
    }

    /* JADX INFO: renamed from: e */
    public final void m14351e(View view, Context context, Function1<? super View, Unit> function1) {
        view.setOnTouchListener(new d(new GestureDetectorCompat(context, new c(new e(function1, view)))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public B m14352f(View view) {
        Intrinsics3.m34267g(view, "view");
        this.anchorView = view;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final void m14353g(final View snackView) {
        ViewGroup.LayoutParams layoutParams = snackView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        final int i10 = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
        ViewCompat.setOnApplyWindowInsetsListener(snackView, new OnApplyWindowInsetsListener() { // from class: a5.a
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AbstractSnackBuilder.m14349h(this.f12871a, snackView, i10, view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final void m14354i(View snackView, Context styledContext) {
        ViewGroup.LayoutParams layoutParams = snackView.getLayoutParams();
        Integer numM14358n = null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && m14361q(marginLayoutParams)) {
            Integer num = this.gravity;
            int iIntValue = num != null ? num.intValue() : IntegerExtensions.m40379a(styledContext, C8495b.f33137j1, 80);
            if (marginLayoutParams instanceof CoordinatorLayout.LayoutParams) {
                ((CoordinatorLayout.LayoutParams) marginLayoutParams).gravity = iIntValue;
            } else if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = iIntValue;
            }
            WidthStrategy widthStrategy = this.widthStrategy;
            if (widthStrategy instanceof WidthStrategy.Custom) {
                Integer numValueOf = Integer.valueOf(((WidthStrategy.Custom) widthStrategy).getWidth());
                if (numValueOf.intValue() != 0) {
                    numM14358n = numValueOf;
                }
            } else {
                if (!(widthStrategy instanceof WidthStrategy.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                numM14358n = m14358n(styledContext, C8495b.f33152o1);
            }
            marginLayoutParams.width = numM14358n != null ? numM14358n.intValue() : -1;
            Integer numM14358n2 = this.marginStart;
            if (numM14358n2 == null) {
                numM14358n2 = m14358n(styledContext, C8495b.f33146m1);
            }
            if (numM14358n2 != null) {
                marginLayoutParams.setMarginStart(numM14358n2.intValue());
            }
            Integer numM14358n3 = this.marginEnd;
            if (numM14358n3 == null) {
                numM14358n3 = m14358n(styledContext, C8495b.f33143l1);
            }
            if (numM14358n3 != null) {
                marginLayoutParams.setMarginEnd(numM14358n3.intValue());
            }
            Integer numM14358n4 = this.marginTop;
            if (numM14358n4 == null) {
                numM14358n4 = m14358n(styledContext, C8495b.f33149n1);
            }
            if (numM14358n4 != null) {
                marginLayoutParams.topMargin = numM14358n4.intValue();
            }
            Integer numM14358n5 = this.marginBottom;
            if (numM14358n5 == null) {
                numM14358n5 = m14358n(styledContext, C8495b.f33140k1);
            }
            if (numM14358n5 != null) {
                marginLayoutParams.bottomMargin = numM14358n5.intValue();
            }
            snackView.setLayoutParams(marginLayoutParams);
        }
    }

    @SuppressLint({"ClickableViewAccessibility", "RestrictedApi"})
    /* JADX INFO: renamed from: j */
    public S m14355j() {
        V v10;
        V v11;
        try {
            Context context = this.rootView.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Context contextM40393a = StyleExtensions.m40393a(context, this.styleId);
            Snackbar snackbarMake = Snackbar.make(contextM40393a, this.rootView, "", this.duration);
            Intrinsics3.m34266f(snackbarMake, "make(...)");
            View view = snackbarMake.getView();
            Intrinsics3.m34266f(view, "getView(...)");
            m14354i(view, contextM40393a);
            View view2 = this.anchorView;
            if (view2 != null) {
                snackbarMake.setAnchorView(view2);
                snackbarMake.setAnchorViewLayoutListenerEnabled(true);
            }
            if (this.anchorView == null) {
                m14353g(view);
            }
            V v12 = (V) mo14360p(contextM40393a);
            this.contentView = v12;
            if (v12 != null) {
                v12.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            V v13 = this.contentView;
            if (v13 != null) {
                v13.setMiddleTitle(this.messageText);
            }
            V v14 = this.contentView;
            if (v14 != null) {
                v14.setMiddleTitleAllCaps(this.messageAllCaps);
            }
            V v15 = this.contentView;
            if (v15 != null) {
                v15.setMiddleTitleMaxLines(IntegerExtensions.m40380b(contextM40393a, C8495b.f33107Z0, 3));
            }
            V v16 = this.contentView;
            if (v16 != null) {
                v16.mo24175l();
            }
            int i10 = this.textColor;
            if (i10 != 0 && (v11 = this.contentView) != null) {
                v11.setMiddleTitleColor(i10);
            }
            if (this.backgroundColor != 0) {
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(ContextCompat.getColor(this.rootView.getContext(), this.backgroundColor));
                Intrinsics3.m34266f(colorStateListValueOf, "valueOf(...)");
                view.setBackgroundTintList(colorStateListValueOf);
                V v17 = this.contentView;
                if (v17 != null) {
                    v17.setBackgroundTintList(colorStateListValueOf);
                }
            }
            Function1<? super View, Unit> function1 = this.messageLambda;
            if (function1 != null && (v10 = this.contentView) != null) {
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                m14351e(v10, context2, function1);
            }
            InterfaceC10177a<Unit> interfaceC10177a = this.dismissLambda;
            if (interfaceC10177a != null) {
                snackbarMake.addCallback(new DismissCallback(interfaceC10177a));
            }
            for (View view3 : ViewGroup2.getChildren((Snackbar.SnackbarLayout) view)) {
                if (view3 instanceof SnackbarContentLayout) {
                    Intrinsics3.m34265e(view3, "null cannot be cast to non-null type com.google.android.material.snackbar.SnackbarContentLayout");
                    SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view3;
                    V v18 = this.contentView;
                    if (v18 != null) {
                        mo14368x(v18, snackbarMake);
                    }
                    snackbarContentLayout.removeAllViews();
                    snackbarContentLayout.addView(this.contentView);
                    Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) view;
                    snackbarLayout.setTranslationZ(99.0f);
                    snackbarLayout.setOutlineProvider(null);
                    view.setPadding(0, 0, 0, 0);
                    snackbarContentLayout.setPadding(0, 0, 0, 0);
                    float fM40373b = DimensionExtensions.m40373b(contextM40393a, C8495b.f33134i1);
                    V v19 = this.contentView;
                    if (v19 != null) {
                        MakeRoundedExtensions.m13003b(v19, fM40373b, MakeRoundedExtensions2.All);
                    }
                    MakeRoundedExtensions.m13003b(view, fM40373b, MakeRoundedExtensions2.All);
                    return (S) mo14370z(snackbarMake, this.contentView);
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        } catch (Exception e10) {
            m14350l().error("The error occurred while making the snackbar", e10);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public B m14356k(int duration) {
        this.duration = duration;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final int m14357m(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view2.getLocationInWindow(iArr);
        Integer numM28478N = _Arrays.m28478N(iArr, 1);
        if (numM28478N != null) {
            return _Ranges.m40819c((view2.getRootView().getHeight() - (numM28478N.intValue() + view2.getHeight())) + view2.getPaddingBottom(), 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public final Integer m14358n(Context context, @AttrRes int i10) {
        Float fValueOf = Float.valueOf(DimensionExtensions.m40373b(context, i10));
        if (!(!(fValueOf.floatValue() == 0.0f))) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return Integer.valueOf((int) fValueOf.floatValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final View getRootView() {
        return this.rootView;
    }

    /* JADX INFO: renamed from: p */
    public abstract V mo14360p(Context context);

    /* JADX INFO: renamed from: q */
    public final boolean m14361q(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return (marginLayoutParams instanceof CoordinatorLayout.LayoutParams) || (this.anchorView != null && (marginLayoutParams instanceof FrameLayout.LayoutParams));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public B m14362r(@StringRes int messageTextId) {
        this.messageText = this.rootView.getContext().getString(messageTextId);
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public B m14363s(@StringRes int messageTextId, Function1<? super View, Unit> action) {
        this.messageText = this.rootView.getContext().getString(messageTextId);
        this.messageLambda = action;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public B m14364t(CharSequence messageText) {
        Intrinsics3.m34267g(messageText, "messageText");
        this.messageText = messageText;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public B m14365u(CharSequence messageText, Function1<? super View, Unit> action) {
        Intrinsics3.m34267g(action, "action");
        this.messageText = messageText;
        this.messageLambda = action;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public B m14366v(String messageText) {
        Intrinsics3.m34267g(messageText, "messageText");
        this.messageText = messageText;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public B m14367w(InterfaceC10177a<Unit> action) {
        Intrinsics3.m34267g(action, "action");
        this.dismissLambda = action;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void mo14368x(V contentView, Snackbar snackbar) {
        Intrinsics3.m34267g(contentView, "contentView");
        Intrinsics3.m34267g(snackbar, "snackbar");
    }

    /* JADX INFO: renamed from: y */
    public void m14369y() {
        Unit unit;
        SnackbarWrapper snackbarWrapperM14355j = m14355j();
        if (snackbarWrapperM14355j != null) {
            snackbarWrapperM14355j.m15552d();
            unit = Unit.f31232a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m14350l().warn("Failed to create a snackbar");
        }
    }

    /* JADX INFO: renamed from: z */
    public abstract S mo14370z(Snackbar snackbar, V contentView);
}
