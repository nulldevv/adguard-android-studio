package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.format.InputAccessor$Std;
import java.io.InputStream;
import java.util.Collection;

public class DataFormatDetector {
    public static final int DEFAULT_MAX_INPUT_LOOKAHEAD = 64;
    protected final JsonFactory[] _detectors;
    protected final int _maxInputLookahead;
    protected final MatchStrength _minimalMatch;
    protected final MatchStrength _optimalMatch;

    public DataFormatDetector(Collection collection) {
        this((JsonFactory[])collection.toArray(new JsonFactory[0]));
    }

    public DataFormatDetector(JsonFactory... value) {
        this(value, MatchStrength.SOLID_MATCH, MatchStrength.WEAK_MATCH, 64);
    }

    private DataFormatDetector(JsonFactory[] values, MatchStrength matchStrength, MatchStrength matchStrength2, int number) {
        this._detectors = values;
        this._optimalMatch = matchStrength;
        this._minimalMatch = matchStrength2;
        this._maxInputLookahead = number;
    }

    private DataFormatMatcher _findFormat(InputAccessor$Std std) {
        JsonFactory[] values = this._detectors;
        int number = values.length;
        JsonFactory jsonFactory = null;
        int number2 = 0;
        MatchStrength matchStrength = null;

        JsonFactory jsonFactory2;
        MatchStrength matchStrength2;
        while (true) {
            jsonFactory2 = jsonFactory;
            matchStrength2 = matchStrength;
            if (number2 >= number) {
                break;
            }

            JsonFactory jsonFactory3 = values[number2];
            std.reset();
            MatchStrength matchStrength3 = jsonFactory3.hasFormat(std);
            JsonFactory jsonFactory4 = jsonFactory;
            matchStrength2 = matchStrength;
            if (matchStrength3 != null) {
                if (matchStrength3.ordinal() < this._minimalMatch.ordinal()) {
                    jsonFactory4 = jsonFactory;
                    matchStrength2 = matchStrength;
                } else if (jsonFactory != null && matchStrength.ordinal() >= matchStrength3.ordinal()) {
                    jsonFactory4 = jsonFactory;
                    matchStrength2 = matchStrength;
                } else {
                    if (matchStrength3.ordinal() >= this._optimalMatch.ordinal()) {
                        matchStrength2 = matchStrength3;
                        jsonFactory2 = jsonFactory3;
                        break;
                    }

                    matchStrength2 = matchStrength3;
                    jsonFactory4 = jsonFactory3;
                }
            }

            number2++;
            jsonFactory = jsonFactory4;
            matchStrength = matchStrength2;
        }

        return std.createMatcher(jsonFactory2, matchStrength2);
    }

    public DataFormatMatcher findFormat(InputStream inputStream) {
        return this._findFormat(new InputAccessor$Std(inputStream, new byte[this._maxInputLookahead]));
    }

    public DataFormatMatcher findFormat(byte[] bytes) {
        return this._findFormat(new InputAccessor$Std(bytes));
    }

    public DataFormatMatcher findFormat(byte[] bytes, int number, int number2) {
        return this._findFormat(new InputAccessor$Std(bytes, number, number2));
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append('[');
        JsonFactory[] values = this._detectors;
        int number = values.length;
        if (number > 0) {
            builder.append(values[0].getFormatName());

            for (int index = 1; index < number; index++) {
                builder.append(", ");
                builder.append(this._detectors[index].getFormatName());
            }
        }

        builder.append(']');
        return builder.toString();
    }

    public DataFormatDetector withMaxInputLookahead(int number) {
        return number == this._maxInputLookahead ? this : new DataFormatDetector(this._detectors, this._optimalMatch, this._minimalMatch, number);
    }

    public DataFormatDetector withMinimalMatch(MatchStrength matchStrength) {
        return matchStrength == this._minimalMatch ? this : new DataFormatDetector(this._detectors, this._optimalMatch, matchStrength, this._maxInputLookahead);
    }

    public DataFormatDetector withOptimalMatch(MatchStrength matchStrength) {
        return matchStrength == this._optimalMatch ? this : new DataFormatDetector(this._detectors, matchStrength, this._minimalMatch, this._maxInputLookahead);
    }
}
