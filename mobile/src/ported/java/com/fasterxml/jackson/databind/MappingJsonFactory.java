package com.fasterxml.jackson.databind;

/** MappingJsonFactory.java */
public class MappingJsonFactory extends com.fasterxml.jackson.core.JsonFactory {
    private static final long serialVersionUID = -1L;

    public MappingJsonFactory() {
        this((com.fasterxml.jackson.databind.ObjectMapper) null);
    }

    public MappingJsonFactory(com.fasterxml.jackson.core.JsonFactory jsonFactory, com.fasterxml.jackson.databind.ObjectMapper objectMapper) {
        super(jsonFactory, (com.fasterxml.jackson.core.ObjectCodec) objectMapper);
        if (objectMapper != null) {
            return;
        }
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = new com.fasterxml.jackson.databind.ObjectMapper((com.fasterxml.jackson.core.JsonFactory) this);
        this.setCodec((com.fasterxml.jackson.core.ObjectCodec) objectMapper2);
    }

    public MappingJsonFactory(com.fasterxml.jackson.databind.ObjectMapper objectMapper) {
        super((com.fasterxml.jackson.core.ObjectCodec) objectMapper);
        if (objectMapper != null) {
            return;
        }
        com.fasterxml.jackson.databind.ObjectMapper objectMapper2 = new com.fasterxml.jackson.databind.ObjectMapper((com.fasterxml.jackson.core.JsonFactory) this);
        this.setCodec((com.fasterxml.jackson.core.ObjectCodec) objectMapper2);
    }

    public com.fasterxml.jackson.core.JsonFactory copy() {
        Class type = com.fasterxml.jackson.databind.MappingJsonFactory.class;
        this._checkInvalidCopy(type);
        com.fasterxml.jackson.databind.MappingJsonFactory mappingJsonFactory = new com.fasterxml.jackson.databind.MappingJsonFactory((com.fasterxml.jackson.core.JsonFactory) this, (com.fasterxml.jackson.databind.ObjectMapper) null);
        return mappingJsonFactory;
    }

    public com.fasterxml.jackson.core.ObjectCodec getCodec() {
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = this.getCodecTyped();
        return objectMapper;
    }

    public final com.fasterxml.jackson.databind.ObjectMapper getCodecTyped() {
        com.fasterxml.jackson.core.ObjectCodec objectCodec = this._objectCodec;
        return (com.fasterxml.jackson.databind.ObjectMapper) objectCodec;
    }

    public String getFormatName() {
        return "JSON";
    }

    public com.fasterxml.jackson.core.format.MatchStrength hasFormat(com.fasterxml.jackson.core.format.InputAccessor inputAccessor) {
        Class type = this.getClass();
        Class type2 = com.fasterxml.jackson.databind.MappingJsonFactory.class;
        if (type != type2) {
            return null;
        }
        return this.hasJSONFormat(inputAccessor);
    }
}
