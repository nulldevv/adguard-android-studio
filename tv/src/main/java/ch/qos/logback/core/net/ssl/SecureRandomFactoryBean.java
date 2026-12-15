package ch.qos.logback.core.net.ssl;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;

public class SecureRandomFactoryBean {
    private String algorithm;
    private String provider;

    public SecureRandom createSecureRandom() throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException {
        try {
            SecureRandom instance;
            if (this.getProvider() != null) {
                instance = SecureRandom.getInstance(this.getAlgorithm(), this.getProvider());
            } else {
                instance = SecureRandom.getInstance(this.getAlgorithm());
            }

            return instance;
        } catch (NoSuchProviderException noSuchProviderException) {
            StringBuilder builder = new StringBuilder();
            builder.append("no such secure random provider: ");
            builder.append(this.getProvider());
            throw new NoSuchProviderException(builder.toString());
        } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("no such secure random algorithm: ");
            builder2.append(this.getAlgorithm());
            throw new NoSuchAlgorithmException(builder2.toString());
        }
    }

    public String getAlgorithm() {
        String algorithm = this.algorithm;
        String text = algorithm;
        if (algorithm == null) {
            text = "SHA1PRNG";
        }

        return text;
    }

    public String getProvider() {
        return this.provider;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }
}
