package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = BooleanPropertyType.class, name = "boolean"),
    @JsonSubTypes.Type(value = IntegerPropertyType.class, name = "integer"),
    @JsonSubTypes.Type(value = NumberPropertyType.class, name = "number"),
    @JsonSubTypes.Type(value = StringPropertyType.class, name = "string"),
})
@JsonClassDescription("The abstract base type for properties which hold a single simple value: string, integer, number or boolean.")
public abstract class ScalarPropertyType extends PropertyType {
    @JsonPropertyDescription("The kind of scalar: 'string', 'integer', 'number' or 'boolean'.")
    @JsonProperty("type")
    private String type;


    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

