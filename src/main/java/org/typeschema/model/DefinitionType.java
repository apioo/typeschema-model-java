package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = ArrayDefinitionType.class, name = "array"),
    @JsonSubTypes.Type(value = MapDefinitionType.class, name = "map"),
    @JsonSubTypes.Type(value = StructDefinitionType.class, name = "struct"),
})
@JsonClassDescription("The abstract base type for all entries under 'definitions'. A definition is either a struct, a map or an array. It contains the fields which all of them share.")
public abstract class DefinitionType {
    @JsonPropertyDescription("If true, this definition is outdated and should no longer be used.")
    @JsonProperty("deprecated")
    private Boolean deprecated;

    @JsonPropertyDescription("A short text which explains the purpose of this definition.")
    @JsonProperty("description")
    private String description;

    @JsonPropertyDescription("The kind of definition: 'struct', 'map' or 'array'.")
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

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

