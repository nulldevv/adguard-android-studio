package androidx.core.provider;

import android.util.Base64;
import androidx.core.util.Preconditions;
import java.util.List;

public final class FontRequest {
    private final List mCertificates;
    private final int mCertificatesArray;
    private final String mIdentifier;
    private final String mProviderAuthority;
    private final String mProviderPackage;
    private final String mQuery;

    public FontRequest(String text, String text2, String text3, int mCertificatesArray) {
        this.mProviderAuthority = (String)Preconditions.checkNotNull(text);
        this.mProviderPackage = (String)Preconditions.checkNotNull(text2);
        this.mQuery = (String)Preconditions.checkNotNull(text3);
        this.mCertificates = null;
        boolean flag = mCertificatesArray != 0;

        Preconditions.checkArgument(flag);
        this.mCertificatesArray = mCertificatesArray;
        this.mIdentifier = this.createIdentifier(text, text2, text3);
    }

    public FontRequest(String text, String text2, String text3, List list) {
        this.mProviderAuthority = (String)Preconditions.checkNotNull(text);
        this.mProviderPackage = (String)Preconditions.checkNotNull(text2);
        this.mQuery = (String)Preconditions.checkNotNull(text3);
        this.mCertificates = (List)Preconditions.checkNotNull(list);
        this.mCertificatesArray = 0;
        this.mIdentifier = this.createIdentifier(text, text2, text3);
    }

    private String createIdentifier(String text, String text2, String text3) {
        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.append("-");
        builder.append(text2);
        builder.append("-");
        builder.append(text3);
        return builder.toString();
    }

    public List getCertificates() {
        return this.mCertificates;
    }

    public int getCertificatesArrayResId() {
        return this.mCertificatesArray;
    }

    public String getId() {
        return this.mIdentifier;
    }

    public String getIdentifier() {
        return this.mIdentifier;
    }

    public String getProviderAuthority() {
        return this.mProviderAuthority;
    }

    public String getProviderPackage() {
        return this.mProviderPackage;
    }

    public String getQuery() {
        return this.mQuery;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        StringBuilder builder2 = new StringBuilder();
        builder2.append("FontRequest {mProviderAuthority: ");
        builder2.append(this.mProviderAuthority);
        builder2.append(", mProviderPackage: ");
        builder2.append(this.mProviderPackage);
        builder2.append(", mQuery: ");
        builder2.append(this.mQuery);
        builder2.append(", mCertificates:");
        builder.append(builder2.toString());

        for (int index = 0; index < this.mCertificates.size(); index++) {
            builder.append(" [");
            List list = (List)this.mCertificates.get(index);

            for (int index2 = 0; index2 < list.size(); index2++) {
                builder.append(" \"");
                builder.append(Base64.encodeToString((byte[])list.get(index2), 0));
                builder.append("\"");
            }

            builder.append(" ]");
        }

        builder.append("}");
        builder2 = new StringBuilder();
        builder2.append("mCertificatesArray: ");
        builder2.append(this.mCertificatesArray);
        builder.append(builder2.toString());
        return builder.toString();
    }
}
