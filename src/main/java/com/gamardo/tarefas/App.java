package com.gamardo.tarefas;

import com.gamardo.tarefas.db.Mongo;
import com.gamardo.tarefas.repo.TarefaRepository;
import org.bson.Document;
import java.util.List;
import java.util.Scanner;

public class App {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Tarefas (Java + MongoDB) ===");
        try (var client = Mongo.client()) {
            var db = Mongo.database(client);
            var col = Mongo.collection(db);
            var repo = new TarefaRepository(col);

            boolean loop = true;
            while (loop) {
                menu();
                String op = SC.nextLine().trim();
                switch (op) {
                    case "1" -> listar(repo);
                    case "2" -> adicionar(repo);
                    case "3" -> marcarConcluida(repo);
                    case "4" -> excluir(repo);
                    case "5" -> limpar(repo);
                    case "0" -> loop = false;
                    default -> System.out.println("Opción inválida.");
                }
            }
            System.out.println("Saliendo… ¡Hasta luego!");
        } catch (Exception e) {
            System.err.println("Error al iniciar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void menu() {
        System.out.println("\n1) Listar tareas");
        System.out.println("2) Añadir tarea");
        System.out.println("3) Marcar como concluida");
        System.out.println("4) Eliminar por ID");
        System.out.println("5) Limpiar todas");
        System.out.println("0) Salir");
        System.out.print("> ");
    }

    private static void listar(TarefaRepository repo) {
        List<Document> docs = repo.listar();
        if (docs.isEmpty()) {
            System.out.println("(sin tareas)");
            return;
        }
        System.out.println("\n--- TAREAS ---");
        for (var d : docs) {
            String id = d.getObjectId("_id").toHexString();
            String titulo = d.getString("titulo");
            String desc = d.getString("descripcion");
            boolean done = d.getBoolean("concluida", false);
            String created = d.getDate("creadoEn").toString();
            System.out.printf("[%s] %s %s\n    %s (creado: %s)\n",
                    id,
                    done ? "(✔)" : "( )",
                    titulo,
                    (desc == null ? "" : desc),
                    created);
        }
    }

    private static void adicionar(TarefaRepository repo) {
        System.out.print("Título: ");
        String titulo = SC.nextLine().trim();
        System.out.print("Descripción (opcional): ");
        String desc = SC.nextLine().trim();
        repo.adicionar(titulo, desc.isBlank() ? null : desc);
        System.out.println("Tarea añadida.");
    }

    private static void marcarConcluida(TarefaRepository repo) {
        System.out.print("ID de la tarea: ");
        String id = SC.nextLine().trim();
        boolean ok = repo.marcarConcluida(id);
        System.out.println(ok ? "Marcada como concluida." : "No encontrada.");
    }

    private static void excluir(TarefaRepository repo) {
        System.out.print("ID de la tarea: ");
        String id = SC.nextLine().trim();
        boolean ok = repo.excluir(id);
        System.out.println(ok ? "Eliminada." : "No encontrada.");
    }

    private static void limpar(TarefaRepository repo) {
        System.out.print("¿Confirmar borrar TODAS? (s/N): ");
        String r = SC.nextLine().trim().toLowerCase();
        if (r.equals("s") || r.equals("si")) {
            long n = repo.excluirTodas();
            System.out.println("Eliminadas " + n + " tareas.");
        } else {
            System.out.println("Cancelado.");
        }
    }
}
