package androidx.core.view.contentcapture;

/** ContentCaptureSessionCompat.java */
class ContentCaptureSessionCompat$Api29Impl {
    private ContentCaptureSessionCompat$Api29Impl() {}

    public static android.view.autofill.AutofillId newAutofillId(android.view.contentcapture.ContentCaptureSession contentCaptureSession, android.view.autofill.AutofillId autofillId, long value) {
        return contentCaptureSession.newAutofillId(autofillId, value);
    }

    public static android.view.ViewStructure newViewStructure(android.view.contentcapture.ContentCaptureSession contentCaptureSession, android.view.View view) {
        return contentCaptureSession.newViewStructure(view);
    }

    public static android.view.ViewStructure newVirtualViewStructure(android.view.contentcapture.ContentCaptureSession contentCaptureSession, android.view.autofill.AutofillId autofillId, long value) {
        return contentCaptureSession.newVirtualViewStructure(autofillId, value);
    }

    public static void notifyViewAppeared(android.view.contentcapture.ContentCaptureSession contentCaptureSession, android.view.ViewStructure viewStructure) {
        contentCaptureSession.notifyViewAppeared(viewStructure);
    }

    public static void notifyViewTextChanged(android.view.contentcapture.ContentCaptureSession contentCaptureSession, android.view.autofill.AutofillId autofillId, CharSequence charSequence) {
        contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
    }

    public static void notifyViewsDisappeared(android.view.contentcapture.ContentCaptureSession contentCaptureSession, android.view.autofill.AutofillId autofillId, long[] array) {
        contentCaptureSession.notifyViewsDisappeared(autofillId, array);
    }
}
