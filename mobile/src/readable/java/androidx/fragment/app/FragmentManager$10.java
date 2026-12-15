package androidx.fragment.app;

import androidx.activity.result.ActivityResultCallback;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import io.sentry.android.core.w0;
import java.util.ArrayList;
import java.util.Map;

/** FragmentManager.java */
class FragmentManager$10 implements ActivityResultCallback {
    final FragmentManager this$0;

    public FragmentManager$10(FragmentManager this$0) {
        this.this$0 = this$0;
    }

    public void onActivityResult(Object value) {
        this.onActivityResult((Map)value);
    }

    public void onActivityResult(Map map) {
        String[] strings = (String[])map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] indices = new int[arrayList.size()];

        for (int index = 0; index < arrayList.size(); index++) {
            byte octet;
            if ((Boolean)arrayList.get(index)) {
                octet = 0;
            } else {
                octet = -1;
            }

            indices[index] = octet;
        }

        FragmentManager$LaunchedFragmentInfo launchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo)this.this$0.mLaunchedFragments.pollFirst();
        if (launchedFragmentInfo == null) {
            StringBuilder builder = new StringBuilder();
            builder.append("No permissions were requested for ");
            builder.append(this);
            w0.f("FragmentManager", builder.toString());
        } else {
            String text = launchedFragmentInfo.mWho;
            int number = launchedFragmentInfo.mRequestCode;
            Fragment fragment = FragmentManager.access$200(this.this$0).findFragmentByWho(text);
            if (fragment == null) {
                StringBuilder builder2 = new StringBuilder();
                builder2.append("Permission request result delivered for unknown Fragment ");
                builder2.append(text);
                w0.f("FragmentManager", builder2.toString());
            } else {
                fragment.onRequestPermissionsResult(number, strings, indices);
            }
        }
    }
}
