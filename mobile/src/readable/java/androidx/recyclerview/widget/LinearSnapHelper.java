package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$LayoutManager;
import androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider;

public class LinearSnapHelper extends SnapHelper {
    private static final float INVALID_DISTANCE = 1.0F;
    private OrientationHelper mHorizontalHelper;
    private OrientationHelper mVerticalHelper;

    private float computeDistancePerChild(RecyclerView$LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            return 1.0F;
        } else {
            View view = null;
            int number = 0;
            int number2 = Integer.MIN_VALUE;
            int number3 = Integer.MAX_VALUE;
            View view2 = null;

            while (number < childCount) {
                View childAt = layoutManager.getChildAt(number);
                int position = layoutManager.getPosition(childAt);
                int number4;
                View view3;
                if (position == -1) {
                    view3 = view;
                    number4 = number2;
                } else {
                    int number5 = number3;
                    if (position < number3) {
                        view = childAt;
                        number5 = position;
                    }

                    view3 = view;
                    number3 = number5;
                    number4 = number2;
                    if (position > number2) {
                        view2 = childAt;
                        number4 = position;
                        number3 = number5;
                        view3 = view;
                    }
                }

                number++;
                view = view3;
                number2 = number4;
            }

            if (view != null && view2 != null) {
                int number6 = Math.min(orientationHelper.getDecoratedStart(view), orientationHelper.getDecoratedStart(view2));
                number6 = Math.max(orientationHelper.getDecoratedEnd(view), orientationHelper.getDecoratedEnd(view2)) - number6;
                return number6 == 0 ? 1.0F : number6 * 1.0F / (number2 - number3 + 1);
            } else {
                return 1.0F;
            }
        }
    }

    private int distanceToCenter(RecyclerView$LayoutManager layoutManager, View view, OrientationHelper orientationHelper) {
        return orientationHelper.getDecoratedStart(view) + orientationHelper.getDecoratedMeasurement(view) / 2 - (orientationHelper.getStartAfterPadding() + orientationHelper.getTotalSpace() / 2);
    }

    private int estimateNextPositionDiffForFling(RecyclerView$LayoutManager layoutManager, OrientationHelper orientationHelper, int number, int number2) {
        int[] indices = this.calculateScrollDistance(number, number2);
        float amount = this.computeDistancePerChild(layoutManager, orientationHelper);
        if (amount <= 0.0F) {
            return 0;
        } else {
            if (Math.abs(indices[0]) > Math.abs(indices[1])) {
                number = indices[0];
            } else {
                number = indices[1];
            }

            return Math.round(number / amount);
        }
    }

    private View findCenterView(RecyclerView$LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        } else {
            int startAfterPadding = orientationHelper.getStartAfterPadding();
            int totalSpace = orientationHelper.getTotalSpace() / 2;
            int number = Integer.MAX_VALUE;
            int number2 = 0;

            while (number2 < childCount) {
                View childAt = layoutManager.getChildAt(number2);
                int number3 = Math.abs(orientationHelper.getDecoratedStart(childAt) + orientationHelper.getDecoratedMeasurement(childAt) / 2 - (startAfterPadding + totalSpace));
                int number4 = number;
                if (number3 < number) {
                    view = childAt;
                    number4 = number3;
                }

                number2++;
                number = number4;
            }

            return view;
        }
    }

    private OrientationHelper getHorizontalHelper(RecyclerView$LayoutManager layoutManager) {
        OrientationHelper mHorizontalHelper = this.mHorizontalHelper;
        if (mHorizontalHelper == null || mHorizontalHelper.mLayoutManager != layoutManager) {
            this.mHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
        }

        return this.mHorizontalHelper;
    }

    private OrientationHelper getVerticalHelper(RecyclerView$LayoutManager layoutManager) {
        OrientationHelper mVerticalHelper = this.mVerticalHelper;
        if (mVerticalHelper == null || mVerticalHelper.mLayoutManager != layoutManager) {
            this.mVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
        }

        return this.mVerticalHelper;
    }

    public int[] calculateDistanceToFinalSnap(RecyclerView$LayoutManager layoutManager, View view) {
        int[] indices = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            indices[0] = this.distanceToCenter(layoutManager, view, this.getHorizontalHelper(layoutManager));
        } else {
            indices[0] = 0;
        }

        if (layoutManager.canScrollVertically()) {
            indices[1] = this.distanceToCenter(layoutManager, view, this.getVerticalHelper(layoutManager));
        } else {
            indices[1] = 0;
        }

        return indices;
    }

    public View findSnapView(RecyclerView$LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return this.findCenterView(layoutManager, this.getVerticalHelper(layoutManager));
        } else {
            return layoutManager.canScrollHorizontally() ? this.findCenterView(layoutManager, this.getHorizontalHelper(layoutManager)) : null;
        }
    }

    public int findTargetSnapPosition(RecyclerView$LayoutManager layoutManager, int number, int number2) {
        if (!(layoutManager instanceof RecyclerView$SmoothScroller$ScrollVectorProvider)) {
            return -1;
        } else {
            int itemCount = layoutManager.getItemCount();
            if (itemCount == 0) {
                return -1;
            } else {
                View view = this.findSnapView(layoutManager);
                if (view == null) {
                    return -1;
                } else {
                    int position = layoutManager.getPosition(view);
                    if (position == -1) {
                        return -1;
                    } else {
                        RecyclerView$SmoothScroller$ScrollVectorProvider scrollVectorProvider = (RecyclerView$SmoothScroller$ScrollVectorProvider)layoutManager;
                        int number3 = itemCount - 1;
                        PointF pointF = scrollVectorProvider.computeScrollVectorForPosition(number3);
                        if (pointF == null) {
                            return -1;
                        } else {
                            boolean flag = layoutManager.canScrollHorizontally();
                            byte octet = 0;
                            if (flag) {
                                int number4 = this.estimateNextPositionDiffForFling(layoutManager, this.getHorizontalHelper(layoutManager), number, 0);
                                number = number4;
                                if (pointF.x < 0.0F) {
                                    number = -number4;
                                }
                            } else {
                                number = 0;
                            }

                            if (layoutManager.canScrollVertically()) {
                                int number5 = this.estimateNextPositionDiffForFling(layoutManager, this.getVerticalHelper(layoutManager), 0, number2);
                                number2 = number5;
                                if (pointF.y < 0.0F) {
                                    number2 = -number5;
                                }
                            } else {
                                number2 = 0;
                            }

                            if (layoutManager.canScrollVertically()) {
                                number = number2;
                            }

                            if (number == 0) {
                                return -1;
                            } else {
                                number = position + number;
                                if (number < 0) {
                                    number = octet;
                                }

                                if (number >= itemCount) {
                                    number = number3;
                                }

                                return number;
                            }
                        }
                    }
                }
            }
        }
    }
}
