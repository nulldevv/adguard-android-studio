package ch.qos.logback.core.rolling.helper;

class RegexPathPart extends ch.qos.logback.core.rolling.helper.PathPart {
    private java.util.regex.Pattern pattern;

    public RegexPathPart(String text) {
        super(text);
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(text);
        this.pattern = pattern;
    }

    public java.util.List listFiles(ch.qos.logback.core.rolling.helper.FileProvider fileProvider) {
        return this.listFiles(fileProvider, ".");
    }

    public boolean matches(java.io.File file) {
        java.util.regex.Pattern pattern2 = this.pattern;
        String text = file.getName();
        java.util.regex.Matcher matcher = pattern2.matcher((CharSequence) text);
        return matcher.find();
    }
}
