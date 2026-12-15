package o2;

import C3.a;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.p;

/** SettingHost.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class z0$b {
    private z0$b() {}

    public static Activity a(z0 value) {
        Fragment fragment = value.c();
        boolean flag = fragment.isAdded();
        FragmentActivity activity = null;
        if (!flag) {
            fragment = null;
        }

        if (fragment != null) {
            activity = fragment.getActivity();
        }

        return activity;
    }

    public static View b(z0 value) {
        Fragment fragment = value.c();
        boolean flag = fragment.isAdded();
        View view = null;
        if (!flag) {
            fragment = null;
        }

        if (fragment != null) {
            view = fragment.getView();
        }

        return view;
    }

    public static void c(z0 value, w0 request) {
        p.g(request, "request");
        if (value.i() == null) {
            a value2 = o2.z0$a.a();
            String text = request.getClass().getSimpleName();
            StringBuilder builder = new StringBuilder();
            builder.append("Cannot present ");
            builder.append(text);
            builder.append(": the user has left the screen");
            value2.warn(builder.toString());
        } else {
            request.a(value);
        }
    }
}
