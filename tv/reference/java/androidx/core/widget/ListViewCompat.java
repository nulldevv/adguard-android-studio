package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class ListViewCompat {
    private ListViewCompat() {
    }

    @Deprecated
    public static boolean canScrollList(@NonNull ListView listView, int i9) {
        return listView.canScrollList(i9);
    }

    @Deprecated
    public static void scrollListBy(@NonNull ListView listView, int i9) {
        listView.scrollListBy(i9);
    }
}
