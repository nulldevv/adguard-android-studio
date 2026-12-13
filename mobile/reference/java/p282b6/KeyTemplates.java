package p282b6;

import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: b6.m, reason: use source file name */
/* JADX INFO: compiled from: KeyTemplates.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KeyTemplates {
    /* JADX INFO: renamed from: a */
    public static KeyTemplate m15592a(String str) throws GeneralSecurityException {
        KeyTemplate keyTemplate = Registry2.m15665i().get(str);
        if (keyTemplate != null) {
            return keyTemplate;
        }
        throw new GeneralSecurityException("cannot find key template: " + str);
    }
}
