package com.saas.catalogoapi.service;

import com.saas.catalogoapi.dto.CategoriaRequest;
import com.saas.catalogoapi.dto.CategoriaResponse;
import com.saas.catalogoapi.exception.CategoriaNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CategoriaService {

    private final AtomicLong contadorId = new AtomicLong(1);

    private final List<CategoriaResponse> categorias = new ArrayList<>();

    public CategoriaService() {
        categorias.add(new CategoriaResponse(contadorId.getAndIncrement(), "Eletronicos", "Smartphones, tablets, TVs e outros dispositivos eletronicos"));
        categorias.add(new CategoriaResponse(contadorId.getAndIncrement(), "Perifericos", "Teclados, mouses, monitores e acessorios para computador"));
    }

    public List<CategoriaResponse> listarTodas() {
        return categorias;
    }

    public CategoriaResponse buscarPorId(Long id) {
        return categorias.stream()
                .filter(c -> c.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new CategoriaNotFoundException(id));
    }

    public CategoriaResponse criar(CategoriaRequest request) {
        CategoriaResponse nova = new CategoriaResponse(
                contadorId.getAndIncrement(),
                request.nome(),
                request.descricao()
        );
        categorias.add(nova);
        return nova;
    }
}