package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.transition.R.id;
import java.util.ArrayList;

class GhostViewHolder extends FrameLayout {
    private boolean mAttached;
    private ViewGroup mParent;

    public GhostViewHolder(ViewGroup mParent) {
        super(mParent.getContext());
        this.setClipChildren(false);
        this.mParent = mParent;
        mParent.setTag(id.ghost_view_holder, this);
        ViewGroupUtils.getOverlay(this.mParent).add(this);
        this.mAttached = true;
    }

    public static GhostViewHolder getHolder(ViewGroup viewGroup) {
        return (GhostViewHolder)viewGroup.getTag(id.ghost_view_holder);
    }

    private int getInsertIndex(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int childCount = this.getChildCount() - 1;

        int number;
        for (number = 0; number <= childCount; arrayList2.clear()) {
            int number2 = (number + childCount) / 2;
            getParents(((GhostViewPort)this.getChildAt(number2)).mView, arrayList2);
            if (isOnTop(arrayList, arrayList2)) {
                number = number2 + 1;
            } else {
                childCount = number2 - 1;
            }
        }

        return number;
    }

    private static void getParents(View view, ArrayList arrayList) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            getParents((View)parent, arrayList);
        }

        arrayList.add(view);
    }

    private static boolean isOnTop(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup)view.getParent();
        int childCount = viewGroup.getChildCount();
        float amount = view.getZ();
        float amount2 = view2.getZ();
        boolean flag = false;
        boolean flag2 = false;
        if (amount != amount2) {
            flag = flag2;
            if (view.getZ() > view2.getZ()) {
                flag = true;
            }

            return flag;
        } else {
            int number = 0;

            while (true) {
                if (number < childCount) {
                    View childAt = viewGroup.getChildAt(ViewGroupUtils.getChildDrawingOrder(viewGroup, number));
                    if (childAt == view) {
                        break;
                    }

                    if (childAt != view2) {
                        number++;
                        continue;
                    }
                }

                flag = true;
                break;
            }

            return flag;
        }
    }

    private static boolean isOnTop(ArrayList arrayList, ArrayList arrayList2) {
        boolean flag = arrayList.isEmpty();
        boolean flag2 = true;
        boolean flag3 = flag2;
        if (!flag) {
            flag3 = flag2;
            if (!arrayList2.isEmpty()) {
                if (arrayList.get(0) != arrayList2.get(0)) {
                    flag3 = flag2;
                } else {
                    int number = Math.min(arrayList.size(), arrayList2.size());

                    for (int index = 1; index < number; index++) {
                        View view = (View)arrayList.get(index);
                        View view2 = (View)arrayList2.get(index);
                        if (view != view2) {
                            return isOnTop(view, view2);
                        }
                    }

                    if (arrayList2.size() == number) {
                        flag3 = flag2;
                    } else {
                        flag3 = false;
                    }
                }
            }
        }

        return flag3;
    }

    public void addGhostView(GhostViewPort ghostViewPort) {
        ArrayList arrayList = new ArrayList();
        getParents(ghostViewPort.mView, arrayList);
        int insertIndex = this.getInsertIndex(arrayList);
        if (insertIndex >= 0 && insertIndex < this.getChildCount()) {
            this.addView(ghostViewPort, insertIndex);
        } else {
            this.addView(ghostViewPort);
        }
    }

    public void onViewAdded(View view) {
        if (this.mAttached) {
            super.onViewAdded(view);
        } else {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (this.getChildCount() == 1 && this.getChildAt(0) == view || this.getChildCount() == 0) {
            this.mParent.setTag(id.ghost_view_holder, null);
            ViewGroupUtils.getOverlay(this.mParent).remove(this);
            this.mAttached = false;
        }
    }

    public void popToOverlayTop() {
        if (this.mAttached) {
            ViewGroupUtils.getOverlay(this.mParent).remove(this);
            ViewGroupUtils.getOverlay(this.mParent).add(this);
        } else {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
    }
}
