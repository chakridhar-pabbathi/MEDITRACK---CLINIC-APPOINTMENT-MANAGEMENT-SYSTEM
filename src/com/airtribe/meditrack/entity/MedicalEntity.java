package com.airtribe.meditrack.entity;

import java.io.Serializable;

/**
 * Abstract base class for all medical entities.
 */
public abstract class MedicalEntity implements Serializable {
    protected long id;

    public MedicalEntity(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "ID: " + id;
    }
}
