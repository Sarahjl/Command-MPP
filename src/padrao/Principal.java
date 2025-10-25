/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package padrao;

class Luz{
    void ligar() {System.out.println("Luz ligada");}
    void desligar(){System.out.println("Luz desligada");}
}
 
class ControleRemoto{
    private Luz luz;
    ControleRemoto(Luz luz){
        this.luz = luz;
    }
    void apertarBotaoLigar(){
        luz.ligar();
    }
    void apertarBotaoDesligar(){
        luz.desligar();
    }
}

public class Principal {

    public static void main(String[] args) {
        Luz luz = new Luz();
        ControleRemoto controle = new ControleRemoto(luz);
        controle.apertarBotaoLigar();
        controle.apertarBotaoDesligar();
    }
    
}
