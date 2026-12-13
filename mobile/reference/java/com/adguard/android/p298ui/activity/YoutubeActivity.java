package com.adguard.android.p298ui.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.media.app.NotificationCompat;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p056F5.Localization;
import p061G0.ChannelInfo;
import p061G0.NotificationManager;
import p094J3.EventRefPage;
import p095J4.NotificationBuilderPackager;
import p105K4.ActionButtonPackager;
import p105K4.PendingIntentPackager;
import p105K4.PendingIntentReceiver;
import p126M5.TelemetryViewModel;
import p315e.C7989e;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p341g3.BaseYoutubeActivity;
import p343g5.Navigation2;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p524x.DistributionManager;
import p528x3.PendingIntentExtensions;
import p544z.EventRefererPage;
import p554I2.YoutubeViewModel;
import p558S4.NotificationId;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: YoutubeActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0004JE\u0010\u001b\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n0\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\u0004JA\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010\u001cR\u001b\u0010,\u001a\u00020'8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\bI\u0010J¨\u0006L"}, m34209d2 = {"Lcom/adguard/android/ui/activity/YoutubeActivity;", "Lg3/d;", "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "<init>", "()V", "Lz/e;", "h0", "()Lz/e;", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "U", "a0", "M", "", "videoTitle", "channel", "Landroid/graphics/Bitmap;", "thumbnail", "", "playing", "", "currentTime", "duration", "b0", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V", "Lkotlin/Function2;", "LJ4/a;", "Landroid/content/Context;", "m0", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2;", "n0", "title", "artist", "albumArt", "o0", "Lg3/d$d;", "G", "Le7/g;", "N", "()Lg3/d$d;", "configuration", "LS4/e;", "H", "LS4/e;", "currentNotificationId", "Landroid/support/v4/media/session/MediaSessionCompat;", "I", "Landroid/support/v4/media/session/MediaSessionCompat;", "mediaSession", "Lm3/e;", "J", "g0", "()Lm3/e;", "bus", "LG0/c;", "K", "k0", "()LG0/c;", "notificationManager", "Lx/a;", "L", "i0", "()Lx/a;", "distributionManager", "LF5/f;", "j0", "()LF5/f;", "localization", "LI2/f0;", "l0", "()LI2/f0;", "vm", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class YoutubeActivity extends BaseYoutubeActivity implements TelemetryTrackingAssistant {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Lazy5 configuration = LazyJVM.m27662b(new C4617a());

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public NotificationId currentNotificationId;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public MediaSessionCompat mediaSession;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Lazy5 notificationManager;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Lazy5 distributionManager;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$a */
    /* JADX INFO: compiled from: YoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lg3/d$d;", "a", "()Lg3/d$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4617a extends Lambda implements InterfaceC10177a<BaseYoutubeActivity.d> {

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$a$a */
        /* JADX INFO: compiled from: YoutubeActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ YoutubeActivity f16306e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(YoutubeActivity youtubeActivity) {
                super(0);
                this.f16306e = youtubeActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return this.f16306e.m17395j0().m3187a().m3185c();
            }
        }

        public C4617a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BaseYoutubeActivity.d invoke() {
            return new BaseYoutubeActivity.d(C7989e.f27419X0, new a(YoutubeActivity.this), true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$b */
    /* JADX INFO: compiled from: YoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4618b extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16307e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f16308i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ YoutubeActivity f16309j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Bitmap f16310k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f16311l;

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$b$a */
        /* JADX INFO: compiled from: YoutubeActivity.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f16312e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context) {
                super(2);
                this.f16312e = context;
            }

            /* JADX INFO: renamed from: a */
            public final void m17402a(PendingIntentPackager onClick, Context it) {
                Intrinsics3.m34267g(onClick, "$this$onClick");
                Intrinsics3.m34267g(it, "it");
                onClick.m7191h(new Intent(this.f16312e, (Class<?>) YoutubeActivity.class).setFlags(603979776));
                onClick.m7190g(PendingIntentExtensions.m39833a(134217728));
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                m17402a(pendingIntentPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$b$b */
        /* JADX INFO: compiled from: YoutubeActivity.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f16313e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ YoutubeActivity f16314i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10, YoutubeActivity youtubeActivity) {
                super(2);
                this.f16313e = i10;
                this.f16314i = youtubeActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m17403a(ActionButtonPackager button, Context it) {
                Intrinsics3.m34267g(button, "$this$button");
                Intrinsics3.m34267g(it, "it");
                button.m7183k(this.f16313e);
                button.getText().m29801g(C7996l.f28766FF);
                button.m7191h(new Intent("com.adguard.youtube.TOGGLE_PLAYBACK").setPackage(this.f16314i.getPackageName()));
                button.m7190g(PendingIntentExtensions.m39833a(BasicMeasure.EXACTLY));
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
                m17403a(actionButtonPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$b$c */
        /* JADX INFO: compiled from: YoutubeActivity.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ YoutubeActivity f16315e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(YoutubeActivity youtubeActivity) {
                super(2);
                this.f16315e = youtubeActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m17404a(ActionButtonPackager button, Context it) {
                Intrinsics3.m34267g(button, "$this$button");
                Intrinsics3.m34267g(it, "it");
                button.m7183k(C7989e.f27529t3);
                button.getText().m29801g(C7996l.f28809GF);
                button.m7191h(new Intent("com.adguard.youtube.STOP_PLAYBACK").setPackage(this.f16315e.getPackageName()));
                button.m7190g(PendingIntentExtensions.m39833a(BasicMeasure.EXACTLY));
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
                m17404a(actionButtonPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4618b(String str, String str2, YoutubeActivity youtubeActivity, Bitmap bitmap, int i10) {
            super(2);
            this.f16307e = str;
            this.f16308i = str2;
            this.f16309j = youtubeActivity;
            this.f16310k = bitmap;
            this.f16311l = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m17401a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
            Intrinsics3.m34267g(context, "context");
            notificationBuilderPackager.m6850w(C7989e.f27539v3);
            String str = this.f16307e;
            if (str != null) {
                notificationBuilderPackager.getTitle().m29802h(str);
            }
            String str2 = this.f16308i;
            if (str2 != null) {
                notificationBuilderPackager.getMessage().m29802h(str2);
            }
            NotificationCompat.MediaStyle mediaStyle = new NotificationCompat.MediaStyle();
            MediaSessionCompat mediaSessionCompat = this.f16309j.mediaSession;
            notificationBuilderPackager.m6851x(mediaStyle.setMediaSession(mediaSessionCompat != null ? mediaSessionCompat.m14663d() : null).setShowActionsInCompactView(0, 1));
            notificationBuilderPackager.m6848u(this.f16310k);
            notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new a(context));
            PendingIntentReceiver pendingIntentReceiver = PendingIntentReceiver.BroadcastReceiver;
            notificationBuilderPackager.m6832e(pendingIntentReceiver, new b(this.f16311l, this.f16309j));
            notificationBuilderPackager.m6832e(pendingIntentReceiver, new c(this.f16309j));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m17401a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$c */
    /* JADX INFO: compiled from: YoutubeActivity.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/activity/YoutubeActivity$c", "Landroid/support/v4/media/session/MediaSessionCompat$b;", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "h", "", "pos", "s", "(J)V", "", "action", "Landroid/os/Bundle;", "extras", "e", "(Ljava/lang/String;Landroid/os/Bundle;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4619c extends MediaSessionCompat.AbstractC2820b {
        public C4619c() {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC2820b
        /* JADX INFO: renamed from: e */
        public void mo14694e(String action, Bundle extras) {
            Intrinsics3.m34267g(action, "action");
            if (Intrinsics3.m34262b(action, "com.adguard.youtube.STOP_PLAYBACK")) {
                YoutubeActivity.this.finishAndRemoveTask();
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC2820b
        /* JADX INFO: renamed from: h */
        public void mo14697h() {
            YoutubeActivity.this.m28945c0();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC2820b
        /* JADX INFO: renamed from: i */
        public void mo14698i() {
            YoutubeActivity.this.m28945c0();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.AbstractC2820b
        /* JADX INFO: renamed from: s */
        public void mo14708s(long pos) {
            YoutubeActivity.this.m28943Y(pos / 1000.0f);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4620d extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16317e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4620d(String str) {
            super(0);
            this.f16317e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16317e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4621e extends Lambda implements InterfaceC10177a<NotificationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16318e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4621e(String str) {
            super(0);
            this.f16318e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [G0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final NotificationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(NotificationManager.class), this.f16318e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4622f extends Lambda implements InterfaceC10177a<DistributionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16319e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4622f(String str) {
            super(0);
            this.f16319e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x.a] */
        @Override // p488t7.InterfaceC10177a
        public final DistributionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DistributionManager.class), this.f16319e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4623g extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16320e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4623g(String str) {
            super(0);
            this.f16320e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f16320e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$h */
    /* JADX INFO: compiled from: ActivityExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/c", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4624h extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16321e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4624h(String str) {
            super(0);
            this.f16321e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16321e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$i */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/a", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4625i extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ComponentActivity f16322e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4625i(ComponentActivity componentActivity) {
            super(0);
            this.f16322e = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.f16322e.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.YoutubeActivity$j */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/b", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4626j extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16323e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentActivity f16324i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4626j(InterfaceC10177a interfaceC10177a, ComponentActivity componentActivity) {
            super(0);
            this.f16323e = interfaceC10177a;
            this.f16324i = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16323e;
            return (interfaceC10177a == null || (creationExtras = (CreationExtras) interfaceC10177a.invoke()) == null) ? this.f16324i.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    public YoutubeActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4620d(null));
        this.notificationManager = LazyJVM.m27662b(new C4621e(null));
        this.distributionManager = LazyJVM.m27662b(new C4622f(null));
        this.localization = LazyJVM.m27662b(new C4623g(null));
        this.vm = new ViewModelLazy(Reflection.m34216b(YoutubeViewModel.class), new C4625i(this), new C4624h(null), new C4626j(null, this));
    }

    /* JADX INFO: renamed from: g0 */
    private final Bus m17386g0() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: k0 */
    private final NotificationManager m17387k0() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    @Override // p341g3.BaseYoutubeActivity
    /* JADX INFO: renamed from: M */
    public void mo17388M() {
        NotificationId notificationId = this.currentNotificationId;
        if (notificationId != null) {
            m17387k0().m10791k(notificationId);
        }
        this.currentNotificationId = null;
    }

    @Override // p341g3.BaseYoutubeActivity
    /* JADX INFO: renamed from: N */
    public BaseYoutubeActivity.d getConfiguration() {
        return (BaseYoutubeActivity.d) this.configuration.getValue();
    }

    @Override // p341g3.BaseYoutubeActivity
    /* JADX INFO: renamed from: U */
    public void mo17390U() {
        if (!m17394i0().mo39729e()) {
            EventRefererPage eventRefererPage = getVideoId() != null ? EventRefererPage.YoutubePlayerScreen : EventRefererPage.YoutubePlayerFailedScreen;
            mo9432b(this, m17386g0(), eventRefererPage);
            if (getVideoId() != null) {
                mo9434i(m17396l0(), eventRefererPage);
            }
            super.mo17390U();
            return;
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("open disabled youtube player dialog", true);
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, this, MainActivity.class, bundle, null, null, 0, 56, null);
        finish();
    }

    @Override // p341g3.BaseYoutubeActivity
    /* JADX INFO: renamed from: a0 */
    public void mo17391a0() {
        super.mo17391a0();
        EventRefererPage eventRefererPage = EventRefererPage.YoutubePlayerFailedScreen;
        mo9432b(this, m17386g0(), eventRefererPage);
        mo9434i(m17396l0(), eventRefererPage);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b */
    public void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23793d(this, lifecycleOwner, bus, eventRefPage);
    }

    @Override // p341g3.BaseYoutubeActivity
    /* JADX INFO: renamed from: b0 */
    public void mo17392b0(String videoTitle, String channel, Bitmap thumbnail, boolean playing, float currentTime, float duration) {
        if (videoTitle == null || channel == null) {
            BaseYoutubeActivity.m28923O().warn("Some meta info is null, not showing notification");
            return;
        }
        m17399o0(videoTitle, channel, thumbnail, playing, currentTime, duration);
        NotificationId notificationIdM10818b = this.currentNotificationId;
        if (notificationIdM10818b != null) {
            NotificationManager2.a.m10819c(m17387k0(), ChannelInfo.Media, notificationIdM10818b, m17397m0(videoTitle, channel, thumbnail, playing), null, 8, null);
        } else {
            notificationIdM10818b = NotificationManager2.a.m10818b(m17387k0(), ChannelInfo.Media, m17397m0(videoTitle, channel, thumbnail, playing), null, 4, null);
        }
        this.currentNotificationId = notificationIdM10818b;
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.OtherActivityScreen;
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: i */
    public void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23791b(this, telemetryViewModel, eventRefPage);
    }

    /* JADX INFO: renamed from: i0 */
    public final DistributionManager m17394i0() {
        return (DistributionManager) this.distributionManager.getValue();
    }

    /* JADX INFO: renamed from: j0 */
    public final Localization m17395j0() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: l0 */
    public final YoutubeViewModel m17396l0() {
        return (YoutubeViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: m0 */
    public final Function2<NotificationBuilderPackager, Context, Unit> m17397m0(String videoTitle, String channel, Bitmap thumbnail, boolean playing) {
        return new C4618b(videoTitle, channel, this, thumbnail, playing ? C7989e.f27534u3 : C7989e.f27539v3);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m17398n0() {
        MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(this, "AdGuardYouTubePlayer");
        mediaSessionCompat.m14665g(true);
        mediaSessionCompat.m14666h(new C4619c());
        this.mediaSession = mediaSessionCompat;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m17399o0(String title, String artist, Bitmap albumArt, boolean playing, float currentTime, float duration) {
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat == null) {
            return;
        }
        MediaMetadataCompat.C2810b c2810bM14620b = new MediaMetadataCompat.C2810b().m14622d("android.media.metadata.TITLE", title).m14622d("android.media.metadata.ARTIST", artist).m14620b("android.media.metadata.ALBUM_ART", albumArt);
        float f10 = 1000;
        mediaSessionCompat.m14668j(c2810bM14620b.m14621c("android.media.metadata.DURATION", (long) (duration * f10)).m14619a());
        mediaSessionCompat.m14669k(new PlaybackStateCompat.C2830b().m14794d(playing ? 3 : 2, (long) (currentTime * f10), 1.0f).m14793c(775L).m14791a(new PlaybackStateCompat.CustomAction.C2828b("com.adguard.youtube.STOP_PLAYBACK", getString(C7996l.f28809GF), C7989e.f27529t3).m14788a()).m14792b());
    }

    @Override // p341g3.BaseYoutubeActivity, androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m17398n0();
    }

    @Override // p341g3.BaseYoutubeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat != null) {
            mediaSessionCompat.m14664f();
        }
        this.mediaSession = null;
    }
}
