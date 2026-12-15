package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.SpannableBuilder$WatcherWrapper;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public final class SpannableBuilder extends SpannableStringBuilder {
    private final Class mWatcherClass;
    private final List mWatchers = new ArrayList();

    public SpannableBuilder(Class mWatcherClass) {
        Preconditions.checkNotNull(mWatcherClass, "watcherClass cannot be null");
        this.mWatcherClass = mWatcherClass;
    }

    public SpannableBuilder(Class mWatcherClass, CharSequence charSequence) {
        super(charSequence);
        Preconditions.checkNotNull(mWatcherClass, "watcherClass cannot be null");
        this.mWatcherClass = mWatcherClass;
    }

    public SpannableBuilder(Class mWatcherClass, CharSequence charSequence, int number, int number2) {
        super(charSequence, number, number2);
        Preconditions.checkNotNull(mWatcherClass, "watcherClass cannot be null");
        this.mWatcherClass = mWatcherClass;
    }

    private void blockWatchers() {
        for (int index = 0; index < this.mWatchers.size(); index++) {
            ((SpannableBuilder$WatcherWrapper)this.mWatchers.get(index)).blockCalls();
        }
    }

    public static SpannableBuilder create(Class type, CharSequence charSequence) {
        return new SpannableBuilder(type, charSequence);
    }

    private void fireWatchers() {
        for (int index = 0; index < this.mWatchers.size(); index++) {
            ((SpannableBuilder$WatcherWrapper)this.mWatchers.get(index)).onTextChanged(this, 0, this.length(), this.length());
        }
    }

    private SpannableBuilder$WatcherWrapper getWatcherFor(Object value) {
        for (int index = 0; index < this.mWatchers.size(); index++) {
            SpannableBuilder$WatcherWrapper watcherWrapper = (SpannableBuilder$WatcherWrapper)this.mWatchers.get(index);
            if (watcherWrapper.mObject == value) {
                return watcherWrapper;
            }
        }

        return null;
    }

    private boolean isWatcher(Class type) {
        boolean flag = this.mWatcherClass == type;

        return flag;
    }

    private boolean isWatcher(Object value) {
        boolean flag = value != null && this.isWatcher(value.getClass());

        return flag;
    }

    private void unblockwatchers() {
        for (int index = 0; index < this.mWatchers.size(); index++) {
            ((SpannableBuilder$WatcherWrapper)this.mWatchers.get(index)).unblockCalls();
        }
    }

    public SpannableStringBuilder append(char character) {
        super.append(character);
        return this;
    }

    public SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public SpannableStringBuilder append(CharSequence charSequence, int number, int number2) {
        super.append(charSequence, number, number2);
        return this;
    }

    public SpannableStringBuilder append(CharSequence charSequence, Object value, int number) {
        super.append(charSequence, value, number);
        return this;
    }

    public void beginBatchEdit() {
        this.blockWatchers();
    }

    public SpannableStringBuilder delete(int number, int number2) {
        super.delete(number, number2);
        return this;
    }

    public void endBatchEdit() {
        this.unblockwatchers();
        this.fireWatchers();
    }

    public int getSpanEnd(Object value) {
        Object value2 = value;
        if (this.isWatcher(value)) {
            SpannableBuilder$WatcherWrapper watcherFor = this.getWatcherFor(value);
            value2 = value;
            if (watcherFor != null) {
                value2 = watcherFor;
            }
        }

        return super.getSpanEnd(value2);
    }

    public int getSpanFlags(Object value) {
        Object value2 = value;
        if (this.isWatcher(value)) {
            SpannableBuilder$WatcherWrapper watcherFor = this.getWatcherFor(value);
            value2 = value;
            if (watcherFor != null) {
                value2 = watcherFor;
            }
        }

        return super.getSpanFlags(value2);
    }

    public int getSpanStart(Object value) {
        Object value2 = value;
        if (this.isWatcher(value)) {
            SpannableBuilder$WatcherWrapper watcherFor = this.getWatcherFor(value);
            value2 = value;
            if (watcherFor != null) {
                value2 = watcherFor;
            }
        }

        return super.getSpanStart(value2);
    }

    public Object[] getSpans(int number, int number2, Class type) {
        if (!this.isWatcher(type)) {
            return super.getSpans(number, number2, type);
        } else {
            SpannableBuilder$WatcherWrapper[] values = (SpannableBuilder$WatcherWrapper[])super.getSpans(number, number2, SpannableBuilder$WatcherWrapper.class);
            Object[] items = (Object[])Array.newInstance(type, values.length);

            for (int index = 0; index < values.length; index++) {
                items[index] = values[index].mObject;
            }

            return items;
        }
    }

    public SpannableStringBuilder insert(int number, CharSequence charSequence) {
        super.insert(number, charSequence);
        return this;
    }

    public SpannableStringBuilder insert(int number, CharSequence charSequence, int number2, int number3) {
        super.insert(number, charSequence, number2, number3);
        return this;
    }

    public int nextSpanTransition(int number, int number2, Class type) {
        if (type != null && !this.isWatcher(type)) {
            return super.nextSpanTransition(number, number2, type);
        } else {
            Class<SpannableBuilder$WatcherWrapper> var4 = SpannableBuilder$WatcherWrapper.class;
            return super.nextSpanTransition(number, number2, var4);
        }
    }

    public void removeSpan(Object value) {
        SpannableBuilder$WatcherWrapper watcherWrapper;
        if (this.isWatcher(value)) {
            SpannableBuilder$WatcherWrapper watcherFor = this.getWatcherFor(value);
            watcherWrapper = watcherFor;
            if (watcherFor != null) {
                value = watcherFor;
                watcherWrapper = watcherFor;
            }
        } else {
            watcherWrapper = null;
        }

        super.removeSpan(value);
        if (watcherWrapper != null) {
            this.mWatchers.remove(watcherWrapper);
        }
    }

    public SpannableStringBuilder replace(int number, int number2, CharSequence charSequence) {
        this.blockWatchers();
        super.replace(number, number2, charSequence);
        this.unblockwatchers();
        return this;
    }

    public SpannableStringBuilder replace(int number, int number2, CharSequence charSequence, int number3, int number4) {
        this.blockWatchers();
        super.replace(number, number2, charSequence, number3, number4);
        this.unblockwatchers();
        return this;
    }

    public void setSpan(Object value, int number, int number2, int number3) {
        Object value2 = value;
        if (this.isWatcher(value)) {
            value2 = new SpannableBuilder$WatcherWrapper(value);
            this.mWatchers.add(value2);
        }

        super.setSpan(value2, number, number2, number3);
    }

    public CharSequence subSequence(int number, int number2) {
        return new SpannableBuilder(this.mWatcherClass, this, number, number2);
    }
}
