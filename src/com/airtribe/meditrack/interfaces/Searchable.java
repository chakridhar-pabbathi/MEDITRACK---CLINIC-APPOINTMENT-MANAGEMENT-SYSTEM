package com.airtribe.meditrack.interfaces;

/**
 * Interface for entities that can be searched.
 */
public interface Searchable {
    /**
     * Search by a query string.
     * @param query the search term
     * @return true if the entity matches the query
     */
    boolean matches(String query);
}
