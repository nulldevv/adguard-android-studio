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
    public final InterfaceC2103b f7261a;

    /* JADX INFO: renamed from: b */
    public final MediaSessionCompat.Token f7262b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap<AbstractC2102a, Boolean> f7263c = new ConcurrentHashMap<>();

    @RequiresApi(21)
    public static class MediaControllerImplApi21 implements InterfaceC2103b {

        /* JADX INFO: renamed from: a */
        public final MediaController f7264a;

        /* JADX INFO: renamed from: b */
        public final Object f7265b = new Object();

        /* JADX INFO: renamed from: c */
        @GuardedBy("mLock")
        public final List<AbstractC2102a> f7266c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public HashMap<AbstractC2102a, BinderC2101a> f7267d = new HashMap<>();

        /* JADX INFO: renamed from: e */
        public final MediaSessionCompat.Token f7268e;

        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* JADX INFO: renamed from: e */
            public WeakReference<MediaControllerImplApi21> f7269e;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f7269e = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i9, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f7269e.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f7265b) {
                    mediaControllerImplApi21.f7268e.m9092f(IMediaSession.a.m9149n0(BundleCompat.getBinder(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.f7268e.m9093g(ParcelUtils.getVersionedParcelable(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.m9054b();
                }
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
        public static class BinderC2101a extends AbstractC2102a.b {
            public BinderC2101a(AbstractC2102a abstractC2102a) {
                super(abstractC2102a);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2102a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: K */
            public void mo9057K(CharSequence charSequence) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2102a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: N */
            public void mo9058N() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2102a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: P */
            public void mo9059P(MediaMetadataCompat mediaMetadataCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2102a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: m0 */
            public void mo9060m0(ParcelableVolumeInfo parcelableVolumeInfo) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2102a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: s */
            public void mo9061s(Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC2102a.b, android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: t */
            public void mo9062t(List<MediaSessionCompat.QueueItem> list) {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.f7268e = token;
            this.f7264a = new MediaController(context, (MediaSession.Token) token.m9091e());
            if (token.m9090c() == null) {
                m9055c();
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.InterfaceC2103b
        /* JADX INFO: renamed from: a */
        public boolean mo9053a(KeyEvent keyEvent) {
            return this.f7264a.dispatchMediaButtonEvent(keyEvent);
        }

        @GuardedBy("mLock")
        /* JADX INFO: renamed from: b */
        public void m9054b() {
            if (this.f7268e.m9090c() == null) {
                return;
            }
            for (AbstractC2102a abstractC2102a : this.f7266c) {
                BinderC2101a binderC2101a = new BinderC2101a(abstractC2102a);
                this.f7267d.put(abstractC2102a, binderC2101a);
                abstractC2102a.f7271b = binderC2101a;
                try {
                    this.f7268e.m9090c().mo9126c(binderC2101a);
                    abstractC2102a.m9071i(13, null, null);
                } catch (RemoteException e9) {
                    SentryLogcatAdapter.m16947e("MediaControllerCompat", "Dead object in registerCallback.", e9);
                }
            }
            this.f7266c.clear();
        }

        /* JADX INFO: renamed from: c */
        public final void m9055c() {
            m9056d("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        /* JADX INFO: renamed from: d */
        public void m9056d(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.f7264a.sendCommand(str, bundle, resultReceiver);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$b */
    public interface InterfaceC2103b {
        /* JADX INFO: renamed from: a */
        boolean mo9053a(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$c */
    public static final class C2104c {

        /* JADX INFO: renamed from: a */
        public final int f7274a;

        /* JADX INFO: renamed from: b */
        public final AudioAttributesCompat f7275b;

        /* JADX INFO: renamed from: c */
        public final int f7276c;

        /* JADX INFO: renamed from: d */
        public final int f7277d;

        /* JADX INFO: renamed from: e */
        public final int f7278e;

        public C2104c(int i9, int i10, int i11, int i12, int i13) {
            this(i9, new AudioAttributesCompat.Builder().setLegacyStreamType(i10).build(), i11, i12, i13);
        }

        public C2104c(int i9, @NonNull AudioAttributesCompat audioAttributesCompat, int i10, int i11, int i12) {
            this.f7274a = i9;
            this.f7275b = audioAttributesCompat;
            this.f7276c = i10;
            this.f7277d = i11;
            this.f7278e = i12;
        }
    }

    public MediaControllerCompat(Context context, @NonNull MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.f7262b = token;
        this.f7261a = new MediaControllerImplApi21(context, token);
    }

    /* JADX INFO: renamed from: a */
    public boolean m9052a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f7261a.mo9053a(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a */
    public static abstract class AbstractC2102a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a */
        public final MediaController.Callback f7270a = new a(this);

        /* JADX INFO: renamed from: b */
        public IMediaControllerCallback f7271b;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a */
        @RequiresApi(21)
        public static class a extends MediaController.Callback {

            /* JADX INFO: renamed from: a */
            public final WeakReference<AbstractC2102a> f7272a;

            public a(AbstractC2102a abstractC2102a) {
                this.f7272a = new WeakReference<>(abstractC2102a);
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9063a(new C2104c(playbackInfo.getPlaybackType(), AudioAttributesCompat.wrap(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.m9079a(bundle);
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9064b(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9065c(MediaMetadataCompat.m9047a(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a == null || abstractC2102a.f7271b != null) {
                    return;
                }
                abstractC2102a.m9066d(PlaybackStateCompat.m9098a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List<MediaSession.QueueItem> list) {
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9067e(MediaSessionCompat.QueueItem.m9083b(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9068f(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9069g();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.m9079a(bundle);
                AbstractC2102a abstractC2102a = this.f7272a.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9070h(str, bundle);
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            m9071i(8, null, null);
        }

        /* JADX INFO: renamed from: g */
        public void m9069g() {
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$b */
        public static class b extends IMediaControllerCallback.a {

            /* JADX INFO: renamed from: c */
            public final WeakReference<AbstractC2102a> f7273c;

            public b(AbstractC2102a abstractC2102a) {
                this.f7273c = new WeakReference<>(abstractC2102a);
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: F */
            public void mo9072F(boolean z9) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(11, Boolean.valueOf(z9), null);
                }
            }

            /* JADX INFO: renamed from: K */
            public void mo9057K(CharSequence charSequence) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(6, charSequence, null);
                }
            }

            /* JADX INFO: renamed from: N */
            public void mo9058N() {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(8, null, null);
                }
            }

            /* JADX INFO: renamed from: P */
            public void mo9059P(MediaMetadataCompat mediaMetadataCompat) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(3, mediaMetadataCompat, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: R */
            public void mo9074R(int i9) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(9, Integer.valueOf(i9), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: X */
            public void mo9075X(int i9) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(12, Integer.valueOf(i9), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: j0 */
            public void mo9076j0(PlaybackStateCompat playbackStateCompat) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(2, playbackStateCompat, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: k0 */
            public void mo9077k0(String str, Bundle bundle) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(1, str, bundle);
                }
            }

            /* JADX INFO: renamed from: m0 */
            public void mo9060m0(ParcelableVolumeInfo parcelableVolumeInfo) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(4, parcelableVolumeInfo != null ? new C2104c(parcelableVolumeInfo.f7288e, parcelableVolumeInfo.f7289i, parcelableVolumeInfo.f7290j, parcelableVolumeInfo.f7291k, parcelableVolumeInfo.f7292l) : null, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: r */
            public void mo9078r() {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(13, null, null);
                }
            }

            /* JADX INFO: renamed from: s */
            public void mo9061s(Bundle bundle) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(7, bundle, null);
                }
            }

            /* JADX INFO: renamed from: t */
            public void mo9062t(List<MediaSessionCompat.QueueItem> list) {
                AbstractC2102a abstractC2102a = this.f7273c.get();
                if (abstractC2102a != null) {
                    abstractC2102a.m9071i(5, list, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            /* JADX INFO: renamed from: I */
            public void mo9073I(boolean z9) {
            }
        }

        /* JADX INFO: renamed from: a */
        public void m9063a(C2104c c2104c) {
        }

        /* JADX INFO: renamed from: b */
        public void m9064b(Bundle bundle) {
        }

        /* JADX INFO: renamed from: c */
        public void m9065c(MediaMetadataCompat mediaMetadataCompat) {
        }

        /* JADX INFO: renamed from: d */
        public void m9066d(PlaybackStateCompat playbackStateCompat) {
        }

        /* JADX INFO: renamed from: e */
        public void m9067e(List<MediaSessionCompat.QueueItem> list) {
        }

        /* JADX INFO: renamed from: f */
        public void m9068f(CharSequence charSequence) {
        }

        /* JADX INFO: renamed from: h */
        public void m9070h(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: i */
        public void m9071i(int i9, Object obj, Bundle bundle) {
        }
    }
}
