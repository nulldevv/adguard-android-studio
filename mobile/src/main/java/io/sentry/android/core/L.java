package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import java.io.InputStream;

/** R8$$SyntheticClass */
public final class L {
    private L() {}

    public static InputStream a(ApplicationExitInfo applicationExitInfo) throws java.io.IOException {
        return applicationExitInfo.getTraceInputStream();
    }
}
