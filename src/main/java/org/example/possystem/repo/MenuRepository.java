package org.example.possystem.repo;

import org.example.possystem.domain.menu.MenuItem;

import java.util.List;
import java.util.Optional;

public interface MenuRepository {
    List<MenuItem> getAll();
    MenuItem findByID(String id);
    Optional<MenuItem> findByName(String name);
}
