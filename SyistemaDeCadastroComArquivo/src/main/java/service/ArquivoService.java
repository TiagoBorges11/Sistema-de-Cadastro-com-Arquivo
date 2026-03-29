/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import model.Usuario;

/**
 *
 * @author Tiago
 */
public class ArquivoService {
    
    private final String caminho = "usuarios.txt";
    
    // criar arquivo se não existir
    
    public void criarArquivo(){
        try{
            File arquivo= new File(caminho);
            
            if  (!arquivo.exists()){
                arquivo.createNewFile();
                System.out.println("Arquivo criado!");
            }else{
                System.out.println("Arquivo já existe");
            }
        }catch  (IOException e){
            e.printStackTrace();
        }
    }
    
    public void salvarUsuario(Usuario usuario){
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho,true))){
            
             String linha = "Lista de Usuários:\n"+"Nome: " + usuario.getNome()+"\n"+"Email: " +
               usuario.getEmail()+"\n"+"CPF: " + 
               usuario.getCpf()+"\n"+ "Telefone: " +  
               usuario.getTelefone();
            
            writer.write(linha);
            writer.newLine();
            
        }catch(IOException e){
            e.printStackTrace();
        }
        
    }
    
    public void listarUsuarios(){
        try(BufferedReader reader = new BufferedReader(new FileReader(caminho))){
            
        String linha;
        
        System.out.println("\n Lista de Usuários:");
         while ((linha = reader.readLine()) != null) {
            String[] dados = linha.split(";");
            
            
            if (dados.length == 4) {
                
                System.out.println("Nome: " + dados[0]);
                System.out.println("Email: " + dados[1]);
                System.out.println("CPF: " + dados[2]);
                System.out.println("Telefone: " + dados[3]);
                System.out.println("----------------------");
}
        }
            
        }catch(IOException e){
        e.printStackTrace();
            
    
    }
    
}
}
