package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A number which can have a fractional part (floating-point or decimal).")
public class NumberPropertyType extends ScalarPropertyType {
    @JsonPropertyDescription("The value to use if the property is not provided.")
    @JsonProperty("default")
    private Double _default;


    public void setDefault(Double _default) {
        this._default = _default;
    }

    public Double getDefault() {
        return this._default;
    }
}

