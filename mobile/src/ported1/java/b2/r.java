package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class r {
    public final android.widget.ProgressBar a;
    public final android.widget.Button b;
    public final androidx.recyclerview.widget.RecyclerView c;

    public r(android.widget.ProgressBar progressBar, android.widget.Button importButton, androidx.recyclerview.widget.RecyclerView recyclerView) {
        kotlin.jvm.internal.p.g((Object) progressBar, "progressBar");
        kotlin.jvm.internal.p.g((Object) importButton, "importButton");
        kotlin.jvm.internal.p.g((Object) recyclerView, "recyclerView");
        this.a = progressBar;
        this.b = importButton;
        this.c = recyclerView;
    }

    public final void a(boolean flag, boolean flag2) {
        android.widget.ProgressBar progressBar = this.a;
        if (!flag) {
            ((android.view.View) progressBar).setVisibility(8);
            android.widget.Button button = this.b;
            if (flag) {
                ((android.view.View) button).setEnabled(false);
                return;
            }
            if (!flag2) {
                ((android.view.View) button).setEnabled(false);
                return;
            }
            ((android.view.View) button).setEnabled(true);
            return;
        }
        ((android.view.View) progressBar).setVisibility(0);
        android.widget.Button button2 = this.b;
        if (flag) {
            ((android.view.View) button2).setEnabled(false);
            return;
        }
        if (!flag2) {
            ((android.view.View) button2).setEnabled(false);
            return;
        }
        ((android.view.View) button2).setEnabled(true);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.r;
            if (flag) {
                b2.r item = (b2.r) object;
                android.widget.ProgressBar progressBar = this.a;
                android.widget.ProgressBar progressBar2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) progressBar, (Object) progressBar2);
                if (flag2) {
                    android.widget.Button button = this.b;
                    android.widget.Button button2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) button, (Object) button2);
                    if (flag3) {
                        androidx.recyclerview.widget.RecyclerView recyclerView = this.c;
                        androidx.recyclerview.widget.RecyclerView recyclerView2 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) recyclerView, (Object) recyclerView2);
                        if (flag4) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.widget.ProgressBar progressBar = this.a;
        int value = progressBar.hashCode();
        int value2 = (value * 31);
        android.widget.Button button = this.b;
        int value3 = button.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        androidx.recyclerview.widget.RecyclerView recyclerView = this.c;
        int value6 = recyclerView.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        android.widget.ProgressBar progressBar = this.a;
        android.widget.Button button = this.b;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImpexButtonViews(progressBar=");
        stringBuilder.append((Object) progressBar);
        stringBuilder.append(", importButton=");
        stringBuilder.append((Object) button);
        stringBuilder.append(", recyclerView=");
        stringBuilder.append((Object) recyclerView);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
