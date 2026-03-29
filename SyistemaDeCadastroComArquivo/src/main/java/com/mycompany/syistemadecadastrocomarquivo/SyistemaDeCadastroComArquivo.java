/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.syistemadecadastrocomarquivo;

import java.util.List;
import model.Usuario;
import service.ArquivoService;
import service.ValidadorService;

/**
 *
 * @author Tiago
 */
public class SyistemaDeCadastroComArquivo {

    public static void main(String[] args) {
        
          Usuario u = new Usuario(
            "Tiago Borges",
            "tiago@email.com",
            "12345678900",
            "(11)99999-9999",
            "Senha@123"
        );

        ValidadorService validador = new ValidadorService();
        ArquivoService arquivoService = new ArquivoService();
        boolean valido = validador.validarUsuario(u);

       if (valido) {
           
         arquivoService.salvarUsuario(u);
        }

        arquivoService.listarUsuarios();

    }
}
