package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$RestoreBackStackState implements androidx.fragment.app.FragmentManager$OpGenerator {
    private final String mName;
    final androidx.fragment.app.FragmentManager this$0;

    public FragmentManager$RestoreBackStackState(androidx.fragment.app.FragmentManager fragmentManager, String text) {
        this.this$0 = fragmentManager;
        this.mName = text;
    }

    public boolean generateOps(java.util.ArrayList arrayList, java.util.ArrayList arrayList2) {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        String text = this.mName;
        return fragmentManager.restoreBackStackState(arrayList, arrayList2, text);
    }
}
