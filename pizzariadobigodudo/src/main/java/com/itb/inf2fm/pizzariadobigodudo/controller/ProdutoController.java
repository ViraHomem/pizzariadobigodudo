package com.itb.inf2fm.pizzariadobigodudo.controller;

import org.springframework.web.bind.annotation.ResquestController;

import com.itb.inf2fm.pizzariadobigodudo.model.services.ProdutoService;

// @Controller: Sistema Web ( Sites em geral )
// @RestController: Api

@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController {

    // Ligando meu controlador com o respectivo serviço
    private ProdutoService produtoService = new ProdutoService();

}

public class ProdutoController {

}
