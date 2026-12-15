package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonInclude$Include;
import com.fasterxml.jackson.annotation.JsonInclude$Value;
import com.fasterxml.jackson.core.FormatFeature;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.JsonGenerator$Feature;
import com.fasterxml.jackson.core.json.JsonWriteFeature;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.Instantiatable;
import com.fasterxml.jackson.databind.cfg.BaseSettings;
import com.fasterxml.jackson.databind.cfg.ConfigOverrides;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.introspect.SimpleMixInResolver;
import com.fasterxml.jackson.databind.jsontype.SubtypeResolver;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.util.RootNameLookup;
import java.io.Serializable;
import java.text.DateFormat;

public final class SerializationConfig extends MapperConfigBase implements Serializable {
    protected static final PrettyPrinter DEFAULT_PRETTY_PRINTER = new DefaultPrettyPrinter();
    private static final int SER_FEATURE_DEFAULTS = MapperConfig.collectFeatureDefaults(SerializationFeature.class);
    private static final long serialVersionUID = 1L;
    protected final PrettyPrinter _defaultPrettyPrinter;
    protected final FilterProvider _filterProvider;
    protected final int _formatWriteFeatures;
    protected final int _formatWriteFeaturesToChange;
    protected final int _generatorFeatures;
    protected final int _generatorFeaturesToChange;
    protected final int _serFeatures;

    private SerializationConfig(SerializationConfig serializationConfig, int number, int number2, int number3, int number4, int number5, int number6) {
        super(serializationConfig, number);
        this._serFeatures = number2;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = number3;
        this._generatorFeaturesToChange = number4;
        this._formatWriteFeatures = number5;
        this._formatWriteFeaturesToChange = number6;
    }

    public SerializationConfig(SerializationConfig serializationConfig, PrettyPrinter prettyPrinter) {
        super(serializationConfig);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = prettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    private SerializationConfig(SerializationConfig serializationConfig, PropertyName propertyName) {
        super(serializationConfig, propertyName);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    private SerializationConfig(SerializationConfig serializationConfig, BaseSettings baseSettings) {
        super(serializationConfig, baseSettings);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    public SerializationConfig(SerializationConfig serializationConfig, ContextAttributes contextAttributes) {
        super(serializationConfig, contextAttributes);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    public SerializationConfig(SerializationConfig serializationConfig, SimpleMixInResolver simpleMixInResolver) {
        super(serializationConfig, simpleMixInResolver);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    public SerializationConfig(SerializationConfig serializationConfig, SimpleMixInResolver simpleMixInResolver, RootNameLookup rootNameLookup, ConfigOverrides configOverrides) {
        this(serializationConfig, serializationConfig._subtypeResolver, simpleMixInResolver, rootNameLookup, configOverrides);
    }

    private SerializationConfig(SerializationConfig serializationConfig, SubtypeResolver subtypeResolver) {
        super(serializationConfig, subtypeResolver);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    public SerializationConfig(SerializationConfig serializationConfig, SubtypeResolver subtypeResolver, SimpleMixInResolver simpleMixInResolver, RootNameLookup rootNameLookup, ConfigOverrides configOverrides) {
        super(serializationConfig, subtypeResolver, simpleMixInResolver, rootNameLookup, configOverrides);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    private SerializationConfig(SerializationConfig serializationConfig, FilterProvider filterProvider) {
        super(serializationConfig);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    private SerializationConfig(SerializationConfig serializationConfig, Class type) {
        super(serializationConfig, type);
        this._serFeatures = serializationConfig._serFeatures;
        this._filterProvider = serializationConfig._filterProvider;
        this._defaultPrettyPrinter = serializationConfig._defaultPrettyPrinter;
        this._generatorFeatures = serializationConfig._generatorFeatures;
        this._generatorFeaturesToChange = serializationConfig._generatorFeaturesToChange;
        this._formatWriteFeatures = serializationConfig._formatWriteFeatures;
        this._formatWriteFeaturesToChange = serializationConfig._formatWriteFeaturesToChange;
    }

    public SerializationConfig(BaseSettings baseSettings, SubtypeResolver subtypeResolver, SimpleMixInResolver simpleMixInResolver, RootNameLookup rootNameLookup, ConfigOverrides configOverrides) {
        super(baseSettings, subtypeResolver, simpleMixInResolver, rootNameLookup, configOverrides);
        this._serFeatures = SER_FEATURE_DEFAULTS;
        this._filterProvider = null;
        this._defaultPrettyPrinter = DEFAULT_PRETTY_PRINTER;
        this._generatorFeatures = 0;
        this._generatorFeaturesToChange = 0;
        this._formatWriteFeatures = 0;
        this._formatWriteFeaturesToChange = 0;
    }

    private SerializationConfig _withJsonWriteFeatures(FormatFeature... value) {
        int number = this._generatorFeatures;
        int number2 = this._generatorFeaturesToChange;
        int mask = this._formatWriteFeatures;
        int number3 = this._formatWriteFeaturesToChange;
        int number4 = value.length;
        int number5 = 0;

        while (number5 < number4) {
            FormatFeature formatFeature = value[number5];
            int mask2 = formatFeature.getMask();
            int number6 = mask | mask2;
            mask2 = number3 | mask2;
            mask = number;
            number3 = number2;
            if (formatFeature instanceof JsonWriteFeature) {
                JsonGenerator$Feature feature = ((JsonWriteFeature)formatFeature).mappedFeature();
                mask = number;
                number3 = number2;
                if (feature != null) {
                    mask = feature.getMask();
                    number3 = mask | number2;
                    mask = number | mask;
                }
            }

            number5++;
            number = mask;
            number2 = number3;
            mask = number6;
            number3 = mask2;
        }

        SerializationConfig serializationConfig;
        if (this._formatWriteFeatures == mask
            && this._formatWriteFeaturesToChange == number3
            && this._generatorFeatures == number
            && this._generatorFeaturesToChange == number2) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, super._mapperFeatures, this._serFeatures, number, number2, mask, number3);
        }

        return serializationConfig;
    }

    private SerializationConfig _withoutJsonWriteFeatures(FormatFeature... value) {
        int number = this._generatorFeatures;
        int number2 = this._generatorFeaturesToChange;
        int mask = this._formatWriteFeatures;
        int number3 = this._formatWriteFeaturesToChange;
        int number4 = value.length;
        int number5 = 0;

        while (number5 < number4) {
            FormatFeature formatFeature = value[number5];
            int mask2 = formatFeature.getMask();
            int number6 = mask & ~mask2;
            mask2 = number3 | mask2;
            mask = number;
            number3 = number2;
            if (formatFeature instanceof JsonWriteFeature) {
                JsonGenerator$Feature feature = ((JsonWriteFeature)formatFeature).mappedFeature();
                mask = number;
                number3 = number2;
                if (feature != null) {
                    mask = feature.getMask();
                    number3 = mask | number2;
                    mask = ~mask & number;
                }
            }

            number5++;
            number = mask;
            number2 = number3;
            mask = number6;
            number3 = mask2;
        }

        SerializationConfig serializationConfig;
        if (this._formatWriteFeatures == mask
            && this._formatWriteFeaturesToChange == number3
            && this._generatorFeatures == number
            && this._generatorFeaturesToChange == number2) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, super._mapperFeatures, this._serFeatures, number, number2, mask, number3);
        }

        return serializationConfig;
    }

    public final SerializationConfig _withBase(BaseSettings baseSettings) {
        SerializationConfig serializationConfig;
        if (super._base == baseSettings) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, baseSettings);
        }

        return serializationConfig;
    }

    public final SerializationConfig _withMapperFeatures(int number) {
        return new SerializationConfig(
            this,
            number,
            this._serFeatures,
            this._generatorFeatures,
            this._generatorFeaturesToChange,
            this._formatWriteFeatures,
            this._formatWriteFeaturesToChange
        );
    }

    public PrettyPrinter constructDefaultPrettyPrinter() {
        PrettyPrinter prettyPrinter = this._defaultPrettyPrinter;
        PrettyPrinter prettyPrinter2 = prettyPrinter;
        if (prettyPrinter instanceof Instantiatable) {
            prettyPrinter2 = (PrettyPrinter)((Instantiatable)prettyPrinter).createInstance();
        }

        return prettyPrinter2;
    }

    public PrettyPrinter getDefaultPrettyPrinter() {
        return this._defaultPrettyPrinter;
    }

    public FilterProvider getFilterProvider() {
        return this._filterProvider;
    }

    public final int getSerializationFeatures() {
        return this._serFeatures;
    }

    public JsonInclude$Include getSerializationInclusion() {
        JsonInclude$Include defaultPropertyInclusion = this.getDefaultPropertyInclusion().getValueInclusion();
        JsonInclude$Include include = defaultPropertyInclusion;
        if (defaultPropertyInclusion == JsonInclude$Include.USE_DEFAULTS) {
            include = JsonInclude$Include.ALWAYS;
        }

        return include;
    }

    public final boolean hasSerializationFeatures(int number) {
        boolean flag = (this._serFeatures & number) == number;

        return flag;
    }

    public void initialize(JsonGenerator jsonGenerator) {
        if (SerializationFeature.INDENT_OUTPUT.enabledIn(this._serFeatures) && jsonGenerator.getPrettyPrinter() == null) {
            PrettyPrinter prettyPrinter = this.constructDefaultPrettyPrinter();
            if (prettyPrinter != null) {
                jsonGenerator.setPrettyPrinter(prettyPrinter);
            }
        }

        boolean flag = SerializationFeature.WRITE_BIGDECIMAL_AS_PLAIN.enabledIn(this._serFeatures);
        int number = this._generatorFeaturesToChange;
        if (number != 0 || flag) {
            int number2 = this._generatorFeatures;
            int mask = number;
            int number3 = number2;
            if (flag) {
                mask = JsonGenerator$Feature.WRITE_BIGDECIMAL_AS_PLAIN.getMask();
                number3 = number2 | mask;
                mask = number | mask;
            }

            jsonGenerator.overrideStdFeatures(number3, mask);
        }

        int number4 = this._formatWriteFeaturesToChange;
        if (number4 != 0) {
            jsonGenerator.overrideFormatFeatures(this._formatWriteFeatures, number4);
        }
    }

    public BeanDescription introspect(JavaType javaType) {
        return this.getClassIntrospector().forSerialization(this, javaType, this);
    }

    public final boolean isEnabled(JsonGenerator$Feature feature, JsonFactory jsonFactory) {
        if ((feature.getMask() & this._generatorFeaturesToChange) != 0) {
            int number = this._generatorFeatures;
            boolean flag = (feature.getMask() & number) != 0;

            return flag;
        } else {
            return jsonFactory.isEnabled(feature);
        }
    }

    public final boolean isEnabled(SerializationFeature serializationFeature) {
        int number = this._serFeatures;
        boolean flag = (serializationFeature.getMask() & number) != 0;

        return flag;
    }

    public boolean useRootWrapping() {
        PropertyName propertyName = super._rootName;
        return propertyName != null ? propertyName.isEmpty() ^ true : this.isEnabled(SerializationFeature.WRAP_ROOT_VALUE);
    }

    public SerializationConfig with(FormatFeature formatFeature) {
        if (formatFeature instanceof JsonWriteFeature) {
            return this._withJsonWriteFeatures(formatFeature);
        } else {
            int number = this._formatWriteFeatures | formatFeature.getMask();
            int number2 = this._formatWriteFeaturesToChange | formatFeature.getMask();
            SerializationConfig serializationConfig;
            if (this._formatWriteFeatures == number && this._formatWriteFeaturesToChange == number2) {
                serializationConfig = this;
            } else {
                serializationConfig = new SerializationConfig(
                    this, super._mapperFeatures, this._serFeatures, this._generatorFeatures, this._generatorFeaturesToChange, number, number2
                );
            }

            return serializationConfig;
        }
    }

    public SerializationConfig with(JsonGenerator$Feature feature) {
        int number = this._generatorFeatures | feature.getMask();
        int number2 = this._generatorFeaturesToChange | feature.getMask();
        SerializationConfig serializationConfig;
        if (this._generatorFeatures == number && this._generatorFeaturesToChange == number2) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this, super._mapperFeatures, this._serFeatures, number, number2, this._formatWriteFeatures, this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig with(SerializationFeature serializationFeature) {
        int number = this._serFeatures | serializationFeature.getMask();
        SerializationConfig serializationConfig;
        if (number == this._serFeatures) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this,
                super._mapperFeatures,
                number,
                this._generatorFeatures,
                this._generatorFeaturesToChange,
                this._formatWriteFeatures,
                this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig with(SerializationFeature serializationFeature, SerializationFeature... value) {
        int number = this._serFeatures;
        int mask = serializationFeature.getMask();
        int number2 = value.length;
        int number3 = 0;

        for (number = mask | number; number3 < number2; number3++) {
            number |= value[number3].getMask();
        }

        SerializationConfig serializationConfig;
        if (number == this._serFeatures) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this,
                super._mapperFeatures,
                number,
                this._generatorFeatures,
                this._generatorFeaturesToChange,
                this._formatWriteFeatures,
                this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig with(ContextAttributes contextAttributes) {
        SerializationConfig serializationConfig;
        if (contextAttributes == super._attributes) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, contextAttributes);
        }

        return serializationConfig;
    }

    public SerializationConfig with(SubtypeResolver subtypeResolver) {
        SerializationConfig serializationConfig;
        if (subtypeResolver == super._subtypeResolver) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, subtypeResolver);
        }

        return serializationConfig;
    }

    public SerializationConfig with(DateFormat dateFormat) {
        SerializationConfig serializationConfig = (SerializationConfig)super.with(dateFormat);
        return dateFormat == null ? serializationConfig.with(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS) : serializationConfig.without(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public SerializationConfig withDefaultPrettyPrinter(PrettyPrinter prettyPrinter) {
        SerializationConfig serializationConfig;
        if (this._defaultPrettyPrinter == prettyPrinter) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, prettyPrinter);
        }

        return serializationConfig;
    }

    public SerializationConfig withFeatures(FormatFeature... value) {
        int number = value.length;
        int number2 = 0;
        if (number > 0 && value[0] instanceof JsonWriteFeature) {
            return this._withJsonWriteFeatures(value);
        } else {
            int number3 = this._formatWriteFeatures;
            number = this._formatWriteFeaturesToChange;

            for (int index = value.length; number2 < index; number2++) {
                int number4 = value[number2].getMask();
                number3 |= number4;
                number |= number4;
            }

            SerializationConfig serializationConfig;
            if (this._formatWriteFeatures == number3 && this._formatWriteFeaturesToChange == number) {
                serializationConfig = this;
            } else {
                serializationConfig = new SerializationConfig(
                    this, super._mapperFeatures, this._serFeatures, this._generatorFeatures, this._generatorFeaturesToChange, number3, number
                );
            }

            return serializationConfig;
        }
    }

    public SerializationConfig withFeatures(JsonGenerator$Feature... value) {
        int number = this._generatorFeatures;
        int number2 = this._generatorFeaturesToChange;
        int number3 = value.length;

        for (int index = 0; index < number3; index++) {
            int number4 = value[index].getMask();
            number |= number4;
            number2 |= number4;
        }

        SerializationConfig serializationConfig;
        if (this._generatorFeatures == number && this._generatorFeaturesToChange == number2) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this, super._mapperFeatures, this._serFeatures, number, number2, this._formatWriteFeatures, this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig withFeatures(SerializationFeature... value) {
        int number = this._serFeatures;
        int number2 = value.length;

        for (int index = 0; index < number2; index++) {
            number |= value[index].getMask();
        }

        SerializationConfig serializationConfig;
        if (number == this._serFeatures) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this,
                super._mapperFeatures,
                number,
                this._generatorFeatures,
                this._generatorFeaturesToChange,
                this._formatWriteFeatures,
                this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig withFilters(FilterProvider filterProvider) {
        SerializationConfig serializationConfig;
        if (filterProvider == this._filterProvider) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, filterProvider);
        }

        return serializationConfig;
    }

    public SerializationConfig withPropertyInclusion(JsonInclude$Value value) {
        super._configOverrides.setDefaultInclusion(value);
        return this;
    }

    public SerializationConfig withRootName(PropertyName propertyName) {
        if (propertyName == null) {
            if (super._rootName == null) {
                return this;
            }
        } else if (propertyName.equals(super._rootName)) {
            return this;
        }

        return new SerializationConfig(this, propertyName);
    }

    public SerializationConfig withView(Class type) {
        SerializationConfig serializationConfig;
        if (super._view == type) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(this, type);
        }

        return serializationConfig;
    }

    public SerializationConfig without(FormatFeature formatFeature) {
        if (formatFeature instanceof JsonWriteFeature) {
            return this._withoutJsonWriteFeatures(formatFeature);
        } else {
            int number = this._formatWriteFeatures & ~formatFeature.getMask();
            int number2 = this._formatWriteFeaturesToChange | formatFeature.getMask();
            SerializationConfig serializationConfig;
            if (this._formatWriteFeatures == number && this._formatWriteFeaturesToChange == number2) {
                serializationConfig = this;
            } else {
                serializationConfig = new SerializationConfig(
                    this, super._mapperFeatures, this._serFeatures, this._generatorFeatures, this._generatorFeaturesToChange, number, number2
                );
            }

            return serializationConfig;
        }
    }

    public SerializationConfig without(JsonGenerator$Feature feature) {
        int number = this._generatorFeatures & ~feature.getMask();
        int number2 = this._generatorFeaturesToChange | feature.getMask();
        SerializationConfig serializationConfig;
        if (this._generatorFeatures == number && this._generatorFeaturesToChange == number2) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this, super._mapperFeatures, this._serFeatures, number, number2, this._formatWriteFeatures, this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig without(SerializationFeature serializationFeature) {
        int number = this._serFeatures & ~serializationFeature.getMask();
        SerializationConfig serializationConfig;
        if (number == this._serFeatures) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this,
                super._mapperFeatures,
                number,
                this._generatorFeatures,
                this._generatorFeaturesToChange,
                this._formatWriteFeatures,
                this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig without(SerializationFeature serializationFeature, SerializationFeature... value) {
        int number = this._serFeatures;
        int mask = serializationFeature.getMask();
        int number2 = value.length;
        int number3 = 0;

        for (number = ~mask & number; number3 < number2; number3++) {
            number &= ~value[number3].getMask();
        }

        SerializationConfig serializationConfig;
        if (number == this._serFeatures) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this,
                super._mapperFeatures,
                number,
                this._generatorFeatures,
                this._generatorFeaturesToChange,
                this._formatWriteFeatures,
                this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig withoutFeatures(FormatFeature... value) {
        int number = value.length;
        int number2 = 0;
        if (number > 0 && value[0] instanceof JsonWriteFeature) {
            return this._withoutJsonWriteFeatures(value);
        } else {
            int number3 = this._formatWriteFeatures;
            number = this._formatWriteFeaturesToChange;

            for (int index = value.length; number2 < index; number2++) {
                int number4 = value[number2].getMask();
                number3 &= ~number4;
                number |= number4;
            }

            SerializationConfig serializationConfig;
            if (this._formatWriteFeatures == number3 && this._formatWriteFeaturesToChange == number) {
                serializationConfig = this;
            } else {
                serializationConfig = new SerializationConfig(
                    this, super._mapperFeatures, this._serFeatures, this._generatorFeatures, this._generatorFeaturesToChange, number3, number
                );
            }

            return serializationConfig;
        }
    }

    public SerializationConfig withoutFeatures(JsonGenerator$Feature... value) {
        int number = this._generatorFeatures;
        int number2 = this._generatorFeaturesToChange;
        int number3 = value.length;

        for (int index = 0; index < number3; index++) {
            int number4 = value[index].getMask();
            number &= ~number4;
            number2 |= number4;
        }

        SerializationConfig serializationConfig;
        if (this._generatorFeatures == number && this._generatorFeaturesToChange == number2) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this, super._mapperFeatures, this._serFeatures, number, number2, this._formatWriteFeatures, this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }

    public SerializationConfig withoutFeatures(SerializationFeature... value) {
        int number = this._serFeatures;
        int number2 = value.length;

        for (int index = 0; index < number2; index++) {
            number &= ~value[index].getMask();
        }

        SerializationConfig serializationConfig;
        if (number == this._serFeatures) {
            serializationConfig = this;
        } else {
            serializationConfig = new SerializationConfig(
                this,
                super._mapperFeatures,
                number,
                this._generatorFeatures,
                this._generatorFeaturesToChange,
                this._formatWriteFeatures,
                this._formatWriteFeaturesToChange
            );
        }

        return serializationConfig;
    }
}
