package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("An object with a fixed set of named properties, like a class or record. Each property has its own type, and a struct can inherit properties from a parent struct.")
public class StructDefinitionType extends DefinitionType {
    @JsonPropertyDescription("If true, this struct is abstract: it is only used as a parent for other structs and no instance can be created from it. Defaults to false.")
    @JsonProperty("base")
    private Boolean base;

    @JsonPropertyDescription("The name of the property whose value tells which child struct an object represents, e.g. 'type'. Used for polymorphism on base structs, requires 'mapping'.")
    @JsonProperty("discriminator")
    private String discriminator;

    @JsonPropertyDescription("Required if 'discriminator' is set. Each key is the name of a child struct definition and each value is the discriminator value which selects it, e.g. {\"Dog\": \"dog\"}.")
    @JsonProperty("mapping")
    private java.util.Map<String, String> mapping;

    @JsonPropertyDescription("A reference to a parent struct. This struct inherits all properties of the parent. If the parent uses generics, they can be set through the 'template' of the reference.")
    @JsonProperty("parent")
    private ReferencePropertyType parent;

    @JsonPropertyDescription("The properties of this struct. Each key is a property name and each value describes the type of that property.")
    @JsonProperty("properties")
    private java.util.Map<String, PropertyType> properties;

    @JsonProperty("type")
    private String type = "struct";


    public void setBase(Boolean base) {
        this.base = base;
    }

    public Boolean getBase() {
        return this.base;
    }

    public void setDiscriminator(String discriminator) {
        this.discriminator = discriminator;
    }

    public String getDiscriminator() {
        return this.discriminator;
    }

    public void setMapping(java.util.Map<String, String> mapping) {
        this.mapping = mapping;
    }

    public java.util.Map<String, String> getMapping() {
        return this.mapping;
    }

    public void setParent(ReferencePropertyType parent) {
        this.parent = parent;
    }

    public ReferencePropertyType getParent() {
        return this.parent;
    }

    public void setProperties(java.util.Map<String, PropertyType> properties) {
        this.properties = properties;
    }

    public java.util.Map<String, PropertyType> getProperties() {
        return this.properties;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

