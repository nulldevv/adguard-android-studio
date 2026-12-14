package io.sentry.android.replay;

/** Windows.kt */
public final class y {
    private y() {}

    public static final android.view.Window a(android.view.View rootView) {
        kotlin.jvm.internal.p.g((Object) rootView, "<this>");
        io.sentry.android.replay.x item = io.sentry.android.replay.x.a;
        android.view.View view = rootView.getRootView();
        kotlin.jvm.internal.p.f((Object) view, "rootView");
        return item.d(view);
    }
}
