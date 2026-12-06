package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = AnyPropertyType.class, name = "any"),
    @JsonSubTypes.Type(value = ArrayPropertyType.class, name = "array"),
    @JsonSubTypes.Type(value = BooleanPropertyType.class, name = "boolean"),
    @JsonSubTypes.Type(value = GenericPropertyType.class, name = "generic"),
    @JsonSubTypes.Type(value = IntegerPropertyType.class, name = "integer"),
    @JsonSubTypes.Type(value = MapPropertyType.class, name = "map"),
    @JsonSubTypes.Type(value = NumberPropertyType.class, name = "number"),
    @JsonSubTypes.Type(value = ReferencePropertyType.class, name = "reference"),
    @JsonSubTypes.Type(value = StringPropertyType.class, name = "string"),
})
@JsonClassDescription("The abstract base type for the types of struct properties, array items and map values. It contains the fields which all of them share.")
public abstract class PropertyType {
    @JsonPropertyDescription("If true, this property is outdated and should no longer be used.")
    @JsonProperty("deprecated")
    private Boolean deprecated;

    @JsonPropertyDescription("A short text which explains the purpose of this property.")
    @JsonProperty("description")
    private String description;

    @JsonPropertyDescription("If true, the value of this property can also be null.")
    @JsonProperty("nullable")
    private Boolean nullable;

    @JsonPropertyDescription("The kind of property: 'string', 'integer', 'number', 'boolean', 'map', 'array', 'any', 'generic' or 'reference'.")
    @JsonProperty("type")
    private String type;


    public void setDeprecated(Boolean deprecated) {
        this.deprecated = deprecated;
    }

    public Boolean getDeprecated() {
        return this.deprecated;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }

    public void setNullable(Boolean nullable) {
        this.nullable = nullable;
    }

    public Boolean getNullable() {
        return this.nullable;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

