package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.NumberInput;

public class JsonPointer {
    protected static final JsonPointer EMPTY = new JsonPointer();
    public static final char SEPARATOR = '/';
    protected final String _asString;
    protected volatile JsonPointer _head;
    protected final int _matchingElementIndex;
    protected final String _matchingPropertyName;
    protected final JsonPointer _nextSegment;

    public JsonPointer() {
        this._nextSegment = null;
        this._matchingPropertyName = "";
        this._matchingElementIndex = -1;
        this._asString = "";
    }

    public JsonPointer(String text, String text2, int number, JsonPointer jsonPointer) {
        this._asString = text;
        this._nextSegment = jsonPointer;
        this._matchingPropertyName = text2;
        this._matchingElementIndex = number;
    }

    public JsonPointer(String text, String text2, JsonPointer jsonPointer) {
        this._asString = text;
        this._nextSegment = jsonPointer;
        this._matchingPropertyName = text2;
        this._matchingElementIndex = _parseIndex(text2);
    }

    private static void _appendEscape(StringBuilder builder, char character) {
        if (character == '0') {
            character = '~';
        } else if (character == '1') {
            character = '/';
        } else {
            builder.append('~');
        }

        builder.append(character);
    }

    private static void _appendEscaped(StringBuilder builder, String text) {
        int number = text.length();

        for (int index = 0; index < number; index++) {
            char character = text.charAt(index);
            if (character == '/') {
                builder.append("~1");
            } else if (character == '~') {
                builder.append("~0");
            } else {
                builder.append(character);
            }
        }
    }

    private static String _fullPath(JsonPointer jsonPointer, String text) {
        if (jsonPointer == null) {
            StringBuilder builder = new StringBuilder(text.length() + 1);
            builder.append('/');
            _appendEscaped(builder, text);
            return builder.toString();
        } else {
            String text2 = jsonPointer._asString;
            StringBuilder builder2 = new StringBuilder(text.length() + 1 + text2.length());
            builder2.append('/');
            _appendEscaped(builder2, text);
            builder2.append(text2);
            return builder2.toString();
        }
    }

    private static final int _parseIndex(String text) {
        int number = text.length();
        byte octet = -1;
        if (number != 0 && number <= 10) {
            char character = text.charAt(0);
            int number2 = 1;
            if (character <= '0') {
                byte octet2 = octet;
                if (number == 1) {
                    octet2 = octet;
                    if (character == '0') {
                        octet2 = 0;
                    }
                }

                return octet2;
            } else if (character > '9') {
                return -1;
            } else {
                while (number2 < number) {
                    char character2 = text.charAt(number2);
                    if (character2 > '9' || character2 < '0') {
                        return -1;
                    }

                    number2++;
                }

                return number == 10 && NumberInput.parseLong(text) > 2147483647L ? -1 : NumberInput.parseInt(text);
            }
        } else {
            return -1;
        }
    }

    public static JsonPointer _parseQuotedTail(String text, int number) {
        int number2 = text.length();
        StringBuilder builder = new StringBuilder(Math.max(16, number2));
        if (number > 2) {
            builder.append(text, 1, number - 1);
        }

        int number3 = number + 1;
        _appendEscape(builder, text.charAt(number));
        number = number3;

        while (number < number2) {
            char character = text.charAt(number);
            if (character == '/') {
                return new JsonPointer(text, builder.toString(), _parseTail(text.substring(number)));
            }

            number3 = number + 1;
            if (character == '~' && number3 < number2) {
                number += 2;
                _appendEscape(builder, text.charAt(number3));
            } else {
                builder.append(character);
                number = number3;
            }
        }

        return new JsonPointer(text, builder.toString(), EMPTY);
    }

    public static JsonPointer _parseTail(String text) {
        int number = text.length();
        int number2 = 1;

        while (number2 < number) {
            char character = text.charAt(number2);
            if (character == '/') {
                return new JsonPointer(text, text.substring(1, number2), _parseTail(text.substring(number2)));
            }

            int number3 = number2 + 1;
            number2 = number3;
            if (character == '~') {
                number2 = number3;
                if (number3 < number) {
                    return _parseQuotedTail(text, number3);
                }
            }
        }

        return new JsonPointer(text, text.substring(1), EMPTY);
    }

    public static JsonPointer compile(String text) {
        if (text != null && text.length() != 0) {
            if (text.charAt(0) == '/') {
                return _parseTail(text);
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("Invalid input: JSON Pointer expression must start with '/': \"");
                builder.append(text);
                builder.append("\"");
                throw new IllegalArgumentException(builder.toString());
            }
        } else {
            return EMPTY;
        }
    }

    public static JsonPointer empty() {
        return EMPTY;
    }

    public static JsonPointer forPath(JsonStreamContext jsonStreamContext, boolean flag) {
        if (jsonStreamContext == null) {
            return EMPTY;
        } else {
            JsonStreamContext parent = jsonStreamContext;
            label45:
            if (!jsonStreamContext.hasPathSegment()) {
                if (flag && jsonStreamContext.inRoot()) {
                    parent = jsonStreamContext;
                    if (jsonStreamContext.hasCurrentIndex()) {
                        break label45;
                    }
                }

                parent = jsonStreamContext.getParent();
            }

            JsonPointer jsonPointer = null;

            while (parent != null) {
                JsonPointer jsonPointer2;
                if (parent.inObject()) {
                    String currentName = parent.getCurrentName();
                    String text = currentName;
                    if (currentName == null) {
                        text = "";
                    }

                    jsonPointer2 = new JsonPointer(_fullPath(jsonPointer, text), text, jsonPointer);
                } else {
                    label34: {
                        if (!parent.inArray()) {
                            jsonPointer2 = jsonPointer;
                            if (!flag) {
                                break label34;
                            }
                        }

                        int currentIndex = parent.getCurrentIndex();
                        String text2 = String.valueOf(currentIndex);
                        jsonPointer2 = new JsonPointer(_fullPath(jsonPointer, text2), text2, currentIndex, jsonPointer);
                    }
                }

                parent = parent.getParent();
                jsonPointer = jsonPointer2;
            }

            return jsonPointer == null ? EMPTY : jsonPointer;
        }
    }

    public static JsonPointer valueOf(String text) {
        return compile(text);
    }

    public JsonPointer _constructHead() {
        JsonPointer jsonPointer = this.last();
        if (jsonPointer == this) {
            return EMPTY;
        } else {
            int number = jsonPointer._asString.length();
            JsonPointer jsonPointer2 = this._nextSegment;
            String text = this._asString;
            return new JsonPointer(
                text.substring(0, text.length() - number), this._matchingPropertyName, this._matchingElementIndex, jsonPointer2._constructHead(number, jsonPointer)
            );
        }
    }

    public JsonPointer _constructHead(int number, JsonPointer jsonPointer) {
        if (this == jsonPointer) {
            return EMPTY;
        } else {
            JsonPointer jsonPointer2 = this._nextSegment;
            String text = this._asString;
            return new JsonPointer(
                text.substring(0, text.length() - number), this._matchingPropertyName, this._matchingElementIndex, jsonPointer2._constructHead(number, jsonPointer)
            );
        }
    }

    public JsonPointer append(JsonPointer jsonPointer) {
        JsonPointer jsonPointer2 = EMPTY;
        if (this == jsonPointer2) {
            return jsonPointer;
        } else if (jsonPointer == jsonPointer2) {
            return this;
        } else {
            String text = this._asString;
            String text2 = text;
            if (text.endsWith("/")) {
                text2 = text.substring(0, text.length() - 1);
            }

            StringBuilder builder = new StringBuilder();
            builder.append(text2);
            builder.append(jsonPointer._asString);
            return compile(builder.toString());
        }
    }

    public boolean equals(Object value) {
        if (value == this) {
            return true;
        } else if (value == null) {
            return false;
        } else {
            return !(value instanceof JsonPointer) ? false : this._asString.equals(((JsonPointer)value)._asString);
        }
    }

    public int getMatchingIndex() {
        return this._matchingElementIndex;
    }

    public String getMatchingProperty() {
        return this._matchingPropertyName;
    }

    public int hashCode() {
        return this._asString.hashCode();
    }

    public JsonPointer head() {
        JsonPointer jsonPointer = this._head;
        JsonPointer jsonPointer2 = jsonPointer;
        if (jsonPointer == null) {
            if (this != EMPTY) {
                jsonPointer = this._constructHead();
            }

            this._head = jsonPointer;
            jsonPointer2 = jsonPointer;
        }

        return jsonPointer2;
    }

    public JsonPointer last() {
        if (this == EMPTY) {
            return null;
        } else {
            JsonPointer jsonPointer = this;

            while (true) {
                JsonPointer jsonPointer2 = jsonPointer._nextSegment;
                if (jsonPointer2 == EMPTY) {
                    return jsonPointer;
                }

                jsonPointer = jsonPointer2;
            }
        }
    }

    public JsonPointer matchElement(int number) {
        return number == this._matchingElementIndex && number >= 0 ? this._nextSegment : null;
    }

    public JsonPointer matchProperty(String text) {
        return this._nextSegment != null && this._matchingPropertyName.equals(text) ? this._nextSegment : null;
    }

    public boolean matches() {
        boolean flag = this._nextSegment == null;

        return flag;
    }

    public boolean matchesElement(int number) {
        boolean flag = number == this._matchingElementIndex && number >= 0;

        return flag;
    }

    public boolean matchesProperty(String text) {
        boolean flag = this._nextSegment != null && this._matchingPropertyName.equals(text);

        return flag;
    }

    public boolean mayMatchElement() {
        boolean flag = this._matchingElementIndex >= 0;

        return flag;
    }

    public boolean mayMatchProperty() {
        boolean flag = this._matchingPropertyName != null;

        return flag;
    }

    public JsonPointer tail() {
        return this._nextSegment;
    }

    public String toString() {
        return this._asString;
    }
}
