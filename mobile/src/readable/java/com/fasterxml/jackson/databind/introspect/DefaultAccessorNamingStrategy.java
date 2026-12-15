package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$BaseNameValidator;

public class DefaultAccessorNamingStrategy extends AccessorNamingStrategy {
    protected final DefaultAccessorNamingStrategy$BaseNameValidator _baseNameValidator;
    protected final MapperConfig _config;
    protected final AnnotatedClass _forClass;
    protected final String _getterPrefix;
    protected final String _isGetterPrefix;
    protected final String _mutatorPrefix;
    protected final boolean _stdBeanNaming;

    public DefaultAccessorNamingStrategy(MapperConfig mapperConfig, AnnotatedClass annotatedClass, String text, String text2, String text3, DefaultAccessorNamingStrategy$BaseNameValidator baseNameValidator) {
        this._config = mapperConfig;
        this._forClass = annotatedClass;
        this._stdBeanNaming = mapperConfig.isEnabled(MapperFeature.USE_STD_BEAN_NAMING);
        this._mutatorPrefix = text;
        this._getterPrefix = text2;
        this._isGetterPrefix = text3;
        this._baseNameValidator = baseNameValidator;
    }

    public boolean _isCglibGetCallbacks(AnnotatedMethod annotatedMethod) {
        Class rawType = annotatedMethod.getRawType();
        boolean flag = rawType.isArray();
        boolean flag2 = false;
        boolean flag3 = flag2;
        if (flag) {
            String componentType = rawType.getComponentType().getName();
            flag3 = flag2;
            if (componentType.contains(".cglib")) {
                if (!componentType.startsWith("net.sf.cglib") && !componentType.startsWith("org.hibernate.repackage.cglib") && !componentType.startsWith("org.springframework.cglib")) {
                    return flag2;
                }

                flag3 = true;
            }
        }

        return flag3;
    }

    public boolean _isGroovyMetaClassGetter(AnnotatedMethod annotatedMethod) {
        return annotatedMethod.getRawType().getName().startsWith("groovy.lang");
    }

    public String findNameForIsGetter(AnnotatedMethod annotatedMethod, String text) {
        if (this._isGetterPrefix != null) {
            Class rawType = annotatedMethod.getRawType();
            if ((rawType == Boolean.class || rawType == boolean.class) && text.startsWith(this._isGetterPrefix)) {
                String text2;
                if (this._stdBeanNaming) {
                    text2 = this.stdManglePropertyName(text, 2);
                } else {
                    text2 = this.legacyManglePropertyName(text, 2);
                }

                return text2;
            }
        }

        return null;
    }

    public String findNameForMutator(AnnotatedMethod annotatedMethod, String text) {
        String text2 = this._mutatorPrefix;
        if (text2 != null && text.startsWith(text2)) {
            String text3;
            if (this._stdBeanNaming) {
                text3 = this.stdManglePropertyName(text, this._mutatorPrefix.length());
            } else {
                text3 = this.legacyManglePropertyName(text, this._mutatorPrefix.length());
            }

            return text3;
        } else {
            return null;
        }
    }

    public String findNameForRegularGetter(AnnotatedMethod annotatedMethod, String text) {
        String text2 = this._getterPrefix;
        if (text2 != null && text.startsWith(text2)) {
            if ("getCallbacks".equals(text)) {
                if (this._isCglibGetCallbacks(annotatedMethod)) {
                    return null;
                }
            } else if ("getMetaClass".equals(text) && this._isGroovyMetaClassGetter(annotatedMethod)) {
                return null;
            }

            String text3;
            if (this._stdBeanNaming) {
                text3 = this.stdManglePropertyName(text, this._getterPrefix.length());
            } else {
                text3 = this.legacyManglePropertyName(text, this._getterPrefix.length());
            }

            return text3;
        } else {
            return null;
        }
    }

    public String legacyManglePropertyName(String text, int number) {
        int number2 = text.length();
        if (number2 == number) {
            return null;
        } else {
            char character = text.charAt(number);
            DefaultAccessorNamingStrategy$BaseNameValidator baseNameValidator = this._baseNameValidator;
            if (baseNameValidator != null && !baseNameValidator.accept(character, text, number)) {
                return null;
            } else {
                char character2 = Character.toLowerCase(character);
                if (character == character2) {
                    return text.substring(number);
                } else {
                    StringBuilder builder = new StringBuilder(number2 - number);
                    builder.append(character2);

                    while (++number < number2) {
                        character = text.charAt(number);
                        character2 = Character.toLowerCase(character);
                        if (character == character2) {
                            builder.append(text, number, number2);
                            break;
                        }

                        builder.append(character2);
                    }

                    return builder.toString();
                }
            }
        }
    }

    public String modifyFieldName(AnnotatedField annotatedField, String text) {
        return text;
    }

    public String stdManglePropertyName(String text, int number) {
        int number2 = text.length();
        if (number2 == number) {
            return null;
        } else {
            char character = text.charAt(number);
            DefaultAccessorNamingStrategy$BaseNameValidator baseNameValidator = this._baseNameValidator;
            if (baseNameValidator != null && !baseNameValidator.accept(character, text, number)) {
                return null;
            } else {
                char character2 = Character.toLowerCase(character);
                if (character == character2) {
                    return text.substring(number);
                } else {
                    int number3 = number + 1;
                    if (number3 < number2 && Character.isUpperCase(text.charAt(number3))) {
                        return text.substring(number);
                    } else {
                        StringBuilder builder = new StringBuilder(number2 - number);
                        builder.append(character2);
                        builder.append(text, number3, number2);
                        return builder.toString();
                    }
                }
            }
        }
    }
}
