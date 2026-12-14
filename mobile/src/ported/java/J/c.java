package J;

/** CertificateState.kt */
public enum c {
    PersonalNotInstalledIntermediateNotInstalled,
    PersonalInUserStorageIntermediateNotInstalled,
    PersonalInSystemStorageIntermediateNotInstalled,
    PersonalInSystemAndUserStorageIntermediateNotInstalled,
    PersonalNotInstalledIntermediateInUserStorage,
    PersonalNotInstalledIntermediateInSystemStorage,
    PersonalNotInstalledIntermediateInSystemAndUserStorage,
    PersonalInUserStorageIntermediateInUserStorage,
    PersonalInSystemStorageIntermediateInSystemStorage,
    PersonalInSystemStorageIntermediateInUserStorage,
    PersonalInUserStorageIntermediateInSystemStorage,
    PersonalInSystemAndUserStorageIntermediateInSystemStorage,
    PersonalInSystemAndUserStorageIntermediateInUserStorage,
    PersonalInUserStorageIntermediateInSystemAndUserStorage,
    PersonalInSystemStorageIntermediateInSystemAndUserStorage,
    PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return J.c.$ENTRIES;
    }
}
