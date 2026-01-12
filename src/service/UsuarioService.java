package service;

import java.util.ArrayList;
import java.util.List;
import model.Usuario;

public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();
    private int proximoId = 1;

    public void cadastrar(String nome, String email) {
        Usuario usuario = new Usuario(proximoId++, nome, email);
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado com sucesso!");
    }

    public void listar() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        usuarios.forEach(System.out::println);
    }

    public void atualizar(int id, String novoNome, String novoEmail) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                u.setNome(novoNome);
                u.setEmail(novoEmail);
                System.out.println("Usuário atualizado!");
                return;
            }
        }
        System.out.println("Usuário não encontrado.");
    }

    public void remover(int id) {
        usuarios.removeIf(u -> u.getId() == id);
        System.out.println("Usuário removido (se existia).");
    }
}
