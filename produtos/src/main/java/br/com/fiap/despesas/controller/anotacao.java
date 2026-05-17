//package br.com.fiap.despesas.controller;

// Diz para o Spring que essa classe será um Controller REST. Ou seja: ela vai receber requisições HTTP (GET, POST, PUT, DELETE)
// e devolver respostas normalmente em JSON ou texto.
//ele vai implementar os endpoints
//@RestController

// Define uma "rota base" para todos os endpoints da classe.
// Tudo aqui dentro começará com "/api".
//
// Exemplo:
// http://localhost:8080/api
// http://localhost:8080/api/fiap
//@RequestMapping("/api")


//public class HelloWorldController {

    // @GetMapping responde requisições do tipo GET.
    // GET normalmente é usado para BUSCAR informações.
//    @GetMapping
//    public String HelloWorld() { //metodo executado pelo GetMapping e será utilizado no http://localhost:8080/api
//        return "Hello World";

    //não pode haver 2 GetMapping para a mesma url (pois isso é Ambiguidade e para evitar é só fazer oq fiz abaixo)
//   @GetMapping("/fiap") //adicionando +1 caminho de Url para identificar qual Get pegar (boa prática)   ' '/api/fiap
//   public String fiap() {
        //return "Olá galera da Fiap!";
