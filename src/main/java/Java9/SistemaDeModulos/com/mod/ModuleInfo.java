package Java9.SistemaDeModulos.com.mod;

public class ModuleInfo {

    // Nota: Esta classe foi criada com este nome de propósito somente para anotação
    // Pois o correto dela seria module-info.java

    /* Com isso, ele deixa esses dois pacotes visiveis ao mundo externo
    module ModuloSaudacao{
        exports com.mod.goodbye;
        exports com.mod.hello;
    }
    */

    // Esta classe abaixo precisa estar também em algum pacote obrigatoriamente
    public class SaudacaoDemo{

        /* Com isso, vemos que desse jeito ele solicita requerendo o modulo citado

            requires ModuloSaudacao;

         */

        /*
            E la na outra classe, fazemos:

            HelloWorld hello = new HelloWorld();
            hello.diga();

            GoodBye bye = new GoodBye()/
            bye.diga();
         */

    }

    // Após isso, precisa-se colocar o módulo SaudacaoDemo dentro do classpath
    // Clique com o direito no nome do projeto > Propriedades > Java Build Path > Guia Projects > Modulepath > Clique em add
    // Selecione o modulo desejado > Clique em Ok > Apply and Close


    // Com isso, nota-se que tem um ganho de reuso de código muito alto
    // E também fica facil perceber os módulos que são requeridos os que estão ausentes na aplicação apenas olhando para o arquivo descritor de módulo (module-info.java)
    // O que torna mais facil os testes e a manutenção de aplicações construídas na forma de módulos

}

