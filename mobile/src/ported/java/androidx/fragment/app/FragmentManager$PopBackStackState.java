package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$PopBackStackState implements androidx.fragment.app.FragmentManager$OpGenerator {
    final int mFlags;
    final int mId;
    final String mName;
    final androidx.fragment.app.FragmentManager this$0;

    public FragmentManager$PopBackStackState(androidx.fragment.app.FragmentManager fragmentManager, String text, int value, int value2) {
        this.this$0 = fragmentManager;
        this.mName = text;
        this.mId = value;
        this.mFlags = value2;
    }

    public boolean generateOps(java.util.ArrayList arrayList, java.util.ArrayList arrayList2) {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        androidx.fragment.app.Fragment fragment = fragmentManager.mPrimaryNav;
        if (fragment == null) {
            androidx.fragment.app.FragmentManager fragmentManager2 = this.this$0;
            String text = this.mName;
            int value = this.mId;
            int value2 = this.mFlags;
            return fragmentManager2.popBackStackState(arrayList, arrayList2, text, value, value2);
        }
        int value3 = this.mId;
        if (value3 >= 0) {
            androidx.fragment.app.FragmentManager fragmentManager3 = this.this$0;
            String text2 = this.mName;
            int value4 = this.mId;
            int value5 = this.mFlags;
            return fragmentManager3.popBackStackState(arrayList, arrayList2, text2, value4, value5);
        }
        String text3 = this.mName;
        if (text3 != null) {
            androidx.fragment.app.FragmentManager fragmentManager4 = this.this$0;
            String text4 = this.mName;
            int value6 = this.mId;
            int value7 = this.mFlags;
            return fragmentManager4.popBackStackState(arrayList, arrayList2, text4, value6, value7);
        }
        androidx.fragment.app.FragmentManager fragmentManager5 = fragment.getChildFragmentManager();
        boolean flag = fragmentManager5.popBackStackImmediate();
        if (!flag) {
            androidx.fragment.app.FragmentManager fragmentManager6 = this.this$0;
            String text5 = this.mName;
            int value8 = this.mId;
            int value9 = this.mFlags;
            return fragmentManager6.popBackStackState(arrayList, arrayList2, text5, value8, value9);
        }
        return false;
    }
}
