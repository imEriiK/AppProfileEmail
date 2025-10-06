package br.unimes.portal.appviewmodel.model

data class User(
    val email:String,
    val senha:String,
    var bloqueado: Boolean = false, // Novo atributo para bloquear o usuário
    var tentativas: Int = 0 // Contador de tentativas de login falhadas
)
