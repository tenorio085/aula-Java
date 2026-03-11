public class SalaDeAula {
    int numeroDaSala;
    int numeroDeComputadores;
    int andar;
    SalaDeAula(){
      //construtor padrão
    }


   void imprimeNumeroDeComputadores(){
       //nao retorna valor para uso posterior
       System.out.println(numeroDeComputadores);

   }

    void alterarAndar(int qtdeAndar){

       andar=qtdeAndar;

    }

    void imprimeNumeroDeAndares(){
        //nao retorna valor para uso posterior
        System.out.println(andar);

    }

void alterarTudo(int AltTudo, int aba, int cde){

   andar= AltTudo;
   numeroDeComputadores=aba ;
   numeroDaSala=cde ;

}

void imprimirTudo(){

    System.out.println(andar);
    System.out.println(numeroDaSala);
    System.out.println(numeroDeComputadores);
}






}
