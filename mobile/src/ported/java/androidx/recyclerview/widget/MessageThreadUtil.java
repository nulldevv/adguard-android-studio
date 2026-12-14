package androidx.recyclerview.widget;

/** MessageThreadUtil.java */
class MessageThreadUtil implements androidx.recyclerview.widget.ThreadUtil {
    public MessageThreadUtil() {}

    public androidx.recyclerview.widget.ThreadUtil$BackgroundCallback getBackgroundProxy(androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback) {
        androidx.recyclerview.widget.MessageThreadUtil$2 item = new androidx.recyclerview.widget.MessageThreadUtil$2(this, backgroundCallback);
        return item;
    }

    public androidx.recyclerview.widget.ThreadUtil$MainThreadCallback getMainThreadProxy(androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mainThreadCallback) {
        androidx.recyclerview.widget.MessageThreadUtil$1 item = new androidx.recyclerview.widget.MessageThreadUtil$1(this, mainThreadCallback);
        return item;
    }
}
