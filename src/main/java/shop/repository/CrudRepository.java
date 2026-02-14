package shop.repository;

import java.util.List;

/**
 * Обобщённый интерфейс репозитория (паттерн Repository).
 * DIP: сервисы зависят от этого интерфейса, а не от конкретной реализации.
 * ISP: интерфейс содержит только базовые CRUD-операции.
 *
 * @param <T>  тип сущности
 * @param <ID> тип идентификатора
 */
public interface CrudRepository<T, ID> {

    void add(T entity);

    T findById(ID id);

    List<T> findAll();

    void update(T entity);

    void delete(ID id);
}
