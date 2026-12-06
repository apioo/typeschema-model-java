package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A reference to a type which is defined under 'definitions', either in this document or in an imported one.")
public class ReferencePropertyType extends PropertyType {
    @JsonPropertyDescription("The name of the referenced definition under 'definitions'. A type from an imported document is written as 'namespace:Name'.")
    @JsonProperty("target")
    private String target;

    @JsonPropertyDescription("Sets concrete types for the generics of the target. Each key is a generic name, e.g. 'T', and each value is the name of the definition which replaces it.")
    @JsonProperty("template")
    private java.util.Map<String, String> template;

    @JsonProperty("type")
    private String type = "reference";


    public void setTarget(String target) {
        this.target = target;
    }

    public String getTarget() {
        return this.target;
    }

    public void setTemplate(java.util.Map<String, String> template) {
        this.template = template;
    }

    public java.util.Map<String, String> getTemplate() {
        return this.template;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

