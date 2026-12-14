package androidx.window.layout;

/** WindowInfoTracker.kt */
final class EmptyDecorator implements androidx.window.layout.WindowInfoTrackerDecorator {
    public static final androidx.window.layout.EmptyDecorator INSTANCE;

    static {
        androidx.window.layout.EmptyDecorator emptyDecorator = new androidx.window.layout.EmptyDecorator();
        INSTANCE = emptyDecorator;
    }

    private EmptyDecorator() {}

    public androidx.window.layout.WindowInfoTracker decorate(androidx.window.layout.WindowInfoTracker tracker) {
        kotlin.jvm.internal.p.f((Object) tracker, "tracker");
        return tracker;
    }
}
