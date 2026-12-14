package ch.qos.logback.classic.html;

public class UrlCssBuilder implements ch.qos.logback.core.html.CssBuilder {
    String url;

    public UrlCssBuilder() {
        this.url = "http://logback.qos.ch/css/classic.css";
    }

    public void addCss(StringBuilder stringBuilder) {
        stringBuilder.append("<link REL=StyleSheet HREF=\"");
        String text = this.url;
        stringBuilder.append(text);
        stringBuilder.append("\" TITLE=\"Basic\" />");
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String text) {
        this.url = text;
    }
}
