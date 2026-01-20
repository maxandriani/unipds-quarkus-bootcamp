package br.dev.maxandriani.domain;

import java.util.List;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "pessoas")
public class Pessoa extends PanacheEntity {
    public String nome;
    public Integer idade;

    public static List<Pessoa> findByIdade(Integer idade) {
        return list("idade", idade);
    }
}
