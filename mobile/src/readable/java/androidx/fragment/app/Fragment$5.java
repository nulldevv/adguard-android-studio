package androidx.fragment.app;

import android.view.View;

/** Fragment.java */
class Fragment$5 extends FragmentContainer {
    final Fragment this$0;

    public Fragment$5(Fragment this$0) {
        this.this$0 = this$0;
    }

    public View onFindViewById(int number) {
        View view = this.this$0.mView;
        if (view != null) {
            return view.findViewById(number);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Fragment ");
            builder.append(this.this$0);
            builder.append(" does not have a view");
            throw new IllegalStateException(builder.toString());
        }
    }

    public boolean onHasView() {
        boolean flag = this.this$0.mView != null;

        return flag;
    }
}
