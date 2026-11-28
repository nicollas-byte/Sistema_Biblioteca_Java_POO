package br.com.biblioteca.repository;

import java.util.*;
import java.util.function.ToIntFunction;

public class Repositorio<T> {


    private final Map<Integer, T> dados = new LinkedHashMap<>();

    private final ToIntFunction<T> obterId;

    public Repositorio(ToIntFunction<T> obterId) {
        this.obterId = obterId;
    }


    public void salvar(T item) {

        int id = obterId.applyAsInt(item);

        if (dados.containsKey(id)) {
            throw new IllegalArgumentException("ID duplicado.");
        }

        dados.put(id, item);
    }


    public List<T> listar() {
        return new ArrayList<>(dados.values());
    }


    public T buscar(int id) {
        return dados.get(id);
    }



    public void excluir(int id) {

        if (dados.remove(id) == null) {
            throw new IllegalArgumentException("Registro não encontrado.");
        }
    }
}
