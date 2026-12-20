package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("A property which accepts any JSON value: object, array, string, number, boolean or null.")
public class AnyPropertyType extends PropertyType {
}

