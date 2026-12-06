package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = ArrayDefinitionType.class, name = "array"),
    @JsonSubTypes.Type(value = MapDefinitionType.class, name = "map"),
})
@JsonClassDescription("The abstract base type for map and array definitions, which contain any number of values of the same type.")
public abstract class CollectionDefinitionType extends DefinitionType {
    @JsonPropertyDescription("The type of every item in an array, or of every value in a map.")
    @JsonProperty("schema")
    private PropertyType schema;

    @JsonPropertyDescription("The kind of collection: 'map' or 'array'.")
    @JsonProperty("type")
    private String type;


    public void setSchema(PropertyType schema) {
        this.schema = schema;
    }

    public PropertyType getSchema() {
        return this.schema;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

