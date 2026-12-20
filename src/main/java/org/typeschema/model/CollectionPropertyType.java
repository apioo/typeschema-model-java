package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = ArrayPropertyType.class, name = "array"),
    @JsonSubTypes.Type(value = MapPropertyType.class, name = "map"),
})
@JsonClassDescription("The abstract base type for map and array properties, which are declared directly at the property instead of as a separate definition.")
public abstract class CollectionPropertyType extends PropertyType {
    @JsonPropertyDescription("The type of every item in an array, or of every value in a map.")
    @JsonProperty("schema")
    private PropertyType schema;


    public void setSchema(PropertyType schema) {
        this.schema = schema;
    }

    public PropertyType getSchema() {
        return this.schema;
    }
}

