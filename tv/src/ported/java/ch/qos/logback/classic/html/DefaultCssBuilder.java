package ch.qos.logback.classic.html;

public class DefaultCssBuilder implements ch.qos.logback.core.html.CssBuilder {
    public DefaultCssBuilder() {}

    public void addCss(StringBuilder stringBuilder) {
        stringBuilder.append("<style  type=\"text/css\">");
        String text = ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
        stringBuilder.append(text);
        stringBuilder.append("table { margin-left: 2em; margin-right: 2em; border-left: 2px solid #AAA; }");
        stringBuilder.append(text);
        stringBuilder.append("TR.even { background: #FFFFFF; }");
        stringBuilder.append(text);
        stringBuilder.append("TR.odd { background: #EAEAEA; }");
        stringBuilder.append(text);
        stringBuilder.append("TR.warn TD.Level, TR.error TD.Level, TR.fatal TD.Level {font-weight: bold; color: #FF4040 }");
        stringBuilder.append(text);
        stringBuilder.append("TD { padding-right: 1ex; padding-left: 1ex; border-right: 2px solid #AAA; }");
        stringBuilder.append(text);
        stringBuilder.append("TD.Time, TD.Date { text-align: right; font-family: courier, monospace; font-size: smaller; }");
        stringBuilder.append(text);
        stringBuilder.append("TD.Thread { text-align: left; }");
        stringBuilder.append(text);
        stringBuilder.append("TD.Level { text-align: right; }");
        stringBuilder.append(text);
        stringBuilder.append("TD.Logger { text-align: left; }");
        stringBuilder.append(text);
        stringBuilder.append("TR.header { background: #596ED5; color: #FFF; font-weight: bold; font-size: larger; }");
        stringBuilder.append(text);
        stringBuilder.append("TD.Exception { background: #A2AEE8; font-family: courier, monospace;}");
        stringBuilder.append(text);
        stringBuilder.append("</style>");
        stringBuilder.append(text);
    }
}
