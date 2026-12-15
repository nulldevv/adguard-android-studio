package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializer;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.util.Set;

public class ThrowableDeserializer extends BeanDeserializer {
    protected static final String PROP_NAME_MESSAGE = "message";
    private static final long serialVersionUID = 1L;

    public ThrowableDeserializer(BeanDeserializer beanDeserializer) {
        super(beanDeserializer);
        super._vanillaProcessing = false;
    }

    public ThrowableDeserializer(BeanDeserializer beanDeserializer, NameTransformer nameTransformer) {
        super(beanDeserializer, nameTransformer);
    }

    public Object deserializeFromObject(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (super._propertyBasedCreator != null) {
            return this._deserializeUsingPropertyBased(jsonParser, deserializationContext);
        } else {
            JsonDeserializer jsonDeserializer = super._delegateDeserializer;
            if (jsonDeserializer != null) {
                return super._valueInstantiator.createUsingDelegate(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
            } else {
                boolean flag = super._beanType.isAbstract();
                byte octet = 0;
                if (flag) {
                    return deserializationContext.handleMissingInstantiator(
                        this.handledType(), this.getValueInstantiator(), jsonParser, "abstract type (need to add/enable type information?)", new Object[0]
                    );
                } else {
                    boolean flag2 = super._valueInstantiator.canCreateFromString();
                    flag = super._valueInstantiator.canCreateUsingDefault();
                    if (!flag2 && !flag) {
                        return deserializationContext.handleMissingInstantiator(
                            this.handledType(),
                            this.getValueInstantiator(),
                            jsonParser,
                            "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator",
                            new Object[0]
                        );
                    } else {
                        int number = 0;
                        Object value = null;
                        Object[] items = null;

                        while (!jsonParser.hasToken(JsonToken.END_OBJECT)) {
                            String text = jsonParser.currentName();
                            SettableBeanProperty settableBeanProperty = super._beanProperties.find(text);
                            jsonParser.nextToken();
                            int number2;
                            Object[] items2;
                            if (settableBeanProperty != null) {
                                if (value != null) {
                                    settableBeanProperty.deserializeAndSet(jsonParser, deserializationContext, value);
                                    items2 = items;
                                    number2 = number;
                                } else {
                                    items2 = items;
                                    if (items == null) {
                                        number2 = super._beanProperties.size();
                                        items2 = new Object[number2 + number2];
                                    }

                                    items2[number] = settableBeanProperty;
                                    number2 = number + 2;
                                    items2[number + 1] = settableBeanProperty.deserialize(jsonParser, deserializationContext);
                                }
                            } else if ("message".equals(text) && flag2) {
                                Object value2 = super._valueInstantiator.createFromString(deserializationContext, jsonParser.getValueAsString());
                                value = value2;
                                items2 = items;
                                number2 = number;
                                if (items != null) {
                                    for (byte octet2 = 0; octet2 < number; octet2 += 2) {
                                        ((SettableBeanProperty)items[octet2]).set(value2, items[octet2 + 1]);
                                    }

                                    items2 = null;
                                    value = value2;
                                    number2 = number;
                                }
                            } else {
                                Set set = super._ignorableProps;
                                if (set != null && set.contains(text)) {
                                    jsonParser.skipChildren();
                                    items2 = items;
                                    number2 = number;
                                } else {
                                    SettableAnyProperty settableAnyProperty = super._anySetter;
                                    if (settableAnyProperty != null) {
                                        settableAnyProperty.deserializeAndSet(jsonParser, deserializationContext, value, text);
                                        items2 = items;
                                        number2 = number;
                                    } else {
                                        this.handleUnknownProperty(jsonParser, deserializationContext, value, text);
                                        number2 = number;
                                        items2 = items;
                                    }
                                }
                            }

                            jsonParser.nextToken();
                            items = items2;
                            number = number2;
                        }

                        Object value3 = value;
                        if (value == null) {
                            if (flag2) {
                                value3 = super._valueInstantiator.createFromString(deserializationContext, null);
                            } else {
                                value3 = super._valueInstantiator.createUsingDefault(deserializationContext);
                            }

                            Object value4 = value3;
                            value3 = value3;
                            if (items != null) {
                                byte octet3 = octet;

                                while (true) {
                                    value3 = value4;
                                    if (octet3 >= number) {
                                        break;
                                    }

                                    ((SettableBeanProperty)items[octet3]).set(value4, items[octet3 + 1]);
                                    octet3 += 2;
                                }
                            }
                        }

                        return value3;
                    }
                }
            }
        }
    }

    public JsonDeserializer unwrappingDeserializer(NameTransformer nameTransformer) {
        return this.getClass() != ThrowableDeserializer.class ? this : new ThrowableDeserializer(this, nameTransformer);
    }
}
