package p541y6;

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
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p498u6.PlayerConstants4;
import p498u6.YouTubePlayer;
import p509v6.AbstractYouTubePlayerListener;
import p509v6.FullscreenListener;
import p509v6.YouTubePlayerCallback;
import p509v6.YouTubePlayerListener;
import p520w6.IFramePlayerOptions;
import p531x6.NetworkObserver2;
import p531x6.PlaybackResumer;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y6.a, reason: use source file name */
/* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/R\"\u00104\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u00101\u001a\u0004\b2\u0010\"\"\u0004\b3\u0010%R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u0012058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0015098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00101¨\u0006?"}, m34209d2 = {"Ly6/a;", "Ly6/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lv6/b;", "listener", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;I)V", "Lv6/d;", "youTubePlayerListener", "", "handleNetworkEvents", "Lw6/a;", "playerOptions", "Le7/E;", "f", "(Lv6/d;ZLw6/a;)V", "Lv6/c;", "youTubePlayerCallback", "e", "(Lv6/c;)V", "Landroid/view/View;", "view", "setCustomPlayerUi", "(Landroid/view/View;)V", "k", "()V", IntegerTokenConverter.CONVERTER_KEY, "j", "g", "()Z", "enable", DateTokenConverter.CONVERTER_KEY, "(Z)V", "Ly6/c;", "Ly6/c;", "getWebViewYouTubePlayer$core_release", "()Ly6/c;", "webViewYouTubePlayer", "Lx6/b;", "Lx6/b;", "networkObserver", "Lx6/e;", "Lx6/e;", "playbackResumer", "Z", "h", "setYouTubePlayerReady$core_release", "isYouTubePlayerReady", "Lkotlin/Function0;", "l", "Lt7/a;", "initialize", "", "m", "Ljava/util/Set;", "youTubePlayerCallbacks", "n", "canPlay", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public InterfaceC10177a<Unit> initialize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Set<YouTubePlayerCallback> youTubePlayerCallbacks;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean canPlay;

    /* JADX INFO: renamed from: y6.a$a */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"y6/a$a", "Lv6/a;", "Lu6/e;", "youTubePlayer", "Lu6/d;", "state", "Le7/E;", "j", "(Lu6/e;Lu6/d;)V", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends AbstractYouTubePlayerListener {
        public a() {
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: j */
        public void mo28952j(YouTubePlayer youTubePlayer, PlayerConstants4 state) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            Intrinsics3.m34267g(state, "state");
            if (state != PlayerConstants4.PLAYING || LegacyYouTubePlayerView.this.m40430g()) {
                return;
            }
            youTubePlayer.mo38434a();
        }
    }

    /* JADX INFO: renamed from: y6.a$b */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"y6/a$b", "Lv6/a;", "Lu6/e;", "youTubePlayer", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lu6/e;)V", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends AbstractYouTubePlayerListener {
        public b() {
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: i */
        public void mo25955i(YouTubePlayer youTubePlayer) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            LegacyYouTubePlayerView.this.setYouTubePlayerReady$core_release(true);
            Iterator it = LegacyYouTubePlayerView.this.youTubePlayerCallbacks.iterator();
            while (it.hasNext()) {
                ((YouTubePlayerCallback) it.next()).mo28957a(youTubePlayer);
            }
            LegacyYouTubePlayerView.this.youTubePlayerCallbacks.clear();
            youTubePlayer.mo38440g(this);
        }
    }

    /* JADX INFO: renamed from: y6.a$d */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f42086e = new d();

        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: y6.a$e */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IFramePlayerOptions f42088i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ YouTubePlayerListener f42089j;

        /* JADX INFO: renamed from: y6.a$e$a */
        /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lu6/e;", "it", "Le7/E;", "a", "(Lu6/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<YouTubePlayer, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ YouTubePlayerListener f42090e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(YouTubePlayerListener youTubePlayerListener) {
                super(1);
                this.f42090e = youTubePlayerListener;
            }

            /* JADX INFO: renamed from: a */
            public final void m40435a(YouTubePlayer it) {
                Intrinsics3.m34267g(it, "it");
                it.mo38435b(this.f42090e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(YouTubePlayer youTubePlayer) {
                m40435a(youTubePlayer);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(IFramePlayerOptions iFramePlayerOptions, YouTubePlayerListener youTubePlayerListener) {
            super(0);
            this.f42088i = iFramePlayerOptions;
            this.f42089j = youTubePlayerListener;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LegacyYouTubePlayerView.this.getWebViewYouTubePlayer().m40439e(new a(this.f42089j), this.f42088i);
        }
    }

    public /* synthetic */ LegacyYouTubePlayerView(Context context, FullscreenListener fullscreenListener, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, fullscreenListener, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: d */
    public final void m40427d(boolean enable) {
        this.webViewYouTubePlayer.setBackgroundPlaybackEnabled$core_release(enable);
    }

    /* JADX INFO: renamed from: e */
    public final void m40428e(YouTubePlayerCallback youTubePlayerCallback) {
        Intrinsics3.m34267g(youTubePlayerCallback, "youTubePlayerCallback");
        if (this.isYouTubePlayerReady) {
            youTubePlayerCallback.mo28957a(this.webViewYouTubePlayer.getYoutubePlayer$core_release());
        } else {
            this.youTubePlayerCallbacks.add(youTubePlayerCallback);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m40429f(YouTubePlayerListener youTubePlayerListener, boolean handleNetworkEvents, IFramePlayerOptions playerOptions) {
        Intrinsics3.m34267g(youTubePlayerListener, "youTubePlayerListener");
        Intrinsics3.m34267g(playerOptions, "playerOptions");
        if (this.isYouTubePlayerReady) {
            throw new IllegalStateException("This YouTubePlayerView has already been initialized.");
        }
        if (handleNetworkEvents) {
            this.networkObserver.m39978d();
        }
        e eVar = new e(playerOptions, youTubePlayerListener);
        this.initialize = eVar;
        if (handleNetworkEvents) {
            return;
        }
        eVar.invoke();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m40430g() {
        return this.canPlay || this.webViewYouTubePlayer.getIsBackgroundPlaybackEnabled();
    }

    /* JADX INFO: renamed from: getWebViewYouTubePlayer$core_release, reason: from getter */
    public final WebViewYouTubePlayer getWebViewYouTubePlayer() {
        return this.webViewYouTubePlayer;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsYouTubePlayerReady() {
        return this.isYouTubePlayerReady;
    }

    /* JADX INFO: renamed from: i */
    public final void m40432i() {
        this.canPlay = true;
    }

    /* JADX INFO: renamed from: j */
    public final void m40433j() {
        if (!this.webViewYouTubePlayer.getIsBackgroundPlaybackEnabled()) {
            this.webViewYouTubePlayer.getYoutubePlayer$core_release().mo38434a();
        }
        this.canPlay = false;
    }

    /* JADX INFO: renamed from: k */
    public final void m40434k() {
        this.networkObserver.m39975a();
        removeView(this.webViewYouTubePlayer);
        this.webViewYouTubePlayer.removeAllViews();
        this.webViewYouTubePlayer.destroy();
    }

    public final void setCustomPlayerUi(View view) {
        Intrinsics3.m34267g(view, "view");
        removeViews(1, getChildCount() - 1);
        addView(view);
    }

    public final void setYouTubePlayerReady$core_release(boolean z9) {
        this.isYouTubePlayerReady = z9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyYouTubePlayerView(Context context, FullscreenListener listener, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(listener, "listener");
        WebViewYouTubePlayer webViewYouTubePlayer = new WebViewYouTubePlayer(context, listener, null, 0, 12, null);
        this.webViewYouTubePlayer = webViewYouTubePlayer;
        Context applicationContext = context.getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        NetworkObserver2 networkObserver2 = new NetworkObserver2(applicationContext);
        this.networkObserver = networkObserver2;
        PlaybackResumer playbackResumer = new PlaybackResumer();
        this.playbackResumer = playbackResumer;
        this.initialize = d.f42086e;
        this.youTubePlayerCallbacks = new LinkedHashSet();
        this.canPlay = true;
        addView(webViewYouTubePlayer, new FrameLayout.LayoutParams(-1, -1));
        webViewYouTubePlayer.m40437c(playbackResumer);
        webViewYouTubePlayer.m40437c(new a());
        webViewYouTubePlayer.m40437c(new b());
        networkObserver2.m39977c().add(new c());
    }

    /* JADX INFO: renamed from: y6.a$c */
    /* JADX INFO: compiled from: LegacyYouTubePlayerView.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m34209d2 = {"y6/a$c", "Lx6/b$a;", "Le7/E;", "a", "()V", "b", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements NetworkObserver2.a {
        public c() {
        }

        @Override // p531x6.NetworkObserver2.a
        /* JADX INFO: renamed from: a */
        public void mo39979a() {
            if (LegacyYouTubePlayerView.this.getIsYouTubePlayerReady()) {
                LegacyYouTubePlayerView.this.playbackResumer.m39985l(LegacyYouTubePlayerView.this.m40430g(), LegacyYouTubePlayerView.this.getWebViewYouTubePlayer().getYoutubePlayer$core_release());
            } else {
                LegacyYouTubePlayerView.this.initialize.invoke();
            }
        }

        @Override // p531x6.NetworkObserver2.a
        /* JADX INFO: renamed from: b */
        public void mo39980b() {
        }
    }
}
