package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleEventObserver;
import androidx.p516lifecycle.LifecycleOwner;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p024C5.C0178b;
import p033D5.YouTubePlayer;
import p042E5.AbstractYouTubePlayerListener;
import p042E5.FullscreenListener;
import p051F5.IFramePlayerOptions;
import p060G5.YouTubePlayerUtils;
import p069H5.LegacyYouTubePlayerView;
import p069H5.SixteenByNineFrameLayout;
import p069H5.YouTubePlayerView2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: YouTubePlayerView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u001f\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m19802d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;", "LH5/b;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "Landroid/view/View;", "view", "setCustomPlayerUi", "(Landroid/view/View;)V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "e", "c", "", "LE5/b;", "Ljava/util/Set;", "fullscreenListeners", "com/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b", IntegerTokenConverter.CONVERTER_KEY, "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b;", "webViewFullscreenListener", "LH5/a;", "j", "LH5/a;", "legacyTubePlayerView", "", "k", "Z", "getEnableAutomaticInitialization", "()Z", "setEnableAutomaticInitialization", "(Z)V", "enableAutomaticInitialization", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class YouTubePlayerView extends SixteenByNineFrameLayout implements LifecycleEventObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Set<FullscreenListener> fullscreenListeners;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final C5239b webViewFullscreenListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LegacyYouTubePlayerView legacyTubePlayerView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean enableAutomaticInitialization;

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$a */
    /* JADX INFO: compiled from: YouTubePlayerView.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C5238a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11980a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f11980a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b */
    /* JADX INFO: compiled from: YouTubePlayerView.kt */
    @Metadata(m19801d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"com/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b", "LE5/b;", "Landroid/view/View;", "fullscreenView", "Lkotlin/Function0;", "Lm6/E;", "exitFullscreen", "b", "(Landroid/view/View;LB6/a;)V", "a", "()V", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C5239b implements FullscreenListener {
        public C5239b() {
        }

        @Override // p042E5.FullscreenListener
        /* JADX INFO: renamed from: a */
        public void mo1186a() {
            if (YouTubePlayerView.this.fullscreenListeners.isEmpty()) {
                throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
            }
            Iterator it = YouTubePlayerView.this.fullscreenListeners.iterator();
            while (it.hasNext()) {
                ((FullscreenListener) it.next()).mo1186a();
            }
        }

        @Override // p042E5.FullscreenListener
        /* JADX INFO: renamed from: b */
        public void mo1187b(View fullscreenView, InterfaceC0107a<Unit> exitFullscreen) {
            Intrinsics.m19859f(fullscreenView, "fullscreenView");
            Intrinsics.m19859f(exitFullscreen, "exitFullscreen");
            if (YouTubePlayerView.this.fullscreenListeners.isEmpty()) {
                throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
            }
            Iterator it = YouTubePlayerView.this.fullscreenListeners.iterator();
            while (it.hasNext()) {
                ((FullscreenListener) it.next()).mo1187b(fullscreenView, exitFullscreen);
            }
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$c */
    /* JADX INFO: compiled from: YouTubePlayerView.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"com/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$c", "LE5/a;", "LD5/e;", "youTubePlayer", "Lm6/E;", "h", "(LD5/e;)V", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C5240c extends AbstractYouTubePlayerListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f11982a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ YouTubePlayerView f11983b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f11984c;

        public C5240c(String str, YouTubePlayerView youTubePlayerView, boolean z9) {
            this.f11982a = str;
            this.f11983b = youTubePlayerView;
            this.f11984c = z9;
        }

        @Override // p042E5.AbstractYouTubePlayerListener, p042E5.YouTubePlayerListener
        /* JADX INFO: renamed from: h */
        public void mo1182h(YouTubePlayer youTubePlayer) {
            Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
            String str = this.f11982a;
            if (str != null) {
                YouTubePlayerUtils.m1763a(youTubePlayer, this.f11983b.legacyTubePlayerView.m2214e() && this.f11984c, str, 0.0f);
            }
            youTubePlayer.mo774c(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        this.fullscreenListeners = new LinkedHashSet();
        C5239b c5239b = new C5239b();
        this.webViewFullscreenListener = c5239b;
        LegacyYouTubePlayerView legacyYouTubePlayerView = new LegacyYouTubePlayerView(context, c5239b, null, 0, 12, null);
        this.legacyTubePlayerView = legacyYouTubePlayerView;
        addView(legacyYouTubePlayerView, YouTubePlayerView2.m2233b());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C0178b.f511a, 0, 0);
        Intrinsics.m19858e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.enableAutomaticInitialization = typedArrayObtainStyledAttributes.getBoolean(C0178b.f513c, true);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(C0178b.f512b, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C0178b.f514d, true);
        String string = typedArrayObtainStyledAttributes.getString(C0178b.f515e);
        typedArrayObtainStyledAttributes.recycle();
        if (z9 && string == null) {
            throw new IllegalStateException("YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not allowed.");
        }
        C5240c c5240c = new C5240c(string, this, z9);
        if (this.enableAutomaticInitialization) {
            legacyYouTubePlayerView.m2213d(c5240c, z10, IFramePlayerOptions.INSTANCE.m1645a());
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m13967d() {
        this.legacyTubePlayerView.m2217h();
    }

    /* JADX INFO: renamed from: c */
    public final void m13968c() {
        this.legacyTubePlayerView.m2216g();
    }

    /* JADX INFO: renamed from: e */
    public final void m13969e() {
        this.legacyTubePlayerView.m2218i();
    }

    public final boolean getEnableAutomaticInitialization() {
        return this.enableAutomaticInitialization;
    }

    @Override // androidx.p516lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(event, "event");
        int i9 = C5238a.f11980a[event.ordinal()];
        if (i9 == 1) {
            m13968c();
        } else if (i9 == 2) {
            m13967d();
        } else {
            if (i9 != 3) {
                return;
            }
            m13969e();
        }
    }

    public final void setCustomPlayerUi(View view) {
        Intrinsics.m19859f(view, "view");
        this.legacyTubePlayerView.setCustomPlayerUi(view);
    }

    public final void setEnableAutomaticInitialization(boolean z9) {
        this.enableAutomaticInitialization = z9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.m19859f(context, "context");
    }
}
