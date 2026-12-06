package org.typeschema.model;

import com.fasterxml.jackson.annotation.*;

@JsonClassDescription("The top-level object of a TypeSchema document. It contains the imports, the definitions and the name of the root definition.")
public class TypeSchema {
    @JsonPropertyDescription("All types of this document. Each key is the name of a type and each value is its definition.")
    @JsonProperty("definitions")
    private java.util.Map<String, DefinitionType> definitions;

    @JsonPropertyDescription("Includes other TypeSchema documents. Each key is a freely chosen namespace and each value is the URL of a document (file, http or https).")
    @JsonProperty("import")
    private java.util.Map<String, String> _import;

    @JsonPropertyDescription("Optional name of the main definition, which is the entry point of this document.")
    @JsonProperty("root")
    private String root;


    public void setDefinitions(java.util.Map<String, DefinitionType> definitions) {
        this.definitions = definitions;
    }

    public java.util.Map<String, DefinitionType> getDefinitions() {
        return this.definitions;
    }

    public void setImport(java.util.Map<String, String> _import) {
        this._import = _import;
    }

    public java.util.Map<String, String> getImport() {
        return this._import;
    }

    public void setRoot(String root) {
        this.root = root;
    }

    public String getRoot() {
        return this.root;
    }
}

