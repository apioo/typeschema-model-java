package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A text value, optionally with a specific format.")
public class StringPropertyType extends ScalarPropertyType {
    @JsonPropertyDescription("The value to use if the property is not provided.")
    @JsonProperty("default")
    private String _default;

    @JsonPropertyDescription("The format of the string: 'date', 'date-time' or 'time'. A code generator may use a matching native type, otherwise it should use a string.")
    @JsonProperty("format")
    private String format;

    @JsonProperty("type")
    private String type = "string";


    public void setDefault(String _default) {
        this._default = _default;
    }

    public String getDefault() {
        return this._default;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getFormat() {
        return this.format;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

