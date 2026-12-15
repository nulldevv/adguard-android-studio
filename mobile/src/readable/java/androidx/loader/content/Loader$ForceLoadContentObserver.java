package androidx.loader.content;

import android.database.ContentObserver;
import android.os.Handler;

/** Loader.java */
public final class Loader$ForceLoadContentObserver extends ContentObserver {
    final Loader this$0;

    public Loader$ForceLoadContentObserver(Loader this$0) {
        super(new Handler());
        this.this$0 = this$0;
    }

    public boolean deliverSelfNotifications() {
        return true;
    }

    public void onChange(boolean flag) {
        this.this$0.onContentChanged();
    }
}
