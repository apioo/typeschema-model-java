package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A boolean value: true or false.")
public class BooleanPropertyType extends ScalarPropertyType {
    @JsonPropertyDescription("The value to use if the property is not provided.")
    @JsonProperty("default")
    private Boolean _default;

    @JsonProperty("type")
    private String type = "boolean";


    public void setDefault(Boolean _default) {
        this._default = _default;
    }

    public Boolean getDefault() {
        return this._default;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

