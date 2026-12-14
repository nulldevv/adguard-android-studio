package androidx.fragment.app;

/** FragmentResultOwner.java */
public interface FragmentResultOwner {
    void clearFragmentResult(String text);

    void clearFragmentResultListener(String text);

    void setFragmentResult(String text, android.os.Bundle bundle);

    void setFragmentResultListener(String text, androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.fragment.app.FragmentResultListener fragmentResultListener);
}
