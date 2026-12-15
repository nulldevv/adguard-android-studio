package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.format.MatchStrength;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader;
import com.fasterxml.jackson.databind.deser.DataFormatReaders$Match;
import java.io.InputStream;
import java.util.Collection;

public class DataFormatReaders {
    public static final int DEFAULT_MAX_INPUT_LOOKAHEAD = 64;
    protected final int _maxInputLookahead;
    protected final MatchStrength _minimalMatch;
    protected final MatchStrength _optimalMatch;
    protected final ObjectReader[] _readers;

    public DataFormatReaders(Collection collection) {
        this((ObjectReader[])collection.toArray(new ObjectReader[collection.size()]));
    }

    public DataFormatReaders(ObjectReader... value) {
        this(value, MatchStrength.SOLID_MATCH, MatchStrength.WEAK_MATCH, 64);
    }

    private DataFormatReaders(ObjectReader[] values, MatchStrength matchStrength, MatchStrength matchStrength2, int number) {
        this._readers = values;
        this._optimalMatch = matchStrength;
        this._minimalMatch = matchStrength2;
        this._maxInputLookahead = number;
    }

    private DataFormatReaders$Match _findFormat(DataFormatReaders$AccessorForReader accessorForReader) {
        ObjectReader[] values = this._readers;
        int number = values.length;
        ObjectReader objectReader = null;
        int number2 = 0;
        MatchStrength matchStrength = null;

        ObjectReader objectReader2;
        MatchStrength matchStrength2;
        while (true) {
            objectReader2 = objectReader;
            matchStrength2 = matchStrength;
            if (number2 >= number) {
                break;
            }

            ObjectReader objectReader3 = values[number2];
            accessorForReader.reset();
            MatchStrength factory = objectReader3.getFactory().hasFormat(accessorForReader);
            ObjectReader objectReader4 = objectReader;
            matchStrength2 = matchStrength;
            if (factory != null) {
                if (factory.ordinal() < this._minimalMatch.ordinal()) {
                    objectReader4 = objectReader;
                    matchStrength2 = matchStrength;
                } else if (objectReader != null && matchStrength.ordinal() >= factory.ordinal()) {
                    objectReader4 = objectReader;
                    matchStrength2 = matchStrength;
                } else {
                    if (factory.ordinal() >= this._optimalMatch.ordinal()) {
                        matchStrength2 = factory;
                        objectReader2 = objectReader3;
                        break;
                    }

                    objectReader4 = objectReader3;
                    matchStrength2 = factory;
                }
            }

            number2++;
            objectReader = objectReader4;
            matchStrength = matchStrength2;
        }

        return accessorForReader.createMatcher(objectReader2, matchStrength2);
    }

    public DataFormatReaders$Match findFormat(InputStream inputStream) {
        return this._findFormat(new DataFormatReaders$AccessorForReader(inputStream, new byte[this._maxInputLookahead]));
    }

    public DataFormatReaders$Match findFormat(byte[] bytes) {
        return this._findFormat(new DataFormatReaders$AccessorForReader(bytes));
    }

    public DataFormatReaders$Match findFormat(byte[] bytes, int number, int number2) {
        return this._findFormat(new DataFormatReaders$AccessorForReader(bytes, number, number2));
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append('[');
        ObjectReader[] values = this._readers;
        int number = values.length;
        if (number > 0) {
            builder.append(values[0].getFactory().getFormatName());

            for (int index = 1; index < number; index++) {
                builder.append(", ");
                builder.append(this._readers[index].getFactory().getFormatName());
            }
        }

        builder.append(']');
        return builder.toString();
    }

    public DataFormatReaders with(DeserializationConfig deserializationConfig) {
        int number = this._readers.length;
        ObjectReader[] values = new ObjectReader[number];

        for (int index = 0; index < number; index++) {
            values[index] = this._readers[index].with(deserializationConfig);
        }

        return new DataFormatReaders(values, this._optimalMatch, this._minimalMatch, this._maxInputLookahead);
    }

    public DataFormatReaders with(ObjectReader[] values) {
        return new DataFormatReaders(values, this._optimalMatch, this._minimalMatch, this._maxInputLookahead);
    }

    public DataFormatReaders withMaxInputLookahead(int number) {
        return number == this._maxInputLookahead ? this : new DataFormatReaders(this._readers, this._optimalMatch, this._minimalMatch, number);
    }

    public DataFormatReaders withMinimalMatch(MatchStrength matchStrength) {
        return matchStrength == this._minimalMatch ? this : new DataFormatReaders(this._readers, this._optimalMatch, matchStrength, this._maxInputLookahead);
    }

    public DataFormatReaders withOptimalMatch(MatchStrength matchStrength) {
        return matchStrength == this._optimalMatch ? this : new DataFormatReaders(this._readers, matchStrength, this._minimalMatch, this._maxInputLookahead);
    }

    public DataFormatReaders withType(JavaType javaType) {
        int number = this._readers.length;
        ObjectReader[] values = new ObjectReader[number];

        for (int index = 0; index < number; index++) {
            values[index] = this._readers[index].forType(javaType);
        }

        return new DataFormatReaders(values, this._optimalMatch, this._minimalMatch, this._maxInputLookahead);
    }
}
