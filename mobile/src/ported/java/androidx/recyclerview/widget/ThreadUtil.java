package androidx.recyclerview.widget;

/** ThreadUtil.java */
interface ThreadUtil {
    androidx.recyclerview.widget.ThreadUtil$BackgroundCallback getBackgroundProxy(androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback);

    androidx.recyclerview.widget.ThreadUtil$MainThreadCallback getMainThreadProxy(androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mainThreadCallback);
}
