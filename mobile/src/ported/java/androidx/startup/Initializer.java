package androidx.startup;

/** Initializer.java */
public interface Initializer {
    Object create(android.content.Context context);

    java.util.List dependencies();
}
