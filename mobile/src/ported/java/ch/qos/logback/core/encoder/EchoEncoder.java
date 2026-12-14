package ch.qos.logback.core.encoder;

public class EchoEncoder extends ch.qos.logback.core.encoder.EncoderBase {
    String fileFooter;
    String fileHeader;

    public EchoEncoder() {
        super();
    }

    public byte[] encode(Object object) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(object);
        String text = ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        return text2.getBytes();
    }

    public byte[] footerBytes() {
        String text = this.fileFooter;
        if (text != null) {
            return text.getBytes();
        }
        return null;
    }

    public byte[] headerBytes() {
        String text = this.fileHeader;
        if (text != null) {
            return text.getBytes();
        }
        return null;
    }
}
