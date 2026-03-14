package com.example.demo;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.Entity.Produto;
import com.example.demo.Service.ProdutoService;

@Configuration
public class SistemaConsole {
	
	
	@Bean
	CommandLineRunner rodar (ProdutoService produtoService) {
		return args ->{
			
			System.out.println("SISTEMA INICIANDO...");
			Scanner scanner = new Scanner(System.in);
            int opcao = -1;

            while (opcao != 0) {

                System.out.println("\n=== SISTEMA DE PRODUTOS ===");
                System.out.println("1 - Cadastrar produto");
                System.out.println("2 - Listar produtos");
                System.out.println("0 - Sair");

                opcao = scanner.nextInt();
                scanner.nextLine();

                if (opcao == 1) {

                    Produto produto = new Produto();

                    System.out.println("Nome:");
                    produto.setNome(scanner.nextLine());

                    System.out.println("Quantidade:");
                    produto.setQuantidade(scanner.nextInt());

                    System.out.println("Preço:");
                    produto.setPreco(scanner.nextDouble());

                    produtoService.salvar(produto);

                    System.out.println("Produto salvo!");

                }

                if (opcao == 2) {

                    List<Produto> produtos = produtoService.listar();

                    for (Produto p : produtos) {
                        System.out.println(p.getId() + " - " + p.getNome() + " - " + p.getPreco());
                    }

                }
            }

            scanner.close();
        };
		}
}
