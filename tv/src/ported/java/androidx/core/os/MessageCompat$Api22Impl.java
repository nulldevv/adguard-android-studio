package androidx.core.os;

/** MessageCompat.java */
class MessageCompat$Api22Impl {
    private MessageCompat$Api22Impl() {}

    public static boolean isAsynchronous(android.os.Message message) {
        return message.isAsynchronous();
    }

    public static void setAsynchronous(android.os.Message message, boolean flag) {
        message.setAsynchronous(flag);
    }
}
