package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.AbstractTypeResolver;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.deser.KeyDeserializers;
import com.fasterxml.jackson.databind.deser.ValueInstantiators;
import com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.ArrayIterator;
import java.io.Serializable;

public class DeserializerFactoryConfig implements Serializable {
    protected static final KeyDeserializers[] DEFAULT_KEY_DESERIALIZERS = new KeyDeserializers[]{new StdKeyDeserializers()};
    protected static final AbstractTypeResolver[] NO_ABSTRACT_TYPE_RESOLVERS = new AbstractTypeResolver[0];
    protected static final Deserializers[] NO_DESERIALIZERS = new Deserializers[0];
    protected static final BeanDeserializerModifier[] NO_MODIFIERS = new BeanDeserializerModifier[0];
    protected static final ValueInstantiators[] NO_VALUE_INSTANTIATORS = new ValueInstantiators[0];
    private static final long serialVersionUID = 1L;
    protected final AbstractTypeResolver[] _abstractTypeResolvers;
    protected final Deserializers[] _additionalDeserializers;
    protected final KeyDeserializers[] _additionalKeyDeserializers;
    protected final BeanDeserializerModifier[] _modifiers;
    protected final ValueInstantiators[] _valueInstantiators;

    public DeserializerFactoryConfig() {
        this(null, null, null, null, null);
    }

    public DeserializerFactoryConfig(
        Deserializers[] var1, KeyDeserializers[] var2, BeanDeserializerModifier[] var3, AbstractTypeResolver[] var4, ValueInstantiators[] var5
    ) {
        Deserializers[] var6 = var1;
        if (var1 == null) {
            var6 = NO_DESERIALIZERS;
        }

        this._additionalDeserializers = var6;
        KeyDeserializers[] var7 = var2;
        if (var2 == null) {
            var7 = DEFAULT_KEY_DESERIALIZERS;
        }

        this._additionalKeyDeserializers = var7;
        BeanDeserializerModifier[] var8 = var3;
        if (var3 == null) {
            var8 = NO_MODIFIERS;
        }

        this._modifiers = var8;
        AbstractTypeResolver[] var9 = var4;
        if (var4 == null) {
            var9 = NO_ABSTRACT_TYPE_RESOLVERS;
        }

        this._abstractTypeResolvers = var9;
        ValueInstantiators[] var10 = var5;
        if (var5 == null) {
            var10 = NO_VALUE_INSTANTIATORS;
        }

        this._valueInstantiators = var10;
    }

    public Iterable abstractTypeResolvers() {
        return new ArrayIterator(this._abstractTypeResolvers);
    }

    public Iterable deserializerModifiers() {
        return new ArrayIterator(this._modifiers);
    }

    public Iterable deserializers() {
        return new ArrayIterator(this._additionalDeserializers);
    }

    public boolean hasAbstractTypeResolvers() {
        boolean flag = this._abstractTypeResolvers.length > 0;

        return flag;
    }

    public boolean hasDeserializerModifiers() {
        boolean flag = this._modifiers.length > 0;

        return flag;
    }

    public boolean hasDeserializers() {
        boolean flag = this._additionalDeserializers.length > 0;

        return flag;
    }

    public boolean hasKeyDeserializers() {
        boolean flag = this._additionalKeyDeserializers.length > 0;

        return flag;
    }

    public boolean hasValueInstantiators() {
        boolean flag = this._valueInstantiators.length > 0;

        return flag;
    }

    public Iterable keyDeserializers() {
        return new ArrayIterator(this._additionalKeyDeserializers);
    }

    public Iterable valueInstantiators() {
        return new ArrayIterator(this._valueInstantiators);
    }

    public DeserializerFactoryConfig withAbstractTypeResolver(AbstractTypeResolver abstractTypeResolver) {
        if (abstractTypeResolver != null) {
            AbstractTypeResolver[] values = (AbstractTypeResolver[])ArrayBuilders.insertInListNoDup(this._abstractTypeResolvers, abstractTypeResolver);
            return new DeserializerFactoryConfig(
                this._additionalDeserializers, this._additionalKeyDeserializers, this._modifiers, values, this._valueInstantiators
            );
        } else {
            throw new IllegalArgumentException("Cannot pass null resolver");
        }
    }

    public DeserializerFactoryConfig withAdditionalDeserializers(Deserializers deserializers) {
        if (deserializers != null) {
            return new DeserializerFactoryConfig(
                (Deserializers[])ArrayBuilders.insertInListNoDup(this._additionalDeserializers, deserializers),
                this._additionalKeyDeserializers,
                this._modifiers,
                this._abstractTypeResolvers,
                this._valueInstantiators
            );
        } else {
            throw new IllegalArgumentException("Cannot pass null Deserializers");
        }
    }

    public DeserializerFactoryConfig withAdditionalKeyDeserializers(KeyDeserializers keyDeserializers) {
        if (keyDeserializers != null) {
            KeyDeserializers[] values = (KeyDeserializers[])ArrayBuilders.insertInListNoDup(this._additionalKeyDeserializers, keyDeserializers);
            return new DeserializerFactoryConfig(this._additionalDeserializers, values, this._modifiers, this._abstractTypeResolvers, this._valueInstantiators);
        } else {
            throw new IllegalArgumentException("Cannot pass null KeyDeserializers");
        }
    }

    public DeserializerFactoryConfig withDeserializerModifier(BeanDeserializerModifier beanDeserializerModifier) {
        if (beanDeserializerModifier != null) {
            BeanDeserializerModifier[] values = (BeanDeserializerModifier[])ArrayBuilders.insertInListNoDup(this._modifiers, beanDeserializerModifier);
            return new DeserializerFactoryConfig(
                this._additionalDeserializers, this._additionalKeyDeserializers, values, this._abstractTypeResolvers, this._valueInstantiators
            );
        } else {
            throw new IllegalArgumentException("Cannot pass null modifier");
        }
    }

    public DeserializerFactoryConfig withValueInstantiators(ValueInstantiators valueInstantiators) {
        if (valueInstantiators != null) {
            ValueInstantiators[] values = (ValueInstantiators[])ArrayBuilders.insertInListNoDup(this._valueInstantiators, valueInstantiators);
            return new DeserializerFactoryConfig(
                this._additionalDeserializers, this._additionalKeyDeserializers, this._modifiers, this._abstractTypeResolvers, values
            );
        } else {
            throw new IllegalArgumentException("Cannot pass null resolver");
        }
    }
}
