package androidx.core.view.autofill;

/** AutofillIdCompat.java */
public class AutofillIdCompat {
    private final Object mWrappedObj;

    private AutofillIdCompat(android.view.autofill.AutofillId autofillId) {
        this.mWrappedObj = autofillId;
    }

    public static androidx.core.view.autofill.AutofillIdCompat toAutofillIdCompat(android.view.autofill.AutofillId autofillId) {
        return new androidx.core.view.autofill.AutofillIdCompat(autofillId);
    }

    public android.view.autofill.AutofillId toAutofillId() {
        Object object = this.mWrappedObj;
        return (android.view.autofill.AutofillId) object;
    }
}
