package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleEventObserver;
import androidx.p562lifecycle.LifecycleOwner;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p323e7.Unit;
import p487t6.C10176b;
import p488t7.InterfaceC10177a;
import p498u6.YouTubePlayer;
import p509v6.AbstractYouTubePlayerListener;
import p509v6.FullscreenListener;
import p509v6.YouTubePlayerCallback;
import p509v6.YouTubePlayerListener;
import p520w6.IFramePlayerOptions;
import p531x6.YouTubePlayerUtils;
import p541y6.LegacyYouTubePlayerView;
import p541y6.SixteenByNineFrameLayout;
import p541y6.YouTubePlayerView2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: YouTubePlayerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0001.\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eJ\u0015\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u000eR\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020&0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010:\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010\u001a¨\u0006;"}, m34209d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;", "Ly6/b;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Le7/E;", "h", "()V", "Lv6/c;", "youTubePlayerCallback", "f", "(Lv6/c;)V", "Landroid/view/View;", "view", "setCustomPlayerUi", "(Landroid/view/View;)V", "", "enable", "e", "(Z)V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", IntegerTokenConverter.CONVERTER_KEY, "Lv6/d;", "youTubePlayerListener", DateTokenConverter.CONVERTER_KEY, "(Lv6/d;)Z", "Lv6/b;", "fullscreenListener", "c", "(Lv6/b;)Z", "g", "", "Ljava/util/Set;", "fullscreenListeners", "com/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b;", "webViewFullscreenListener", "Ly6/a;", "j", "Ly6/a;", "legacyTubePlayerView", "k", "Z", "getEnableAutomaticInitialization", "()Z", "setEnableAutomaticInitialization", "enableAutomaticInitialization", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class YouTubePlayerView extends SixteenByNineFrameLayout implements LifecycleEventObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Set<FullscreenListener> fullscreenListeners;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final C7837b webViewFullscreenListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LegacyYouTubePlayerView legacyTubePlayerView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean enableAutomaticInitialization;

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$a */
    /* JADX INFO: compiled from: YouTubePlayerView.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7836a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26367a;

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
            f26367a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b */
    /* JADX INFO: compiled from: YouTubePlayerView.kt */
    @Metadata(m34208d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"com/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b", "Lv6/b;", "Landroid/view/View;", "fullscreenView", "Lkotlin/Function0;", "Le7/E;", "exitFullscreen", "a", "(Landroid/view/View;Lt7/a;)V", "b", "()V", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C7837b implements FullscreenListener {
        public C7837b() {
        }

        @Override // p509v6.FullscreenListener
        /* JADX INFO: renamed from: a */
        public void mo25953a(View fullscreenView, InterfaceC10177a<Unit> exitFullscreen) {
            Intrinsics3.m34267g(fullscreenView, "fullscreenView");
            Intrinsics3.m34267g(exitFullscreen, "exitFullscreen");
            if (YouTubePlayerView.this.fullscreenListeners.isEmpty()) {
                throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
            }
            Iterator it = YouTubePlayerView.this.fullscreenListeners.iterator();
            while (it.hasNext()) {
                ((FullscreenListener) it.next()).mo25953a(fullscreenView, exitFullscreen);
            }
        }

        @Override // p509v6.FullscreenListener
        /* JADX INFO: renamed from: b */
        public void mo25954b() {
            if (YouTubePlayerView.this.fullscreenListeners.isEmpty()) {
                throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
            }
            Iterator it = YouTubePlayerView.this.fullscreenListeners.iterator();
            while (it.hasNext()) {
                ((FullscreenListener) it.next()).mo25954b();
            }
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$c */
    /* JADX INFO: compiled from: YouTubePlayerView.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"com/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$c", "Lv6/a;", "Lu6/e;", "youTubePlayer", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lu6/e;)V", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C7838c extends AbstractYouTubePlayerListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f26369a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ YouTubePlayerView f26370b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f26371c;

        public C7838c(String str, YouTubePlayerView youTubePlayerView, boolean z9) {
            this.f26369a = str;
            this.f26370b = youTubePlayerView;
            this.f26371c = z9;
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: i */
        public void mo25955i(YouTubePlayer youTubePlayer) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            String str = this.f26369a;
            if (str != null) {
                YouTubePlayerUtils.m39995a(youTubePlayer, this.f26370b.legacyTubePlayerView.m40430g() && this.f26371c, str, 0.0f);
            }
            youTubePlayer.mo38440g(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.fullscreenListeners = new LinkedHashSet();
        C7837b c7837b = new C7837b();
        this.webViewFullscreenListener = c7837b;
        LegacyYouTubePlayerView legacyYouTubePlayerView = new LegacyYouTubePlayerView(context, c7837b, null, 0, 12, null);
        this.legacyTubePlayerView = legacyYouTubePlayerView;
        addView(legacyYouTubePlayerView, YouTubePlayerView2.m40449b());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C10176b.f40001a, 0, 0);
        Intrinsics3.m34266f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.enableAutomaticInitialization = typedArrayObtainStyledAttributes.getBoolean(C10176b.f40003c, true);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(C10176b.f40002b, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C10176b.f40004d, true);
        String string = typedArrayObtainStyledAttributes.getString(C10176b.f40005e);
        typedArrayObtainStyledAttributes.recycle();
        if (z9 && string == null) {
            throw new IllegalStateException("YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not allowed.");
        }
        C7838c c7838c = new C7838c(string, this, z9);
        if (this.enableAutomaticInitialization) {
            legacyYouTubePlayerView.m40429f(c7838c, z10, IFramePlayerOptions.INSTANCE.m39572a());
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m25946h() {
        this.legacyTubePlayerView.m40433j();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m25947c(FullscreenListener fullscreenListener) {
        Intrinsics3.m34267g(fullscreenListener, "fullscreenListener");
        return this.fullscreenListeners.add(fullscreenListener);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m25948d(YouTubePlayerListener youTubePlayerListener) {
        Intrinsics3.m34267g(youTubePlayerListener, "youTubePlayerListener");
        return this.legacyTubePlayerView.getWebViewYouTubePlayer().m40437c(youTubePlayerListener);
    }

    /* JADX INFO: renamed from: e */
    public final void m25949e(boolean enable) {
        this.legacyTubePlayerView.m40427d(enable);
    }

    /* JADX INFO: renamed from: f */
    public final void m25950f(YouTubePlayerCallback youTubePlayerCallback) {
        Intrinsics3.m34267g(youTubePlayerCallback, "youTubePlayerCallback");
        this.legacyTubePlayerView.m40428e(youTubePlayerCallback);
    }

    /* JADX INFO: renamed from: g */
    public final void m25951g() {
        this.legacyTubePlayerView.m40432i();
    }

    public final boolean getEnableAutomaticInitialization() {
        return this.enableAutomaticInitialization;
    }

    /* JADX INFO: renamed from: i */
    public final void m25952i() {
        this.legacyTubePlayerView.m40434k();
    }

    @Override // androidx.p562lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(event, "event");
        int i10 = C7836a.f26367a[event.ordinal()];
        if (i10 == 1) {
            m25951g();
        } else if (i10 == 2) {
            m25946h();
        } else {
            if (i10 != 3) {
                return;
            }
            m25952i();
        }
    }

    public final void setCustomPlayerUi(View view) {
        Intrinsics3.m34267g(view, "view");
        this.legacyTubePlayerView.setCustomPlayerUi(view);
    }

    public final void setEnableAutomaticInitialization(boolean z9) {
        this.enableAutomaticInitialization = z9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics3.m34267g(context, "context");
    }
}
