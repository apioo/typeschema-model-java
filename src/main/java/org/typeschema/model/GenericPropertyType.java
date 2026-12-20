package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A placeholder for a type which is not fixed yet. The concrete type is chosen through the 'template' of a reference which points to the surrounding definition.")
public class GenericPropertyType extends PropertyType {
    @JsonPropertyDescription("The name of the placeholder, e.g. 'T'. It is used as key in the 'template' of a reference.")
    @JsonProperty("name")
    private String name;


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

