package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal;

/** EmojiTextViewHelper.java */
class EmojiTextViewHelper$HelperInternal19 extends EmojiTextViewHelper$HelperInternal {
    private final EmojiInputFilter mEmojiInputFilter;
    private boolean mEnabled;
    private final TextView mTextView;

    public EmojiTextViewHelper$HelperInternal19(TextView mTextView) {
        this.mTextView = mTextView;
        this.mEnabled = true;
        this.mEmojiInputFilter = new EmojiInputFilter(mTextView);
    }

    private InputFilter[] addEmojiInputFilterIfMissing(InputFilter[] values) {
        int number = values.length;

        for (int index = 0; index < number; index++) {
            if (values[index] == this.mEmojiInputFilter) {
                return values;
            }
        }

        InputFilter[] values2 = new InputFilter[values.length + 1];
        System.arraycopy(values, 0, values2, 0, number);
        values2[number] = this.mEmojiInputFilter;
        return values2;
    }

    private SparseArray getEmojiInputFilterPositionArray(InputFilter[] values) {
        SparseArray sparseArray = new SparseArray(1);

        for (int index = 0; index < values.length; index++) {
            InputFilter inputFilter = values[index];
            if (inputFilter instanceof EmojiInputFilter) {
                sparseArray.put(index, inputFilter);
            }
        }

        return sparseArray;
    }

    private InputFilter[] removeEmojiInputFilterIfPresent(InputFilter[] values) {
        SparseArray emojiInputFilterPositionArray = this.getEmojiInputFilterPositionArray(values);
        if (emojiInputFilterPositionArray.size() == 0) {
            return values;
        } else {
            int number = values.length;
            InputFilter[] values2 = new InputFilter[values.length - emojiInputFilterPositionArray.size()];
            int number2 = 0;
            int number3 = 0;

            while (number2 < number) {
                int number4 = number3;
                if (emojiInputFilterPositionArray.indexOfKey(number2) < 0) {
                    values2[number3] = values[number2];
                    number4 = number3 + 1;
                }

                number2++;
                number3 = number4;
            }

            return values2;
        }
    }

    private TransformationMethod unwrapForDisabled(TransformationMethod transformationMethod) {
        TransformationMethod transformationMethod2 = transformationMethod;
        if (transformationMethod instanceof EmojiTransformationMethod) {
            transformationMethod2 = ((EmojiTransformationMethod)transformationMethod).getOriginalTransformationMethod();
        }

        return transformationMethod2;
    }

    private void updateFilters() {
        InputFilter[] filters = this.mTextView.getFilters();
        this.mTextView.setFilters(this.getFilters(filters));
    }

    private TransformationMethod wrapForEnabled(TransformationMethod transformationMethod) {
        if (transformationMethod instanceof EmojiTransformationMethod) {
            return transformationMethod;
        } else {
            return (TransformationMethod)(transformationMethod instanceof PasswordTransformationMethod ? transformationMethod : new EmojiTransformationMethod(transformationMethod));
        }
    }

    public InputFilter[] getFilters(InputFilter[] values) {
        return !this.mEnabled ? this.removeEmojiInputFilterIfPresent(values) : this.addEmojiInputFilterIfMissing(values);
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public void setAllCaps(boolean flag) {
        if (flag) {
            this.updateTransformationMethod();
        }
    }

    public void setEnabled(boolean mEnabled) {
        this.mEnabled = mEnabled;
        this.updateTransformationMethod();
        this.updateFilters();
    }

    public void setEnabledUnsafe(boolean mEnabled) {
        this.mEnabled = mEnabled;
    }

    public void updateTransformationMethod() {
        TransformationMethod transformationMethod = this.wrapTransformationMethod(this.mTextView.getTransformationMethod());
        this.mTextView.setTransformationMethod(transformationMethod);
    }

    public TransformationMethod wrapTransformationMethod(TransformationMethod transformationMethod) {
        return this.mEnabled ? this.wrapForEnabled(transformationMethod) : this.unwrapForDisabled(transformationMethod);
    }
}
