package br.com.atlas.iam.domain.model;

import br.com.atlas.iam.domain.valueobject.Action;
import br.com.atlas.iam.domain.valueobject.Resource;

import java.util.UUID;

public class Permission {

    private final UUID id;
    private final Resource resource;
    private final Action action;
    private final String description;


    private Permission(
            UUID id,
            Resource resource,
            Action action,
            String description
    ) {
        this.id = id;
        this.resource = resource;
        this.action = action;
        this.description = description;

    }

}
