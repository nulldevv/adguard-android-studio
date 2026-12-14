package ch.qos.logback.core.rolling.helper;

class LiteralPathPart extends ch.qos.logback.core.rolling.helper.PathPart {
    public LiteralPathPart(String text) {
        super(text);
    }

    public java.util.List listFiles(ch.qos.logback.core.rolling.helper.FileProvider fileProvider) {
        String text = this.part;
        return this.listFiles(fileProvider, text);
    }

    public boolean matches(java.io.File file) {
        String text = file.getName();
        String text2 = this.part;
        return text.equals((Object) text2);
    }
}
