package androidx.constraintlayout.core.state;

/** RegistryCallback.java */
public interface RegistryCallback {
    String currentLayoutInformation();

    String currentMotionScene();

    long getLastModified();

    void onDimensions(int value, int value2);

    void onNewMotionScene(String text);

    void onProgress(float value);

    void setDrawDebug(int value);

    void setLayoutInformationMode(int value);
}
