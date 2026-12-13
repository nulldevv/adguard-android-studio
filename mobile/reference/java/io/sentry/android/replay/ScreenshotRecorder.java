package io.sentry.android.replay;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.view.ViewCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.Executors5;
import io.sentry.android.replay.util.MainLooperHandler2;
import io.sentry.android.replay.util.TextLayout;
import io.sentry.android.replay.util.Views2;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.CollectionsJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.q, reason: use source file name */
/* JADX INFO: compiled from: ScreenshotRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001JB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000eJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ\u001b\u0010\u001c\u001a\u00020\u001b*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R#\u00101\u001a\n -*\u0004\u0018\u00010,0,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u00100R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00103R\u001b\u00108\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010.\u001a\u0004\b6\u00107R\u001b\u0010;\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010.\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010.\u001a\u0004\b>\u0010?R\u001b\u0010C\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b=\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010ER\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010H¨\u0006K"}, m34209d2 = {"Lio/sentry/android/replay/q;", "Landroid/view/ViewTreeObserver$OnDrawListener;", "Lio/sentry/android/replay/s;", "config", "Lio/sentry/q2;", "options", "Lio/sentry/android/replay/util/i;", "mainLooperHandler", "Lio/sentry/android/replay/r;", "screenshotRecorderCallback", "<init>", "(Lio/sentry/android/replay/s;Lio/sentry/q2;Lio/sentry/android/replay/util/i;Lio/sentry/android/replay/r;)V", "Le7/E;", "h", "()V", "onDraw", "Landroid/view/View;", "root", "g", "(Landroid/view/View;)V", "v", "t", "u", "l", "Landroid/graphics/Bitmap;", "Landroid/graphics/Rect;", "rect", "", "m", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)I", "e", "Lio/sentry/android/replay/s;", "n", "()Lio/sentry/android/replay/s;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/q2;", "getOptions", "()Lio/sentry/q2;", "j", "Lio/sentry/android/replay/util/i;", "getMainLooperHandler", "()Lio/sentry/android/replay/util/i;", "k", "Lio/sentry/android/replay/r;", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "Le7/g;", "q", "()Ljava/util/concurrent/ScheduledExecutorService;", "recorder", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "rootView", "Landroid/graphics/Paint;", "o", "()Landroid/graphics/Paint;", "maskingPaint", "r", "()Landroid/graphics/Bitmap;", "singlePixelBitmap", "Landroid/graphics/Canvas;", "p", "s", "()Landroid/graphics/Canvas;", "singlePixelBitmapCanvas", "Landroid/graphics/Matrix;", "()Landroid/graphics/Matrix;", "prescaledMatrix", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "contentChanged", "isCapturing", "Landroid/graphics/Bitmap;", "lastScreenshot", "a", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
@TargetApi(26)
public final class ScreenshotRecorder implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ScreenshotRecorderConfig config;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MainLooperHandler2 mainLooperHandler;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ScreenshotRecorder2 screenshotRecorderCallback;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 recorder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public WeakReference<View> rootView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 maskingPaint;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 singlePixelBitmap;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 singlePixelBitmapCanvas;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 prescaledMatrix;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final AtomicBoolean contentChanged;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final AtomicBoolean isCapturing;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Bitmap lastScreenshot;

    /* JADX INFO: renamed from: io.sentry.android.replay.q$a */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lio/sentry/android/replay/q$a;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "", "e", "I", "cnt", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class a implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            Intrinsics3.m34267g(r10, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryReplayRecorder-");
            int i10 = this.cnt;
            this.cnt = i10 + 1;
            sb.append(i10);
            Thread thread = new Thread(r10, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.q$b */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lio/sentry/android/replay/viewhierarchy/b;", "node", "", "a", "(Lio/sentry/android/replay/viewhierarchy/b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<ViewHierarchyNode, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Bitmap f35004i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Canvas f35005j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, Canvas canvas) {
            super(1);
            this.f35004i = bitmap;
            this.f35005j = canvas;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ViewHierarchyNode node) {
            Tuples tuplesM27680a;
            Integer dominantColor;
            Intrinsics3.m34267g(node, "node");
            if (node.getShouldMask() && node.getWidth() > 0 && node.getHeight() > 0) {
                if (node.getVisibleRect() == null) {
                    return Boolean.FALSE;
                }
                if (node instanceof ViewHierarchyNode.c) {
                    tuplesM27680a = Tuples3.m27680a(CollectionsJVM.m28616e(node.getVisibleRect()), Integer.valueOf(ScreenshotRecorder.this.m31375m(this.f35004i, node.getVisibleRect())));
                } else {
                    boolean z9 = node instanceof ViewHierarchyNode.d;
                    int iIntValue = ViewCompat.MEASURED_STATE_MASK;
                    if (z9) {
                        ViewHierarchyNode.d dVar = (ViewHierarchyNode.d) node;
                        TextLayout layout = dVar.getLayout();
                        if ((layout != null && (dominantColor = layout.mo31413f()) != null) || (dominantColor = dVar.getDominantColor()) != null) {
                            iIntValue = dominantColor.intValue();
                        }
                        tuplesM27680a = Tuples3.m27680a(Views2.m31447b(dVar.getLayout(), node.getVisibleRect(), dVar.getPaddingLeft(), dVar.getPaddingTop()), Integer.valueOf(iIntValue));
                    } else {
                        tuplesM27680a = Tuples3.m27680a(CollectionsJVM.m28616e(node.getVisibleRect()), Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
                    }
                }
                List list = (List) tuplesM27680a.m27664a();
                ScreenshotRecorder.this.m31377o().setColor(((Number) tuplesM27680a.m27665b()).intValue());
                Canvas canvas = this.f35005j;
                ScreenshotRecorder screenshotRecorder = ScreenshotRecorder.this;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    canvas.drawRoundRect(new RectF((Rect) it.next()), 10.0f, 10.0f, screenshotRecorder.m31377o());
                }
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.q$c */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/graphics/Paint;", "a", "()Landroid/graphics/Paint;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Paint> {

        /* JADX INFO: renamed from: e */
        public static final c f35006e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            return new Paint();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.q$d */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/graphics/Matrix;", "a", "()Landroid/graphics/Matrix;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Matrix> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Matrix invoke() {
            Matrix matrix = new Matrix();
            ScreenshotRecorder screenshotRecorder = ScreenshotRecorder.this;
            matrix.preScale(screenshotRecorder.getConfig().getScaleFactorX(), screenshotRecorder.getConfig().getScaleFactorY());
            return matrix;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.q$e */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class e extends Lambda implements InterfaceC10177a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: e */
        public static final e f35008e = new e();

        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor(new a());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.q$f */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/graphics/Bitmap;", "a", "()Landroid/graphics/Bitmap;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Bitmap> {

        /* JADX INFO: renamed from: e */
        public static final f f35009e = new f();

        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bitmap invoke() {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics3.m34266f(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
            return bitmapCreateBitmap;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.q$g */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/graphics/Canvas;", "a", "()Landroid/graphics/Canvas;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Canvas> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Canvas invoke() {
            return new Canvas(ScreenshotRecorder.this.m31380r());
        }
    }

    public ScreenshotRecorder(ScreenshotRecorderConfig config, SentryOptions options, MainLooperHandler2 mainLooperHandler, ScreenshotRecorder2 screenshotRecorder2) {
        Intrinsics3.m34267g(config, "config");
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(mainLooperHandler, "mainLooperHandler");
        this.config = config;
        this.options = options;
        this.mainLooperHandler = mainLooperHandler;
        this.screenshotRecorderCallback = screenshotRecorder2;
        this.recorder = LazyJVM.m27662b(e.f35008e);
        Lazy7 lazy7 = Lazy7.NONE;
        this.maskingPaint = LazyJVM.m27661a(lazy7, c.f35006e);
        this.singlePixelBitmap = LazyJVM.m27661a(lazy7, f.f35009e);
        this.singlePixelBitmapCanvas = LazyJVM.m27661a(lazy7, new g());
        this.prescaledMatrix = LazyJVM.m27661a(lazy7, new d());
        this.contentChanged = new AtomicBoolean(false);
        this.isCapturing = new AtomicBoolean(true);
    }

    /* JADX INFO: renamed from: i */
    public static final void m31369i(final ScreenshotRecorder this$0, Window window, final Bitmap bitmap, final View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(bitmap, "$bitmap");
        try {
            this$0.contentChanged.set(false);
            PixelCopy.request(window, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.o
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    ScreenshotRecorder.m31370j(this.f34983a, bitmap, view, i10);
                }
            }, this$0.mainLooperHandler.getHandler());
        } catch (Throwable th) {
            this$0.options.getLogger().mo30036b(SentryLevel.WARNING, "Failed to capture replay recording", th);
            bitmap.recycle();
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m31370j(final ScreenshotRecorder this$0, final Bitmap bitmap, View view, int i10) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(bitmap, "$bitmap");
        if (i10 != 0) {
            this$0.options.getLogger().mo30037c(SentryLevel.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i10));
            bitmap.recycle();
        } else {
            if (this$0.contentChanged.get()) {
                this$0.options.getLogger().mo30037c(SentryLevel.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
                bitmap.recycle();
                return;
            }
            final ViewHierarchyNode viewHierarchyNodeM31487a = ViewHierarchyNode.INSTANCE.m31487a(view, null, 0, this$0.options);
            Views2.m31451f(view, viewHierarchyNodeM31487a, this$0.options);
            ScheduledExecutorService recorder = this$0.m31379q();
            Intrinsics3.m34266f(recorder, "recorder");
            Executors5.m31424h(recorder, this$0.options, "screenshot_recorder.mask", new Runnable() { // from class: io.sentry.android.replay.p
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotRecorder.m31371k(bitmap, this$0, viewHierarchyNodeM31487a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m31371k(Bitmap bitmap, ScreenshotRecorder this$0, ViewHierarchyNode viewHierarchy) {
        Intrinsics3.m34267g(bitmap, "$bitmap");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(viewHierarchy, "$viewHierarchy");
        Canvas canvas = new Canvas(bitmap);
        canvas.setMatrix(this$0.m31378p());
        viewHierarchy.m31486h(this$0.new b(bitmap, canvas));
        Bitmap screenshot = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        ScreenshotRecorder2 screenshotRecorder2 = this$0.screenshotRecorderCallback;
        if (screenshotRecorder2 != null) {
            Intrinsics3.m34266f(screenshot, "screenshot");
            screenshotRecorder2.mo31187D(screenshot);
        }
        Bitmap bitmap2 = this$0.lastScreenshot;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this$0.lastScreenshot = screenshot;
        this$0.contentChanged.set(false);
        bitmap.recycle();
    }

    /* JADX INFO: renamed from: g */
    public final void m31372g(View root) {
        Intrinsics3.m34267g(root, "root");
        WeakReference<View> weakReference = this.rootView;
        m31384v(weakReference != null ? weakReference.get() : null);
        WeakReference<View> weakReference2 = this.rootView;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.rootView = new WeakReference<>(root);
        ViewTreeObserver viewTreeObserver = root.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnDrawListener(this);
        }
        this.contentChanged.set(true);
    }

    /* JADX INFO: renamed from: h */
    public final void m31373h() {
        Bitmap bitmap;
        ScreenshotRecorder2 screenshotRecorder2;
        if (!this.isCapturing.get()) {
            this.options.getLogger().mo30037c(SentryLevel.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", new Object[0]);
            return;
        }
        if (!this.contentChanged.get() && (bitmap = this.lastScreenshot) != null) {
            Intrinsics3.m34264d(bitmap);
            if (!bitmap.isRecycled()) {
                this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Content hasn't changed, repeating last known frame", new Object[0]);
                Bitmap bitmap2 = this.lastScreenshot;
                if (bitmap2 == null || (screenshotRecorder2 = this.screenshotRecorderCallback) == null) {
                    return;
                }
                Bitmap bitmapCopy = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
                Intrinsics3.m34266f(bitmapCopy, "it.copy(ARGB_8888, false)");
                screenshotRecorder2.mo31187D(bitmapCopy);
                return;
            }
        }
        WeakReference<View> weakReference = this.rootView;
        final View view = weakReference != null ? weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        final Window windowM31507a = Windows5.m31507a(view);
        if (windowM31507a == null) {
            this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.config.getRecordingWidth(), this.config.getRecordingHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics3.m34266f(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        this.mainLooperHandler.m31428b(new Runnable() { // from class: io.sentry.android.replay.n
            @Override // java.lang.Runnable
            public final void run() {
                ScreenshotRecorder.m31369i(this.f34979e, windowM31507a, bitmapCreateBitmap, view);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final void m31374l() {
        WeakReference<View> weakReference = this.rootView;
        m31384v(weakReference != null ? weakReference.get() : null);
        WeakReference<View> weakReference2 = this.rootView;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        Bitmap bitmap = this.lastScreenshot;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.isCapturing.set(false);
        ScheduledExecutorService recorder = m31379q();
        Intrinsics3.m34266f(recorder, "recorder");
        Executors5.m31420d(recorder, this.options);
    }

    /* JADX INFO: renamed from: m */
    public final int m31375m(Bitmap bitmap, Rect rect) {
        Rect rect2 = new Rect(rect);
        RectF rectF = new RectF(rect2);
        m31378p().mapRect(rectF);
        rectF.round(rect2);
        m31381s().drawBitmap(bitmap, rect2, new Rect(0, 0, 1, 1), (Paint) null);
        return m31380r().getPixel(0, 0);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final ScreenshotRecorderConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: o */
    public final Paint m31377o() {
        return (Paint) this.maskingPaint.getValue();
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        WeakReference<View> weakReference = this.rootView;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            this.options.getLogger().mo30037c(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
        } else {
            this.contentChanged.set(true);
        }
    }

    /* JADX INFO: renamed from: p */
    public final Matrix m31378p() {
        return (Matrix) this.prescaledMatrix.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final ScheduledExecutorService m31379q() {
        return (ScheduledExecutorService) this.recorder.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final Bitmap m31380r() {
        return (Bitmap) this.singlePixelBitmap.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final Canvas m31381s() {
        return (Canvas) this.singlePixelBitmapCanvas.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m31382t() {
        this.isCapturing.set(false);
        WeakReference<View> weakReference = this.rootView;
        m31384v(weakReference != null ? weakReference.get() : null);
    }

    /* JADX INFO: renamed from: u */
    public final void m31383u() {
        View view;
        ViewTreeObserver viewTreeObserver;
        WeakReference<View> weakReference = this.rootView;
        if (weakReference != null && (view = weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnDrawListener(this);
        }
        this.isCapturing.set(true);
    }

    /* JADX INFO: renamed from: v */
    public final void m31384v(View root) {
        ViewTreeObserver viewTreeObserver;
        if (root == null || (viewTreeObserver = root.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnDrawListener(this);
    }
}
