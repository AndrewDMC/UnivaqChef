package it.univaq.disim.oop.univaqchef.domain;

/**
 * Entità con un identificativo numerico assegnato dal repository.
 * <p>
 * È il vincolo dei generics {@code Repository<T extends Identificabile>} e
 * {@code RAMRepository<T extends Identificabile>}.
 */
public interface Identificabile {

	Integer getId();

	void setId(Integer id);
}
