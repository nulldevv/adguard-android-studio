package androidx.appcompat.widget;

/** SwitchCompat.java */
class SwitchCompat$1 extends android.util.Property {
    public SwitchCompat$1(Class type, String text) {
        super(type, text);
    }

    public Float get(androidx.appcompat.widget.SwitchCompat switchCompat) {
        float value = switchCompat.mThumbPosition;
        return Float.valueOf(value);
    }

    public Object get(Object object) {
        androidx.appcompat.widget.SwitchCompat switchCompat = (androidx.appcompat.widget.SwitchCompat) object;
        Float item = this.get(switchCompat);
        return item;
    }

    public void set(androidx.appcompat.widget.SwitchCompat switchCompat, Float item) {
        float value = item.floatValue();
        switchCompat.setThumbPosition(value);
    }

    public void set(Object object, Object object2) {
        androidx.appcompat.widget.SwitchCompat switchCompat = (androidx.appcompat.widget.SwitchCompat) object;
        Float item = (Float) object2;
        this.set(switchCompat, item);
    }
}
