package androidx.browser.trusted;

/** TokenStore.java */
public interface TokenStore {
    androidx.browser.trusted.Token load();

    void store(androidx.browser.trusted.Token token);
}
