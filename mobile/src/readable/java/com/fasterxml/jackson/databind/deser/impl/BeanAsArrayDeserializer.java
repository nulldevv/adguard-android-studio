package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.util.Set;

public class BeanAsArrayDeserializer extends BeanDeserializerBase {
    private static final long serialVersionUID = 1L;
    protected final BeanDeserializerBase _delegate;
    protected final SettableBeanProperty[] _orderedProperties;

    public BeanAsArrayDeserializer(BeanDeserializerBase beanDeserializerBase, SettableBeanProperty[] values) {
        super(beanDeserializerBase);
        this._delegate = beanDeserializerBase;
        this._orderedProperties = values;
    }

    public Object _deserializeFromNonArray(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return deserializationContext.handleUnexpectedToken(
            this.getValueType(deserializationContext),
            jsonParser.currentToken(),
            jsonParser,
            "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array",
            new Object[]{ClassUtil.getTypeDescription(super._beanType), jsonParser.currentToken()}
        );
    }

    public Object _deserializeNonVanilla(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (super._nonStandardCreation) {
            return this.deserializeFromObjectUsingNonDefault(jsonParser, deserializationContext);
        } else {
            Object value = super._valueInstantiator.createUsingDefault(deserializationContext);
            jsonParser.setCurrentValue(value);
            if (super._injectables != null) {
                this.injectValues(deserializationContext, value);
            }

            Class activeView;
            if (super._needViewProcesing) {
                activeView = deserializationContext.getActiveView();
            } else {
                activeView = null;
            }

            SettableBeanProperty[] values = this._orderedProperties;
            int number = values.length;
            int number2 = 0;

            while (true) {
                JsonToken jsonToken = jsonParser.nextToken();
                JsonToken jsonToken2 = JsonToken.END_ARRAY;
                if (jsonToken == jsonToken2) {
                    return value;
                }

                if (number2 == number) {
                    if (!super._ignoreAllUnknown) {
                        deserializationContext.reportWrongTokenException(this, jsonToken2, "Unexpected JSON values; expected at most %d properties (in JSON Array)", new Object[]{number});
                    }

                    do {
                        jsonParser.skipChildren();
                    } while (jsonParser.nextToken() != JsonToken.END_ARRAY);

                    return value;
                }

                SettableBeanProperty settableBeanProperty = values[number2];
                number2++;
                if (settableBeanProperty != null && (activeView == null || settableBeanProperty.visibleInView(activeView))) {
                    try {
                        settableBeanProperty.deserializeAndSet(jsonParser, deserializationContext, value);
                    } catch (Exception error) {
                        this.wrapAndThrow(error, value, settableBeanProperty.getName(), deserializationContext);
                    }
                } else {
                    jsonParser.skipChildren();
                }
            }
        }
    }

    public final Object _deserializeUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext) {
        PropertyBasedCreator propertyBasedCreator = super._propertyBasedCreator;
        PropertyValueBuffer propertyValueBuffer = propertyBasedCreator.startBuilding(jsonParser, deserializationContext, super._objectIdReader);
        SettableBeanProperty[] values = this._orderedProperties;
        int number = values.length;
        Class activeView;
        if (super._needViewProcesing) {
            activeView = deserializationContext.getActiveView();
        } else {
            activeView = null;
        }

        int number2 = 0;
        Object value = null;

        while (jsonParser.nextToken() != JsonToken.END_ARRAY) {
            SettableBeanProperty settableBeanProperty;
            if (number2 < number) {
                settableBeanProperty = values[number2];
            } else {
                settableBeanProperty = null;
            }

            Object value2;
            if (settableBeanProperty == null) {
                jsonParser.skipChildren();
                value2 = value;
            } else if (activeView != null && !settableBeanProperty.visibleInView(activeView)) {
                jsonParser.skipChildren();
                value2 = value;
            } else {
                label62:
                if (value != null) {
                    try {
                        settableBeanProperty.deserializeAndSet(jsonParser, deserializationContext, value);
                    } catch (Exception error) {
                        this.wrapAndThrow(error, value, settableBeanProperty.getName(), deserializationContext);
                        value2 = value;
                        break label62;
                    }

                    value2 = value;
                } else {
                    String name = settableBeanProperty.getName();
                    SettableBeanProperty settableBeanProperty2 = propertyBasedCreator.findCreatorProperty(name);
                    if (propertyValueBuffer.readIdProperty(name) && settableBeanProperty2 == null) {
                        value2 = value;
                    } else if (settableBeanProperty2 != null) {
                        value2 = value;
                        label55:
                        if (propertyValueBuffer.assignParameter(settableBeanProperty2, settableBeanProperty2.deserialize(jsonParser, deserializationContext))) {
                            try {
                                settableBeanProperty2 = (SettableBeanProperty)propertyBasedCreator.build(deserializationContext, propertyValueBuffer);
                            } catch (Exception error2) {
                                this.wrapAndThrow(error2, super._beanType.getRawClass(), name, deserializationContext);
                                value2 = value;
                                break label55;
                            }

                            jsonParser.setCurrentValue(settableBeanProperty2);
                            value2 = settableBeanProperty2;
                            if (settableBeanProperty2.getClass() != super._beanType.getRawClass()) {
                                value = super._beanType;
                                deserializationContext.reportBadDefinition(
                                    (JavaType)value,
                                    String.format(
                                        "Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s",
                                        ClassUtil.getTypeDescription((JavaType)value),
                                        ClassUtil.getClassDescription(settableBeanProperty2)
                                    )
                                );
                                value2 = settableBeanProperty2;
                            }
                        }
                    } else {
                        propertyValueBuffer.bufferProperty(settableBeanProperty, settableBeanProperty.deserialize(jsonParser, deserializationContext));
                        value2 = value;
                    }
                }
            }

            number2++;
            value = value2;
        }

        Object value3 = value;
        if (value == null) {
            try {
                value3 = propertyBasedCreator.build(deserializationContext, propertyValueBuffer);
            } catch (Exception error3) {
                return this.wrapInstantiationProblem(error3, deserializationContext);
            }
        }

        return value3;
    }

    public BeanDeserializerBase asArrayDeserializer() {
        return this;
    }

    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (!jsonParser.isExpectedStartArrayToken()) {
            return this._deserializeFromNonArray(jsonParser, deserializationContext);
        } else if (!super._vanillaProcessing) {
            return this._deserializeNonVanilla(jsonParser, deserializationContext);
        } else {
            Object value = super._valueInstantiator.createUsingDefault(deserializationContext);
            jsonParser.setCurrentValue(value);
            SettableBeanProperty[] values = this._orderedProperties;
            int number = values.length;
            int number2 = 0;

            while (true) {
                JsonToken jsonToken = jsonParser.nextToken();
                JsonToken jsonToken2 = JsonToken.END_ARRAY;
                if (jsonToken == jsonToken2) {
                    return value;
                }

                if (number2 == number) {
                    if (!super._ignoreAllUnknown && deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
                        deserializationContext.reportWrongTokenException(this, jsonToken2, "Unexpected JSON values; expected at most %d properties (in JSON Array)", new Object[]{number});
                    }

                    do {
                        jsonParser.skipChildren();
                    } while (jsonParser.nextToken() != JsonToken.END_ARRAY);

                    return value;
                }

                SettableBeanProperty settableBeanProperty = values[number2];
                if (settableBeanProperty != null) {
                    try {
                        settableBeanProperty.deserializeAndSet(jsonParser, deserializationContext, value);
                    } catch (Exception error) {
                        this.wrapAndThrow(error, value, settableBeanProperty.getName(), deserializationContext);
                    }
                } else {
                    jsonParser.skipChildren();
                }

                number2++;
            }
        }
    }

    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object value) {
        jsonParser.setCurrentValue(value);
        if (!jsonParser.isExpectedStartArrayToken()) {
            return this._deserializeFromNonArray(jsonParser, deserializationContext);
        } else {
            if (super._injectables != null) {
                this.injectValues(deserializationContext, value);
            }

            SettableBeanProperty[] values = this._orderedProperties;
            int number = values.length;
            int number2 = 0;

            while (true) {
                JsonToken jsonToken = jsonParser.nextToken();
                JsonToken jsonToken2 = JsonToken.END_ARRAY;
                if (jsonToken == jsonToken2) {
                    return value;
                }

                if (number2 == number) {
                    if (!super._ignoreAllUnknown && deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
                        deserializationContext.reportWrongTokenException(this, jsonToken2, "Unexpected JSON values; expected at most %d properties (in JSON Array)", new Object[]{number});
                    }

                    do {
                        jsonParser.skipChildren();
                    } while (jsonParser.nextToken() != JsonToken.END_ARRAY);

                    return value;
                }

                SettableBeanProperty settableBeanProperty = values[number2];
                if (settableBeanProperty != null) {
                    try {
                        settableBeanProperty.deserializeAndSet(jsonParser, deserializationContext, value);
                    } catch (Exception error) {
                        this.wrapAndThrow(error, value, settableBeanProperty.getName(), deserializationContext);
                    }
                } else {
                    jsonParser.skipChildren();
                }

                number2++;
            }
        }
    }

    public Object deserializeFromObject(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return this._deserializeFromNonArray(jsonParser, deserializationContext);
    }

    public JsonDeserializer unwrappingDeserializer(NameTransformer nameTransformer) {
        return this._delegate.unwrappingDeserializer(nameTransformer);
    }

    public BeanDeserializerBase withBeanProperties(BeanPropertyMap beanPropertyMap) {
        return new BeanAsArrayDeserializer(this._delegate.withBeanProperties(beanPropertyMap), this._orderedProperties);
    }

    public BeanDeserializerBase withByNameInclusion(Set set, Set set2) {
        return new BeanAsArrayDeserializer(this._delegate.withByNameInclusion(set, set2), this._orderedProperties);
    }

    public BeanDeserializerBase withIgnoreAllUnknown(boolean flag) {
        return new BeanAsArrayDeserializer(this._delegate.withIgnoreAllUnknown(flag), this._orderedProperties);
    }

    public BeanDeserializerBase withObjectIdReader(ObjectIdReader objectIdReader) {
        return new BeanAsArrayDeserializer(this._delegate.withObjectIdReader(objectIdReader), this._orderedProperties);
    }
}
