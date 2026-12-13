package android.support.v4.media.session;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.view.KeyEvent;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.BundleCompat;
import androidx.media.AudioAttributesCompat;
import androidx.versionedparcelable.ParcelUtils;
import io.sentry.android.core.SentryLogcatAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2814b f13099a;

    /* JADX INFO: renamed from: b */
    public final MediaSessionCompat.Token f13100b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap<AbstractC2813a, Boolean> f13101c = new ConcurrentHashMap<>();

    @RequiresApi(21)
    public static class MediaControllerImplApi21 implements InterfaceC2814b {

        /* JADX INFO: renamed from: a */
        public final MediaController f13102a;

        /* JADX INFO: renamed from: b */
        public final Object f13103b = new Object();

        /* JADX INFO: renamed from: c */
        @GuardedBy("mLock")
        public final List<AbstractC2813a> f13104c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public HashMap<AbstractC2813a, BinderC2812a> f13105d = new HashMap<>();

        /* JADX INFO: renamed from: e */
        public final MediaSessionCompat.Token f13106e;

        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* JADX INFO: renamed from: e */
            public WeakReference<MediaControllerImplApi21> f13107e;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f13107e = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i10, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f13107e.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f13103b) {
                    mediaControllerImplApi21.f13106e.m14682g(IMediaSession.a.m14798n0(BundleCompat.getBinder(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.f13106e.m14683h(ParcelUtils.getVersionedParcelable(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.m14633b();
                }
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
        public static class BinderC2812a extends AbstractC2813a.b {
            public BinderC2812a(AbstractC2813a abstractC2813a) {
                super(abstractC2813a);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2813a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: M */
            public void mo14636M(CharSequence charSequence) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2813a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: P */
            public void mo14637P() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2813a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: R */
            public void mo14638R(MediaMetadataCompat mediaMetadataCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2813a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: m0 */
            public void mo14639m0(ParcelableVolumeInfo parcelableVolumeInfo) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2813a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: u */
            public void mo14640u(Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2813a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: v */
            public void mo14641v(List<MediaSessionCompat.QueueItem> list) {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.f13106e = token;
            this.f13102a = new MediaController(context, (MediaSession.Token) token.m14681f());
            if (token.m14679d() == null) {
                m14634c();
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.InterfaceC2814b
        /* JADX INFO: renamed from: a */
        public boolean mo14632a(KeyEvent keyEvent) {
            return this.f13102a.dispatchMediaButtonEvent(keyEvent);
        }

        @GuardedBy("mLock")
        /* JADX INFO: renamed from: b */
        public void m14633b() {
            if (this.f13106e.m14679d() == null) {
                return;
            }
            for (AbstractC2813a abstractC2813a : this.f13104c) {
                BinderC2812a binderC2812a = new BinderC2812a(abstractC2813a);
                this.f13105d.put(abstractC2813a, binderC2812a);
                abstractC2813a.f13109b = binderC2812a;
                try {
                    this.f13106e.m14679d().mo14754e(binderC2812a);
                    abstractC2813a.m14650i(13, null, null);
                } catch (RemoteException e10) {
                    SentryLogcatAdapter.m31126e("MediaControllerCompat", "Dead object in registerCallback.", e10);
                }
            }
            this.f13104c.clear();
        }

        /* JADX INFO: renamed from: c */
        public final void m14634c() {
            m14635d("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        /* JADX INFO: renamed from: d */
        public void m14635d(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.f13102a.sendCommand(str, bundle, resultReceiver);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$b */
    public interface InterfaceC2814b {
        /* JADX INFO: renamed from: a */
        boolean mo14632a(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$c */
    public static final class C2815c {

        /* JADX INFO: renamed from: a */
        public final int f13112a;

        /* JADX INFO: renamed from: b */
        public final AudioAttributesCompat f13113b;

        /* JADX INFO: renamed from: c */
        public final int f13114c;

        /* JADX INFO: renamed from: d */
        public final int f13115d;

        /* JADX INFO: renamed from: e */
        public final int f13116e;

        public C2815c(int i10, int i11, int i12, int i13, int i14) {
            this(i10, new AudioAttributesCompat.Builder().setLegacyStreamType(i11).build(), i12, i13, i14);
        }

        public C2815c(int i10, @NonNull AudioAttributesCompat audioAttributesCompat, int i11, int i12, int i13) {
            this.f13112a = i10;
            this.f13113b = audioAttributesCompat;
            this.f13114c = i11;
            this.f13115d = i12;
            this.f13116e = i13;
        }
    }

    public MediaControllerCompat(Context context, @NonNull MediaSessionCompat mediaSessionCompat) {
        if (mediaSessionCompat == null) {
            throw new IllegalArgumentException("session must not be null");
        }
        MediaSessionCompat.Token tokenM14663d = mediaSessionCompat.m14663d();
        this.f13100b = tokenM14663d;
        this.f13099a = new MediaControllerImplApi21(context, tokenM14663d);
    }

    /* JADX INFO: renamed from: a */
    public boolean m14631a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f13099a.mo14632a(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    public MediaControllerCompat(Context context, @NonNull MediaSessionCompat.Token token) {
        if (token != null) {
            this.f13100b = token;
            this.f13099a = new MediaControllerImplApi21(context, token);
            return;
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a */
    public static abstract class AbstractC2813a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a */
        public final MediaController.Callback f13108a = new a(this);

        /* JADX INFO: renamed from: b */
        public IMediaControllerCallback f13109b;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a */
        @RequiresApi(21)
        public static class a extends MediaController.Callback {

            /* JADX INFO: renamed from: a */
            public final WeakReference<AbstractC2813a> f13110a;

            public a(AbstractC2813a abstractC2813a) {
                this.f13110a = new WeakReference<>(abstractC2813a);
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14642a(new C2815c(playbackInfo.getPlaybackType(), AudioAttributesCompat.wrap(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.m14658b(bundle);
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14643b(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14644c(MediaMetadataCompat.m14613b(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a == null || abstractC2813a.f13109b != null) {
                    return;
                }
                abstractC2813a.m14645d(PlaybackStateCompat.m14776a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List<MediaSession.QueueItem> list) {
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14646e(MediaSessionCompat.QueueItem.m14671b(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14647f(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14648g();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.m14658b(bundle);
                AbstractC2813a abstractC2813a = this.f13110a.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14649h(str, bundle);
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            m14650i(8, null, null);
        }

        /* JADX INFO: renamed from: g */
        public void m14648g() {
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$b */
        public static class b extends IMediaControllerCallback.a {

            /* JADX INFO: renamed from: c */
            public final WeakReference<AbstractC2813a> f13111c;

            public b(AbstractC2813a abstractC2813a) {
                this.f13111c = new WeakReference<>(abstractC2813a);
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: H */
            public void mo14651H(boolean z9) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(11, Boolean.valueOf(z9), null);
                }
            }

            /* JADX INFO: renamed from: M */
            public void mo14636M(CharSequence charSequence) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(6, charSequence, null);
                }
            }

            /* JADX INFO: renamed from: P */
            public void mo14637P() {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(8, null, null);
                }
            }

            /* JADX INFO: renamed from: R */
            public void mo14638R(MediaMetadataCompat mediaMetadataCompat) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(3, mediaMetadataCompat, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: T */
            public void mo14653T(int i10) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(9, Integer.valueOf(i10), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: Y */
            public void mo14654Y(int i10) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(12, Integer.valueOf(i10), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: j0 */
            public void mo14655j0(PlaybackStateCompat playbackStateCompat) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(2, playbackStateCompat, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: k0 */
            public void mo14656k0(String str, Bundle bundle) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(1, str, bundle);
                }
            }

            /* JADX INFO: renamed from: m0 */
            public void mo14639m0(ParcelableVolumeInfo parcelableVolumeInfo) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(4, parcelableVolumeInfo != null ? new C2815c(parcelableVolumeInfo.f13153e, parcelableVolumeInfo.f13154i, parcelableVolumeInfo.f13155j, parcelableVolumeInfo.f13156k, parcelableVolumeInfo.f13157l) : null, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: t */
            public void mo14657t() {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(13, null, null);
                }
            }

            /* JADX INFO: renamed from: u */
            public void mo14640u(Bundle bundle) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(7, bundle, null);
                }
            }

            /* JADX INFO: renamed from: v */
            public void mo14641v(List<MediaSessionCompat.QueueItem> list) {
                AbstractC2813a abstractC2813a = this.f13111c.get();
                if (abstractC2813a != null) {
                    abstractC2813a.m14650i(5, list, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: K */
            public void mo14652K(boolean z9) {
            }
        }

        /* JADX INFO: renamed from: a */
        public void m14642a(C2815c c2815c) {
        }

        /* JADX INFO: renamed from: b */
        public void m14643b(Bundle bundle) {
        }

        /* JADX INFO: renamed from: c */
        public void m14644c(MediaMetadataCompat mediaMetadataCompat) {
        }

        /* JADX INFO: renamed from: d */
        public void m14645d(PlaybackStateCompat playbackStateCompat) {
        }

        /* JADX INFO: renamed from: e */
        public void m14646e(List<MediaSessionCompat.QueueItem> list) {
        }

        /* JADX INFO: renamed from: f */
        public void m14647f(CharSequence charSequence) {
        }

        /* JADX INFO: renamed from: h */
        public void m14649h(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: i */
        public void m14650i(int i10, Object obj, Bundle bundle) {
        }
    }
}
