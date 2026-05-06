package application;

import java.util.Scanner;

public class Menu {
    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;
        do {
            System.out.println("============BIBLIOTECA============");
            System.out.println("1-Cadastrar Livro\n" +
                    "2-Cadastrar Usuario\n" +
                    "3-Emprestar Livro\n" +
                    "4-Devolver Livro\n" +
                    "5-Listar Livros Disponiveis\n" +
                    "6-Listar Emprestimos Por Usuario");
            System.out.println("==================================");
            opcao = sc.nextInt();
            switch (opcao) {
                case 1:{ //Cadastrar Livro

                }break;

                case 2:{ //Cadastrar Usuario

                }break;

                case 3:{ //Emprestar Livro

                }break;

                case 4:{ //Devolver Livro

                }break;

                case 5:{ //Listar Livros Disponiveis

                }break;

                case 6:{ //Listar Emprestimos Por Usuario

                }break;

                case 0:{ //Sair
                    System.out.println("Obrigado por usar nosso sistema");
                }break;

                default:{ //Opcao invalida
                    System.out.println("Opcao invalida.");
                }
            }
        }while(opcao == 0);
    }
}
