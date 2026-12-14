package androidx.appcompat.app;

/** AlertController.java */
class AlertController$CheckedItemAdapter extends android.widget.ArrayAdapter {
    public AlertController$CheckedItemAdapter(android.content.Context context, int value, int value2, CharSequence[] array) {
        super(context, value, value2, (Object[]) array);
    }

    public long getItemId(int value) {
        return (long) value;
    }

    public boolean hasStableIds() {
        return true;
    }
}
