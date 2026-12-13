package p341g3;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.text.HtmlCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.p561activity.OnBackPressedCallback;
import androidx.p562lifecycle.Lifecycle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.appbar.MaterialToolbar;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.Set;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p225W4.VisibilityExtensions;
import p323e7.Unit;
import p334f7.Sets2;
import p334f7._Sets;
import p343g5.Navigation2;
import p352h3.C8413a;
import p352h3.C8414b;
import p352h3.C8415c;
import p385k3.AndroidVersion;
import p488t7.InterfaceC10177a;
import p498u6.PlayerConstants3;
import p498u6.PlayerConstants4;
import p498u6.YouTubePlayer;
import p509v6.AbstractYouTubePlayerListener;
import p509v6.FullscreenListener;
import p509v6.YouTubePlayerCallback;
import p531x6.VideoIdParser;
import p538y3.BooleanExtensions2;
import p538y3.ColorExtensions;
import p538y3.ResourceExtensions;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g3.d, reason: use source file name */
/* JADX INFO: compiled from: BaseYoutubeActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Å\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001^\b\u0016\u0018\u0000 \u0096\u00012\u00020\u00012\u00020\u0002:\b\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001b\u0010\u0004J\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000bH\u0014¢\u0006\u0004\b'\u0010\u0004J-\u0010-\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0004J!\u00105\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000b¢\u0006\u0004\b7\u0010\u0004J\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u000208H\u0004¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u000bH\u0014¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u000bH\u0014¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u000bH\u0014¢\u0006\u0004\b>\u0010\u0004JI\u0010C\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u0002082\b\b\u0002\u0010B\u001a\u000208H\u0014¢\u0006\u0004\bC\u0010DR\u001a\u0010J\u001a\u00020E8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR$\u0010Q\u001a\u0004\u0018\u00010(8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010LR\u0018\u0010?\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010LR\u0018\u0010Z\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010LR\u0018\u0010]\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R$\u0010f\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u00078\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bc\u0010d\"\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0018\u0010\u0081\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0083\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001R\u001c\u0010\u0091\u0001\u001a\u00070\u008e\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0095\u0001\u001a\u00070\u0092\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u009b\u0001"}, m34209d2 = {"Lg3/d;", "Landroidx/appcompat/app/AppCompatActivity;", "Lg3/g;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "S", "(Landroid/content/Intent;)Z", "R", "Le7/E;", "J", "(Landroid/content/Intent;)V", "X", "K", "V", "Q", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onNewIntent", "onStop", "onStart", "onUserLeaveHint", "isInPictureInPictureMode", "Landroid/content/res/Configuration;", "newConfig", "onPictureInPictureModeChanged", "(ZLandroid/content/res/Configuration;)V", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onDestroy", "", "title", "channel", "Landroid/graphics/Bitmap;", "thumbnail", "f", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "", "th", "g", "(Ljava/lang/Throwable;)V", "finishAndRemoveTask", "options", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V", "c0", "", "time", "Y", "(F)V", "a0", "U", "M", "videoTitle", "playing", "currentTime", "duration", "b0", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V", "Lg3/d$d;", "e", "Lg3/d$d;", "N", "()Lg3/d$d;", "configuration", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "P", "()Ljava/lang/String;", "setVideoId", "(Ljava/lang/String;)V", "videoId", "Lu6/e;", "j", "Lu6/e;", "youTubePlayer", "k", "savedVideoId", "l", "m", "videoChannel", "n", "Landroid/graphics/Bitmap;", "videoThumbnail", "g3/d$e", "o", "Lg3/d$e;", "fullscreenBackCallback", "value", "p", "Z", "(Z)V", "isFullscreen", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;", "q", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;", "youTubePlayerView", "Landroid/widget/FrameLayout;", "r", "Landroid/widget/FrameLayout;", "fullScreenViewContainer", "Landroid/view/View;", "s", "Landroid/view/View;", "playerUiContainer", "Lg3/f;", "t", "Lg3/f;", "playbackReceiver", "Lg3/e;", "u", "Lg3/e;", "fullScreenHelper", "Lu6/d;", "v", "Lu6/d;", "currentState", "w", "F", "currentVideoTime", "x", "videoDuration", "Landroid/widget/ImageView;", "y", "Landroid/widget/ImageView;", "errorIcon", "Landroid/widget/TextView;", "z", "Landroid/widget/TextView;", "errorSummary", "A", "errorButton", "Lg3/d$c;", "B", "Lg3/d$c;", "youTubePlayerListener", "Lg3/d$b;", "C", "Lg3/d$b;", "youTubeFullScreenListener", "D", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class BaseYoutubeActivity extends AppCompatActivity implements VideoMetaListener {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E */
    public static final AsyncLoggerDecorator f32188E = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(BaseYoutubeActivity.class)));

    /* JADX INFO: renamed from: F */
    public static final Set<String> f32189F = Sets2.m28326i("youtube.com", "youtu.be");

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public TextView errorButton;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String videoId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public YouTubePlayer youTubePlayer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String savedVideoId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String videoTitle;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String videoChannel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Bitmap videoThumbnail;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean isFullscreen;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public YouTubePlayerView youTubePlayerView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FrameLayout fullScreenViewContainer;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public View playerUiContainer;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public PlaybackReceiver playbackReceiver;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public float currentVideoTime;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public float videoDuration;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ImageView errorIcon;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public TextView errorSummary;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final d configuration = new d(0, null, false, 7, null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final e fullscreenBackCallback = new e();

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final FullScreenHelper fullScreenHelper = new FullScreenHelper(this, new View[0]);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public PlayerConstants4 currentState = PlayerConstants4.UNKNOWN;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final c youTubePlayerListener = new c();

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final b youTubeFullScreenListener = new b();

    /* JADX INFO: renamed from: g3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BaseYoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lg3/d$a;", "", "<init>", "()V", "LC3/a;", "LOG", "LC3/a;", "a", "()LC3/a;", "getLOG$annotations", "", "VIDEO_ID_QUERY_PARAM", "Ljava/lang/String;", "", "externalRedirectHosts", "Ljava/util/Set;", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final AsyncLoggerDecorator m28948a() {
            return BaseYoutubeActivity.f32188E;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: g3.d$b */
    /* JADX INFO: compiled from: BaseYoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lg3/d$b;", "Lv6/b;", "<init>", "(Lg3/d;)V", "Landroid/view/View;", "fullscreenView", "Lkotlin/Function0;", "Le7/E;", "exitFullscreen", "a", "(Landroid/view/View;Lt7/a;)V", "b", "()V", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b implements FullscreenListener {
        public b() {
        }

        @Override // p509v6.FullscreenListener
        /* JADX INFO: renamed from: a */
        public void mo25953a(View fullscreenView, InterfaceC10177a<Unit> exitFullscreen) {
            Intrinsics3.m34267g(fullscreenView, "fullscreenView");
            Intrinsics3.m34267g(exitFullscreen, "exitFullscreen");
            BaseYoutubeActivity.this.m28944Z(true);
            BaseYoutubeActivity.this.fullScreenHelper.m28958a();
            View view = BaseYoutubeActivity.this.playerUiContainer;
            if (view != null) {
                VisibilityExtensions.m13035b(view, false, 1, null);
            }
            FrameLayout frameLayout = BaseYoutubeActivity.this.fullScreenViewContainer;
            if (frameLayout != null) {
                VisibilityExtensions.m13036c(frameLayout);
            }
            FrameLayout frameLayout2 = BaseYoutubeActivity.this.fullScreenViewContainer;
            if (frameLayout2 != null) {
                frameLayout2.addView(fullscreenView);
            }
            if (BaseYoutubeActivity.this.getRequestedOrientation() != 0) {
                BaseYoutubeActivity.this.setRequestedOrientation(6);
            }
        }

        @Override // p509v6.FullscreenListener
        /* JADX INFO: renamed from: b */
        public void mo25954b() {
            BaseYoutubeActivity.this.m28944Z(false);
            BaseYoutubeActivity.this.fullScreenHelper.m28959b();
            View view = BaseYoutubeActivity.this.playerUiContainer;
            if (view != null) {
                VisibilityExtensions.m13036c(view);
            }
            FrameLayout frameLayout = BaseYoutubeActivity.this.fullScreenViewContainer;
            if (frameLayout != null) {
                VisibilityExtensions.m13035b(frameLayout, false, 1, null);
            }
            FrameLayout frameLayout2 = BaseYoutubeActivity.this.fullScreenViewContainer;
            if (frameLayout2 != null) {
                frameLayout2.removeAllViews();
            }
            if (BaseYoutubeActivity.this.getRequestedOrientation() != 4) {
                BaseYoutubeActivity.this.setRequestedOrientation(4);
            }
        }
    }

    /* JADX INFO: renamed from: g3.d$c */
    /* JADX INFO: compiled from: BaseYoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lg3/d$c;", "Lv6/a;", "<init>", "(Lg3/d;)V", "Lu6/e;", "youTubePlayer", "Lu6/c;", "error", "Le7/E;", "e", "(Lu6/e;Lu6/c;)V", "Lu6/d;", "state", "j", "(Lu6/e;Lu6/d;)V", "", "second", "k", "(Lu6/e;F)V", "duration", "g", "", "videoId", "h", "(Lu6/e;Ljava/lang/String;)V", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class c extends AbstractYouTubePlayerListener {
        public c() {
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: e */
        public void mo28949e(YouTubePlayer youTubePlayer, PlayerConstants3 error) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            Intrinsics3.m34267g(error, "error");
            BaseYoutubeActivity.m28923O().warn("Error playing video " + BaseYoutubeActivity.this.getVideoId() + ": " + error);
            BaseYoutubeActivity.this.mo17391a0();
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: g */
        public void mo28950g(YouTubePlayer youTubePlayer, float duration) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            super.mo28950g(youTubePlayer, duration);
            BaseYoutubeActivity.this.videoDuration = duration;
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: h */
        public void mo28951h(YouTubePlayer youTubePlayer, String videoId) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            Intrinsics3.m34267g(videoId, "videoId");
            BaseYoutubeActivity.m28923O().info("Opened recommended video: " + videoId);
            YouTubeMetaParser.f32225a.m28968e(videoId, BaseYoutubeActivity.this.getConfiguration().m28955b().invoke(), BaseYoutubeActivity.this);
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: j */
        public void mo28952j(YouTubePlayer youTubePlayer, PlayerConstants4 state) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            Intrinsics3.m34267g(state, "state");
            if (state == PlayerConstants4.PAUSED && BaseYoutubeActivity.this.currentState == PlayerConstants4.PLAYING && !BaseYoutubeActivity.this.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                youTubePlayer.mo38436c();
                return;
            }
            BaseYoutubeActivity.this.currentState = state;
            if (state == PlayerConstants4.ENDED) {
                BaseYoutubeActivity.this.mo17388M();
            } else {
                BaseYoutubeActivity baseYoutubeActivity = BaseYoutubeActivity.this;
                baseYoutubeActivity.mo17392b0(baseYoutubeActivity.videoTitle, BaseYoutubeActivity.this.videoChannel, BaseYoutubeActivity.this.videoThumbnail, state == PlayerConstants4.PLAYING, BaseYoutubeActivity.this.currentVideoTime, BaseYoutubeActivity.this.videoDuration);
            }
            BaseYoutubeActivity.this.invalidateOptionsMenu();
        }

        @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
        /* JADX INFO: renamed from: k */
        public void mo28953k(YouTubePlayer youTubePlayer, float second) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            super.mo28953k(youTubePlayer, second);
            BaseYoutubeActivity.this.currentVideoTime = second;
            if (BaseYoutubeActivity.this.currentState != PlayerConstants4.PLAYING) {
                return;
            }
            BaseYoutubeActivity baseYoutubeActivity = BaseYoutubeActivity.this;
            baseYoutubeActivity.mo17392b0(baseYoutubeActivity.videoTitle, BaseYoutubeActivity.this.videoChannel, BaseYoutubeActivity.this.videoThumbnail, true, BaseYoutubeActivity.this.currentVideoTime, BaseYoutubeActivity.this.videoDuration);
        }
    }

    /* JADX INFO: renamed from: g3.d$d */
    /* JADX INFO: compiled from: BaseYoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0004\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lg3/d$d;", "", "", "homeAsUpIndicator", "Lkotlin/Function0;", "", "getLocale", "", "errorButtonAvailable", "<init>", "(ILt7/a;Z)V", "a", "I", "c", "()I", "b", "Lt7/a;", "()Lt7/a;", "Z", "()Z", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int homeAsUpIndicator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final InterfaceC10177a<String> getLocale;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean errorButtonAvailable;

        /* JADX INFO: renamed from: g3.d$d$a */
        /* JADX INFO: compiled from: BaseYoutubeActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public static final a f32217e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "en";
            }
        }

        public d() {
            this(0, null, false, 7, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getErrorButtonAvailable() {
            return this.errorButtonAvailable;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC10177a<String> m28955b() {
            return this.getLocale;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getHomeAsUpIndicator() {
            return this.homeAsUpIndicator;
        }

        public d(int i10, InterfaceC10177a<String> getLocale, boolean z9) {
            Intrinsics3.m34267g(getLocale, "getLocale");
            this.homeAsUpIndicator = i10;
            this.getLocale = getLocale;
            this.errorButtonAvailable = z9;
        }

        public /* synthetic */ d(int i10, InterfaceC10177a interfaceC10177a, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? a.f32217e : interfaceC10177a, (i11 & 4) != 0 ? true : z9);
        }
    }

    /* JADX INFO: renamed from: g3.d$e */
    /* JADX INFO: compiled from: BaseYoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"g3/d$e", "Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "handleOnBackPressed", "()V", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends OnBackPressedCallback {
        public e() {
            super(false);
        }

        @Override // androidx.p561activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            YouTubePlayer youTubePlayer = BaseYoutubeActivity.this.youTubePlayer;
            if (youTubePlayer != null) {
                youTubePlayer.mo38437d();
            }
        }
    }

    /* JADX INFO: renamed from: g3.d$f */
    /* JADX INFO: compiled from: BaseYoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"g3/d$f", "Lv6/c;", "Lu6/e;", "youTubePlayer", "Le7/E;", "a", "(Lu6/e;)V", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f implements YouTubePlayerCallback {
        public f() {
        }

        @Override // p509v6.YouTubePlayerCallback
        /* JADX INFO: renamed from: a */
        public void mo28957a(YouTubePlayer youTubePlayer) {
            Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
            BaseYoutubeActivity.this.youTubePlayer = youTubePlayer;
            String videoId = BaseYoutubeActivity.this.getVideoId();
            if (videoId != null) {
                youTubePlayer.mo38441h(videoId, BaseYoutubeActivity.this.currentVideoTime);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    private final void m28921K() {
        View viewFindViewById;
        if (AndroidVersion.f36465a.m33754k() && (viewFindViewById = findViewById(R.id.content)) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: g3.a
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return BaseYoutubeActivity.m28922L(view, windowInsetsCompat);
                }
            });
        }
    }

    /* JADX INFO: renamed from: L */
    public static final WindowInsetsCompat m28922L(View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsets;
    }

    /* JADX INFO: renamed from: O */
    public static final AsyncLoggerDecorator m28923O() {
        return INSTANCE.m28948a();
    }

    /* JADX INFO: renamed from: T */
    public static final void m28924T(BaseYoutubeActivity this$0, String str) {
        Intrinsics3.m34267g(this$0, "this$0");
        ActionBar supportActionBar = this$0.getSupportActionBar();
        if (supportActionBar == null) {
            return;
        }
        supportActionBar.setTitle(str);
    }

    /* JADX INFO: renamed from: W */
    public static final void m28925W(String str, BaseYoutubeActivity this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (str != null) {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context applicationContext = this$0.getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            Navigation2.m29027F(navigation2, applicationContext, str, null, false, 12, null);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m28936J(Intent intent) {
        int i10;
        Uri data = intent.getData();
        if (data != null && (i10 = (int) this.currentVideoTime) > 0) {
            Set<String> queryParameterNames = data.getQueryParameterNames();
            Intrinsics3.m34266f(queryParameterNames, "getQueryParameterNames(...)");
            Set<String> setM28327j = _Sets.m28327j(queryParameterNames, Sets2.m28326i("t", "start"));
            Uri.Builder builderClearQuery = data.buildUpon().clearQuery();
            for (String str : setM28327j) {
                builderClearQuery.appendQueryParameter(str, data.getQueryParameter(str));
            }
            builderClearQuery.appendQueryParameter("t", String.valueOf(i10));
            intent.setData(builderClearQuery.build());
        }
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public d getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final String getVideoId() {
        return this.videoId;
    }

    /* JADX INFO: renamed from: Q */
    public final void m28938Q() {
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        if (youTubePlayerView != null) {
            VisibilityExtensions.m13036c(youTubePlayerView);
        }
        ImageView imageView = this.errorIcon;
        if (imageView != null) {
            VisibilityExtensions.m13035b(imageView, false, 1, null);
        }
        TextView textView = this.errorSummary;
        if (textView != null) {
            VisibilityExtensions.m13035b(textView, false, 1, null);
        }
        TextView textView2 = this.errorButton;
        if (textView2 != null) {
            VisibilityExtensions.m13035b(textView2, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: R */
    public final boolean m28939R(Intent intent) {
        Uri data = intent.getData();
        return Intrinsics3.m34262b(data != null ? data.getQueryParameter("v") : null, this.videoId);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m28940S(Intent intent) {
        Uri data;
        String host;
        if (this.videoId == null || isFinishing() || !Intrinsics3.m34262b(intent.getAction(), "android.intent.action.VIEW") || (data = intent.getData()) == null || (host = data.getHost()) == null) {
            return false;
        }
        String lowerCase = host.toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return false;
        }
        Set<String> set = f32189F;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        for (String str : set) {
            if (!Intrinsics3.m34262b(lowerCase, str)) {
                if (StringsJVM.m8995w(lowerCase, "." + str, false, 2, null)) {
                }
            }
            return data.getQueryParameter("v") != null;
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public void mo17390U() {
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        if (youTubePlayerView == null) {
            return;
        }
        String str = this.videoId;
        if (str != null) {
            f32188E.info("Opened video: " + str);
            YouTubeMetaParser.f32225a.m28968e(str, getConfiguration().m28955b().invoke(), this);
        } else {
            mo17391a0();
        }
        youTubePlayerView.m25950f(new f());
        youTubePlayerView.m25949e(true);
        youTubePlayerView.m25948d(this.youTubePlayerListener);
        youTubePlayerView.m25947c(this.youTubeFullScreenListener);
        getLifecycle().addObserver(youTubePlayerView);
    }

    /* JADX INFO: renamed from: V */
    public final boolean m28941V(Intent intent) {
        final String stringExtra = intent.getStringExtra("youtube_url");
        f32188E.info("Video url is " + stringExtra);
        if (!intent.getBooleanExtra("youtube_new_video", false)) {
            return true;
        }
        VideoIdParser.b bVarM39987d = VideoIdParser.m39987d(VideoIdParser.f41828a, stringExtra, null, 2, null);
        if (bVarM39987d instanceof VideoIdParser.b.Success) {
            VideoIdParser.b.Success success = (VideoIdParser.b.Success) bVarM39987d;
            this.videoId = success.getId();
            this.currentVideoTime = success.getTimeCode();
        } else if (bVarM39987d instanceof VideoIdParser.b.a) {
            this.currentVideoTime = 0.0f;
            this.videoId = null;
        } else {
            boolean z9 = bVarM39987d instanceof VideoIdParser.b.Redirect;
        }
        TextView textView = this.errorButton;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: g3.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseYoutubeActivity.m28925W(stringExtra, this, view);
                }
            });
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public final void m28942X() {
        this.currentState = PlayerConstants4.PAUSED;
        YouTubePlayer youTubePlayer = this.youTubePlayer;
        if (youTubePlayer != null) {
            youTubePlayer.mo38434a();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m28943Y(float time) {
        YouTubePlayer youTubePlayer = this.youTubePlayer;
        if (youTubePlayer != null) {
            youTubePlayer.mo38439f(_Ranges.m40825i(time, 0.0f, this.videoDuration));
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m28944Z(boolean z9) {
        this.isFullscreen = z9;
        this.fullscreenBackCallback.setEnabled(z9);
    }

    /* JADX INFO: renamed from: a0 */
    public void mo17391a0() {
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        if (youTubePlayerView != null) {
            VisibilityExtensions.m13034a(youTubePlayerView, false);
        }
        ImageView imageView = this.errorIcon;
        if (imageView != null) {
            VisibilityExtensions.m13036c(imageView);
        }
        TextView textView = this.errorSummary;
        if (textView != null) {
            VisibilityExtensions.m13036c(textView);
        }
        TextView textView2 = this.errorButton;
        if (textView2 != null) {
            VisibilityExtensions.m13036c(textView2);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m28945c0() {
        if (this.currentState == PlayerConstants4.PLAYING) {
            m28942X();
            mo17392b0(this.videoTitle, this.videoChannel, this.videoThumbnail, false, this.currentVideoTime, this.videoDuration);
        } else {
            YouTubePlayer youTubePlayer = this.youTubePlayer;
            if (youTubePlayer != null) {
                youTubePlayer.mo38436c();
            }
            mo17392b0(this.videoTitle, this.videoChannel, this.videoThumbnail, true, this.currentVideoTime, this.videoDuration);
        }
    }

    @Override // p341g3.VideoMetaListener
    /* JADX INFO: renamed from: f */
    public void mo28946f(final String title, String channel, Bitmap thumbnail) {
        if (title == null || channel == null) {
            f32188E.warn("Some meta info is null");
            return;
        }
        this.videoTitle = title;
        this.videoChannel = channel;
        this.videoThumbnail = thumbnail;
        runOnUiThread(new Runnable() { // from class: g3.c
            @Override // java.lang.Runnable
            public final void run() {
                BaseYoutubeActivity.m28924T(this.f32185e, title);
            }
        });
        mo17392b0(title, channel, thumbnail, this.currentState == PlayerConstants4.PLAYING, this.currentVideoTime, this.videoDuration);
    }

    @Override // android.app.Activity
    public void finishAndRemoveTask() {
        m28942X();
        super.finishAndRemoveTask();
    }

    @Override // p341g3.VideoMetaListener
    /* JADX INFO: renamed from: g */
    public void mo28947g(Throwable th) {
        Intrinsics3.m34267g(th, "th");
        f32188E.warn("Unable to load video meta info\n", th);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.p561activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        ActionBar supportActionBar;
        Intrinsics3.m34267g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i10 = newConfig.orientation;
        if (i10 == 2) {
            ActionBar supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.hide();
                return;
            }
            return;
        }
        if (i10 != 1 || (supportActionBar = getSupportActionBar()) == null) {
            return;
        }
        supportActionBar.show();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.fullscreenBackCallback);
        setContentView(C8415c.f32745a);
        m28921K();
        this.currentVideoTime = savedInstanceState != null ? savedInstanceState.getFloat("current_video_time") : 0.0f;
        TextView textView = null;
        this.savedVideoId = savedInstanceState != null ? savedInstanceState.getString("current_video_id") : null;
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            window.setStatusBarColor(ColorExtensions.m40365a(this, C8413a.f32736d));
            window.setNavigationBarColor(ColorExtensions.m40365a(this, C8413a.f32734b));
            window.setBackgroundDrawable(new ColorDrawable(ColorExtensions.m40365a(this, C8413a.f32734b)));
        }
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(C8414b.f32742e);
        materialToolbar.setTitleCentered(BooleanExtensions2.m40363a(this, C8413a.f32735c, false));
        materialToolbar.setTitle(getString(ResourceExtensions.m40382a(this, C8413a.f32737e)));
        setSupportActionBar(materialToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            supportActionBar.setHomeAsUpIndicator(getConfiguration().getHomeAsUpIndicator());
        }
        this.youTubePlayerView = (YouTubePlayerView) findViewById(C8414b.f32744g);
        this.fullScreenViewContainer = (FrameLayout) findViewById(C8414b.f32741d);
        this.playerUiContainer = findViewById(C8414b.f32743f);
        PlaybackReceiver playbackReceiver = new PlaybackReceiver(this);
        playbackReceiver.m28962a();
        this.playbackReceiver = playbackReceiver;
        this.errorIcon = (ImageView) findViewById(C8414b.f32739b);
        TextView textView2 = (TextView) findViewById(C8414b.f32740c);
        if (textView2 != null) {
            int iM40382a = ResourceExtensions.m40382a(this, C8413a.f32733a);
            textView2.setText(iM40382a != 0 ? HtmlCompat.fromHtml(getString(iM40382a, Arrays.copyOf(new Object[]{"showSupportScreen"}, 1)), 63) : null);
            textView = textView2;
        }
        this.errorSummary = textView;
        if (getConfiguration().getErrorButtonAvailable()) {
            this.errorButton = (TextView) findViewById(C8414b.f32738a);
        }
        String str = this.savedVideoId;
        if (str == null) {
            Intent intent = getIntent();
            Intrinsics3.m34266f(intent, "getIntent(...)");
            m28941V(intent);
        } else {
            this.videoId = str;
        }
        mo17390U();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PlaybackReceiver playbackReceiver = this.playbackReceiver;
        if (playbackReceiver != null) {
            playbackReceiver.m28963b();
        }
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        if (youTubePlayerView != null) {
            getLifecycle().removeObserver(youTubePlayerView);
            youTubePlayerView.m25952i();
        }
        this.youTubePlayerView = null;
        mo17388M();
    }

    @Override // androidx.p561activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics3.m34267g(intent, "intent");
        super.onNewIntent(intent);
        boolean zM28941V = m28941V(intent);
        m28938Q();
        if (zM28941V) {
            return;
        }
        mo17390U();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics3.m34267g(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        finishAndRemoveTask();
        return true;
    }

    @Override // androidx.p561activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        Intrinsics3.m34267g(newConfig, "newConfig");
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
        if (isInPictureInPictureMode) {
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.hide();
                return;
            }
            return;
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.show();
        }
    }

    @Override // androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics3.m34267g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putFloat("current_video_time", this.currentVideoTime);
        outState.putString("current_video_id", this.videoId);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        if (youTubePlayerView != null) {
            getLifecycle().addObserver(youTubePlayerView);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        if (youTubePlayerView != null) {
            getLifecycle().removeObserver(youTubePlayerView);
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            enterPictureInPictureMode();
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle options) {
        Intrinsics3.m34267g(intent, "intent");
        boolean zM28940S = m28940S(intent);
        if (zM28940S) {
            if (m28939R(intent)) {
                m28936J(intent);
            }
            m28942X();
        }
        super.startActivity(intent, options);
        if (zM28940S) {
            finishAndRemoveTask();
        }
    }

    /* JADX INFO: renamed from: M */
    public void mo17388M() {
    }

    /* JADX INFO: renamed from: b0 */
    public void mo17392b0(String videoTitle, String channel, Bitmap thumbnail, boolean playing, float currentTime, float duration) {
    }
}
