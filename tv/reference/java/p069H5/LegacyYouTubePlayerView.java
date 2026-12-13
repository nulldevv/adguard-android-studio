package p069H5;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p033D5.PlayerConstants4;
import p033D5.YouTubePlayer;
import p042E5.AbstractYouTubePlayerListener;
import p042E5.FullscreenListener;
import p042E5.YouTubePlayerCallback;
import p042E5.YouTubePlayerListener;
import p051F5.IFramePlayerOptions;
import p060G5.NetworkObserver2;
import p060G5.PlaybackResumer;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H5.a, reason: use source file name */
/* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\"\u00100\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010/R\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u0012018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010,¨\u0006<"}, m19802d2 = {"LH5/a;", "LH5/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE5/b;", "listener", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;LE5/b;Landroid/util/AttributeSet;I)V", "LE5/d;", "youTubePlayerListener", "", "handleNetworkEvents", "LF5/a;", "playerOptions", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(LE5/d;ZLF5/a;)V", "Landroid/view/View;", "view", "setCustomPlayerUi", "(Landroid/view/View;)V", IntegerTokenConverter.CONVERTER_KEY, "()V", "g", "h", "e", "()Z", "LH5/c;", "LH5/c;", "getWebViewYouTubePlayer$core_release", "()LH5/c;", "webViewYouTubePlayer", "LG5/b;", "LG5/b;", "networkObserver", "LG5/e;", "j", "LG5/e;", "playbackResumer", "k", "Z", "f", "setYouTubePlayerReady$core_release", "(Z)V", "isYouTubePlayerReady", "Lkotlin/Function0;", "l", "LB6/a;", "initialize", "", "LE5/c;", "m", "Ljava/util/Set;", "youTubePlayerCallbacks", "n", "canPlay", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LegacyYouTubePlayerView extends SixteenByNineFrameLayout {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final WebViewYouTubePlayer webViewYouTubePlayer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final NetworkObserver2 networkObserver;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final PlaybackResumer playbackResumer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isYouTubePlayerReady;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> initialize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Set<YouTubePlayerCallback> youTubePlayerCallbacks;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean canPlay;

    /* JADX INFO: renamed from: H5.a$a */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"H5/a$a", "LE5/a;", "LD5/e;", "youTubePlayer", "LD5/d;", "state", "Lm6/E;", "k", "(LD5/e;LD5/d;)V", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends AbstractYouTubePlayerListener {
        public a() {
        }

        @Override // p042E5.AbstractYouTubePlayerListener, p042E5.YouTubePlayerListener
        /* JADX INFO: renamed from: k */
        public void mo1185k(YouTubePlayer youTubePlayer, PlayerConstants4 state) {
            Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
            Intrinsics.m19859f(state, "state");
            if (state != PlayerConstants4.PLAYING || LegacyYouTubePlayerView.this.m2214e()) {
                return;
            }
            youTubePlayer.mo772a();
        }
    }

    /* JADX INFO: renamed from: H5.a$b */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"H5/a$b", "LE5/a;", "LD5/e;", "youTubePlayer", "Lm6/E;", "h", "(LD5/e;)V", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends AbstractYouTubePlayerListener {
        public b() {
        }

        @Override // p042E5.AbstractYouTubePlayerListener, p042E5.YouTubePlayerListener
        /* JADX INFO: renamed from: h */
        public void mo1182h(YouTubePlayer youTubePlayer) {
            Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
            LegacyYouTubePlayerView.this.setYouTubePlayerReady$core_release(true);
            Iterator it = LegacyYouTubePlayerView.this.youTubePlayerCallbacks.iterator();
            while (it.hasNext()) {
                ((YouTubePlayerCallback) it.next()).m1188a(youTubePlayer);
            }
            LegacyYouTubePlayerView.this.youTubePlayerCallbacks.clear();
            youTubePlayer.mo774c(this);
        }
    }

    /* JADX INFO: renamed from: H5.a$d */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f1894e = new d();

        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: H5.a$e */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IFramePlayerOptions f1896i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ YouTubePlayerListener f1897j;

        /* JADX INFO: renamed from: H5.a$e$a */
        /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LD5/e;", "it", "Lm6/E;", "a", "(LD5/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<YouTubePlayer, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ YouTubePlayerListener f1898e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(YouTubePlayerListener youTubePlayerListener) {
                super(1);
                this.f1898e = youTubePlayerListener;
            }

            /* JADX INFO: renamed from: a */
            public final void m2219a(YouTubePlayer it) {
                Intrinsics.m19859f(it, "it");
                it.mo776e(this.f1898e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(YouTubePlayer youTubePlayer) {
                m2219a(youTubePlayer);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(IFramePlayerOptions iFramePlayerOptions, YouTubePlayerListener youTubePlayerListener) {
            super(0);
            this.f1896i = iFramePlayerOptions;
            this.f1897j = youTubePlayerListener;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LegacyYouTubePlayerView.this.getWebViewYouTubePlayer().m2223e(new a(this.f1897j), this.f1896i);
        }
    }

    public /* synthetic */ LegacyYouTubePlayerView(Context context, FullscreenListener fullscreenListener, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, fullscreenListener, (i10 & 4) != 0 ? null : attributeSet, (i10 & 8) != 0 ? 0 : i9);
    }

    /* JADX INFO: renamed from: d */
    public final void m2213d(YouTubePlayerListener youTubePlayerListener, boolean handleNetworkEvents, IFramePlayerOptions playerOptions) {
        Intrinsics.m19859f(youTubePlayerListener, "youTubePlayerListener");
        Intrinsics.m19859f(playerOptions, "playerOptions");
        if (this.isYouTubePlayerReady) {
            throw new IllegalStateException("This YouTubePlayerView has already been initialized.");
        }
        if (handleNetworkEvents) {
            this.networkObserver.m1747d();
        }
        e eVar = new e(playerOptions, youTubePlayerListener);
        this.initialize = eVar;
        if (handleNetworkEvents) {
            return;
        }
        eVar.invoke();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2214e() {
        return this.canPlay || this.webViewYouTubePlayer.getIsBackgroundPlaybackEnabled();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsYouTubePlayerReady() {
        return this.isYouTubePlayerReady;
    }

    /* JADX INFO: renamed from: g */
    public final void m2216g() {
        this.canPlay = true;
    }

    /* JADX INFO: renamed from: getWebViewYouTubePlayer$core_release, reason: from getter */
    public final WebViewYouTubePlayer getWebViewYouTubePlayer() {
        return this.webViewYouTubePlayer;
    }

    /* JADX INFO: renamed from: h */
    public final void m2217h() {
        if (!this.webViewYouTubePlayer.getIsBackgroundPlaybackEnabled()) {
            this.webViewYouTubePlayer.getYoutubePlayer$core_release().mo772a();
        }
        this.canPlay = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m2218i() {
        this.networkObserver.m1744a();
        removeView(this.webViewYouTubePlayer);
        this.webViewYouTubePlayer.removeAllViews();
        this.webViewYouTubePlayer.destroy();
    }

    public final void setCustomPlayerUi(View view) {
        Intrinsics.m19859f(view, "view");
        removeViews(1, getChildCount() - 1);
        addView(view);
    }

    public final void setYouTubePlayerReady$core_release(boolean z9) {
        this.isYouTubePlayerReady = z9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyYouTubePlayerView(Context context, FullscreenListener listener, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(listener, "listener");
        WebViewYouTubePlayer webViewYouTubePlayer = new WebViewYouTubePlayer(context, listener, null, 0, 12, null);
        this.webViewYouTubePlayer = webViewYouTubePlayer;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        NetworkObserver2 networkObserver2 = new NetworkObserver2(applicationContext);
        this.networkObserver = networkObserver2;
        PlaybackResumer playbackResumer = new PlaybackResumer();
        this.playbackResumer = playbackResumer;
        this.initialize = d.f1894e;
        this.youTubePlayerCallbacks = new LinkedHashSet();
        this.canPlay = true;
        addView(webViewYouTubePlayer, new FrameLayout.LayoutParams(-1, -1));
        webViewYouTubePlayer.m2221c(playbackResumer);
        webViewYouTubePlayer.m2221c(new a());
        webViewYouTubePlayer.m2221c(new b());
        networkObserver2.m1746c().add(new c());
    }

    /* JADX INFO: renamed from: H5.a$c */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m19802d2 = {"H5/a$c", "LG5/b$a;", "Lm6/E;", "a", "()V", "b", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c implements NetworkObserver2.a {
        public c() {
        }

        @Override // p060G5.NetworkObserver2.a
        /* JADX INFO: renamed from: a */
        public void mo1748a() {
            if (LegacyYouTubePlayerView.this.getIsYouTubePlayerReady()) {
                LegacyYouTubePlayerView.this.playbackResumer.m1754l(LegacyYouTubePlayerView.this.m2214e(), LegacyYouTubePlayerView.this.getWebViewYouTubePlayer().getYoutubePlayer$core_release());
            } else {
                LegacyYouTubePlayerView.this.initialize.invoke();
            }
        }

        @Override // p060G5.NetworkObserver2.a
        /* JADX INFO: renamed from: b */
        public void mo1749b() {
        }
    }
}
