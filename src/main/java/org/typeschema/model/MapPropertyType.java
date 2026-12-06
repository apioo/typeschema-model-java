package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A property which holds a map (dictionary) with arbitrary string keys, where all values have the same type.")
public class MapPropertyType extends CollectionPropertyType {
    @JsonProperty("type")
    private String type = "map";


    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

