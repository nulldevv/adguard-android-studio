package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat$a;
import android.support.v4.media.session.MediaControllerCompat$c;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/** MediaControllerCompat.java */
public class MediaControllerCompat$a$a extends MediaController.Callback {
    public final WeakReference a;

    public MediaControllerCompat$a$a(MediaControllerCompat$a mediaControllerCompat$a) {
        this.a = new WeakReference<MediaControllerCompat$a>(mediaControllerCompat$a);
    }

    public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null) {
            mediaControllerCompat$a.a(new MediaControllerCompat$c(playbackInfo.getPlaybackType(), AudioAttributesCompat.wrap((Object)playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
        }
    }

    public void onExtrasChanged(Bundle bundle) {
        MediaSessionCompat.b(bundle);
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null) {
            mediaControllerCompat$a.b(bundle);
        }
    }

    public void onMetadataChanged(MediaMetadata mediaMetadata) {
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null) {
            mediaControllerCompat$a.c(MediaMetadataCompat.b(mediaMetadata));
        }
    }

    public void onPlaybackStateChanged(PlaybackState playbackState) {
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null && mediaControllerCompat$a.b == null) {
            mediaControllerCompat$a.d(PlaybackStateCompat.a(playbackState));
        }
    }

    public void onQueueChanged(List list) {
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null) {
            mediaControllerCompat$a.e(MediaSessionCompat$QueueItem.b(list));
        }
    }

    public void onQueueTitleChanged(CharSequence charSequence) {
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null) {
            mediaControllerCompat$a.f(charSequence);
        }
    }

    public void onSessionDestroyed() {
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null) {
            mediaControllerCompat$a.g();
        }
    }

    public void onSessionEvent(String string, Bundle bundle) {
        MediaSessionCompat.b(bundle);
        MediaControllerCompat$a mediaControllerCompat$a = (MediaControllerCompat$a)this.a.get();
        if (mediaControllerCompat$a != null) {
            mediaControllerCompat$a.h(string, bundle);
        }
    }
}
