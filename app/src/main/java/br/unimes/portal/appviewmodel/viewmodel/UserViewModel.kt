package br.unimes.portal.appviewmodel.viewmodel

import androidx.lifecycle.ViewModel
import br.unimes.portal.appviewmodel.model.User

class UserViewModel : ViewModel() {
    private val users = mutableListOf<User>()

    // Função para buscar um usuário pelo e-mail
    private fun findUserByEmail(email: String): User? {
        return users.find { it.email == email }
    }

    // Função para logar o usuário
    fun logar(email: String, senha: String): String {
        val usuario = findUserByEmail(email)

        // Verifica se o usuário existe e se está bloqueado
        if (usuario == null) {
            return "Usuário não encontrado!"
        }
        if (usuario.bloqueado) {
            return "Conta bloqueada devido a tentativas de login inválidas."
        }

        // Verifica a senha
        return if (usuario.senha == senha) {
            usuario.tentativas = 0 // Resetar tentativas após login bem-sucedido
            "Logado com Sucesso!"
        } else {
            usuario.tentativas++
            if (usuario.tentativas >= 3) {
                usuario.bloqueado = true
                "Conta bloqueada após 3 tentativas de login inválidas."
            } else {
                "Senha incorreta. Tentativas restantes: ${3 - usuario.tentativas}"
            }
        }
    }

    // Função para cadastrar um novo usuário
    fun cadastrar(email: String, senha: String): String {
        if (findUserByEmail(email) != null) {
            return "Este e-mail já está cadastrado."
        }

        val usuarioCadastrado = User(email, senha)
        users.add(usuarioCadastrado)
        return "Cadastrado com Sucesso!"
    }
}
