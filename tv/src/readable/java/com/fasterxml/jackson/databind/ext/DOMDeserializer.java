package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.io.StringReader;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

public abstract class DOMDeserializer extends FromStringDeserializer {
    private static final DocumentBuilderFactory DEFAULT_PARSER_FACTORY;
    private static final long serialVersionUID = 1L;

    static {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setNamespaceAware(true);
        documentBuilderFactory.setExpandEntityReferences(false);

        try {
            documentBuilderFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        } catch (Error | ParserConfigurationException parserConfigurationException) {
        }

        label48:
        try {
            documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        } finally {
            break label48;
        }

        label45:
        try {
            documentBuilderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        } finally {
            break label45;
        }

        DEFAULT_PARSER_FACTORY = documentBuilderFactory;
    }

    public DOMDeserializer(Class type) {
        super(type);
    }

    public abstract Object _deserialize(String text, DeserializationContext deserializationContext);

    public DocumentBuilder documentBuilder() throws javax.xml.parsers.ParserConfigurationException {
        return DEFAULT_PARSER_FACTORY.newDocumentBuilder();
    }

    public final Document parse(String text) {
        try {
            DocumentBuilder documentBuilder = this.documentBuilder();
            StringReader stringReader = new StringReader(text);
            InputSource inputSource = new InputSource(stringReader);
            return documentBuilder.parse(inputSource);
        } catch (Exception error) {
            StringBuilder builder = new StringBuilder();
            builder.append("Failed to parse JSON String as XML: ");
            builder.append(error.getMessage());
            throw new IllegalArgumentException(builder.toString(), error);
        }
    }
}
