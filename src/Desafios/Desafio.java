package Desafios;

import java.util.Scanner;

public class Desafio {

    static Scanner input = new Scanner(System.in);
    static String[][] usuario = new String[10][3];
    static int totalUsuarios = 0;

    public static void main() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("======= SISTEMA DE CADASTRO DE USUARIOS =======");
            System.out.println("== 1. Cadastrar Usuario");
            System.out.println("== 2. Consultar Usuarios");
            System.out.println("== 3. Atualizar Usuario");
            System.out.println("== 4. Deletar Usuario");
            System.out.println("== 0. Sair");
            System.out.println("Escolha uma opcao: ");
            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarUsuario();
                    break;
                case 2:
                    consultarUsuarios();
                    break;
                case 3:
                    atualizarUsuario();
                    break;
                case 4:
                    deletarUsuario();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        }
    }

    public static void cadastrarUsuario() {
        System.out.println("======= CADASTRAR USUARIO =======");

        usuario[totalUsuarios][0] = "" + (totalUsuarios + 1);

        System.out.println("Digite o nome: ");
        usuario[totalUsuarios][1] = input.nextLine();

        System.out.println("Digite o e-mail: ");
        usuario[totalUsuarios][2] = input.nextLine();

        totalUsuarios++;
        System.out.println("Usuario cadastrado com sucesso!");
    }

    public static void consultarUsuarios() {
        System.out.println("======= LISTA DE USUARIOS =======");

        for (int i = 0; i < totalUsuarios; i++) {
            System.out.println("ID: " + usuario[i][0]);
            System.out.println("Nome: " + usuario[i][1]);
            System.out.println("E-mail: " + usuario[i][2]);
            System.out.println("---------------------------------");
        }
    }

    public static void atualizarUsuario() {
        System.out.println("======= ATUALIZAR USUARIO =======");
        consultarUsuarios();

        System.out.println("Digite o ID do usuario que deseja atualizar: ");
        String id = input.nextLine();

        for (int i = 0; i < totalUsuarios; i++) {
            if (usuario[i][0].equals(id)) {
                System.out.println("Digite o novo nome: ");
                usuario[i][1] = input.nextLine();

                System.out.println("Digite o novo e-mail: ");
                usuario[i][2] = input.nextLine();

                System.out.println("Usuario atualizado com sucesso!");
                return;
            }
        }

        System.out.println("Usuario nao encontrado!");
    }

    public static void deletarUsuario() {
        System.out.println("======= DELETAR USUARIO =======");
        consultarUsuarios();

        System.out.println("Digite o ID do usuario que deseja deletar: ");
        String id = input.nextLine();

        for (int i = 0; i < totalUsuarios; i++) {
            if (usuario[i][0].equals(id)) {
                for (int j = i; j < totalUsuarios - 1; j++) {
                    usuario[j] = usuario[j + 1];
                }
                totalUsuarios--;
                System.out.println("Usuario deletado com sucesso!");
                return;
            }
        }

        System.out.println("Usuario nao encontrado!");
    }
}