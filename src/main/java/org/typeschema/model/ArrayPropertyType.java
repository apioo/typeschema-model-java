package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A property which holds an ordered list where all items have the same type.")
public class ArrayPropertyType extends CollectionPropertyType {
    @JsonProperty("type")
    private String type = "array";


    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

