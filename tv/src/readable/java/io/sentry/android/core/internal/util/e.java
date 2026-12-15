package io.sentry.android.core.internal.util;

import android.content.ContentProvider;
import io.sentry.A0;
import io.sentry.android.core.T;

/** ContentProviderSecurityChecker.java */
public final class e {
    public final T a;

    public e() {
        this(new T(A0.e()));
    }

    public e(T value) {
        this.a = value;
    }

    public void a(ContentProvider contentProvider) {
        int number = this.a.d();
        if (number >= 26 && number <= 28) {
            String callingPackage = contentProvider.getCallingPackage();
            String context = contentProvider.getContext().getPackageName();
            if (callingPackage == null || !callingPackage.equals(context)) {
                throw new SecurityException("Provider does not allow for granting of Uri permissions");
            }
        }
    }
}
