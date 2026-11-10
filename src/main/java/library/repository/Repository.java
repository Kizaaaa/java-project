package library.repository;

import java.util.List;

/**
 * Minimal storage contract shared by every repository in the application.
 */
public interface Repository<T> {
    void save(T entity);

    T findById(String id);

    List<T> findAll();
}
