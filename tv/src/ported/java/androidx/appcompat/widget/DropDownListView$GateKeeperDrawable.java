package androidx.appcompat.widget;

/** DropDownListView.java */
class DropDownListView$GateKeeperDrawable extends androidx.appcompat.graphics.drawable.DrawableWrapperCompat {
    private boolean mEnabled;

    public DropDownListView$GateKeeperDrawable(android.graphics.drawable.Drawable drawable) {
        super(drawable);
        this.mEnabled = true;
    }

    public void draw(android.graphics.Canvas canvas) {
        boolean flag = this.mEnabled;
        if (!flag) {
            return;
        }
        super.draw(canvas);
    }

    public void setEnabled(boolean flag) {
        this.mEnabled = flag;
    }

    public void setHotspot(float value, float value2) {
        boolean flag = this.mEnabled;
        if (!flag) {
            return;
        }
        super.setHotspot(value, value2);
    }

    public void setHotspotBounds(int value, int value2, int value3, int value4) {
        boolean flag = this.mEnabled;
        if (!flag) {
            return;
        }
        super.setHotspotBounds(value, value2, value3, value4);
    }

    public boolean setState(int[] array) {
        boolean flag = this.mEnabled;
        if (!flag) {
            return false;
        }
        return super.setState(array);
    }

    public boolean setVisible(boolean flag, boolean flag2) {
        boolean flag3 = this.mEnabled;
        if (!flag3) {
            return false;
        }
        return super.setVisible(flag, flag2);
    }
}
