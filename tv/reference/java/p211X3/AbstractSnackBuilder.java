package p211X3;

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
import p012B2.DimensionExtensions;
import p012B2.IntegerExtensions;
import p012B2.ResourceExtensions;
import p012B2.StyleExtensions;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p175T3.MakeRoundedExtensions;
import p175T3.MakeRoundedExtensions2;
import p211X3.AbstractSnackBuilder;
import p220Y3.SnackbarWrapper;
import p344j4.MiddleTextBlock;
import p344j4.StartImage;
import p362l2.C6502b;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6._Arrays;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: X3.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractSnackBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\f\b&\u0018\u0000 )*\u001c\b\u0000\u0010\u0001 \u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000*\u0010\b\u0001\u0010\u0005*\u00020\u0002*\u00020\u0003*\u00020\u0004*\b\b\u0002\u0010\u0007*\u00020\u00062\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\b:\u0003DH\"B\u0019\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\n*\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\n*\u00020\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\"\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u000f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00028\u00002\b\b\u0001\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00028\u00002\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00028\u00002\u0006\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010&J\u0019\u0010.\u001a\u00028\u00002\b\b\u0001\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010&J\u0017\u00101\u001a\u00028\u00002\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00018\u0002H\u0017¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0011H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020\u000fH$¢\u0006\u0004\b7\u00108J!\u0010<\u001a\u00028\u00022\u0006\u0010:\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00018\u0001H$¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u00112\u0006\u0010;\u001a\u00028\u00012\u0006\u0010:\u001a\u000209H\u0014¢\u0006\u0004\b>\u0010?R\u001a\u0010\t\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR$\u0010;\u001a\u0004\u0018\u00018\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bH\u0010A\u001a\u0004\bI\u0010C\"\u0004\bJ\u0010\u0015R\u0016\u0010L\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010KR\u0016\u0010+\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010ER$\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001e\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010QR\u0018\u0010(\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010TR\u0018\u0010U\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010AR\u0018\u0010-\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010XR\u0018\u0010Y\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bB\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010WR\u0016\u0010]\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010ER\u0016\u0010^\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010E¨\u0006_"}, m19802d2 = {"LX3/b;", "B", "Landroid/view/View;", "Lj4/c;", "Lj4/d;", "V", "LY3/b;", "S", "", "rootView", "", "styleId", "<init>", "(Landroid/view/View;I)V", "snackView", "Landroid/content/Context;", "styledContext", "Lm6/E;", "g", "(Landroid/view/View;Landroid/content/Context;)V", "e", "(Landroid/view/View;)V", "k", "(Landroid/view/View;)I", "attr", "l", "(Landroid/content/Context;I)Ljava/lang/Integer;", "Landroid/view/ViewGroup$MarginLayoutParams;", "", "p", "(Landroid/view/ViewGroup$MarginLayoutParams;)Z", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "payload", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "messageTextId", "q", "(I)LX3/b;", "", "messageText", "r", "(Ljava/lang/String;)LX3/b;", "duration", IntegerTokenConverter.CONVERTER_KEY, "gravity", "o", "LX3/i;", "widthStrategy", "u", "(LX3/i;)LX3/b;", "h", "()LY3/b;", "t", "()V", "n", "(Landroid/content/Context;)Landroid/view/View;", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "contentView", "v", "(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)LY3/b;", "s", "(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V", "a", "Landroid/view/View;", "m", "()Landroid/view/View;", "b", "I", "getStyleId", "()I", "c", "getContentView", "setContentView", "Z", "messageAllCaps", "f", "Lkotlin/jvm/functions/Function1;", "messageLambda", "Lkotlin/Function0;", "LB6/a;", "dismissLambda", "", "Ljava/lang/CharSequence;", "anchorView", "j", "Ljava/lang/Integer;", "LX3/i;", "marginStart", "marginEnd", "marginTop", "marginBottom", "textColor", "backgroundColor", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractSnackBuilder<B extends AbstractSnackBuilder<? extends B, V, S>, V extends View & MiddleTextBlock & StartImage, S extends SnackbarWrapper> {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s */
    public static final Lazy5<AsyncLoggerDecorator> f6243s = LazyJVM.m21605a(a.f6261e);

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
    public InterfaceC0107a<Unit> dismissLambda;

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

    /* JADX INFO: renamed from: X3.b$a */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\u001c\b\u0000\u0010\u0001 \u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0010\b\u0001\u0010\u0005*\u00020\u0002*\u00020\u0003*\u00020\u0004\"\b\b\u0002\u0010\u0007*\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m19802d2 = {"LX3/b;", "B", "Landroid/view/View;", "Lj4/c;", "Lj4/d;", "V", "LY3/b;", "S", "LF2/a;", "a", "()LF2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<AsyncLoggerDecorator> {

        /* JADX INFO: renamed from: e */
        public static final a f6261e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsyncLoggerDecorator invoke() {
            return new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(AbstractSnackBuilder.class)));
        }
    }

    /* JADX INFO: renamed from: X3.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048DX\u0085\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m19802d2 = {"LX3/b$b;", "", "<init>", "()V", "LF2/a;", "LOG$delegate", "Lm6/g;", "a", "()LF2/a;", "getLOG$annotations", "LOG", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final AsyncLoggerDecorator m7532a() {
            return (AsyncLoggerDecorator) AbstractSnackBuilder.f6243s.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: X3.b$c */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LX3/b$c;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Lkotlin/Function0;", "Lm6/E;", "payload", "<init>", "(LB6/a;)V", "Landroid/view/MotionEvent;", "ignored", "", "onSingleTapConfirmed", "(Landroid/view/MotionEvent;)Z", "a", "LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC0107a<Unit> payload;

        public c(InterfaceC0107a<Unit> payload) {
            Intrinsics.m19859f(payload, "payload");
            this.payload = payload;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent ignored) {
            Intrinsics.m19859f(ignored, "ignored");
            this.payload.invoke();
            return true;
        }
    }

    /* JADX INFO: renamed from: X3.b$d */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LX3/b$d;", "Landroid/view/View$OnTouchListener;", "Landroidx/core/view/GestureDetectorCompat;", "singleTapGestureDetector", "<init>", "(Landroidx/core/view/GestureDetectorCompat;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "e", "Landroidx/core/view/GestureDetectorCompat;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final GestureDetectorCompat singleTapGestureDetector;

        public d(GestureDetectorCompat singleTapGestureDetector) {
            Intrinsics.m19859f(singleTapGestureDetector, "singleTapGestureDetector");
            this.singleTapGestureDetector = singleTapGestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v9, MotionEvent event) {
            Intrinsics.m19859f(event, "event");
            return this.singleTapGestureDetector.onTouchEvent(event);
        }
    }

    /* JADX INFO: renamed from: X3.b$e */
    /* JADX INFO: compiled from: AbstractSnackBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\u001c\b\u0000\u0010\u0001 \u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0010\b\u0001\u0010\u0005*\u00020\u0002*\u00020\u0003*\u00020\u0004\"\b\b\u0002\u0010\u0007*\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m19802d2 = {"LX3/b;", "B", "Landroid/view/View;", "Lj4/c;", "Lj4/d;", "V", "LY3/b;", "S", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<View, Unit> f6264e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f6265i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super View, Unit> function1, View view) {
            super(0);
            this.f6264e = function1;
            this.f6265i = view;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f6264e.invoke(this.f6265i);
        }
    }

    public AbstractSnackBuilder(View rootView, @AttrRes int i9) {
        Intrinsics.m19859f(rootView, "rootView");
        this.rootView = rootView;
        this.styleId = i9;
        this.widthStrategy = WidthStrategy.b.f6286a;
        Context context = rootView.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        this.textColor = ResourceExtensions.m288a(StyleExtensions.m297c(context, i9), C6502b.f16976p0);
    }

    /* JADX INFO: renamed from: f */
    public static final WindowInsetsCompat m7512f(AbstractSnackBuilder this$0, View snackView, int i9, View view, WindowInsetsCompat windowInsets) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(snackView, "$snackView");
        Intrinsics.m19859f(view, "<anonymous parameter 0>");
        Intrinsics.m19859f(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics.m19858e(insets, "getInsets(...)");
        int i10 = insets.bottom;
        int iM2279c = i10 > 0 ? _Ranges.m2279c(i10 - this$0.m7519k(snackView), 0) : 0;
        ViewGroup.LayoutParams layoutParams = snackView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = iM2279c + i9;
        }
        snackView.setLayoutParams(layoutParams);
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX INFO: renamed from: j */
    public static final AsyncLoggerDecorator m7513j() {
        return INSTANCE.m7532a();
    }

    /* JADX INFO: renamed from: d */
    public final void m7514d(View view, Context context, Function1<? super View, Unit> function1) {
        view.setOnTouchListener(new d(new GestureDetectorCompat(context, new c(new e(function1, view)))));
    }

    /* JADX INFO: renamed from: e */
    public final void m7515e(final View snackView) {
        ViewGroup.LayoutParams layoutParams = snackView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        final int i9 = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
        ViewCompat.setOnApplyWindowInsetsListener(snackView, new OnApplyWindowInsetsListener() { // from class: X3.a
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AbstractSnackBuilder.m7512f(this.f6239a, snackView, i9, view, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m7516g(View snackView, Context styledContext) {
        ViewGroup.LayoutParams layoutParams = snackView.getLayoutParams();
        Integer numM7520l = null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && m7524p(marginLayoutParams)) {
            Integer num = this.gravity;
            int iIntValue = num != null ? num.intValue() : IntegerExtensions.m285a(styledContext, C6502b.f16984t0, 80);
            if (marginLayoutParams instanceof CoordinatorLayout.LayoutParams) {
                ((CoordinatorLayout.LayoutParams) marginLayoutParams).gravity = iIntValue;
            } else if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = iIntValue;
            }
            WidthStrategy widthStrategy = this.widthStrategy;
            if (widthStrategy instanceof WidthStrategy.Custom) {
                Integer numValueOf = Integer.valueOf(((WidthStrategy.Custom) widthStrategy).getWidth());
                if (numValueOf.intValue() != 0) {
                    numM7520l = numValueOf;
                }
            } else if (widthStrategy instanceof WidthStrategy.c) {
                numM7520l = m7520l(styledContext, C6502b.f16994y0);
            } else {
                if (!(widthStrategy instanceof WidthStrategy.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                numM7520l = m7520l(styledContext, C6502b.f16996z0);
            }
            marginLayoutParams.width = numM7520l != null ? numM7520l.intValue() : -1;
            Integer numM7520l2 = this.marginStart;
            if (numM7520l2 == null) {
                numM7520l2 = m7520l(styledContext, C6502b.f16990w0);
            }
            if (numM7520l2 != null) {
                marginLayoutParams.setMarginStart(numM7520l2.intValue());
            }
            Integer numM7520l3 = this.marginEnd;
            if (numM7520l3 == null) {
                numM7520l3 = m7520l(styledContext, C6502b.f16988v0);
            }
            if (numM7520l3 != null) {
                marginLayoutParams.setMarginEnd(numM7520l3.intValue());
            }
            Integer numM7520l4 = this.marginTop;
            if (numM7520l4 == null) {
                numM7520l4 = m7520l(styledContext, C6502b.f16992x0);
            }
            if (numM7520l4 != null) {
                marginLayoutParams.topMargin = numM7520l4.intValue();
            }
            Integer numM7520l5 = this.marginBottom;
            if (numM7520l5 == null) {
                numM7520l5 = m7520l(styledContext, C6502b.f16986u0);
            }
            if (numM7520l5 != null) {
                marginLayoutParams.bottomMargin = numM7520l5.intValue();
            }
            snackView.setLayoutParams(marginLayoutParams);
        }
    }

    @SuppressLint({"ClickableViewAccessibility", "RestrictedApi"})
    /* JADX INFO: renamed from: h */
    public S m7517h() {
        V v9;
        V v10;
        try {
            Context context = this.rootView.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            Context contextM295a = StyleExtensions.m295a(context, this.styleId);
            Snackbar snackbarMake = Snackbar.make(contextM295a, this.rootView, "", this.duration);
            Intrinsics.m19858e(snackbarMake, "make(...)");
            View view = snackbarMake.getView();
            Intrinsics.m19858e(view, "getView(...)");
            m7516g(view, contextM295a);
            View view2 = this.anchorView;
            if (view2 != null) {
                snackbarMake.setAnchorView(view2);
                snackbarMake.setAnchorViewLayoutListenerEnabled(true);
            }
            if (this.anchorView == null) {
                m7515e(view);
            }
            V v11 = (V) mo7522n(contextM295a);
            this.contentView = v11;
            if (v11 != null) {
                v11.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            V v12 = this.contentView;
            if (v12 != null) {
                v12.setMiddleTitle(this.messageText);
            }
            V v13 = this.contentView;
            if (v13 != null) {
                v13.setMiddleTitleAllCaps(this.messageAllCaps);
            }
            V v14 = this.contentView;
            if (v14 != null) {
                v14.setMiddleTitleMaxLines(IntegerExtensions.m286b(contextM295a, C6502b.f16978q0, 3));
            }
            V v15 = this.contentView;
            if (v15 != null) {
                v15.mo12179f();
            }
            int i9 = this.textColor;
            if (i9 != 0 && (v10 = this.contentView) != null) {
                v10.setMiddleTitleColor(i9);
            }
            if (this.backgroundColor != 0) {
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(ContextCompat.getColor(this.rootView.getContext(), this.backgroundColor));
                Intrinsics.m19858e(colorStateListValueOf, "valueOf(...)");
                view.setBackgroundTintList(colorStateListValueOf);
                V v16 = this.contentView;
                if (v16 != null) {
                    v16.setBackgroundTintList(colorStateListValueOf);
                }
            }
            Function1<? super View, Unit> function1 = this.messageLambda;
            if (function1 != null && (v9 = this.contentView) != null) {
                Context context2 = view.getContext();
                Intrinsics.m19858e(context2, "getContext(...)");
                m7514d(v9, context2, function1);
            }
            InterfaceC0107a<Unit> interfaceC0107a = this.dismissLambda;
            if (interfaceC0107a != null) {
                snackbarMake.addCallback(new DismissCallback(interfaceC0107a));
            }
            for (View view3 : ViewGroup2.getChildren((Snackbar.SnackbarLayout) view)) {
                if (view3 instanceof SnackbarContentLayout) {
                    Intrinsics.m19857d(view3, "null cannot be cast to non-null type com.google.android.material.snackbar.SnackbarContentLayout");
                    SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view3;
                    V v17 = this.contentView;
                    if (v17 != null) {
                        mo7527s(v17, snackbarMake);
                    }
                    snackbarContentLayout.removeAllViews();
                    snackbarContentLayout.addView(this.contentView);
                    Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) view;
                    snackbarLayout.setTranslationZ(99.0f);
                    snackbarLayout.setOutlineProvider(null);
                    view.setPadding(0, 0, 0, 0);
                    snackbarContentLayout.setPadding(0, 0, 0, 0);
                    float fM282b = DimensionExtensions.m282b(contextM295a, C6502b.f16982s0);
                    V v18 = this.contentView;
                    if (v18 != null) {
                        MakeRoundedExtensions.m6317b(v18, fM282b, MakeRoundedExtensions2.All);
                    }
                    MakeRoundedExtensions.m6317b(view, fM282b, MakeRoundedExtensions2.All);
                    return (S) mo7530v(snackbarMake, this.contentView);
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        } catch (Exception e9) {
            m7513j().error("The error occurred while making the snackbar", e9);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public B m7518i(int duration) {
        this.duration = duration;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final int m7519k(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view2.getLocationInWindow(iArr);
        Integer numM22181N = _Arrays.m22181N(iArr, 1);
        if (numM22181N != null) {
            return _Ranges.m2279c((view2.getRootView().getHeight() - (numM22181N.intValue() + view2.getHeight())) + view2.getPaddingBottom(), 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final Integer m7520l(Context context, @AttrRes int i9) {
        Float fValueOf = Float.valueOf(DimensionExtensions.m282b(context, i9));
        if (!(!(fValueOf.floatValue() == 0.0f))) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return Integer.valueOf((int) fValueOf.floatValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final View getRootView() {
        return this.rootView;
    }

    /* JADX INFO: renamed from: n */
    public abstract V mo7522n(Context context);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public B m7523o(@GravityInt int gravity) {
        this.gravity = Integer.valueOf(gravity);
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m7524p(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return (marginLayoutParams instanceof CoordinatorLayout.LayoutParams) || (this.anchorView != null && (marginLayoutParams instanceof FrameLayout.LayoutParams));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public B m7525q(@StringRes int messageTextId) {
        this.messageText = this.rootView.getContext().getString(messageTextId);
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public B m7526r(String messageText) {
        Intrinsics.m19859f(messageText, "messageText");
        this.messageText = messageText;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX INFO: renamed from: s */
    public void mo7527s(V contentView, Snackbar snackbar) {
        Intrinsics.m19859f(contentView, "contentView");
        Intrinsics.m19859f(snackbar, "snackbar");
    }

    /* JADX INFO: renamed from: t */
    public void m7528t() {
        Unit unit;
        SnackbarWrapper snackbarWrapperM7517h = m7517h();
        if (snackbarWrapperM7517h != null) {
            snackbarWrapperM7517h.m8106b();
            unit = Unit.f18551a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m7513j().warn("Failed to create a snackbar");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public B m7529u(WidthStrategy widthStrategy) {
        Intrinsics.m19859f(widthStrategy, "widthStrategy");
        this.widthStrategy = widthStrategy;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder");
        return this;
    }

    /* JADX INFO: renamed from: v */
    public abstract S mo7530v(Snackbar snackbar, V contentView);
}
