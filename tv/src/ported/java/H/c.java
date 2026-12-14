package H;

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

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return H.c.$ENTRIES;
    }
}
