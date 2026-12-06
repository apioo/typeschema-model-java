package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("An ordered list where all items have the same type.")
public class ArrayDefinitionType extends CollectionDefinitionType {
    @JsonProperty("type")
    private String type = "array";


    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

